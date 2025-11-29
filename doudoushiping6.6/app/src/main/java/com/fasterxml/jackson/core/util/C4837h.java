package com.fasterxml.jackson.core.util;

import com.fasterxml.jackson.core.p168io.C4819f;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: com.fasterxml.jackson.core.util.h */
/* loaded from: classes4.dex */
public final class C4837h {

    /* renamed from: a */
    static final char[] f14476a = new char[0];

    /* renamed from: b */
    static final int f14477b = 1000;

    /* renamed from: c */
    static final int f14478c = 262144;

    /* renamed from: d */
    private final C4830a f14479d;

    /* renamed from: e */
    private char[] f14480e;

    /* renamed from: f */
    private int f14481f;

    /* renamed from: g */
    private int f14482g;

    /* renamed from: h */
    private ArrayList<char[]> f14483h;

    /* renamed from: i */
    private boolean f14484i;

    /* renamed from: j */
    private int f14485j;

    /* renamed from: k */
    private char[] f14486k;

    /* renamed from: l */
    private int f14487l;

    /* renamed from: m */
    private String f14488m;

    /* renamed from: n */
    private char[] f14489n;

    public C4837h(C4830a aVar) {
        this.f14479d = aVar;
    }

    /* renamed from: a */
    public void m53930a() {
        if (this.f14479d == null) {
            m53922b();
        } else if (this.f14486k != null) {
            m53922b();
            char[] cArr = this.f14486k;
            this.f14486k = null;
            this.f14479d.m54031a(2, cArr);
        }
    }

    /* renamed from: b */
    public void m53922b() {
        this.f14481f = -1;
        this.f14487l = 0;
        this.f14482g = 0;
        this.f14480e = null;
        this.f14488m = null;
        this.f14489n = null;
        if (this.f14484i) {
            m53895r();
        }
    }

    /* renamed from: a */
    public void m53929a(char c) {
        this.f14481f = -1;
        this.f14482g = 0;
        this.f14488m = null;
        this.f14489n = null;
        if (this.f14484i) {
            m53895r();
        } else if (this.f14486k == null) {
            this.f14486k = m53912d(1);
        }
        this.f14486k[0] = c;
        this.f14485j = 1;
        this.f14487l = 1;
    }

    /* renamed from: a */
    public void m53923a(char[] cArr, int i, int i2) {
        this.f14488m = null;
        this.f14489n = null;
        this.f14480e = cArr;
        this.f14481f = i;
        this.f14482g = i2;
        if (this.f14484i) {
            m53895r();
        }
    }

    /* renamed from: b */
    public void m53917b(char[] cArr, int i, int i2) {
        this.f14480e = null;
        this.f14481f = -1;
        this.f14482g = 0;
        this.f14488m = null;
        this.f14489n = null;
        if (this.f14484i) {
            m53895r();
        } else if (this.f14486k == null) {
            this.f14486k = m53912d(i2);
        }
        this.f14485j = 0;
        this.f14487l = 0;
        m53914c(cArr, i, i2);
    }

    /* renamed from: a */
    public void m53925a(String str, int i, int i2) {
        this.f14480e = null;
        this.f14481f = -1;
        this.f14482g = 0;
        this.f14488m = null;
        this.f14489n = null;
        if (this.f14484i) {
            m53895r();
        } else if (this.f14486k == null) {
            this.f14486k = m53912d(i2);
        }
        this.f14485j = 0;
        this.f14487l = 0;
        m53919b(str, i, i2);
    }

    /* renamed from: a */
    public void m53926a(String str) {
        this.f14480e = null;
        this.f14481f = -1;
        this.f14482g = 0;
        this.f14488m = str;
        this.f14489n = null;
        if (this.f14484i) {
            m53895r();
        }
        this.f14487l = 0;
    }

    /* renamed from: c */
    public char[] m53916c() {
        return this.f14486k;
    }

    /* renamed from: d */
    private char[] m53912d(int i) {
        C4830a aVar = this.f14479d;
        if (aVar != null) {
            return aVar.m54029b(2, i);
        }
        return new char[Math.max(i, 1000)];
    }

    /* renamed from: r */
    private void m53895r() {
        this.f14484i = false;
        this.f14483h.clear();
        this.f14485j = 0;
        this.f14487l = 0;
    }

