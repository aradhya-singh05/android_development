package com.example.image_insertion

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.RecyclerView


class AnimalAdapter (var animalNameList: ArrayList<String>,
                     var animalBio: ArrayList<String> ,
                     var context: Context):
    RecyclerView.Adapter<AnimalAdapter.AnimalViewHolder>()

{
    class AnimalViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        var tvAnimal: TextView=itemView.findViewById(R.id.tvAnimalName)
        var tvBio : TextView=itemView.findViewById(R.id.tvAnimalBio)
        var cardView: ConstraintLayout=itemView.findViewById(R.id.myLayout )
        var image: ImageView=itemView.findViewById(R.id.ivAnimal)
    }
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): AnimalViewHolder {
        val view:View= LayoutInflater.from(parent.context).inflate(R.layout.cardview,parent,false)
        return AnimalViewHolder(view)

    }

    override fun onBindViewHolder(
        holder: AnimalViewHolder,
        position: Int
    ) {
        var animalName=animalNameList[position]

        holder.tvAnimal.text=animalNameList[position]
        holder.tvBio.text=animalBio[position]

        val imageName= "${animalName.lowercase()}_img" //lion_img
        val imageResourceId=context.resources.getIdentifier(imageName,"drawable",context.packageName)

        holder.image.setImageResource(imageResourceId)
        holder.cardView.setOnClickListener {
            Toast.makeText(context, "You've selected the ${animalNameList.get(position)}",Toast.LENGTH_LONG).show()
        }
    }

    override fun getItemCount(): Int {
        return animalNameList.size
    }
}