package com.tencent.liteav;

import android.content.Context;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.util.b;
import com.tencent.liteav.screencapture.a;
import com.tencent.liteav.screencapture.c;
import java.util.LinkedList;
import java.util.Queue;
import javax.microedition.khronos.egl.EGLContext;

/* compiled from: TXCScreenCaptureSource.java */
/* loaded from: classes3.dex */
public class l implements p, c {

    /* renamed from: a  reason: collision with root package name */
    private static final String f1266a = "l";

    /* renamed from: b  reason: collision with root package name */
    private q f1267b;
    private a c;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;
    private EGLContext d = null;
    private final Queue<Runnable> j = new LinkedList();

    @Override // com.tencent.liteav.p
    public void a(float f) {
    }

    @Override // com.tencent.liteav.p
    public void a(float f, float f2) {
    }

    @Override // com.tencent.liteav.p
    public void a(com.tencent.liteav.basic.g.c cVar) {
    }

    @Override // com.tencent.liteav.p
    public boolean a(int i) {
        return false;
    }

    @Override // com.tencent.liteav.p
    public void b(int i) {
    }

    @Override // com.tencent.liteav.p
    public void b(boolean z) {
    }

    @Override // com.tencent.liteav.p
    public void c(int i) {
    }

    @Override // com.tencent.liteav.p
    public void c(boolean z) {
    }

    @Override // com.tencent.liteav.p
    public void d(int i) {
    }

    @Override // com.tencent.liteav.p
    public boolean d() {
        return true;
    }

    @Override // com.tencent.liteav.p
    public boolean d(boolean z) {
        return false;
    }

    @Override // com.tencent.liteav.p
    public int e() {
        return 0;
    }

    @Override // com.tencent.liteav.p
    public void e(boolean z) {
    }

    public l(Context context, h hVar) {
        this.c = null;
        this.c = new a(context, hVar.N);
        this.c.a((c) this);
        boolean a2 = hVar.a();
        this.e = hVar.h;
        if (hVar.f1192a > 1280 || hVar.f1193b > 1280) {
            int i = hVar.f1192a;
            int i2 = hVar.f1193b;
            this.f = a2 ? Math.max(i, i2) : Math.min(i, i2);
            this.g = a2 ? Math.min(hVar.f1192a, hVar.f1193b) : Math.max(hVar.f1192a, hVar.f1193b);
        } else {
            int i3 = 720;
            this.f = a2 ? 1280 : 720;
            this.g = !a2 ? 1280 : i3;
        }
        this.h = hVar.f1192a;
        this.i = hVar.f1193b;
    }

    @Override // com.tencent.liteav.p
    public void a() {
        this.c.a(this.f, this.g, this.e);
        this.c.a(true);
    }

    @Override // com.tencent.liteav.p
    public void a(boolean z) {
        this.c.a((Object) null);
        this.c.a(false);
    }

    @Override // com.tencent.liteav.p
    public void c() {
        this.c.a(false);
    }

    @Override // com.tencent.liteav.p
    public void b() {
        this.c.a(true);
    }

    @Override // com.tencent.liteav.p
    public EGLContext f() {
        return this.d;
    }

    @Override // com.tencent.liteav.p
    public void a(q qVar) {
        this.f1267b = qVar;
    }

    @Override // com.tencent.liteav.p
    public void a(Runnable runnable) {
        a aVar = this.c;
        if (aVar != null) {
            aVar.a(runnable);
        }
    }

    @Override // com.tencent.liteav.p
    public void a(com.tencent.liteav.basic.d.a aVar) {
        a aVar2 = this.c;
        if (aVar2 != null) {
            aVar2.a(aVar);
        }
    }

    @Override // com.tencent.liteav.p
    public void a(int i, int i2) {
        this.h = i;
        this.i = i2;
    }

    private boolean a(Queue<Runnable> queue) {
        synchronized (queue) {
            if (queue.isEmpty()) {
                return false;
            }
            Runnable poll = queue.poll();
            if (poll == null) {
                return false;
            }
            poll.run();
            return true;
        }
    }

    @Override // com.tencent.liteav.screencapture.c
    public void a(int i, EGLContext eGLContext) {
        if (i == 0) {
            this.d = eGLContext;
            return;
        }
        this.d = null;
        TXCLog.e(f1266a, "Start screen capture failed");
    }

    @Override // com.tencent.liteav.screencapture.c
    public void a(int i, int i2, int i3, int i4, long j) {
        do {
        } while (a(this.j));
        if (i != 0) {
            TXCLog.e(f1266a, "onScreenCaptureFrame failed");
        } else if (this.f1267b != null) {
            f(i3 < i4);
            com.tencent.liteav.basic.g.c cVar = new com.tencent.liteav.basic.g.c();
            cVar.d = i3;
            cVar.e = i4;
            int i5 = this.h;
            cVar.f = i5;
            int i6 = this.i;
            cVar.g = i6;
            cVar.f854a = i2;
            cVar.f855b = 0;
            cVar.i = 0;
            cVar.k = b.a(cVar.d, cVar.e, i5, i6);
            this.f1267b.b(cVar);
        }
    }

    @Override // com.tencent.liteav.screencapture.c
    public void a(Object obj) {
        do {
        } while (a(this.j));
        q qVar = this.f1267b;
        if (qVar != null) {
            qVar.r();
        }
    }

    private void f(boolean z) {
        if (z) {
            int i = this.h;
            int i2 = this.i;
            if (i > i2) {
                a(i2, i);
                return;
            }
            return;
        }
        int i3 = this.h;
        int i4 = this.i;
        if (i3 < i4) {
            a(i4, i3);
        }
    }
}
