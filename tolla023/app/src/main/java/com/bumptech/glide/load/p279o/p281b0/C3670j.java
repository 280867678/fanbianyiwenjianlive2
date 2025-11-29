package com.bumptech.glide.load.p279o.p281b0;

import com.bumptech.glide.load.AbstractC3610g;
import com.bumptech.glide.p300t.C4025g;
import com.bumptech.glide.p300t.C4029j;
import com.bumptech.glide.p300t.C4030k;
import com.bumptech.glide.p300t.p301l.AbstractC4041c;
import com.bumptech.glide.p300t.p301l.C4032a;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p006b.p028g.p037k.AbstractC1086e;

/* renamed from: com.bumptech.glide.load.o.b0.j */
/* loaded from: classes.dex */
public class C3670j {

    /* renamed from: a */
    private final C4025g<AbstractC3610g, String> f14355a = new C4025g<>(1000);

    /* renamed from: b */
    private final AbstractC1086e<C3672b> f14356b = C4032a.m13844d(10, new C3671a());

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.o.b0.j$a */
    /* loaded from: classes.dex */
    public class C3671a implements C4032a.AbstractC4036d<C3672b> {
        C3671a() {
            C3670j.this = r1;
        }

        @Override // com.bumptech.glide.p300t.p301l.C4032a.AbstractC4036d
        /* renamed from: a */
        public C3672b create() {
            try {
                return new C3672b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.o.b0.j$b */
    /* loaded from: classes.dex */
    public static final class C3672b implements C4032a.AbstractC4038f {

        /* renamed from: a */
        final MessageDigest f14358a;

        /* renamed from: b */
        private final AbstractC4041c f14359b = AbstractC4041c.m13831a();

        C3672b(MessageDigest messageDigest) {
            this.f14358a = messageDigest;
        }

        @Override // com.bumptech.glide.p300t.p301l.C4032a.AbstractC4038f
        /* renamed from: b */
        public AbstractC4041c mo13837b() {
            return this.f14359b;
        }
    }

    /* renamed from: a */
    private String m14722a(AbstractC3610g abstractC3610g) {
        C3672b c3672b = (C3672b) C4029j.m13872d(this.f14356b.mo13838b());
        try {
            abstractC3610g.updateDiskCacheKey(c3672b.f14358a);
            return C4030k.m13848w(c3672b.f14358a.digest());
        } finally {
            this.f14356b.mo13839a(c3672b);
        }
    }

    /* renamed from: b */
    public String m14721b(AbstractC3610g abstractC3610g) {
        String m13885g;
        synchronized (this.f14355a) {
            m13885g = this.f14355a.m13885g(abstractC3610g);
        }
        if (m13885g == null) {
            m13885g = m14722a(abstractC3610g);
        }
        synchronized (this.f14355a) {
            this.f14355a.m13881k(abstractC3610g, m13885g);
        }
        return m13885g;
    }
}
