package com.tencent.liteav.f;

import android.graphics.Bitmap;
import com.tencent.liteav.d.e;
import com.tencent.liteav.d.g;
import com.tencent.liteav.i.a;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: PasterFilterChain.java */
/* loaded from: classes2.dex */
public class f extends c {
    private static f d;
    private List<a.e> e;
    private CopyOnWriteArrayList<a.e> f = new CopyOnWriteArrayList<>();

    private f() {
    }

    public static f a() {
        if (d == null) {
            d = new f();
        }
        return d;
    }

    public List<a.e> b() {
        return this.f;
    }

    public void c() {
        b(this.f);
        b(this.e);
        this.e = null;
    }

    protected void b(List<a.e> list) {
        Bitmap bitmap;
        if (list != null) {
            for (a.e eVar : list) {
                if (!(eVar == null || (bitmap = eVar.a) == null || bitmap.isRecycled())) {
                    eVar.a.recycle();
                    eVar.a = null;
                }
            }
            list.clear();
        }
    }

    public void a(List<a.e> list) {
        this.e = list;
        b(this.f);
        e eVar = this.c;
        if (eVar != null) {
            a(eVar);
        }
    }

    public void a(e eVar) {
        List<a.e> list;
        if (!(this.a == 0 || this.b == 0 || (list = this.e) == null || list.size() == 0)) {
            g b = b(eVar);
            for (a.e eVar2 : this.e) {
                if (eVar2 != null) {
                    this.f.add(a(eVar2, a(eVar2.b, b)));
                }
            }
        }
    }

    private a.e a(a.e eVar, a.g gVar) {
        a.e eVar2 = new a.e();
        eVar2.b = gVar;
        eVar2.a = eVar.a;
        eVar2.c = eVar.c;
        eVar2.d = eVar.d;
        return eVar2;
    }
}
