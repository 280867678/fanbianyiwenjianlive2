package com.bumptech.glide.load.p278p;

import android.net.Uri;
import android.text.TextUtils;
import com.bumptech.glide.load.AbstractC3537g;
import com.bumptech.glide.p295t.C3956j;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;

/* renamed from: com.bumptech.glide.load.p.g */
/* loaded from: classes.dex */
public class C3693g implements AbstractC3537g {
    private static final String ALLOWED_URI_CHARS = "@#&=*+-_.,:!?()/~'%;$";
    private volatile byte[] cacheKeyBytes;
    private int hashCode;
    private final AbstractC3694h headers;
    private String safeStringUrl;
    private URL safeUrl;
    private final String stringUrl;
    private final URL url;

    public C3693g(String str) {
        this(str, AbstractC3694h.f14439b);
    }

    public C3693g(String str, AbstractC3694h abstractC3694h) {
        this.url = null;
        this.stringUrl = C3956j.m12963b(str);
        this.headers = (AbstractC3694h) C3956j.m12961d(abstractC3694h);
    }

    public C3693g(URL url) {
        this(url, AbstractC3694h.f14439b);
    }

    public C3693g(URL url, AbstractC3694h abstractC3694h) {
        this.url = (URL) C3956j.m12961d(url);
        this.stringUrl = null;
        this.headers = (AbstractC3694h) C3956j.m12961d(abstractC3694h);
    }

    private byte[] getCacheKeyBytes() {
        if (this.cacheKeyBytes == null) {
            this.cacheKeyBytes = getCacheKey().getBytes(AbstractC3537g.f14087a);
        }
        return this.cacheKeyBytes;
    }

    private String getSafeStringUrl() {
        if (TextUtils.isEmpty(this.safeStringUrl)) {
            String str = this.stringUrl;
            if (TextUtils.isEmpty(str)) {
                str = ((URL) C3956j.m12961d(this.url)).toString();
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

    @Override // com.bumptech.glide.load.AbstractC3537g
    public boolean equals(Object obj) {
        if (obj instanceof C3693g) {
            C3693g c3693g = (C3693g) obj;
            return getCacheKey().equals(c3693g.getCacheKey()) && this.headers.equals(c3693g.headers);
        }
        return false;
    }

    public String getCacheKey() {
        String str = this.stringUrl;
        return str != null ? str : ((URL) C3956j.m12961d(this.url)).toString();
    }

    public Map<String, String> getHeaders() {
        return this.headers.mo13616a();
    }

    @Override // com.bumptech.glide.load.AbstractC3537g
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

    @Override // com.bumptech.glide.load.AbstractC3537g
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(getCacheKeyBytes());
    }
}
