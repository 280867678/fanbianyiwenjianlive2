package com.android.p331dx.dex.code;

import com.android.p331dx.dex.DexOptions;
import java.util.ArrayList;

/* renamed from: com.android.dx.dex.code.OutputCollector */
/* loaded from: classes.dex */
public final class OutputCollector {

    /* renamed from: a */
    public final OutputFinisher f9896a;

    /* renamed from: b */
    public ArrayList<DalvInsn> f9897b;

    public OutputCollector(DexOptions dexOptions, int i, int i2, int i3, int i4) {
        this.f9896a = new OutputFinisher(dexOptions, i, i3, i4);
        this.f9897b = new ArrayList<>(i2);
    }

    /* renamed from: a */
    public void m34440a(DalvInsn dalvInsn) {
        this.f9896a.m34432a(dalvInsn);
    }

    /* renamed from: b */
    public void m34438b(DalvInsn dalvInsn) {
        this.f9897b.add(dalvInsn);
    }

    /* renamed from: a */
    public void m34441a(int i, CodeAddress codeAddress) {
        this.f9896a.m34435a(i, codeAddress);
    }

    /* renamed from: b */
    public OutputFinisher m34439b() {
        if (this.f9897b != null) {
            m34442a();
            return this.f9896a;
        }
        throw new UnsupportedOperationException("already processed");
    }

    /* renamed from: a */
    public final void m34442a() {
        int size = this.f9897b.size();
        for (int i = 0; i < size; i++) {
            this.f9896a.m34432a(this.f9897b.get(i));
        }
        this.f9897b = null;
    }
}
