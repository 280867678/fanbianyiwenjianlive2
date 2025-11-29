package com.bumptech.glide.integration.okhttp3;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.util.ContentLengthInputStream;
import com.bumptech.glide.util.Preconditions;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* loaded from: classes.dex */
public class OkHttpStreamFetcher implements DataFetcher<InputStream>, Callback {

    /* renamed from: a */
    public final Call.Factory f11371a;

    /* renamed from: b */
    public final GlideUrl f11372b;

    /* renamed from: c */
    public InputStream f11373c;

    /* renamed from: d */
    public ResponseBody f11374d;

    /* renamed from: e */
    public DataFetcher.DataCallback<? super InputStream> f11375e;

    /* renamed from: f */
    public volatile Call f11376f;

    public OkHttpStreamFetcher(Call.Factory factory, GlideUrl glideUrl) {
        this.f11371a = factory;
        this.f11372b = glideUrl;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    /* renamed from: a */
    public void mo14518a(@NonNull Priority priority, @NonNull DataFetcher.DataCallback<? super InputStream> dataCallback) {
        Request.Builder b = new Request.Builder().m3147b(this.f11372b.m32664f());
        for (Map.Entry<String, String> entry : this.f11372b.m32667c().entrySet()) {
            b.m3152a(entry.getKey(), entry.getValue());
        }
        Request a = b.m3155a();
        this.f11375e = dataCallback;
        this.f11376f = this.f11371a.mo3211a(a);
        this.f11376f.mo3176a(this);
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    /* renamed from: b */
    public void mo14517b() {
        try {
            if (this.f11373c != null) {
                this.f11373c.close();
            }
        } catch (IOException unused) {
        }
        ResponseBody responseBody = this.f11374d;
        if (responseBody != null) {
            responseBody.close();
        }
        this.f11375e = null;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cancel() {
        Call call = this.f11376f;
        if (call != null) {
            call.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    @NonNull
    public DataSource getDataSource() {
        return DataSource.REMOTE;
    }

    @Override // okhttp3.Callback
    /* renamed from: a */
    public void mo228a(@NonNull Call call, @NonNull IOException iOException) {
        if (Log.isLoggable("OkHttpFetcher", 3)) {
            Log.d("OkHttpFetcher", "OkHttp failed to obtain result", iOException);
        }
        this.f11375e.mo32636a((Exception) iOException);
    }

    @Override // okhttp3.Callback
    /* renamed from: a */
    public void mo227a(@NonNull Call call, @NonNull Response response) {
        this.f11374d = response.m3134a();
        if (response.m3127f()) {
            ResponseBody responseBody = this.f11374d;
            Preconditions.m32081a(responseBody);
            this.f11373c = ContentLengthInputStream.m32103a(this.f11374d.m3104a(), responseBody.mo224e());
            this.f11375e.mo32635a((DataFetcher.DataCallback<? super InputStream>) this.f11373c);
            return;
        }
        this.f11375e.mo32636a((Exception) new HttpException(response.m3126g(), response.m3130c()));
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    @NonNull
    /* renamed from: a */
    public Class<InputStream> mo14519a() {
        return InputStream.class;
    }
}