    /* renamed from: d */
    public int m53913d() {
        if (this.f14481f >= 0) {
            return this.f14482g;
        }
        char[] cArr = this.f14489n;
        if (cArr != null) {
            return cArr.length;
        }
        String str = this.f14488m;
        if (str != null) {
            return str.length();
        }
        return this.f14485j + this.f14487l;
    }

    /* renamed from: e */
    public int m53911e() {
        int i = this.f14481f;
        if (i >= 0) {
            return i;
        }
        return 0;
    }

    /* renamed from: f */
    public boolean m53909f() {
        return this.f14481f >= 0 || this.f14489n != null || this.f14488m == null;
    }

    /* renamed from: g */
    public char[] m53907g() {
        if (this.f14481f >= 0) {
            return this.f14480e;
        }
        char[] cArr = this.f14489n;
        if (cArr != null) {
            return cArr;
        }
        String str = this.f14488m;
        if (str != null) {
            char[] charArray = str.toCharArray();
            this.f14489n = charArray;
            return charArray;
        } else if (this.f14484i) {
            return m53904i();
        } else {
            char[] cArr2 = this.f14486k;
            return cArr2 == null ? f14476a : cArr2;
        }
    }

    /* renamed from: h */
    public String m53905h() {
        if (this.f14488m == null) {
            char[] cArr = this.f14489n;
            if (cArr != null) {
                this.f14488m = new String(cArr);
            } else {
                int i = this.f14481f;
                String str = "";
                if (i >= 0) {
                    int i2 = this.f14482g;
                    if (i2 < 1) {
                        this.f14488m = str;
                        return str;
                    }
                    this.f14488m = new String(this.f14480e, i, i2);
                } else {
                    int i3 = this.f14485j;
                    int i4 = this.f14487l;
                    if (i3 == 0) {
                        if (i4 != 0) {
                            str = new String(this.f14486k, 0, i4);
                        }
                        this.f14488m = str;
                    } else {
                        StringBuilder sb = new StringBuilder(i3 + i4);
                        ArrayList<char[]> arrayList = this.f14483h;
                        if (arrayList != null) {
                            int size = arrayList.size();
                            for (int i5 = 0; i5 < size; i5++) {
                                char[] cArr2 = this.f14483h.get(i5);
                                sb.append(cArr2, 0, cArr2.length);
                            }
                        }
                        sb.append(this.f14486k, 0, this.f14487l);
                        this.f14488m = sb.toString();
                    }
                }
            }
        }
        return this.f14488m;
    }

    /* renamed from: i */
    public char[] m53904i() {
        char[] cArr = this.f14489n;
        if (cArr != null) {
            return cArr;
        }
        char[] s = m53894s();
        this.f14489n = s;
        return s;
    }

    /* renamed from: j */
    public BigDecimal m53903j() throws NumberFormatException {
        char[] cArr;
        char[] cArr2;
        char[] cArr3 = this.f14489n;
        if (cArr3 != null) {
            return C4819f.m54077a(cArr3);
        }
        int i = this.f14481f;
        if (i >= 0 && (cArr2 = this.f14480e) != null) {
            return C4819f.m54071c(cArr2, i, this.f14482g);
        }
        if (this.f14485j != 0 || (cArr = this.f14486k) == null) {
            return C4819f.m54077a(m53904i());
        }
        return C4819f.m54071c(cArr, 0, this.f14487l);
    }

    /* renamed from: k */
    public double m53902k() throws NumberFormatException {
        return C4819f.m54072c(m53905h());
    }

    /* renamed from: a */
    public int m53924a(boolean z) {
        char[] cArr;
        int i = this.f14481f;
        if (i < 0 || (cArr = this.f14480e) == null) {
            if (z) {
                return -C4819f.m54076a(this.f14486k, 1, this.f14487l - 1);
            }
            return C4819f.m54076a(this.f14486k, 0, this.f14487l);
        } else if (z) {
            return -C4819f.m54076a(cArr, i + 1, this.f14482g - 1);
        } else {
            return C4819f.m54076a(cArr, i, this.f14482g);
        }
    }

    /* renamed from: b */
    public long m53918b(boolean z) {
        char[] cArr;
        int i = this.f14481f;
        if (i < 0 || (cArr = this.f14480e) == null) {
            if (z) {
                return -C4819f.m54073b(this.f14486k, 1, this.f14487l - 1);
            }
            return C4819f.m54073b(this.f14486k, 0, this.f14487l);
        } else if (z) {
            return -C4819f.m54073b(cArr, i + 1, this.f14482g - 1);
        } else {
            return C4819f.m54073b(cArr, i, this.f14482g);
        }
    }

