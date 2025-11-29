package android.support.design.internal;

import android.graphics.PorterDuff;

/* compiled from: ViewUtils.java */
/* renamed from: android.support.design.internal.c */
/* loaded from: classes.dex */
public class C0131c {
    /* renamed from: a */
    public static PorterDuff.Mode m25463a(int i, PorterDuff.Mode mode) {
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
