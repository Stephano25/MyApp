package com.example.myapp

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ItemAdapter(
    private val context: Context,
    private val db: DatabaseHelper,
    private var items: ArrayList<Item>
) : RecyclerView.Adapter<ItemAdapter.ItemViewHolder>() {

    inner class ItemViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val txtName: TextView = view.findViewById(R.id.txtName)
        val btnEdit: ImageButton = view.findViewById(R.id.btnEdit)
        val btnDelete: ImageButton = view.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemViewHolder {
        val v = LayoutInflater.from(context).inflate(R.layout.item_row, parent, false)
        return ItemViewHolder(v)
    }

    override fun onBindViewHolder(holder: ItemViewHolder, position: Int) {
        val item = items[position]
        holder.txtName.text = item.name

        // Edit button click → open AddEditItemActivity
        holder.btnEdit.setOnClickListener {
            val intent = Intent(context, AddEditItemActivity::class.java)
            intent.putExtra("id", item.id)
            intent.putExtra("name", item.name)
            context.startActivity(intent)
        }

        // Delete button click
        holder.btnDelete.setOnClickListener {
            val pos = holder.absoluteAdapterPosition  // ✅ replaced bindingAdapterPosition
            if (pos != RecyclerView.NO_POSITION) {
                db.deleteItem(items[pos].id)
                items.removeAt(pos)
                notifyItemRemoved(pos)
            }
        }
    }

    override fun getItemCount(): Int = items.size
}
