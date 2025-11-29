package com.google.zxing.p233d.p234a.p235a;

import com.google.zxing.p233d.p234a.DataCharacter;
import com.google.zxing.p233d.p234a.FinderPattern;

/* renamed from: com.google.zxing.d.a.a.b */
/* loaded from: classes.dex */
final class ExpandedPair {

    /* renamed from: a */
    private final boolean f23998a;

    /* renamed from: b */
    private final DataCharacter f23999b;

    /* renamed from: c */
    private final DataCharacter f24000c;

    /* renamed from: d */
    private final FinderPattern f24001d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ExpandedPair(DataCharacter bVar, DataCharacter bVar2, FinderPattern cVar, boolean z) {
        this.f23999b = bVar;
        this.f24000c = bVar2;
        this.f24001d = cVar;
        this.f23998a = z;
    }

    /* renamed from: a */
    boolean m12942a() {
        return this.f23998a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public DataCharacter m12939b() {
        return this.f23999b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public DataCharacter m12938c() {
        return this.f24000c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public FinderPattern m12937d() {
        return this.f24001d;
    }

    /* renamed from: e */
    public boolean m12936e() {
        return this.f24000c == null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[ ");
        sb.append(this.f23999b);
        sb.append(" , ");
        sb.append(this.f24000c);
        sb.append(" : ");
        FinderPattern cVar = this.f24001d;
        sb.append(cVar == null ? "null" : Integer.valueOf(cVar.m12911a()));
        sb.append(" ]");
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ExpandedPair)) {
            return false;
        }
        ExpandedPair bVar = (ExpandedPair) obj;
        return m12940a(this.f23999b, bVar.f23999b) && m12940a(this.f24000c, bVar.f24000c) && m12940a(this.f24001d, bVar.f24001d);
    }

    /* renamed from: a */
    private static boolean m12940a(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public int hashCode() {
        return (m12941a(this.f23999b) ^ m12941a(this.f24000c)) ^ m12941a(this.f24001d);
    }

    /* renamed from: a */
    private static int m12941a(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }
}
