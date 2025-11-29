package com.hex.wanshiwu.v2.core.glide.lsj;

import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.util.ContentLengthInputStream;
import com.hex.wanshiwu.v2.nidongde.lsj.util.LSJImageUtil;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* renamed from: com.hex.wanshiwu.v2.core.glide.lsj.LSJStreamFetcher */
/* loaded from: classes2.dex */
public class LSJStreamFetcher implements DataFetcher<ByteBuffer> {

    /* renamed from: a */
    public final Call.Factory f29087a;

    /* renamed from: b */
    public final String f29088b;

    /* renamed from: c */
    public InputStream f29089c;

    /* renamed from: d */
    public ResponseBody f29090d;

    /* renamed from: e */
    public volatile Call f29091e;

    public LSJStreamFetcher(Call.Factory factory, String str) {
        this.f29087a = factory;
        this.f29088b = str;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    /* renamed from: a */
    public void mo14518a(Priority priority, final DataFetcher.DataCallback<? super ByteBuffer> dataCallback) {
        this.f29091e = this.f29087a.mo3211a(new Request.Builder().m3147b(this.f29088b).m3155a());
        this.f29091e.mo3176a(new Callback() { // from class: com.hex.wanshiwu.v2.core.glide.lsj.LSJStreamFetcher.1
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
                LSJStreamFetcher.this.f29090d = response.m3134a();
                try {
                    if (response.m3127f()) {
                        long e = LSJStreamFetcher.this.f29090d.mo224e();
                        LSJStreamFetcher.this.f29089c = ContentLengthInputStream.m32103a(LSJStreamFetcher.this.f29090d.m3104a(), e);
                    } else if (Log.isLoggable("OkHttpFetcher", 3)) {
                        Log.d("OkHttpFetcher", "OkHttp got error response: " + response.m3130c() + ", " + response.m3126g());
                    }
                    dataCallback.mo32635a((DataFetcher.DataCallback) ByteBuffer.wrap(LSJImageUtil.m12455a(LSJStreamFetcher.this.f29089c)));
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
            if (this.f29089c != null) {
                this.f29089c.close();
            }
        } catch (IOException unused) {
        }
        ResponseBody responseBody = this.f29090d;
        if (responseBody != null) {
            responseBody.close();
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cancel() {
        Call call = this.f29091e;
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
