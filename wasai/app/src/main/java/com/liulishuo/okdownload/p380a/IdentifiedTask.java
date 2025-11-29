package com.liulishuo.okdownload.p380a;

import java.io.File;

/* renamed from: com.liulishuo.okdownload.a.a */
/* loaded from: classes.dex */
public abstract class IdentifiedTask {

    /* renamed from: f */
    public static final File f16695f = new File("");

    /* renamed from: c */
    public abstract int mo7037c();

    /* renamed from: d */
    public abstract String mo7036d();

    /* renamed from: i */
    public abstract String mo7035i();

    /* renamed from: k */
    protected abstract File mo7034k();

    /* renamed from: l */
    public abstract File mo7033l();

    /* renamed from: a */
    public boolean m7325a(IdentifiedTask aVar) {
        if (!mo7035i().equals(aVar.mo7035i()) || mo7035i().equals("") || mo7033l().equals(f16695f)) {
            return false;
        }
        if (mo7034k().equals(aVar.mo7034k())) {
            return true;
        }
        if (!mo7033l().equals(aVar.mo7033l())) {
            return false;
        }
        String d = mo7036d();
        String d2 = aVar.mo7036d();
        return (d2 == null || d == null || !d2.equals(d)) ? false : true;
    }
}
