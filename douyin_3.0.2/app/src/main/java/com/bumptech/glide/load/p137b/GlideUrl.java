package com.bumptech.glide.load.p137b;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.util.C1995k;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;

/* renamed from: com.bumptech.glide.load.b.g */
/* loaded from: classes.dex */
public class GlideUrl implements Key {

    /* renamed from: c */
    private static final String f11580c = "@#&=*+-_.,:!?()/~'%;$";

    /* renamed from: d */
    private final Headers f11581d;
    @Nullable

    /* renamed from: e */
    private final URL f11582e;
    @Nullable

    /* renamed from: f */
    private final String f11583f;
    @Nullable

    /* renamed from: g */
    private String f11584g;
    @Nullable

    /* renamed from: h */
    private URL f11585h;
    @Nullable

    /* renamed from: i */
    private volatile byte[] f11586i;

    /* renamed from: j */
    private int f11587j;

    public GlideUrl(URL url) {
        this(url, Headers.f11589b);
    }

    public GlideUrl(String str) {
        this(str, Headers.f11589b);
    }

    public GlideUrl(URL url, Headers hVar) {
        this.f11582e = (URL) C1995k.m24189a(url);
        this.f11583f = null;
        this.f11581d = (Headers) C1995k.m24189a(hVar);
    }

    public GlideUrl(String str, Headers hVar) {
        this.f11582e = null;
        this.f11583f = C1995k.m24187a(str);
        this.f11581d = (Headers) C1995k.m24189a(hVar);
    }

    /* renamed from: a */
    public URL m25218a() throws MalformedURLException {
        return m25214e();
    }

    /* renamed from: e */
    private URL m25214e() throws MalformedURLException {
        if (this.f11585h == null) {
            this.f11585h = new URL(m25213f());
        }
        return this.f11585h;
    }

    /* renamed from: b */
    public String m25217b() {
        return m25213f();
    }

    /* renamed from: f */
    private String m25213f() {
        if (TextUtils.isEmpty(this.f11584g)) {
            String str = this.f11583f;
            if (TextUtils.isEmpty(str)) {
                str = ((URL) C1995k.m24189a(this.f11582e)).toString();
            }
            this.f11584g = Uri.encode(str, f11580c);
        }
        return this.f11584g;
    }

    /* renamed from: c */
    public Map<String, String> m25216c() {
        return this.f11581d.mo25211a();
    }

    /* renamed from: d */
    public String m25215d() {
        String str = this.f11583f;
        return str != null ? str : ((URL) C1995k.m24189a(this.f11582e)).toString();
    }

    public String toString() {
        return m25215d();
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(m25212g());
    }

    /* renamed from: g */
    private byte[] m25212g() {
        if (this.f11586i == null) {
            this.f11586i = m25215d().getBytes(f11657b);
        }
        return this.f11586i;
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (!(obj instanceof GlideUrl)) {
            return false;
        }
        GlideUrl gVar = (GlideUrl) obj;
        return m25215d().equals(gVar.m25215d()) && this.f11581d.equals(gVar.f11581d);
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        if (this.f11587j == 0) {
            this.f11587j = m25215d().hashCode();
            this.f11587j = (this.f11587j * 31) + this.f11581d.hashCode();
        }
        return this.f11587j;
    }
}
