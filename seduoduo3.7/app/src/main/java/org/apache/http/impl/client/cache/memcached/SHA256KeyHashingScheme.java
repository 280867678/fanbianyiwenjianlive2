package org.apache.http.impl.client.cache.memcached;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.apache.commons.codec.binary.Hex;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/* loaded from: classes3.dex */
public class SHA256KeyHashingScheme implements KeyHashingScheme {

    /* renamed from: a */
    public static final Log f43622a = LogFactory.m2191c(SHA256KeyHashingScheme.class);

    @Override // org.apache.http.impl.client.cache.memcached.KeyHashingScheme
    /* renamed from: a */
    public String mo1105a(String str) {
        MessageDigest a = m1106a();
        a.update(str.getBytes());
        return Hex.m2386b(a.digest());
    }

    /* renamed from: a */
    public final MessageDigest m1106a() {
        try {
            return MessageDigest.getInstance("SHA-256");
        } catch (NoSuchAlgorithmException e) {
            f43622a.mo2132c("can't find SHA-256 implementation for cache key hashing");
            throw new MemcachedKeyHashingException(e);
        }
    }
}
