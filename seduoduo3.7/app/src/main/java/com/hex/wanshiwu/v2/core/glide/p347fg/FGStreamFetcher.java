package com.hex.wanshiwu.v2.core.glide.p347fg;

import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.util.ContentLengthInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* renamed from: com.hex.wanshiwu.v2.core.glide.fg.FGStreamFetcher */
/* loaded from: classes2.dex */
public class FGStreamFetcher implements DataFetcher<ByteBuffer> {

    /* renamed from: a */
    public final Call.Factory f29056a;

    /* renamed from: b */
    public final String f29057b;

    /* renamed from: c */
    public final String f29058c;

    /* renamed from: d */
    public InputStream f29059d;

    /* renamed from: e */
    public ResponseBody f29060e;

    /* renamed from: f */
    public volatile Call f29061f;

    public FGStreamFetcher(Call.Factory factory, String str) {
        this.f29056a = factory;
        this.f29057b = str;
        this.f29058c = str;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    /* renamed from: a */
    public void mo14518a(Priority priority, final DataFetcher.DataCallback<? super ByteBuffer> dataCallback) {
        this.f29061f = this.f29056a.mo3211a(new Request.Builder().m3147b(this.f29058c).m3155a());
        this.f29061f.mo3176a(new Callback() { // from class: com.hex.wanshiwu.v2.core.glide.fg.FGStreamFetcher.1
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
                FGStreamFetcher.this.f29060e = response.m3134a();
                try {
                    if (response.m3127f()) {
                        long e = FGStreamFetcher.this.f29060e.mo224e();
                        FGStreamFetcher.this.f29059d = ContentLengthInputStream.m32103a(FGStreamFetcher.this.f29060e.m3104a(), e);
                    } else if (Log.isLoggable("OkHttpFetcher", 3)) {
                        Log.d("OkHttpFetcher", "OkHttp got error response: " + response.m3130c() + ", " + response.m3126g());
                    }
                    dataCallback.mo32635a((DataFetcher.DataCallback) ByteBuffer.wrap(FGImageUtil.m14585a(FGStreamFetcher.this.f29059d)));
                } catch (Exception e2) {
                    dataCallback.mo32636a(e2);
                }
            }
        });
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    /* renamed from: b */
    public void mo14517b() {
        try {
            if (this.f29059d != null) {
                this.f29059d.close();
            }
        } catch (IOException unused) {
        }
        ResponseBody responseBody = this.f29060e;
        if (responseBody != null) {
            responseBody.close();
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cancel() {
        Call call = this.f29061f;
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
    public Class<ByteBuffer> mo14519a() {
        return ByteBuffer.class;
    }
}
