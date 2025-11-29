package com.google.android.exoplayer2.util;

import android.graphics.Paint;
import androidx.annotation.Nullable;
import java.util.List;

/* loaded from: classes3.dex */
public class o0OOOO00 implements oo0oO0 {
    public final float OooO;
    public final String OooO00o;
    @Nullable
    public final o0O0oo0o OooO0O0;
    public final List<o0O0oo0o> OooO0OO;
    public final o0oO0O0o OooO0Oo;
    public final o0O0oo0o OooO0o;
    public final o0O0O0o0 OooO0o0;
    public final OooO0O0 OooO0oO;
    public final OooO0OO OooO0oo;
    public final boolean OooOO0;

    /* loaded from: classes3.dex */
    public static /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;
        public static final /* synthetic */ int[] OooO0O0;

        static {
            int[] iArr = new int[OooO0OO.values().length];
            OooO0O0 = iArr;
            try {
                iArr[OooO0OO.BEVEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO0O0[OooO0OO.MITER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OooO0O0[OooO0OO.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[OooO0O0.values().length];
            OooO00o = iArr2;
            try {
                iArr2[OooO0O0.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                OooO00o[OooO0O0.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                OooO00o[OooO0O0.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* loaded from: classes3.dex */
    public enum OooO0O0 {
        BUTT,
        ROUND,
        UNKNOWN;

        public Paint.Cap OooO00o() {
            int i = OooO00o.OooO00o[ordinal()];
            if (i == 1) {
                return Paint.Cap.BUTT;
            }
            if (i != 2) {
                return Paint.Cap.SQUARE;
            }
            return Paint.Cap.ROUND;
        }
    }

    /* loaded from: classes3.dex */
    public enum OooO0OO {
        MITER,
        ROUND,
        BEVEL;

        public Paint.Join OooO00o() {
            int i = OooO00o.OooO0O0[ordinal()];
            if (i == 1) {
                return Paint.Join.BEVEL;
            }
            if (i == 2) {
                return Paint.Join.MITER;
            }
            if (i != 3) {
                return null;
            }
            return Paint.Join.ROUND;
        }
    }

    public o0OOOO00(String str, @Nullable o0O0oo0o o0o0oo0o, List<o0O0oo0o> list, o0oO0O0o o0oo0o0o, o0O0O0o0 o0o0o0o0, o0O0oo0o o0o0oo0o2, OooO0O0 oooO0O0, OooO0OO oooO0OO, float f, boolean z) {
        this.OooO00o = str;
        this.OooO0O0 = o0o0oo0o;
        this.OooO0OO = list;
        this.OooO0Oo = o0oo0o0o;
        this.OooO0o0 = o0o0o0o0;
        this.OooO0o = o0o0oo0o2;
        this.OooO0oO = oooO0O0;
        this.OooO0oo = oooO0OO;
        this.OooO = f;
        this.OooOO0 = z;
    }

    public o0O0O0o0 OooO() {
        return this.OooO0o0;
    }

    @Override // com.google.android.exoplayer2.util.oo0oO0
    public o00O0O00 OooO00o(o000OO00 o000oo00, o0o0000 o0o0000Var) {
        return new o00OOO00(o000oo00, o0o0000Var, this);
    }

    public OooO0O0 OooO0O0() {
        return this.OooO0oO;
    }

    public o0oO0O0o OooO0OO() {
        return this.OooO0Oo;
    }

    public o0O0oo0o OooO0Oo() {
        return this.OooO0O0;
    }

    public List<o0O0oo0o> OooO0o() {
        return this.OooO0OO;
    }

    public OooO0OO OooO0o0() {
        return this.OooO0oo;
    }

    public float OooO0oO() {
        return this.OooO;
    }

    public String OooO0oo() {
        return this.OooO00o;
    }

    public o0O0oo0o OooOO0() {
        return this.OooO0o;
    }

    public boolean OooOO0O() {
        return this.OooOO0;
    }
}
