package com.kwai.sodler.lib.a;

import android.text.TextUtils;
import com.kwai.sodler.lib.a.a;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes6.dex */
public abstract class f<P extends a> {

    /* renamed from: a  reason: collision with root package name */
    protected String f3971a;

    /* renamed from: b  reason: collision with root package name */
    protected String f3972b;
    protected int c;
    protected int d;
    protected int e;
    protected StringBuffer f;
    protected String g;
    protected String h;
    protected boolean i;
    protected P j;
    protected com.kwai.sodler.lib.ext.b k;
    protected e l;
    protected Throwable m;
    protected long n;
    protected String o;
    protected String p;
    protected List<com.kwai.sodler.lib.c.a> q;
    protected com.kwai.sodler.lib.c.b r;
    private final byte[] s;

    public f() {
        this.e = -1;
        this.c = 0;
        this.s = new byte[0];
        this.f = new StringBuffer(String.valueOf(-1));
    }

    public f(com.kwai.sodler.lib.c.b bVar) {
        this();
        this.r = bVar;
        this.f3971a = bVar.f3978a;
        this.f3972b = bVar.f3979b;
    }

    private List<com.kwai.sodler.lib.c.a> a(String str, String str2) {
        String[] list;
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            File file = new File(this.l.f().b(str));
            if (file.exists() && (list = file.list()) != null && list.length != 0) {
                for (String str3 : list) {
                    if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str2) || !str2.equals(str3) || !this.l.f().c(str, str3)) {
                        this.l.f().a(str, str3);
                    } else {
                        com.kwai.sodler.lib.c.a aVar = new com.kwai.sodler.lib.c.a();
                        aVar.f3976a = str;
                        aVar.f3977b = str3;
                        aVar.c = true;
                        arrayList.add(aVar);
                    }
                }
                Collections.sort(arrayList);
            }
        }
        return arrayList;
    }

    public final f a(int i) {
        synchronized (this.s) {
            this.e = i;
        }
        return b(String.valueOf(i));
    }

    public final f a(e eVar) {
        this.l = eVar;
        return this;
    }

    public final f a(Throwable th) {
        this.m = th;
        return b(th.getLocalizedMessage());
    }

    public final String a() {
        return this.f3972b;
    }

    @Deprecated
    public final void a(long j) {
        this.n = j;
    }

    public final void a(P p) {
        this.j = p;
    }

    public final void a(com.kwai.sodler.lib.c.b bVar) {
        this.r = bVar;
    }

    public final void a(com.kwai.sodler.lib.ext.b bVar) {
        this.k = bVar;
    }

    public final void a(String str) {
        this.f3972b = str;
    }

    public final e b() {
        return this.l;
    }

    public final f b(String str) {
        if (!TextUtils.isEmpty(str)) {
            StringBuffer stringBuffer = this.f;
            stringBuffer.append(" --> ");
            stringBuffer.append(str);
        }
        return this;
    }

    public final void b(int i) {
        if (i > 0) {
            this.d = i;
        }
    }

    public final int c() {
        int i;
        synchronized (this.s) {
            i = this.e;
        }
        return i;
    }

    public final void c(String str) {
        this.g = str;
    }

    public final String d() {
        return this.f.toString();
    }

    public final void d(String str) {
        this.h = str;
    }

    public final void e() {
        synchronized (this.s) {
            a(-7);
        }
    }

    public final void e(String str) {
        this.o = str;
    }

    public final void f(String str) {
        this.p = str;
    }

    public final boolean f() {
        return this.e == -7;
    }

    public abstract P g(String str);

    public final Throwable g() {
        return this.m;
    }

    public final boolean h() {
        a(-1);
        this.q = null;
        int i = this.c + 1;
        this.c = i;
        return i <= this.d;
    }

    public final String i() {
        return this.f3971a;
    }

    public final boolean j() {
        return this.i;
    }

    public final int k() {
        return this.c;
    }

    public final String l() {
        return !TextUtils.isEmpty(this.g) ? this.g : this.h;
    }

    public final P m() {
        return this.j;
    }

    public final com.kwai.sodler.lib.ext.b n() {
        return this.k;
    }

    public final String o() {
        return this.o;
    }

    public final String p() {
        return this.p;
    }

    public final List<com.kwai.sodler.lib.c.a> q() {
        return this.q;
    }

    public final com.kwai.sodler.lib.c.b r() {
        return this.r;
    }

    public final void s() {
        String i = i();
        if (TextUtils.isEmpty(i) || this.q != null) {
            return;
        }
        this.q = a(i, a());
    }

    public final void t() {
        a(-3);
    }

    public String toString() {
        return "PluginRequest{mId='" + this.f3971a + "'}";
    }
}
