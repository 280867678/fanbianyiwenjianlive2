package com.google.zxing.p253d.p254a.p255a;

import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.zxing.d.a.a.c */
/* loaded from: classes2.dex */
final class ExpandedRow {

    /* renamed from: a */
    private final List<ExpandedPair> f26028a;

    /* renamed from: b */
    private final int f26029b;

    /* renamed from: c */
    private final boolean f26030c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ExpandedRow(List<ExpandedPair> list, int i, boolean z) {
        this.f26028a = new ArrayList(list);
        this.f26029b = i;
        this.f26030c = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public List<ExpandedPair> m15520a() {
        return this.f26028a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m15518b() {
        return this.f26029b;
    }

    /* renamed from: c */
    boolean m15517c() {
        return this.f26030c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m15519a(List<ExpandedPair> list) {
        return this.f26028a.equals(list);
    }

    public String toString() {
        return "{ " + this.f26028a + " }";
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ExpandedRow)) {
            return false;
        }
        ExpandedRow cVar = (ExpandedRow) obj;
        return this.f26028a.equals(cVar.m15520a()) && this.f26030c == cVar.f26030c;
    }

    public int hashCode() {
        return this.f26028a.hashCode() ^ Boolean.valueOf(this.f26030c).hashCode();
    }
}
