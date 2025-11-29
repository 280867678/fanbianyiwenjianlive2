package com.bumptech.glide.load.p283p;

import android.net.Uri;
import android.text.TextUtils;
import com.bumptech.glide.load.AbstractC3610g;
import com.bumptech.glide.p300t.C4029j;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;

/* renamed from: com.bumptech.glide.load.p.g */
/* loaded from: classes.dex */
public class C3766g implements AbstractC3610g {
    private static final String ALLOWED_URI_CHARS = "@#&=*+-_.,:!?()/~'%;$";
    private volatile byte[] cacheKeyBytes;
    private int hashCode;
    private final AbstractC3767h headers;
    private String safeStringUrl;
    private URL safeUrl;
    private final String stringUrl;
    private final URL url;

    public C3766g(String str) {
        this(str, AbstractC3767h.f14612b);
    }

    public C3766g(String str, AbstractC3767h abstractC3767h) {
        this.url = null;
        this.stringUrl = C4029j.m13874b(str);
        this.headers = (AbstractC3767h) C4029j.m13872d(abstractC3767h);
    }

    public C3766g(URL url) {
        this(url, AbstractC3767h.f14612b);
    }

    public C3766g(URL url, AbstractC3767h abstractC3767h) {
        this.url = (URL) C4029j.m13872d(url);
        this.stringUrl = null;
        this.headers = (AbstractC3767h) C4029j.m13872d(abstractC3767h);
    }

    private byte[] getCacheKeyBytes() {
        if (this.cacheKeyBytes == null) {
            this.cacheKeyBytes = getCacheKey().getBytes(AbstractC3610g.f14260a);
        }
        return this.cacheKeyBytes;
    }

    private String getSafeStringUrl() {
        if (TextUtils.isEmpty(this.safeStringUrl)) {
            String str = this.stringUrl;
            if (TextUtils.isEmpty(str)) {
                str = ((URL) C4029j.m13872d(this.url)).toString();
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

    @Override // com.bumptech.glide.load.AbstractC3610g
    public boolean equals(Object obj) {
        if (obj instanceof C3766g) {
            C3766g c3766g = (C3766g) obj;
            return getCacheKey().equals(c3766g.getCacheKey()) && this.headers.equals(c3766g.headers);
        }
        return false;
    }

    public String getCacheKey() {
        String str = this.stringUrl;
        return str != null ? str : ((URL) C4029j.m13872d(this.url)).toString();
    }

    public Map<String, String> getHeaders() {
        return this.headers.mo14527a();
    }

    @Override // com.bumptech.glide.load.AbstractC3610g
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

    @Override // com.bumptech.glide.load.AbstractC3610g
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(getCacheKeyBytes());
    }
}
