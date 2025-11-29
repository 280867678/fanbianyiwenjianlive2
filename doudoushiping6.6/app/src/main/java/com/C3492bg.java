package com;

import arm.bn;
import com.amazonaws.services.p092s3.internal.Constants;
import com.umeng.commonsdk.proguard.C16075n;
import io.fabric.sdk.android.services.common.CommonUtils;
import java.io.EOFException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.eclipse.jetty.http.AbstractC20557o;

/* compiled from: ۢۢۢۖۢۢۢۢۖۢۖۢۢۖۢۢۢۢۖۖۖۖۢۖۖۖۖۖۢۢ */
/* renamed from: com.bg */
/* loaded from: classes6.dex */
public class C3492bg implements Serializable, Comparable<bn> {
    public static final long serialVersionUID = 1;
    public final byte[] data;
    public transient int hashCode;
    public transient String utf8;
    public static final char[] HEX_DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final C3492bg EMPTY = m60315of(new byte[0]);

    public C3492bg(byte[] bArr) {
        this.data = bArr;
    }

    /* renamed from: a */
    public static int m60319a(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        char c2 = 'a';
        if (c < 'a' || c > 'f') {
            c2 = 'A';
            if (c < 'A' || c > 'F') {
                throw new IllegalArgumentException("Unexpected hex digit: " + c);
            }
        }
        return (c - c2) + 10;
    }

    public static int codePointIndexToCharIndex(String str, int i) {
        int length = str.length();
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            if (i3 == i) {
                return i2;
            }
            int codePointAt = str.codePointAt(i2);
            if ((Character.isISOControl(codePointAt) && codePointAt != 10 && codePointAt != 13) || codePointAt == 65533) {
                return -1;
            }
            i3++;
            i2 += Character.charCount(codePointAt);
        }
        return str.length();
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a3, code lost:
        r5 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.C3492bg decodeBase64(java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 225
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C3492bg.decodeBase64(java.lang.String):com.bg");
    }

