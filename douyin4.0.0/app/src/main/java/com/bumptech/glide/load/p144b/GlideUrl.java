package com.bumptech.glide.load.p144b;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.AbstractC2119c;
import com.bumptech.glide.util.C2280k;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;

/* renamed from: com.bumptech.glide.load.b.g */
/* loaded from: classes.dex */
public class GlideUrl implements AbstractC2119c {

    /* renamed from: c */
    private static final String f13324c = "@#&=*+-_.,:!?()/~'%;$";

    /* renamed from: d */
    private final Headers f13325d;
    @Nullable

    /* renamed from: e */
    private final URL f13326e;
    @Nullable

    /* renamed from: f */
    private final String f13327f;
    @Nullable

    /* renamed from: g */
    private String f13328g;
    @Nullable

    /* renamed from: h */
    private URL f13329h;
    @Nullable

    /* renamed from: i */
    private volatile byte[] f13330i;

    /* renamed from: j */
    private int f13331j;

    public GlideUrl(URL url) {
        this(url, Headers.f13333b);
    }

    public GlideUrl(String str) {
        this(str, Headers.f13333b);
    }

    public GlideUrl(URL url, Headers hVar) {
        this.f13326e = (URL) C2280k.m27322a(url);
        this.f13327f = null;
        this.f13325d = (Headers) C2280k.m27322a(hVar);
    }

    public GlideUrl(String str, Headers hVar) {
        this.f13326e = null;
        this.f13327f = C2280k.m27320a(str);
        this.f13325d = (Headers) C2280k.m27322a(hVar);
    }

    /* renamed from: a */
    public URL m28351a() throws MalformedURLException {
        return m28347e();
    }

    /* renamed from: e */
    private URL m28347e() throws MalformedURLException {
        if (this.f13329h == null) {
            this.f13329h = new URL(m28346f());
        }
        return this.f13329h;
    }

    /* renamed from: b */
    public String m28350b() {
        return m28346f();
    }

    /* renamed from: f */
    private String m28346f() {
        if (TextUtils.isEmpty(this.f13328g)) {
            String str = this.f13327f;
            if (TextUtils.isEmpty(str)) {
                str = ((URL) C2280k.m27322a(this.f13326e)).toString();
            }
            this.f13328g = Uri.encode(str, f13324c);
        }
        return this.f13328g;
    }

    /* renamed from: c */
    public Map<String, String> m28349c() {
        return this.f13325d.mo28344a();
    }

    /* renamed from: d */
    public String m28348d() {
        String str = this.f13327f;
        return str != null ? str : ((URL) C2280k.m27322a(this.f13326e)).toString();
    }

    public String toString() {
        return m28348d();
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(m28345g());
    }

    /* renamed from: g */
    private byte[] m28345g() {
        if (this.f13330i == null) {
            this.f13330i = m28348d().getBytes(f13401b);
        }
        return this.f13330i;
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public boolean equals(Object obj) {
        if (!(obj instanceof GlideUrl)) {
            return false;
        }
        GlideUrl gVar = (GlideUrl) obj;
        return m28348d().equals(gVar.m28348d()) && this.f13325d.equals(gVar.f13325d);
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public int hashCode() {
        if (this.f13331j == 0) {
            this.f13331j = m28348d().hashCode();
            this.f13331j = (this.f13331j * 31) + this.f13325d.hashCode();
        }
        return this.f13331j;
    }
}
