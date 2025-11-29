package com.android.p331dx.merge;

import com.android.dex.ClassDef;
import java.util.Comparator;

/* renamed from: com.android.dx.merge.SortableType */
/* loaded from: classes.dex */
public final class SortableType {

    /* renamed from: a */
    public static final Comparator<SortableType> f10460a = new Comparator<SortableType>() { // from class: com.android.dx.merge.SortableType.1
        /* renamed from: a */
        public int compare(SortableType sortableType, SortableType sortableType2) {
            int a;
            int a2;
            if (sortableType == sortableType2) {
                return 0;
            }
            if (sortableType2 == null) {
                return -1;
            }
            if (sortableType == null) {
                return 1;
            }
            if (sortableType.f10462c != sortableType2.f10462c) {
                a = sortableType.f10462c;
                a2 = sortableType2.f10462c;
            } else {
                a = sortableType.m34079a();
                a2 = sortableType2.m34079a();
            }
            return a - a2;
        }
    };

    /* renamed from: b */
    public final ClassDef f10461b;

    /* renamed from: c */
    public int f10462c;

    /* renamed from: a */
    public int m34079a() {
        return this.f10461b.m35199a();
    }
}
