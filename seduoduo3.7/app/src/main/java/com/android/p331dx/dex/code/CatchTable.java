package com.android.p331dx.dex.code;

import com.android.p331dx.util.FixedSizeList;

/* renamed from: com.android.dx.dex.code.CatchTable */
/* loaded from: classes.dex */
public final class CatchTable extends FixedSizeList implements Comparable<CatchTable> {

    /* renamed from: c */
    public static final CatchTable f9622c = new CatchTable(0);

    public CatchTable(int i) {
        super(i);
    }

    /* renamed from: a */
    public void m34562a(int i, Entry entry) {
        m33322a(i, (Object) entry);
    }

    public Entry get(int i) {
        return (Entry) m33318c(i);
    }

    /* renamed from: a */
    public int compareTo(CatchTable catchTable) {
        if (this == catchTable) {
            return 0;
        }
        int size = size();
        int size2 = catchTable.size();
        int min = Math.min(size, size2);
        for (int i = 0; i < min; i++) {
            int a = get(i).compareTo(catchTable.get(i));
            if (a != 0) {
                return a;
            }
        }
        if (size < size2) {
            return -1;
        }
        return size > size2 ? 1 : 0;
    }

    /* renamed from: com.android.dx.dex.code.CatchTable$Entry */
    /* loaded from: classes.dex */
    public static class Entry implements Comparable<Entry> {

        /* renamed from: a */
        public final int f9623a;

        /* renamed from: b */
        public final int f9624b;

        /* renamed from: c */
        public final CatchHandlerList f9625c;

        public Entry(int i, int i2, CatchHandlerList catchHandlerList) {
            if (i < 0) {
                throw new IllegalArgumentException("start < 0");
            } else if (i2 <= i) {
                throw new IllegalArgumentException("end <= start");
            } else if (!catchHandlerList.m33275h()) {
                this.f9623a = i;
                this.f9624b = i2;
                this.f9625c = catchHandlerList;
            } else {
                throw new IllegalArgumentException("handlers.isMutable()");
            }
        }

        /* renamed from: a */
        public int compareTo(Entry entry) {
            int i = this.f9623a;
            int i2 = entry.f9623a;
            if (i < i2) {
                return -1;
            }
            if (i > i2) {
                return 1;
            }
            int i3 = this.f9624b;
            int i4 = entry.f9624b;
            if (i3 < i4) {
                return -1;
            }
            if (i3 > i4) {
                return 1;
            }
            return this.f9625c.compareTo(entry.f9625c);
        }

        /* renamed from: c */
        public CatchHandlerList m34558c() {
            return this.f9625c;
        }

        /* renamed from: d */
        public int m34557d() {
            return this.f9623a;
        }

        public boolean equals(Object obj) {
            return (obj instanceof Entry) && compareTo((Entry) obj) == 0;
        }

        public int hashCode() {
            return (((this.f9623a * 31) + this.f9624b) * 31) + this.f9625c.hashCode();
        }

        /* renamed from: a */
        public int m34560a() {
            return this.f9624b;
        }
    }
}
