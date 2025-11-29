package com.google.android.gms.common.data;

import android.os.Bundle;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class h {
    @KeepForSdk

    /* renamed from: a  reason: collision with root package name */
    public static final String f5942a = "next_page_token";
    @KeepForSdk

    /* renamed from: b  reason: collision with root package name */
    public static final String f5943b = "prev_page_token";

    private h() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T, E extends j<T>> ArrayList<T> a(b<E> bVar) {
        ArrayList<T> arrayList = (ArrayList<T>) new ArrayList(bVar.getCount());
        try {
            for (E e : bVar) {
                arrayList.add(e.b());
            }
            return arrayList;
        } finally {
            bVar.close();
        }
    }

    public static boolean b(b<?> bVar) {
        return bVar != null && bVar.getCount() > 0;
    }

    public static boolean c(b<?> bVar) {
        Bundle metadata = bVar.getMetadata();
        return (metadata == null || metadata.getString(f5942a) == null) ? false : true;
    }

    public static boolean d(b<?> bVar) {
        Bundle metadata = bVar.getMetadata();
        return (metadata == null || metadata.getString(f5943b) == null) ? false : true;
    }
}
