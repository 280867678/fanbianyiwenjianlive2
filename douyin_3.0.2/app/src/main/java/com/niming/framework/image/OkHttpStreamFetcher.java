package com.niming.framework.image;

import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import com.blankj.utilcode.util.LogUtils;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.p135a.DataFetcher;
import com.bumptech.glide.load.p137b.GlideUrl;
import com.bumptech.glide.util.ContentLengthInputStream;
import com.lzy.okgo.model.HttpHeaders;
import com.niming.framework.p267a.AESImageUtils;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import okhttp3.AbstractC6431e;
import okhttp3.AbstractC6433f;
import okhttp3.C6410ab;
import okhttp3.C6415ad;
import okhttp3.ResponseBody;

/* renamed from: com.niming.framework.image.e */
/* loaded from: classes2.dex */
public class OkHttpStreamFetcher implements DataFetcher<InputStream>, AbstractC6433f {

    /* renamed from: c */
    private static final String f26566c = "OkHttpFetcher";

    /* renamed from: a */
    InputStream f26567a;

    /* renamed from: b */
    ResponseBody f26568b;

    /* renamed from: d */
    private final AbstractC6431e.AbstractC6432a f26569d;

    /* renamed from: e */
    private final GlideUrl f26570e;

    /* renamed from: f */
    private volatile AbstractC6431e f26571f;

    /* renamed from: g */
    private DataFetcher.AbstractC1760a<? super InputStream> f26572g;

    public OkHttpStreamFetcher(AbstractC6431e.AbstractC6432a aVar, GlideUrl gVar) {
        this.f26569d = aVar;
        this.f26570e = gVar;
    }

    @Override // com.bumptech.glide.load.p135a.DataFetcher
    /* renamed from: a */
    public void mo9396a(Priority priority, DataFetcher.AbstractC1760a<? super InputStream> aVar) {
        C6410ab.C6411a a = new C6410ab.C6411a().m1878a(this.f26570e.m25217b());
        for (Map.Entry<String, String> entry : this.f26570e.m25216c().entrySet()) {
            a.m1868b(entry.getKey(), entry.getValue());
        }
        a.m1868b(HttpHeaders.HEAD_KEY_ACCEPT_ENCODING, "gzip,deflate");
        C6410ab d = a.m1864d();
        this.f26572g = aVar;
        this.f26571f = this.f26569d.mo908a(d);
        if (Build.VERSION.SDK_INT != 26) {
            this.f26571f.mo1745a(this);
            return;
        }
        try {
            mo1214a(this.f26571f, this.f26571f.mo1744b());
        } catch (IOException e) {
            mo1215a(this.f26571f, e);
        } catch (ClassCastException e2) {
            mo1215a(this.f26571f, new IOException("Workaround for framework bug on O", e2));
        }
    }

    @Override // okhttp3.AbstractC6433f
    /* renamed from: a */
    public void mo1215a(AbstractC6431e eVar, IOException iOException) {
        if (Log.isLoggable(f26566c, 3)) {
            Log.d(f26566c, "OkHttp failed to obtain result", iOException);
        }
        this.f26572g.mo24793a((Exception) iOException);
    }

    @Override // okhttp3.AbstractC6433f
    /* renamed from: a */
    public void mo1214a(AbstractC6431e eVar, C6415ad adVar) throws IOException {
        this.f26568b = adVar.m1846h();
        if (adVar.m1850d()) {
            this.f26567a = ContentLengthInputStream.m24219a(this.f26568b.m1813e(), this.f26568b.mo1570b());
            String vVar = adVar.m1857a().m1892a().toString();
            LogUtils.m27671b("response.request = " + vVar);
            if (vVar.endsWith(".ceb")) {
                this.f26572g.mo24792a((DataFetcher.AbstractC1760a<? super InputStream>) AESImageUtils.m9808b(this.f26567a));
                return;
            }
            LogUtils.m27671b("url = " + vVar);
            this.f26572g.mo24792a((DataFetcher.AbstractC1760a<? super InputStream>) this.f26567a);
            return;
        }
        LogUtils.m27671b("失败 url = " + this.f26570e);
        this.f26572g.mo24793a((Exception) new HttpException(adVar.m1849e(), adVar.m1851c()));
    }

    @Override // com.bumptech.glide.load.p135a.DataFetcher
    /* renamed from: b */
    public void mo9395b() {
        try {
            if (this.f26567a != null) {
                this.f26567a.close();
            }
        } catch (IOException unused) {
        }
        ResponseBody aeVar = this.f26568b;
        if (aeVar != null) {
            aeVar.close();
        }
        this.f26572g = null;
    }

    @Override // com.bumptech.glide.load.p135a.DataFetcher
    /* renamed from: c */
    public void mo9394c() {
        AbstractC6431e eVar = this.f26571f;
        if (eVar != null) {
            eVar.mo1743c();
        }
    }

    @Override // com.bumptech.glide.load.p135a.DataFetcher
    @NonNull
    /* renamed from: a */
    public Class<InputStream> mo9397a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.p135a.DataFetcher
    @NonNull
    /* renamed from: d */
    public DataSource mo9393d() {
        return DataSource.REMOTE;
    }
}
