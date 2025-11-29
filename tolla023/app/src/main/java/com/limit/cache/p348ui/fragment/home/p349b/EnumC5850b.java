package com.limit.cache.p348ui.fragment.home.p349b;

import p426f.p440x.p442c.C7598g;

/* renamed from: com.limit.cache.ui.fragment.home.b.b */
/* loaded from: classes.dex */
public enum EnumC5850b {
    VIEW_1(1),
    VIEW_2(2),
    VIEW_3(3),
    VIEW_4(4),
    VIEW_6(6),
    VIEW_7(7),
    VIEW_8(8),
    VIEW_0_EMPTY(-1);
    
    public static final C5851a Companion = new C5851a(null);
    private int codeType;

    /* renamed from: com.limit.cache.ui.fragment.home.b.b$a */
    /* loaded from: classes.dex */
    public static final class C5851a {
        private C5851a() {
        }

        public /* synthetic */ C5851a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final EnumC5850b m7026a(int i) {
            return i != -1 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 6 ? i != 7 ? i != 8 ? EnumC5850b.VIEW_0_EMPTY : EnumC5850b.VIEW_8 : EnumC5850b.VIEW_7 : EnumC5850b.VIEW_6 : EnumC5850b.VIEW_4 : EnumC5850b.VIEW_3 : EnumC5850b.VIEW_2 : EnumC5850b.VIEW_1 : EnumC5850b.VIEW_0_EMPTY;
        }
    }

    EnumC5850b(int i) {
        this.codeType = i;
    }

    public static final EnumC5850b getItemTypeByCode(int i) {
        return Companion.m7026a(i);
    }

    public final int getCodeType() {
        return this.codeType;
    }

    public final void setCodeType(int i) {
        this.codeType = i;
    }
}
