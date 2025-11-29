package com.hex.wanshiwu.v2.core.glide.youshou;

import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.DataFetcher;
import com.hex.wanshiwu.v2.nidongde.youshou.util.YouShouDecryptUtil;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* renamed from: com.hex.wanshiwu.v2.core.glide.youshou.YouShouStreamFetcher */
/* loaded from: classes2.dex */
public class YouShouStreamFetcher implements DataFetcher<ByteBuffer> {

    /* renamed from: a */
    public final Call.Factory f29193a;

    /* renamed from: b */
    public final String f29194b;

    /* renamed from: c */
    public InputStream f29195c;

    /* renamed from: d */
    public ResponseBody f29196d;

    /* renamed from: e */
    public volatile Call f29197e;

    public YouShouStreamFetcher(Call.Factory factory, String str) {
        this.f29193a = factory;
        this.f29194b = str;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    /* renamed from: a */
    public void mo14518a(Priority priority, final DataFetcher.DataCallback<? super ByteBuffer> dataCallback) {
        this.f29197e = this.f29193a.mo3211a(new Request.Builder().m3147b(this.f29194b).m3155a());
        this.f29197e.mo3176a(new Callback() { // from class: com.hex.wanshiwu.v2.core.glide.youshou.YouShouStreamFetcher.1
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
                try {
                    dataCallback.mo32635a((DataFetcher.DataCallback) ByteBuffer.wrap(YouShouDecryptUtil.m9456a(response.m3134a().m3096h())));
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
            if (this.f29195c != null) {
                this.f29195c.close();
            }
        } catch (IOException unused) {
        }
        ResponseBody responseBody = this.f29196d;
        if (responseBody != null) {
            responseBody.close();
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cancel() {
        Call call = this.f29197e;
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
