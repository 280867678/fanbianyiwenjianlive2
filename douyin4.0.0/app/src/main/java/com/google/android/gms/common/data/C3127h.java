package com.google.android.gms.common.data;

import android.os.Bundle;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.ArrayList;

/* renamed from: com.google.android.gms.common.data.h */
/* loaded from: classes.dex */
public final class C3127h {
    @KeepForSdk

    /* renamed from: a */
    public static final String f21338a = "next_page_token";
    @KeepForSdk

    /* renamed from: b */
    public static final String f21339b = "prev_page_token";

    private C3127h() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static <T, E extends AbstractC3129j<T>> ArrayList<T> m21802a(AbstractC3120b<E> bVar) {
        ArrayList<T> arrayList = (ArrayList<T>) new ArrayList(bVar.mo21798a());
        try {
            for (E e : bVar) {
                arrayList.add(e.m21791a());
            }
            return arrayList;
        } finally {
            bVar.mo21832c();
        }
    }

    /* renamed from: b */
    public static boolean m21801b(AbstractC3120b<?> bVar) {
        Bundle b = bVar.mo21833b();
        return (b == null || b.getString(f21338a) == null) ? false : true;
    }

    /* renamed from: c */
    public static boolean m21800c(AbstractC3120b<?> bVar) {
        Bundle b = bVar.mo21833b();
        return (b == null || b.getString(f21339b) == null) ? false : true;
    }

    /* renamed from: d */
    public static boolean m21799d(AbstractC3120b<?> bVar) {
        return bVar != null && bVar.mo21798a() > 0;
    }
}
