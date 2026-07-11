package com.example.financeflow2.ui.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.financeflow2.R
import com.example.financeflow2.model.Movimentacao
import java.text.NumberFormat
import java.util.Locale

class MovimentacaoAdapter(private var lista: List<Movimentacao>) :
    RecyclerView.Adapter<MovimentacaoAdapter.MovimentacaoViewHolder>() {

    class MovimentacaoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvDescricao: TextView = itemView.findViewById(R.id.tvDescricao)
        val tvValor: TextView = itemView.findViewById(R.id.tvValor)
        val tvData: TextView = itemView.findViewById(R.id.tvData)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MovimentacaoViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_movimentacao, parent, false)
        return MovimentacaoViewHolder(view)
    }

    override fun onBindViewHolder(holder: MovimentacaoViewHolder, position: Int) {
        val item = lista[position]
        holder.tvDescricao.text = item.descricao
        holder.tvData.text = item.data

        val formatador = NumberFormat.getCurrencyInstance(Locale("pt", "BR"))
        val valorFormatado = formatador.format(item.valor)

        if (item.tipo == "Receita") {
            holder.tvValor.text = "+ $valorFormatado"
            holder.tvValor.setTextColor(Color.GREEN)
        } else {
            holder.tvValor.text = "- $valorFormatado"
            holder.tvValor.setTextColor(Color.RED)
        }
    }

    override fun getItemCount() = lista.size

    fun atualizarLista(novaLista: List<Movimentacao>) {
        this.lista = novaLista
        notifyDataSetChanged()
    }
}