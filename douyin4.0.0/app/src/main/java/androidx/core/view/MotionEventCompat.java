package androidx.core.view;

import android.view.MotionEvent;

/* renamed from: androidx.core.view.p */
/* loaded from: classes.dex */
public final class MotionEventCompat {
    @Deprecated

    /* renamed from: A */
    public static final int f5536A = 17;
    @Deprecated

    /* renamed from: B */
    public static final int f5537B = 18;
    @Deprecated

    /* renamed from: C */
    public static final int f5538C = 19;
    @Deprecated

    /* renamed from: D */
    public static final int f5539D = 20;
    @Deprecated

    /* renamed from: E */
    public static final int f5540E = 21;
    @Deprecated

    /* renamed from: F */
    public static final int f5541F = 22;
    @Deprecated

    /* renamed from: G */
    public static final int f5542G = 23;
    @Deprecated

    /* renamed from: H */
    public static final int f5543H = 24;
    @Deprecated

    /* renamed from: I */
    public static final int f5544I = 25;

    /* renamed from: J */
    public static final int f5545J = 26;

    /* renamed from: K */
    public static final int f5546K = 27;

    /* renamed from: L */
    public static final int f5547L = 28;
    @Deprecated

    /* renamed from: M */
    public static final int f5548M = 32;
    @Deprecated

    /* renamed from: N */
    public static final int f5549N = 33;
    @Deprecated

    /* renamed from: O */
    public static final int f5550O = 34;
    @Deprecated

    /* renamed from: P */
    public static final int f5551P = 35;
    @Deprecated

    /* renamed from: Q */
    public static final int f5552Q = 36;
    @Deprecated

    /* renamed from: R */
    public static final int f5553R = 37;
    @Deprecated

    /* renamed from: S */
    public static final int f5554S = 38;
    @Deprecated

    /* renamed from: T */
    public static final int f5555T = 39;
    @Deprecated

    /* renamed from: U */
    public static final int f5556U = 40;
    @Deprecated

    /* renamed from: V */
    public static final int f5557V = 41;
    @Deprecated

    /* renamed from: W */
    public static final int f5558W = 42;
    @Deprecated

    /* renamed from: X */
    public static final int f5559X = 43;
    @Deprecated

    /* renamed from: Y */
    public static final int f5560Y = 44;
    @Deprecated

    /* renamed from: Z */
    public static final int f5561Z = 45;
    @Deprecated

    /* renamed from: a */
    public static final int f5562a = 255;
    @Deprecated

    /* renamed from: aa */
    public static final int f5563aa = 46;
    @Deprecated

    /* renamed from: ab */
    public static final int f5564ab = 47;
    @Deprecated

    /* renamed from: ac */
    public static final int f5565ac = 1;
    @Deprecated

    /* renamed from: b */
    public static final int f5566b = 5;
    @Deprecated

    /* renamed from: c */
    public static final int f5567c = 6;
    @Deprecated

    /* renamed from: d */
    public static final int f5568d = 7;
    @Deprecated

    /* renamed from: e */
    public static final int f5569e = 8;
    @Deprecated

    /* renamed from: f */
    public static final int f5570f = 65280;
    @Deprecated

    /* renamed from: g */
    public static final int f5571g = 8;
    @Deprecated

    /* renamed from: h */
    public static final int f5572h = 9;
    @Deprecated

    /* renamed from: i */
    public static final int f5573i = 10;
    @Deprecated

    /* renamed from: j */
    public static final int f5574j = 0;
    @Deprecated

    /* renamed from: k */
    public static final int f5575k = 1;
    @Deprecated

    /* renamed from: l */
    public static final int f5576l = 2;
    @Deprecated

    /* renamed from: m */
    public static final int f5577m = 3;
    @Deprecated

    /* renamed from: n */
    public static final int f5578n = 4;
    @Deprecated

    /* renamed from: o */
    public static final int f5579o = 5;
    @Deprecated

    /* renamed from: p */
    public static final int f5580p = 6;
    @Deprecated

    /* renamed from: q */
    public static final int f5581q = 7;
    @Deprecated

    /* renamed from: r */
    public static final int f5582r = 8;
    @Deprecated

    /* renamed from: s */
    public static final int f5583s = 9;
    @Deprecated

    /* renamed from: t */
    public static final int f5584t = 10;
    @Deprecated

    /* renamed from: u */
    public static final int f5585u = 11;
    @Deprecated

    /* renamed from: v */
    public static final int f5586v = 12;
    @Deprecated

    /* renamed from: w */
    public static final int f5587w = 13;
    @Deprecated

    /* renamed from: x */
    public static final int f5588x = 14;
    @Deprecated

    /* renamed from: y */
    public static final int f5589y = 15;
    @Deprecated

    /* renamed from: z */
    public static final int f5590z = 16;

    @Deprecated
    /* renamed from: a */
    public static int m38356a(MotionEvent motionEvent) {
        return motionEvent.getActionMasked();
    }

    @Deprecated
    /* renamed from: b */
    public static int m38353b(MotionEvent motionEvent) {
        return motionEvent.getActionIndex();
    }

    @Deprecated
    /* renamed from: a */
    public static int m38355a(MotionEvent motionEvent, int i) {
        return motionEvent.findPointerIndex(i);
    }

    @Deprecated
    /* renamed from: b */
    public static int m38352b(MotionEvent motionEvent, int i) {
        return motionEvent.getPointerId(i);
    }

    @Deprecated
    /* renamed from: c */
    public static float m38350c(MotionEvent motionEvent, int i) {
        return motionEvent.getX(i);
    }

    @Deprecated
    /* renamed from: d */
    public static float m38348d(MotionEvent motionEvent, int i) {
        return motionEvent.getY(i);
    }

    @Deprecated
    /* renamed from: c */
    public static int m38351c(MotionEvent motionEvent) {
        return motionEvent.getPointerCount();
    }

    @Deprecated
    /* renamed from: d */
    public static int m38349d(MotionEvent motionEvent) {
        return motionEvent.getSource();
    }

    /* renamed from: e */
    public static boolean m38346e(MotionEvent motionEvent, int i) {
        return (motionEvent.getSource() & i) == i;
    }

    @Deprecated
    /* renamed from: f */
    public static float m38345f(MotionEvent motionEvent, int i) {
        return motionEvent.getAxisValue(i);
    }

    @Deprecated
    /* renamed from: a */
    public static float m38354a(MotionEvent motionEvent, int i, int i2) {
        return motionEvent.getAxisValue(i, i2);
    }

    @Deprecated
    /* renamed from: e */
    public static int m38347e(MotionEvent motionEvent) {
        return motionEvent.getButtonState();
    }

    private MotionEventCompat() {
    }
}
