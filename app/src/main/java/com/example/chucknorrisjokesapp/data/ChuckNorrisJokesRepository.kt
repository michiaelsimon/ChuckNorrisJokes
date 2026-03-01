package com.example.chucknorrisjokesapp.data

import com.example.chucknorrisjokesapp.model.Joke
import com.example.chucknorrisjokesapp.network.ChuckNorrisJokesClient
import io.ktor.client.call.body
import io.ktor.client.request.get

class ChuckNorrisJokesRepository {
    private val client = ChuckNorrisJokesClient.client
    private val baseUrl = "https://api.chucknorris.io/jokes/"
    private val jokeUrl = baseUrl + "random"

    suspend fun getJoke(category: String = "random"): Joke {
        return if(category === "random") {
            client.get(jokeUrl).body()
        } else {
            client.get("$jokeUrl?category=$category").body()
        }
    }

    suspend fun getCategories(): List<String> {
        return client.get(baseUrl+"categories").body()
    }
}