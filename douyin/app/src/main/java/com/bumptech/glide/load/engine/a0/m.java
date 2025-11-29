package com.bumptech.glide.load.engine.a0;

import androidx.annotation.NonNull;
import androidx.core.i.h;
import com.bumptech.glide.load.c;
import com.bumptech.glide.util.h;
import com.bumptech.glide.util.k;
import com.bumptech.glide.util.l;
import com.bumptech.glide.util.n.a;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: SafeKeyGenerator.java */
/* loaded from: classes.dex */
public class m {

    /* renamed from: a  reason: collision with root package name */
    private final h<c, String> f3773a = new h<>(1000);

    /* renamed from: b  reason: collision with root package name */
    private final h.a<b> f3774b = com.bumptech.glide.util.n.a.b(10, new a());

    /* compiled from: SafeKeyGenerator.java */
    /* loaded from: classes.dex */
    class a implements a.d<b> {
        a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.bumptech.glide.util.n.a.d
        public b a() {
            try {
                return new b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SafeKeyGenerator.java */
    /* loaded from: classes.dex */
    public static final class b implements a.f {
        final MessageDigest o0;
        private final com.bumptech.glide.util.n.c p0 = com.bumptech.glide.util.n.c.b();

        b(MessageDigest messageDigest) {
            this.o0 = messageDigest;
        }

        @Override // com.bumptech.glide.util.n.a.f
        @NonNull
        public com.bumptech.glide.util.n.c f() {
            return this.p0;
        }
    }

    private String b(c cVar) {
        b bVar = (b) k.a(this.f3774b.a());
        try {
            cVar.updateDiskCacheKey(bVar.o0);
            return l.a(bVar.o0.digest());
        } finally {
            this.f3774b.a(bVar);
        }
    }

    public String a(c cVar) {
        String b2;
        synchronized (this.f3773a) {
            b2 = this.f3773a.b(cVar);
        }
        if (b2 == null) {
            b2 = b(cVar);
        }
        synchronized (this.f3773a) {
            this.f3773a.b(cVar, b2);
        }
        return b2;
    }
}
