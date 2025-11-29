package com.limit.cache.cache;

import android.util.Base64;
import com.basics.frame.bean.ImageModel;
import com.bumptech.glide.EnumC3430h;
import com.bumptech.glide.load.C3510e;
import com.bumptech.glide.load.EnumC3477a;
import com.bumptech.glide.load.data.AbstractC3485d;
import com.bumptech.glide.p296t.C3928c;
import com.bumptech.glide.p296t.C3938j;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import p063c.p089d.p090a.p093l.C1441g;
import p063c.p089d.p090a.p093l.C1464y;
import p448h.AbstractC7291e;
import p448h.AbstractC7295f;
import p448h.AbstractC7296f0;
import p448h.C7281c0;
import p448h.C7293e0;

/* renamed from: com.limit.cache.cache.e */
/* loaded from: classes.dex */
public class C5340e implements AbstractC3485d<InputStream>, AbstractC7295f {

    /* renamed from: a */
    private final AbstractC7291e.AbstractC7292a f20720a;

    /* renamed from: b */
    private final ImageModel f20721b;

    /* renamed from: c */
    private InputStream f20722c;

    /* renamed from: d */
    private AbstractC7296f0 f20723d;

    /* renamed from: e */
    private AbstractC3485d.AbstractC3486a<? super InputStream> f20724e;

    /* renamed from: f */
    private volatile AbstractC7291e f20725f;

    public C5340e(AbstractC7291e.AbstractC7292a abstractC7292a, ImageModel imageModel) {
        this.f20720a = abstractC7292a;
        this.f20721b = imageModel;
    }

    @Override // com.bumptech.glide.load.data.AbstractC3485d
    /* renamed from: a */
    public Class<InputStream> mo12949a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.AbstractC3485d
    /* renamed from: b */
    public void mo12954b() {
        try {
            InputStream inputStream = this.f20722c;
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (IOException unused) {
        }
        AbstractC7296f0 abstractC7296f0 = this.f20723d;
        if (abstractC7296f0 != null) {
            abstractC7296f0.close();
        }
        this.f20724e = null;
    }

    @Override // p448h.AbstractC7295f
    /* renamed from: c */
    public void mo20817c(AbstractC7291e abstractC7291e, C7293e0 c7293e0) {
        this.f20723d = c7293e0.mo25253b();
        try {
            if (!c7293e0.mo25244J()) {
                this.f20724e.mo12965c(new C3510e(c7293e0.mo25245K(), c7293e0.mo25238C()));
            } else if (!C1464y.m7456i(this.f20721b.getUrl())) {
                this.f20724e.mo12966d(new ByteArrayInputStream(Base64.decode(this.f20723d.string(), 0)));
            } else {
                InputStream m17415d = C3928c.m17415d(this.f20723d.byteStream(), ((AbstractC7296f0) C3938j.m17439d(this.f20723d)).contentLength());
                this.f20722c = m17415d;
                this.f20724e.mo12966d(m17415d);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.bumptech.glide.load.data.AbstractC3485d
    public void cancel() {
        AbstractC7291e abstractC7291e = this.f20725f;
        if (abstractC7291e != null) {
            abstractC7291e.cancel();
        }
    }

    @Override // p448h.AbstractC7295f
    /* renamed from: d */
    public void mo20818d(AbstractC7291e abstractC7291e, IOException iOException) {
        C1441g.m7354b("OkHttpFetcher", "OkHttp failed to obtain result" + iOException.toString());
        this.f20724e.mo12965c(iOException);
    }

    @Override // com.bumptech.glide.load.data.AbstractC3485d
    /* renamed from: e */
    public void mo12958e(EnumC3430h enumC3430h, AbstractC3485d.AbstractC3486a<? super InputStream> abstractC3486a) {
        C7281c0 mo25195a = new C7281c0.C7282a().mo25203i(this.f20721b.getUrl()).mo25195a();
        this.f20724e = abstractC3486a;
        this.f20725f = this.f20720a.mo25087a(mo25195a);
        this.f20725f.mo25235V(this);
    }

    @Override // com.bumptech.glide.load.data.AbstractC3485d
    public EnumC3477a getDataSource() {
        return EnumC3477a.REMOTE;
    }
}
