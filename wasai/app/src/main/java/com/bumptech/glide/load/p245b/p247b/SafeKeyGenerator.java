package com.bumptech.glide.load.p245b.p247b;

import android.support.p025v4.p033f.C0357k;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.p241g.C2724g;
import com.bumptech.glide.p241g.C2725j;
import com.bumptech.glide.p241g.C2726k;
import com.bumptech.glide.p241g.p242a.FactoryPools;
import com.bumptech.glide.p241g.p242a.StateVerifier;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: com.bumptech.glide.load.b.b.j */
/* loaded from: classes.dex */
public class SafeKeyGenerator {

    /* renamed from: a */
    private final C2724g<Key, String> f13848a = new C2724g<>(1000);

    /* renamed from: b */
    private final C0357k.AbstractC0358a<C2772a> f13849b = FactoryPools.m11253a(10, new FactoryPools.AbstractC2716a<C2772a>() { // from class: com.bumptech.glide.load.b.b.j.1
        /* renamed from: a */
        public C2772a mo10805b() {
            try {
                return new C2772a(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
        }
    });

    /* renamed from: a */
    public String m10960a(Key gVar) {
        String b;
        synchronized (this.f13848a) {
            b = this.f13848a.m11221b(gVar);
        }
        if (b == null) {
            b = m10959b(gVar);
        }
        synchronized (this.f13848a) {
            this.f13848a.m11220b(gVar, b);
        }
        return b;
    }

    /* renamed from: b */
    private String m10959b(Key gVar) {
        C2772a aVar = (C2772a) C2725j.m11214a(this.f13849b.mo11247a());
        try {
            gVar.updateDiskCacheKey(aVar.f13851a);
            return C2726k.m11197a(aVar.f13851a.digest());
        } finally {
            this.f13849b.mo11246a(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SafeKeyGenerator.java */
    /* renamed from: com.bumptech.glide.load.b.b.j$a */
    /* loaded from: classes.dex */
    public static final class C2772a implements FactoryPools.AbstractC2718c {

        /* renamed from: a */
        final MessageDigest f13851a;

        /* renamed from: b */
        private final StateVerifier f13852b = StateVerifier.m11240a();

        C2772a(MessageDigest messageDigest) {
            this.f13851a = messageDigest;
        }

        @Override // com.bumptech.glide.p241g.p242a.FactoryPools.AbstractC2718c
        /* renamed from: e_ */
        public StateVerifier mo10807e_() {
            return this.f13852b;
        }
    }
}