    public static C3492bg decodeHex(String str) {
        if (str == null) {
            throw new IllegalArgumentException("hex == null");
        } else if (str.length() % 2 == 0) {
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                int i2 = i * 2;
                bArr[i] = (byte) (m60319a(str.charAt(i2 + 1)) + (m60319a(str.charAt(i2)) << 4));
            }
            return m60315of(bArr);
        } else {
            throw new IllegalArgumentException(C7565hQ.m44560a("Unexpected hex string: ", str));
        }
    }

    public static C3492bg encodeString(String str, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("s == null");
        } else if (charset != null) {
            return new C3492bg(str.getBytes(charset));
        } else {
            throw new IllegalArgumentException("charset == null");
        }
    }

    public static C3492bg encodeUtf8(String str) {
        if (str != null) {
            C3492bg bgVar = new C3492bg(str.getBytes(C8514nA.f27496a));
            bgVar.utf8 = str;
            return bgVar;
        }
        throw new IllegalArgumentException("s == null");
    }

    /* renamed from: of */
    public static C3492bg m60316of(ByteBuffer byteBuffer) {
        if (byteBuffer != null) {
            byte[] bArr = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr);
            return new C3492bg(bArr);
        }
        throw new IllegalArgumentException("data == null");
    }

    /* renamed from: of */
    public static C3492bg m60315of(byte... bArr) {
        if (bArr != null) {
            return new C3492bg((byte[]) bArr.clone());
        }
        throw new IllegalArgumentException("data == null");
    }

    /* renamed from: of */
    public static C3492bg m60314of(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            C8514nA.m42203a(bArr.length, i, i2);
            byte[] bArr2 = new byte[i2];
            System.arraycopy(bArr, i, bArr2, 0, i2);
            return new C3492bg(bArr2);
        }
        throw new IllegalArgumentException("data == null");
    }

    public static C3492bg read(InputStream inputStream, int i) {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        } else if (i >= 0) {
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int read = inputStream.read(bArr, i2, i - i2);
                if (read != -1) {
                    i2 += read;
                } else {
                    throw new EOFException();
                }
            }
            return new C3492bg(bArr);
        } else {
            throw new IllegalArgumentException("byteCount < 0: " + i);
        }
    }

    private void readObject(ObjectInputStream objectInputStream) {
        C3492bg read = read(objectInputStream, objectInputStream.readInt());
        try {
            Field declaredField = C3492bg.class.getDeclaredField("data");
            declaredField.setAccessible(true);
            declaredField.set(this, read.data);
        } catch (IllegalAccessException unused) {
            throw new AssertionError();
        } catch (NoSuchFieldException unused2) {
            throw new AssertionError();
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        objectOutputStream.writeInt(this.data.length);
        objectOutputStream.write(this.data);
    }

    /* renamed from: a */
    public final C3492bg m60318a(String str) {
        try {
            return m60315of(MessageDigest.getInstance(str).digest(this.data));
        } catch (NoSuchAlgorithmException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: a */
    public final C3492bg m60317a(String str, C3492bg bgVar) {
        try {
            Mac mac = Mac.getInstance(str);
            mac.init(new SecretKeySpec(bgVar.toByteArray(), str));
            return m60315of(mac.doFinal(this.data));
        } catch (InvalidKeyException e) {
            throw new IllegalArgumentException(e);
        } catch (NoSuchAlgorithmException e2) {
            throw new AssertionError(e2);
        }
    }

    public ByteBuffer asByteBuffer() {
        return ByteBuffer.wrap(this.data).asReadOnlyBuffer();
    }

    public String base64() {
        return C11482sI.m33455a(this.data, C11482sI.f39294a);
    }

    public String base64Url() {
        return C11482sI.m33455a(this.data, C11482sI.f39295b);
    }

    public int compareTo(C3492bg bgVar) {
        int size = size();
        int size2 = bgVar.size();
        int min = Math.min(size, size2);
        for (int i = 0; i < min; i++) {
            int i2 = getByte(i) & 255;
            int i3 = bgVar.getByte(i) & 255;
            if (i2 != i3) {
                return i2 < i3 ? -1 : 1;
            }
        }
        if (size == size2) {
            return 0;
        }
        return size < size2 ? -1 : 1;
    }

    public final boolean endsWith(C3492bg bgVar) {
        return rangeEquals(size() - bgVar.size(), bgVar, 0, bgVar.size());
    }

    public final boolean endsWith(byte[] bArr) {
        return rangeEquals(size() - bArr.length, bArr, 0, bArr.length);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C3492bg) {
            C3492bg bgVar = (C3492bg) obj;
            int size = bgVar.size();
            byte[] bArr = this.data;
            if (size == bArr.length && bgVar.rangeEquals(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public byte getByte(int i) {
        return this.data[i];
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i != 0) {
            return i;
        }
        int hashCode = Arrays.hashCode(this.data);
        this.hashCode = hashCode;
        return hashCode;
    }

    public String hex() {
        byte[] bArr = this.data;
        char[] cArr = new char[bArr.length * 2];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = HEX_DIGITS;
            cArr[i] = cArr2[(b >> 4) & 15];
            i = i2 + 1;
            cArr[i2] = cArr2[b & C16075n.f50006m];
        }
        return new String(cArr);
    }

    public C3492bg hmacSha1(C3492bg bgVar) {
        return m60317a(Constants.f8359l, bgVar);
    }

    public C3492bg hmacSha256(C3492bg bgVar) {
        return m60317a("HmacSHA256", bgVar);
    }

    public C3492bg hmacSha512(C3492bg bgVar) {
        return m60317a("HmacSHA512", bgVar);
    }

    public final int indexOf(C3492bg bgVar) {
        return indexOf(bgVar.internalArray(), 0);
    }

    public final int indexOf(C3492bg bgVar, int i) {
        return indexOf(bgVar.internalArray(), i);
    }

    public final int indexOf(byte[] bArr) {
        return indexOf(bArr, 0);
    }

    public int indexOf(byte[] bArr, int i) {
        int length = this.data.length - bArr.length;
        for (int max = Math.max(i, 0); max <= length; max++) {
            if (C8514nA.m42200a(this.data, max, bArr, 0, bArr.length)) {
                return max;
            }
        }
        return -1;
    }

    public byte[] internalArray() {
        return this.data;
    }

    public final int lastIndexOf(C3492bg bgVar) {
        return lastIndexOf(bgVar.internalArray(), size());
    }

    public final int lastIndexOf(C3492bg bgVar, int i) {
        return lastIndexOf(bgVar.internalArray(), i);
    }

    public final int lastIndexOf(byte[] bArr) {
        return lastIndexOf(bArr, size());
    }

    public int lastIndexOf(byte[] bArr, int i) {
        for (int min = Math.min(i, this.data.length - bArr.length); min >= 0; min--) {
            if (C8514nA.m42200a(this.data, min, bArr, 0, bArr.length)) {
                return min;
            }
        }
        return -1;
    }

    public C3492bg md5() {
        return m60318a("MD5");
    }

    public boolean rangeEquals(int i, C3492bg bgVar, int i2, int i3) {
        return bgVar.rangeEquals(i2, this.data, i, i3);
    }

    public boolean rangeEquals(int i, byte[] bArr, int i2, int i3) {
        if (i >= 0) {
            byte[] bArr2 = this.data;
            if (i <= bArr2.length - i3 && i2 >= 0 && i2 <= bArr.length - i3 && C8514nA.m42200a(bArr2, i, bArr, i2, i3)) {
                return true;
            }
        }
        return false;
    }

    public C3492bg sha1() {
        return m60318a(CommonUtils.f55850a);
    }

    public C3492bg sha256() {
        return m60318a(CommonUtils.f55851b);
    }

    public C3492bg sha512() {
        return m60318a("SHA-512");
    }

    public int size() {
        return this.data.length;
    }

    public final boolean startsWith(C3492bg bgVar) {
        return rangeEquals(0, bgVar, 0, bgVar.size());
    }

    public final boolean startsWith(byte[] bArr) {
        return rangeEquals(0, bArr, 0, bArr.length);
    }

    public String string(Charset charset) {
        if (charset != null) {
            return new String(this.data, charset);
        }
        throw new IllegalArgumentException("charset == null");
    }

    public C3492bg substring(int i) {
        return substring(i, this.data.length);
    }

    public C3492bg substring(int i, int i2) {
        if (i >= 0) {
            byte[] bArr = this.data;
            if (i2 <= bArr.length) {
                int i3 = i2 - i;
                if (i3 < 0) {
                    throw new IllegalArgumentException("endIndex < beginIndex");
                } else if (i == 0 && i2 == bArr.length) {
                    return this;
                } else {
                    byte[] bArr2 = new byte[i3];
                    System.arraycopy(this.data, i, bArr2, 0, i3);
                    return new C3492bg(bArr2);
                }
            } else {
                StringBuilder a = C7565hQ.m44562a("endIndex > length(");
                a.append(this.data.length);
                a.append(")");
                throw new IllegalArgumentException(a.toString());
            }
        } else {
            throw new IllegalArgumentException("beginIndex < 0");
        }
    }

    public C3492bg toAsciiLowercase() {
        int i = 0;
        while (true) {
            byte[] bArr = this.data;
            if (i >= bArr.length) {
                return this;
            }
            byte b = bArr[i];
            if (b < 65 || b > 90) {
                i++;
            } else {
                byte[] bArr2 = (byte[]) bArr.clone();
                bArr2[i] = (byte) (b + AbstractC20557o.f63715b);
                for (int i2 = i + 1; i2 < bArr2.length; i2++) {
                    byte b2 = bArr2[i2];
                    if (b2 >= 65 && b2 <= 90) {
                        bArr2[i2] = (byte) (b2 + AbstractC20557o.f63715b);
                    }
                }
                return new C3492bg(bArr2);
            }
        }
    }

    public C3492bg toAsciiUppercase() {
        int i = 0;
        while (true) {
            byte[] bArr = this.data;
            if (i >= bArr.length) {
                return this;
            }
            byte b = bArr[i];
            if (b < 97 || b > 122) {
                i++;
            } else {
                byte[] bArr2 = (byte[]) bArr.clone();
                bArr2[i] = (byte) (b - 32);
                for (int i2 = i + 1; i2 < bArr2.length; i2++) {
                    byte b2 = bArr2[i2];
                    if (b2 >= 97 && b2 <= 122) {
                        bArr2[i2] = (byte) (b2 - 32);
                    }
                }
                return new C3492bg(bArr2);
            }
        }
    }

    public byte[] toByteArray() {
        return (byte[]) this.data.clone();
    }

    public String toString() {
        StringBuilder sb;
        StringBuilder sb2;
        if (this.data.length == 0) {
            return "[size=0]";
        }
        String utf8 = utf8();
        int codePointIndexToCharIndex = codePointIndexToCharIndex(utf8, 64);
        if (codePointIndexToCharIndex == -1) {
            if (this.data.length <= 64) {
                sb2 = C7565hQ.m44562a("[hex=");
                sb2.append(hex());
                sb2.append("]");
            } else {
                sb2 = C7565hQ.m44562a("[size=");
                sb2.append(this.data.length);
                sb2.append(" hex=");
                sb2.append(substring(0, 64).hex());
                sb2.append("…]");
            }
            return sb2.toString();
        }
        String replace = utf8.substring(0, codePointIndexToCharIndex).replace("\\", "\\\\").replace("\n", "\\n").replace("\r", "\\r");
        if (codePointIndexToCharIndex < utf8.length()) {
            sb = C7565hQ.m44562a("[size=");
            sb.append(this.data.length);
            sb.append(" text=");
            sb.append(replace);
            sb.append("…]");
        } else {
            sb = new StringBuilder();
            sb.append("[text=");
            sb.append(replace);
            sb.append("]");
        }
        return sb.toString();
    }

    public String utf8() {
        String str = this.utf8;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.data, C8514nA.f27496a);
        this.utf8 = str2;
        return str2;
    }

    public void write(C13445tf tfVar) {
        byte[] bArr = this.data;
        tfVar.m26139b(bArr, 0, bArr.length);
    }

    public void write(OutputStream outputStream) {
        if (outputStream != null) {
            outputStream.write(this.data);
            return;
        }
        throw new IllegalArgumentException("out == null");
    }
}
