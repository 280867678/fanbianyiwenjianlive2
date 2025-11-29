package com.google.zxing.s.c0.g;

import com.google.zxing.s.c0.c;

/* compiled from: ExpandedPair.java */
/* loaded from: classes2.dex */
final class b {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f7571a;

    /* renamed from: b  reason: collision with root package name */
    private final com.google.zxing.s.c0.b f7572b;

    /* renamed from: c  reason: collision with root package name */
    private final com.google.zxing.s.c0.b f7573c;

    /* renamed from: d  reason: collision with root package name */
    private final c f7574d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(com.google.zxing.s.c0.b bVar, com.google.zxing.s.c0.b bVar2, c cVar, boolean z) {
        this.f7572b = bVar;
        this.f7573c = bVar2;
        this.f7574d = cVar;
        this.f7571a = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c a() {
        return this.f7574d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.google.zxing.s.c0.b b() {
        return this.f7572b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.google.zxing.s.c0.b c() {
        return this.f7573c;
    }

    boolean d() {
        return this.f7571a;
    }

    public boolean e() {
        return this.f7573c == null;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return a(this.f7572b, bVar.f7572b) && a(this.f7573c, bVar.f7573c) && a(this.f7574d, bVar.f7574d);
    }

    public int hashCode() {
        return (a(this.f7572b) ^ a(this.f7573c)) ^ a(this.f7574d);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[ ");
        sb.append(this.f7572b);
        sb.append(" , ");
        sb.append(this.f7573c);
        sb.append(" : ");
        c cVar = this.f7574d;
        sb.append(cVar == null ? "null" : Integer.valueOf(cVar.c()));
        sb.append(" ]");
        return sb.toString();
    }

    private static boolean a(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    private static int a(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }
}
