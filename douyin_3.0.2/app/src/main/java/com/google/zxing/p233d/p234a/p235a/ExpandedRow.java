package com.google.zxing.p233d.p234a.p235a;

import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.zxing.d.a.a.c */
/* loaded from: classes.dex */
final class ExpandedRow {

    /* renamed from: a */
    private final List<ExpandedPair> f24002a;

    /* renamed from: b */
    private final int f24003b;

    /* renamed from: c */
    private final boolean f24004c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ExpandedRow(List<ExpandedPair> list, int i, boolean z) {
        this.f24002a = new ArrayList(list);
        this.f24003b = i;
        this.f24004c = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public List<ExpandedPair> m12935a() {
        return this.f24002a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m12933b() {
        return this.f24003b;
    }

    /* renamed from: c */
    boolean m12932c() {
        return this.f24004c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m12934a(List<ExpandedPair> list) {
        return this.f24002a.equals(list);
    }

    public String toString() {
        return "{ " + this.f24002a + " }";
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ExpandedRow)) {
            return false;
        }
        ExpandedRow cVar = (ExpandedRow) obj;
        return this.f24002a.equals(cVar.m12935a()) && this.f24004c == cVar.f24004c;
    }

    public int hashCode() {
        return this.f24002a.hashCode() ^ Boolean.valueOf(this.f24004c).hashCode();
    }
}
