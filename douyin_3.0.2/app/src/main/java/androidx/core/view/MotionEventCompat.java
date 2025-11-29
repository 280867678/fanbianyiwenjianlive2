package androidx.core.view;

import android.view.MotionEvent;

/* renamed from: androidx.core.view.o */
/* loaded from: classes.dex */
public final class MotionEventCompat {
    @Deprecated

    /* renamed from: A */
    public static final int f4108A = 17;
    @Deprecated

    /* renamed from: B */
    public static final int f4109B = 18;
    @Deprecated

    /* renamed from: C */
    public static final int f4110C = 19;
    @Deprecated

    /* renamed from: D */
    public static final int f4111D = 20;
    @Deprecated

    /* renamed from: E */
    public static final int f4112E = 21;
    @Deprecated

    /* renamed from: F */
    public static final int f4113F = 22;
    @Deprecated

    /* renamed from: G */
    public static final int f4114G = 23;
    @Deprecated

    /* renamed from: H */
    public static final int f4115H = 24;
    @Deprecated

    /* renamed from: I */
    public static final int f4116I = 25;

    /* renamed from: J */
    public static final int f4117J = 26;

    /* renamed from: K */
    public static final int f4118K = 27;

    /* renamed from: L */
    public static final int f4119L = 28;
    @Deprecated

    /* renamed from: M */
    public static final int f4120M = 32;
    @Deprecated

    /* renamed from: N */
    public static final int f4121N = 33;
    @Deprecated

    /* renamed from: O */
    public static final int f4122O = 34;
    @Deprecated

    /* renamed from: P */
    public static final int f4123P = 35;
    @Deprecated

    /* renamed from: Q */
    public static final int f4124Q = 36;
    @Deprecated

    /* renamed from: R */
    public static final int f4125R = 37;
    @Deprecated

    /* renamed from: S */
    public static final int f4126S = 38;
    @Deprecated

    /* renamed from: T */
    public static final int f4127T = 39;
    @Deprecated

    /* renamed from: U */
    public static final int f4128U = 40;
    @Deprecated

    /* renamed from: V */
    public static final int f4129V = 41;
    @Deprecated

    /* renamed from: W */
    public static final int f4130W = 42;
    @Deprecated

    /* renamed from: X */
    public static final int f4131X = 43;
    @Deprecated

    /* renamed from: Y */
    public static final int f4132Y = 44;
    @Deprecated

    /* renamed from: Z */
    public static final int f4133Z = 45;
    @Deprecated

    /* renamed from: a */
    public static final int f4134a = 255;
    @Deprecated

    /* renamed from: aa */
    public static final int f4135aa = 46;
    @Deprecated

    /* renamed from: ab */
    public static final int f4136ab = 47;
    @Deprecated

    /* renamed from: ac */
    public static final int f4137ac = 1;
    @Deprecated

    /* renamed from: b */
    public static final int f4138b = 5;
    @Deprecated

    /* renamed from: c */
    public static final int f4139c = 6;
    @Deprecated

    /* renamed from: d */
    public static final int f4140d = 7;
    @Deprecated

    /* renamed from: e */
    public static final int f4141e = 8;
    @Deprecated

    /* renamed from: f */
    public static final int f4142f = 65280;
    @Deprecated

    /* renamed from: g */
    public static final int f4143g = 8;
    @Deprecated

    /* renamed from: h */
    public static final int f4144h = 9;
    @Deprecated

    /* renamed from: i */
    public static final int f4145i = 10;
    @Deprecated

    /* renamed from: j */
    public static final int f4146j = 0;
    @Deprecated

    /* renamed from: k */
    public static final int f4147k = 1;
    @Deprecated

    /* renamed from: l */
    public static final int f4148l = 2;
    @Deprecated

    /* renamed from: m */
    public static final int f4149m = 3;
    @Deprecated

    /* renamed from: n */
    public static final int f4150n = 4;
    @Deprecated

    /* renamed from: o */
    public static final int f4151o = 5;
    @Deprecated

    /* renamed from: p */
    public static final int f4152p = 6;
    @Deprecated

    /* renamed from: q */
    public static final int f4153q = 7;
    @Deprecated

    /* renamed from: r */
    public static final int f4154r = 8;
    @Deprecated

    /* renamed from: s */
    public static final int f4155s = 9;
    @Deprecated

    /* renamed from: t */
    public static final int f4156t = 10;
    @Deprecated

    /* renamed from: u */
    public static final int f4157u = 11;
    @Deprecated

    /* renamed from: v */
    public static final int f4158v = 12;
    @Deprecated

    /* renamed from: w */
    public static final int f4159w = 13;
    @Deprecated

    /* renamed from: x */
    public static final int f4160x = 14;
    @Deprecated

    /* renamed from: y */
    public static final int f4161y = 15;
    @Deprecated

    /* renamed from: z */
    public static final int f4162z = 16;

    @Deprecated
    /* renamed from: a */
    public static int m34652a(MotionEvent motionEvent) {
        return motionEvent.getActionMasked();
    }

    @Deprecated
    /* renamed from: b */
    public static int m34649b(MotionEvent motionEvent) {
        return motionEvent.getActionIndex();
    }

    @Deprecated
    /* renamed from: a */
    public static int m34651a(MotionEvent motionEvent, int i) {
        return motionEvent.findPointerIndex(i);
    }

    @Deprecated
    /* renamed from: b */
    public static int m34648b(MotionEvent motionEvent, int i) {
        return motionEvent.getPointerId(i);
    }

    @Deprecated
    /* renamed from: c */
    public static float m34646c(MotionEvent motionEvent, int i) {
        return motionEvent.getX(i);
    }

    @Deprecated
    /* renamed from: d */
    public static float m34644d(MotionEvent motionEvent, int i) {
        return motionEvent.getY(i);
    }

    @Deprecated
    /* renamed from: c */
    public static int m34647c(MotionEvent motionEvent) {
        return motionEvent.getPointerCount();
    }

    @Deprecated
    /* renamed from: d */
    public static int m34645d(MotionEvent motionEvent) {
        return motionEvent.getSource();
    }

    /* renamed from: e */
    public static boolean m34642e(MotionEvent motionEvent, int i) {
        return (motionEvent.getSource() & i) == i;
    }

    @Deprecated
    /* renamed from: f */
    public static float m34641f(MotionEvent motionEvent, int i) {
        return motionEvent.getAxisValue(i);
    }

    @Deprecated
    /* renamed from: a */
    public static float m34650a(MotionEvent motionEvent, int i, int i2) {
        return motionEvent.getAxisValue(i, i2);
    }

    @Deprecated
    /* renamed from: e */
    public static int m34643e(MotionEvent motionEvent) {
        return motionEvent.getButtonState();
    }

    private MotionEventCompat() {
    }
}
