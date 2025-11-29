package tencent.p396m0;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.Locale;
import tencent.p396m0.TextDirectionHeuristicsCompat;

/* renamed from: tencent.m0.a */
/* loaded from: classes.dex */
public final class BidiFormatter {

    /* renamed from: d */
    public static final TextDirectionHeuristicCompat f13609d;

    /* renamed from: e */
    public static final String f13610e = Character.toString(8206);

    /* renamed from: f */
    public static final String f13611f = Character.toString(8207);

    /* renamed from: g */
    public static final BidiFormatter f13612g;

    /* renamed from: h */
    public static final BidiFormatter f13613h;

    /* renamed from: a */
    public final boolean f13614a;

    /* renamed from: b */
    public final int f13615b;

    /* renamed from: c */
    public final TextDirectionHeuristicCompat f13616c;

    /* compiled from: BidiFormatter.java */
    /* renamed from: tencent.m0.a$a */
    /* loaded from: classes.dex */
    public static class C3206a {

        /* renamed from: e */
        public static final byte[] f13617e = new byte[1792];

        /* renamed from: a */
        public final CharSequence f13618a;

        /* renamed from: b */
        public final int f13619b;

        /* renamed from: c */
        public int f13620c;

        /* renamed from: d */
        public char f13621d;

        static {
            for (int i = 0; i < 1792; i++) {
                f13617e[i] = Character.getDirectionality(i);
            }
        }

        public C3206a(CharSequence charSequence, boolean z) {
            this.f13618a = charSequence;
            this.f13619b = charSequence.length();
        }

        /* renamed from: a */
        public byte m7082a() {
            char charAt = this.f13618a.charAt(this.f13620c - 1);
            this.f13621d = charAt;
            if (Character.isLowSurrogate(charAt)) {
                int codePointBefore = Character.codePointBefore(this.f13618a, this.f13620c);
                this.f13620c -= Character.charCount(codePointBefore);
                return Character.getDirectionality(codePointBefore);
            }
            this.f13620c--;
            char c = this.f13621d;
            return c < 1792 ? f13617e[c] : Character.getDirectionality(c);
        }
    }

    static {
        TextDirectionHeuristicCompat cVar = TextDirectionHeuristicsCompat.f13628c;
        f13609d = cVar;
        f13612g = new BidiFormatter(false, 2, cVar);
        f13613h = new BidiFormatter(true, 2, cVar);
    }

