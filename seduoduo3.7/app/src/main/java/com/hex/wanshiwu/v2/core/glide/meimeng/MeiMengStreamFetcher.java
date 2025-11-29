package com.hex.wanshiwu.v2.core.glide.meimeng;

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

/* renamed from: com.hex.wanshiwu.v2.core.glide.meimeng.MeiMengStreamFetcher */
/* loaded from: classes2.dex */
public class MeiMengStreamFetcher implements DataFetcher<ByteBuffer> {

    /* renamed from: a */
    public final Call.Factory f29107a;

    /* renamed from: b */
    public final String f29108b;

    /* renamed from: c */
    public InputStream f29109c;

    /* renamed from: d */
    public ResponseBody f29110d;

    /* renamed from: e */
    public volatile Call f29111e;

    public MeiMengStreamFetcher(Call.Factory factory, String str) {
        this.f29107a = factory;
        this.f29108b = str;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    /* renamed from: a */
    public void mo14518a(Priority priority, final DataFetcher.DataCallback<? super ByteBuffer> dataCallback) {
        this.f29111e = this.f29107a.mo3211a(new Request.Builder().m3147b(this.f29108b).m3155a());
        this.f29111e.mo3176a(new Callback() { // from class: com.hex.wanshiwu.v2.core.glide.meimeng.MeiMengStreamFetcher.1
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
                MeiMengStreamFetcher.this.f29110d = response.m3134a();
                try {
                    if (response.m3127f()) {
                        long e = MeiMengStreamFetcher.this.f29110d.mo224e();
                        MeiMengStreamFetcher.this.f29109c = ContentLengthInputStream.m32103a(MeiMengStreamFetcher.this.f29110d.m3104a(), e);
                    } else if (Log.isLoggable("OkHttpFetcher", 3)) {
                        Log.d("OkHttpFetcher", "OkHttp got error response: " + response.m3130c() + ", " + response.m3126g());
                    }
                    dataCallback.mo32635a((DataFetcher.DataCallback) ByteBuffer.wrap(MeiMengPicDecoder.m14561a(MeiMengPicDecoder.m14562a(MeiMengStreamFetcher.this.f29109c))));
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
            if (this.f29109c != null) {
                this.f29109c.close();
            }
        } catch (IOException unused) {
        }
        ResponseBody responseBody = this.f29110d;
        if (responseBody != null) {
            responseBody.close();
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cancel() {
        Call call = this.f29111e;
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
