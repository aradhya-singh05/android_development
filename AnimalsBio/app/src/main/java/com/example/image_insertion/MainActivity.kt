package com.example.AnimalsBio

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.image_insertion.AnimalAdapter
import com.example.image_insertion.R


class MainActivity : AppCompatActivity() {
    lateinit var recyclerView: RecyclerView
    var animalNameList= ArrayList<String>()
    var bioList= ArrayList<String>()
    lateinit var adapter: AnimalAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        /*Diff layout types for recycler 8 */
        recyclerView=findViewById(R.id.recyclerAnimal)
        recyclerView.layoutManager= LinearLayoutManager(this@MainActivity)

        //animal names list
        animalNameList.add("Lion")
        animalNameList.add("Bear")
        animalNameList.add("Dog")
        animalNameList.add("Elephant")
        animalNameList.add("Horse")
        animalNameList.add("Rabbit")

        //animals bio list
        bioList.add( "The lion is a powerful wild cat often called the king of the jungle,known for its muscular body, golden-brown coat, and a shaggy mane on adult males.")
        bioList.add("Bears are large, powerful mammals found in forests, mountains, and arctic regions across the world. Recognizable by their stocky bodies, thick fur, sharp claws, and keen sense of smell, there are eight distinct species, including the grizzly, polar, black, and giant panda bears. While most bears are omnivores that eat everything from berries, roots, and honey to fish and small mammals, polar bears rely almost entirely on meat, and pandas eat mostly bamboo. Despite their heavy build, bears are surprisingly fast runners and strong swimmers, and many species survive harsh winters by entering a deep, restful state of dormancy known as hibernation.")
        bioList.add("The dog is a loyal, four-legged domesticated mammal known for its keen sense of smell and friendly nature.Often called humans' best friend, dogs guard homes, assist with rescue and police work, and bring everyday companionship.")
        bioList.add("Elephants are the largest living land animals, easily recognized by their big bodies, large ears, and long trunks that they use to eat, drink, and communicate. ")
        bioList.add("The horse is a strong, graceful, four-legged herbivore that eats grass and hay and can gallop at high speeds.")
        bioList.add("Rabbits are small, gentle mammals with soft fur, long ears that listen for danger, and strong back legs built for quick hopping.")

        //adapter
        adapter= AnimalAdapter(animalNameList,bioList,this@MainActivity)
        recyclerView.adapter= adapter

     
    }

}