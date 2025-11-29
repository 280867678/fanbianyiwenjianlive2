package com.limit.cache.p342ui.fragment.home.p343b;

import p421f.p435x.p437c.C7256g;

/* renamed from: com.limit.cache.ui.fragment.home.b.b */
/* loaded from: classes.dex */
public enum EnumC5650b {
    VIEW_1(1),
    VIEW_2(2),
    VIEW_3(3),
    VIEW_4(4),
    VIEW_6(6),
    VIEW_8(8),
    VIEW_0_EMPTY(-1);
    
    public static final C5651a Companion = new C5651a(null);
    private int codeType;

    /* renamed from: com.limit.cache.ui.fragment.home.b.b$a */
    /* loaded from: classes.dex */
    public static final class C5651a {
        private C5651a() {
        }

        public /* synthetic */ C5651a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final EnumC5650b m6537a(int i) {
            return i != -1 ? i != 6 ? i != 8 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? EnumC5650b.VIEW_0_EMPTY : EnumC5650b.VIEW_4 : EnumC5650b.VIEW_3 : EnumC5650b.VIEW_2 : EnumC5650b.VIEW_1 : EnumC5650b.VIEW_8 : EnumC5650b.VIEW_6 : EnumC5650b.VIEW_0_EMPTY;
        }
    }

    EnumC5650b(int i) {
        this.codeType = i;
    }

    public static final EnumC5650b getItemTypeByCode(int i) {
        return Companion.m6537a(i);
    }

    public final int getCodeType() {
        return this.codeType;
    }

    public final void setCodeType(int i) {
        this.codeType = i;
    }
}
