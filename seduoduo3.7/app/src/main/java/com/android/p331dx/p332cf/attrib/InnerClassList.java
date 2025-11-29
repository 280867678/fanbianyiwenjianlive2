package com.android.p331dx.p332cf.attrib;

import com.android.p331dx.rop.cst.CstString;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.util.FixedSizeList;

/* renamed from: com.android.dx.cf.attrib.InnerClassList */
/* loaded from: classes.dex */
public final class InnerClassList extends FixedSizeList {

    /* renamed from: com.android.dx.cf.attrib.InnerClassList$Item */
    /* loaded from: classes.dex */
    public static class Item {

        /* renamed from: a */
        public final CstType f9295a;

        /* renamed from: b */
        public final CstType f9296b;

        /* renamed from: c */
        public final CstString f9297c;

        /* renamed from: d */
        public final int f9298d;

        public Item(CstType cstType, CstType cstType2, CstString cstString, int i) {
            if (cstType != null) {
                this.f9295a = cstType;
                this.f9296b = cstType2;
                this.f9297c = cstString;
                this.f9298d = i;
                return;
            }
            throw new NullPointerException("innerClass == null");
        }

        /* renamed from: a */
        public int m35023a() {
            return this.f9298d;
        }

        /* renamed from: b */
        public CstType m35022b() {
            return this.f9295a;
        }

        /* renamed from: c */
        public CstString m35021c() {
            return this.f9297c;
        }

        /* renamed from: d */
        public CstType m35020d() {
            return this.f9296b;
        }
    }

    public InnerClassList(int i) {
        super(i);
    }

    /* renamed from: a */
    public void m35024a(int i, CstType cstType, CstType cstType2, CstString cstString, int i2) {
        m33322a(i, new Item(cstType, cstType2, cstString, i2));
    }

    public Item get(int i) {
        return (Item) m33318c(i);
    }
}
