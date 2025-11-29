package com.hex.wanshiwu.v2.core.glide.p348hx;

import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.DataFetcher;
import com.hex.wanshiwu.v2.nidongde.hongxing.util.HXImgUtil;
import java.io.IOException;
import java.nio.ByteBuffer;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* renamed from: com.hex.wanshiwu.v2.core.glide.hx.HXStreamFetcher */
/* loaded from: classes2.dex */
public class HXStreamFetcher implements DataFetcher<ByteBuffer> {

    /* renamed from: a */
    public final Call.Factory f29066a;

    /* renamed from: b */
    public final String f29067b;

    /* renamed from: c */
    public final String f29068c;

    /* renamed from: d */
    public String f29069d;

    /* renamed from: e */
    public ResponseBody f29070e;

    /* renamed from: f */
    public volatile Call f29071f;

    public HXStreamFetcher(Call.Factory factory, String str) {
        this.f29066a = factory;
        this.f29067b = str;
        this.f29068c = str;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    /* renamed from: a */
    public void mo14518a(Priority priority, final DataFetcher.DataCallback<? super ByteBuffer> dataCallback) {
        this.f29071f = this.f29066a.mo3211a(new Request.Builder().m3147b(this.f29068c).m3155a());
        this.f29071f.mo3176a(new Callback() { // from class: com.hex.wanshiwu.v2.core.glide.hx.HXStreamFetcher.1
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
                HXStreamFetcher.this.f29070e = response.m3134a();
                try {
                    if (response.m3127f()) {
                        HXStreamFetcher.this.f29069d = HXStreamFetcher.this.f29070e.m3096h();
                    } else if (Log.isLoggable("OkHttpFetcher", 3)) {
                        Log.d("OkHttpFetcher", "OkHttp got error response: " + response.m3130c() + ", " + response.m3126g());
                    }
                    dataCallback.mo32635a((DataFetcher.DataCallback) ByteBuffer.wrap(HXImgUtil.m13299a(HXStreamFetcher.this.f29069d)));
                } catch (Exception e) {
                    dataCallback.mo32636a(e);
                }
            }
        });
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    /* renamed from: b */
    public void mo14517b() {
        ResponseBody responseBody = this.f29070e;
        if (responseBody != null) {
            responseBody.close();
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cancel() {
        Call call = this.f29071f;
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
