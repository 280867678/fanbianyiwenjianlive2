package com.hex.wanshiwu.v2.core.glide.base64;

import android.util.Base64;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.util.ContentLengthInputStream;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.glide.meimeng.MeiMengPicDecoder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* renamed from: com.hex.wanshiwu.v2.core.glide.base64.Base64StreamFetcher */
/* loaded from: classes2.dex */
public class Base64StreamFetcher implements DataFetcher<ByteBuffer> {

    /* renamed from: a */
    public final Call.Factory f29035a;

    /* renamed from: b */
    public final String f29036b;

    /* renamed from: c */
    public InputStream f29037c;

    /* renamed from: d */
    public ResponseBody f29038d;

    /* renamed from: e */
    public volatile Call f29039e;

    public Base64StreamFetcher(Call.Factory factory, String str) {
        this.f29035a = factory;
        this.f29036b = str;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    /* renamed from: a */
    public void mo14518a(Priority priority, final DataFetcher.DataCallback<? super ByteBuffer> dataCallback) {
        Request.Builder b = new Request.Builder().m3147b(this.f29036b);
        b.m3152a("Origin", AppConst.XiaoZhuConfig.f28947a);
        b.m3152a("Referer", AppConst.XiaoZhuConfig.f28947a);
        b.m3152a("pvpv", AppConst.XiaoZhuConfig.f28950d);
        this.f29039e = this.f29035a.mo3211a(b.m3155a());
        this.f29039e.mo3176a(new Callback() { // from class: com.hex.wanshiwu.v2.core.glide.base64.Base64StreamFetcher.1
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
                Base64StreamFetcher.this.f29038d = response.m3134a();
                try {
                    if (response.m3127f()) {
                        long e = Base64StreamFetcher.this.f29038d.mo224e();
                        Base64StreamFetcher.this.f29037c = ContentLengthInputStream.m32103a(Base64StreamFetcher.this.f29038d.m3104a(), e);
                    } else if (Log.isLoggable("OkHttpFetcher", 3)) {
                        Log.d("OkHttpFetcher", "OkHttp got error response: " + response.m3130c() + ", " + response.m3126g());
                    }
                    dataCallback.mo32635a((DataFetcher.DataCallback) ByteBuffer.wrap(Base64.decode(MeiMengPicDecoder.m14562a(Base64StreamFetcher.this.f29037c), 0)));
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
            if (this.f29037c != null) {
                this.f29037c.close();
            }
        } catch (IOException unused) {
        }
        ResponseBody responseBody = this.f29038d;
        if (responseBody != null) {
            responseBody.close();
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cancel() {
        Call call = this.f29039e;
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
