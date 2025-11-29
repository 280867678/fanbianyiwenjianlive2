package com.p232b;

import java.io.File;

/* compiled from: FileNumUpdateStrategy.java */
/* renamed from: com.b.bl */
/* loaded from: classes.dex */
public final class C2572bl extends AbstractC2576bp {

    /* renamed from: b */
    private int f12566b;

    /* renamed from: c */
    private String f12567c;

    public C2572bl(int i, String str, AbstractC2576bp bpVar) {
        super(bpVar);
        this.f12566b = i;
        this.f12567c = str;
    }

    /* renamed from: a */
    private static int m12405a(String str) {
        try {
            File file = new File(str);
            if (!file.exists()) {
                return 0;
            }
            return file.list().length;
        } catch (Throwable th) {
            C2664k.m11672b(th, "fus", "gfn");
            return 0;
        }
    }

    @Override // com.p232b.AbstractC2576bp
    /* renamed from: a */
    protected final boolean mo12400a() {
        return m12405a(this.f12567c) >= this.f12566b;
    }
}
