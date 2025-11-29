package com.google.zxing.oned.rss.expanded;

import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.zxing.oned.rss.expanded.c */
/* loaded from: classes4.dex */
final class C7143c {

    /* renamed from: a */
    private final List<C7142b> f23526a;

    /* renamed from: b */
    private final int f23527b;

    /* renamed from: c */
    private final boolean f23528c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7143c(List<C7142b> list, int i, boolean z) {
        this.f23526a = new ArrayList(list);
        this.f23527b = i;
        this.f23528c = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public List<C7142b> m46456a() {
        return this.f23526a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m46454b() {
        return this.f23527b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m46455a(List<C7142b> list) {
        return this.f23526a.equals(list);
    }

    public String toString() {
        return "{ " + this.f23526a + " }";
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C7143c)) {
            return false;
        }
        C7143c cVar = (C7143c) obj;
        return this.f23526a.equals(cVar.m46456a()) && this.f23528c == cVar.f23528c;
    }

    public int hashCode() {
        return this.f23526a.hashCode() ^ Boolean.valueOf(this.f23528c).hashCode();
    }
}
