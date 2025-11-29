package com.umeng.socialize.shareboard.widgets;

import android.annotation.TargetApi;
import android.os.Build;
import android.view.KeyEvent;

/* renamed from: com.umeng.socialize.shareboard.widgets.a */
/* loaded from: classes5.dex */
class C16467a {

    /* renamed from: a */
    private static final AbstractC16471c f51678a;

    /* renamed from: com.umeng.socialize.shareboard.widgets.a$c */
    /* loaded from: classes5.dex */
    interface AbstractC16471c {
        /* renamed from: a */
        boolean mo22680a(int i);

        /* renamed from: a */
        boolean mo22679a(int i, int i2);
    }

    C16467a() {
    }

    static {
        if (Build.VERSION.SDK_INT >= 11) {
            f51678a = new C16470b();
        } else {
            f51678a = new C16469a();
        }
    }

    /* renamed from: a */
    public static boolean m22683a(KeyEvent keyEvent, int i) {
        return f51678a.mo22679a(keyEvent.getMetaState(), i);
    }

    /* renamed from: a */
    public static boolean m22684a(KeyEvent keyEvent) {
        return f51678a.mo22680a(keyEvent.getMetaState());
    }

    /* renamed from: com.umeng.socialize.shareboard.widgets.a$a */
    /* loaded from: classes5.dex */
    private static class C16469a implements AbstractC16471c {

        /* renamed from: a */
        private static final int f51679a = 247;

        /* renamed from: b */
        private static final int f51680b = 247;

        /* renamed from: b */
        private int m22681b(int i) {
            if ((i & 192) != 0) {
                i |= 1;
            }
            if ((i & 48) != 0) {
                i |= 2;
            }
            return i & 247;
        }

        private C16469a() {
        }

        /* renamed from: a */
        private static int m22682a(int i, int i2, int i3, int i4, int i5) {
            int i6;
            boolean z = true;
            boolean z2 = (i2 & i3) != 0;
            int i7 = i4 | i5;
            if ((i2 & i7) == 0) {
                z = false;
            }
            if (z2) {
                if (!z) {
                    i6 = i7 ^ (-1);
                } else {
                    throw new IllegalArgumentException("bad arguments");
                }
            } else if (!z) {
                return i;
            } else {
                i6 = i3 ^ (-1);
            }
            return i & i6;
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16467a.AbstractC16471c
        /* renamed from: a */
        public boolean mo22679a(int i, int i2) {
            return m22682a(m22682a(m22681b(i) & 247, i2, 1, 64, 128), i2, 2, 16, 32) == i2;
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16467a.AbstractC16471c
        /* renamed from: a */
        public boolean mo22680a(int i) {
            return (m22681b(i) & 247) == 0;
        }
    }

    @TargetApi(11)
    /* renamed from: com.umeng.socialize.shareboard.widgets.a$b */
    /* loaded from: classes5.dex */
    private static class C16470b extends C16469a {
        private C16470b() {
            super();
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16467a.C16469a, com.umeng.socialize.shareboard.widgets.C16467a.AbstractC16471c
        /* renamed from: a */
        public boolean mo22679a(int i, int i2) {
            return KeyEvent.metaStateHasModifiers(i, i2);
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16467a.C16469a, com.umeng.socialize.shareboard.widgets.C16467a.AbstractC16471c
        /* renamed from: a */
        public boolean mo22680a(int i) {
            return KeyEvent.metaStateHasNoModifiers(i);
        }
    }
}
