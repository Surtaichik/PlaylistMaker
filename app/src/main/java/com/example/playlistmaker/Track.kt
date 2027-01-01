package com.example.playlistmaker

data class Track(
    val trackName: String, // Название композиции
    val artistNameval: String, // Имя исполнителя
    val trackTime: String, // Продолжительность трека
    val artworkUrl100: String
)
{
    val authorAndTime: String
        get() = "$artistNameval • $trackTime"
}
