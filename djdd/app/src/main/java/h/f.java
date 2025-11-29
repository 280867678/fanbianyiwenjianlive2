package h;

import com.ali.auth.third.login.a.a;
import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;
import com.duoduo.util.n;
import java.io.EOFException;
import java.io.IOException;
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
import javax.annotation.Nullable;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: ByteString.java */
/* loaded from: classes.dex */
public class f implements Serializable, Comparable<f> {

    /* renamed from: e  reason: collision with root package name */
    private static final long f12479e = 1;

    /* renamed from: a  reason: collision with root package name */
    final byte[] f12480a;

    /* renamed from: b  reason: collision with root package name */
    transient int f12481b;

    /* renamed from: c  reason: collision with root package name */
    transient String f12482c;

    /* renamed from: d  reason: collision with root package name */
    static final char[] f12478d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final f EMPTY = e(new byte[0]);

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(byte[] bArr) {
        this.f12480a = bArr;
    }

    public static f a(byte[] bArr, int i2, int i3) {
        if (bArr != null) {
            b0.a(bArr.length, i2, i3);
            byte[] bArr2 = new byte[i3];
            System.arraycopy(bArr, i2, bArr2, 0, i3);
            return new f(bArr2);
        }
        throw new IllegalArgumentException("data == null");
    }

    private f c(String str) {
        try {
            return e(MessageDigest.getInstance(str).digest(this.f12480a));
        } catch (NoSuchAlgorithmException e2) {
            throw new AssertionError(e2);
        }
    }

    public static f d(String str) {
        if (str != null) {
            f fVar = new f(str.getBytes(b0.UTF_8));
            fVar.f12482c = str;
            return fVar;
        }
        throw new IllegalArgumentException("s == null");
    }

    public static f e(byte... bArr) {
        if (bArr != null) {
            return new f((byte[]) bArr.clone());
        }
        throw new IllegalArgumentException("data == null");
    }

