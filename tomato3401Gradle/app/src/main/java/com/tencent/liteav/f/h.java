package com.tencent.liteav.f;

import android.graphics.Bitmap;
import com.tencent.liteav.d.e;
import com.tencent.liteav.d.g;
import com.tencent.liteav.i.a;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: SubtitleFilterChain.java */
/* loaded from: classes3.dex */
public class h extends c {
    private static h d;
    private List<a.j> e;
    private CopyOnWriteArrayList<a.j> f = new CopyOnWriteArrayList<>();

    public static h a() {
        if (d == null) {
            d = new h();
        }
        return d;
    }

    private h() {
    }

    public void a(List<a.j> list) {
        this.e = list;
        this.f.clear();
        e eVar = this.c;
        if (eVar != null) {
            a(eVar);
        }
    }

    public List<a.j> b() {
        return this.f;
    }

    public void a(e eVar) {
        List<a.j> list;
        if (!(this.f1098a == 0 || this.f1099b == 0 || (list = this.e) == null || list.size() == 0)) {
            g b2 = b(eVar);
            for (a.j jVar : this.e) {
                if (jVar != null) {
                    this.f.add(a(jVar, a(jVar.f1220b, b2)));
                }
            }
        }
    }

    private a.j a(a.j jVar, a.g gVar) {
        a.j jVar2 = new a.j();
        jVar2.f1220b = gVar;
        jVar2.f1219a = jVar.f1219a;
        jVar2.c = jVar.c;
        jVar2.d = jVar.d;
        return jVar2;
    }

    public void c() {
        b(this.f);
        b(this.e);
        this.e = null;
    }

    protected void b(List<a.j> list) {
        Bitmap bitmap;
        if (list != null) {
            for (a.j jVar : list) {
                if (!(jVar == null || (bitmap = jVar.f1219a) == null || bitmap.isRecycled())) {
                    jVar.f1219a.recycle();
                    jVar.f1219a = null;
                }
            }
            list.clear();
        }
    }
}
