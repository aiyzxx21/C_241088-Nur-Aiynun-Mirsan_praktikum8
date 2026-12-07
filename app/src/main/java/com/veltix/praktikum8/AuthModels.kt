
package com.veltix.praktikum8

import com.google.gson.annotations.SerializedName

// Data untuk permintaan login
data class LoginRequest(
    val email: String,
    val password: String
)

// Data untuk permintaan registrasi
data class RegisterRequest(
    val name: String,
    val email: String,
    val password: String,
    @SerializedName("password_confirmation")
    val confirm: String,
    @SerializedName("service_token")
    val serviceToken: String
)

// Respons data login dan registrasi
data class LoginData(
    @SerializedName("access_token")
    val accessToken: String,
    val member: MemberData
)

// Informasi member
data class MemberData(
    val id: String,
    val name: String,
    val email: String
)
