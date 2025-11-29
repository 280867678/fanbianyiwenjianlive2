package com.google.android.exoplayer2.util;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.Nullable;
import androidx.collection.SparseArrayCompat;
import androidx.core.net.MailTo;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.oO0O0Oo0;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public class oO00o000 {
    public static SparseArrayCompat<WeakReference<Interpolator>> OooO0O0;
    public static final Interpolator OooO00o = new LinearInterpolator();
    public static oO0O0Oo0.OooO00o OooO0OO = oO0O0Oo0.OooO00o.OooO00o(SsManifestParser.StreamIndexParser.KEY_FRAGMENT_START_TIME, "s", "e", "o", WebvttCueParser.TAG_ITALIC, "h", MailTo.f54TO, "ti");
    public static oO0O0Oo0.OooO00o OooO0Oo = oO0O0Oo0.OooO00o.OooO00o("x", "y");

    @Nullable
    public static WeakReference<Interpolator> OooO00o(int i) {
        WeakReference<Interpolator> weakReference;
        synchronized (oO00o000.class) {
            weakReference = OooO0oO().get(i);
        }
        return weakReference;
    }

    public static Interpolator OooO0O0(PointF pointF, PointF pointF2) {
        Interpolator interpolator;
        pointF.x = oO0oO000.OooO0OO(pointF.x, -1.0f, 1.0f);
        pointF.y = oO0oO000.OooO0OO(pointF.y, -100.0f, 100.0f);
        pointF2.x = oO0oO000.OooO0OO(pointF2.x, -1.0f, 1.0f);
        float OooO0OO2 = oO0oO000.OooO0OO(pointF2.y, -100.0f, 100.0f);
        pointF2.y = OooO0OO2;
        int OooO = oOo00o00.OooO(pointF.x, pointF.y, pointF2.x, OooO0OO2);
        WeakReference<Interpolator> OooO00o2 = OooO00o(OooO);
        Interpolator interpolator2 = OooO00o2 != null ? OooO00o2.get() : null;
        if (OooO00o2 == null || interpolator2 == null) {
            try {
                interpolator = PathInterpolatorCompat.create(pointF.x, pointF.y, pointF2.x, pointF2.y);
            } catch (IllegalArgumentException e) {
                if ("The Path cannot loop back on itself.".equals(e.getMessage())) {
                    interpolator = PathInterpolatorCompat.create(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y);
                } else {
                    interpolator = new LinearInterpolator();
                }
            }
            interpolator2 = interpolator;
            try {
                OooO0oo(OooO, new WeakReference(interpolator2));
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
        }
        return interpolator2;
    }

    public static <T> C1706oO<T> OooO0OO(oO0O0Oo0 oo0o0oo0, o000O0O0 o000o0o0, float f, oO0O0O00<T> oo0o0o00, boolean z, boolean z2) throws IOException {
        if (z && z2) {
            return OooO0o0(o000o0o0, oo0o0oo0, f, oo0o0o00);
        }
        if (z) {
            return OooO0Oo(o000o0o0, oo0o0oo0, f, oo0o0o00);
        }
        return OooO0o(oo0o0oo0, f, oo0o0o00);
    }

    public static <T> C1706oO<T> OooO0Oo(o000O0O0 o000o0o0, oO0O0Oo0 oo0o0oo0, float f, oO0O0O00<T> oo0o0o00) throws IOException {
        Interpolator interpolator;
        T t;
        Interpolator interpolator2;
        oo0o0oo0.OooO0OO();
        PointF pointF = null;
        PointF pointF2 = null;
        T t2 = null;
        T t3 = null;
        PointF pointF3 = null;
        PointF pointF4 = null;
        boolean z = false;
        float f2 = 0.0f;
        while (oo0o0oo0.OooO0oo()) {
            switch (oo0o0oo0.OooOOoo(OooO0OO)) {
                case 0:
                    f2 = (float) oo0o0oo0.OooOO0o();
                    break;
                case 1:
                    t3 = oo0o0o00.OooO00o(oo0o0oo0, f);
                    break;
                case 2:
                    t2 = oo0o0o00.OooO00o(oo0o0oo0, f);
                    break;
                case 3:
                    pointF = oOOoOOO0.OooO0o0(oo0o0oo0, 1.0f);
                    break;
                case 4:
                    pointF2 = oOOoOOO0.OooO0o0(oo0o0oo0, 1.0f);
                    break;
                case 5:
                    if (oo0o0oo0.OooOOO0() != 1) {
                        z = false;
                        break;
                    } else {
                        z = true;
                        break;
                    }
                case 6:
                    pointF3 = oOOoOOO0.OooO0o0(oo0o0oo0, f);
                    break;
                case 7:
                    pointF4 = oOOoOOO0.OooO0o0(oo0o0oo0, f);
                    break;
                default:
                    oo0o0oo0.OooOo0();
                    break;
            }
        }
        oo0o0oo0.OooO0o0();
        if (z) {
            interpolator = OooO00o;
            t = t3;
        } else {
            if (pointF == null || pointF2 == null) {
                interpolator2 = OooO00o;
            } else {
                interpolator2 = OooO0O0(pointF, pointF2);
            }
            interpolator = interpolator2;
            t = t2;
        }
        C1706oO<T> oOVar = new C1706oO<>(o000o0o0, t3, t, interpolator, f2, null);
        oOVar.OooOOOO = pointF3;
        oOVar.OooOOOo = pointF4;
        return oOVar;
    }

    public static <T> C1706oO<T> OooO0o(oO0O0Oo0 oo0o0oo0, float f, oO0O0O00<T> oo0o0o00) throws IOException {
        return new C1706oO<>(oo0o0o00.OooO00o(oo0o0oo0, f));
    }

    public static <T> C1706oO<T> OooO0o0(o000O0O0 o000o0o0, oO0O0Oo0 oo0o0oo0, float f, oO0O0O00<T> oo0o0o00) throws IOException {
        Interpolator interpolator;
        Interpolator interpolator2;
        T t;
        Interpolator interpolator3;
        PointF pointF;
        C1706oO<T> oOVar;
        PointF pointF2;
        float f2;
        PointF pointF3;
        float f3;
        oo0o0oo0.OooO0OO();
        PointF pointF4 = null;
        boolean z = false;
        PointF pointF5 = null;
        PointF pointF6 = null;
        PointF pointF7 = null;
        T t2 = null;
        PointF pointF8 = null;
        PointF pointF9 = null;
        PointF pointF10 = null;
        float f4 = 0.0f;
        PointF pointF11 = null;
        T t3 = null;
        while (oo0o0oo0.OooO0oo()) {
            switch (oo0o0oo0.OooOOoo(OooO0OO)) {
                case 0:
                    pointF2 = pointF4;
                    f4 = (float) oo0o0oo0.OooOO0o();
                    break;
                case 1:
                    pointF2 = pointF4;
                    t2 = oo0o0o00.OooO00o(oo0o0oo0, f);
                    break;
                case 2:
                    pointF2 = pointF4;
                    t3 = oo0o0o00.OooO00o(oo0o0oo0, f);
                    break;
                case 3:
                    pointF2 = pointF4;
                    f2 = f4;
                    PointF pointF12 = pointF11;
                    if (oo0o0oo0.OooOOo0() != oO0O0Oo0.OooO0O0.BEGIN_OBJECT) {
                        pointF5 = oOOoOOO0.OooO0o0(oo0o0oo0, f);
                        f4 = f2;
                        pointF11 = pointF12;
                        break;
                    } else {
                        oo0o0oo0.OooO0OO();
                        float f5 = 0.0f;
                        float f6 = 0.0f;
                        float f7 = 0.0f;
                        float f8 = 0.0f;
                        while (oo0o0oo0.OooO0oo()) {
                            int OooOOoo = oo0o0oo0.OooOOoo(OooO0Oo);
                            if (OooOOoo != 0) {
                                if (OooOOoo != 1) {
                                    oo0o0oo0.OooOo0();
                                } else if (oo0o0oo0.OooOOo0() == oO0O0Oo0.OooO0O0.NUMBER) {
                                    f8 = (float) oo0o0oo0.OooOO0o();
                                    f6 = f8;
                                } else {
                                    oo0o0oo0.OooO0O0();
                                    f6 = (float) oo0o0oo0.OooOO0o();
                                    f8 = oo0o0oo0.OooOOo0() == oO0O0Oo0.OooO0O0.NUMBER ? (float) oo0o0oo0.OooOO0o() : f6;
                                    oo0o0oo0.OooO0Oo();
                                }
                            } else if (oo0o0oo0.OooOOo0() == oO0O0Oo0.OooO0O0.NUMBER) {
                                f7 = (float) oo0o0oo0.OooOO0o();
                                f5 = f7;
                            } else {
                                oo0o0oo0.OooO0O0();
                                f5 = (float) oo0o0oo0.OooOO0o();
                                f7 = oo0o0oo0.OooOOo0() == oO0O0Oo0.OooO0O0.NUMBER ? (float) oo0o0oo0.OooOO0o() : f5;
                                oo0o0oo0.OooO0Oo();
                            }
                        }
                        PointF pointF13 = new PointF(f5, f6);
                        PointF pointF14 = new PointF(f7, f8);
                        oo0o0oo0.OooO0o0();
                        pointF8 = pointF14;
                        pointF7 = pointF13;
                        pointF11 = pointF12;
                        f4 = f2;
                        break;
                    }
                case 4:
                    if (oo0o0oo0.OooOOo0() != oO0O0Oo0.OooO0O0.BEGIN_OBJECT) {
                        pointF2 = pointF4;
                        pointF6 = oOOoOOO0.OooO0o0(oo0o0oo0, f);
                        break;
                    } else {
                        oo0o0oo0.OooO0OO();
                        float f9 = 0.0f;
                        float f10 = 0.0f;
                        float f11 = 0.0f;
                        float f12 = 0.0f;
                        while (oo0o0oo0.OooO0oo()) {
                            pointF11 = pointF11;
                            int OooOOoo2 = oo0o0oo0.OooOOoo(OooO0Oo);
                            if (OooOOoo2 != 0) {
                                pointF3 = pointF4;
                                if (OooOOoo2 != 1) {
                                    oo0o0oo0.OooOo0();
                                } else if (oo0o0oo0.OooOOo0() == oO0O0Oo0.OooO0O0.NUMBER) {
                                    f4 = f4;
                                    f12 = (float) oo0o0oo0.OooOO0o();
                                    f10 = f12;
                                } else {
                                    f3 = f4;
                                    oo0o0oo0.OooO0O0();
                                    f10 = (float) oo0o0oo0.OooOO0o();
                                    f12 = oo0o0oo0.OooOOo0() == oO0O0Oo0.OooO0O0.NUMBER ? (float) oo0o0oo0.OooOO0o() : f10;
                                    oo0o0oo0.OooO0Oo();
                                    f4 = f3;
                                }
                            } else {
                                pointF3 = pointF4;
                                f3 = f4;
                                if (oo0o0oo0.OooOOo0() == oO0O0Oo0.OooO0O0.NUMBER) {
                                    f11 = (float) oo0o0oo0.OooOO0o();
                                    f4 = f3;
                                    f9 = f11;
                                } else {
                                    oo0o0oo0.OooO0O0();
                                    f9 = (float) oo0o0oo0.OooOO0o();
                                    f11 = oo0o0oo0.OooOOo0() == oO0O0Oo0.OooO0O0.NUMBER ? (float) oo0o0oo0.OooOO0o() : f9;
                                    oo0o0oo0.OooO0Oo();
                                    f4 = f3;
                                }
                            }
                            pointF4 = pointF3;
                        }
                        pointF2 = pointF4;
                        f2 = f4;
                        PointF pointF15 = new PointF(f9, f10);
                        PointF pointF16 = new PointF(f11, f12);
                        oo0o0oo0.OooO0o0();
                        pointF10 = pointF16;
                        pointF9 = pointF15;
                        f4 = f2;
                        break;
                    }
                case 5:
                    if (oo0o0oo0.OooOOO0() == 1) {
                        z = true;
                        continue;
                    } else {
                        z = false;
                    }
                case 6:
                    pointF11 = oOOoOOO0.OooO0o0(oo0o0oo0, f);
                    continue;
                case 7:
                    pointF4 = oOOoOOO0.OooO0o0(oo0o0oo0, f);
                    continue;
                default:
                    pointF2 = pointF4;
                    oo0o0oo0.OooOo0();
                    break;
            }
            pointF4 = pointF2;
        }
        PointF pointF17 = pointF4;
        float f13 = f4;
        PointF pointF18 = pointF11;
        oo0o0oo0.OooO0o0();
        if (z) {
            interpolator3 = OooO00o;
            t = t2;
        } else {
            if (pointF5 != null && pointF6 != null) {
                interpolator3 = OooO0O0(pointF5, pointF6);
            } else if (pointF7 == null || pointF8 == null || pointF9 == null || pointF10 == null) {
                interpolator3 = OooO00o;
            } else {
                interpolator2 = OooO0O0(pointF7, pointF9);
                interpolator = OooO0O0(pointF8, pointF10);
                t = t3;
                interpolator3 = null;
                if (interpolator2 != null || interpolator == null) {
                    pointF = pointF18;
                    oOVar = new C1706oO<>(o000o0o0, t2, t, interpolator3, f13, null);
                } else {
                    pointF = pointF18;
                    oOVar = new C1706oO<>(o000o0o0, t2, t, interpolator2, interpolator, f13, null);
                }
                oOVar.OooOOOO = pointF;
                oOVar.OooOOOo = pointF17;
                return oOVar;
            }
            t = t3;
        }
        interpolator2 = null;
        interpolator = null;
        if (interpolator2 != null) {
        }
        pointF = pointF18;
        oOVar = new C1706oO<>(o000o0o0, t2, t, interpolator3, f13, null);
        oOVar.OooOOOO = pointF;
        oOVar.OooOOOo = pointF17;
        return oOVar;
    }

    public static SparseArrayCompat<WeakReference<Interpolator>> OooO0oO() {
        if (OooO0O0 == null) {
            OooO0O0 = new SparseArrayCompat<>();
        }
        return OooO0O0;
    }

    public static void OooO0oo(int i, WeakReference<Interpolator> weakReference) {
        synchronized (oO00o000.class) {
            OooO0O0.put(i, weakReference);
        }
    }
}
