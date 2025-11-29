package com.gg.ssp.net.x.f;

import android.text.TextUtils;
import java.io.File;

/* compiled from: DbManager */
public class b {
    private File a;
    private String b = "ssp_ad.db";
    private int c = 1;
    private boolean d = true;
    private d e;
    private e f;
    private c g;

    public b a(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.b = str;
        }
        return this;
    }

    public b a(int i) {
        this.c = i;
        return this;
    }

    public b a(c cVar) {
        this.g = cVar;
        return this;
    }

    public b a(d dVar) {
        this.e = dVar;
        return this;
    }

    public File a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public int c() {
        return this.c;
    }

    public boolean d() {
        return this.d;
    }

    public c e() {
        return this.g;
    }

    public d f() {
        return this.e;
    }

    public e g() {
        return this.f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (!this.b.equals(bVar.b)) {
            return false;
        }
        File file = this.a;
        if (file != null) {
            return file.equals(bVar.a);
        }
        if (bVar.a == null) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = this.b.hashCode() * 31;
        File file = this.a;
        return hashCode + (file != null ? file.hashCode() : 0);
    }

    public String toString() {
        return String.valueOf(this.a) + "/" + this.b;
    }
}
