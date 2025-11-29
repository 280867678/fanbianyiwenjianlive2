package com.bumptech.glide.load.p279p;

import android.net.Uri;
import android.text.TextUtils;
import com.bumptech.glide.load.AbstractC3519g;
import com.bumptech.glide.p296t.C3938j;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;

/* renamed from: com.bumptech.glide.load.p.g */
/* loaded from: classes.dex */
public class C3675g implements AbstractC3519g {
    private static final String ALLOWED_URI_CHARS = "@#&=*+-_.,:!?()/~'%;$";
    private volatile byte[] cacheKeyBytes;
    private int hashCode;
    private final AbstractC3676h headers;
    private String safeStringUrl;
    private URL safeUrl;
    private final String stringUrl;
    private final URL url;

    public C3675g(String str) {
        this(str, AbstractC3676h.f14433b);
    }

    public C3675g(String str, AbstractC3676h abstractC3676h) {
        this.url = null;
        this.stringUrl = C3938j.m17437b(str);
        this.headers = (AbstractC3676h) C3938j.m17439d(abstractC3676h);
    }

    public C3675g(URL url) {
        this(url, AbstractC3676h.f14433b);
    }

    public C3675g(URL url, AbstractC3676h abstractC3676h) {
        this.url = (URL) C3938j.m17439d(url);
        this.stringUrl = null;
        this.headers = (AbstractC3676h) C3938j.m17439d(abstractC3676h);
    }

    private byte[] getCacheKeyBytes() {
        if (this.cacheKeyBytes == null) {
            this.cacheKeyBytes = getCacheKey().getBytes(AbstractC3519g.f14081a);
        }
        return this.cacheKeyBytes;
    }

    private String getSafeStringUrl() {
        if (TextUtils.isEmpty(this.safeStringUrl)) {
            String str = this.stringUrl;
            if (TextUtils.isEmpty(str)) {
                str = ((URL) C3938j.m17439d(this.url)).toString();
            }
            this.safeStringUrl = Uri.encode(str, ALLOWED_URI_CHARS);
        }
        return this.safeStringUrl;
    }

    private URL getSafeUrl() {
        if (this.safeUrl == null) {
            this.safeUrl = new URL(getSafeStringUrl());
        }
        return this.safeUrl;
    }

    @Override // com.bumptech.glide.load.AbstractC3519g
    public boolean equals(Object obj) {
        if (obj instanceof C3675g) {
            C3675g c3675g = (C3675g) obj;
            return getCacheKey().equals(c3675g.getCacheKey()) && this.headers.equals(c3675g.headers);
        }
        return false;
    }

    public String getCacheKey() {
        String str = this.stringUrl;
        return str != null ? str : ((URL) C3938j.m17439d(this.url)).toString();
    }

    public Map<String, String> getHeaders() {
        return this.headers.mo13289a();
    }

    @Override // com.bumptech.glide.load.AbstractC3519g
    public int hashCode() {
        if (this.hashCode == 0) {
            int hashCode = getCacheKey().hashCode();
            this.hashCode = hashCode;
            this.hashCode = (hashCode * 31) + this.headers.hashCode();
        }
        return this.hashCode;
    }

    public String toString() {
        return getCacheKey();
    }

    public String toStringUrl() {
        return getSafeStringUrl();
    }

    public URL toURL() {
        return getSafeUrl();
    }

    @Override // com.bumptech.glide.load.AbstractC3519g
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(getCacheKeyBytes());
    }
}
