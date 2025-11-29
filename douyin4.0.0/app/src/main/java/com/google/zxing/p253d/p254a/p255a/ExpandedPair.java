package com.google.zxing.p253d.p254a.p255a;

import com.google.zxing.p253d.p254a.DataCharacter;
import com.google.zxing.p253d.p254a.FinderPattern;

/* renamed from: com.google.zxing.d.a.a.b */
/* loaded from: classes2.dex */
final class ExpandedPair {

    /* renamed from: a */
    private final boolean f26024a;

    /* renamed from: b */
    private final DataCharacter f26025b;

    /* renamed from: c */
    private final DataCharacter f26026c;

    /* renamed from: d */
    private final FinderPattern f26027d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ExpandedPair(DataCharacter bVar, DataCharacter bVar2, FinderPattern cVar, boolean z) {
        this.f26025b = bVar;
        this.f26026c = bVar2;
        this.f26027d = cVar;
        this.f26024a = z;
    }

    /* renamed from: a */
    boolean m15527a() {
        return this.f26024a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public DataCharacter m15524b() {
        return this.f26025b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public DataCharacter m15523c() {
        return this.f26026c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public FinderPattern m15522d() {
        return this.f26027d;
    }

    /* renamed from: e */
    public boolean m15521e() {
        return this.f26026c == null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[ ");
        sb.append(this.f26025b);
        sb.append(" , ");
        sb.append(this.f26026c);
        sb.append(" : ");
        FinderPattern cVar = this.f26027d;
        sb.append(cVar == null ? "null" : Integer.valueOf(cVar.m15496a()));
        sb.append(" ]");
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ExpandedPair)) {
            return false;
        }
        ExpandedPair bVar = (ExpandedPair) obj;
        return m15525a(this.f26025b, bVar.f26025b) && m15525a(this.f26026c, bVar.f26026c) && m15525a(this.f26027d, bVar.f26027d);
    }

    /* renamed from: a */
    private static boolean m15525a(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public int hashCode() {
        return (m15526a(this.f26025b) ^ m15526a(this.f26026c)) ^ m15526a(this.f26027d);
    }

    /* renamed from: a */
    private static int m15526a(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }
}
