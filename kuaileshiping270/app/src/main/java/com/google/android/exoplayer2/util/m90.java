package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.g90;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes6.dex */
public abstract class m90 implements Cloneable {
    public m90 OooO0Oo;
    public int OooO0o0;

    /* loaded from: classes6.dex */
    public class OooO00o implements ga0 {
        public final /* synthetic */ String OooO00o;

        public OooO00o(m90 m90Var, String str) {
            this.OooO00o = str;
        }

        @Override // com.google.android.exoplayer2.util.ga0
        public void OooO00o(m90 m90Var, int i) {
            m90Var.OooOOo(this.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.ga0
        public void OooO0O0(m90 m90Var, int i) {
        }
    }

    /* loaded from: classes6.dex */
    public static class OooO0O0 implements ga0 {
        public Appendable OooO00o;
        public g90.OooO00o OooO0O0;

        public OooO0O0(Appendable appendable, g90.OooO00o oooO00o) {
            this.OooO00o = appendable;
            this.OooO0O0 = oooO00o;
            oooO00o.OooOO0o();
        }

        @Override // com.google.android.exoplayer2.util.ga0
        public void OooO00o(m90 m90Var, int i) {
            try {
                m90Var.OooOooO(this.OooO00o, i, this.OooO0O0);
            } catch (IOException e) {
                throw new v80(e);
            }
        }

        @Override // com.google.android.exoplayer2.util.ga0
        public void OooO0O0(m90 m90Var, int i) {
            if (!m90Var.OooOoO().equals("#text")) {
                try {
                    m90Var.OooOooo(this.OooO00o, i, this.OooO0O0);
                } catch (IOException e) {
                    throw new v80(e);
                }
            }
        }
    }

    public m90 OooO(String str, String str2) {
        OooOO0().OooOoO(str, str2);
        return this;
    }

    public String OooO0o(String str) {
        z80.OooO0oo(str);
        return !OooOo0(str) ? "" : y80.OooOO0O(OooOO0O(), OooO0oo(str));
    }

    public void OooO0oO(int i, m90... m90VarArr) {
        z80.OooO0o(m90VarArr);
        List<m90> OooOOoo = OooOOoo();
        for (m90 m90Var : m90VarArr) {
            Oooo0o0(m90Var);
        }
        OooOOoo.addAll(i, Arrays.asList(m90VarArr));
        Oooo0(i);
    }

    public String OooO0oo(String str) {
        z80.OooOO0(str);
        if (!OooOo0O()) {
            return "";
        }
        String OooOOOo = OooOO0().OooOOOo(str);
        return OooOOOo.length() > 0 ? OooOOOo : str.startsWith("abs:") ? OooO0o(str.substring(4)) : "";
    }

    public abstract c90 OooOO0();

    public abstract String OooOO0O();

    public m90 OooOO0o(m90 m90Var) {
        z80.OooOO0(m90Var);
        z80.OooOO0(this.OooO0Oo);
        this.OooO0Oo.OooO0oO(this.OooO0o0, m90Var);
        return this;
    }

    public abstract int OooOOO();

    public m90 OooOOO0(int i) {
        return OooOOoo().get(i);
    }

    public List<m90> OooOOOO() {
        return Collections.unmodifiableList(OooOOoo());
    }

    /* renamed from: OooOOOo */
    public m90 clone() {
        m90 OooOOo0 = OooOOo0(null);
        LinkedList linkedList = new LinkedList();
        linkedList.add(OooOOo0);
        while (!linkedList.isEmpty()) {
            m90 m90Var = (m90) linkedList.remove();
            int OooOOO = m90Var.OooOOO();
            for (int i = 0; i < OooOOO; i++) {
                List<m90> OooOOoo = m90Var.OooOOoo();
                m90 OooOOo02 = OooOOoo.get(i).OooOOo0(m90Var);
                OooOOoo.set(i, OooOOo02);
                linkedList.add(OooOOo02);
            }
        }
        return OooOOo0;
    }

    public abstract void OooOOo(String str);

    public m90 OooOOo0(m90 m90Var) {
        try {
            m90 m90Var2 = (m90) super.clone();
            m90Var2.OooO0Oo = m90Var;
            m90Var2.OooO0o0 = m90Var == null ? 0 : this.OooO0o0;
            return m90Var2;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public abstract List<m90> OooOOoo();

    public void OooOo(Appendable appendable, int i, g90.OooO00o oooO00o) throws IOException {
        appendable.append('\n').append(y80.OooOO0(i * oooO00o.OooOO0()));
    }

    public boolean OooOo0(String str) {
        z80.OooOO0(str);
        if (str.startsWith("abs:")) {
            String substring = str.substring(4);
            if (OooOO0().OooOOo(substring) && !OooO0o(substring).equals("")) {
                return true;
            }
        }
        return OooOO0().OooOOo(str);
    }

    public g90.OooO00o OooOo00() {
        g90 Oooo000 = Oooo000();
        if (Oooo000 == null) {
            Oooo000 = new g90("");
        }
        return Oooo000.o0O0O00();
    }

    public abstract boolean OooOo0O();

    public boolean OooOo0o() {
        return this.OooO0Oo != null;
    }

    public abstract String OooOoO();

    public m90 OooOoO0() {
        m90 m90Var = this.OooO0Oo;
        if (m90Var == null) {
            return null;
        }
        List<m90> OooOOoo = m90Var.OooOOoo();
        int i = this.OooO0o0 + 1;
        if (OooOOoo.size() > i) {
            return OooOOoo.get(i);
        }
        return null;
    }

    public void OooOoOO() {
    }

    public void OooOoo(Appendable appendable) {
        fa0.OooO00o(new OooO0O0(appendable, OooOo00()), this);
    }

    public String OooOoo0() {
        StringBuilder sb = new StringBuilder(128);
        OooOoo(sb);
        return sb.toString();
    }

    public abstract void OooOooO(Appendable appendable, int i, g90.OooO00o oooO00o) throws IOException;

    public abstract void OooOooo(Appendable appendable, int i, g90.OooO00o oooO00o) throws IOException;

    public void Oooo(int i) {
        this.OooO0o0 = i;
    }

    public final void Oooo0(int i) {
        List<m90> OooOOoo = OooOOoo();
        while (i < OooOOoo.size()) {
            OooOOoo.get(i).Oooo(i);
            i++;
        }
    }

    public g90 Oooo000() {
        m90 Oooo0o = Oooo0o();
        if (Oooo0o instanceof g90) {
            return (g90) Oooo0o;
        }
        return null;
    }

    public m90 Oooo00O() {
        return this.OooO0Oo;
    }

    public final m90 Oooo00o() {
        return this.OooO0Oo;
    }

    public void Oooo0O0() {
        z80.OooOO0(this.OooO0Oo);
        this.OooO0Oo.Oooo0OO(this);
    }

    public void Oooo0OO(m90 m90Var) {
        z80.OooO0Oo(m90Var.OooO0Oo == this);
        int i = m90Var.OooO0o0;
        OooOOoo().remove(i);
        Oooo0(i);
        m90Var.OooO0Oo = null;
    }

    public m90 Oooo0o() {
        m90 m90Var = this;
        while (true) {
            m90 m90Var2 = m90Var.OooO0Oo;
            if (m90Var2 == null) {
                return m90Var;
            }
            m90Var = m90Var2;
        }
    }

    public void Oooo0o0(m90 m90Var) {
        m90Var.Oooo0oo(this);
    }

    public void Oooo0oO(String str) {
        z80.OooOO0(str);
        OoooO0O(new OooO00o(this, str));
    }

    public void Oooo0oo(m90 m90Var) {
        z80.OooOO0(m90Var);
        m90 m90Var2 = this.OooO0Oo;
        if (m90Var2 != null) {
            m90Var2.Oooo0OO(this);
        }
        this.OooO0Oo = m90Var;
    }

    public List<m90> OoooO0() {
        m90 m90Var = this.OooO0Oo;
        if (m90Var == null) {
            return Collections.emptyList();
        }
        List<m90> OooOOoo = m90Var.OooOOoo();
        ArrayList arrayList = new ArrayList(OooOOoo.size() - 1);
        for (m90 m90Var2 : OooOOoo) {
            if (m90Var2 != this) {
                arrayList.add(m90Var2);
            }
        }
        return arrayList;
    }

    public int OoooO00() {
        return this.OooO0o0;
    }

    public m90 OoooO0O(ga0 ga0Var) {
        z80.OooOO0(ga0Var);
        fa0.OooO00o(ga0Var, this);
        return this;
    }

    public boolean equals(Object obj) {
        return this == obj;
    }

    public String toString() {
        return OooOoo0();
    }
}
