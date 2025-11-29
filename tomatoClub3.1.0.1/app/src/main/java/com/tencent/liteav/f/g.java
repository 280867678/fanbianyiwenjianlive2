package com.tencent.liteav.f;

import com.tencent.liteav.i.a;
import java.util.List;

/* compiled from: SpeedFilterChain.java */
/* loaded from: classes2.dex */
public class g {
    private static g a;
    private List<a.i> b;

    private g() {
    }

    public static g a() {
        if (a == null) {
            a = new g();
        }
        return a;
    }

    public float a(int i) {
        if (i == 0) {
            return 0.25f;
        }
        if (i == 1) {
            return 0.5f;
        }
        if (i == 2) {
            return 1.0f;
        }
        if (i != 3) {
            return i != 4 ? 1.0f : 2.0f;
        }
        return 1.5f;
    }

    public List<a.i> b() {
        return this.b;
    }

    public boolean c() {
        List<a.i> list = this.b;
        if (!(list == null || list.size() == 0)) {
            for (a.i iVar : this.b) {
                if (iVar.a != 2) {
                    return true;
                }
            }
        }
        return false;
    }

    public void d() {
        List<a.i> list = this.b;
        if (list != null) {
            list.clear();
        }
        this.b = null;
    }

    public long b(long j) {
        List<a.i> b = a().b();
        for (int i = 0; i < b.size(); i++) {
            a.i iVar = b.get(i);
            float a2 = a(iVar.a);
            long j2 = (iVar.c - iVar.b) * 1000;
            j = (j + (((float) j2) / a2)) - j2;
        }
        return j;
    }

    public void a(List<a.i> list) {
        this.b = list;
    }

    public float a(long j) {
        List<a.i> list = this.b;
        if (list == null || list.size() == 0) {
            return 1.0f;
        }
        for (a.i iVar : this.b) {
            if (j > iVar.b * 1000 && j < iVar.c * 1000) {
                return a(iVar.a);
            }
        }
        return 1.0f;
    }
}
