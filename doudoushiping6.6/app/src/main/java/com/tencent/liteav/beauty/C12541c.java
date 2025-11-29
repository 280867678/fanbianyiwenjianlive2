package com.tencent.liteav.beauty;

import android.opengl.GLES20;
import android.util.Log;
import com.tencent.liteav.basic.p363e.C12431g;
import com.tencent.liteav.basic.p363e.C12441i;
import java.util.ArrayList;

/* renamed from: com.tencent.liteav.beauty.c */
/* loaded from: classes5.dex */
public class C12541c {

    /* renamed from: e */
    private static String f43192e = "avePreFrame";

    /* renamed from: a */
    private ArrayList<C12441i.C12442a> f43193a = new ArrayList<>();

    /* renamed from: b */
    private ArrayList<C12441i.C12442a> f43194b = new ArrayList<>();

    /* renamed from: c */
    private int f43195c = 1;

    /* renamed from: d */
    private C12431g f43196d = null;

    /* renamed from: f */
    private C12441i.C12442a[] f43197f = null;

    /* renamed from: g */
    private int f43198g = -1;

    /* renamed from: h */
    private int f43199h = -1;

    /* renamed from: a */
    public boolean m29640a(int i, int i2) {
        return m29636c(i, i2);
    }

    /* renamed from: c */
    private boolean m29636c(int i, int i2) {
        if (this.f43196d == null) {
            this.f43196d = new C12431g();
            this.f43196d.mo28355a(true);
            if (!this.f43196d.mo29655c()) {
                Log.e(f43192e, "mDissolveBlendFilter init Failed!");
                return false;
            }
        }
        C12431g gVar = this.f43196d;
        if (gVar != null) {
            gVar.mo28335a(i, i2);
        }
        this.f43198g = i;
        this.f43199h = i2;
        return true;
    }

    /* renamed from: b */
    public void m29637b(int i, int i2) {
        m29636c(i, i2);
    }

    /* renamed from: a */
    public int m29641a(int i) {
        C12441i.C12442a aVar = null;
        int i2 = -1;
        if (this.f43193a.size() >= this.f43195c) {
            C12441i.C12442a aVar2 = this.f43193a.size() > 0 ? this.f43193a.get(0) : null;
            if (aVar2 != null) {
                C12431g gVar = this.f43196d;
                if (gVar != null) {
                    i2 = gVar.mo29296a(aVar2.f42660b[0]);
                }
                this.f43194b.add(aVar2);
                this.f43193a.remove(0);
            }
        }
        if (this.f43194b.size() > 0) {
            aVar = this.f43194b.get(0);
        }
        if (aVar != null) {
            GLES20.glBindFramebuffer(36160, aVar.f42659a[0]);
            C12431g gVar2 = this.f43196d;
            if (gVar2 != null) {
                gVar2.m30027b(i);
            }
            GLES20.glBindFramebuffer(36160, 0);
            this.f43193a.add(aVar);
            this.f43194b.remove(0);
        }
        return i2;
    }

    /* renamed from: b */
    public void m29638b(int i) {
        this.f43195c = i;
        C12441i.C12442a[] aVarArr = this.f43197f;
        if (aVarArr == null || aVarArr.length != this.f43195c) {
            C12441i.m29998a(this.f43197f);
            m29642a();
            this.f43197f = C12441i.m29997a(this.f43197f, this.f43195c, this.f43198g, this.f43199h);
            int i2 = 0;
            while (true) {
                C12441i.C12442a[] aVarArr2 = this.f43197f;
                if (i2 < aVarArr2.length) {
                    this.f43194b.add(aVarArr2[i2]);
                    i2++;
                } else {
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    public void m29642a() {
        this.f43194b.clear();
        this.f43193a.clear();
    }

    /* renamed from: b */
    public void m29639b() {
        C12431g gVar = this.f43196d;
        if (gVar != null) {
            gVar.mo28353e();
            this.f43196d = null;
        }
        C12441i.m29998a(this.f43197f);
        this.f43197f = null;
        m29642a();
    }
}