    public String b() {
        return b.a(this.f12480a);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            int j2 = fVar.j();
            byte[] bArr = this.f12480a;
            if (j2 == bArr.length && fVar.a(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public f f() {
        return c(n.MD5);
    }

    public f g() {
        return c(n.SHA1);
    }

    public f h() {
        return c(n.SHA256);
    }

    public int hashCode() {
        int i2 = this.f12481b;
        if (i2 != 0) {
            return i2;
        }
        int hashCode = Arrays.hashCode(this.f12480a);
        this.f12481b = hashCode;
        return hashCode;
    }

    public f i() {
        return c(n.SHA512);
    }

    public int j() {
        return this.f12480a.length;
    }

    public f k() {
        int i2 = 0;
        while (true) {
            byte[] bArr = this.f12480a;
            if (i2 >= bArr.length) {
                return this;
            }
            byte b2 = bArr[i2];
            if (b2 < 65 || b2 > 90) {
                i2++;
            } else {
                byte[] bArr2 = (byte[]) bArr.clone();
                bArr2[i2] = (byte) (b2 + 32);
                for (int i3 = i2 + 1; i3 < bArr2.length; i3++) {
                    byte b3 = bArr2[i3];
                    if (b3 >= 65 && b3 <= 90) {
                        bArr2[i3] = (byte) (b3 + 32);
                    }
                }
                return new f(bArr2);
            }
        }
    }

    public f l() {
        int i2 = 0;
        while (true) {
            byte[] bArr = this.f12480a;
            if (i2 >= bArr.length) {
                return this;
            }
            byte b2 = bArr[i2];
            if (b2 < 97 || b2 > 122) {
                i2++;
            } else {
                byte[] bArr2 = (byte[]) bArr.clone();
                bArr2[i2] = (byte) (b2 - 32);
                for (int i3 = i2 + 1; i3 < bArr2.length; i3++) {
                    byte b3 = bArr2[i3];
                    if (b3 >= 97 && b3 <= 122) {
                        bArr2[i3] = (byte) (b3 - 32);
                    }
                }
                return new f(bArr2);
            }
        }
    }

    public byte[] m() {
        return (byte[]) this.f12480a.clone();
    }

    public String n() {
        String str = this.f12482c;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.f12480a, b0.UTF_8);
        this.f12482c = str2;
        return str2;
    }

    public String toString() {
        if (this.f12480a.length == 0) {
            return "[size=0]";
        }
        String n = n();
        int a2 = a(n, 64);
        if (a2 != -1) {
            String replace = n.substring(0, a2).replace("\\", "\\\\").replace("\n", "\\n").replace("\r", "\\r");
            if (a2 < n.length()) {
                return "[size=" + this.f12480a.length + " text=" + replace + "…]";
            }
            return "[text=" + replace + "]";
        } else if (this.f12480a.length <= 64) {
            return "[hex=" + d() + "]";
        } else {
            return "[size=" + this.f12480a.length + " hex=" + a(0, 64).d() + "…]";
        }
    }

    public static f b(String str) {
        if (str == null) {
            throw new IllegalArgumentException("hex == null");
        } else if (str.length() % 2 == 0) {
            byte[] bArr = new byte[str.length() / 2];
            for (int i2 = 0; i2 < bArr.length; i2++) {
                int i3 = i2 * 2;
                bArr[i2] = (byte) ((a(str.charAt(i3)) << 4) + a(str.charAt(i3 + 1)));
            }
            return e(bArr);
        } else {
            throw new IllegalArgumentException("Unexpected hex string: " + str);
        }
    }

    public final int f(f fVar) {
        return a(fVar.e(), 0);
    }

    public final int g(f fVar) {
        return b(fVar.e(), j());
    }

    public final boolean h(f fVar) {
        return a(0, fVar, 0, fVar.j());
    }

    public f c(f fVar) {
        return a(n.HmacSHA1, fVar);
    }

    public f e(f fVar) {
        return a(n.HmacSHA512, fVar);
    }

    public String c() {
        return b.b(this.f12480a);
    }

    public f d(f fVar) {
        return a(n.HmacSHA256, fVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte[] e() {
        return this.f12480a;
    }

    public final int c(byte[] bArr) {
        return b(bArr, j());
    }

    public String d() {
        byte[] bArr = this.f12480a;
        char[] cArr = new char[bArr.length * 2];
        int i2 = 0;
        for (byte b2 : bArr) {
            int i3 = i2 + 1;
            char[] cArr2 = f12478d;
            cArr[i2] = cArr2[(b2 >> 4) & 15];
            i2 = i3 + 1;
            cArr[i3] = cArr2[b2 & 15];
        }
        return new String(cArr);
    }

    public static f a(ByteBuffer byteBuffer) {
        if (byteBuffer != null) {
            byte[] bArr = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr);
            return new f(bArr);
        }
        throw new IllegalArgumentException("data == null");
    }

    public static f a(String str, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("s == null");
        } else if (charset != null) {
            return new f(str.getBytes(charset));
        } else {
            throw new IllegalArgumentException("charset == null");
        }
    }

    public final boolean d(byte[] bArr) {
        return a(0, bArr, 0, bArr.length);
    }

    public f b(int i2) {
        return a(i2, this.f12480a.length);
    }

    public final boolean b(f fVar) {
        return a(j() - fVar.j(), fVar, 0, fVar.j());
    }

    public String a(Charset charset) {
        if (charset != null) {
            return new String(this.f12480a, charset);
        }
        throw new IllegalArgumentException("charset == null");
    }

    public final int b(byte[] bArr) {
        return a(bArr, 0);
    }

    public final int b(f fVar, int i2) {
        return b(fVar.e(), i2);
    }

    private f a(String str, f fVar) {
        try {
            Mac instance = Mac.getInstance(str);
            instance.init(new SecretKeySpec(fVar.m(), str));
            return e(instance.doFinal(this.f12480a));
        } catch (InvalidKeyException e2) {
            throw new IllegalArgumentException(e2);
        } catch (NoSuchAlgorithmException e3) {
            throw new AssertionError(e3);
        }
    }

    public int b(byte[] bArr, int i2) {
        for (int min = Math.min(i2, this.f12480a.length - bArr.length); min >= 0; min--) {
            if (b0.a(this.f12480a, min, bArr, 0, bArr.length)) {
                return min;
            }
        }
        return -1;
    }

    @Nullable
    public static f a(String str) {
        if (str != null) {
            byte[] a2 = b.a(str);
            if (a2 != null) {
                return new f(a2);
            }
            return null;
        }
        throw new IllegalArgumentException("base64 == null");
    }

    private static int a(char c2) {
        if (c2 >= '0' && c2 <= '9') {
            return c2 - '0';
        }
        char c3 = 'a';
        if (c2 < 'a' || c2 > 'f') {
            c3 = 'A';
            if (c2 < 'A' || c2 > 'F') {
                throw new IllegalArgumentException("Unexpected hex digit: " + c2);
            }
        }
        return (c2 - c3) + 10;
    }

    public static f a(InputStream inputStream, int i2) throws IOException {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        } else if (i2 >= 0) {
            byte[] bArr = new byte[i2];
            int i3 = 0;
            while (i3 < i2) {
                int read = inputStream.read(bArr, i3, i2 - i3);
                if (read != -1) {
                    i3 += read;
                } else {
                    throw new EOFException();
                }
            }
            return new f(bArr);
        } else {
            throw new IllegalArgumentException("byteCount < 0: " + i2);
        }
    }

    public f a(int i2, int i3) {
        if (i2 >= 0) {
            byte[] bArr = this.f12480a;
            if (i3 <= bArr.length) {
                int i4 = i3 - i2;
                if (i4 < 0) {
                    throw new IllegalArgumentException("endIndex < beginIndex");
                } else if (i2 == 0 && i3 == bArr.length) {
                    return this;
                } else {
                    byte[] bArr2 = new byte[i4];
                    System.arraycopy(this.f12480a, i2, bArr2, 0, i4);
                    return new f(bArr2);
                }
            } else {
                throw new IllegalArgumentException("endIndex > length(" + this.f12480a.length + ")");
            }
        } else {
            throw new IllegalArgumentException("beginIndex < 0");
        }
    }

    public byte a(int i2) {
        return this.f12480a[i2];
    }

    public ByteBuffer a() {
        return ByteBuffer.wrap(this.f12480a).asReadOnlyBuffer();
    }

    public void a(OutputStream outputStream) throws IOException {
        if (outputStream != null) {
            outputStream.write(this.f12480a);
            return;
        }
        throw new IllegalArgumentException("out == null");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(c cVar) {
        byte[] bArr = this.f12480a;
        cVar.write(bArr, 0, bArr.length);
    }

    public boolean a(int i2, f fVar, int i3, int i4) {
        return fVar.a(i3, this.f12480a, i2, i4);
    }

    public boolean a(int i2, byte[] bArr, int i3, int i4) {
        if (i2 >= 0) {
            byte[] bArr2 = this.f12480a;
            if (i2 <= bArr2.length - i4 && i3 >= 0 && i3 <= bArr.length - i4 && b0.a(bArr2, i2, bArr, i3, i4)) {
                return true;
            }
        }
        return false;
    }

    public final boolean a(byte[] bArr) {
        return a(j() - bArr.length, bArr, 0, bArr.length);
    }

    public final int a(f fVar, int i2) {
        return a(fVar.e(), i2);
    }

    public int a(byte[] bArr, int i2) {
        int length = this.f12480a.length - bArr.length;
        for (int max = Math.max(i2, 0); max <= length; max++) {
            if (b0.a(this.f12480a, max, bArr, 0, bArr.length)) {
                return max;
            }
        }
        return -1;
    }

    /* renamed from: a */
    public int compareTo(f fVar) {
        int j2 = j();
        int j3 = fVar.j();
        int min = Math.min(j2, j3);
        for (int i2 = 0; i2 < min; i2++) {
            int a2 = a(i2) & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT;
            int a3 = fVar.a(i2) & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT;
            if (a2 != a3) {
                return a2 < a3 ? -1 : 1;
            }
        }
        if (j2 == j3) {
            return 0;
        }
        return j2 < j3 ? -1 : 1;
    }

    static int a(String str, int i2) {
        int length = str.length();
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            if (i4 == i2) {
                return i3;
            }
            int codePointAt = str.codePointAt(i3);
            if ((Character.isISOControl(codePointAt) && codePointAt != 10 && codePointAt != 13) || codePointAt == 65533) {
                return -1;
            }
            i4++;
            i3 += Character.charCount(codePointAt);
        }
        return str.length();
    }

    private void a(ObjectInputStream objectInputStream) throws IOException {
        f a2 = a(objectInputStream, objectInputStream.readInt());
        try {
            Field declaredField = f.class.getDeclaredField(a.f1041a);
            declaredField.setAccessible(true);
            declaredField.set(this, a2.f12480a);
        } catch (IllegalAccessException unused) {
            throw new AssertionError();
        } catch (NoSuchFieldException unused2) {
            throw new AssertionError();
        }
    }

    private void a(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(this.f12480a.length);
        objectOutputStream.write(this.f12480a);
    }
}
