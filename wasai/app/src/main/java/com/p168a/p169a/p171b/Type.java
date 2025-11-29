package com.p168a.p169a.p171b;

/* renamed from: com.a.a.b.h */
/* loaded from: classes.dex */
public class Type {

    /* renamed from: a */
    public static final Type f7439a = new Type(0, null, 1443168256, 1);

    /* renamed from: b */
    public static final Type f7440b = new Type(1, null, 1509950721, 1);

    /* renamed from: c */
    public static final Type f7441c = new Type(2, null, 1124075009, 1);

    /* renamed from: d */
    public static final Type f7442d = new Type(3, null, 1107297537, 1);

    /* renamed from: e */
    public static final Type f7443e = new Type(4, null, 1392510721, 1);

    /* renamed from: f */
    public static final Type f7444f = new Type(5, null, 1224736769, 1);

    /* renamed from: g */
    public static final Type f7445g = new Type(6, null, 1174536705, 1);

    /* renamed from: h */
    public static final Type f7446h = new Type(7, null, 1241579778, 1);

    /* renamed from: i */
    public static final Type f7447i = new Type(8, null, 1141048066, 1);

    /* renamed from: j */
    protected final int f7448j;

    /* renamed from: k */
    private final char[] f7449k;

    /* renamed from: l */
    private final int f7450l;

    /* renamed from: m */
    private final int f7451m;

    private Type(int i, char[] cArr, int i2, int i3) {
        this.f7448j = i;
        this.f7449k = cArr;
        this.f7450l = i2;
        this.f7451m = i3;
    }

    /* renamed from: a */
    public static Type m17352a(String str) {
        return m17351a(str.toCharArray(), 0);
    }

    /* renamed from: b */
    public static int m17349b(String str) {
        int i;
        int i2 = 1;
        int i3 = 1;
        int i4 = 1;
        while (true) {
            i = i3 + 1;
            char charAt = str.charAt(i3);
            if (charAt == ')') {
                break;
            } else if (charAt == 'L') {
                while (true) {
                    i3 = i + 1;
                    if (str.charAt(i) == ';') {
                        break;
                    }
                    i = i3;
                }
                i4++;
            } else if (charAt == 'D' || charAt == 'J') {
                i4 += 2;
                i3 = i;
            } else {
                i4++;
                i3 = i;
            }
        }
        char charAt2 = str.charAt(i);
        int i5 = i4 << 2;
        if (charAt2 == 'V') {
            i2 = 0;
        } else if (charAt2 == 'D' || charAt2 == 'J') {
            i2 = 2;
        }
        return i5 | i2;
    }

    /* renamed from: a */
    private static Type m17351a(char[] cArr, int i) {
        switch (cArr[i]) {
            case 'B':
                return f7442d;
            case 'C':
                return f7441c;
            case 'D':
                return f7447i;
            case 'F':
                return f7445g;
            case 'I':
                return f7444f;
            case 'J':
                return f7446h;
            case 'S':
                return f7443e;
            case 'V':
                return f7439a;
            case 'Z':
                return f7440b;
            case '[':
                int i2 = 1;
                while (true) {
                    int i3 = i + i2;
                    if (cArr[i3] == '[') {
                        i2++;
                    } else {
                        if (cArr[i3] == 'L') {
                            while (true) {
                                i2++;
                                if (cArr[i + i2] != ';') {
                                }
                            }
                        }
                        return new Type(9, cArr, i, i2 + 1);
                    }
                }
            default:
                int i4 = 1;
                while (cArr[i + i4] != ';') {
                    i4++;
                }
                return new Type(10, cArr, i + 1, i4 - 1);
        }
    }

    /* renamed from: a */
    public String m17353a() {
        return new String(this.f7449k, this.f7450l, this.f7451m);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public String m17350b() {
        return new String(this.f7449k, this.f7450l, this.f7451m);
    }
}
