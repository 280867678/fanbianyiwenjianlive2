package org.apache.commons.codec.digest;

/* loaded from: classes3.dex */
public enum HmacAlgorithms {
    HMAC_MD5("HmacMD5"),
    HMAC_SHA_1("HmacSHA1"),
    HMAC_SHA_224("HmacSHA224"),
    HMAC_SHA_256("HmacSHA256"),
    HMAC_SHA_384("HmacSHA384"),
    HMAC_SHA_512("HmacSHA512");
    

    /* renamed from: h */
    public final String f42323h;

    HmacAlgorithms(String str) {
        this.f42323h = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f42323h;
    }
}
