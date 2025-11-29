package com.google.android.exoplayer2.util;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.Arrays;
import java.util.Locale;

/* loaded from: classes6.dex */
public final class o90 {
    public final char[] OooO00o;
    public final Reader OooO0O0;
    public int OooO0OO;
    public int OooO0Oo;
    public int OooO0o;
    public int OooO0o0;
    public int OooO0oO;
    public final String[] OooO0oo;

    public o90(Reader reader, int i) {
        this.OooO0oo = new String[512];
        z80.OooOO0(reader);
        z80.OooO0Oo(reader.markSupported());
        this.OooO0O0 = reader;
        this.OooO00o = new char[i > 32768 ? 32768 : i];
        OooO0O0();
    }

    public static String OooO0OO(char[] cArr, String[] strArr, int i, int i2) {
        if (i2 > 12) {
            return new String(cArr, i, i2);
        }
        int i3 = i;
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            i3++;
            i4 = (i4 * 31) + cArr[i3];
        }
        int length = (strArr.length - 1) & i4;
        String str = strArr[length];
        if (str == null) {
            String str2 = new String(cArr, i, i2);
            strArr[length] = str2;
            return str2;
        } else if (Oooo000(cArr, i, i2, str)) {
            return str;
        } else {
            String str3 = new String(cArr, i, i2);
            strArr[length] = str3;
            return str3;
        }
    }

    public static boolean Oooo000(char[] cArr, int i, int i2, String str) {
        if (i2 != str.length()) {
            return false;
        }
        int i3 = 0;
        while (true) {
            i2--;
            if (i2 == 0) {
                return true;
            }
            i++;
            i3++;
            if (cArr[i] != str.charAt(i3)) {
                return false;
            }
        }
    }

    public String OooO() {
        char c;
        OooO0O0();
        int i = this.OooO0o0;
        while (true) {
            int i2 = this.OooO0o0;
            if (i2 >= this.OooO0OO || (((c = this.OooO00o[i2]) < 'A' || c > 'Z') && ((c < 'a' || c > 'z') && !Character.isLetter(c)))) {
                break;
            }
            this.OooO0o0++;
        }
        while (!OooOOo()) {
            char[] cArr = this.OooO00o;
            int i3 = this.OooO0o0;
            char c2 = cArr[i3];
            if (c2 < '0' || c2 > '9') {
                break;
            }
            this.OooO0o0 = i3 + 1;
        }
        return OooO0OO(this.OooO00o, this.OooO0oo, i, this.OooO0o0 - i);
    }

    public void OooO00o() {
        this.OooO0o0++;
    }

    public final void OooO0O0() {
        int i = this.OooO0o0;
        if (i >= this.OooO0Oo) {
            try {
                this.OooO0o += i;
                this.OooO0O0.skip(i);
                this.OooO0O0.mark(32768);
                this.OooO0OO = this.OooO0O0.read(this.OooO00o);
                this.OooO0O0.reset();
                this.OooO0o0 = 0;
                this.OooO0oO = 0;
                int i2 = 24576;
                if (this.OooO0OO <= 24576) {
                    i2 = this.OooO0OO;
                }
                this.OooO0Oo = i2;
            } catch (IOException e) {
                throw new w80(e);
            }
        }
    }

    public char OooO0Oo() {
        OooO0O0();
        char c = OooOOo() ? (char) 65535 : this.OooO00o[this.OooO0o0];
        this.OooO0o0++;
        return c;
    }

    public String OooO0o() {
        char c;
        OooO0O0();
        int i = this.OooO0o0;
        while (true) {
            int i2 = this.OooO0o0;
            if (i2 >= this.OooO0OO || (c = this.OooO00o[i2]) < '0' || c > '9') {
                break;
            }
            this.OooO0o0 = i2 + 1;
        }
        return OooO0OO(this.OooO00o, this.OooO0oo, i, this.OooO0o0 - i);
    }

    public String OooO0o0() {
        char c;
        OooO0O0();
        int i = this.OooO0o0;
        int i2 = this.OooO0OO;
        char[] cArr = this.OooO00o;
        while (true) {
            int i3 = this.OooO0o0;
            if (i3 >= i2 || (c = cArr[i3]) == '&' || c == '<' || c == 0) {
                break;
            }
            this.OooO0o0 = i3 + 1;
        }
        int i4 = this.OooO0o0;
        return i4 > i ? OooO0OO(this.OooO00o, this.OooO0oo, i, i4 - i) : "";
    }

    public String OooO0oO() {
        char c;
        OooO0O0();
        int i = this.OooO0o0;
        while (true) {
            int i2 = this.OooO0o0;
            if (i2 >= this.OooO0OO || (((c = this.OooO00o[i2]) < '0' || c > '9') && ((c < 'A' || c > 'F') && (c < 'a' || c > 'f')))) {
                break;
            }
            this.OooO0o0++;
        }
        return OooO0OO(this.OooO00o, this.OooO0oo, i, this.OooO0o0 - i);
    }

    public String OooO0oo() {
        char c;
        OooO0O0();
        int i = this.OooO0o0;
        while (true) {
            int i2 = this.OooO0o0;
            if (i2 >= this.OooO0OO || (((c = this.OooO00o[i2]) < 'A' || c > 'Z') && ((c < 'a' || c > 'z') && !Character.isLetter(c)))) {
                break;
            }
            this.OooO0o0++;
        }
        return OooO0OO(this.OooO00o, this.OooO0oo, i, this.OooO0o0 - i);
    }

    public String OooOO0() {
        char c;
        OooO0O0();
        int i = this.OooO0o0;
        int i2 = this.OooO0OO;
        char[] cArr = this.OooO00o;
        while (true) {
            int i3 = this.OooO0o0;
            if (i3 >= i2 || (c = cArr[i3]) == '\t' || c == '\n' || c == '\r' || c == '\f' || c == ' ' || c == '/' || c == '>' || c == 0) {
                break;
            }
            this.OooO0o0 = i3 + 1;
        }
        int i4 = this.OooO0o0;
        return i4 > i ? OooO0OO(this.OooO00o, this.OooO0oo, i, i4 - i) : "";
    }

    public String OooOO0O(char c) {
        int OooOoo = OooOoo(c);
        if (OooOoo == -1) {
            return OooOOOO();
        }
        String OooO0OO = OooO0OO(this.OooO00o, this.OooO0oo, this.OooO0o0, OooOoo);
        this.OooO0o0 += OooOoo;
        return OooO0OO;
    }

    public String OooOO0o(String str) {
        int OooOooO = OooOooO(str);
        if (OooOooO == -1) {
            return OooOOOO();
        }
        String OooO0OO = OooO0OO(this.OooO00o, this.OooO0oo, this.OooO0o0, OooOooO);
        this.OooO0o0 += OooOooO;
        return OooO0OO;
    }

    public String OooOOO(char... cArr) {
        OooO0O0();
        int i = this.OooO0o0;
        int i2 = this.OooO0OO;
        char[] cArr2 = this.OooO00o;
        while (true) {
            int i3 = this.OooO0o0;
            if (i3 >= i2 || Arrays.binarySearch(cArr, cArr2[i3]) >= 0) {
                break;
            }
            this.OooO0o0++;
        }
        int i4 = this.OooO0o0;
        return i4 > i ? OooO0OO(this.OooO00o, this.OooO0oo, i, i4 - i) : "";
    }

    public String OooOOO0(char... cArr) {
        OooO0O0();
        int i = this.OooO0o0;
        int i2 = this.OooO0OO;
        char[] cArr2 = this.OooO00o;
        loop0: while (this.OooO0o0 < i2) {
            for (char c : cArr) {
                if (cArr2[this.OooO0o0] == c) {
                    break loop0;
                }
            }
            this.OooO0o0++;
        }
        int i3 = this.OooO0o0;
        return i3 > i ? OooO0OO(this.OooO00o, this.OooO0oo, i, i3 - i) : "";
    }

    public String OooOOOO() {
        OooO0O0();
        char[] cArr = this.OooO00o;
        String[] strArr = this.OooO0oo;
        int i = this.OooO0o0;
        String OooO0OO = OooO0OO(cArr, strArr, i, this.OooO0OO - i);
        this.OooO0o0 = this.OooO0OO;
        return OooO0OO;
    }

    public boolean OooOOOo(String str) {
        return OooOooO(str.toLowerCase(Locale.ENGLISH)) > -1 || OooOooO(str.toUpperCase(Locale.ENGLISH)) > -1;
    }

    public boolean OooOOo() {
        return this.OooO0o0 >= this.OooO0OO;
    }

    public char OooOOo0() {
        OooO0O0();
        if (OooOOo()) {
            return (char) 65535;
        }
        return this.OooO00o[this.OooO0o0];
    }

    public void OooOOoo() {
        this.OooO0oO = this.OooO0o0;
    }

    public boolean OooOo(char... cArr) {
        if (OooOOo()) {
            return false;
        }
        OooO0O0();
        char c = this.OooO00o[this.OooO0o0];
        for (char c2 : cArr) {
            if (c2 == c) {
                return true;
            }
        }
        return false;
    }

    public boolean OooOo0(String str) {
        if (!OooOoOO(str)) {
            return false;
        }
        this.OooO0o0 += str.length();
        return true;
    }

    public boolean OooOo00(String str) {
        OooO0O0();
        if (!OooOo0o(str)) {
            return false;
        }
        this.OooO0o0 += str.length();
        return true;
    }

    public boolean OooOo0O(char c) {
        return !OooOOo() && this.OooO00o[this.OooO0o0] == c;
    }

    public boolean OooOo0o(String str) {
        OooO0O0();
        int length = str.length();
        if (length > this.OooO0OO - this.OooO0o0) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            if (str.charAt(i) != this.OooO00o[this.OooO0o0 + i]) {
                return false;
            }
        }
        return true;
    }

    public boolean OooOoO() {
        char c;
        return !OooOOo() && (c = this.OooO00o[this.OooO0o0]) >= '0' && c <= '9';
    }

    public boolean OooOoO0(char[] cArr) {
        OooO0O0();
        return !OooOOo() && Arrays.binarySearch(cArr, this.OooO00o[this.OooO0o0]) >= 0;
    }

    public boolean OooOoOO(String str) {
        OooO0O0();
        int length = str.length();
        if (length > this.OooO0OO - this.OooO0o0) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            if (Character.toUpperCase(str.charAt(i)) != Character.toUpperCase(this.OooO00o[this.OooO0o0 + i])) {
                return false;
            }
        }
        return true;
    }

    public int OooOoo(char c) {
        OooO0O0();
        for (int i = this.OooO0o0; i < this.OooO0OO; i++) {
            if (c == this.OooO00o[i]) {
                return i - this.OooO0o0;
            }
        }
        return -1;
    }

    public boolean OooOoo0() {
        if (OooOOo()) {
            return false;
        }
        char c = this.OooO00o[this.OooO0o0];
        return (c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z') || Character.isLetter(c);
    }

    public int OooOooO(CharSequence charSequence) {
        OooO0O0();
        char charAt = charSequence.charAt(0);
        int i = this.OooO0o0;
        while (i < this.OooO0OO) {
            if (charAt != this.OooO00o[i]) {
                do {
                    i++;
                    if (i >= this.OooO0OO) {
                        break;
                    }
                } while (charAt != this.OooO00o[i]);
            }
            int i2 = i + 1;
            int length = (charSequence.length() + i2) - 1;
            int i3 = this.OooO0OO;
            if (i < i3 && length <= i3) {
                int i4 = i2;
                for (int i5 = 1; i4 < length && charSequence.charAt(i5) == this.OooO00o[i4]; i5++) {
                    i4++;
                }
                if (i4 == length) {
                    return i - this.OooO0o0;
                }
            }
            i = i2;
        }
        return -1;
    }

    public int OooOooo() {
        return this.OooO0o + this.OooO0o0;
    }

    public void Oooo00O() {
        this.OooO0o0 = this.OooO0oO;
    }

    public void Oooo00o() {
        this.OooO0o0--;
    }

    public String toString() {
        char[] cArr = this.OooO00o;
        int i = this.OooO0o0;
        return new String(cArr, i, this.OooO0OO - i);
    }

    public o90(Reader reader) {
        this(reader, 32768);
    }

    public o90(String str) {
        this(new StringReader(str), str.length());
    }
}
