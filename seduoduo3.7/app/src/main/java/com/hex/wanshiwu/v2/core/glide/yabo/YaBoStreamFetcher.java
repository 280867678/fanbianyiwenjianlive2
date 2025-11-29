package com.hex.wanshiwu.v2.core.glide.yabo;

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

/* renamed from: com.hex.wanshiwu.v2.core.glide.yabo.YaBoStreamFetcher */
/* loaded from: classes2.dex */
public class YaBoStreamFetcher implements DataFetcher<ByteBuffer> {

    /* renamed from: a */
    public final Call.Factory f29177a;

    /* renamed from: b */
    public final String f29178b;

    /* renamed from: c */
    public final String f29179c;

    /* renamed from: d */
    public final String f29180d;

    /* renamed from: e */
    public final String f29181e;

    /* renamed from: f */
    public InputStream f29182f;

    /* renamed from: g */
    public ResponseBody f29183g;

    /* renamed from: h */
    public volatile Call f29184h;

    public YaBoStreamFetcher(Call.Factory factory, String str) {
        this.f29177a = factory;
        this.f29178b = str;
        String[] split = str.split("@");
        this.f29179c = split[0];
        this.f29180d = split[1];
        this.f29181e = split[2];
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cancel() {
        Call call = this.f29184h;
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
    public void mo14518a(Priority priority, final DataFetcher.DataCallback<? super ByteBuffer> dataCallback) {
        Request.Builder b = new Request.Builder().m3147b(this.f29179c);
        b.m3152a("Referer", AppConst.YaBoYuLeConfig.f28985e);
        this.f29184h = this.f29177a.mo3211a(b.m3155a());
        this.f29184h.mo3176a(new Callback() { // from class: com.hex.wanshiwu.v2.core.glide.yabo.YaBoStreamFetcher.1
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
                YaBoStreamFetcher.this.f29183g = response.m3134a();
                try {
                    if (response.m3127f()) {
                        long e = YaBoStreamFetcher.this.f29183g.mo224e();
                        YaBoStreamFetcher.this.f29182f = ContentLengthInputStream.m32103a(YaBoStreamFetcher.this.f29183g.m3104a(), e);
                    } else if (Log.isLoggable("OkHttpFetcher", 3)) {
                        Log.d("OkHttpFetcher", "OkHttp got error response: " + response.m3130c() + ", " + response.m3126g());
                    }
                    dataCallback.mo32635a((DataFetcher.DataCallback) ByteBuffer.wrap(YaBoPicDecoder.m14532a(YaBoStreamFetcher.this.f29180d, YaBoStreamFetcher.this.f29181e, MeiMengPicDecoder.m14562a(YaBoStreamFetcher.this.f29182f))));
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
            if (this.f29182f != null) {
                this.f29182f.close();
            }
        } catch (IOException unused) {
        }
        ResponseBody responseBody = this.f29183g;
        if (responseBody != null) {
            responseBody.close();
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    /* renamed from: a */
    public Class<ByteBuffer> mo14519a() {
        return ByteBuffer.class;
    }
}
