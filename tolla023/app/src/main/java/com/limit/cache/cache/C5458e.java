package com.limit.cache.cache;

import android.util.Base64;
import com.basics.frame.bean.ImageModel;
import com.bumptech.glide.EnumC3521h;
import com.bumptech.glide.load.C3601e;
import com.bumptech.glide.load.EnumC3568a;
import com.bumptech.glide.load.data.AbstractC3576d;
import com.bumptech.glide.p300t.C4019c;
import com.bumptech.glide.p300t.C4029j;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import p063c.p089d.p090a.p093l.C1465a0;
import p063c.p089d.p090a.p093l.C1474g;
import p451h.AbstractC7661e;
import p451h.AbstractC7665f;
import p451h.AbstractC7666f0;
import p451h.C7651c0;
import p451h.C7663e0;

/* renamed from: com.limit.cache.cache.e */
/* loaded from: classes.dex */
public class C5458e implements AbstractC3576d<InputStream>, AbstractC7665f {

    /* renamed from: a */
    private final AbstractC7661e.AbstractC7662a f23148a;

    /* renamed from: b */
    private final ImageModel f23149b;

    /* renamed from: c */
    private InputStream f23150c;

    /* renamed from: d */
    private AbstractC7666f0 f23151d;

    /* renamed from: e */
    private AbstractC3576d.AbstractC3577a<? super InputStream> f23152e;

    /* renamed from: f */
    private volatile AbstractC7661e f23153f;

    public C5458e(AbstractC7661e.AbstractC7662a abstractC7662a, ImageModel imageModel) {
        this.f23148a = abstractC7662a;
        this.f23149b = imageModel;
    }

    @Override // com.bumptech.glide.load.data.AbstractC3576d
    /* renamed from: a */
    public Class<InputStream> mo8356a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.AbstractC3576d
    /* renamed from: b */
    public void mo8355b() {
        try {
            InputStream inputStream = this.f23150c;
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (IOException unused) {
        }
        AbstractC7666f0 abstractC7666f0 = this.f23151d;
        if (abstractC7666f0 != null) {
            abstractC7666f0.close();
        }
        this.f23152e = null;
    }

    @Override // p451h.AbstractC7665f
    /* renamed from: c */
    public void mo355c(AbstractC7661e abstractC7661e, C7663e0 c7663e0) {
        this.f23151d = c7663e0.m1715b();
        try {
            if (!c7663e0.m1724L()) {
                this.f23152e.mo14503c(new C3601e(c7663e0.m1723M(), c7663e0.m1731E()));
            } else if (!C1465a0.m21721j(this.f23149b.getUrl())) {
                this.f23152e.mo14502d(new ByteArrayInputStream(Base64.decode(this.f23151d.string(), 0)));
            } else {
                InputStream m13896d = C4019c.m13896d(this.f23151d.byteStream(), ((AbstractC7666f0) C4029j.m13872d(this.f23151d)).contentLength());
                this.f23150c = m13896d;
                this.f23152e.mo14502d(m13896d);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.bumptech.glide.load.data.AbstractC3576d
    public void cancel() {
        AbstractC7661e abstractC7661e = this.f23153f;
        if (abstractC7661e != null) {
            abstractC7661e.cancel();
        }
    }

    @Override // p451h.AbstractC7665f
    /* renamed from: d */
    public void mo354d(AbstractC7661e abstractC7661e, IOException iOException) {
        C1474g.m21707b("OkHttpFetcher", "OkHttp failed to obtain result" + iOException.toString());
        this.f23152e.mo14503c(iOException);
    }

    @Override // com.bumptech.glide.load.data.AbstractC3576d
    /* renamed from: e */
    public void mo8354e(EnumC3521h enumC3521h, AbstractC3576d.AbstractC3577a<? super InputStream> abstractC3577a) {
        C7651c0 m1776a = new C7651c0.C7652a().m1768i(this.f23149b.getUrl()).m1776a();
        this.f23152e = abstractC3577a;
        this.f23153f = this.f23148a.mo1733a(m1776a);
        this.f23153f.mo1436V(this);
    }

    @Override // com.bumptech.glide.load.data.AbstractC3576d
    public EnumC3568a getDataSource() {
        return EnumC3568a.REMOTE;
    }
}
