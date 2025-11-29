package com.tencent.liteav.p381l;

import android.content.Context;
import android.opengl.GLES20;
import android.util.Log;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p363e.C12416a;
import com.tencent.liteav.basic.p366h.C12457a;
import com.tencent.liteav.beauty.AbstractC12548e;
import com.tencent.liteav.beauty.p369b.C12538x;
import java.util.LinkedList;
import java.util.Queue;

/* renamed from: com.tencent.liteav.l.a */
/* loaded from: classes4.dex */
public class C12820a {

    /* renamed from: g */
    private Context f44630g;

    /* renamed from: a */
    private C12538x[] f44624a = null;

    /* renamed from: b */
    private C12825b f44625b = null;

    /* renamed from: c */
    private C12457a[] f44626c = null;

    /* renamed from: d */
    private float[] f44627d = null;

    /* renamed from: e */
    private int f44628e = 0;

    /* renamed from: f */
    private int f44629f = 0;

    /* renamed from: h */
    private final Queue<Runnable> f44631h = new LinkedList();

    /* renamed from: i */
    private String f44632i = "CombineProcessor";

    /* renamed from: j */
    private AbstractC12548e f44633j = new AbstractC12548e() { // from class: com.tencent.liteav.l.a.4
        @Override // com.tencent.liteav.beauty.AbstractC12548e
        public void didProcessFrame(byte[] bArr, int i, int i2, int i3, long j) {
        }

        @Override // com.tencent.liteav.beauty.AbstractC12548e
        public int willAddWatermark(int i, int i2, int i3) {
            return 0;
        }

        @Override // com.tencent.liteav.beauty.AbstractC12548e
        public void didProcessFrame(int i, int i2, int i3, long j) {
            C12820a.this.f44626c[C12820a.this.f44629f].f42714b = 0;
            C12820a.this.f44626c[C12820a.this.f44629f].f42713a = i;
            C12820a.this.f44626c[C12820a.this.f44629f].f42715c = i2;
            C12820a.this.f44626c[C12820a.this.f44629f].f42716d = i3;
        }
    };

    public C12820a(Context context) {
        this.f44630g = null;
        this.f44630g = context.getApplicationContext();
    }

    /* renamed from: a */
    public void m28287a(final int i, final int i2) {
        m28284a(new Runnable() { // from class: com.tencent.liteav.l.a.1
            @Override // java.lang.Runnable
            public void run() {
                if (C12820a.this.f44625b != null) {
                    C12820a.this.f44625b.m28275a(i, i2);
                }
            }
        });
    }

    /* renamed from: b */
    public void m28279b(final int i, final int i2) {
        m28284a(new Runnable() { // from class: com.tencent.liteav.l.a.2
            @Override // java.lang.Runnable
            public void run() {
                if (C12820a.this.f44625b != null) {
                    C12820a.this.f44625b.m28269b(i, i2);
                }
            }
        });
    }

    /* renamed from: a */
    public void m28286a(final C12416a aVar) {
        m28284a(new Runnable() { // from class: com.tencent.liteav.l.a.3
            @Override // java.lang.Runnable
            public void run() {
                if (C12820a.this.f44625b != null) {
                    C12820a.this.f44625b.m28273a(aVar);
                }
            }
        });
    }

    /* renamed from: a */
    public int m28281a(C12457a[] aVarArr, int i) {
        if (aVarArr == null || aVarArr.length <= 0) {
            Log.e(this.f44632i, "frames is null or no frames!");
            return -1;
        }
        if (this.f44628e < aVarArr.length) {
            this.f44628e = aVarArr.length;
            m28280b();
        }
        m28282a(aVarArr);
        m28283a(this.f44631h);
        this.f44626c = (C12457a[]) aVarArr.clone();
        for (int i2 = 0; i2 < aVarArr.length; i2++) {
            if (!(this.f44624a[i2] == null || aVarArr[i2].f42717e == null)) {
                this.f44624a[i2].m29649a(aVarArr[i2].f42717e.f42721b, aVarArr[i2].f42717e.f42720a);
                this.f44624a[i2].m29647b(aVarArr[i2].f42717e.f42722c);
                GLES20.glViewport(0, 0, aVarArr[i2].f42719g.f42523c, aVarArr[i2].f42719g.f42524d);
                C12457a[] aVarArr2 = this.f44626c;
                aVarArr2[i2].f42713a = this.f44624a[i2].mo29296a(aVarArr2[i2].f42713a);
            }
        }
        return this.f44625b.m28271a(this.f44626c, i);
    }

    /* renamed from: a */
    private void m28284a(Runnable runnable) {
        synchronized (this.f44631h) {
            this.f44631h.add(runnable);
        }
    }

    /* renamed from: a */
    private void m28283a(Queue<Runnable> queue) {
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

    /* renamed from: a */
    private void m28282a(C12457a[] aVarArr) {
        if (this.f44624a == null) {
            this.f44624a = new C12538x[aVarArr.length];
            for (int i = 0; i < aVarArr.length; i++) {
                this.f44624a[i] = new C12538x();
                this.f44624a[i].mo28355a(true);
                if (!this.f44624a[i].mo29655c()) {
                    TXCLog.m29916e(this.f44632i, "mRotateScaleFilter[i] failed!");
                    return;
                }
            }
        }
        if (this.f44624a != null) {
            for (int i2 = 0; i2 < aVarArr.length; i2++) {
                C12538x[] xVarArr = this.f44624a;
                if (xVarArr[i2] != null) {
                    xVarArr[i2].mo28335a(aVarArr[i2].f42715c, aVarArr[i2].f42716d);
                }
            }
        }
        if (this.f44625b == null) {
            this.f44625b = new C12825b();
        }
    }

    /* renamed from: b */
    private void m28280b() {
        if (this.f44624a != null) {
            int i = 0;
            while (true) {
                C12538x[] xVarArr = this.f44624a;
                if (i >= xVarArr.length) {
                    break;
                }
                if (xVarArr[i] != null) {
                    xVarArr[i].mo28353e();
                    this.f44624a[i] = null;
                }
                i++;
            }
            this.f44624a = null;
        }
        C12825b bVar = this.f44625b;
        if (bVar != null) {
            bVar.m28276a();
            this.f44625b = null;
        }
    }

    /* renamed from: a */
    public void m28288a() {
        m28280b();
    }
}
