package com.tencent.liteav.l;

import android.content.Context;
import android.opengl.GLES20;
import android.util.Log;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.beauty.b.x;
import com.tencent.liteav.beauty.e;
import java.util.LinkedList;
import java.util.Queue;

/* compiled from: TXCCombineProcessor.java */
/* loaded from: classes3.dex */
public class a {
    private Context g;

    /* renamed from: a  reason: collision with root package name */
    private x[] f1268a = null;

    /* renamed from: b  reason: collision with root package name */
    private b f1269b = null;
    private com.tencent.liteav.basic.h.a[] c = null;
    private float[] d = null;
    private int e = 0;
    private int f = 0;
    private final Queue<Runnable> h = new LinkedList();
    private String i = "CombineProcessor";
    private e j = new e() { // from class: com.tencent.liteav.l.a.4
        @Override // com.tencent.liteav.beauty.e
        public void didProcessFrame(byte[] bArr, int i, int i2, int i3, long j) {
        }

        @Override // com.tencent.liteav.beauty.e
        public int willAddWatermark(int i, int i2, int i3) {
            return 0;
        }

        @Override // com.tencent.liteav.beauty.e
        public void didProcessFrame(int i, int i2, int i3, long j) {
            a.this.c[a.this.f].f857b = 0;
            a.this.c[a.this.f].f856a = i;
            a.this.c[a.this.f].c = i2;
            a.this.c[a.this.f].d = i3;
        }
    };

    public a(Context context) {
        this.g = null;
        this.g = context.getApplicationContext();
    }

    public void a(final int i, final int i2) {
        a(new Runnable() { // from class: com.tencent.liteav.l.a.1
            @Override // java.lang.Runnable
            public void run() {
                if (a.this.f1269b != null) {
                    a.this.f1269b.a(i, i2);
                }
            }
        });
    }

    public void b(final int i, final int i2) {
        a(new Runnable() { // from class: com.tencent.liteav.l.a.2
            @Override // java.lang.Runnable
            public void run() {
                if (a.this.f1269b != null) {
                    a.this.f1269b.b(i, i2);
                }
            }
        });
    }

    public void a(final com.tencent.liteav.basic.e.a aVar) {
        a(new Runnable() { // from class: com.tencent.liteav.l.a.3
            @Override // java.lang.Runnable
            public void run() {
                if (a.this.f1269b != null) {
                    a.this.f1269b.a(aVar);
                }
            }
        });
    }

    public int a(com.tencent.liteav.basic.h.a[] aVarArr, int i) {
        if (aVarArr == null || aVarArr.length <= 0) {
            Log.e(this.i, "frames is null or no frames!");
            return -1;
        }
        if (this.e < aVarArr.length) {
            this.e = aVarArr.length;
            b();
        }
        a(aVarArr);
        a(this.h);
        this.c = (com.tencent.liteav.basic.h.a[]) aVarArr.clone();
        for (int i2 = 0; i2 < aVarArr.length; i2++) {
            x[] xVarArr = this.f1268a;
            if (!(xVarArr[i2] == null || aVarArr[i2].e == null)) {
                xVarArr[i2].a(aVarArr[i2].e.f859b, aVarArr[i2].e.f858a);
                this.f1268a[i2].b(aVarArr[i2].e.c);
                GLES20.glViewport(0, 0, aVarArr[i2].g.c, aVarArr[i2].g.d);
                com.tencent.liteav.basic.h.a[] aVarArr2 = this.c;
                aVarArr2[i2].f856a = this.f1268a[i2].a(aVarArr2[i2].f856a);
            }
        }
        return this.f1269b.a(this.c, i);
    }

    private void a(Runnable runnable) {
        synchronized (this.h) {
            this.h.add(runnable);
        }
    }

    private void a(Queue<Runnable> queue) {
        while (true) {
            Runnable runnable = null;
            synchronized (queue) {
                if (!queue.isEmpty()) {
                    runnable = queue.poll();
                }
            }
            if (runnable != null) {
                runnable.run();
            } else {
                return;
            }
        }
    }

    private void a(com.tencent.liteav.basic.h.a[] aVarArr) {
        if (this.f1268a == null) {
            this.f1268a = new x[aVarArr.length];
            for (int i = 0; i < aVarArr.length; i++) {
                this.f1268a[i] = new x();
                this.f1268a[i].a(true);
                if (!this.f1268a[i].c()) {
                    TXCLog.e(this.i, "mRotateScaleFilter[i] failed!");
                    return;
                }
            }
        }
        if (this.f1268a != null) {
            for (int i2 = 0; i2 < aVarArr.length; i2++) {
                x[] xVarArr = this.f1268a;
                if (xVarArr[i2] != null) {
                    xVarArr[i2].a(aVarArr[i2].c, aVarArr[i2].d);
                }
            }
        }
        if (this.f1269b == null) {
            this.f1269b = new b();
        }
    }

    private void b() {
        if (this.f1268a != null) {
            int i = 0;
            while (true) {
                x[] xVarArr = this.f1268a;
                if (i >= xVarArr.length) {
                    break;
                }
                if (xVarArr[i] != null) {
                    xVarArr[i].e();
                    this.f1268a[i] = null;
                }
                i++;
            }
            this.f1268a = null;
        }
        b bVar = this.f1269b;
        if (bVar != null) {
            bVar.a();
            this.f1269b = null;
        }
    }

    public void a() {
        b();
    }
}
