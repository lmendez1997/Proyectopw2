package uth.hn.helpdesk.repository;

import com.google.gson.GsonBuilder;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

import java.util.concurrent.TimeUnit;

public class DatabaseClient {
    private final Retrofit retrofit;
    private HttpLoggingInterceptor interceptor;

    public DatabaseClient(String url, Long timeout) {
        // Configurar interceptor para logging
        interceptor = new HttpLoggingInterceptor();
        interceptor.setLevel(HttpLoggingInterceptor.Level.BODY);

        // Configurar cliente HTTP
        OkHttpClient client = new OkHttpClient().newBuilder()
                .addInterceptor(interceptor)
                .connectTimeout(timeout, TimeUnit.SECONDS)
                .readTimeout(timeout, TimeUnit.SECONDS)
                .writeTimeout(timeout, TimeUnit.SECONDS)
                .build();

        // Configurar Retrofit
        retrofit = new Retrofit.Builder()
                .client(client)
                .baseUrl(url)
                .addConverterFactory(GsonConverterFactory.create(
                        new GsonBuilder()
                                .setDateFormat("dd/MM/yyyy HH:mm:ss")
                                //.setDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'")
                                .serializeNulls() // Para incluir campos nulos en el JSON
                                .create()))
                .build();
    }

    public DatabaseRepository getInstance() {
        return retrofit.create(DatabaseRepository.class);
    }
}



