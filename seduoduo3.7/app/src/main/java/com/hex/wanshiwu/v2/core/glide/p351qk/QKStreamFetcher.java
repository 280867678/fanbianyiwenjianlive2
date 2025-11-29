package com.hex.wanshiwu.v2.core.glide.p351qk;

import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.DataFetcher;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* renamed from: com.hex.wanshiwu.v2.core.glide.qk.QKStreamFetcher */
/* loaded from: classes2.dex */
public class QKStreamFetcher implements DataFetcher<ByteBuffer> {

    /* renamed from: a */
    public final Call.Factory f29139a;

    /* renamed from: b */
    public final String f29140b;

    /* renamed from: c */
    public final String f29141c;

    /* renamed from: d */
    public InputStream f29142d;

    /* renamed from: e */
    public ResponseBody f29143e;

    /* renamed from: f */
    public volatile Call f29144f;

    public QKStreamFetcher(Call.Factory factory, String str) {
        this.f29139a = factory;
        this.f29140b = str;
        this.f29141c = str;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    /* renamed from: a */
    public void mo14518a(Priority priority, final DataFetcher.DataCallback<? super ByteBuffer> dataCallback) {
        this.f29144f = this.f29139a.mo3211a(new Request.Builder().m3147b(this.f29141c).m3155a());
        this.f29144f.mo3176a(new Callback() { // from class: com.hex.wanshiwu.v2.core.glide.qk.QKStreamFetcher.1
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
                byte[] bArr;
                QKStreamFetcher.this.f29143e = response.m3134a();
                try {
                    if (response.m3127f()) {
                        QKStreamFetcher.this.f29143e.mo224e();
                        bArr = QKImageUtil.m14550a(QKStreamFetcher.this.f29143e.m3096h());
                    } else {
                        if (Log.isLoggable("OkHttpFetcher", 3)) {
                            Log.d("OkHttpFetcher", "OkHttp got error response: " + response.m3130c() + ", " + response.m3126g());
                        }
                        bArr = null;
                    }
                    dataCallback.mo32635a((DataFetcher.DataCallback) ByteBuffer.wrap(bArr));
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
            if (this.f29142d != null) {
                this.f29142d.close();
            }
        } catch (IOException unused) {
        }
        ResponseBody responseBody = this.f29143e;
        if (responseBody != null) {
            responseBody.close();
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cancel() {
        Call call = this.f29144f;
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
