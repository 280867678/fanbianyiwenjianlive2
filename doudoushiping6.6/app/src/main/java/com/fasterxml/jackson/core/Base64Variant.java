package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.util.C4832c;
import com.umeng.commonsdk.proguard.C16075n;
import java.io.Serializable;
import java.util.Arrays;
import kotlin.text.C19749ac;

/* loaded from: classes3.dex */
public final class Base64Variant implements Serializable {
    public static final int BASE64_VALUE_INVALID = -1;
    public static final int BASE64_VALUE_PADDING = -2;
    static final char PADDING_CHAR_NONE = 0;

    /* renamed from: a */
    private static final int f13908a = 32;
    private static final long serialVersionUID = 1;
    final String _name;

    /* renamed from: b */
    private final transient int[] f13909b;

    /* renamed from: c */
    private final transient char[] f13910c;

    /* renamed from: d */
    private final transient byte[] f13911d;

    /* renamed from: e */
    private final transient boolean f13912e;

    /* renamed from: f */
    private final transient char f13913f;

    /* renamed from: g */
    private final transient int f13914g;

    public boolean equals(Object obj) {
        return obj == this;
    }

    public Base64Variant(String str, String str2, boolean z, char c, int i) {
        this.f13909b = new int[128];
        this.f13910c = new char[64];
        this.f13911d = new byte[64];
        this._name = str;
        this.f13912e = z;
        this.f13913f = c;
        this.f13914g = i;
        int length = str2.length();
        if (length == 64) {
            str2.getChars(0, length, this.f13910c, 0);
            Arrays.fill(this.f13909b, -1);
            for (int i2 = 0; i2 < length; i2++) {
                char c2 = this.f13910c[i2];
                this.f13911d[i2] = (byte) c2;
                this.f13909b[c2] = i2;
            }
            if (z) {
                this.f13909b[c] = -2;
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Base64Alphabet length must be exactly 64 (was " + length + ")");
    }

    public Base64Variant(Base64Variant base64Variant, String str, int i) {
        this(base64Variant, str, base64Variant.f13912e, base64Variant.f13913f, i);
    }

    public Base64Variant(Base64Variant base64Variant, String str, boolean z, char c, int i) {
        this.f13909b = new int[128];
        this.f13910c = new char[64];
        this.f13911d = new byte[64];
        this._name = str;
        byte[] bArr = base64Variant.f13911d;
        System.arraycopy(bArr, 0, this.f13911d, 0, bArr.length);
        char[] cArr = base64Variant.f13910c;
        System.arraycopy(cArr, 0, this.f13910c, 0, cArr.length);
        int[] iArr = base64Variant.f13909b;
        System.arraycopy(iArr, 0, this.f13909b, 0, iArr.length);
        this.f13912e = z;
        this.f13913f = c;
        this.f13914g = i;
    }

    protected Object readResolve() {
        return C4767a.m54791a(this._name);
    }

    public String getName() {
        return this._name;
    }

    public boolean usesPadding() {
        return this.f13912e;
    }

    public boolean usesPaddingChar(char c) {
        return c == this.f13913f;
    }

    public boolean usesPaddingChar(int i) {
        return i == this.f13913f;
    }

    public char getPaddingChar() {
        return this.f13913f;
    }

    public byte getPaddingByte() {
        return (byte) this.f13913f;
    }

    public int getMaxLineLength() {
        return this.f13914g;
    }

    public int decodeBase64Char(char c) {
        if (c <= 127) {
            return this.f13909b[c];
        }
        return -1;
    }

    public int decodeBase64Char(int i) {
        if (i <= 127) {
            return this.f13909b[i];
        }
        return -1;
    }

    public int decodeBase64Byte(byte b) {
        if (b < 0) {
            return -1;
        }
        return this.f13909b[b];
    }

    public char encodeBase64BitsAsChar(int i) {
        return this.f13910c[i];
    }

    public int encodeBase64Chunk(int i, char[] cArr, int i2) {
        int i3 = i2 + 1;
        char[] cArr2 = this.f13910c;
        cArr[i2] = cArr2[(i >> 18) & 63];
        int i4 = i3 + 1;
        cArr[i3] = cArr2[(i >> 12) & 63];
        int i5 = i4 + 1;
        cArr[i4] = cArr2[(i >> 6) & 63];
        int i6 = i5 + 1;
        cArr[i5] = cArr2[i & 63];
        return i6;
    }

    public void encodeBase64Chunk(StringBuilder sb, int i) {
        sb.append(this.f13910c[(i >> 18) & 63]);
        sb.append(this.f13910c[(i >> 12) & 63]);
        sb.append(this.f13910c[(i >> 6) & 63]);
        sb.append(this.f13910c[i & 63]);
    }

    public int encodeBase64Partial(int i, int i2, char[] cArr, int i3) {
        int i4 = i3 + 1;
        char[] cArr2 = this.f13910c;
        cArr[i3] = cArr2[(i >> 18) & 63];
        int i5 = i4 + 1;
        cArr[i4] = cArr2[(i >> 12) & 63];
        if (this.f13912e) {
            int i6 = i5 + 1;
            cArr[i5] = i2 == 2 ? cArr2[(i >> 6) & 63] : this.f13913f;
            int i7 = i6 + 1;
            cArr[i6] = this.f13913f;
            return i7;
        } else if (i2 != 2) {
            return i5;
        } else {
            int i8 = i5 + 1;
            cArr[i5] = cArr2[(i >> 6) & 63];
            return i8;
        }
    }

    public void encodeBase64Partial(StringBuilder sb, int i, int i2) {
        sb.append(this.f13910c[(i >> 18) & 63]);
        sb.append(this.f13910c[(i >> 12) & 63]);
        if (this.f13912e) {
            sb.append(i2 == 2 ? this.f13910c[(i >> 6) & 63] : this.f13913f);
            sb.append(this.f13913f);
        } else if (i2 == 2) {
            sb.append(this.f13910c[(i >> 6) & 63]);
        }
    }

    public byte encodeBase64BitsAsByte(int i) {
        return this.f13911d[i];
    }

    public int encodeBase64Chunk(int i, byte[] bArr, int i2) {
        int i3 = i2 + 1;
        byte[] bArr2 = this.f13911d;
        bArr[i2] = bArr2[(i >> 18) & 63];
        int i4 = i3 + 1;
        bArr[i3] = bArr2[(i >> 12) & 63];
        int i5 = i4 + 1;
        bArr[i4] = bArr2[(i >> 6) & 63];
        int i6 = i5 + 1;
        bArr[i5] = bArr2[i & 63];
        return i6;
    }

    public int encodeBase64Partial(int i, int i2, byte[] bArr, int i3) {
        int i4 = i3 + 1;
        byte[] bArr2 = this.f13911d;
        bArr[i3] = bArr2[(i >> 18) & 63];
        int i5 = i4 + 1;
        bArr[i4] = bArr2[(i >> 12) & 63];
        if (this.f13912e) {
            byte b = (byte) this.f13913f;
            int i6 = i5 + 1;
            bArr[i5] = i2 == 2 ? bArr2[(i >> 6) & 63] : b;
            int i7 = i6 + 1;
            bArr[i6] = b;
            return i7;
        } else if (i2 != 2) {
            return i5;
        } else {
            int i8 = i5 + 1;
            bArr[i5] = bArr2[(i >> 6) & 63];
            return i8;
        }
    }

    public String encode(byte[] bArr) {
        return encode(bArr, false);
    }

    public String encode(byte[] bArr, boolean z) {
        int length = bArr.length;
        StringBuilder sb = new StringBuilder((length >> 2) + length + (length >> 3));
        if (z) {
            sb.append(C19749ac.f60351a);
        }
        int maxLineLength = getMaxLineLength() >> 2;
        int i = 0;
        int i2 = length - 3;
        while (i <= i2) {
            int i3 = i + 1;
            int i4 = i3 + 1;
            int i5 = ((bArr[i] << 8) | (bArr[i3] & 255)) << 8;
            i = i4 + 1;
            encodeBase64Chunk(sb, i5 | (bArr[i4] & 255));
            maxLineLength--;
            if (maxLineLength <= 0) {
                sb.append('\\');
                sb.append('n');
                maxLineLength = getMaxLineLength() >> 2;
            }
        }
        int i6 = length - i;
        if (i6 > 0) {
            int i7 = i + 1;
            int i8 = bArr[i] << C16075n.f50007n;
            if (i6 == 2) {
                i8 |= (bArr[i7] & 255) << 8;
            }
            encodeBase64Partial(sb, i8, i6);
        }
        if (z) {
            sb.append(C19749ac.f60351a);
        }
        return sb.toString();
    }

    public byte[] decode(String str) throws IllegalArgumentException {
        C4832c cVar = new C4832c();
        decode(str, cVar);
        return cVar.m54011d();
    }

    public void decode(String str, C4832c cVar) throws IllegalArgumentException {
        int length = str.length();
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            char charAt = str.charAt(i);
            if (charAt > ' ') {
                int decodeBase64Char = decodeBase64Char(charAt);
                if (decodeBase64Char < 0) {
                    _reportInvalidBase64(charAt, 0, null);
                }
                if (i2 >= length) {
                    _reportBase64EOF();
                }
                int i3 = i2 + 1;
                char charAt2 = str.charAt(i2);
                int decodeBase64Char2 = decodeBase64Char(charAt2);
                if (decodeBase64Char2 < 0) {
                    _reportInvalidBase64(charAt2, 1, null);
                }
                int i4 = (decodeBase64Char << 6) | decodeBase64Char2;
                if (i3 >= length) {
                    if (!usesPadding()) {
                        cVar.m54016a(i4 >> 4);
                        return;
                    }
                    _reportBase64EOF();
                }
                int i5 = i3 + 1;
                char charAt3 = str.charAt(i3);
                int decodeBase64Char3 = decodeBase64Char(charAt3);
                if (decodeBase64Char3 < 0) {
                    if (decodeBase64Char3 != -2) {
                        _reportInvalidBase64(charAt3, 2, null);
                    }
                    if (i5 >= length) {
                        _reportBase64EOF();
                    }
                    i = i5 + 1;
                    char charAt4 = str.charAt(i5);
                    if (!usesPaddingChar(charAt4)) {
                        _reportInvalidBase64(charAt4, 3, "expected padding character '" + getPaddingChar() + "'");
                    }
                    cVar.m54016a(i4 >> 4);
                } else {
                    int i6 = (i4 << 6) | decodeBase64Char3;
                    if (i5 >= length) {
                        if (!usesPadding()) {
                            cVar.m54014b(i6 >> 2);
                            return;
                        }
                        _reportBase64EOF();
                    }
                    i2 = i5 + 1;
                    char charAt5 = str.charAt(i5);
                    int decodeBase64Char4 = decodeBase64Char(charAt5);
                    if (decodeBase64Char4 < 0) {
                        if (decodeBase64Char4 != -2) {
                            _reportInvalidBase64(charAt5, 3, null);
                        }
                        cVar.m54014b(i6 >> 2);
                    } else {
                        cVar.m54012c((i6 << 6) | decodeBase64Char4);
                    }
                }
            }
            i = i2;
        }
    }

    public String toString() {
        return this._name;
    }

    public int hashCode() {
        return this._name.hashCode();
    }

    protected void _reportInvalidBase64(char c, int i, String str) throws IllegalArgumentException {
        String str2;
        if (c <= ' ') {
            str2 = "Illegal white space character (code 0x" + Integer.toHexString(c) + ") as character #" + (i + 1) + " of 4-char base64 unit: can only used between units";
        } else if (usesPaddingChar(c)) {
            str2 = "Unexpected padding character ('" + getPaddingChar() + "') as character #" + (i + 1) + " of 4-char base64 unit: padding only legal as 3rd or 4th character";
        } else if (!Character.isDefined(c) || Character.isISOControl(c)) {
            str2 = "Illegal character (code 0x" + Integer.toHexString(c) + ") in base64 content";
        } else {
            str2 = "Illegal character '" + c + "' (code 0x" + Integer.toHexString(c) + ") in base64 content";
        }
        if (str != null) {
            str2 = str2 + ": " + str;
        }
        throw new IllegalArgumentException(str2);
    }

    protected void _reportBase64EOF() throws IllegalArgumentException {
        throw new IllegalArgumentException(missingPaddingMessage());
    }

    public String missingPaddingMessage() {
        return String.format("Unexpected end of base64-encoded String: base64 variant '%s' expects padding (one or more '%c' characters) at the end", getName(), Character.valueOf(getPaddingChar()));
    }
}
