package p477jc.glide.load.engine.cache;

import android.support.annotation.AbstractC0208af;
import android.support.p019v4.util.Pools;
import io.fabric.sdk.android.services.common.CommonUtils;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p477jc.glide.load.Key;
import p477jc.glide.util.LruCache;
import p477jc.glide.util.Preconditions;
import p477jc.glide.util.Util;
import p477jc.glide.util.pool.FactoryPools;
import p477jc.glide.util.pool.StateVerifier;

/* renamed from: jc.glide.load.engine.cache.SafeKeyGenerator */
/* loaded from: classes.dex */
public class SafeKeyGenerator {
    private final LruCache<Key, String> loadIdToSafeHash = new LruCache<>(1000);
    private final Pools.Pool<PoolableDigestContainer> digestPool = FactoryPools.threadSafe(10, new FactoryPools.Factory<PoolableDigestContainer>() { // from class: jc.glide.load.engine.cache.SafeKeyGenerator.1
        @Override // p477jc.glide.util.pool.FactoryPools.Factory
        public PoolableDigestContainer create() {
            try {
                return new PoolableDigestContainer(MessageDigest.getInstance(CommonUtils.f55851b));
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
        }
    });

    public String getSafeKey(Key key) {
        String str;
        synchronized (this.loadIdToSafeHash) {
            str = this.loadIdToSafeHash.get(key);
        }
        if (str == null) {
            str = calculateHexStringDigest(key);
        }
        synchronized (this.loadIdToSafeHash) {
            this.loadIdToSafeHash.put(key, str);
        }
        return str;
    }

    private String calculateHexStringDigest(Key key) {
        PoolableDigestContainer poolableDigestContainer = (PoolableDigestContainer) Preconditions.checkNotNull(this.digestPool.acquire());
        try {
            key.updateDiskCacheKey(poolableDigestContainer.messageDigest);
            return Util.sha256BytesToHex(poolableDigestContainer.messageDigest.digest());
        } finally {
            this.digestPool.release(poolableDigestContainer);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: jc.glide.load.engine.cache.SafeKeyGenerator$PoolableDigestContainer */
    /* loaded from: classes.dex */
    public static final class PoolableDigestContainer implements FactoryPools.Poolable {
        final MessageDigest messageDigest;
        private final StateVerifier stateVerifier = StateVerifier.newInstance();

        PoolableDigestContainer(MessageDigest messageDigest) {
            this.messageDigest = messageDigest;
        }

        @Override // p477jc.glide.util.pool.FactoryPools.Poolable
        @AbstractC0208af
        public StateVerifier getVerifier() {
            return this.stateVerifier;
        }
    }
}
