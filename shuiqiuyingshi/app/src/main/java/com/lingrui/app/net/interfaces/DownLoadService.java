package com.lingrui.app.net.interfaces;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Streaming;
import retrofit2.http.Url;

/* loaded from: classes6.dex */
public interface DownLoadService {
    @Streaming
    @GET
    Call<ResponseBody> download(@Url String str);
}
