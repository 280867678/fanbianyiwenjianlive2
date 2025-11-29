package com.limit.cache.cache;

import android.util.Base64;
import com.basics.frame.bean.ImageModel;
import com.bumptech.glide.EnumC3448h;
import com.bumptech.glide.load.C3528e;
import com.bumptech.glide.load.EnumC3495a;
import com.bumptech.glide.load.data.AbstractC3503d;
import com.bumptech.glide.p295t.C3946c;
import com.bumptech.glide.p295t.C3956j;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import p063c.p089d.p090a.p093l.C1459g;
import p063c.p089d.p090a.p093l.C1482y;
import p446h.AbstractC7318e;
import p446h.AbstractC7322f;
import p446h.AbstractC7323f0;
import p446h.C7308c0;
import p446h.C7320e0;

/* renamed from: com.limit.cache.cache.e */
/* loaded from: classes.dex */
public class C5365e implements AbstractC3503d<InputStream>, AbstractC7322f {

    /* renamed from: a */
    private final AbstractC7318e.AbstractC7319a f22873a;

    /* renamed from: b */
    private final ImageModel f22874b;

    /* renamed from: c */
    private InputStream f22875c;

    /* renamed from: d */
    private AbstractC7323f0 f22876d;

    /* renamed from: e */
    private AbstractC3503d.AbstractC3504a<? super InputStream> f22877e;

    /* renamed from: f */
    private volatile AbstractC7318e f22878f;

    public C5365e(AbstractC7318e.AbstractC7319a abstractC7319a, ImageModel imageModel) {
        this.f22873a = abstractC7319a;
        this.f22874b = imageModel;
    }

    @Override // com.bumptech.glide.load.data.AbstractC3503d
    /* renamed from: a */
    public Class<InputStream> mo7547a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.AbstractC3503d
    /* renamed from: b */
    public void mo7546b() {
        try {
            InputStream inputStream = this.f22875c;
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (IOException unused) {
        }
        AbstractC7323f0 abstractC7323f0 = this.f22876d;
        if (abstractC7323f0 != null) {
            abstractC7323f0.close();
        }
        this.f22877e = null;
    }

    @Override // p446h.AbstractC7322f
    /* renamed from: c */
    public void mo323c(AbstractC7318e abstractC7318e, C7320e0 c7320e0) {
        this.f22876d = c7320e0.m1604b();
        try {
            if (!c7320e0.m1613J()) {
                this.f22877e.mo13592c(new C3528e(c7320e0.m1612K(), c7320e0.m1620C()));
            } else if (!C1482y.m20589i(this.f22874b.getUrl())) {
                this.f22877e.mo13591d(new ByteArrayInputStream(Base64.decode(this.f22876d.string(), 0)));
            } else {
                InputStream m12985d = C3946c.m12985d(this.f22876d.byteStream(), ((AbstractC7323f0) C3956j.m12961d(this.f22876d)).contentLength());
                this.f22875c = m12985d;
                this.f22877e.mo13591d(m12985d);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.bumptech.glide.load.data.AbstractC3503d
    public void cancel() {
        AbstractC7318e abstractC7318e = this.f22878f;
        if (abstractC7318e != null) {
            abstractC7318e.cancel();
        }
    }

    @Override // p446h.AbstractC7322f
    /* renamed from: d */
    public void mo322d(AbstractC7318e abstractC7318e, IOException iOException) {
        C1459g.m20686b("OkHttpFetcher", "OkHttp failed to obtain result" + iOException.toString());
        this.f22877e.mo13592c(iOException);
    }

    @Override // com.bumptech.glide.load.data.AbstractC3503d
    /* renamed from: e */
    public void mo7545e(EnumC3448h enumC3448h, AbstractC3503d.AbstractC3504a<? super InputStream> abstractC3504a) {
        C7308c0 m1662a = new C7308c0.C7309a().m1654i(this.f22874b.getUrl()).m1662a();
        this.f22877e = abstractC3504a;
        this.f22878f = this.f22873a.mo1622a(m1662a);
        this.f22878f.mo1336V(this);
    }

    @Override // com.bumptech.glide.load.data.AbstractC3503d
    public EnumC3495a getDataSource() {
        return EnumC3495a.REMOTE;
    }
}
