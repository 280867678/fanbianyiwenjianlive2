package com.bumptech.glide.load.p274o.p276b0;

import com.bumptech.glide.load.AbstractC3537g;
import com.bumptech.glide.p295t.C3952g;
import com.bumptech.glide.p295t.C3956j;
import com.bumptech.glide.p295t.C3957k;
import com.bumptech.glide.p295t.p296l.AbstractC3968c;
import com.bumptech.glide.p295t.p296l.C3959a;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p006b.p028g.p037k.AbstractC1078e;

/* renamed from: com.bumptech.glide.load.o.b0.j */
/* loaded from: classes.dex */
public class C3597j {

    /* renamed from: a */
    private final C3952g<AbstractC3537g, String> f14182a = new C3952g<>(1000);

    /* renamed from: b */
    private final AbstractC1078e<C3599b> f14183b = C3959a.m12933d(10, new C3598a());

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.o.b0.j$a */
    /* loaded from: classes.dex */
    public class C3598a implements C3959a.AbstractC3963d<C3599b> {
        C3598a() {
            C3597j.this = r1;
        }

        @Override // com.bumptech.glide.p295t.p296l.C3959a.AbstractC3963d
        /* renamed from: a */
        public C3599b create() {
            try {
                return new C3599b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.o.b0.j$b */
    /* loaded from: classes.dex */
    public static final class C3599b implements C3959a.AbstractC3965f {

        /* renamed from: a */
        final MessageDigest f14185a;

        /* renamed from: b */
        private final AbstractC3968c f14186b = AbstractC3968c.m12920a();

        C3599b(MessageDigest messageDigest) {
            this.f14185a = messageDigest;
        }

        @Override // com.bumptech.glide.p295t.p296l.C3959a.AbstractC3965f
        /* renamed from: b */
        public AbstractC3968c mo12926b() {
            return this.f14186b;
        }
    }

    /* renamed from: a */
    private String m13811a(AbstractC3537g abstractC3537g) {
        C3599b c3599b = (C3599b) C3956j.m12961d(this.f14183b.mo12927b());
        try {
            abstractC3537g.updateDiskCacheKey(c3599b.f14185a);
            return C3957k.m12937w(c3599b.f14185a.digest());
        } finally {
            this.f14183b.mo12928a(c3599b);
        }
    }

    /* renamed from: b */
    public String m13810b(AbstractC3537g abstractC3537g) {
        String m12974g;
        synchronized (this.f14182a) {
            m12974g = this.f14182a.m12974g(abstractC3537g);
        }
        if (m12974g == null) {
            m12974g = m13811a(abstractC3537g);
        }
        synchronized (this.f14182a) {
            this.f14182a.m12970k(abstractC3537g, m12974g);
        }
        return m12974g;
    }
}