    /* renamed from: a */
    public int m53927a(Writer writer) throws IOException {
        int i;
        char[] cArr = this.f14489n;
        if (cArr != null) {
            writer.write(cArr);
            return this.f14489n.length;
        }
        String str = this.f14488m;
        if (str != null) {
            writer.write(str);
            return this.f14488m.length();
        }
        int i2 = this.f14481f;
        if (i2 >= 0) {
            int i3 = this.f14482g;
            if (i3 > 0) {
                writer.write(this.f14480e, i2, i3);
            }
            return i3;
        }
        ArrayList<char[]> arrayList = this.f14483h;
        if (arrayList != null) {
            int size = arrayList.size();
            i = 0;
            for (int i4 = 0; i4 < size; i4++) {
                char[] cArr2 = this.f14483h.get(i4);
                int length = cArr2.length;
                writer.write(cArr2, 0, length);
                i += length;
            }
        } else {
            i = 0;
        }
        int i5 = this.f14487l;
        if (i5 <= 0) {
            return i;
        }
        writer.write(this.f14486k, 0, i5);
        return i + i5;
    }

    /* renamed from: l */
    public void m53901l() {
        if (this.f14481f >= 0) {
            m53910e(16);
        }
    }

    /* renamed from: b */
    public void m53921b(char c) {
        if (this.f14481f >= 0) {
            m53910e(16);
        }
        this.f14488m = null;
        this.f14489n = null;
        char[] cArr = this.f14486k;
        if (this.f14487l >= cArr.length) {
            m53908f(1);
            cArr = this.f14486k;
        }
        int i = this.f14487l;
        this.f14487l = i + 1;
        cArr[i] = c;
    }

    /* renamed from: c */
    public void m53914c(char[] cArr, int i, int i2) {
        if (this.f14481f >= 0) {
            m53910e(i2);
        }
        this.f14488m = null;
        this.f14489n = null;
        char[] cArr2 = this.f14486k;
        int length = cArr2.length;
        int i3 = this.f14487l;
        int i4 = length - i3;
        if (i4 >= i2) {
            System.arraycopy(cArr, i, cArr2, i3, i2);
            this.f14487l += i2;
            return;
        }
        if (i4 > 0) {
            System.arraycopy(cArr, i, cArr2, i3, i4);
            i += i4;
            i2 -= i4;
        }
        do {
            m53908f(i2);
            int min = Math.min(this.f14486k.length, i2);
            System.arraycopy(cArr, i, this.f14486k, 0, min);
            this.f14487l += min;
            i += min;
            i2 -= min;
        } while (i2 > 0);
    }

    /* renamed from: b */
    public void m53919b(String str, int i, int i2) {
        if (this.f14481f >= 0) {
            m53910e(i2);
        }
        this.f14488m = null;
        this.f14489n = null;
        char[] cArr = this.f14486k;
        int length = cArr.length;
        int i3 = this.f14487l;
        int i4 = length - i3;
        if (i4 >= i2) {
            str.getChars(i, i + i2, cArr, i3);
            this.f14487l += i2;
            return;
        }
        if (i4 > 0) {
            int i5 = i + i4;
            str.getChars(i, i5, cArr, i3);
            i2 -= i4;
            i = i5;
        }
        while (true) {
            m53908f(i2);
            int min = Math.min(this.f14486k.length, i2);
            int i6 = i + min;
            str.getChars(i, i6, this.f14486k, 0);
            this.f14487l += min;
            i2 -= min;
            if (i2 > 0) {
                i = i6;
            } else {
                return;
            }
        }
    }

    /* renamed from: m */
    public char[] m53900m() {
        if (this.f14481f >= 0) {
            m53910e(1);
        } else {
            char[] cArr = this.f14486k;
            if (cArr == null) {
                this.f14486k = m53912d(0);
            } else if (this.f14487l >= cArr.length) {
                m53908f(1);
            }
        }
        return this.f14486k;
    }

    /* renamed from: n */
    public char[] m53899n() {
        this.f14481f = -1;
        this.f14487l = 0;
        this.f14482g = 0;
        this.f14480e = null;
        this.f14488m = null;
        this.f14489n = null;
        if (this.f14484i) {
            m53895r();
        }
        char[] cArr = this.f14486k;
        if (cArr != null) {
            return cArr;
        }
        char[] d = m53912d(0);
        this.f14486k = d;
        return d;
    }

