package com.google.common.net;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.google.common.escape.UnicodeEscaper;

@Beta
@GwtCompatible
/* loaded from: classes2.dex */
public final class PercentEscaper extends UnicodeEscaper {

    /* renamed from: b */
    public static final char[] f26216b = {'+'};

    /* renamed from: c */
    public static final char[] f26217c = "0123456789ABCDEF".toCharArray();

    /* renamed from: d */
    public final boolean f26218d;

    /* renamed from: e */
    public final boolean[] f26219e;

    public PercentEscaper(String str, boolean z) {
        Preconditions.m19035a(str);
        if (!str.matches(".*[0-9A-Za-z].*")) {
            String str2 = str + "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
            if (!z || !str2.contains(" ")) {
                this.f26218d = z;
                this.f26219e = m17201b(str2);
                return;
            }
            throw new IllegalArgumentException("plusForSpace cannot be specified when space is a 'safe' character");
        }
        throw new IllegalArgumentException("Alphanumeric characters are always 'safe' and should not be explicitly specified");
    }

    /* renamed from: b */
    public static boolean[] m17201b(String str) {
        char[] charArray = str.toCharArray();
        int i = -1;
        for (char c : charArray) {
            i = Math.max((int) c, i);
        }
        boolean[] zArr = new boolean[i + 1];
        for (char c2 : charArray) {
            zArr[c2] = true;
        }
        return zArr;
    }

    @Override // com.google.common.escape.UnicodeEscaper, com.google.common.escape.Escaper
    /* renamed from: a */
    public String mo17203a(String str) {
        Preconditions.m19035a(str);
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            boolean[] zArr = this.f26219e;
            if (charAt >= zArr.length || !zArr[charAt]) {
                return m17501a(str, i);
            }
        }
        return str;
    }

    @Override // com.google.common.escape.UnicodeEscaper
    /* renamed from: a */
    public char[] mo17204a(int i) {
        boolean[] zArr = this.f26219e;
        if (i < zArr.length && zArr[i]) {
            return null;
        }
        if (i == 32 && this.f26218d) {
            return f26216b;
        }
        if (i <= 127) {
            char[] cArr = f26217c;
            return new char[]{'%', cArr[i >>> 4], cArr[i & 15]};
        } else if (i <= 2047) {
            char[] cArr2 = f26217c;
            char[] cArr3 = {'%', cArr2[(r14 >>> 4) | 12], cArr2[r14 & 15], '%', cArr2[(r14 & 3) | 8], cArr2[i & 15]};
            int i2 = i >>> 4;
            int i3 = i2 >>> 2;
            return cArr3;
        } else if (i <= 65535) {
            char[] cArr4 = f26217c;
            char[] cArr5 = {'%', 'E', cArr4[r14 >>> 2], '%', cArr4[(r14 & 3) | 8], cArr4[r14 & 15], '%', cArr4[(r14 & 3) | 8], cArr4[i & 15]};
            int i4 = i >>> 4;
            int i5 = i4 >>> 2;
            int i6 = i5 >>> 4;
            return cArr5;
        } else if (i <= 1114111) {
            char[] cArr6 = f26217c;
            char[] cArr7 = {'%', 'F', cArr6[(r14 >>> 2) & 7], '%', cArr6[(r14 & 3) | 8], cArr6[r14 & 15], '%', cArr6[(r14 & 3) | 8], cArr6[r14 & 15], '%', cArr6[(r14 & 3) | 8], cArr6[i & 15]};
            int i7 = i >>> 4;
            int i8 = i7 >>> 2;
            int i9 = i8 >>> 4;
            int i10 = i9 >>> 2;
            int i11 = i10 >>> 4;
            return cArr7;
        } else {
            throw new IllegalArgumentException("Invalid unicode character value " + i);
        }
    }

    @Override // com.google.common.escape.UnicodeEscaper
    /* renamed from: b */
    public int mo17202b(CharSequence charSequence, int i, int i2) {
        Preconditions.m19035a(charSequence);
        while (i < i2) {
            char charAt = charSequence.charAt(i);
            boolean[] zArr = this.f26219e;
            if (charAt >= zArr.length || !zArr[charAt]) {
                break;
            }
            i++;
        }
        return i;
    }
}
