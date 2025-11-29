package com.niming.framework.image;

import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import com.blankj.utilcode.util.LogUtils;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.p142a.DataFetcher;
import com.bumptech.glide.load.p144b.GlideUrl;
import com.bumptech.glide.util.ContentLengthInputStream;
import com.lzy.okgo.model.HttpHeaders;
import com.niming.framework.p291a.AESImageUtils;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import okhttp3.AbstractC7499e;
import okhttp3.AbstractC7501f;
import okhttp3.C7478ab;
import okhttp3.C7483ad;
import okhttp3.ResponseBody;

/* renamed from: com.niming.framework.image.e */
/* loaded from: classes2.dex */
public class OkHttpStreamFetcher implements DataFetcher<InputStream>, AbstractC7501f {

    /* renamed from: c */
    private static final String f28776c = "OkHttpFetcher";

    /* renamed from: a */
    InputStream f28777a;

    /* renamed from: b */
    ResponseBody f28778b;

    /* renamed from: d */
    private final AbstractC7499e.AbstractC7500a f28779d;

    /* renamed from: e */
    private final GlideUrl f28780e;

    /* renamed from: f */
    private volatile AbstractC7499e f28781f;

    /* renamed from: g */
    private DataFetcher.AbstractC2044a<? super InputStream> f28782g;

    public OkHttpStreamFetcher(AbstractC7499e.AbstractC7500a aVar, GlideUrl gVar) {
        this.f28779d = aVar;
        this.f28780e = gVar;
    }

    @Override // com.bumptech.glide.load.p142a.DataFetcher
    /* renamed from: a */
    public void mo11776a(Priority priority, DataFetcher.AbstractC2044a<? super InputStream> aVar) {
        C7478ab.C7479a a = new C7478ab.C7479a().m1878a(this.f28780e.m28350b());
        for (Map.Entry<String, String> entry : this.f28780e.m28349c().entrySet()) {
            a.m1868b(entry.getKey(), entry.getValue());
        }
        a.m1868b(HttpHeaders.HEAD_KEY_ACCEPT_ENCODING, "gzip,deflate");
        C7478ab d = a.m1864d();
        this.f28782g = aVar;
        this.f28781f = this.f28779d.mo908a(d);
        if (Build.VERSION.SDK_INT != 26) {
            this.f28781f.mo1745a(this);
            return;
        }
        try {
            mo1214a(this.f28781f, this.f28781f.mo1744b());
        } catch (IOException e) {
            mo1215a(this.f28781f, e);
        } catch (ClassCastException e2) {
            mo1215a(this.f28781f, new IOException("Workaround for framework bug on O", e2));
        }
    }

    @Override // okhttp3.AbstractC7501f
    /* renamed from: a */
    public void mo1215a(AbstractC7499e eVar, IOException iOException) {
        if (Log.isLoggable(f28776c, 3)) {
            Log.d(f28776c, "OkHttp failed to obtain result", iOException);
        }
        this.f28782g.mo27926a((Exception) iOException);
    }

    @Override // okhttp3.AbstractC7501f
    /* renamed from: a */
    public void mo1214a(AbstractC7499e eVar, C7483ad adVar) throws IOException {
        this.f28778b = adVar.m1846h();
        if (adVar.m1850d()) {
            this.f28777a = ContentLengthInputStream.m27352a(this.f28778b.m1813e(), this.f28778b.mo1570b());
            String vVar = adVar.m1857a().m1892a().toString();
            LogUtils.m31413b("response.request = " + vVar);
            if (vVar.endsWith(".ceb")) {
                this.f28782g.mo27925a((DataFetcher.AbstractC2044a<? super InputStream>) AESImageUtils.m12198b(this.f28777a));
                return;
            }
            LogUtils.m31413b("url = " + vVar);
            this.f28782g.mo27925a((DataFetcher.AbstractC2044a<? super InputStream>) this.f28777a);
            return;
        }
        LogUtils.m31413b("失败 url = " + this.f28780e);
        this.f28782g.mo27926a((Exception) new HttpException(adVar.m1849e(), adVar.m1851c()));
    }

    @Override // com.bumptech.glide.load.p142a.DataFetcher
    /* renamed from: b */
    public void mo11775b() {
        try {
            if (this.f28777a != null) {
                this.f28777a.close();
            }
        } catch (IOException unused) {
        }
        ResponseBody aeVar = this.f28778b;
        if (aeVar != null) {
            aeVar.close();
        }
        this.f28782g = null;
    }

    @Override // com.bumptech.glide.load.p142a.DataFetcher
    /* renamed from: c */
    public void mo11774c() {
        AbstractC7499e eVar = this.f28781f;
        if (eVar != null) {
            eVar.mo1743c();
        }
    }

    @Override // com.bumptech.glide.load.p142a.DataFetcher
    @NonNull
    /* renamed from: a */
    public Class<InputStream> mo11777a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.p142a.DataFetcher
    @NonNull
    /* renamed from: d */
    public DataSource mo11773d() {
        return DataSource.REMOTE;
    }
}
