package com.bumptech.glide.load.p250c;

import android.net.Uri;
import android.text.TextUtils;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.p241g.C2725j;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;

/* renamed from: com.bumptech.glide.load.c.g */
/* loaded from: classes.dex */
public class GlideUrl implements Key {

    /* renamed from: b */
    private final AbstractC2837h f14121b;

    /* renamed from: c */
    private final URL f14122c;

    /* renamed from: d */
    private final String f14123d;

    /* renamed from: e */
    private String f14124e;

    /* renamed from: f */
    private URL f14125f;

    /* renamed from: g */
    private volatile byte[] f14126g;

    /* renamed from: h */
    private int f14127h;

    public GlideUrl(URL url) {
        this(url, AbstractC2837h.f14129b);
    }

    public GlideUrl(String str) {
        this(str, AbstractC2837h.f14129b);
    }

    public GlideUrl(URL url, AbstractC2837h hVar) {
        this.f14122c = (URL) C2725j.m11214a(url);
        this.f14123d = null;
        this.f14121b = (AbstractC2837h) C2725j.m11214a(hVar);
    }

    public GlideUrl(String str, AbstractC2837h hVar) {
        this.f14122c = null;
        this.f14123d = C2725j.m11212a(str);
        this.f14121b = (AbstractC2837h) C2725j.m11214a(hVar);
    }

    /* renamed from: a */
    public URL m10757a() throws MalformedURLException {
        return m10754d();
    }

    /* renamed from: d */
    private URL m10754d() throws MalformedURLException {
        if (this.f14125f == null) {
            this.f14125f = new URL(m10753e());
        }
        return this.f14125f;
    }

    /* renamed from: e */
    private String m10753e() {
        if (TextUtils.isEmpty(this.f14124e)) {
            String str = this.f14123d;
            if (TextUtils.isEmpty(str)) {
                str = ((URL) C2725j.m11214a(this.f14122c)).toString();
            }
            this.f14124e = Uri.encode(str, "@#&=*+-_.,:!?()/~'%;$");
        }
        return this.f14124e;
    }

    /* renamed from: b */
    public Map<String, String> m10756b() {
        return this.f14121b.mo10751a();
    }

    /* renamed from: c */
    public String m10755c() {
        String str = this.f14123d;
        return str != null ? str : ((URL) C2725j.m11214a(this.f14122c)).toString();
    }

    public String toString() {
        return m10755c();
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(m10752f());
    }

    /* renamed from: f */
    private byte[] m10752f() {
        if (this.f14126g == null) {
            this.f14126g = m10755c().getBytes(f14341a);
        }
        return this.f14126g;
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (!(obj instanceof GlideUrl)) {
            return false;
        }
        GlideUrl gVar = (GlideUrl) obj;
        return m10755c().equals(gVar.m10755c()) && this.f14121b.equals(gVar.f14121b);
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        if (this.f14127h == 0) {
            this.f14127h = m10755c().hashCode();
            this.f14127h = (this.f14127h * 31) + this.f14121b.hashCode();
        }
        return this.f14127h;
    }
}
