package com.p255hg.android.glide.p256a;

import android.support.annotation.AbstractC0208af;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.util.ContentLengthInputStream;
import com.bumptech.glide.util.Preconditions;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import okhttp3.AbstractC19979ae;
import okhttp3.AbstractC19999e;
import okhttp3.AbstractC20001f;
import okhttp3.C19971ab;
import okhttp3.C19977ad;

/* renamed from: com.hg.android.glide.a.a */
/* loaded from: classes4.dex */
public class C7587a implements DataFetcher<InputStream>, AbstractC20001f {

    /* renamed from: a */
    private final AbstractC19999e.AbstractC20000a f25336a;

    /* renamed from: b */
    private final GlideUrl f25337b;

    /* renamed from: c */
    private InputStream f25338c;

    /* renamed from: d */
    private AbstractC19979ae f25339d;

    /* renamed from: e */
    private DataFetcher.DataCallback<? super InputStream> f25340e;

    /* renamed from: f */
    private volatile AbstractC19999e f25341f;

    public C7587a(AbstractC19999e.AbstractC20000a aVar, GlideUrl glideUrl) {
        this.f25336a = aVar;
        this.f25337b = glideUrl;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void loadData(@AbstractC0208af Priority priority, @AbstractC0208af DataFetcher.DataCallback<? super InputStream> dataCallback) {
        Log.d("Glide", "[OkHttpStreamFetcher.loadData] >>> loadData: " + this.f25337b.toStringUrl());
        C19971ab.C19972a a = new C19971ab.C19972a().m8558a(this.f25337b.toStringUrl());
        for (Map.Entry<String, String> entry : this.f25337b.getHeaders().entrySet()) {
            a.m8548b(entry.getKey(), entry.getValue());
        }
        C19971ab d = a.m8544d();
        this.f25340e = dataCallback;
        this.f25341f = this.f25336a.mo7596a(d);
        this.f25341f.mo8430a(this);
    }

    @Override // okhttp3.AbstractC20001f
    public void onFailure(@AbstractC0208af AbstractC19999e eVar, @AbstractC0208af IOException iOException) {
        this.f25340e.onLoadFailed(iOException);
    }

    @Override // okhttp3.AbstractC20001f
    public void onResponse(@AbstractC0208af AbstractC19999e eVar, @AbstractC0208af C19977ad adVar) {
        this.f25339d = adVar.m8531h();
        if (adVar.m8535d()) {
            this.f25338c = ContentLengthInputStream.obtain(this.f25339d.m8499d(), ((AbstractC19979ae) Preconditions.checkNotNull(this.f25339d)).mo343b());
            this.f25340e.onDataReady(this.f25338c);
            return;
        }
        onFailure(eVar, new HttpException(adVar.m8534e(), adVar.m8536c()));
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cleanup() {
        try {
            if (this.f25338c != null) {
                this.f25338c.close();
            }
        } catch (IOException unused) {
        }
        AbstractC19979ae aeVar = this.f25339d;
        if (aeVar != null) {
            aeVar.close();
        }
        this.f25340e = null;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cancel() {
        AbstractC19999e eVar = this.f25341f;
        if (eVar != null) {
            eVar.mo8428c();
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    @AbstractC0208af
    public Class<InputStream> getDataClass() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    @AbstractC0208af
    public DataSource getDataSource() {
        return DataSource.REMOTE;
    }
}
