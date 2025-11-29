package com.android.p331dx.p332cf.code;

import com.android.p331dx.rop.code.LocalItem;
import com.android.p331dx.rop.cst.CstString;
import com.android.p331dx.rop.type.Type;
import com.android.p331dx.util.FixedSizeList;

/* renamed from: com.android.dx.cf.code.LocalVariableList */
/* loaded from: classes.dex */
public final class LocalVariableList extends FixedSizeList {

    /* renamed from: c */
    public static final LocalVariableList f9359c = new LocalVariableList(0);

    /* renamed from: com.android.dx.cf.code.LocalVariableList$Item */
    /* loaded from: classes.dex */
    public static class Item {

        /* renamed from: a */
        public final int f9360a;

        /* renamed from: b */
        public final int f9361b;

        /* renamed from: c */
        public final CstString f9362c;

        /* renamed from: d */
        public final CstString f9363d;

        /* renamed from: e */
        public final CstString f9364e;

        /* renamed from: f */
        public final int f9365f;

        public Item(int i, int i2, CstString cstString, CstString cstString2, CstString cstString3, int i3) {
            if (i < 0) {
                throw new IllegalArgumentException("startPc < 0");
            } else if (i2 < 0) {
                throw new IllegalArgumentException("length < 0");
            } else if (cstString == null) {
                throw new NullPointerException("name == null");
            } else if (cstString2 == null && cstString3 == null) {
                throw new NullPointerException("(descriptor == null) && (signature == null)");
            } else if (i3 >= 0) {
                this.f9360a = i;
                this.f9361b = i2;
                this.f9362c = cstString;
                this.f9363d = cstString2;
                this.f9364e = cstString3;
                this.f9365f = i3;
            } else {
                throw new IllegalArgumentException("index < 0");
            }
        }

        /* renamed from: b */
        public final CstString m34906b() {
            return this.f9364e;
        }

        /* renamed from: c */
        public Type m34904c() {
            return Type.m33727a(this.f9363d.m33772j());
        }

        /* renamed from: a */
        public LocalItem m34910a() {
            return LocalItem.m33997b(this.f9362c, this.f9364e);
        }

        /* renamed from: b */
        public boolean m34905b(Item item) {
            return this.f9360a == item.f9360a && this.f9361b == item.f9361b && this.f9365f == item.f9365f && this.f9362c.equals(item.f9362c);
        }

        /* renamed from: a */
        public Item m34907a(CstString cstString) {
            return new Item(this.f9360a, this.f9361b, this.f9362c, this.f9363d, cstString, this.f9365f);
        }

        /* renamed from: a */
        public boolean m34909a(int i, int i2) {
            int i3;
            return i2 == this.f9365f && i >= (i3 = this.f9360a) && i < i3 + this.f9361b;
        }
    }

    public LocalVariableList(int i) {
        super(i);
    }

    /* renamed from: a */
    public static LocalVariableList m34912a(LocalVariableList localVariableList, LocalVariableList localVariableList2) {
        if (localVariableList == f9359c) {
            return localVariableList2;
        }
        int size = localVariableList.size();
        int size2 = localVariableList2.size();
        LocalVariableList localVariableList3 = new LocalVariableList(size + size2);
        for (int i = 0; i < size; i++) {
            localVariableList3.m34914a(i, localVariableList.get(i));
        }
        for (int i2 = 0; i2 < size2; i2++) {
            localVariableList3.m34914a(size + i2, localVariableList2.get(i2));
        }
        localVariableList3.mo33273j();
        return localVariableList3;
    }

    /* renamed from: b */
    public static LocalVariableList m34911b(LocalVariableList localVariableList, LocalVariableList localVariableList2) {
        int size = localVariableList.size();
        LocalVariableList localVariableList3 = new LocalVariableList(size);
        for (int i = 0; i < size; i++) {
            Item item = localVariableList.get(i);
            Item a = localVariableList2.m34913a(item);
            if (a != null) {
                item = item.m34907a(a.m34906b());
            }
            localVariableList3.m34914a(i, item);
        }
        localVariableList3.mo33273j();
        return localVariableList3;
    }

    public Item get(int i) {
        return (Item) m33318c(i);
    }

    /* renamed from: a */
    public void m34914a(int i, Item item) {
        if (item != null) {
            m33322a(i, (Object) item);
            return;
        }
        throw new NullPointerException("item == null");
    }

    /* renamed from: a */
    public void m34915a(int i, int i2, int i3, CstString cstString, CstString cstString2, CstString cstString3, int i4) {
        m33322a(i, (Object) new Item(i2, i3, cstString, cstString2, cstString3, i4));
    }

    /* renamed from: a */
    public Item m34913a(Item item) {
        int size = size();
        for (int i = 0; i < size; i++) {
            Item item2 = (Item) m33318c(i);
            if (item2 != null && item2.m34905b(item)) {
                return item2;
            }
        }
        return null;
    }

    /* renamed from: a */
    public Item m34916a(int i, int i2) {
        int size = size();
        for (int i3 = 0; i3 < size; i3++) {
            Item item = (Item) m33318c(i3);
            if (item != null && item.m34909a(i, i2)) {
                return item;
            }
        }
        return null;
    }
}
