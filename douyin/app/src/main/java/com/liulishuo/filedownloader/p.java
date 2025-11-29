package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.a;
import java.util.ArrayList;
import java.util.List;

/* compiled from: FileDownloadQueueSet.java */
/* loaded from: classes2.dex */
public class p {

    /* renamed from: a  reason: collision with root package name */
    private l f7988a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f7989b;

    /* renamed from: c  reason: collision with root package name */
    private List<a.AbstractC0258a> f7990c;

    /* renamed from: d  reason: collision with root package name */
    private Integer f7991d;
    private Boolean e;
    private Boolean f;
    private Boolean g;
    private Integer h;
    private Integer i;
    private Object j;
    private String k;
    private a[] l;

    public p(l lVar) {
        if (lVar != null) {
            this.f7988a = lVar;
            return;
        }
        throw new IllegalArgumentException("create FileDownloadQueueSet must with valid target!");
    }

    public p a(a... aVarArr) {
        this.f7989b = true;
        this.l = aVarArr;
        return this;
    }

    public p b(a... aVarArr) {
        this.f7989b = false;
        this.l = aVarArr;
        return this;
    }

    public void c() {
        for (a aVar : this.l) {
            aVar.n();
        }
        d();
    }

    public void d() {
        a[] aVarArr;
        for (a aVar : this.l) {
            aVar.b(this.f7988a);
            Integer num = this.f7991d;
            if (num != null) {
                aVar.e(num.intValue());
            }
            Boolean bool = this.e;
            if (bool != null) {
                aVar.c(bool.booleanValue());
            }
            Boolean bool2 = this.f;
            if (bool2 != null) {
                aVar.a(bool2.booleanValue());
            }
            Integer num2 = this.h;
            if (num2 != null) {
                aVar.f(num2.intValue());
            }
            Integer num3 = this.i;
            if (num3 != null) {
                aVar.g(num3.intValue());
            }
            Object obj = this.j;
            if (obj != null) {
                aVar.a(obj);
            }
            List<a.AbstractC0258a> list = this.f7990c;
            if (list != null) {
                for (a.AbstractC0258a aVar2 : list) {
                    aVar.a(aVar2);
                }
            }
            String str = this.k;
            if (str != null) {
                aVar.a(str, true);
            }
            Boolean bool3 = this.g;
            if (bool3 != null) {
                aVar.b(bool3.booleanValue());
            }
            aVar.u().a();
        }
        v.m().a(this.f7988a, this.f7989b);
    }

    public p a(List<a> list) {
        this.f7989b = true;
        this.l = new a[list.size()];
        list.toArray(this.l);
        return this;
    }

    public p b(List<a> list) {
        this.f7989b = false;
        this.l = new a[list.size()];
        list.toArray(this.l);
        return this;
    }

    public p c(int i) {
        this.h = Integer.valueOf(i);
        return this;
    }

    public p c(boolean z) {
        this.g = Boolean.valueOf(z);
        return this;
    }

    public p a(String str) {
        this.k = str;
        return this;
    }

    public p b(boolean z) {
        this.e = Boolean.valueOf(z);
        return this;
    }

    public p a(int i) {
        this.f7991d = Integer.valueOf(i);
        return this;
    }

    public p b(int i) {
        this.i = Integer.valueOf(i);
        return this;
    }

    public p a(boolean z) {
        this.f = Boolean.valueOf(z);
        return this;
    }

    public p b() {
        c(-1);
        return this;
    }

    public p a() {
        return c(0);
    }

    public p a(Object obj) {
        this.j = obj;
        return this;
    }

    public p a(a.AbstractC0258a aVar) {
        if (this.f7990c == null) {
            this.f7990c = new ArrayList();
        }
        this.f7990c.add(aVar);
        return this;
    }
}
