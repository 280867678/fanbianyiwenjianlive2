package com.bumptech.glide.load.engine.cache;

import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.util.LruCache;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;
import com.bumptech.glide.util.pool.FactoryPools;
import com.bumptech.glide.util.pool.StateVerifier;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes.dex */
public class SafeKeyGenerator {

    /* renamed from: a */
    public final LruCache<Key, String> f11771a = new LruCache<>(1000);

    /* renamed from: b */
    public final Pools.Pool<PoolableDigestContainer> f11772b = FactoryPools.m32045a(10, new FactoryPools.Factory<PoolableDigestContainer>() { // from class: com.bumptech.glide.load.engine.cache.SafeKeyGenerator.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.bumptech.glide.util.pool.FactoryPools.Factory
        /* renamed from: a */
        public PoolableDigestContainer mo32040a() {
            try {
                return new PoolableDigestContainer(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class PoolableDigestContainer implements FactoryPools.Poolable {

        /* renamed from: a */
        public final MessageDigest f11773a;

        /* renamed from: b */
        public final StateVerifier f11774b = StateVerifier.m32031a();

        public PoolableDigestContainer(MessageDigest messageDigest) {
            this.f11773a = messageDigest;
        }

        @Override // com.bumptech.glide.util.pool.FactoryPools.Poolable
        @NonNull
        /* renamed from: c */
        public StateVerifier mo32037c() {
            return this.f11774b;
        }
    }

    /* renamed from: a */
    public final String m32716a(Key key) {
        PoolableDigestContainer a = this.f11772b.mo32039a();
        Preconditions.m32081a(a);
        PoolableDigestContainer poolableDigestContainer = a;
        try {
            key.mo32114a(poolableDigestContainer.f11773a);
            return Util.m32063a(poolableDigestContainer.f11773a.digest());
        } finally {
            this.f11772b.mo32038a(poolableDigestContainer);
        }
    }

    /* renamed from: b */
    public String m32715b(Key key) {
        String a;
        synchronized (this.f11771a) {
            a = this.f11771a.m32092a((LruCache<Key, String>) key);
        }
        if (a == null) {
            a = m32716a(key);
        }
        synchronized (this.f11771a) {
            this.f11771a.m32088b(key, a);
        }
        return a;
    }
}
