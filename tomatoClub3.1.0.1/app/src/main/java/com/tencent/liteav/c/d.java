package com.tencent.liteav.c;

import com.tencent.liteav.d.f;
import java.util.LinkedList;
import java.util.List;

/* compiled from: MotionFilterConfig.java */
/* loaded from: classes2.dex */
public class d {
    private static d a;
    private final LinkedList<f> b = new LinkedList<>();
    private f c;

    private d() {
    }

    public static d a() {
        if (a == null) {
            a = new d();
        }
        return a;
    }

    public f b() {
        return this.c;
    }

    public void c() {
        if (this.b.size() != 0) {
            this.b.removeLast();
        }
    }

    public List<f> d() {
        return this.b;
    }

    public void e() {
        this.b.clear();
    }

    public void a(f fVar) {
        this.c = fVar;
        this.b.add(fVar);
    }
}
