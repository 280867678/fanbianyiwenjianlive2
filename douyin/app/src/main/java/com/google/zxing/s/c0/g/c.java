package com.google.zxing.s.c0.g;

import java.util.ArrayList;
import java.util.List;

/* compiled from: ExpandedRow.java */
/* loaded from: classes2.dex */
final class c {

    /* renamed from: a  reason: collision with root package name */
    private final List<b> f7575a;

    /* renamed from: b  reason: collision with root package name */
    private final int f7576b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f7577c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(List<b> list, int i, boolean z) {
        this.f7575a = new ArrayList(list);
        this.f7576b = i;
        this.f7577c = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<b> a() {
        return this.f7575a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        return this.f7576b;
    }

    boolean c() {
        return this.f7577c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f7575a.equals(cVar.a()) && this.f7577c == cVar.f7577c;
    }

    public int hashCode() {
        return this.f7575a.hashCode() ^ Boolean.valueOf(this.f7577c).hashCode();
    }

    public String toString() {
        return "{ " + this.f7575a + " }";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(List<b> list) {
        return this.f7575a.equals(list);
    }
}
