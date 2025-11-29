package com.google.zxing.oned.rss.expanded;

import com.google.zxing.oned.rss.DataCharacter;
import com.google.zxing.oned.rss.FinderPattern;

/* loaded from: classes2.dex */
public final class ExpandedPair {

    /* renamed from: a */
    public final DataCharacter f28368a;

    /* renamed from: b */
    public final DataCharacter f28369b;

    /* renamed from: c */
    public final FinderPattern f28370c;

    /* renamed from: a */
    public static boolean m15079a(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ExpandedPair)) {
            return false;
        }
        ExpandedPair expandedPair = (ExpandedPair) obj;
        return m15079a(this.f28368a, expandedPair.f28368a) && m15079a(this.f28369b, expandedPair.f28369b) && m15079a(this.f28370c, expandedPair.f28370c);
    }

    public int hashCode() {
        return (m15080a(this.f28368a) ^ m15080a(this.f28369b)) ^ m15080a(this.f28370c);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[ ");
        sb.append(this.f28368a);
        sb.append(" , ");
        sb.append(this.f28369b);
        sb.append(" : ");
        FinderPattern finderPattern = this.f28370c;
        sb.append(finderPattern == null ? "null" : Integer.valueOf(finderPattern.m15081a()));
        sb.append(" ]");
        return sb.toString();
    }

    /* renamed from: a */
    public static int m15080a(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }
}
