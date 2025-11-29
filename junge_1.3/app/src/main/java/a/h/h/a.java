package a.h.h;

import a.h.h.d;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.Locale;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: d  reason: collision with root package name */
    public static final c f862d;

    /* renamed from: e  reason: collision with root package name */
    public static final String f863e = Character.toString(8206);

    /* renamed from: f  reason: collision with root package name */
    public static final String f864f = Character.toString(8207);

    /* renamed from: g  reason: collision with root package name */
    public static final a f865g;
    public static final a h;

    /* renamed from: a  reason: collision with root package name */
    public final boolean f866a;

    /* renamed from: b  reason: collision with root package name */
    public final int f867b;

    /* renamed from: c  reason: collision with root package name */
    public final c f868c;

    /* renamed from: a.h.h.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0014a {

        /* renamed from: e  reason: collision with root package name */
        public static final byte[] f869e = new byte[1792];

        /* renamed from: a  reason: collision with root package name */
        public final CharSequence f870a;

        /* renamed from: b  reason: collision with root package name */
        public final int f871b;

        /* renamed from: c  reason: collision with root package name */
        public int f872c;

        /* renamed from: d  reason: collision with root package name */
        public char f873d;

        static {
            for (int i = 0; i < 1792; i++) {
                f869e[i] = Character.getDirectionality(i);
            }
        }

        public C0014a(CharSequence charSequence, boolean z) {
            this.f870a = charSequence;
            this.f871b = charSequence.length();
        }

        public byte a() {
            char charAt = this.f870a.charAt(this.f872c - 1);
            this.f873d = charAt;
            if (Character.isLowSurrogate(charAt)) {
                int codePointBefore = Character.codePointBefore(this.f870a, this.f872c);
                this.f872c -= Character.charCount(codePointBefore);
                return Character.getDirectionality(codePointBefore);
            }
            this.f872c--;
            char c2 = this.f873d;
            return c2 < 1792 ? f869e[c2] : Character.getDirectionality(c2);
        }
    }

    static {
        c cVar = d.f880c;
        f862d = cVar;
        f865g = new a(false, 2, cVar);
        h = new a(true, 2, cVar);
    }

    public a(boolean z, int i, c cVar) {
        this.f866a = z;
        this.f867b = i;
        this.f868c = cVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0070, code lost:
        if (r3 != 0) goto L_0x0073;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0073, code lost:
        if (r4 == 0) goto L_0x0077;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0079, code lost:
        if (r0.f872c <= 0) goto L_0x0091;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007f, code lost:
        switch(r0.a()) {
            case 14: goto L_0x008a;
            case 15: goto L_0x008a;
            case 16: goto L_0x0086;
            case 17: goto L_0x0086;
            case 18: goto L_0x0083;
            default: goto L_0x0082;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0083, code lost:
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0086, code lost:
        if (r3 != r5) goto L_0x008e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0088, code lost:
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008a, code lost:
        if (r3 != r5) goto L_0x008e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x008e, code lost:
        r5 = r5 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0091, code lost:
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:?, code lost:
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:?, code lost:
        return 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int a(java.lang.CharSequence r9) {
        /*
            a.h.h.a$a r0 = new a.h.h.a$a
            r1 = 0
            r0.<init>(r9, r1)
            r0.f872c = r1
            r9 = -1
            r2 = 1
            r3 = 0
            r4 = 0
            r5 = 0
        L_0x000d:
            int r6 = r0.f872c
            int r7 = r0.f871b
            if (r6 >= r7) goto L_0x0070
            if (r3 != 0) goto L_0x0070
            java.lang.CharSequence r7 = r0.f870a
            char r6 = r7.charAt(r6)
            r0.f873d = r6
            boolean r6 = java.lang.Character.isHighSurrogate(r6)
            if (r6 == 0) goto L_0x0039
            java.lang.CharSequence r6 = r0.f870a
            int r7 = r0.f872c
            int r6 = java.lang.Character.codePointAt(r6, r7)
            int r7 = r0.f872c
            int r8 = java.lang.Character.charCount(r6)
            int r8 = r8 + r7
            r0.f872c = r8
            byte r6 = java.lang.Character.getDirectionality(r6)
            goto L_0x004d
        L_0x0039:
            int r6 = r0.f872c
            int r6 = r6 + r2
            r0.f872c = r6
            char r6 = r0.f873d
            r7 = 1792(0x700, float:2.511E-42)
            if (r6 >= r7) goto L_0x0049
            byte[] r7 = a.h.h.a.C0014a.f869e
            r6 = r7[r6]
            goto L_0x004d
        L_0x0049:
            byte r6 = java.lang.Character.getDirectionality(r6)
        L_0x004d:
            if (r6 == 0) goto L_0x006b
            if (r6 == r2) goto L_0x0068
            r7 = 2
            if (r6 == r7) goto L_0x0068
            r7 = 9
            if (r6 == r7) goto L_0x000d
            switch(r6) {
                case 14: goto L_0x0064;
                case 15: goto L_0x0064;
                case 16: goto L_0x0060;
                case 17: goto L_0x0060;
                case 18: goto L_0x005c;
                default: goto L_0x005b;
            }
        L_0x005b:
            goto L_0x006e
        L_0x005c:
            int r5 = r5 + (-1)
            r4 = 0
            goto L_0x000d
        L_0x0060:
            int r5 = r5 + 1
            r4 = 1
            goto L_0x000d
        L_0x0064:
            int r5 = r5 + 1
            r4 = -1
            goto L_0x000d
        L_0x0068:
            if (r5 != 0) goto L_0x006e
            goto L_0x0088
        L_0x006b:
            if (r5 != 0) goto L_0x006e
            goto L_0x008c
        L_0x006e:
            r3 = r5
            goto L_0x000d
        L_0x0070:
            if (r3 != 0) goto L_0x0073
            goto L_0x0091
        L_0x0073:
            if (r4 == 0) goto L_0x0077
            r1 = r4
            goto L_0x0091
        L_0x0077:
            int r4 = r0.f872c
            if (r4 <= 0) goto L_0x0091
            byte r4 = r0.a()
            switch(r4) {
                case 14: goto L_0x008a;
                case 15: goto L_0x008a;
                case 16: goto L_0x0086;
                case 17: goto L_0x0086;
                case 18: goto L_0x0083;
                default: goto L_0x0082;
            }
        L_0x0082:
            goto L_0x0077
        L_0x0083:
            int r5 = r5 + 1
            goto L_0x0077
        L_0x0086:
            if (r3 != r5) goto L_0x008e
        L_0x0088:
            r1 = 1
            goto L_0x0091
        L_0x008a:
            if (r3 != r5) goto L_0x008e
        L_0x008c:
            r1 = -1
            goto L_0x0091
        L_0x008e:
            int r5 = r5 + (-1)
            goto L_0x0077
        L_0x0091:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: a.h.h.a.a(java.lang.CharSequence):int");
    }

    public static int b(CharSequence charSequence) {
        C0014a aVar = new C0014a(charSequence, false);
        aVar.f872c = aVar.f871b;
        int i = 0;
        int i2 = 0;
        while (aVar.f872c > 0) {
            byte a2 = aVar.a();
            if (a2 != 0) {
                if (a2 == 1 || a2 == 2) {
                    if (i == 0) {
                        return 1;
                    }
                    if (i2 == 0) {
                        i2 = i;
                    }
                } else if (a2 != 9) {
                    switch (a2) {
                        case 14:
                        case 15:
                            if (i2 == i) {
                                return -1;
                            }
                            i--;
                            break;
                        case 16:
                        case 17:
                            if (i2 == i) {
                                return 1;
                            }
                            i--;
                            break;
                        case 18:
                            i++;
                            break;
                        default:
                            if (i2 != 0) {
                                break;
                            } else {
                                i2 = i;
                                break;
                            }
                    }
                } else {
                    continue;
                }
            } else if (i == 0) {
                return -1;
            } else {
                if (i2 == 0) {
                    i2 = i;
                }
            }
        }
        return 0;
    }

    public static a c() {
        Locale locale = Locale.getDefault();
        Locale locale2 = e.f885a;
        boolean z = true;
        if (TextUtils.getLayoutDirectionFromLocale(locale) != 1) {
            z = false;
        }
        c cVar = f862d;
        if (cVar == f862d) {
            return z ? h : f865g;
        }
        return new a(z, 2, cVar);
    }

    public CharSequence d(CharSequence charSequence, c cVar, boolean z) {
        if (charSequence == null) {
            return null;
        }
        boolean b2 = ((d.c) cVar).b(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String str = "";
        if (((this.f867b & 2) != 0) && z) {
            boolean b3 = ((d.c) (b2 ? d.f879b : d.f878a)).b(charSequence, 0, charSequence.length());
            spannableStringBuilder.append((CharSequence) ((this.f866a || (!b3 && a(charSequence) != 1)) ? (!this.f866a || (b3 && a(charSequence) != -1)) ? str : f864f : f863e));
        }
        if (b2 != this.f866a) {
            spannableStringBuilder.append(b2 ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z) {
            boolean b4 = ((d.c) (b2 ? d.f879b : d.f878a)).b(charSequence, 0, charSequence.length());
            if (!this.f866a && (b4 || b(charSequence) == 1)) {
                str = f863e;
            } else if (this.f866a && (!b4 || b(charSequence) == -1)) {
                str = f864f;
            }
            spannableStringBuilder.append((CharSequence) str);
        }
        return spannableStringBuilder;
    }
}
