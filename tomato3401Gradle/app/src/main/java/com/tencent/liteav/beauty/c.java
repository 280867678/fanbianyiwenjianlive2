package com.tencent.liteav.beauty;

import android.opengl.GLES20;
import android.util.Log;
import com.tencent.liteav.basic.e.g;
import com.tencent.liteav.basic.e.i;
import java.util.ArrayList;

/* compiled from: TXCSavePreFrameFilter.java */
/* loaded from: classes3.dex */
public class c {
    private static String e = "avePreFrame";

    /* renamed from: a  reason: collision with root package name */
    private ArrayList<i.a> f925a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private ArrayList<i.a> f926b = new ArrayList<>();
    private int c = 1;
    private g d = null;
    private i.a[] f = null;
    private int g = -1;
    private int h = -1;

    public boolean a(int i, int i2) {
        return c(i, i2);
    }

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

    public void b(int i, int i2) {
        c(i, i2);
    }

    public int a(int i) {
        i.a aVar = null;
        int i2 = -1;
        if (this.f925a.size() >= this.c) {
            i.a aVar2 = this.f925a.size() > 0 ? this.f925a.get(0) : null;
            if (aVar2 != null) {
                g gVar = this.d;
                if (gVar != null) {
                    i2 = gVar.a(aVar2.f842b[0]);
                }
                this.f926b.add(aVar2);
                this.f925a.remove(0);
            }
        }
        if (this.f926b.size() > 0) {
            aVar = this.f926b.get(0);
        }
        if (aVar != null) {
            GLES20.glBindFramebuffer(36160, aVar.f841a[0]);
            g gVar2 = this.d;
            if (gVar2 != null) {
                gVar2.b(i);
            }
            GLES20.glBindFramebuffer(36160, 0);
            this.f925a.add(aVar);
            this.f926b.remove(0);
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
                    this.f926b.add(aVarArr2[i2]);
                    i2++;
                } else {
                    return;
                }
            }
        }
    }

    public void a() {
        this.f926b.clear();
        this.f925a.clear();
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
}
