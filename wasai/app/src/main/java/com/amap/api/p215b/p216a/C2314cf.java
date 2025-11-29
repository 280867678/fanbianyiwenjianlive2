package com.amap.api.p215b.p216a;

import java.io.File;

/* compiled from: FileNumUpdateStrategy.java */
/* renamed from: com.amap.api.b.a.cf */
/* loaded from: classes.dex */
public class C2314cf extends AbstractC2318cj {

    /* renamed from: b */
    private int f11215b;

    /* renamed from: c */
    private String f11216c;

    public C2314cf(int i, String str, AbstractC2318cj cjVar) {
        super(cjVar);
        this.f11215b = i;
        this.f11216c = str;
    }

    @Override // com.amap.api.p215b.p216a.AbstractC2318cj
    /* renamed from: a */
    protected boolean mo13330a() {
        return m13338a(this.f11216c) >= this.f11215b;
    }

    /* renamed from: a */
    public int m13338a(String str) {
        try {
            File file = new File(str);
            if (!file.exists()) {
                return 0;
            }
            return file.list().length;
        } catch (Throwable th) {
            C2226ae.m13664c(th, "fus", "gfn");
            return 0;
        }
    }
}
