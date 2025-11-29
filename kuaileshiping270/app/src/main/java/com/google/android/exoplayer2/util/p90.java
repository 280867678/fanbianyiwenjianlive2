package com.google.android.exoplayer2.util;

import androidx.appcompat.view.SupportMenuInflater;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.w90;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class p90 extends aa0 {
    public q90 OooOO0O;
    public q90 OooOO0o;
    public i90 OooOOO;
    public boolean OooOOO0;
    public k90 OooOOOO;
    public i90 OooOOOo;
    public List<String> OooOOo;
    public ArrayList<i90> OooOOo0;
    public w90.OooOO0 OooOOoo;
    public boolean OooOo0;
    public boolean OooOo00;
    public boolean OooOo0O;
    public String[] OooOo0o = {null};
    public static final String[] OooOo = {"applet", "caption", "html", "marquee", "object", "table", "td", "th"};
    public static final String[] OooOoO0 = {"ol", "ul"};
    public static final String[] OooOoO = {"button"};
    public static final String[] OooOoOO = {"html", "table"};
    public static final String[] OooOoo0 = {"optgroup", "option"};
    public static final String[] OooOoo = {"dd", "dt", "li", "optgroup", "option", TtmlNode.TAG_P, "rp", "rt"};
    public static final String[] OooOooO = {"address", "applet", "area", "article", "aside", "base", "basefont", "bgsound", "blockquote", "body", TtmlNode.TAG_BR, "button", "caption", TtmlNode.CENTER, "col", "colgroup", "command", "dd", "details", "dir", TtmlNode.TAG_DIV, "dl", "dt", "embed", "fieldset", "figcaption", "figure", "footer", "form", "frame", "frameset", "h1", "h2", "h3", "h4", "h5", "h6", TtmlNode.TAG_HEAD, TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER, "hgroup", "hr", "html", "iframe", "img", "input", "isindex", "li", "link", "listing", "marquee", SupportMenuInflater.XML_MENU, "meta", "nav", "noembed", "noframes", "noscript", "object", "ol", TtmlNode.TAG_P, "param", "plaintext", "pre", "script", "section", "select", "style", "summary", "table", "tbody", "td", "textarea", "tfoot", "th", "thead", "title", "tr", "ul", "wbr", "xmp"};

    public i90 OooO(i90 i90Var) {
        for (int size = this.OooO0Oo.size() - 1; size >= 0; size--) {
            if (this.OooO0Oo.get(size) == i90Var) {
                return this.OooO0Oo.get(size - 1);
            }
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.util.aa0
    public void OooO0O0(Reader reader, String str, s90 s90Var, t90 t90Var) {
        super.OooO0O0(reader, str, s90Var, t90Var);
        this.OooOO0O = q90.OooO0Oo;
        this.OooOO0o = null;
        this.OooOOO0 = false;
        this.OooOOO = null;
        this.OooOOOO = null;
        this.OooOOOo = null;
        this.OooOOo0 = new ArrayList<>();
        this.OooOOo = new ArrayList();
        this.OooOOoo = new w90.OooOO0();
        this.OooOo00 = true;
        this.OooOo0 = false;
        this.OooOo0O = false;
    }

    @Override // com.google.android.exoplayer2.util.aa0
    public boolean OooO0Oo(w90 w90Var) {
        this.OooO0o = w90Var;
        return this.OooOO0O.OooOO0O(w90Var, this);
    }

    public void OooOO0() {
        while (!this.OooOOo0.isEmpty() && o00oO0o() != null) {
        }
    }

    public final void OooOO0O(String... strArr) {
        for (int size = this.OooO0Oo.size() - 1; size >= 0; size--) {
            i90 i90Var = this.OooO0Oo.get(size);
            if (!y80.OooO0O0(i90Var.OooOoO(), strArr) && !i90Var.OooOoO().equals("html")) {
                this.OooO0Oo.remove(size);
            } else {
                return;
            }
        }
    }

    public void OooOO0o() {
        OooOO0O("tbody", "tfoot", "thead", "template");
    }

    public void OooOOO() {
        OooOO0O("tr", "template");
    }

    public void OooOOO0() {
        OooOO0O("table");
    }

    public t90 OooOOOO() {
        return t90.OooO0OO;
    }

    public void OooOOOo(q90 q90Var) {
        if (this.OooO0oO.OooO0o()) {
            this.OooO0oO.add(new r90(this.OooO00o.OooOooo(), "Unexpected token [%s] when in state [%s]", this.OooO0o.OooOOO(), q90Var));
        }
    }

    public boolean OooOOo() {
        return this.OooOo00;
    }

    public void OooOOo0(boolean z) {
        this.OooOo00 = z;
    }

    public void OooOOoo() {
        OooOo00(null);
    }

    public k90 OooOo() {
        return this.OooOOOO;
    }

    public i90 OooOo0(String str) {
        for (int size = this.OooOOo0.size() - 1; size >= 0; size--) {
            i90 i90Var = this.OooOOo0.get(size);
            if (i90Var == null) {
                return null;
            }
            if (i90Var.OooOoO().equals(str)) {
                return i90Var;
            }
        }
        return null;
    }

    public void OooOo00(String str) {
        while (str != null && !OooO00o().OooOoO().equals(str) && y80.OooO0OO(OooO00o().OooOoO(), OooOoo)) {
            OoooooO();
        }
    }

    public String OooOo0O() {
        return this.OooO0o0;
    }

    public g90 OooOo0o() {
        return this.OooO0OO;
    }

    public i90 OooOoO() {
        return this.OooOOO;
    }

    public i90 OooOoO0(String str) {
        for (int size = this.OooO0Oo.size() - 1; size >= 0; size--) {
            i90 i90Var = this.OooO0Oo.get(size);
            if (i90Var.OooOoO().equals(str)) {
                return i90Var;
            }
        }
        return null;
    }

    public List<String> OooOoOO() {
        return this.OooOOo;
    }

    public boolean OooOoo(String str) {
        return Oooo000(str, OooOoO);
    }

    public ArrayList<i90> OooOoo0() {
        return this.OooO0Oo;
    }

    public boolean OooOooO(String str) {
        return Oooo000(str, OooOoO0);
    }

    public boolean OooOooo(String str) {
        return Oooo000(str, null);
    }

    public i90 Oooo(w90.OooOO0O oooOO0O) {
        v90 OooOO0O = v90.OooOO0O(oooOO0O.OooOoO(), this.OooO0oo);
        i90 i90Var = new i90(OooOO0O, this.OooO0o0, oooOO0O.OooOO0);
        OoooO(i90Var);
        if (oooOO0O.OooOoO0()) {
            if (!OooOO0O.OooO0o()) {
                OooOO0O.OooOO0();
            } else if (!OooOO0O.OooO0Oo()) {
                this.OooO0O0.OooOOo0("Tag cannot be self closing; not a void tag");
            }
        }
        return i90Var;
    }

    public final boolean Oooo0(String str, String[] strArr, String[] strArr2) {
        String[] strArr3 = this.OooOo0o;
        strArr3[0] = str;
        return Oooo0O0(strArr3, strArr, strArr2);
    }

    public boolean Oooo000(String str, String[] strArr) {
        return Oooo0(str, OooOo, strArr);
    }

    public boolean Oooo00O(String[] strArr) {
        return Oooo0O0(strArr, OooOo, null);
    }

    public boolean Oooo00o(String str) {
        for (int size = this.OooO0Oo.size() - 1; size >= 0; size--) {
            String OooOoO2 = this.OooO0Oo.get(size).OooOoO();
            if (OooOoO2.equals(str)) {
                return true;
            }
            if (!y80.OooO0OO(OooOoO2, OooOoo0)) {
                return false;
            }
        }
        z80.OooO00o("Should not be reachable");
        throw null;
    }

    public final boolean Oooo0O0(String[] strArr, String[] strArr2, String[] strArr3) {
        int size = this.OooO0Oo.size() - 1;
        if (size > 100) {
            size = 100;
        }
        while (size >= 0) {
            String OooOoO2 = this.OooO0Oo.get(size).OooOoO();
            if (y80.OooO0OO(OooOoO2, strArr)) {
                return true;
            }
            if (y80.OooO0OO(OooOoO2, strArr2)) {
                return false;
            }
            if (strArr3 != null && y80.OooO0OO(OooOoO2, strArr3)) {
                return false;
            }
            size--;
        }
        z80.OooO00o("Should not be reachable");
        throw null;
    }

    public boolean Oooo0OO(String str) {
        return Oooo0(str, OooOoOO, null);
    }

    public void Oooo0o(i90 i90Var) {
        OoooO(i90Var);
        this.OooO0Oo.add(i90Var);
    }

    public i90 Oooo0o0(w90.OooOO0O oooOO0O) {
        if (oooOO0O.OooOoO0()) {
            i90 Oooo = Oooo(oooOO0O);
            this.OooO0Oo.add(Oooo);
            this.OooO0O0.OooOo0(z90.OooO0Oo);
            y90 y90Var = this.OooO0O0;
            w90.OooOO0 oooOO0 = this.OooOOoo;
            oooOO0.OooOO0o();
            oooOO0.OooOoOO(Oooo.o0Oo0oo());
            y90Var.OooOO0O(oooOO0);
            return Oooo;
        }
        v90 OooOO0O = v90.OooOO0O(oooOO0O.OooOoO(), this.OooO0oo);
        String str = this.OooO0o0;
        t90 t90Var = this.OooO0oo;
        c90 c90Var = oooOO0O.OooOO0;
        t90Var.OooO00o(c90Var);
        i90 i90Var = new i90(OooOO0O, str, c90Var);
        Oooo0o(i90Var);
        return i90Var;
    }

    public void Oooo0oO(w90.OooO0O0 oooO0O0) {
        m90 m90Var;
        String o0Oo0oo = OooO00o().o0Oo0oo();
        if (o0Oo0oo.equals("script") || o0Oo0oo.equals("style")) {
            m90Var = new f90(oooO0O0.OooOOOo());
        } else {
            m90Var = new n90(oooO0O0.OooOOOo());
        }
        OooO00o().o000oOoO(m90Var);
    }

    public void Oooo0oo(w90.OooO0OO oooO0OO) {
        OoooO(new e90(oooO0OO.OooOOOO()));
    }

    public final void OoooO(m90 m90Var) {
        k90 k90Var;
        if (this.OooO0Oo.size() == 0) {
            this.OooO0OO.o000oOoO(m90Var);
        } else if (OoooOOo()) {
            OoooO0(m90Var);
        } else {
            OooO00o().o000oOoO(m90Var);
        }
        if (m90Var instanceof i90) {
            i90 i90Var = (i90) m90Var;
            if (i90Var.o0OOO0o().OooO0o0() && (k90Var = this.OooOOOO) != null) {
                k90Var.oo0o0Oo(i90Var);
            }
        }
    }

    public void OoooO0(m90 m90Var) {
        i90 i90Var;
        i90 OooOoO02 = OooOoO0("table");
        boolean z = false;
        if (OooOoO02 == null) {
            i90Var = this.OooO0Oo.get(0);
        } else if (OooOoO02.Oooo00O() != null) {
            i90Var = OooOoO02.Oooo00O();
            z = true;
        } else {
            i90Var = OooO(OooOoO02);
        }
        if (z) {
            z80.OooOO0(OooOoO02);
            OooOoO02.OoooOoO(m90Var);
            return;
        }
        i90Var.o000oOoO(m90Var);
    }

    public k90 OoooO00(w90.OooOO0O oooOO0O, boolean z) {
        k90 k90Var = new k90(v90.OooOO0O(oooOO0O.OooOoO(), this.OooO0oo), this.OooO0o0, oooOO0O.OooOO0);
        o0OOO0o(k90Var);
        OoooO(k90Var);
        if (z) {
            this.OooO0Oo.add(k90Var);
        }
        return k90Var;
    }

    public void OoooO0O() {
        this.OooOOo0.add(null);
    }

    public void OoooOO0(i90 i90Var, i90 i90Var2) {
        int lastIndexOf = this.OooO0Oo.lastIndexOf(i90Var);
        z80.OooO0Oo(lastIndexOf != -1);
        this.OooO0Oo.add(lastIndexOf + 1, i90Var2);
    }

    public final boolean OoooOOO(ArrayList<i90> arrayList, i90 i90Var) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == i90Var) {
                return true;
            }
        }
        return false;
    }

    public boolean OoooOOo() {
        return this.OooOo0;
    }

    public boolean OoooOo0() {
        return this.OooOo0O;
    }

    public boolean OoooOoO(i90 i90Var) {
        return OoooOOO(this.OooOOo0, i90Var);
    }

    public final boolean OoooOoo(i90 i90Var, i90 i90Var2) {
        return i90Var.OooOoO().equals(i90Var2.OooOoO()) && i90Var.OooOO0().equals(i90Var2.OooOO0());
    }

    public boolean Ooooo00(i90 i90Var) {
        return y80.OooO0OO(i90Var.OooOoO(), OooOooO);
    }

    public i90 Ooooo0o() {
        if (this.OooOOo0.size() <= 0) {
            return null;
        }
        ArrayList<i90> arrayList = this.OooOOo0;
        return arrayList.get(arrayList.size() - 1);
    }

    public void OooooO0() {
        this.OooOO0o = this.OooOO0O;
    }

    public void OooooOO(i90 i90Var) {
        if (!this.OooOOO0) {
            String OooO0o = i90Var.OooO0o("href");
            if (OooO0o.length() != 0) {
                this.OooO0o0 = OooO0o;
                this.OooOOO0 = true;
                this.OooO0OO.Oooo0oO(OooO0o);
            }
        }
    }

    public void OooooOo() {
        this.OooOOo = new ArrayList();
    }

    public q90 Oooooo() {
        return this.OooOO0o;
    }

    public boolean Oooooo0(i90 i90Var) {
        return OoooOOO(this.OooO0Oo, i90Var);
    }

    public i90 OoooooO() {
        return this.OooO0Oo.remove(this.OooO0Oo.size() - 1);
    }

    public void Ooooooo(String str) {
        for (int size = this.OooO0Oo.size() - 1; size >= 0 && !this.OooO0Oo.get(size).OooOoO().equals(str); size--) {
            this.OooO0Oo.remove(size);
        }
    }

    public i90 o000oOoO(String str) {
        i90 i90Var = new i90(v90.OooOO0O(str, this.OooO0oo), this.OooO0o0);
        Oooo0o(i90Var);
        return i90Var;
    }

    public boolean o00O0O(w90 w90Var, q90 q90Var) {
        this.OooO0o = w90Var;
        return q90Var.OooOO0O(w90Var, this);
    }

    public void o00Oo0(i90 i90Var) {
        this.OooO0Oo.add(i90Var);
    }

    public void o00Ooo(i90 i90Var) {
        int size = this.OooOOo0.size() - 1;
        int i = 0;
        while (true) {
            if (size >= 0) {
                i90 i90Var2 = this.OooOOo0.get(size);
                if (i90Var2 == null) {
                    break;
                }
                if (OoooOoo(i90Var, i90Var2)) {
                    i++;
                }
                if (i == 3) {
                    this.OooOOo0.remove(size);
                    break;
                }
                size--;
            } else {
                break;
            }
        }
        this.OooOOo0.add(i90Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void o00o0O() {
        /*
            r7 = this;
            com.google.android.exoplayer2.util.i90 r0 = r7.Ooooo0o()
            if (r0 == 0) goto L56
            boolean r1 = r7.Oooooo0(r0)
            if (r1 == 0) goto Ld
            goto L56
        Ld:
            java.util.ArrayList<com.google.android.exoplayer2.util.i90> r1 = r7.OooOOo0
            int r1 = r1.size()
            r2 = 1
            int r1 = r1 - r2
            r3 = r1
        L16:
            r4 = 0
            if (r3 != 0) goto L1a
            goto L2d
        L1a:
            java.util.ArrayList<com.google.android.exoplayer2.util.i90> r0 = r7.OooOOo0
            int r3 = r3 + (-1)
            java.lang.Object r0 = r0.get(r3)
            com.google.android.exoplayer2.util.i90 r0 = (com.google.android.exoplayer2.util.i90) r0
            if (r0 == 0) goto L2c
            boolean r5 = r7.Oooooo0(r0)
            if (r5 == 0) goto L16
        L2c:
            r2 = 0
        L2d:
            if (r2 != 0) goto L39
            java.util.ArrayList<com.google.android.exoplayer2.util.i90> r0 = r7.OooOOo0
            int r3 = r3 + 1
            java.lang.Object r0 = r0.get(r3)
            com.google.android.exoplayer2.util.i90 r0 = (com.google.android.exoplayer2.util.i90) r0
        L39:
            com.google.android.exoplayer2.util.z80.OooOO0(r0)
            java.lang.String r2 = r0.OooOoO()
            com.google.android.exoplayer2.util.i90 r2 = r7.o000oOoO(r2)
            com.google.android.exoplayer2.util.c90 r5 = r2.OooOO0()
            com.google.android.exoplayer2.util.c90 r6 = r0.OooOO0()
            r5.OooO(r6)
            java.util.ArrayList<com.google.android.exoplayer2.util.i90> r5 = r7.OooOOo0
            r5.set(r3, r2)
            if (r3 != r1) goto L2c
        L56:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.p90.o00o0O():void");
    }

    public void o00oO0O(i90 i90Var, i90 i90Var2) {
        o0ooOO0(this.OooOOo0, i90Var, i90Var2);
    }

    public i90 o00oO0o() {
        int size = this.OooOOo0.size();
        if (size > 0) {
            return this.OooOOo0.remove(size - 1);
        }
        return null;
    }

    public void o00ooo(i90 i90Var) {
        for (int size = this.OooOOo0.size() - 1; size >= 0; size--) {
            if (this.OooOOo0.get(size) == i90Var) {
                this.OooOOo0.remove(size);
                return;
            }
        }
    }

    public void o0O0O00(q90 q90Var) {
        this.OooOO0O = q90Var;
    }

    public void o0OO00O(i90 i90Var) {
        this.OooOOO = i90Var;
    }

    public void o0OOO0o(k90 k90Var) {
        this.OooOOOO = k90Var;
    }

    public void o0Oo0oo(boolean z) {
        this.OooOo0 = z;
    }

    public void o0OoOo0(String str) {
        for (int size = this.OooO0Oo.size() - 1; size >= 0; size--) {
            this.OooO0Oo.remove(size);
            if (this.OooO0Oo.get(size).OooOoO().equals(str)) {
                return;
            }
        }
    }

    public final void o0ooOO0(ArrayList<i90> arrayList, i90 i90Var, i90 i90Var2) {
        int lastIndexOf = arrayList.lastIndexOf(i90Var);
        z80.OooO0Oo(lastIndexOf != -1);
        arrayList.set(lastIndexOf, i90Var2);
    }

    public void o0ooOOo(i90 i90Var, i90 i90Var2) {
        o0ooOO0(this.OooO0Oo, i90Var, i90Var2);
    }

    public void o0ooOoO() {
        boolean z = false;
        for (int size = this.OooO0Oo.size() - 1; size >= 0; size--) {
            i90 i90Var = this.OooO0Oo.get(size);
            if (size == 0) {
                i90Var = this.OooOOOo;
                z = true;
            }
            String OooOoO2 = i90Var.OooOoO();
            if ("select".equals(OooOoO2)) {
                o0O0O00(q90.OooOOoo);
                return;
            } else if ("td".equals(OooOoO2) || ("th".equals(OooOoO2) && !z)) {
                o0O0O00(q90.OooOOo);
                return;
            } else if ("tr".equals(OooOoO2)) {
                o0O0O00(q90.OooOOo0);
                return;
            } else if ("tbody".equals(OooOoO2) || "thead".equals(OooOoO2) || "tfoot".equals(OooOoO2)) {
                o0O0O00(q90.OooOOOo);
                return;
            } else if ("caption".equals(OooOoO2)) {
                o0O0O00(q90.OooOOO);
                return;
            } else if ("colgroup".equals(OooOoO2)) {
                o0O0O00(q90.OooOOOO);
                return;
            } else if ("table".equals(OooOoO2)) {
                o0O0O00(q90.OooOO0o);
                return;
            } else if (TtmlNode.TAG_HEAD.equals(OooOoO2)) {
                o0O0O00(q90.OooOO0);
                return;
            } else if ("body".equals(OooOoO2)) {
                o0O0O00(q90.OooOO0);
                return;
            } else if ("frameset".equals(OooOoO2)) {
                o0O0O00(q90.OooOo0O);
                return;
            } else if ("html".equals(OooOoO2)) {
                o0O0O00(q90.OooO0o);
                return;
            } else if (z) {
                o0O0O00(q90.OooOO0);
                return;
            }
        }
    }

    public boolean oo000o(i90 i90Var) {
        for (int size = this.OooO0Oo.size() - 1; size >= 0; size--) {
            if (this.OooO0Oo.get(size) == i90Var) {
                this.OooO0Oo.remove(size);
                return true;
            }
        }
        return false;
    }

    public q90 oo0o0Oo() {
        return this.OooOO0O;
    }

    public void ooOO(String... strArr) {
        for (int size = this.OooO0Oo.size() - 1; size >= 0; size--) {
            this.OooO0Oo.remove(size);
            if (y80.OooO0OO(this.OooO0Oo.get(size).OooOoO(), strArr)) {
                return;
            }
        }
    }

    public String toString() {
        return "TreeBuilder{currentToken=" + this.OooO0o + ", state=" + this.OooOO0O + ", currentElement=" + OooO00o() + '}';
    }
}
