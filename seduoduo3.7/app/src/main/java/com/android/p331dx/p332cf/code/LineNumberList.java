package com.android.p331dx.p332cf.code;

import com.android.p331dx.util.FixedSizeList;

/* renamed from: com.android.dx.cf.code.LineNumberList */
/* loaded from: classes.dex */
public final class LineNumberList extends FixedSizeList {

    /* renamed from: c */
    public static final LineNumberList f9356c = new LineNumberList(0);

    /* renamed from: com.android.dx.cf.code.LineNumberList$Item */
    /* loaded from: classes.dex */
    public static class Item {

        /* renamed from: a */
        public final int f9357a;

        /* renamed from: b */
        public final int f9358b;

        public Item(int i, int i2) {
            if (i < 0) {
                throw new IllegalArgumentException("startPc < 0");
            } else if (i2 >= 0) {
                this.f9357a = i;
                this.f9358b = i2;
            } else {
                throw new IllegalArgumentException("lineNumber < 0");
            }
        }

        /* renamed from: a */
        public int m34918a() {
            return this.f9358b;
        }

        /* renamed from: b */
        public int m34917b() {
            return this.f9357a;
        }
    }

    public LineNumberList(int i) {
        super(i);
    }

    /* renamed from: a */
    public static LineNumberList m34920a(LineNumberList lineNumberList, LineNumberList lineNumberList2) {
        if (lineNumberList == f9356c) {
            return lineNumberList2;
        }
        int size = lineNumberList.size();
        int size2 = lineNumberList2.size();
        LineNumberList lineNumberList3 = new LineNumberList(size + size2);
        for (int i = 0; i < size; i++) {
            lineNumberList3.m34921a(i, lineNumberList.get(i));
        }
        for (int i2 = 0; i2 < size2; i2++) {
            lineNumberList3.m34921a(size + i2, lineNumberList2.get(i2));
        }
        return lineNumberList3;
    }

    /* renamed from: f */
    public int m34919f(int i) {
        int size = size();
        int i2 = -1;
        int i3 = -1;
        for (int i4 = 0; i4 < size; i4++) {
            Item item = get(i4);
            int b = item.m34917b();
            if (b <= i && b > i2) {
                i3 = item.m34918a();
                if (b == i) {
                    break;
                }
                i2 = b;
            }
        }
        return i3;
    }

    public Item get(int i) {
        return (Item) m33318c(i);
    }

    /* renamed from: a */
    public void m34921a(int i, Item item) {
        if (item != null) {
            m33322a(i, (Object) item);
            return;
        }
        throw new NullPointerException("item == null");
    }

    /* renamed from: a */
    public void m34922a(int i, int i2, int i3) {
        m33322a(i, (Object) new Item(i2, i3));
    }
}
