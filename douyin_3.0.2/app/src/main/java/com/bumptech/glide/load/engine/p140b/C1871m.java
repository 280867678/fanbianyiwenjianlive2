package com.bumptech.glide.load.engine.p140b;

import androidx.annotation.NonNull;
import androidx.core.p029h.C0414h;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.util.C1994h;
import com.bumptech.glide.util.C1995k;
import com.bumptech.glide.util.C1996l;
import com.bumptech.glide.util.p150a.FactoryPools;
import com.bumptech.glide.util.p150a.StateVerifier;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: SafeKeyGenerator.java */
/* renamed from: com.bumptech.glide.load.engine.b.m */
/* loaded from: classes.dex */
public class C1871m {

    /* renamed from: a */
    private final C1994h<Key, String> f11794a = new C1994h<>(1000);

    /* renamed from: b */
    private final C0414h.AbstractC0415a<C1873a> f11795b = FactoryPools.m24240b(10, new FactoryPools.AbstractC1985a<C1873a>() { // from class: com.bumptech.glide.load.engine.b.m.1
        /* renamed from: a */
        public C1873a mo24237b() {
            try {
                return new C1873a(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
        }
    });

    /* renamed from: a */
    public String m24988a(Key cVar) {
        String c;
        synchronized (this.f11794a) {
            c = this.f11794a.m24197c(cVar);
        }
        if (c == null) {
            c = m24987b(cVar);
        }
        synchronized (this.f11794a) {
            this.f11794a.m24199b(cVar, c);
        }
        return c;
    }

    /* renamed from: b */
    private String m24987b(Key cVar) {
        C1873a aVar = (C1873a) C1995k.m24189a(this.f11795b.mo24236a());
        try {
            cVar.updateDiskCacheKey(aVar.f11797a);
            return C1996l.m24171a(aVar.f11797a.digest());
        } finally {
            this.f11795b.mo24235a(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SafeKeyGenerator.java */
    /* renamed from: com.bumptech.glide.load.engine.b.m$a */
    /* loaded from: classes.dex */
    public static final class C1873a implements FactoryPools.AbstractC1987c {

        /* renamed from: a */
        final MessageDigest f11797a;

        /* renamed from: b */
        private final StateVerifier f11798b = StateVerifier.m24226a();

        C1873a(MessageDigest messageDigest) {
            this.f11797a = messageDigest;
        }

        @Override // com.bumptech.glide.util.p150a.FactoryPools.AbstractC1987c
        @NonNull
        /* renamed from: e_ */
        public StateVerifier mo24234e_() {
            return this.f11798b;
        }
    }
}
