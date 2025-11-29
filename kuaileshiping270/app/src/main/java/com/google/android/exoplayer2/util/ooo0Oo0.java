package com.google.android.exoplayer2.util;

import androidx.annotation.Nullable;
import java.util.List;
import java.util.Locale;

/* loaded from: classes3.dex */
public class ooo0Oo0 {
    public final o0oOo0O0 OooO;
    public final List<oo0oO0> OooO00o;
    public final o000O0O0 OooO0O0;
    public final String OooO0OO;
    public final long OooO0Oo;
    public final long OooO0o;
    public final OooO00o OooO0o0;
    @Nullable
    public final String OooO0oO;
    public final List<o0OO0O0> OooO0oo;
    public final int OooOO0;
    public final int OooOO0O;
    public final int OooOO0o;
    public final float OooOOO;
    public final float OooOOO0;
    public final int OooOOOO;
    public final int OooOOOo;
    @Nullable
    public final o0O0o0 OooOOo;
    @Nullable
    public final o0O0o00O OooOOo0;
    @Nullable
    public final o0O0oo0o OooOOoo;
    @Nullable
    public final oO00O0o OooOo;
    public final OooO0O0 OooOo0;
    public final List<C1706oO<Float>> OooOo00;
    public final boolean OooOo0O;
    @Nullable
    public final o0OO000 OooOo0o;

    /* loaded from: classes3.dex */
    public enum OooO00o {
        PRE_COMP,
        SOLID,
        IMAGE,
        NULL,
        SHAPE,
        TEXT,
        UNKNOWN
    }

    /* loaded from: classes3.dex */
    public enum OooO0O0 {
        NONE,
        ADD,
        INVERT,
        LUMA,
        LUMA_INVERTED,
        UNKNOWN
    }

    public ooo0Oo0(List<oo0oO0> list, o000O0O0 o000o0o0, String str, long j, OooO00o oooO00o, long j2, @Nullable String str2, List<o0OO0O0> list2, o0oOo0O0 o0ooo0o0, int i, int i2, int i3, float f, float f2, int i4, int i5, @Nullable o0O0o00O o0o0o00o, @Nullable o0O0o0 o0o0o0, List<C1706oO<Float>> list3, OooO0O0 oooO0O0, @Nullable o0O0oo0o o0o0oo0o, boolean z, @Nullable o0OO000 o0oo000, @Nullable oO00O0o oo00o0o) {
        this.OooO00o = list;
        this.OooO0O0 = o000o0o0;
        this.OooO0OO = str;
        this.OooO0Oo = j;
        this.OooO0o0 = oooO00o;
        this.OooO0o = j2;
        this.OooO0oO = str2;
        this.OooO0oo = list2;
        this.OooO = o0ooo0o0;
        this.OooOO0 = i;
        this.OooOO0O = i2;
        this.OooOO0o = i3;
        this.OooOOO0 = f;
        this.OooOOO = f2;
        this.OooOOOO = i4;
        this.OooOOOo = i5;
        this.OooOOo0 = o0o0o00o;
        this.OooOOo = o0o0o0;
        this.OooOo00 = list3;
        this.OooOo0 = oooO0O0;
        this.OooOOoo = o0o0oo0o;
        this.OooOo0O = z;
        this.OooOo0o = o0oo000;
        this.OooOo = oo00o0o;
    }

    public String OooO() {
        return this.OooO0OO;
    }

    @Nullable
    public o0OO000 OooO00o() {
        return this.OooOo0o;
    }

    public o000O0O0 OooO0O0() {
        return this.OooO0O0;
    }

    @Nullable
    public oO00O0o OooO0OO() {
        return this.OooOo;
    }

    public long OooO0Oo() {
        return this.OooO0Oo;
    }

    public OooO00o OooO0o() {
        return this.OooO0o0;
    }

    public List<C1706oO<Float>> OooO0o0() {
        return this.OooOo00;
    }

    public List<o0OO0O0> OooO0oO() {
        return this.OooO0oo;
    }

    public OooO0O0 OooO0oo() {
        return this.OooOo0;
    }

    public long OooOO0() {
        return this.OooO0o;
    }

    public int OooOO0O() {
        return this.OooOOOo;
    }

    public int OooOO0o() {
        return this.OooOOOO;
    }

    public List<oo0oO0> OooOOO() {
        return this.OooO00o;
    }

    @Nullable
    public String OooOOO0() {
        return this.OooO0oO;
    }

    public int OooOOOO() {
        return this.OooOO0o;
    }

    public int OooOOOo() {
        return this.OooOO0O;
    }

    public float OooOOo() {
        return this.OooOOO / this.OooO0O0.OooO0o0();
    }

    public int OooOOo0() {
        return this.OooOO0;
    }

    @Nullable
    public o0O0o00O OooOOoo() {
        return this.OooOOo0;
    }

    public boolean OooOo() {
        return this.OooOo0O;
    }

    @Nullable
    public o0O0oo0o OooOo0() {
        return this.OooOOoo;
    }

    @Nullable
    public o0O0o0 OooOo00() {
        return this.OooOOo;
    }

    public float OooOo0O() {
        return this.OooOOO0;
    }

    public o0oOo0O0 OooOo0o() {
        return this.OooO;
    }

    public String OooOoO0(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(OooO());
        sb.append("\n");
        ooo0Oo0 OooOo00 = this.OooO0O0.OooOo00(OooOO0());
        if (OooOo00 != null) {
            sb.append("\t\tParents: ");
            sb.append(OooOo00.OooO());
            ooo0Oo0 OooOo002 = this.OooO0O0.OooOo00(OooOo00.OooOO0());
            while (OooOo002 != null) {
                sb.append("->");
                sb.append(OooOo002.OooO());
                OooOo002 = this.OooO0O0.OooOo00(OooOo002.OooOO0());
            }
            sb.append(str);
            sb.append("\n");
        }
        if (!OooO0oO().isEmpty()) {
            sb.append(str);
            sb.append("\tMasks: ");
            sb.append(OooO0oO().size());
            sb.append("\n");
        }
        if (!(OooOOo0() == 0 || OooOOOo() == 0)) {
            sb.append(str);
            sb.append("\tBackground: ");
            sb.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(OooOOo0()), Integer.valueOf(OooOOOo()), Integer.valueOf(OooOOOO())));
        }
        if (!this.OooO00o.isEmpty()) {
            sb.append(str);
            sb.append("\tShapes:\n");
            for (oo0oO0 oo0oo0 : this.OooO00o) {
                sb.append(str);
                sb.append("\t\t");
                sb.append(oo0oo0);
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    public String toString() {
        return OooOoO0("");
    }
}
