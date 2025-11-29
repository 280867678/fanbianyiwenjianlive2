package com.android.p331dx.rop.cst;

import com.android.p331dx.rop.type.Type;
import com.android.p331dx.util.ByteArray;
import com.android.p331dx.util.Hex;
import com.tencent.smtt.sdk.TbsListener;

/* renamed from: com.android.dx.rop.cst.CstString */
/* loaded from: classes.dex */
public final class CstString extends TypedConstant {

    /* renamed from: a */
    public static final CstString f10815a = new CstString("");

    /* renamed from: b */
    public final String f10816b;

    /* renamed from: c */
    public final ByteArray f10817c;

    public CstString(String str) {
        if (str != null) {
            this.f10816b = str.intern();
            this.f10817c = new ByteArray(m33774a(str));
            return;
        }
        throw new NullPointerException("string == null");
    }

    /* renamed from: a */
    public static byte[] m33774a(String str) {
        int length = str.length();
        byte[] bArr = new byte[length * 3];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if (charAt != 0 && charAt < 128) {
                bArr[i] = (byte) charAt;
                i++;
            } else if (charAt < 2048) {
                bArr[i] = (byte) (((charAt >> 6) & 31) | 192);
                bArr[i + 1] = (byte) ((charAt & '?') | 128);
                i += 2;
            } else {
                bArr[i] = (byte) (((charAt >> '\f') & 15) | TbsListener.ErrorCode.EXCEED_INCR_UPDATE);
                bArr[i + 1] = (byte) (((charAt >> 6) & 63) | 128);
                bArr[i + 2] = (byte) ((charAt & '?') | 128);
                i += 3;
            }
        }
        byte[] bArr2 = new byte[i];
        System.arraycopy(bArr, 0, bArr2, 0, i);
        return bArr2;
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: a */
    public boolean mo33768a() {
        return false;
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: b */
    public int mo33765b(Constant constant) {
        return this.f10816b.compareTo(((CstString) constant).f10816b);
    }

    @Override // com.android.p331dx.util.ToHuman
    /* renamed from: c */
    public String mo33264c() {
        int length = this.f10816b.length();
        StringBuilder sb = new StringBuilder((length * 3) / 2);
        int i = 0;
        while (i < length) {
            char charAt = this.f10816b.charAt(i);
            if (charAt >= ' ' && charAt < 127) {
                if (charAt == '\'' || charAt == '\"' || charAt == '\\') {
                    sb.append('\\');
                }
                sb.append(charAt);
            } else if (charAt > 127) {
                sb.append("\\u");
                sb.append(Character.forDigit(charAt >> '\f', 16));
                sb.append(Character.forDigit((charAt >> '\b') & 15, 16));
                sb.append(Character.forDigit((charAt >> 4) & 15, 16));
                sb.append(Character.forDigit(charAt & 15, 16));
            } else if (charAt == '\t') {
                sb.append("\\t");
            } else if (charAt == '\n') {
                sb.append("\\n");
            } else if (charAt != '\r') {
                char charAt2 = i < length + (-1) ? this.f10816b.charAt(i + 1) : (char) 0;
                boolean z = charAt2 >= '0' && charAt2 <= '7';
                sb.append('\\');
                for (int i2 = 6; i2 >= 0; i2 -= 3) {
                    char c = (char) (((charAt >> i2) & 7) + 48);
                    if (c != '0' || z) {
                        sb.append(c);
                        z = true;
                    }
                }
                if (!z) {
                    sb.append('0');
                }
            } else {
                sb.append("\\r");
            }
            i++;
        }
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CstString)) {
            return false;
        }
        return this.f10816b.equals(((CstString) obj).f10816b);
    }

    @Override // com.android.p331dx.rop.type.TypeBearer
    public Type getType() {
        return Type.f10917u;
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: h */
    public String mo33763h() {
        return "utf8";
    }

    public int hashCode() {
        return this.f10816b.hashCode();
    }

    /* renamed from: i */
    public ByteArray m33773i() {
        return this.f10817c;
    }

    /* renamed from: j */
    public String m33772j() {
        return this.f10816b;
    }

    /* renamed from: k */
    public int m33771k() {
        return this.f10816b.length();
    }

    /* renamed from: p */
    public int m33770p() {
        return this.f10817c.m33351c();
    }

    /* renamed from: q */
    public String m33769q() {
        return '\"' + mo33264c() + '\"';
    }

    public String toString() {
        return "string{\"" + mo33264c() + "\"}";
    }

    public CstString(ByteArray byteArray) {
        if (byteArray != null) {
            this.f10817c = byteArray;
            this.f10816b = m33775a(byteArray).intern();
            return;
        }
        throw new NullPointerException("bytes == null");
    }

    /* renamed from: a */
    public static String m33775a(ByteArray byteArray) {
        char c;
        int c2 = byteArray.m33351c();
        char[] cArr = new char[c2];
        int i = 0;
        int i2 = 0;
        while (c2 > 0) {
            int f = byteArray.m33346f(i2);
            switch (f >> 4) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                    c2--;
                    if (f != 0) {
                        c = (char) f;
                        i2++;
                        break;
                    } else {
                        m33776a(f, i2);
                        throw null;
                    }
                case 8:
                case 9:
                case 10:
                case 11:
                default:
                    m33776a(f, i2);
                    throw null;
                case 12:
                case 13:
                    c2 -= 2;
                    if (c2 >= 0) {
                        int i3 = i2 + 1;
                        int f2 = byteArray.m33346f(i3);
                        if ((f2 & 192) == 128) {
                            int i4 = ((f & 31) << 6) | (f2 & 63);
                            if (i4 == 0 || i4 >= 128) {
                                c = (char) i4;
                                i2 += 2;
                                break;
                            } else {
                                m33776a(f2, i3);
                                throw null;
                            }
                        } else {
                            m33776a(f2, i3);
                            throw null;
                        }
                    } else {
                        m33776a(f, i2);
                        throw null;
                    }
                case 14:
                    c2 -= 3;
                    if (c2 >= 0) {
                        int i5 = i2 + 1;
                        int f3 = byteArray.m33346f(i5);
                        int i6 = f3 & 192;
                        if (i6 == 128) {
                            int i7 = i2 + 2;
                            int f4 = byteArray.m33346f(i7);
                            if (i6 == 128) {
                                int i8 = ((f & 15) << 12) | ((f3 & 63) << 6) | (f4 & 63);
                                if (i8 >= 2048) {
                                    c = (char) i8;
                                    i2 += 3;
                                    break;
                                } else {
                                    m33776a(f4, i7);
                                    throw null;
                                }
                            } else {
                                m33776a(f4, i7);
                                throw null;
                            }
                        } else {
                            m33776a(f3, i5);
                            throw null;
                        }
                    } else {
                        m33776a(f, i2);
                        throw null;
                    }
            }
            cArr[i] = c;
            i++;
        }
        return new String(cArr, 0, i);
    }

    /* renamed from: a */
    public static String m33776a(int i, int i2) {
        throw new IllegalArgumentException("bad utf-8 byte " + Hex.m33309d(i) + " at offset " + Hex.m33305h(i2));
    }

    /* renamed from: a */
    public String m33777a(int i) {
        String str;
        String c = mo33264c();
        if (c.length() <= i - 2) {
            str = "";
        } else {
            c = c.substring(0, i - 5);
            str = "...";
        }
        return '\"' + c + str + '\"';
    }
}
