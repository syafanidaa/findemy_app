package com.example.findemy.data.remote.event


import com.example.findemy.data.model.EventListResponse
import com.example.findemy.data.model.EventRequest
import com.example.findemy.data.model.EventSingleResponse
import com.example.findemy.data.model.MessageResponse
import retrofit2.Response
import retrofit2.http.*

interface EventService {

    @GET("event")
    suspend fun getEvents(): Response<EventListResponse>

    @GET("event/{id}")
    suspend fun getEvent(
        @Path("id") id: Int
    ): Response<EventSingleResponse>

    @POST("event")
    suspend fun createEvent(
        @Body request: EventRequest
    ): Response<EventSingleResponse>

    @PUT("event/{id}")
    suspend fun updateEvent(
        @Path("id") id: Int,
        @Body request: EventRequest
    ): Response<EventSingleResponse>

    @DELETE("event/{id}")
    suspend fun deleteEvent(
        @Path("id") id: Int
    ): Response<MessageResponse>
}