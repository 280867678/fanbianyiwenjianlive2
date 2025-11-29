package com.tencent.liteav.c;

import com.tencent.liteav.d.f;
import java.util.LinkedList;
import java.util.List;

/* compiled from: MotionFilterConfig.java */
/* loaded from: classes3.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private static d f964a;

    /* renamed from: b  reason: collision with root package name */
    private final LinkedList<f> f965b = new LinkedList<>();
    private f c;

    public static d a() {
        if (f964a == null) {
            f964a = new d();
        }
        return f964a;
    }

    private d() {
    }

    public void a(f fVar) {
        this.c = fVar;
        this.f965b.add(fVar);
    }

    public f b() {
        return this.c;
    }

    public void c() {
        if (this.f965b.size() != 0) {
            this.f965b.removeLast();
        }
    }

    public List<f> d() {
        return this.f965b;
    }

    public void e() {
        this.f965b.clear();
    }
}