    /* renamed from: o */
    public int m53898o() {
        return this.f14487l;
    }

    /* renamed from: a */
    public void m53928a(int i) {
        this.f14487l = i;
    }

    /* renamed from: b */
    public String m53920b(int i) {
        this.f14487l = i;
        if (this.f14485j > 0) {
            return m53905h();
        }
        int i2 = this.f14487l;
        String str = i2 == 0 ? "" : new String(this.f14486k, 0, i2);
        this.f14488m = str;
        return str;
    }

    /* renamed from: p */
    public char[] m53897p() {
        if (this.f14483h == null) {
            this.f14483h = new ArrayList<>();
        }
        this.f14484i = true;
        this.f14483h.add(this.f14486k);
        int length = this.f14486k.length;
        this.f14485j += length;
        this.f14487l = 0;
        int i = length + (length >> 1);
        if (i < 1000) {
            i = 1000;
        } else if (i > 262144) {
            i = 262144;
        }
        char[] g = m53906g(i);
        this.f14486k = g;
        return g;
    }

    /* renamed from: q */
    public char[] m53896q() {
        char[] cArr = this.f14486k;
        int length = cArr.length;
        int i = (length >> 1) + length;
        if (i > 262144) {
            i = (length >> 2) + length;
        }
        char[] copyOf = Arrays.copyOf(cArr, i);
        this.f14486k = copyOf;
        return copyOf;
    }

    /* renamed from: c */
    public char[] m53915c(int i) {
        char[] cArr = this.f14486k;
        if (cArr.length >= i) {
            return cArr;
        }
        char[] copyOf = Arrays.copyOf(cArr, i);
        this.f14486k = copyOf;
        return copyOf;
    }

    public String toString() {
        return m53905h();
    }

    /* renamed from: e */
    private void m53910e(int i) {
        int i2 = this.f14482g;
        this.f14482g = 0;
        char[] cArr = this.f14480e;
        this.f14480e = null;
        int i3 = this.f14481f;
        this.f14481f = -1;
        int i4 = i + i2;
        char[] cArr2 = this.f14486k;
        if (cArr2 == null || i4 > cArr2.length) {
            this.f14486k = m53912d(i4);
        }
        if (i2 > 0) {
            System.arraycopy(cArr, i3, this.f14486k, 0, i2);
        }
        this.f14485j = 0;
        this.f14487l = i2;
    }

    /* renamed from: f */
    private void m53908f(int i) {
        if (this.f14483h == null) {
            this.f14483h = new ArrayList<>();
        }
        char[] cArr = this.f14486k;
        this.f14484i = true;
        this.f14483h.add(cArr);
        this.f14485j += cArr.length;
        this.f14487l = 0;
        int length = cArr.length;
        int i2 = length + (length >> 1);
        if (i2 < 1000) {
            i2 = 1000;
        } else if (i2 > 262144) {
            i2 = 262144;
        }
        this.f14486k = m53906g(i2);
    }

    /* renamed from: s */
    private char[] m53894s() {
        int i;
        String str = this.f14488m;
        if (str != null) {
            return str.toCharArray();
        }
        int i2 = this.f14481f;
        if (i2 >= 0) {
            int i3 = this.f14482g;
            if (i3 < 1) {
                return f14476a;
            }
            if (i2 == 0) {
                return Arrays.copyOf(this.f14480e, i3);
            }
            return Arrays.copyOfRange(this.f14480e, i2, i3 + i2);
        }
        int d = m53913d();
        if (d < 1) {
            return f14476a;
        }
        char[] g = m53906g(d);
        ArrayList<char[]> arrayList = this.f14483h;
        if (arrayList != null) {
            int size = arrayList.size();
            i = 0;
            for (int i4 = 0; i4 < size; i4++) {
                char[] cArr = this.f14483h.get(i4);
                int length = cArr.length;
                System.arraycopy(cArr, 0, g, i, length);
                i += length;
            }
        } else {
            i = 0;
        }
        System.arraycopy(this.f14486k, 0, g, i, this.f14487l);
        return g;
    }

    /* renamed from: g */
    private char[] m53906g(int i) {
        return new char[i];
    }
}
