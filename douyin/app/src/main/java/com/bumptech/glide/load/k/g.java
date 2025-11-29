package com.bumptech.glide.load.k;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.c;
import com.bumptech.glide.util.k;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;

/* compiled from: GlideUrl.java */
/* loaded from: classes.dex */
public class g implements c {
    private static final String j = "@#&=*+-_.,:!?()/~'%;$";

    /* renamed from: c  reason: collision with root package name */
    private final h f3946c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final URL f3947d;
    @Nullable
    private final String e;
    @Nullable
    private String f;
    @Nullable
    private URL g;
    @Nullable
    private volatile byte[] h;
    private int i;

    public g(URL url) {
        this(url, h.f3949b);
    }

    private byte[] e() {
        if (this.h == null) {
            this.h = a().getBytes(c.f3727b);
        }
        return this.h;
    }

    private String f() {
        if (TextUtils.isEmpty(this.f)) {
            String str = this.e;
            if (TextUtils.isEmpty(str)) {
                str = ((URL) k.a(this.f3947d)).toString();
            }
            this.f = Uri.encode(str, j);
        }
        return this.f;
    }

    private URL g() throws MalformedURLException {
        if (this.g == null) {
            this.g = new URL(f());
        }
        return this.g;
    }

    public String a() {
        String str = this.e;
        return str != null ? str : ((URL) k.a(this.f3947d)).toString();
    }

    public Map<String, String> b() {
        return this.f3946c.a();
    }

    public String c() {
        return f();
    }

    public URL d() throws MalformedURLException {
        return g();
    }

    @Override // com.bumptech.glide.load.c
    public boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return a().equals(gVar.a()) && this.f3946c.equals(gVar.f3946c);
    }

    @Override // com.bumptech.glide.load.c
    public int hashCode() {
        if (this.i == 0) {
            this.i = a().hashCode();
            this.i = (this.i * 31) + this.f3946c.hashCode();
        }
        return this.i;
    }

    public String toString() {
        return a();
    }

    @Override // com.bumptech.glide.load.c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(e());
    }

    public g(String str) {
        this(str, h.f3949b);
    }

    public g(URL url, h hVar) {
        this.f3947d = (URL) k.a(url);
        this.e = null;
        this.f3946c = (h) k.a(hVar);
    }

    public g(String str, h hVar) {
        this.f3947d = null;
        this.e = k.a(str);
        this.f3946c = (h) k.a(hVar);
    }
}
