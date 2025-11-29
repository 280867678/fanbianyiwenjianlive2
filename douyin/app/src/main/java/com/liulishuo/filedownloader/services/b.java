package com.liulishuo.filedownloader.services;

import com.liulishuo.filedownloader.n0.d;
import com.liulishuo.filedownloader.n0.h;

/* compiled from: DefaultIdGenerator.java */
/* loaded from: classes2.dex */
public class b implements d.AbstractC0269d {
    @Override // com.liulishuo.filedownloader.n0.d.AbstractC0269d
    public int a(int i, String str, String str2, boolean z) {
        return a(str, str2, z);
    }

    @Override // com.liulishuo.filedownloader.n0.d.AbstractC0269d
    public int a(String str, String str2, boolean z) {
        if (z) {
            return h.n(h.a("%sp%s@dir", str, str2)).hashCode();
        }
        return h.n(h.a("%sp%s", str, str2)).hashCode();
    }
}
