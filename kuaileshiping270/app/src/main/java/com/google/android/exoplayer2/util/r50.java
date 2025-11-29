package com.google.android.exoplayer2.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;

/* loaded from: classes5.dex */
public final class r50 {
    public final String[] OooO00o;

    /* loaded from: classes5.dex */
    public static final class OooO00o {
        public final List<String> OooO00o = new ArrayList(20);

        public OooO00o OooO00o(String str, String str2) {
            r50.OooO00o(str);
            r50.OooO0O0(str2, str);
            OooO0OO(str, str2);
            return this;
        }

        public OooO00o OooO0O0(String str) {
            int indexOf = str.indexOf(":", 1);
            if (indexOf != -1) {
                OooO0OO(str.substring(0, indexOf), str.substring(indexOf + 1));
                return this;
            } else if (str.startsWith(":")) {
                OooO0OO("", str.substring(1));
                return this;
            } else {
                OooO0OO("", str);
                return this;
            }
        }

        public OooO00o OooO0OO(String str, String str2) {
            this.OooO00o.add(str);
            this.OooO00o.add(str2.trim());
            return this;
        }

        public r50 OooO0Oo() {
            return new r50(this);
        }

        public OooO00o OooO0o(String str) {
            int i = 0;
            while (i < this.OooO00o.size()) {
                if (str.equalsIgnoreCase(this.OooO00o.get(i))) {
                    this.OooO00o.remove(i);
                    this.OooO00o.remove(i);
                    i -= 2;
                }
                i += 2;
            }
            return this;
        }

        @Nullable
        public String OooO0o0(String str) {
            for (int size = this.OooO00o.size() - 2; size >= 0; size -= 2) {
                if (str.equalsIgnoreCase(this.OooO00o.get(size))) {
                    return this.OooO00o.get(size + 1);
                }
            }
            return null;
        }

        public OooO00o OooO0oO(String str, String str2) {
            r50.OooO00o(str);
            r50.OooO0O0(str2, str);
            OooO0o(str);
            OooO0OO(str, str2);
            return this;
        }
    }

    public r50(OooO00o oooO00o) {
        List<String> list = oooO00o.OooO00o;
        this.OooO00o = (String[]) list.toArray(new String[list.size()]);
    }

    public static void OooO00o(String str) {
        if (str == null) {
            throw new NullPointerException("name == null");
        } else if (!str.isEmpty()) {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char charAt = str.charAt(i);
                if (charAt <= ' ' || charAt >= 127) {
                    throw new IllegalArgumentException(j60.OooOOOo("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i), str));
                }
            }
        } else {
            throw new IllegalArgumentException("name is empty");
        }
    }

    public static void OooO0O0(String str, String str2) {
        if (str != null) {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char charAt = str.charAt(i);
                if ((charAt <= 31 && charAt != '\t') || charAt >= 127) {
                    throw new IllegalArgumentException(j60.OooOOOo("Unexpected char %#04x at %d in %s value: %s", Integer.valueOf(charAt), Integer.valueOf(i), str2, str));
                }
            }
            return;
        }
        throw new NullPointerException("value for name " + str2 + " == null");
    }

    @Nullable
    public static String OooO0Oo(String[] strArr, String str) {
        for (int length = strArr.length - 2; length >= 0; length -= 2) {
            if (str.equalsIgnoreCase(strArr[length])) {
                return strArr[length + 1];
            }
        }
        return null;
    }

    public static r50 OooO0oO(String... strArr) {
        if (strArr == null) {
            throw new NullPointerException("namesAndValues == null");
        } else if (strArr.length % 2 == 0) {
            String[] strArr2 = (String[]) strArr.clone();
            for (int i = 0; i < strArr2.length; i++) {
                if (strArr2[i] != null) {
                    strArr2[i] = strArr2[i].trim();
                } else {
                    throw new IllegalArgumentException("Headers cannot be null");
                }
            }
            for (int i2 = 0; i2 < strArr2.length; i2 += 2) {
                String str = strArr2[i2];
                String str2 = strArr2[i2 + 1];
                OooO00o(str);
                OooO0O0(str2, str);
            }
            return new r50(strArr2);
        } else {
            throw new IllegalArgumentException("Expected alternating header names and values");
        }
    }

    public String OooO(int i) {
        return this.OooO00o[(i * 2) + 1];
    }

    @Nullable
    public String OooO0OO(String str) {
        return OooO0Oo(this.OooO00o, str);
    }

    public OooO00o OooO0o() {
        OooO00o oooO00o = new OooO00o();
        Collections.addAll(oooO00o.OooO00o, this.OooO00o);
        return oooO00o;
    }

    public String OooO0o0(int i) {
        return this.OooO00o[i * 2];
    }

    public int OooO0oo() {
        return this.OooO00o.length / 2;
    }

    public List<String> OooOO0(String str) {
        int OooO0oo = OooO0oo();
        ArrayList arrayList = null;
        for (int i = 0; i < OooO0oo; i++) {
            if (str.equalsIgnoreCase(OooO0o0(i))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(OooO(i));
            }
        }
        if (arrayList != null) {
            return Collections.unmodifiableList(arrayList);
        }
        return Collections.emptyList();
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof r50) && Arrays.equals(((r50) obj).OooO00o, this.OooO00o);
    }

    public int hashCode() {
        return Arrays.hashCode(this.OooO00o);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int OooO0oo = OooO0oo();
        for (int i = 0; i < OooO0oo; i++) {
            sb.append(OooO0o0(i));
            sb.append(": ");
            sb.append(OooO(i));
            sb.append("\n");
        }
        return sb.toString();
    }

    public r50(String[] strArr) {
        this.OooO00o = strArr;
    }
}
