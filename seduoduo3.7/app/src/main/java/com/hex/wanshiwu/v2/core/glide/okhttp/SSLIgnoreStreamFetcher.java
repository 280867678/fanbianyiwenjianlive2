package com.hex.wanshiwu.v2.core.glide.okhttp;

import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.util.ContentLengthInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* renamed from: com.hex.wanshiwu.v2.core.glide.okhttp.SSLIgnoreStreamFetcher */
/* loaded from: classes2.dex */
public class SSLIgnoreStreamFetcher implements DataFetcher<InputStream> {

    /* renamed from: a */
    public final Call.Factory f29129a;

    /* renamed from: b */
    public final GlideUrl f29130b;

    /* renamed from: c */
    public InputStream f29131c;

    /* renamed from: d */
    public ResponseBody f29132d;

    /* renamed from: e */
    public volatile Call f29133e;

    public SSLIgnoreStreamFetcher(Call.Factory factory, GlideUrl glideUrl) {
        this.f29129a = factory;
        this.f29130b = glideUrl;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    /* renamed from: a */
    public void mo14518a(Priority priority, final DataFetcher.DataCallback<? super InputStream> dataCallback) {
        Request.Builder b = new Request.Builder().m3147b(this.f29130b.m32664f());
        for (Map.Entry<String, String> entry : this.f29130b.m32667c().entrySet()) {
            b.m3152a(entry.getKey(), entry.getValue());
        }
        this.f29133e = this.f29129a.mo3211a(b.m3155a());
        this.f29133e.mo3176a(new Callback() { // from class: com.hex.wanshiwu.v2.core.glide.okhttp.SSLIgnoreStreamFetcher.1
            @Override // okhttp3.Callback
            /* renamed from: a */
            public void mo228a(Call call, IOException iOException) {
                if (Log.isLoggable("OkHttpFetcher", 3)) {
                    Log.d("OkHttpFetcher", "OkHttp failed to obtain result", iOException);
                }
                dataCallback.mo32636a((Exception) iOException);
            }

            @Override // okhttp3.Callback
            /* renamed from: a */
            public void mo227a(Call call, Response response) throws IOException {
                SSLIgnoreStreamFetcher.this.f29132d = response.m3134a();
                if (response.m3127f()) {
                    long e = SSLIgnoreStreamFetcher.this.f29132d.mo224e();
                    SSLIgnoreStreamFetcher sSLIgnoreStreamFetcher = SSLIgnoreStreamFetcher.this;
                    sSLIgnoreStreamFetcher.f29131c = ContentLengthInputStream.m32103a(sSLIgnoreStreamFetcher.f29132d.m3104a(), e);
                } else if (Log.isLoggable("OkHttpFetcher", 3)) {
                    Log.d("OkHttpFetcher", "OkHttp got error response: " + response.m3130c() + ", " + response.m3126g());
                }
                dataCallback.mo32635a((DataFetcher.DataCallback) SSLIgnoreStreamFetcher.this.f29131c);
            }
        });
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    /* renamed from: b */
    public void mo14517b() {
        try {
            if (this.f29131c != null) {
                this.f29131c.close();
            }
        } catch (IOException unused) {
        }
        ResponseBody responseBody = this.f29132d;
        if (responseBody != null) {
            responseBody.close();
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cancel() {
        Call call = this.f29133e;
        if (call != null) {
            call.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public DataSource getDataSource() {
        return DataSource.REMOTE;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    /* renamed from: a */
    public Class<InputStream> mo14519a() {
        return InputStream.class;
    }
}
