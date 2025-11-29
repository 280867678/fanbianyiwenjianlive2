package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.ea0;
import com.google.android.exoplayer2.util.g90;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public class i90 extends m90 {
    public static final List<m90> OooOO0O = Collections.emptyList();
    public c90 OooO;
    public v90 OooO0o;
    public WeakReference<List<i90>> OooO0oO;
    public List<m90> OooO0oo;
    public String OooOO0;

    /* loaded from: classes6.dex */
    public class OooO00o implements ga0 {
        public final /* synthetic */ StringBuilder OooO00o;

        public OooO00o(i90 i90Var, StringBuilder sb) {
            this.OooO00o = sb;
        }

        @Override // com.google.android.exoplayer2.util.ga0
        public void OooO00o(m90 m90Var, int i) {
            if (m90Var instanceof n90) {
                i90.OoooOOO(this.OooO00o, (n90) m90Var);
            } else if (m90Var instanceof i90) {
                i90 i90Var = (i90) m90Var;
                if (this.OooO00o.length() <= 0) {
                    return;
                }
                if ((i90Var.o00o0O() || i90Var.OooO0o.OooO0O0().equals(TtmlNode.TAG_BR)) && !n90.OoooOOo(this.OooO00o)) {
                    this.OooO00o.append(WebvttCueParser.CHAR_SPACE);
                }
            }
        }

        @Override // com.google.android.exoplayer2.util.ga0
        public void OooO0O0(m90 m90Var, int i) {
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooO0O0 extends x80<m90> {
        public final i90 OooO0Oo;

        public OooO0O0(i90 i90Var, int i) {
            super(i);
            this.OooO0Oo = i90Var;
        }

        @Override // com.google.android.exoplayer2.util.x80
        public void OooO0o() {
            this.OooO0Oo.OooOoOO();
        }
    }

    static {
        Pattern.compile("\\s+");
    }

    public i90(v90 v90Var, String str, c90 c90Var) {
        z80.OooOO0(v90Var);
        z80.OooOO0(str);
        this.OooO0oo = OooOO0O;
        this.OooOO0 = str;
        this.OooO = c90Var;
        this.OooO0o = v90Var;
    }

    public static void OoooOOO(StringBuilder sb, n90 n90Var) {
        String o000oOoO = n90Var.o000oOoO();
        if (o00oO0O(n90Var.OooO0Oo)) {
            sb.append(o000oOoO);
        } else {
            y80.OooO00o(sb, o000oOoO, n90.OoooOOo(sb));
        }
    }

    public static void OoooOOo(i90 i90Var, StringBuilder sb) {
        if (i90Var.OooO0o.OooO0O0().equals(TtmlNode.TAG_BR) && !n90.OoooOOo(sb)) {
            sb.append(" ");
        }
    }

    public static <E extends i90> int o00Ooo(i90 i90Var, List<E> list) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) == i90Var) {
                return i;
            }
        }
        return 0;
    }

    public static boolean o00oO0O(m90 m90Var) {
        if (m90Var == null || !(m90Var instanceof i90)) {
            return false;
        }
        i90 i90Var = (i90) m90Var;
        return i90Var.OooO0o.OooO0oo() || (i90Var.Oooo00O() != null && i90Var.Oooo00O().OooO0o.OooO0oo());
    }

    @Override // com.google.android.exoplayer2.util.m90
    public c90 OooOO0() {
        if (!OooOo0O()) {
            this.OooO = new c90();
        }
        return this.OooO;
    }

    @Override // com.google.android.exoplayer2.util.m90
    public String OooOO0O() {
        return this.OooOO0;
    }

    @Override // com.google.android.exoplayer2.util.m90
    public int OooOOO() {
        return this.OooO0oo.size();
    }

    @Override // com.google.android.exoplayer2.util.m90
    public void OooOOo(String str) {
        this.OooOO0 = str;
    }

    @Override // com.google.android.exoplayer2.util.m90
    public List<m90> OooOOoo() {
        if (this.OooO0oo == OooOO0O) {
            this.OooO0oo = new OooO0O0(this, 4);
        }
        return this.OooO0oo;
    }

    @Override // com.google.android.exoplayer2.util.m90
    public boolean OooOo0O() {
        return this.OooO != null;
    }

    @Override // com.google.android.exoplayer2.util.m90
    public String OooOoO() {
        return this.OooO0o.OooO0O0();
    }

    @Override // com.google.android.exoplayer2.util.m90
    public void OooOoOO() {
        super.OooOoOO();
        this.OooO0oO = null;
    }

    @Override // com.google.android.exoplayer2.util.m90
    public void OooOooO(Appendable appendable, int i, g90.OooO00o oooO00o) throws IOException {
        if (oooO00o.OooOOO0() && (this.OooO0o.OooO00o() || ((Oooo00O() != null && Oooo00O().o0OOO0o().OooO00o()) || oooO00o.OooOO0O()))) {
            if (!(appendable instanceof StringBuilder)) {
                OooOo(appendable, i, oooO00o);
            } else if (((StringBuilder) appendable).length() > 0) {
                OooOo(appendable, i, oooO00o);
            }
        }
        appendable.append(WebvttCueParser.CHAR_LESS_THAN).append(o0Oo0oo());
        c90 c90Var = this.OooO;
        if (c90Var != null) {
            c90Var.OooOo00(appendable, oooO00o);
        }
        if (!this.OooO0oo.isEmpty() || !this.OooO0o.OooO0oO()) {
            appendable.append(WebvttCueParser.CHAR_GREATER_THAN);
        } else if (oooO00o.OooOOO() != g90.OooO00o.EnumC3019OooO00o.html || !this.OooO0o.OooO0Oo()) {
            appendable.append(" />");
        } else {
            appendable.append(WebvttCueParser.CHAR_GREATER_THAN);
        }
    }

    @Override // com.google.android.exoplayer2.util.m90
    public void OooOooo(Appendable appendable, int i, g90.OooO00o oooO00o) throws IOException {
        if (!this.OooO0oo.isEmpty() || !this.OooO0o.OooO0oO()) {
            if (oooO00o.OooOOO0() && !this.OooO0oo.isEmpty() && (this.OooO0o.OooO00o() || (oooO00o.OooOO0O() && (this.OooO0oo.size() > 1 || (this.OooO0oo.size() == 1 && !(this.OooO0oo.get(0) instanceof n90)))))) {
                OooOo(appendable, i, oooO00o);
            }
            appendable.append("</").append(o0Oo0oo()).append(WebvttCueParser.CHAR_GREATER_THAN);
        }
    }

    public i90 OoooOo0(String str, String str2) {
        super.OooO(str, str2);
        return this;
    }

    public i90 OoooOoO(m90 m90Var) {
        super.OooOO0o(m90Var);
        return this;
    }

    public i90 OoooOoo(int i) {
        return Ooooo00().get(i);
    }

    public final List<i90> Ooooo00() {
        List<i90> list;
        WeakReference<List<i90>> weakReference = this.OooO0oO;
        if (!(weakReference == null || (list = weakReference.get()) == null)) {
            return list;
        }
        int size = this.OooO0oo.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            m90 m90Var = this.OooO0oo.get(i);
            if (m90Var instanceof i90) {
                arrayList.add((i90) m90Var);
            }
        }
        this.OooO0oO = new WeakReference<>(arrayList);
        return arrayList;
    }

    public da0 Ooooo0o() {
        return new da0(Ooooo00());
    }

    /* renamed from: OooooO0 */
    public i90 clone() {
        return (i90) super.clone();
    }

    public String OooooOO() {
        StringBuilder sb = new StringBuilder();
        for (m90 m90Var : this.OooO0oo) {
            if (m90Var instanceof f90) {
                sb.append(((f90) m90Var).o000oOoO());
            } else if (m90Var instanceof e90) {
                sb.append(((e90) m90Var).o000oOoO());
            } else if (m90Var instanceof i90) {
                sb.append(((i90) m90Var).OooooOO());
            }
        }
        return sb.toString();
    }

    /* renamed from: OooooOo */
    public i90 OooOOo0(m90 m90Var) {
        i90 i90Var = (i90) super.OooOOo0(m90Var);
        c90 c90Var = this.OooO;
        i90Var.OooO = c90Var != null ? c90Var.clone() : null;
        i90Var.OooOO0 = this.OooOO0;
        OooO0O0 oooO0O0 = new OooO0O0(i90Var, this.OooO0oo.size());
        i90Var.OooO0oo = oooO0O0;
        oooO0O0.addAll(this.OooO0oo);
        return i90Var;
    }

    public da0 Oooooo() {
        return ba0.OooO00o(new ea0.OooO00o(), this);
    }

    public int Oooooo0() {
        if (Oooo00O() == null) {
            return 0;
        }
        return o00Ooo(this, Oooo00O().Ooooo00());
    }

    public i90 OoooooO(String str) {
        z80.OooO0oo(str);
        da0 OooO00o2 = ba0.OooO00o(new ea0.o0OoOo0(str), this);
        if (OooO00o2.size() > 0) {
            return OooO00o2.get(0);
        }
        return null;
    }

    public da0 Ooooooo(String str) {
        z80.OooO0oo(str);
        return ba0.OooO00o(new ea0.OooOo00(str), this);
    }

    public i90 o000oOoO(m90 m90Var) {
        z80.OooOO0(m90Var);
        Oooo0o0(m90Var);
        OooOOoo();
        this.OooO0oo.add(m90Var);
        m90Var.Oooo(this.OooO0oo.size() - 1);
        return this;
    }

    public final void o00O0O(StringBuilder sb) {
        for (m90 m90Var : this.OooO0oo) {
            m90Var.OooOoo(sb);
        }
    }

    public String o00Oo0() {
        return OooOO0().OooOOOo("id");
    }

    public boolean o00o0O() {
        return this.OooO0o.OooO0OO();
    }

    /* renamed from: o00oO0o */
    public final i90 Oooo00O() {
        return (i90) this.OooO0Oo;
    }

    public String o00ooo() {
        StringBuilder sb = new StringBuilder();
        oo000o(sb);
        return sb.toString().trim();
    }

    public String o0OO00O() {
        StringBuilder sb = new StringBuilder();
        fa0.OooO00o(new OooO00o(this, sb), this);
        return sb.toString().trim();
    }

    public v90 o0OOO0o() {
        return this.OooO0o;
    }

    public String o0Oo0oo() {
        return this.OooO0o.OooO0O0();
    }

    public boolean o0OoOo0(String str) {
        String OooOOOo = OooOO0().OooOOOo("class");
        int length = OooOOOo.length();
        int length2 = str.length();
        if (length != 0 && length >= length2) {
            if (length == length2) {
                return str.equalsIgnoreCase(OooOOOo);
            }
            boolean z = false;
            int i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                if (Character.isWhitespace(OooOOOo.charAt(i2))) {
                    if (!z) {
                        continue;
                    } else if (i2 - i == length2 && OooOOOo.regionMatches(true, i, str, 0, length2)) {
                        return true;
                    } else {
                        z = false;
                    }
                } else if (!z) {
                    i = i2;
                    z = true;
                }
            }
            if (z && length - i == length2) {
                return OooOOOo.regionMatches(true, i, str, 0, length2);
            }
        }
        return false;
    }

    public i90 o0ooOO0() {
        if (this.OooO0Oo == null) {
            return null;
        }
        List<i90> Ooooo00 = Oooo00O().Ooooo00();
        Integer valueOf = Integer.valueOf(o00Ooo(this, Ooooo00));
        z80.OooOO0(valueOf);
        if (valueOf.intValue() > 0) {
            return Ooooo00.get(valueOf.intValue() - 1);
        }
        return null;
    }

    public da0 o0ooOOo(String str) {
        return ia0.OooO0O0(str, this);
    }

    public da0 o0ooOoO() {
        if (this.OooO0Oo == null) {
            return new da0(0);
        }
        List<i90> Ooooo00 = Oooo00O().Ooooo00();
        da0 da0Var = new da0(Ooooo00.size() - 1);
        for (i90 i90Var : Ooooo00) {
            if (i90Var != this) {
                da0Var.add(i90Var);
            }
        }
        return da0Var;
    }

    public final void oo000o(StringBuilder sb) {
        for (m90 m90Var : this.OooO0oo) {
            if (m90Var instanceof n90) {
                OoooOOO(sb, (n90) m90Var);
            } else if (m90Var instanceof i90) {
                OoooOOo((i90) m90Var, sb);
            }
        }
    }

    public String ooOO() {
        StringBuilder OooOOO0 = y80.OooOOO0();
        o00O0O(OooOOO0);
        boolean OooOOO02 = OooOo00().OooOOO0();
        String sb = OooOOO0.toString();
        return OooOOO02 ? sb.trim() : sb;
    }

    @Override // com.google.android.exoplayer2.util.m90
    public String toString() {
        return OooOoo0();
    }

    public i90(v90 v90Var, String str) {
        this(v90Var, str, null);
    }
}
