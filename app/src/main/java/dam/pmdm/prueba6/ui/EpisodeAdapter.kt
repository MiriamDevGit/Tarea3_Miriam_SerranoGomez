package dam.pmdm.prueba6.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import dam.pmdm.prueba6.R
import dam.pmdm.prueba6.data.model.episode
import java.text.SimpleDateFormat
import java.util.Locale


class EpisodeAdapter(
    private var episodes: List<episode>,
    private val onClick: (episode) -> Unit
) : RecyclerView.Adapter<EpisodeAdapter.EpisodeViewHolder>() {

    class EpisodeViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        //val name: TextView = view.findViewById(R.id.tvName)
        val airDate: TextView = view.findViewById(R.id.tvAirDate)
        val codigo: TextView = view.findViewById(R.id.tvCodigo)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EpisodeViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_episode, parent, false)
        return EpisodeViewHolder(view)
    }

    override fun onBindViewHolder(holder: EpisodeViewHolder, position: Int) {
        val episode = episodes[position]
        holder.codigo.text = episode.episode
        holder.airDate.text = formatApiDate(episode.air_date)

        holder.itemView.setOnClickListener {
            onClick(episode)
        }
    }

    fun formatApiDate(apiDate: String): String {
        return try {
            // convierte en fecha
            val inputFormat = SimpleDateFormat("MMMM d, yyyy", Locale.ENGLISH)
            // da formato
            val outputFormat = SimpleDateFormat("d/M/yyyy", Locale("es", "ES"))
            // aplica el formato a la fecha
            val date = inputFormat.parse(apiDate)
            outputFormat.format(date!!)
        } catch (e: Exception) {
            apiDate
        }
    }

    override fun getItemCount(): Int = episodes.size

    fun updateData(newList: List<episode>) {
        episodes = newList
        notifyDataSetChanged()
    }
}