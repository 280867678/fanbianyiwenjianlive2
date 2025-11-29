package com.android.p331dx.p332cf.code;

import com.android.p331dx.rop.cst.CstMethodHandle;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.util.FixedSizeList;

/* renamed from: com.android.dx.cf.code.BootstrapMethodsList */
/* loaded from: classes.dex */
public class BootstrapMethodsList extends FixedSizeList {

    /* renamed from: c */
    public static final BootstrapMethodsList f9322c = new BootstrapMethodsList(0);

    /* renamed from: com.android.dx.cf.code.BootstrapMethodsList$Item */
    /* loaded from: classes.dex */
    public static class Item {

        /* renamed from: a */
        public final BootstrapMethodArgumentsList f9323a;

        /* renamed from: b */
        public final CstMethodHandle f9324b;

        /* renamed from: c */
        public final CstType f9325c;

        public Item(CstType cstType, CstMethodHandle cstMethodHandle, BootstrapMethodArgumentsList bootstrapMethodArgumentsList) {
            if (cstType == null) {
                throw new NullPointerException("declaringClass == null");
            } else if (cstMethodHandle == null) {
                throw new NullPointerException("bootstrapMethodHandle == null");
            } else if (bootstrapMethodArgumentsList != null) {
                this.f9324b = cstMethodHandle;
                this.f9323a = bootstrapMethodArgumentsList;
                this.f9325c = cstType;
            } else {
                throw new NullPointerException("bootstrapMethodArguments == null");
            }
        }

        /* renamed from: a */
        public BootstrapMethodArgumentsList m34993a() {
            return this.f9323a;
        }

        /* renamed from: b */
        public CstMethodHandle m34992b() {
            return this.f9324b;
        }
    }

    public BootstrapMethodsList(int i) {
        super(i);
    }

    /* renamed from: a */
    public void m34995a(int i, Item item) {
        if (item != null) {
            m33322a(i, (Object) item);
            return;
        }
        throw new NullPointerException("item == null");
    }

    public Item get(int i) {
        return (Item) m33318c(i);
    }

    /* renamed from: a */
    public void m34994a(int i, CstType cstType, CstMethodHandle cstMethodHandle, BootstrapMethodArgumentsList bootstrapMethodArgumentsList) {
        m34995a(i, new Item(cstType, cstMethodHandle, bootstrapMethodArgumentsList));
    }
}
