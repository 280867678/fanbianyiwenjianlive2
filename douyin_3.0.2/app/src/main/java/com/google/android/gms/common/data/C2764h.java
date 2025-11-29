package com.google.android.gms.common.data;

import android.os.Bundle;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.ArrayList;

/* renamed from: com.google.android.gms.common.data.h */
/* loaded from: classes.dex */
public final class C2764h {
    @KeepForSdk

    /* renamed from: a */
    public static final String f19312a = "next_page_token";
    @KeepForSdk

    /* renamed from: b */
    public static final String f19313b = "prev_page_token";

    private C2764h() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static <T, E extends AbstractC2766j<T>> ArrayList<T> m19217a(AbstractC2757b<E> bVar) {
        ArrayList<T> arrayList = (ArrayList<T>) new ArrayList(bVar.mo19213a());
        try {
            for (E e : bVar) {
                arrayList.add(e.m19206a());
            }
            return arrayList;
        } finally {
            bVar.mo19247c();
        }
    }

    /* renamed from: b */
    public static boolean m19216b(AbstractC2757b<?> bVar) {
        Bundle b = bVar.mo19248b();
        return (b == null || b.getString(f19312a) == null) ? false : true;
    }

    /* renamed from: c */
    public static boolean m19215c(AbstractC2757b<?> bVar) {
        Bundle b = bVar.mo19248b();
        return (b == null || b.getString(f19313b) == null) ? false : true;
    }

    /* renamed from: d */
    public static boolean m19214d(AbstractC2757b<?> bVar) {
        return bVar != null && bVar.mo19213a() > 0;
    }
}
