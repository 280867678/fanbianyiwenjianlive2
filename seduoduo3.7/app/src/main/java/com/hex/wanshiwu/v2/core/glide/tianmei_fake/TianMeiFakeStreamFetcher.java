package com.hex.wanshiwu.v2.core.glide.tianmei_fake;

import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.DataFetcher;
import com.hex.wanshiwu.v2.config.AppConst;
import java.io.IOException;
import java.io.InputStream;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* renamed from: com.hex.wanshiwu.v2.core.glide.tianmei_fake.TianMeiFakeStreamFetcher */
/* loaded from: classes2.dex */
public class TianMeiFakeStreamFetcher implements DataFetcher<InputStream> {

    /* renamed from: a */
    public final Call.Factory f29159a;

    /* renamed from: b */
    public final String f29160b;

    /* renamed from: c */
    public final String f29161c;

    /* renamed from: d */
    public InputStream f29162d;

    /* renamed from: e */
    public ResponseBody f29163e;

    /* renamed from: f */
    public volatile Call f29164f;

    public TianMeiFakeStreamFetcher(Call.Factory factory, String str) {
        this.f29159a = factory;
        this.f29160b = str;
        this.f29161c = str;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    /* renamed from: a */
    public void mo14518a(Priority priority, final DataFetcher.DataCallback<? super InputStream> dataCallback) {
        Request.Builder b = new Request.Builder().m3147b(this.f29161c);
        b.m3152a("Referer", AppConst.TianMeiFakeConfig.f28924c);
        this.f29164f = this.f29159a.mo3211a(b.m3155a());
        this.f29164f.mo3176a(new Callback() { // from class: com.hex.wanshiwu.v2.core.glide.tianmei_fake.TianMeiFakeStreamFetcher.1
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
                TianMeiFakeStreamFetcher.this.f29163e = response.m3134a();
                try {
                    if (response.m3127f()) {
                        dataCallback.mo32635a((DataFetcher.DataCallback) response.m3134a().m3104a());
                    }
                } catch (Exception e) {
                    dataCallback.mo32636a(e);
                }
            }
        });
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    /* renamed from: b */
    public void mo14517b() {
        try {
            if (this.f29162d != null) {
                this.f29162d.close();
            }
        } catch (IOException unused) {
        }
        ResponseBody responseBody = this.f29163e;
        if (responseBody != null) {
            responseBody.close();
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cancel() {
        Call call = this.f29164f;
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
