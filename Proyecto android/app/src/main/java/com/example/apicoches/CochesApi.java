package com.example.apicoches;
import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface CochesApi {

    @GET("coches")
    Call<List<Coche>> getAllCoches();

    @GET("coches/matricula/{matricula}")
    Call<Coche> getCoche(@Path("matricula") String matricula);

    @GET("coches/baratos/{precio}")
    Call<List<Coche>> getCocheBarato(@Path("precio") double precio);

    @GET("coches/buscarMarcaYAnio")
    Call<List<Coche>> getCocheByMarcaAndAnio(@Query("marca") String marca, @Query("anio") String anio );

    @POST("coches")
    Call<Coche> saveCoche();

    @PUT("coches/{matricula}")
    Call<Coche> updateCoche();

    @DELETE("coches/{matricula}")
    Call<Coche> deleteCoche(@Path("matricula") String matricula);

    @DELETE("coches")
    Call<List<Coche>> deleteCoches();


}
