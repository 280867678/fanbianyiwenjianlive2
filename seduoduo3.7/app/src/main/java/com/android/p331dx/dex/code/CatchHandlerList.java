package com.android.p331dx.dex.code;

import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.util.FixedSizeList;
import com.android.p331dx.util.Hex;

/* renamed from: com.android.dx.dex.code.CatchHandlerList */
/* loaded from: classes.dex */
public final class CatchHandlerList extends FixedSizeList implements Comparable<CatchHandlerList> {

    /* renamed from: c */
    public static final CatchHandlerList f9619c = new CatchHandlerList(0);

    public CatchHandlerList(int i) {
        super(i);
    }

    /* renamed from: a */
    public String m34567a(String str, String str2) {
        StringBuilder sb = new StringBuilder(100);
        int size = size();
        sb.append(str);
        sb.append(str2);
        sb.append("catch ");
        for (int i = 0; i < size; i++) {
            Entry entry = get(i);
            if (i != 0) {
                sb.append(",\n");
                sb.append(str);
                sb.append("  ");
            }
            if (i != size - 1 || !m34566r()) {
                sb.append(entry.m34565a().mo33264c());
            } else {
                sb.append("<any>");
            }
            sb.append(" -> ");
            sb.append(Hex.m33307f(entry.m34563c()));
        }
        return sb.toString();
    }

    @Override // com.android.p331dx.util.FixedSizeList, com.android.p331dx.util.ToHuman
    /* renamed from: c */
    public String mo33264c() {
        return m34567a("", "");
    }

    public Entry get(int i) {
        return (Entry) m33318c(i);
    }

    /* renamed from: r */
    public boolean m34566r() {
        int size = size();
        if (size == 0) {
            return false;
        }
        return get(size - 1).m34565a().equals(CstType.f10819b);
    }

    /* renamed from: com.android.dx.dex.code.CatchHandlerList$Entry */
    /* loaded from: classes.dex */
    public static class Entry implements Comparable<Entry> {

        /* renamed from: a */
        public final CstType f9620a;

        /* renamed from: b */
        public final int f9621b;

        public Entry(CstType cstType, int i) {
            if (i < 0) {
                throw new IllegalArgumentException("handler < 0");
            } else if (cstType != null) {
                this.f9621b = i;
                this.f9620a = cstType;
            } else {
                throw new NullPointerException("exceptionType == null");
            }
        }

        /* renamed from: a */
        public int compareTo(Entry entry) {
            int i = this.f9621b;
            int i2 = entry.f9621b;
            if (i < i2) {
                return -1;
            }
            if (i > i2) {
                return 1;
            }
            return this.f9620a.compareTo((Constant) entry.f9620a);
        }

        /* renamed from: c */
        public int m34563c() {
            return this.f9621b;
        }

        public boolean equals(Object obj) {
            return (obj instanceof Entry) && compareTo((Entry) obj) == 0;
        }

        public int hashCode() {
            return (this.f9621b * 31) + this.f9620a.hashCode();
        }

        /* renamed from: a */
        public CstType m34565a() {
            return this.f9620a;
        }
    }

    /* renamed from: a */
    public void m34569a(int i, CstType cstType, int i2) {
        m33322a(i, new Entry(cstType, i2));
    }

    /* renamed from: a */
    public int compareTo(CatchHandlerList catchHandlerList) {
        if (this == catchHandlerList) {
            return 0;
        }
        int size = size();
        int size2 = catchHandlerList.size();
        int min = Math.min(size, size2);
        for (int i = 0; i < min; i++) {
            int a = get(i).compareTo(catchHandlerList.get(i));
            if (a != 0) {
                return a;
            }
        }
        if (size < size2) {
            return -1;
        }
        return size > size2 ? 1 : 0;
    }
}
