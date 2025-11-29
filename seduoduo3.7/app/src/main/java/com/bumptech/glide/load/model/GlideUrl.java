package com.bumptech.glide.load.model;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.util.Preconditions;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;

/* loaded from: classes.dex */
public class GlideUrl implements Key {

    /* renamed from: a */
    public final Headers f11831a;
    @Nullable

    /* renamed from: b */
    public final URL f11832b;
    @Nullable

    /* renamed from: c */
    public final String f11833c;
    @Nullable

    /* renamed from: d */
    public String f11834d;
    @Nullable

    /* renamed from: e */
    public URL f11835e;
    @Nullable

    /* renamed from: f */
    public volatile byte[] f11836f;

    /* renamed from: g */
    public int f11837g;

    public GlideUrl(URL url) {
        this(url, Headers.f11839b);
    }

    /* renamed from: a */
    public String m32669a() {
        String str = this.f11833c;
        if (str != null) {
            return str;
        }
        URL url = this.f11832b;
        Preconditions.m32081a(url);
        return url.toString();
    }

    /* renamed from: b */
    public final byte[] m32668b() {
        if (this.f11836f == null) {
            this.f11836f = m32669a().getBytes(Key.f11404a);
        }
        return this.f11836f;
    }

    /* renamed from: c */
    public Map<String, String> m32667c() {
        return this.f11831a.mo32662a();
    }

    /* renamed from: d */
    public final String m32666d() {
        if (TextUtils.isEmpty(this.f11834d)) {
            String str = this.f11833c;
            if (TextUtils.isEmpty(str)) {
                URL url = this.f11832b;
                Preconditions.m32081a(url);
                str = url.toString();
            }
            this.f11834d = Uri.encode(str, "@#&=*+-_.,:!?()/~'%;$");
        }
        return this.f11834d;
    }

    /* renamed from: e */
    public final URL m32665e() throws MalformedURLException {
        if (this.f11835e == null) {
            this.f11835e = new URL(m32666d());
        }
        return this.f11835e;
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (!(obj instanceof GlideUrl)) {
            return false;
        }
        GlideUrl glideUrl = (GlideUrl) obj;
        return m32669a().equals(glideUrl.m32669a()) && this.f11831a.equals(glideUrl.f11831a);
    }

    /* renamed from: f */
    public String m32664f() {
        return m32666d();
    }

    /* renamed from: g */
    public URL m32663g() throws MalformedURLException {
        return m32665e();
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        if (this.f11837g == 0) {
            this.f11837g = m32669a().hashCode();
            this.f11837g = (this.f11837g * 31) + this.f11831a.hashCode();
        }
        return this.f11837g;
    }

    public String toString() {
        return m32669a();
    }

    public GlideUrl(String str) {
        this(str, Headers.f11839b);
    }

    @Override // com.bumptech.glide.load.Key
    /* renamed from: a */
    public void mo32114a(@NonNull MessageDigest messageDigest) {
        messageDigest.update(m32668b());
    }

    public GlideUrl(URL url, Headers headers) {
        Preconditions.m32081a(url);
        this.f11832b = url;
        this.f11833c = null;
        Preconditions.m32081a(headers);
        this.f11831a = headers;
    }

    public GlideUrl(String str, Headers headers) {
        this.f11832b = null;
        Preconditions.m32079a(str);
        this.f11833c = str;
        Preconditions.m32081a(headers);
        this.f11831a = headers;
    }
}
