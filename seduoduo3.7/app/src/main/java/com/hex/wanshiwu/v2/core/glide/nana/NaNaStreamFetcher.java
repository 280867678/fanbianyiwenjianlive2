package com.hex.wanshiwu.v2.core.glide.nana;

import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.util.ContentLengthInputStream;
import com.hex.wanshiwu.v2.core.glide.meimeng.MeiMengPicDecoder;
import com.hex.wanshiwu.v2.core.glide.meimeng.NaNaImgDecoder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* renamed from: com.hex.wanshiwu.v2.core.glide.nana.NaNaStreamFetcher */
/* loaded from: classes2.dex */
public class NaNaStreamFetcher implements DataFetcher<ByteBuffer> {

    /* renamed from: a */
    public final Call.Factory f29119a;

    /* renamed from: b */
    public final String f29120b;

    /* renamed from: c */
    public final String f29121c;

    /* renamed from: d */
    public InputStream f29122d;

    /* renamed from: e */
    public ResponseBody f29123e;

    /* renamed from: f */
    public volatile Call f29124f;

    public NaNaStreamFetcher(Call.Factory factory, String str) {
        this.f29119a = factory;
        this.f29120b = str;
        this.f29121c = str;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    /* renamed from: a */
    public void mo14518a(Priority priority, final DataFetcher.DataCallback<? super ByteBuffer> dataCallback) {
        this.f29124f = this.f29119a.mo3211a(new Request.Builder().m3147b(this.f29121c).m3155a());
        this.f29124f.mo3176a(new Callback() { // from class: com.hex.wanshiwu.v2.core.glide.nana.NaNaStreamFetcher.1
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
                NaNaStreamFetcher.this.f29123e = response.m3134a();
                try {
                    if (response.m3127f()) {
                        long e = NaNaStreamFetcher.this.f29123e.mo224e();
                        NaNaStreamFetcher.this.f29122d = ContentLengthInputStream.m32103a(NaNaStreamFetcher.this.f29123e.m3104a(), e);
                    } else if (Log.isLoggable("OkHttpFetcher", 3)) {
                        Log.d("OkHttpFetcher", "OkHttp got error response: " + response.m3130c() + ", " + response.m3126g());
                    }
                    dataCallback.mo32635a((DataFetcher.DataCallback) ByteBuffer.wrap(NaNaImgDecoder.m14560a(MeiMengPicDecoder.m14562a(NaNaStreamFetcher.this.f29122d))));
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
            if (this.f29122d != null) {
                this.f29122d.close();
            }
        } catch (IOException unused) {
        }
        ResponseBody responseBody = this.f29123e;
        if (responseBody != null) {
            responseBody.close();
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cancel() {
        Call call = this.f29124f;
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
