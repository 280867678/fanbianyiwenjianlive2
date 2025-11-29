package com.hex.wanshiwu.v2.core.glide.p346bl;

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

/* renamed from: com.hex.wanshiwu.v2.core.glide.bl.BLStreamFetcher */
/* loaded from: classes2.dex */
public class BLStreamFetcher implements DataFetcher<ByteBuffer> {

    /* renamed from: a */
    public final Call.Factory f29045a;

    /* renamed from: b */
    public final String f29046b;

    /* renamed from: c */
    public final String f29047c;

    /* renamed from: d */
    public InputStream f29048d;

    /* renamed from: e */
    public ResponseBody f29049e;

    /* renamed from: f */
    public volatile Call f29050f;

    public BLStreamFetcher(Call.Factory factory, String str) {
        this.f29045a = factory;
        this.f29046b = str;
        this.f29047c = str;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    /* renamed from: a */
    public void mo14518a(Priority priority, final DataFetcher.DataCallback<? super ByteBuffer> dataCallback) {
        this.f29050f = this.f29045a.mo3211a(new Request.Builder().m3147b(this.f29047c).m3155a());
        this.f29050f.mo3176a(new Callback() { // from class: com.hex.wanshiwu.v2.core.glide.bl.BLStreamFetcher.1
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
                BLStreamFetcher.this.f29049e = response.m3134a();
                try {
                    if (response.m3127f()) {
                        long e = BLStreamFetcher.this.f29049e.mo224e();
                        BLStreamFetcher.this.f29048d = ContentLengthInputStream.m32103a(BLStreamFetcher.this.f29049e.m3104a(), e);
                    } else if (Log.isLoggable("OkHttpFetcher", 3)) {
                        Log.d("OkHttpFetcher", "OkHttp got error response: " + response.m3130c() + ", " + response.m3126g());
                    }
                    dataCallback.mo32635a((DataFetcher.DataCallback) ByteBuffer.wrap(BLImageUtil.m14593a(BLStreamFetcher.this.f29048d)));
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
            if (this.f29048d != null) {
                this.f29048d.close();
            }
        } catch (IOException unused) {
        }
        ResponseBody responseBody = this.f29049e;
        if (responseBody != null) {
            responseBody.close();
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cancel() {
        Call call = this.f29050f;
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
