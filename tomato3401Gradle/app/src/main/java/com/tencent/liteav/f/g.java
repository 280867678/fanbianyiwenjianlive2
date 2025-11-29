package com.tencent.liteav.f;

import com.tencent.liteav.i.a;
import java.util.List;

/* compiled from: SpeedFilterChain.java */
/* loaded from: classes3.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    private static g f1104a;

    /* renamed from: b  reason: collision with root package name */
    private List<a.i> f1105b;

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

    public static g a() {
        if (f1104a == null) {
            f1104a = new g();
        }
        return f1104a;
    }

    private g() {
    }

    public void a(List<a.i> list) {
        this.f1105b = list;
    }

    public List<a.i> b() {
        return this.f1105b;
    }

    public boolean c() {
        List<a.i> list = this.f1105b;
        if (!(list == null || list.size() == 0)) {
            for (a.i iVar : this.f1105b) {
                if (iVar.f1217a != 2) {
                    return true;
                }
            }
        }
        return false;
    }

    public float a(long j) {
        List<a.i> list = this.f1105b;
        if (list == null || list.size() == 0) {
            return 1.0f;
        }
        for (a.i iVar : this.f1105b) {
            if (j > iVar.f1218b * 1000 && j < iVar.c * 1000) {
                return a(iVar.f1217a);
            }
        }
        return 1.0f;
    }

    public void d() {
        List<a.i> list = this.f1105b;
        if (list != null) {
            list.clear();
        }
        this.f1105b = null;
    }

    public long b(long j) {
        List<a.i> b2 = a().b();
        for (int i = 0; i < b2.size(); i++) {
            a.i iVar = b2.get(i);
            float a2 = a(iVar.f1217a);
            long j2 = (iVar.c - iVar.f1218b) * 1000;
            j = (j + (((float) j2) / a2)) - j2;
        }
        return j;
    }
}