    public BidiFormatter(boolean z, int i, TextDirectionHeuristicCompat cVar) {
        this.f13614a = z;
        this.f13615b = i;
        this.f13616c = cVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0070, code lost:
        if (r3 != 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0073, code lost:
        if (r4 == 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0079, code lost:
        if (r0.f13620c <= 0) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007f, code lost:
        switch(r0.m7082a()) {
            case 14: goto L61;
            case 15: goto L61;
            case 16: goto L60;
            case 17: goto L60;
            case 18: goto L59;
            default: goto L65;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0083, code lost:
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0086, code lost:
        if (r3 != r5) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008a, code lost:
        if (r3 != r5) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x008e, code lost:
        r5 = r5 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0091, code lost:
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:?, code lost:
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:?, code lost:
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:?, code lost:
        return 0;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m7086a(java.lang.CharSequence r9) {
        /*
            tencent.m0.a$a r0 = new tencent.m0.a$a
            r1 = 0
            r0.<init>(r9, r1)
            r0.f13620c = r1
            r9 = -1
            r2 = 1
            r3 = r1
            r4 = r3
            r5 = r4
        Ld:
            int r6 = r0.f13620c
            int r7 = r0.f13619b
            if (r6 >= r7) goto L70
            if (r3 != 0) goto L70
            java.lang.CharSequence r7 = r0.f13618a
            char r6 = r7.charAt(r6)
            r0.f13621d = r6
            boolean r6 = java.lang.Character.isHighSurrogate(r6)
            if (r6 == 0) goto L39
            java.lang.CharSequence r6 = r0.f13618a
            int r7 = r0.f13620c
            int r6 = java.lang.Character.codePointAt(r6, r7)
            int r7 = r0.f13620c
            int r8 = java.lang.Character.charCount(r6)
            int r8 = r8 + r7
            r0.f13620c = r8
            byte r6 = java.lang.Character.getDirectionality(r6)
            goto L4d
        L39:
            int r6 = r0.f13620c
            int r6 = r6 + r2
            r0.f13620c = r6
            char r6 = r0.f13621d
            r7 = 1792(0x700, float:2.511E-42)
            if (r6 >= r7) goto L49
            byte[] r7 = tencent.p396m0.BidiFormatter.C3206a.f13617e
            r6 = r7[r6]
            goto L4d
        L49:
            byte r6 = java.lang.Character.getDirectionality(r6)
        L4d:
            if (r6 == 0) goto L6b
            if (r6 == r2) goto L68
            r7 = 2
            if (r6 == r7) goto L68
            r7 = 9
            if (r6 == r7) goto Ld
            switch(r6) {
                case 14: goto L64;
                case 15: goto L64;
                case 16: goto L60;
                case 17: goto L60;
                case 18: goto L5c;
                default: goto L5b;
            }
        L5b:
            goto L6e
        L5c:
            int r5 = r5 + (-1)
            r4 = r1
            goto Ld
        L60:
            int r5 = r5 + 1
            r4 = r2
            goto Ld
        L64:
            int r5 = r5 + 1
            r4 = r9
            goto Ld
        L68:
            if (r5 != 0) goto L6e
            goto L88
        L6b:
            if (r5 != 0) goto L6e
            goto L8c
        L6e:
            r3 = r5
            goto Ld
        L70:
            if (r3 != 0) goto L73
            goto L91
        L73:
            if (r4 == 0) goto L77
            r1 = r4
            goto L91
        L77:
            int r4 = r0.f13620c
            if (r4 <= 0) goto L91
            byte r4 = r0.m7082a()
            switch(r4) {
                case 14: goto L8a;
                case 15: goto L8a;
                case 16: goto L86;
                case 17: goto L86;
                case 18: goto L83;
                default: goto L82;
            }
        L82:
            goto L77
        L83:
            int r5 = r5 + 1
            goto L77
        L86:
            if (r3 != r5) goto L8e
        L88:
            r1 = r2
            goto L91
        L8a:
            if (r3 != r5) goto L8e
        L8c:
            r1 = r9
            goto L91
        L8e:
            int r5 = r5 + (-1)
            goto L77
        L91:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p396m0.BidiFormatter.m7086a(java.lang.CharSequence):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0041, code lost:
        return 1;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m7085b(java.lang.CharSequence r6) {
        /*
            tencent.m0.a$a r0 = new tencent.m0.a$a
            r1 = 0
            r0.<init>(r6, r1)
            int r6 = r0.f13619b
            r0.f13620c = r6
            r6 = r1
        Lb:
            r2 = r6
        Lc:
            int r3 = r0.f13620c
            r4 = 1
            if (r3 <= 0) goto L41
            byte r3 = r0.m7082a()
            if (r3 == 0) goto L39
            if (r3 == r4) goto L32
            r5 = 2
            if (r3 == r5) goto L32
            r5 = 9
            if (r3 == r5) goto Lc
            switch(r3) {
                case 14: goto L2c;
                case 15: goto L2c;
                case 16: goto L29;
                case 17: goto L29;
                case 18: goto L26;
                default: goto L23;
            }
        L23:
            if (r6 != 0) goto Lc
            goto L3f
        L26:
            int r2 = r2 + 1
            goto Lc
        L29:
            if (r6 != r2) goto L2f
            goto L34
        L2c:
            if (r6 != r2) goto L2f
            goto L3b
        L2f:
            int r2 = r2 + (-1)
            goto Lc
        L32:
            if (r2 != 0) goto L36
        L34:
            r1 = r4
            goto L41
        L36:
            if (r6 != 0) goto Lc
            goto L3f
        L39:
            if (r2 != 0) goto L3d
        L3b:
            r1 = -1
            goto L41
        L3d:
            if (r6 != 0) goto Lc
        L3f:
            r6 = r2
            goto Lb
        L41:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p396m0.BidiFormatter.m7085b(java.lang.CharSequence):int");
    }

    /* renamed from: c */
    public static BidiFormatter m7084c() {
        Locale locale = Locale.getDefault();
        Locale locale2 = TextUtilsCompat.f13633a;
        boolean z = true;
        if (TextUtils.getLayoutDirectionFromLocale(locale) != 1) {
            z = false;
        }
        TextDirectionHeuristicCompat cVar = f13609d;
        if (cVar == f13609d) {
            return z ? f13613h : f13612g;
        }
        return new BidiFormatter(z, 2, cVar);
    }

    /* renamed from: d */
    public CharSequence m7083d(CharSequence charSequence, TextDirectionHeuristicCompat cVar, boolean z) {
        String str;
        if (charSequence == null) {
            return null;
        }
        boolean b = ((TextDirectionHeuristicsCompat.AbstractC3210c) cVar).m7079b(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String str2 = "";
        if (((this.f13615b & 2) != 0) && z) {
            boolean b2 = ((TextDirectionHeuristicsCompat.AbstractC3210c) (b ? TextDirectionHeuristicsCompat.f13627b : TextDirectionHeuristicsCompat.f13626a)).m7079b(charSequence, 0, charSequence.length());
            if (this.f13614a || (!b2 && m7086a(charSequence) != 1)) {
                str = (!this.f13614a || (b2 && m7086a(charSequence) != -1)) ? str2 : f13611f;
            } else {
                str = f13610e;
            }
            spannableStringBuilder.append((CharSequence) str);
        }
        if (b != this.f13614a) {
            spannableStringBuilder.append(b ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z) {
            boolean b3 = ((TextDirectionHeuristicsCompat.AbstractC3210c) (b ? TextDirectionHeuristicsCompat.f13627b : TextDirectionHeuristicsCompat.f13626a)).m7079b(charSequence, 0, charSequence.length());
            if (!this.f13614a && (b3 || m7085b(charSequence) == 1)) {
                str2 = f13610e;
            } else if (this.f13614a && (!b3 || m7085b(charSequence) == -1)) {
                str2 = f13611f;
            }
            spannableStringBuilder.append((CharSequence) str2);
        }
        return spannableStringBuilder;
    }
}
