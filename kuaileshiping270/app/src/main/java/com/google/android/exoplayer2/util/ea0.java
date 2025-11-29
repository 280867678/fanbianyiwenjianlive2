package com.google.android.exoplayer2.util;

import java.util.Iterator;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public abstract class ea0 {

    /* loaded from: classes6.dex */
    public static final class OooO extends OooO0OO {
        public OooO(String str, String str2) {
            super(str, str2);
        }

        @Override // com.google.android.exoplayer2.util.ea0
        public boolean OooO00o(i90 i90Var, i90 i90Var2) {
            return i90Var2.OooOo0(this.OooO00o) && this.OooO0O0.equalsIgnoreCase(i90Var2.OooO0oo(this.OooO00o).trim());
        }

        public String toString() {
            return String.format("[%s=%s]", this.OooO00o, this.OooO0O0);
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooO00o extends ea0 {
        @Override // com.google.android.exoplayer2.util.ea0
        public boolean OooO00o(i90 i90Var, i90 i90Var2) {
            return true;
        }

        public String toString() {
            return "*";
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooO0O0 extends ea0 {
        public String OooO00o;

        public OooO0O0(String str) {
            this.OooO00o = str;
        }

        @Override // com.google.android.exoplayer2.util.ea0
        public boolean OooO00o(i90 i90Var, i90 i90Var2) {
            return i90Var2.OooOo0(this.OooO00o);
        }

        public String toString() {
            return String.format("[%s]", this.OooO00o);
        }
    }

    /* loaded from: classes6.dex */
    public static abstract class OooO0OO extends ea0 {
        public String OooO00o;
        public String OooO0O0;

        public OooO0OO(String str, String str2) {
            z80.OooO0oo(str);
            z80.OooO0oo(str2);
            this.OooO00o = a90.OooO0O0(str);
            if ((str2.startsWith("\"") && str2.endsWith("\"")) || (str2.startsWith("'") && str2.endsWith("'"))) {
                str2 = str2.substring(1, str2.length() - 1);
            }
            this.OooO0O0 = a90.OooO0O0(str2);
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooO0o extends ea0 {
        public String OooO00o;

        public OooO0o(String str) {
            z80.OooO0oo(str);
            this.OooO00o = a90.OooO00o(str);
        }

        @Override // com.google.android.exoplayer2.util.ea0
        public boolean OooO00o(i90 i90Var, i90 i90Var2) {
            for (b90 b90Var : i90Var2.OooOO0().OooOO0()) {
                if (a90.OooO00o(b90Var.getKey()).startsWith(this.OooO00o)) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            return String.format("[^%s]", this.OooO00o);
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooOO0 extends OooO0OO {
        public OooOO0(String str, String str2) {
            super(str, str2);
        }

        @Override // com.google.android.exoplayer2.util.ea0
        public boolean OooO00o(i90 i90Var, i90 i90Var2) {
            return i90Var2.OooOo0(this.OooO00o) && a90.OooO00o(i90Var2.OooO0oo(this.OooO00o)).contains(this.OooO0O0);
        }

        public String toString() {
            return String.format("[%s*=%s]", this.OooO00o, this.OooO0O0);
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooOO0O extends OooO0OO {
        public OooOO0O(String str, String str2) {
            super(str, str2);
        }

        @Override // com.google.android.exoplayer2.util.ea0
        public boolean OooO00o(i90 i90Var, i90 i90Var2) {
            return i90Var2.OooOo0(this.OooO00o) && a90.OooO00o(i90Var2.OooO0oo(this.OooO00o)).endsWith(this.OooO0O0);
        }

        public String toString() {
            return String.format("[%s$=%s]", this.OooO00o, this.OooO0O0);
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooOOO extends OooO0OO {
        public OooOOO(String str, String str2) {
            super(str, str2);
        }

        @Override // com.google.android.exoplayer2.util.ea0
        public boolean OooO00o(i90 i90Var, i90 i90Var2) {
            return !this.OooO0O0.equalsIgnoreCase(i90Var2.OooO0oo(this.OooO00o));
        }

        public String toString() {
            return String.format("[%s!=%s]", this.OooO00o, this.OooO0O0);
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooOOO0 extends ea0 {
        public String OooO00o;
        public Pattern OooO0O0;

        public OooOOO0(String str, Pattern pattern) {
            this.OooO00o = a90.OooO0O0(str);
            this.OooO0O0 = pattern;
        }

        @Override // com.google.android.exoplayer2.util.ea0
        public boolean OooO00o(i90 i90Var, i90 i90Var2) {
            return i90Var2.OooOo0(this.OooO00o) && this.OooO0O0.matcher(i90Var2.OooO0oo(this.OooO00o)).find();
        }

        public String toString() {
            return String.format("[%s~=%s]", this.OooO00o, this.OooO0O0.toString());
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooOOOO extends OooO0OO {
        public OooOOOO(String str, String str2) {
            super(str, str2);
        }

        @Override // com.google.android.exoplayer2.util.ea0
        public boolean OooO00o(i90 i90Var, i90 i90Var2) {
            return i90Var2.OooOo0(this.OooO00o) && a90.OooO00o(i90Var2.OooO0oo(this.OooO00o)).startsWith(this.OooO0O0);
        }

        public String toString() {
            return String.format("[%s^=%s]", this.OooO00o, this.OooO0O0);
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooOo extends ea0 {
        public String OooO00o;

        public OooOo(String str) {
            this.OooO00o = a90.OooO00o(str);
        }

        @Override // com.google.android.exoplayer2.util.ea0
        public boolean OooO00o(i90 i90Var, i90 i90Var2) {
            return a90.OooO00o(i90Var2.OooooOO()).contains(this.OooO00o);
        }

        public String toString() {
            return String.format(":containsData(%s)", this.OooO00o);
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooOo00 extends ea0 {
        public String OooO00o;

        public OooOo00(String str) {
            this.OooO00o = str;
        }

        @Override // com.google.android.exoplayer2.util.ea0
        public boolean OooO00o(i90 i90Var, i90 i90Var2) {
            return i90Var2.o0OoOo0(this.OooO00o);
        }

        public String toString() {
            return String.format(".%s", this.OooO00o);
        }
    }

    /* loaded from: classes6.dex */
    public static final class Oooo0 extends ea0 {
        public String OooO00o;

        public Oooo0(String str) {
            this.OooO00o = a90.OooO00o(str);
        }

        @Override // com.google.android.exoplayer2.util.ea0
        public boolean OooO00o(i90 i90Var, i90 i90Var2) {
            return a90.OooO00o(i90Var2.o0OO00O()).contains(this.OooO00o);
        }

        public String toString() {
            return String.format(":contains(%s)", this.OooO00o);
        }
    }

    /* loaded from: classes6.dex */
    public static final class Oooo000 extends ea0 {
        public String OooO00o;

        public Oooo000(String str) {
            this.OooO00o = a90.OooO00o(str);
        }

        @Override // com.google.android.exoplayer2.util.ea0
        public boolean OooO00o(i90 i90Var, i90 i90Var2) {
            return a90.OooO00o(i90Var2.o00ooo()).contains(this.OooO00o);
        }

        public String toString() {
            return String.format(":containsOwn(%s)", this.OooO00o);
        }
    }

    /* loaded from: classes6.dex */
    public static final class o0000 extends ea0 {
        public String OooO00o;

        public o0000(String str) {
            this.OooO00o = str;
        }

        @Override // com.google.android.exoplayer2.util.ea0
        public boolean OooO00o(i90 i90Var, i90 i90Var2) {
            return i90Var2.o0Oo0oo().endsWith(this.OooO00o);
        }

        public String toString() {
            return String.format("%s", this.OooO00o);
        }
    }

    /* loaded from: classes6.dex */
    public static final class o00000 extends ea0 {
        @Override // com.google.android.exoplayer2.util.ea0
        public boolean OooO00o(i90 i90Var, i90 i90Var2) {
            i90 o00oO0o = i90Var2.Oooo00O();
            if (o00oO0o == null || (o00oO0o instanceof g90)) {
                return false;
            }
            Iterator<i90> it = o00oO0o.Ooooo0o().iterator();
            int i = 0;
            while (it.hasNext()) {
                if (it.next().o0OOO0o().equals(i90Var2.o0OOO0o())) {
                    i++;
                }
            }
            return i == 1;
        }

        public String toString() {
            return ":only-of-type";
        }
    }

    /* loaded from: classes6.dex */
    public static class o000000 extends o000oOoO {
        public o000000(int i, int i2) {
            super(i, i2);
        }

        @Override // com.google.android.exoplayer2.util.ea0.o000oOoO
        public int OooO0O0(i90 i90Var, i90 i90Var2) {
            Iterator<i90> it = i90Var2.Oooo00O().Ooooo0o().iterator();
            int i = 0;
            while (it.hasNext()) {
                i90 next = it.next();
                if (next.o0OOO0o().equals(i90Var2.o0OOO0o())) {
                    i++;
                    continue;
                }
                if (next == i90Var2) {
                    break;
                }
            }
            return i;
        }

        @Override // com.google.android.exoplayer2.util.ea0.o000oOoO
        public String OooO0OO() {
            return "nth-of-type";
        }
    }

    /* loaded from: classes6.dex */
    public static final class o000000O extends ea0 {
        @Override // com.google.android.exoplayer2.util.ea0
        public boolean OooO00o(i90 i90Var, i90 i90Var2) {
            i90 o00oO0o = i90Var2.Oooo00O();
            return o00oO0o != null && !(o00oO0o instanceof g90) && i90Var2.o0ooOoO().size() == 0;
        }

        public String toString() {
            return ":only-child";
        }
    }

    /* loaded from: classes6.dex */
    public static final class o00000O extends ea0 {
        public Pattern OooO00o;

        public o00000O(Pattern pattern) {
            this.OooO00o = pattern;
        }

        @Override // com.google.android.exoplayer2.util.ea0
        public boolean OooO00o(i90 i90Var, i90 i90Var2) {
            return this.OooO00o.matcher(i90Var2.o0OO00O()).find();
        }

        public String toString() {
            return String.format(":matches(%s)", this.OooO00o);
        }
    }

    /* loaded from: classes6.dex */
    public static final class o00000O0 extends ea0 {
        @Override // com.google.android.exoplayer2.util.ea0
        public boolean OooO00o(i90 i90Var, i90 i90Var2) {
            if (i90Var instanceof g90) {
                i90Var = i90Var.OoooOoo(0);
            }
            return i90Var2 == i90Var;
        }

        public String toString() {
            return ":root";
        }
    }

    /* loaded from: classes6.dex */
    public static final class o00000OO extends ea0 {
        public Pattern OooO00o;

        public o00000OO(Pattern pattern) {
            this.OooO00o = pattern;
        }

        @Override // com.google.android.exoplayer2.util.ea0
        public boolean OooO00o(i90 i90Var, i90 i90Var2) {
            return this.OooO00o.matcher(i90Var2.o00ooo()).find();
        }

        public String toString() {
            return String.format(":matchesOwn(%s)", this.OooO00o);
        }
    }

    /* loaded from: classes6.dex */
    public static final class o0000Ooo extends ea0 {
        public String OooO00o;

        public o0000Ooo(String str) {
            this.OooO00o = str;
        }

        @Override // com.google.android.exoplayer2.util.ea0
        public boolean OooO00o(i90 i90Var, i90 i90Var2) {
            return i90Var2.o0Oo0oo().equalsIgnoreCase(this.OooO00o);
        }

        public String toString() {
            return String.format("%s", this.OooO00o);
        }
    }

    /* loaded from: classes6.dex */
    public static class o000OOo extends o000oOoO {
        public o000OOo(int i, int i2) {
            super(i, i2);
        }

        @Override // com.google.android.exoplayer2.util.ea0.o000oOoO
        public int OooO0O0(i90 i90Var, i90 i90Var2) {
            da0 Ooooo0o = i90Var2.Oooo00O().Ooooo0o();
            int i = 0;
            for (int Oooooo0 = i90Var2.Oooooo0(); Oooooo0 < Ooooo0o.size(); Oooooo0++) {
                if (Ooooo0o.get(Oooooo0).o0OOO0o().equals(i90Var2.o0OOO0o())) {
                    i++;
                }
            }
            return i;
        }

        @Override // com.google.android.exoplayer2.util.ea0.o000oOoO
        public String OooO0OO() {
            return "nth-last-of-type";
        }
    }

    /* loaded from: classes6.dex */
    public static abstract class o000oOoO extends ea0 {
        public final int OooO00o;
        public final int OooO0O0;

        public o000oOoO(int i, int i2) {
            this.OooO00o = i;
            this.OooO0O0 = i2;
        }

        @Override // com.google.android.exoplayer2.util.ea0
        public boolean OooO00o(i90 i90Var, i90 i90Var2) {
            i90 o00oO0o = i90Var2.Oooo00O();
            if (o00oO0o == null || (o00oO0o instanceof g90)) {
                return false;
            }
            int OooO0O0 = OooO0O0(i90Var, i90Var2);
            int i = this.OooO00o;
            if (i == 0) {
                return OooO0O0 == this.OooO0O0;
            }
            int i2 = this.OooO0O0;
            return (OooO0O0 - i2) * i >= 0 && (OooO0O0 - i2) % i == 0;
        }

        public abstract int OooO0O0(i90 i90Var, i90 i90Var2);

        public abstract String OooO0OO();

        public String toString() {
            return this.OooO00o == 0 ? String.format(":%s(%d)", OooO0OO(), Integer.valueOf(this.OooO0O0)) : this.OooO0O0 == 0 ? String.format(":%s(%dn)", OooO0OO(), Integer.valueOf(this.OooO00o)) : String.format(":%s(%dn%+d)", OooO0OO(), Integer.valueOf(this.OooO00o), Integer.valueOf(this.OooO0O0));
        }
    }

    /* loaded from: classes6.dex */
    public static final class o00O0O extends o00Oo0 {
        public o00O0O(int i) {
            super(i);
        }

        @Override // com.google.android.exoplayer2.util.ea0
        public boolean OooO00o(i90 i90Var, i90 i90Var2) {
            return i90Var2.Oooooo0() == this.OooO00o;
        }

        public String toString() {
            return String.format(":eq(%d)", Integer.valueOf(this.OooO00o));
        }
    }

    /* loaded from: classes6.dex */
    public static abstract class o00Oo0 extends ea0 {
        public int OooO00o;

        public o00Oo0(int i) {
            this.OooO00o = i;
        }
    }

    /* loaded from: classes6.dex */
    public static final class o00Ooo extends o00Oo0 {
        public o00Ooo(int i) {
            super(i);
        }

        @Override // com.google.android.exoplayer2.util.ea0
        public boolean OooO00o(i90 i90Var, i90 i90Var2) {
            return i90Var2.Oooooo0() > this.OooO00o;
        }

        public String toString() {
            return String.format(":gt(%d)", Integer.valueOf(this.OooO00o));
        }
    }

    /* loaded from: classes6.dex */
    public static final class o00oO0o extends ea0 {
        @Override // com.google.android.exoplayer2.util.ea0
        public boolean OooO00o(i90 i90Var, i90 i90Var2) {
            for (m90 m90Var : i90Var2.OooOOOO()) {
                if (!((m90Var instanceof e90) || (m90Var instanceof h90))) {
                    return false;
                }
            }
            return true;
        }

        public String toString() {
            return ":empty";
        }
    }

    /* loaded from: classes6.dex */
    public static final class o0O0O00 extends o000oOoO {
        public o0O0O00(int i, int i2) {
            super(i, i2);
        }

        @Override // com.google.android.exoplayer2.util.ea0.o000oOoO
        public int OooO0O0(i90 i90Var, i90 i90Var2) {
            return i90Var2.Oooo00O().Ooooo0o().size() - i90Var2.Oooooo0();
        }

        @Override // com.google.android.exoplayer2.util.ea0.o000oOoO
        public String OooO0OO() {
            return "nth-last-child";
        }
    }

    /* loaded from: classes6.dex */
    public static final class o0OO00O extends o000OOo {
        public o0OO00O() {
            super(0, 1);
        }

        @Override // com.google.android.exoplayer2.util.ea0.o000oOoO
        public String toString() {
            return ":last-of-type";
        }
    }

    /* loaded from: classes6.dex */
    public static final class o0OOO0o extends o000000 {
        public o0OOO0o() {
            super(0, 1);
        }

        @Override // com.google.android.exoplayer2.util.ea0.o000oOoO
        public String toString() {
            return ":first-of-type";
        }
    }

    /* loaded from: classes6.dex */
    public static final class o0Oo0oo extends ea0 {
        @Override // com.google.android.exoplayer2.util.ea0
        public boolean OooO00o(i90 i90Var, i90 i90Var2) {
            i90 o00oO0o = i90Var2.Oooo00O();
            return o00oO0o != null && !(o00oO0o instanceof g90) && i90Var2.Oooooo0() == o00oO0o.Ooooo0o().size() - 1;
        }

        public String toString() {
            return ":last-child";
        }
    }

    /* loaded from: classes6.dex */
    public static final class o0OoOo0 extends ea0 {
        public String OooO00o;

        public o0OoOo0(String str) {
            this.OooO00o = str;
        }

        @Override // com.google.android.exoplayer2.util.ea0
        public boolean OooO00o(i90 i90Var, i90 i90Var2) {
            return this.OooO00o.equals(i90Var2.o00Oo0());
        }

        public String toString() {
            return String.format("#%s", this.OooO00o);
        }
    }

    /* loaded from: classes6.dex */
    public static final class o0ooOOo extends ea0 {
        @Override // com.google.android.exoplayer2.util.ea0
        public boolean OooO00o(i90 i90Var, i90 i90Var2) {
            i90 o00oO0o = i90Var2.Oooo00O();
            return o00oO0o != null && !(o00oO0o instanceof g90) && i90Var2.Oooooo0() == 0;
        }

        public String toString() {
            return ":first-child";
        }
    }

    /* loaded from: classes6.dex */
    public static final class oo000o extends o00Oo0 {
        public oo000o(int i) {
            super(i);
        }

        @Override // com.google.android.exoplayer2.util.ea0
        public boolean OooO00o(i90 i90Var, i90 i90Var2) {
            return i90Var != i90Var2 && i90Var2.Oooooo0() < this.OooO00o;
        }

        public String toString() {
            return String.format(":lt(%d)", Integer.valueOf(this.OooO00o));
        }
    }

    /* loaded from: classes6.dex */
    public static final class oo0o0Oo extends o000oOoO {
        public oo0o0Oo(int i, int i2) {
            super(i, i2);
        }

        @Override // com.google.android.exoplayer2.util.ea0.o000oOoO
        public int OooO0O0(i90 i90Var, i90 i90Var2) {
            return i90Var2.Oooooo0() + 1;
        }

        @Override // com.google.android.exoplayer2.util.ea0.o000oOoO
        public String OooO0OO() {
            return "nth-child";
        }
    }

    public abstract boolean OooO00o(i90 i90Var, i90 i90Var2);
}
