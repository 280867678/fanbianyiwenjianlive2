package com.bumptech.glide.load.engine.p147b;

import androidx.annotation.NonNull;
import androidx.core.p032h.C0534h;
import com.bumptech.glide.load.AbstractC2119c;
import com.bumptech.glide.util.C2279h;
import com.bumptech.glide.util.C2280k;
import com.bumptech.glide.util.C2281l;
import com.bumptech.glide.util.p157a.FactoryPools;
import com.bumptech.glide.util.p157a.StateVerifier;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: SafeKeyGenerator.java */
/* renamed from: com.bumptech.glide.load.engine.b.m */
/* loaded from: classes.dex */
public class C2156m {

    /* renamed from: a */
    private final C2279h<AbstractC2119c, String> f13538a = new C2279h<>(1000);

    /* renamed from: b */
    private final C0534h.AbstractC0535a<C2158a> f13539b = FactoryPools.m27373b(10, new FactoryPools.AbstractC2270a<C2158a>() { // from class: com.bumptech.glide.load.engine.b.m.1
        /* renamed from: a */
        public C2158a mo27370b() {
            try {
                return new C2158a(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
        }
    });

    /* renamed from: a */
    public String m28121a(AbstractC2119c cVar) {
        String c;
        synchronized (this.f13538a) {
            c = this.f13538a.m27330c(cVar);
        }
        if (c == null) {
            c = m28120b(cVar);
        }
        synchronized (this.f13538a) {
            this.f13538a.m27332b(cVar, c);
        }
        return c;
    }

    /* renamed from: b */
    private String m28120b(AbstractC2119c cVar) {
        C2158a aVar = (C2158a) C2280k.m27322a(this.f13539b.mo27369a());
        try {
            cVar.updateDiskCacheKey(aVar.f13541a);
            return C2281l.m27304a(aVar.f13541a.digest());
        } finally {
            this.f13539b.mo27368a(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SafeKeyGenerator.java */
    /* renamed from: com.bumptech.glide.load.engine.b.m$a */
    /* loaded from: classes.dex */
    public static final class C2158a implements FactoryPools.AbstractC2272c {

        /* renamed from: a */
        final MessageDigest f13541a;

        /* renamed from: b */
        private final StateVerifier f13542b = StateVerifier.m27359a();

        C2158a(MessageDigest messageDigest) {
            this.f13541a = messageDigest;
        }

        @Override // com.bumptech.glide.util.p157a.FactoryPools.AbstractC2272c
        @NonNull
        /* renamed from: d_ */
        public StateVerifier mo27367d_() {
            return this.f13542b;
        }
    }
}
