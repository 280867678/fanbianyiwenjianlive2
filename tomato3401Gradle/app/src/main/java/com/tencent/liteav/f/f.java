package com.tencent.liteav.f;

import android.graphics.Bitmap;
import com.tencent.liteav.d.e;
import com.tencent.liteav.d.g;
import com.tencent.liteav.i.a;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: PasterFilterChain.java */
/* loaded from: classes3.dex */
public class f extends c {
    private static f d;
    private List<a.e> e;
    private CopyOnWriteArrayList<a.e> f = new CopyOnWriteArrayList<>();

    public static f a() {
        if (d == null) {
            d = new f();
        }
        return d;
    }

    private f() {
    }

    public void a(List<a.e> list) {
        this.e = list;
        b(this.f);
        e eVar = this.c;
        if (eVar != null) {
            a(eVar);
        }
    }

    public List<a.e> b() {
        return this.f;
    }

    public void a(e eVar) {
        List<a.e> list;
        if (!(this.f1098a == 0 || this.f1099b == 0 || (list = this.e) == null || list.size() == 0)) {
            g b2 = b(eVar);
            for (a.e eVar2 : this.e) {
                if (eVar2 != null) {
                    this.f.add(a(eVar2, a(eVar2.f1210b, b2)));
                }
            }
        }
    }

    private a.e a(a.e eVar, a.g gVar) {
        a.e eVar2 = new a.e();
        eVar2.f1210b = gVar;
        eVar2.f1209a = eVar.f1209a;
        eVar2.c = eVar.c;
        eVar2.d = eVar.d;
        return eVar2;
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
                if (!(eVar == null || (bitmap = eVar.f1209a) == null || bitmap.isRecycled())) {
                    eVar.f1209a.recycle();
                    eVar.f1209a = null;
                }
            }
            list.clear();
        }
    }
}
