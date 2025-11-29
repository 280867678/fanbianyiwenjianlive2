package com.android.p331dx.p332cf.code;

import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.rop.type.StdTypeList;
import com.android.p331dx.rop.type.TypeList;
import com.android.p331dx.util.FixedSizeList;
import com.android.p331dx.util.IntList;

/* renamed from: com.android.dx.cf.code.ByteCatchList */
/* loaded from: classes.dex */
public final class ByteCatchList extends FixedSizeList {

    /* renamed from: c */
    public static final ByteCatchList f9331c = new ByteCatchList(0);

    /* renamed from: com.android.dx.cf.code.ByteCatchList$Item */
    /* loaded from: classes.dex */
    public static class Item {

        /* renamed from: a */
        public final int f9332a;

        /* renamed from: b */
        public final int f9333b;

        /* renamed from: c */
        public final int f9334c;

        /* renamed from: d */
        public final CstType f9335d;

        public Item(int i, int i2, int i3, CstType cstType) {
            if (i < 0) {
                throw new IllegalArgumentException("startPc < 0");
            } else if (i2 < i) {
                throw new IllegalArgumentException("endPc < startPc");
            } else if (i3 >= 0) {
                this.f9332a = i;
                this.f9333b = i2;
                this.f9334c = i3;
                this.f9335d = cstType;
            } else {
                throw new IllegalArgumentException("handlerPc < 0");
            }
        }

        /* renamed from: a */
        public int m34978a() {
            return this.f9333b;
        }

        /* renamed from: b */
        public CstType m34976b() {
            CstType cstType = this.f9335d;
            return cstType != null ? cstType : CstType.f10819b;
        }

        /* renamed from: c */
        public int m34975c() {
            return this.f9334c;
        }

        /* renamed from: d */
        public int m34974d() {
            return this.f9332a;
        }

        /* renamed from: a */
        public boolean m34977a(int i) {
            return i >= this.f9332a && i < this.f9333b;
        }
    }

    public ByteCatchList(int i) {
        super(i);
    }

    /* renamed from: a */
    public int m34985a() {
        return (size() * 8) + 2;
    }

    /* renamed from: f */
    public ByteCatchList m34981f(int i) {
        int size = size();
        Item[] itemArr = new Item[size];
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Item item = get(i3);
            if (item.m34977a(i) && m34982a(item, itemArr, i2)) {
                itemArr[i2] = item;
                i2++;
            }
        }
        if (i2 == 0) {
            return f9331c;
        }
        ByteCatchList byteCatchList = new ByteCatchList(i2);
        for (int i4 = 0; i4 < i2; i4++) {
            byteCatchList.m34983a(i4, itemArr[i4]);
        }
        byteCatchList.mo33273j();
        return byteCatchList;
    }

    /* renamed from: g */
    public IntList m34980g(int i) {
        if (i >= -1) {
            int i2 = i >= 0 ? 1 : 0;
            int size = size();
            if (size != 0) {
                IntList intList = new IntList(size + i2);
                for (int i3 = 0; i3 < size; i3++) {
                    intList.m33300c(get(i3).m34975c());
                }
                if (i2 != 0) {
                    intList.m33300c(i);
                }
                intList.mo33273j();
                return intList;
            } else if (i2 != 0) {
                return IntList.m33295g(i);
            } else {
                return IntList.f11136b;
            }
        } else {
            throw new IllegalArgumentException("noException < -1");
        }
    }

    public Item get(int i) {
        return (Item) m33318c(i);
    }

    /* renamed from: r */
    public TypeList m34979r() {
        int size = size();
        if (size == 0) {
            return StdTypeList.f10859c;
        }
        StdTypeList stdTypeList = new StdTypeList(size);
        for (int i = 0; i < size; i++) {
            stdTypeList.m33741a(i, get(i).m34976b().m33762i());
        }
        stdTypeList.mo33273j();
        return stdTypeList;
    }

    /* renamed from: a */
    public void m34983a(int i, Item item) {
        if (item != null) {
            m33322a(i, (Object) item);
            return;
        }
        throw new NullPointerException("item == null");
    }

    /* renamed from: a */
    public void m34984a(int i, int i2, int i3, int i4, CstType cstType) {
        m33322a(i, (Object) new Item(i2, i3, i4, cstType));
    }

    /* renamed from: a */
    public static boolean m34982a(Item item, Item[] itemArr, int i) {
        CstType b = item.m34976b();
        for (int i2 = 0; i2 < i; i2++) {
            CstType b2 = itemArr[i2].m34976b();
            if (b2 == b || b2 == CstType.f10819b) {
                return false;
            }
        }
        return true;
    }
}
