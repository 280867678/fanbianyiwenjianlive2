package com.limit.cache.p343ui.fragment.home.p344b;

import p423f.p437x.p439c.C7229g;

/* renamed from: com.limit.cache.ui.fragment.home.b.b */
/* loaded from: classes.dex */
public enum EnumC5624b {
    VIEW_1(1),
    VIEW_2(2),
    VIEW_3(3),
    VIEW_4(4),
    VIEW_6(6),
    VIEW_8(8),
    VIEW_0_EMPTY(-1);
    
    public static final C5625a Companion = new C5625a(null);
    private int codeType;

    /* renamed from: com.limit.cache.ui.fragment.home.b.b$a */
    /* loaded from: classes.dex */
    public static final class C5625a {
        private C5625a() {
        }

        public /* synthetic */ C5625a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final EnumC5624b mo21318a(int i) {
            return i != -1 ? i != 6 ? i != 8 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? EnumC5624b.VIEW_0_EMPTY : EnumC5624b.VIEW_4 : EnumC5624b.VIEW_3 : EnumC5624b.VIEW_2 : EnumC5624b.VIEW_1 : EnumC5624b.VIEW_8 : EnumC5624b.VIEW_6 : EnumC5624b.VIEW_0_EMPTY;
        }
    }

    EnumC5624b(int i) {
        this.codeType = i;
    }

    public static final EnumC5624b getItemTypeByCode(int i) {
        return Companion.mo21318a(i);
    }

    public final int getCodeType() {
        return this.codeType;
    }

    public final void setCodeType(int i) {
        this.codeType = i;
    }
}
