package androidx.core.text;

import android.text.SpannableStringBuilder;
import java.util.Locale;

/* loaded from: classes.dex */
public final class BidiFormatter {

    /* renamed from: a */
    public static final TextDirectionHeuristicCompat f3450a = TextDirectionHeuristicsCompat.f3488c;

    /* renamed from: b */
    public static final String f3451b = Character.toString(8206);

    /* renamed from: c */
    public static final String f3452c = Character.toString(8207);

    /* renamed from: d */
    public static final BidiFormatter f3453d = new BidiFormatter(false, 2, f3450a);

    /* renamed from: e */
    public static final BidiFormatter f3454e = new BidiFormatter(true, 2, f3450a);

    /* renamed from: f */
    public final boolean f3455f;

    /* renamed from: g */
    public final int f3456g;

    /* renamed from: h */
    public final TextDirectionHeuristicCompat f3457h;

    /* loaded from: classes.dex */
    public static final class Builder {

        /* renamed from: a */
        public boolean f3458a;

        /* renamed from: b */
        public int f3459b;

        /* renamed from: c */
        public TextDirectionHeuristicCompat f3460c;

        public Builder() {
            m39827b(BidiFormatter.m39834a(Locale.getDefault()));
        }

        /* renamed from: a */
        public static BidiFormatter m39828a(boolean z) {
            return z ? BidiFormatter.f3454e : BidiFormatter.f3453d;
        }

        /* renamed from: b */
        public final void m39827b(boolean z) {
            this.f3458a = z;
            this.f3460c = BidiFormatter.f3450a;
            this.f3459b = 2;
        }

