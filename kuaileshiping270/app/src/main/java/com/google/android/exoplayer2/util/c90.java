package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.g90;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public class c90 implements Iterable<b90>, Cloneable {
    public static final String[] OooO0oO = new String[0];
    public int OooO0Oo = 0;
    public String[] OooO0o;
    public String[] OooO0o0;

    /* loaded from: classes6.dex */
    public class OooO00o implements Iterator<b90> {
        public int OooO0Oo = 0;

        public OooO00o() {
        }

        /* renamed from: OooO00o */
        public b90 next() {
            c90 c90Var = c90.this;
            String[] strArr = c90Var.OooO0o0;
            int i = this.OooO0Oo;
            b90 b90Var = new b90(strArr[i], c90Var.OooO0o[i], c90Var);
            this.OooO0Oo++;
            return b90Var;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.OooO0Oo < c90.this.OooO0Oo;
        }

        @Override // java.util.Iterator
        public void remove() {
            c90 c90Var = c90.this;
            int i = this.OooO0Oo - 1;
            this.OooO0Oo = i;
            c90Var.OooOoOO(i);
        }
    }

    public c90() {
        String[] strArr = OooO0oO;
        this.OooO0o0 = strArr;
        this.OooO0o = strArr;
    }

    public static String OooOO0o(String str) {
        return str == null ? "" : str;
    }

    public static String[] OooOOO(String[] strArr, int i) {
        String[] strArr2 = new String[i];
        System.arraycopy(strArr, 0, strArr2, 0, Math.min(strArr.length, i));
        return strArr2;
    }

    public void OooO(c90 c90Var) {
        if (c90Var.size() != 0) {
            OooOO0O(this.OooO0Oo + c90Var.OooO0Oo);
            Iterator<b90> it = c90Var.iterator();
            while (it.hasNext()) {
                OooOoO0(it.next());
            }
        }
    }

    public final void OooO0oo(String str, String str2) {
        OooOO0O(this.OooO0Oo + 1);
        String[] strArr = this.OooO0o0;
        int i = this.OooO0Oo;
        strArr[i] = str;
        this.OooO0o[i] = str2;
        this.OooO0Oo = i + 1;
    }

    public List<b90> OooOO0() {
        Object obj;
        ArrayList arrayList = new ArrayList(this.OooO0Oo);
        for (int i = 0; i < this.OooO0Oo; i++) {
            if (this.OooO0o[i] == null) {
                obj = new d90(this.OooO0o0[i]);
            } else {
                obj = new b90(this.OooO0o0[i], this.OooO0o[i], this);
            }
            arrayList.add(obj);
        }
        return Collections.unmodifiableList(arrayList);
    }

    public final void OooOO0O(int i) {
        z80.OooO0Oo(i >= this.OooO0Oo);
        int length = this.OooO0o0.length;
        if (length < i) {
            int i2 = 4;
            if (length >= 4) {
                i2 = this.OooO0Oo * 2;
            }
            if (i <= i2) {
                i = i2;
            }
            this.OooO0o0 = OooOOO(this.OooO0o0, i);
            this.OooO0o = OooOOO(this.OooO0o, i);
        }
    }

    /* renamed from: OooOOO0 */
    public c90 clone() {
        try {
            c90 c90Var = (c90) super.clone();
            c90Var.OooO0Oo = this.OooO0Oo;
            this.OooO0o0 = OooOOO(this.OooO0o0, this.OooO0Oo);
            this.OooO0o = OooOOO(this.OooO0o, this.OooO0Oo);
            return c90Var;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public String OooOOOO(String str) {
        int OooOo0 = OooOo0(str);
        return OooOo0 == -1 ? "" : OooOO0o(this.OooO0o[OooOo0]);
    }

    public String OooOOOo(String str) {
        int OooOo0O = OooOo0O(str);
        return OooOo0O == -1 ? "" : OooOO0o(this.OooO0o[OooOo0O]);
    }

    public boolean OooOOo(String str) {
        return OooOo0O(str) != -1;
    }

    public boolean OooOOo0(String str) {
        return OooOo0(str) != -1;
    }

    public String OooOOoo() {
        StringBuilder sb = new StringBuilder();
        try {
            OooOo00(sb, new g90("").o0O0O00());
            return sb.toString();
        } catch (IOException e) {
            throw new v80(e);
        }
    }

    public c90 OooOo(String str, String str2) {
        int OooOo0 = OooOo0(str);
        if (OooOo0 != -1) {
            this.OooO0o[OooOo0] = str2;
        } else {
            OooO0oo(str, str2);
        }
        return this;
    }

    public int OooOo0(String str) {
        z80.OooOO0(str);
        for (int i = 0; i < this.OooO0Oo; i++) {
            if (str.equals(this.OooO0o0[i])) {
                return i;
            }
        }
        return -1;
    }

    public final void OooOo00(Appendable appendable, g90.OooO00o oooO00o) throws IOException {
        int i = this.OooO0Oo;
        for (int i2 = 0; i2 < i; i2++) {
            String str = this.OooO0o0[i2];
            String str2 = this.OooO0o[i2];
            appendable.append(WebvttCueParser.CHAR_SPACE).append(str);
            if (oooO00o.OooOOO() != g90.OooO00o.EnumC3019OooO00o.html || (str2 != null && (!str2.equals(str) || !b90.OooOO0o(str)))) {
                appendable.append("=\"");
                if (str2 == null) {
                    str2 = "";
                }
                j90.OooO0o0(appendable, str2, oooO00o, true, false, false);
                appendable.append('\"');
            }
        }
    }

    public final int OooOo0O(String str) {
        z80.OooOO0(str);
        for (int i = 0; i < this.OooO0Oo; i++) {
            if (str.equalsIgnoreCase(this.OooO0o0[i])) {
                return i;
            }
        }
        return -1;
    }

    public void OooOo0o() {
        for (int i = 0; i < this.OooO0Oo; i++) {
            String[] strArr = this.OooO0o0;
            strArr[i] = a90.OooO00o(strArr[i]);
        }
    }

    public void OooOoO(String str, String str2) {
        int OooOo0O = OooOo0O(str);
        if (OooOo0O != -1) {
            this.OooO0o[OooOo0O] = str2;
            if (!this.OooO0o0[OooOo0O].equals(str)) {
                this.OooO0o0[OooOo0O] = str;
                return;
            }
            return;
        }
        OooO0oo(str, str2);
    }

    public c90 OooOoO0(b90 b90Var) {
        z80.OooOO0(b90Var);
        OooOo(b90Var.getKey(), b90Var.getValue());
        b90Var.OooO0o = this;
        return this;
    }

    public final void OooOoOO(int i) {
        z80.OooO0O0(i >= this.OooO0Oo);
        int i2 = (this.OooO0Oo - i) - 1;
        if (i2 > 0) {
            String[] strArr = this.OooO0o0;
            int i3 = i + 1;
            System.arraycopy(strArr, i3, strArr, i, i2);
            String[] strArr2 = this.OooO0o;
            System.arraycopy(strArr2, i3, strArr2, i, i2);
        }
        int i4 = this.OooO0Oo - 1;
        this.OooO0Oo = i4;
        this.OooO0o0[i4] = null;
        this.OooO0o[i4] = null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c90.class != obj.getClass()) {
            return false;
        }
        c90 c90Var = (c90) obj;
        if (this.OooO0Oo == c90Var.OooO0Oo && Arrays.equals(this.OooO0o0, c90Var.OooO0o0)) {
            return Arrays.equals(this.OooO0o, c90Var.OooO0o);
        }
        return false;
    }

    public int hashCode() {
        return (((this.OooO0Oo * 31) + Arrays.hashCode(this.OooO0o0)) * 31) + Arrays.hashCode(this.OooO0o);
    }

    @Override // java.lang.Iterable
    public Iterator<b90> iterator() {
        return new OooO00o();
    }

    public int size() {
        return this.OooO0Oo;
    }

    public String toString() {
        return OooOOoo();
    }
}
