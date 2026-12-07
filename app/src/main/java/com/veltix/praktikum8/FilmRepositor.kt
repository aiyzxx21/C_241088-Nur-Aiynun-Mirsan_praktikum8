
package com.veltix.praktikum8

class FilmRepository(
    private val api: FilmApi = ApiClient.filmApi
) {

    suspend fun getFilms(
        query: String,
        limit: Int = 20,
        offset: Int = 0
    ): FilmListData {

        // Query kosong dikirim sebagai null
        val response = api.getFilms(
            limit = limit,
            offset = offset,
            query = query.takeIf { it.isNotBlank() }
        )

        return response.data
    }

    suspend fun getFilm(id: Int): Film {
        val response = api.getFilm(id)
        return response.data
    }
}
