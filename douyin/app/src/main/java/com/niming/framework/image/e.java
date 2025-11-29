package com.niming.framework.image;

import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import com.blankj.utilcode.util.LogUtils;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.j.d;
import com.bumptech.glide.load.k.g;
import com.bumptech.glide.util.c;
import com.lzy.okgo.model.HttpHeaders;
import com.niming.framework.b.a;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import okhttp3.b0;
import okhttp3.d0;
import okhttp3.e;
import okhttp3.e0;
import okhttp3.f;

/* compiled from: OkHttpStreamFetcher.java */
/* loaded from: classes2.dex */
public class e implements d<InputStream>, f {
    private static final String u0 = "OkHttpFetcher";
    private final e.a o0;
    private final g p0;
    InputStream q0;
    e0 r0;
    private volatile okhttp3.e s0;
    private d.a<? super InputStream> t0;

    public e(e.a aVar, g gVar) {
        this.o0 = aVar;
        this.p0 = gVar;
    }

    @Override // com.bumptech.glide.load.j.d
    public void a(Priority priority, d.a<? super InputStream> aVar) {
        b0.a b2 = new b0.a().b(this.p0.c());
        for (Map.Entry<String, String> entry : this.p0.b().entrySet()) {
            b2.a(entry.getKey(), entry.getValue());
        }
        b2.a(HttpHeaders.HEAD_KEY_ACCEPT_ENCODING, "gzip,deflate");
        b0 a2 = b2.a();
        this.t0 = aVar;
        this.s0 = this.o0.a(a2);
        if (Build.VERSION.SDK_INT != 26) {
            this.s0.a(this);
            return;
        }
        try {
            a(this.s0, this.s0.b());
        } catch (IOException e) {
            a(this.s0, e);
        } catch (ClassCastException e2) {
            a(this.s0, new IOException("Workaround for framework bug on O", e2));
        }
    }

    @Override // com.bumptech.glide.load.j.d
    public void b() {
        try {
            if (this.q0 != null) {
                this.q0.close();
            }
        } catch (IOException unused) {
        }
        e0 e0Var = this.r0;
        if (e0Var != null) {
            e0Var.close();
        }
        this.t0 = null;
    }

    @Override // com.bumptech.glide.load.j.d
    @NonNull
    public DataSource c() {
        return DataSource.REMOTE;
    }

    @Override // com.bumptech.glide.load.j.d
    public void cancel() {
        okhttp3.e eVar = this.s0;
        if (eVar != null) {
            eVar.cancel();
        }
    }

    @Override // okhttp3.f
    public void a(okhttp3.e eVar, IOException iOException) {
        if (Log.isLoggable(u0, 3)) {
            Log.d(u0, "OkHttp failed to obtain result", iOException);
        }
        this.t0.a((Exception) iOException);
    }

    @Override // okhttp3.f
    public void a(okhttp3.e eVar, d0 d0Var) throws IOException {
        this.r0 = d0Var.Q();
        if (d0Var.Y()) {
            this.q0 = c.a(this.r0.Q(), this.r0.T());
            String vVar = d0Var.f0().h().toString();
            LogUtils.b("response.request = " + vVar);
            if (vVar.endsWith(".ceb")) {
                this.t0.a((d.a<? super InputStream>) a.a(this.q0));
                return;
            }
            LogUtils.b("url = " + vVar);
            this.t0.a((d.a<? super InputStream>) this.q0);
            return;
        }
        LogUtils.b("失败 url = " + this.p0);
        this.t0.a((Exception) new HttpException(d0Var.Z(), d0Var.U()));
    }

    @Override // com.bumptech.glide.load.j.d
    @NonNull
    public Class<InputStream> a() {
        return InputStream.class;
    }
}
