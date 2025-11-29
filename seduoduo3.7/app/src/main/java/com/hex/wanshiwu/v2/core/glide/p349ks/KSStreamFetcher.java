package com.hex.wanshiwu.v2.core.glide.p349ks;

import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.util.ContentLengthInputStream;
import com.hex.wanshiwu.v2.core.glide.meimeng.MeiMengPicDecoder;
import com.hex.wanshiwu.v2.nidongde.p361ks.util.KSImgUtil;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* renamed from: com.hex.wanshiwu.v2.core.glide.ks.KSStreamFetcher */
/* loaded from: classes2.dex */
public class KSStreamFetcher implements DataFetcher<ByteBuffer> {

    /* renamed from: a */
    public final Call.Factory f29077a;

    /* renamed from: b */
    public final String f29078b;

    /* renamed from: c */
    public InputStream f29079c;

    /* renamed from: d */
    public ResponseBody f29080d;

    /* renamed from: e */
    public volatile Call f29081e;

    public KSStreamFetcher(Call.Factory factory, String str) {
        this.f29077a = factory;
        this.f29078b = str;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    /* renamed from: a */
    public void mo14518a(Priority priority, final DataFetcher.DataCallback<? super ByteBuffer> dataCallback) {
        this.f29081e = this.f29077a.mo3211a(new Request.Builder().m3147b(this.f29078b).m3155a());
        this.f29081e.mo3176a(new Callback() { // from class: com.hex.wanshiwu.v2.core.glide.ks.KSStreamFetcher.1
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
                KSStreamFetcher.this.f29080d = response.m3134a();
                try {
                    if (response.m3127f()) {
                        long e = KSStreamFetcher.this.f29080d.mo224e();
                        KSStreamFetcher.this.f29079c = ContentLengthInputStream.m32103a(KSStreamFetcher.this.f29080d.m3104a(), e);
                    } else if (Log.isLoggable("OkHttpFetcher", 3)) {
                        Log.d("OkHttpFetcher", "OkHttp got error response: " + response.m3130c() + ", " + response.m3126g());
                    }
                    dataCallback.mo32635a((DataFetcher.DataCallback) ByteBuffer.wrap(KSImgUtil.m12803a(MeiMengPicDecoder.m14562a(KSStreamFetcher.this.f29079c))));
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
            if (this.f29079c != null) {
                this.f29079c.close();
            }
        } catch (IOException unused) {
        }
        ResponseBody responseBody = this.f29080d;
        if (responseBody != null) {
            responseBody.close();
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cancel() {
        Call call = this.f29081e;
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
