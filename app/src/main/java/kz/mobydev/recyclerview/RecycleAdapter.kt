package kz.mobydev.recyclerview

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import kz.mobydev.recyclerview.databinding.TemplateMainBinding

class RecycleAdapter() : RecyclerView.Adapter<RecycleAdapter.ViewHolder>() {
    private val adapterList = mutableListOf<Products>()

    inner class ViewHolder(private var binding: TemplateMainBinding) : RecyclerView.ViewHolder(binding.root) {
        fun onBind(item : Products) {
            binding.titleLabel.text = item.title
            binding.priceLabel.text = item.price.toString()
        }
    }

    fun submit(list : List<Products>) {
        adapterList.addAll(list)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RecycleAdapter.ViewHolder {
       return ViewHolder(
           TemplateMainBinding.inflate(LayoutInflater.from(parent.context), parent, false)
       )
    }

    override fun onBindViewHolder(holder: RecycleAdapter.ViewHolder, position: Int) {
        holder.onBind(adapterList[position])
    }

    override fun getItemCount(): Int {
        return adapterList.size
    }
}