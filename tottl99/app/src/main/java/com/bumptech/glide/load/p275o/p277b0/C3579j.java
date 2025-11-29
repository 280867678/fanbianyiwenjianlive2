package com.bumptech.glide.load.p275o.p277b0;

import com.bumptech.glide.load.AbstractC3519g;
import com.bumptech.glide.p296t.C3934g;
import com.bumptech.glide.p296t.C3938j;
import com.bumptech.glide.p296t.C3939k;
import com.bumptech.glide.p296t.p297l.AbstractC3950c;
import com.bumptech.glide.p296t.p297l.C3941a;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p006b.p028g.p037k.AbstractC1060e;

/* renamed from: com.bumptech.glide.load.o.b0.j */
/* loaded from: classes.dex */
public class C3579j {

    /* renamed from: a */
    private final C3934g<AbstractC3519g, String> f14176a = new C3934g<>(1000);

    /* renamed from: b */
    private final AbstractC1060e<C3581b> f14177b = C3941a.m17467d(10, new C3580a());

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.o.b0.j$a */
    /* loaded from: classes.dex */
    public class C3580a implements C3941a.AbstractC3945d<C3581b> {
        C3580a() {
            C3579j.this = r1;
        }

        @Override // com.bumptech.glide.p296t.p297l.C3941a.AbstractC3945d
        /* renamed from: a */
        public C3581b create() {
            try {
                return new C3581b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.o.b0.j$b */
    /* loaded from: classes.dex */
    public static final class C3581b implements C3941a.AbstractC3947f {

        /* renamed from: a */
        final MessageDigest f14179a;

        /* renamed from: b */
        private final AbstractC3950c f14180b = AbstractC3950c.m17482a();

        C3581b(MessageDigest messageDigest) {
            this.f14179a = messageDigest;
        }

        @Override // com.bumptech.glide.p296t.p297l.C3941a.AbstractC3947f
        /* renamed from: b */
        public AbstractC3950c mo13105b() {
            return this.f14180b;
        }
    }

    /* renamed from: a */
    private String m16205a(AbstractC3519g abstractC3519g) {
        C3581b c3581b = (C3581b) C3938j.m17439d(this.f14177b.mo5915b());
        try {
            abstractC3519g.updateDiskCacheKey(c3581b.f14179a);
            return C3939k.m17463w(c3581b.f14179a.digest());
        } finally {
            this.f14177b.mo5914a(c3581b);
        }
    }

    /* renamed from: b */
    public String mo13102b(AbstractC3519g abstractC3519g) {
        String mo13727g;
        synchronized (this.f14176a) {
            mo13727g = this.f14176a.mo13727g(abstractC3519g);
        }
        if (mo13727g == null) {
            mo13727g = m16205a(abstractC3519g);
        }
        synchronized (this.f14176a) {
            this.f14176a.mo13729k(abstractC3519g, mo13727g);
        }
        return mo13727g;
    }
}
