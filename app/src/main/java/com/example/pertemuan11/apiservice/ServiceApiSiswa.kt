package com.example.pertemuan11.apiservice

import com.example.pertemuan11.modeldata.DataSiswa
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Query

interface ServiceApiSiswa {

    // Mengambil seluruh data siswa
    @GET("bacaTeman.php")
    suspend fun getSiswa(): List<DataSiswa>

    // Menambahkan data siswa
    @POST("insertTM.php")
    suspend fun postSiswa(
        @Body dataSiswa: DataSiswa
    ): Response<Void>

    // Mengambil satu data siswa berdasarkan ID
    @GET("baca1teman.php")
    suspend fun getSatuSiswa(
        @Query("id") id: Int
    ): DataSiswa

    // Mengubah data siswa berdasarkan ID
    @PUT("editTM.php")
    suspend fun editSatuSiswa(
        @Query("id") id: Int,
        @Body dataSiswa: DataSiswa
    ): Response<Void>

    // Menghapus data siswa berdasarkan ID
    @DELETE("deleteTM.php")
    suspend fun hapusSatuSiswa(
        @Query("id") id: Int
    ): Response<Void>
}