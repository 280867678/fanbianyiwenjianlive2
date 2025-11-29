package com.hex.wanshiwu.download.http;

import io.reactivex.Observable;
import okhttp3.ResponseBody;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.Streaming;
import retrofit2.http.Url;

/* loaded from: classes2.dex */
public interface HttpService {
    @Headers({"Content-type:application/octet-stream"})
    @Streaming
    @GET
    /* renamed from: a */
    Observable<ResponseBody> m14943a(@Header("RANGE") String str, @Url String str2);
}