        /* renamed from: a */
        public BidiFormatter m39829a() {
            if (this.f3459b == 2 && this.f3460c == BidiFormatter.f3450a) {
                return m39828a(this.f3458a);
            }
            return new BidiFormatter(this.f3458a, this.f3459b, this.f3460c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class DirectionalityEstimator {

        /* renamed from: a */
        public static final byte[] f3461a = new byte[1792];

        /* renamed from: b */
        public final CharSequence f3462b;

        /* renamed from: c */
        public final boolean f3463c;

        /* renamed from: d */
        public final int f3464d;

        /* renamed from: e */
        public int f3465e;

        /* renamed from: f */
        public char f3466f;

        static {
            for (int i = 0; i < 1792; i++) {
                f3461a[i] = Character.getDirectionality(i);
            }
        }

        public DirectionalityEstimator(CharSequence charSequence, boolean z) {
            this.f3462b = charSequence;
            this.f3463c = z;
            this.f3464d = charSequence.length();
        }

        /* renamed from: a */
        public static byte m39825a(char c) {
            return c < 1792 ? f3461a[c] : Character.getDirectionality(c);
        }

        /* renamed from: b */
        public byte m39824b() {
            this.f3466f = this.f3462b.charAt(this.f3465e);
            if (Character.isHighSurrogate(this.f3466f)) {
                int codePointAt = Character.codePointAt(this.f3462b, this.f3465e);
                this.f3465e += Character.charCount(codePointAt);
                return Character.getDirectionality(codePointAt);
            }
            this.f3465e++;
            byte a = m39825a(this.f3466f);
            if (!this.f3463c) {
                return a;
            }
            char c = this.f3466f;
            if (c == '<') {
                return m39818h();
            }
            return c == '&' ? m39820f() : a;
        }

        /* renamed from: c */
        public int m39823c() {
            this.f3465e = 0;
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (this.f3465e < this.f3464d && i == 0) {
                byte b = m39824b();
                if (b != 0) {
                    if (b == 1 || b == 2) {
                        if (i3 == 0) {
                            return 1;
                        }
                    } else if (b != 9) {
                        switch (b) {
                            case 14:
                            case 15:
                                i3++;
                                i2 = -1;
                                break;
                            case 16:
                            case 17:
                                i3++;
                                i2 = 1;
                                break;
                            case 18:
                                i3--;
                                i2 = 0;
                                break;
                        }
                    }
                } else if (i3 == 0) {
                    return -1;
                }
                i = i3;
            }
            if (i == 0) {
                return 0;
            }
            if (i2 != 0) {
                return i2;
            }
            while (this.f3465e > 0) {
                switch (m39826a()) {
                    case 14:
                    case 15:
                        if (i == i3) {
                            return -1;
                        }
                        break;
                    case 16:
                    case 17:
                        if (i == i3) {
                            return 1;
                        }
                        break;
                    case 18:
                        i3++;
                        continue;
                }
                i3--;
            }
            return 0;
        }

        /* renamed from: d */
        public int m39822d() {
            this.f3465e = this.f3464d;
            int i = 0;
            int i2 = 0;
            while (this.f3465e > 0) {
                byte a = m39826a();
                if (a != 0) {
                    if (a == 1 || a == 2) {
                        if (i2 == 0) {
                            return 1;
                        }
                        if (i == 0) {
                            i = i2;
                        }
                    } else if (a != 9) {
                        switch (a) {
                            case 14:
                            case 15:
                                if (i == i2) {
                                    return -1;
                                }
                                i2--;
                                break;
                            case 16:
                            case 17:
                                if (i == i2) {
                                    return 1;
                                }
                                i2--;
                                break;
                            case 18:
                                i2++;
                                break;
                            default:
                                if (i != 0) {
                                    break;
                                } else {
                                    i = i2;
                                    break;
                                }
                        }
                    } else {
                        continue;
                    }
                } else if (i2 == 0) {
                    return -1;
                } else {
                    if (i == 0) {
                        i = i2;
                    }
                }
            }
            return 0;
        }

        /* renamed from: e */
        public final byte m39821e() {
            char c;
            int i = this.f3465e;
            do {
                int i2 = this.f3465e;
                if (i2 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f3462b;
                int i3 = i2 - 1;
                this.f3465e = i3;
                this.f3466f = charSequence.charAt(i3);
                c = this.f3466f;
                if (c == '&') {
                    return (byte) 12;
                }
            } while (c != ';');
            this.f3465e = i;
            this.f3466f = ';';
            return (byte) 13;
        }

        /* renamed from: f */
        public final byte m39820f() {
            char charAt;
            do {
                int i = this.f3465e;
                if (i >= this.f3464d) {
                    return (byte) 12;
                }
                CharSequence charSequence = this.f3462b;
                this.f3465e = i + 1;
                charAt = charSequence.charAt(i);
                this.f3466f = charAt;
            } while (charAt != ';');
            return (byte) 12;
        }

        /* renamed from: g */
        public final byte m39819g() {
            char charAt;
            int i = this.f3465e;
            while (true) {
                int i2 = this.f3465e;
                if (i2 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f3462b;
                int i3 = i2 - 1;
                this.f3465e = i3;
                this.f3466f = charSequence.charAt(i3);
                char c = this.f3466f;
                if (c == '<') {
                    return (byte) 12;
                }
                if (c == '>') {
                    break;
                } else if (c == '\"' || c == '\'') {
                    char c2 = this.f3466f;
                    do {
                        int i4 = this.f3465e;
                        if (i4 > 0) {
                            CharSequence charSequence2 = this.f3462b;
                            int i5 = i4 - 1;
                            this.f3465e = i5;
                            charAt = charSequence2.charAt(i5);
                            this.f3466f = charAt;
                        }
                    } while (charAt != c2);
                }
            }
            this.f3465e = i;
            this.f3466f = '>';
            return (byte) 13;
        }

        /* renamed from: h */
        public final byte m39818h() {
            char charAt;
            int i = this.f3465e;
            while (true) {
                int i2 = this.f3465e;
                if (i2 < this.f3464d) {
                    CharSequence charSequence = this.f3462b;
                    this.f3465e = i2 + 1;
                    this.f3466f = charSequence.charAt(i2);
                    char c = this.f3466f;
                    if (c == '>') {
                        return (byte) 12;
                    }
                    if (c == '\"' || c == '\'') {
                        char c2 = this.f3466f;
                        do {
                            int i3 = this.f3465e;
                            if (i3 < this.f3464d) {
                                CharSequence charSequence2 = this.f3462b;
                                this.f3465e = i3 + 1;
                                charAt = charSequence2.charAt(i3);
                                this.f3466f = charAt;
                            }
                        } while (charAt != c2);
                    }
                } else {
                    this.f3465e = i;
                    this.f3466f = '<';
                    return (byte) 13;
                }
            }
        }

        /* renamed from: a */
        public byte m39826a() {
            this.f3466f = this.f3462b.charAt(this.f3465e - 1);
            if (Character.isLowSurrogate(this.f3466f)) {
                int codePointBefore = Character.codePointBefore(this.f3462b, this.f3465e);
                this.f3465e -= Character.charCount(codePointBefore);
                return Character.getDirectionality(codePointBefore);
            }
            this.f3465e--;
            byte a = m39825a(this.f3466f);
            if (!this.f3463c) {
                return a;
            }
            char c = this.f3466f;
            if (c == '>') {
                return m39819g();
            }
            return c == ';' ? m39821e() : a;
        }
    }

    public BidiFormatter(boolean z, int i, TextDirectionHeuristicCompat textDirectionHeuristicCompat) {
        this.f3455f = z;
        this.f3456g = i;
        this.f3457h = textDirectionHeuristicCompat;
    }

    /* renamed from: a */
    public static BidiFormatter m39840a() {
        return new Builder().m39829a();
    }

    /* renamed from: b */
    public boolean m39833b() {
        return (this.f3456g & 2) != 0;
    }

    /* renamed from: c */
    public CharSequence m39830c(CharSequence charSequence) {
        return m39837a(charSequence, this.f3457h, true);
    }

    /* renamed from: a */
    public final String m39838a(CharSequence charSequence, TextDirectionHeuristicCompat textDirectionHeuristicCompat) {
        boolean isRtl = textDirectionHeuristicCompat.isRtl(charSequence, 0, charSequence.length());
        if (this.f3455f || (!isRtl && m39832b(charSequence) != 1)) {
            return this.f3455f ? (!isRtl || m39832b(charSequence) == -1) ? f3452c : "" : "";
        }
        return f3451b;
    }

    /* renamed from: b */
    public final String m39831b(CharSequence charSequence, TextDirectionHeuristicCompat textDirectionHeuristicCompat) {
        boolean isRtl = textDirectionHeuristicCompat.isRtl(charSequence, 0, charSequence.length());
        if (this.f3455f || (!isRtl && m39839a(charSequence) != 1)) {
            return this.f3455f ? (!isRtl || m39839a(charSequence) == -1) ? f3452c : "" : "";
        }
        return f3451b;
    }

    /* renamed from: b */
    public static int m39832b(CharSequence charSequence) {
        return new DirectionalityEstimator(charSequence, false).m39822d();
    }

    /* renamed from: a */
    public String m39835a(String str, TextDirectionHeuristicCompat textDirectionHeuristicCompat, boolean z) {
        if (str == null) {
            return null;
        }
        return m39837a((CharSequence) str, textDirectionHeuristicCompat, z).toString();
    }

    /* renamed from: a */
    public CharSequence m39837a(CharSequence charSequence, TextDirectionHeuristicCompat textDirectionHeuristicCompat, boolean z) {
        if (charSequence == null) {
            return null;
        }
        boolean isRtl = textDirectionHeuristicCompat.isRtl(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (m39833b() && z) {
            spannableStringBuilder.append((CharSequence) m39831b(charSequence, isRtl ? TextDirectionHeuristicsCompat.f3487b : TextDirectionHeuristicsCompat.f3486a));
        }
        if (isRtl != this.f3455f) {
            spannableStringBuilder.append(isRtl ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z) {
            spannableStringBuilder.append((CharSequence) m39838a(charSequence, isRtl ? TextDirectionHeuristicsCompat.f3487b : TextDirectionHeuristicsCompat.f3486a));
        }
        return spannableStringBuilder;
    }

    /* renamed from: a */
    public String m39836a(String str) {
        return m39835a(str, this.f3457h, true);
    }

    /* renamed from: a */
    public static boolean m39834a(Locale locale) {
        return TextUtilsCompat.m39796b(locale) == 1;
    }

    /* renamed from: a */
    public static int m39839a(CharSequence charSequence) {
        return new DirectionalityEstimator(charSequence, false).m39823c();
    }
}
