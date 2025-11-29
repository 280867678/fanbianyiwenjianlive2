package com.tencent.liteav.beauty;

import android.opengl.GLES20;
import android.util.Log;
import com.tencent.liteav.basic.e.g;
import com.tencent.liteav.basic.e.i;
import java.util.ArrayList;

/* compiled from: TXCSavePreFrameFilter.java */
/* loaded from: classes2.dex */
public class c {
    private static String e = "avePreFrame";
    private ArrayList<i.a> a = new ArrayList<>();
    private ArrayList<i.a> b = new ArrayList<>();
    private int c = 1;
    private g d = null;
    private i.a[] f = null;
    private int g = -1;
    private int h = -1;

    private boolean c(int i, int i2) {
        if (this.d == null) {
            this.d = new g();
            this.d.a(true);
            if (!this.d.c()) {
                Log.e(e, "mDissolveBlendFilter init Failed!");
                return false;
            }
        }
        g gVar = this.d;
        if (gVar != null) {
            gVar.a(i, i2);
        }
        this.g = i;
        this.h = i2;
        return true;
    }

    public boolean a(int i, int i2) {
        return c(i, i2);
    }

    public void b(int i, int i2) {
        c(i, i2);
    }

    public int a(int i) {
        i.a aVar = null;
        int i2 = -1;
        if (this.a.size() >= this.c) {
            i.a aVar2 = this.a.size() > 0 ? this.a.get(0) : null;
            if (aVar2 != null) {
                g gVar = this.d;
                if (gVar != null) {
                    i2 = gVar.a(aVar2.b[0]);
                }
                this.b.add(aVar2);
                this.a.remove(0);
            }
        }
        if (this.b.size() > 0) {
            aVar = this.b.get(0);
        }
        if (aVar != null) {
            GLES20.glBindFramebuffer(36160, aVar.a[0]);
            g gVar2 = this.d;
            if (gVar2 != null) {
                gVar2.b(i);
            }
            GLES20.glBindFramebuffer(36160, 0);
            this.a.add(aVar);
            this.b.remove(0);
        }
        return i2;
    }

    public void b(int i) {
        this.c = i;
        i.a[] aVarArr = this.f;
        if (aVarArr == null || aVarArr.length != this.c) {
            i.a(this.f);
            a();
            this.f = i.a(this.f, this.c, this.g, this.h);
            int i2 = 0;
            while (true) {
                i.a[] aVarArr2 = this.f;
                if (i2 < aVarArr2.length) {
                    this.b.add(aVarArr2[i2]);
                    i2++;
                } else {
                    return;
                }
            }
        }
    }

    public void b() {
        g gVar = this.d;
        if (gVar != null) {
            gVar.e();
            this.d = null;
        }
        i.a(this.f);
        this.f = null;
        a();
    }

    public void a() {
        this.b.clear();
        this.a.clear();
    }
}
