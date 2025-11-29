package com.ss.android.socialbase.downloader.model;

import android.text.TextUtils;
import com.ss.android.socialbase.downloader.i.f;
import com.ss.android.socialbase.downloader.network.g;
import java.io.IOException;

/* compiled from: HttpResponse.java */
/* loaded from: classes6.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public final String f4839a;

    /* renamed from: b  reason: collision with root package name */
    public final g f4840b;
    public final int c;
    private long d;
    private long e;

    public d(String str, g gVar) throws IOException {
        this.f4839a = str;
        this.c = gVar.b();
        this.f4840b = gVar;
    }

    public boolean a() {
        return f.c(this.c);
    }

    public boolean b() {
        return f.a(this.c, this.f4840b.a("Accept-Ranges"));
    }

    public String c() {
        return this.f4840b.a("Etag");
    }

    public String d() {
        return this.f4840b.a("Content-Type");
    }

    public String e() {
        return f.b(this.f4840b, "Content-Range");
    }

    public String f() {
        String b2 = f.b(this.f4840b, "last-modified");
        return TextUtils.isEmpty(b2) ? f.b(this.f4840b, "Last-Modified") : b2;
    }

    public String g() {
        return f.b(this.f4840b, "Cache-Control");
    }

    public long h() {
        if (this.d <= 0) {
            this.d = f.a(this.f4840b);
        }
        return this.d;
    }

    public boolean i() {
        if (com.ss.android.socialbase.downloader.i.a.a(8)) {
            return f.c(this.f4840b);
        }
        return f.b(h());
    }

    public long j() {
        if (this.e <= 0) {
            if (!i()) {
                String e = e();
                if (!TextUtils.isEmpty(e)) {
                    this.e = f.b(e);
                }
            } else {
                this.e = -1L;
            }
        }
        return this.e;
    }

    public long k() {
        return f.i(g());
    }
}
