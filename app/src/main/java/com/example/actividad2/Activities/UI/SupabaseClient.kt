package com.example.actividad2.Activities.UI

import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.storage.Storage

object SupabaseClient {

    val client = createSupabaseClient(

        supabaseUrl = "https://xaygejsoygtvoboysosy.supabase.co",
        supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6InhheWdlanNveWd0dm9ib3lzb3N5Iiwicm9sZSI6ImFub24iLCJpYXQiOjE3NzczOTc5MDMsImV4cCI6MjA5Mjk3MzkwM30.9qloI_3G2xi5dr43vxAKzIOgTOqBChC0MsdLGFX0gw0"

    ){
        install (Postgrest)
        install (Auth)
        install(Storage)
    }

}