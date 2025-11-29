package okhttp3.internal.publicsuffix;

import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;
import g.k0.c;
import h.e;
import h.l;
import h.p;
import i.c.f;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class PublicSuffixDatabase {
    public static final String PUBLIC_SUFFIX_RESOURCE = "publicsuffixes.gz";

    /* renamed from: h  reason: collision with root package name */
    private static final byte f13124h = 33;

    /* renamed from: a  reason: collision with root package name */
    private final AtomicBoolean f13126a = new AtomicBoolean(false);

    /* renamed from: b  reason: collision with root package name */
    private final CountDownLatch f13127b = new CountDownLatch(1);

    /* renamed from: c  reason: collision with root package name */
    private byte[] f13128c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f13129d;

    /* renamed from: e  reason: collision with root package name */
    private static final byte[] f13121e = {42};

    /* renamed from: f  reason: collision with root package name */
    private static final String[] f13122f = new String[0];

    /* renamed from: g  reason: collision with root package name */
    private static final String[] f13123g = {f.ANY_MARKER};

    /* renamed from: i  reason: collision with root package name */
    private static final PublicSuffixDatabase f13125i = new PublicSuffixDatabase();

    public static PublicSuffixDatabase a() {
        return f13125i;
    }

    private void b() throws IOException {
        InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream(PUBLIC_SUFFIX_RESOURCE);
        if (resourceAsStream != null) {
            e a2 = p.a(new l(p.a(resourceAsStream)));
            try {
                byte[] bArr = new byte[a2.readInt()];
                a2.readFully(bArr);
                byte[] bArr2 = new byte[a2.readInt()];
                a2.readFully(bArr2);
                synchronized (this) {
                    this.f13128c = bArr;
                    this.f13129d = bArr2;
                }
                this.f13127b.countDown();
            } finally {
                c.a(a2);
            }
        }
    }

    private void c() {
        boolean z = false;
        while (true) {
            try {
                try {
                    b();
                    break;
                } catch (InterruptedIOException unused) {
                    Thread.interrupted();
                    z = true;
                } catch (IOException e2) {
                    g.k0.m.f.d().a(5, "Failed to read public suffix list", e2);
                    if (z) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                    return;
                }
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public String a(String str) {
        int i2;
        int i3;
        if (str != null) {
            String[] split = IDN.toUnicode(str).split("\\.");
            String[] a2 = a(split);
            if (split.length == a2.length && a2[0].charAt(0) != '!') {
                return null;
            }
            if (a2[0].charAt(0) == '!') {
                i3 = split.length;
                i2 = a2.length;
            } else {
                i3 = split.length;
                i2 = a2.length + 1;
            }
            StringBuilder sb = new StringBuilder();
            String[] split2 = str.split("\\.");
            for (int i4 = i3 - i2; i4 < split2.length; i4++) {
                sb.append(split2[i4]);
                sb.append('.');
            }
            sb.deleteCharAt(sb.length() - 1);
            return sb.toString();
        }
        throw new NullPointerException("domain == null");
    }

    private String[] a(String[] strArr) {
        String str;
        String str2;
        String str3;
        String[] strArr2;
        String[] strArr3;
        if (this.f13126a.get() || !this.f13126a.compareAndSet(false, true)) {
            try {
                this.f13127b.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            c();
        }
        synchronized (this) {
            if (this.f13128c == null) {
                throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.");
            }
        }
        byte[][] bArr = new byte[strArr.length];
        for (int i2 = 0; i2 < strArr.length; i2++) {
            bArr[i2] = strArr[i2].getBytes(c.UTF_8);
        }
        int i3 = 0;
        while (true) {
            if (i3 >= bArr.length) {
                str = null;
                break;
            }
            str = a(this.f13128c, bArr, i3);
            if (str != null) {
                break;
            }
            i3++;
        }
        if (bArr.length > 1) {
            byte[][] bArr2 = (byte[][]) bArr.clone();
            for (int i4 = 0; i4 < bArr2.length - 1; i4++) {
                bArr2[i4] = f13121e;
                str2 = a(this.f13128c, bArr2, i4);
                if (str2 != null) {
                    break;
                }
            }
        }
        str2 = null;
        if (str2 != null) {
            for (int i5 = 0; i5 < bArr.length - 1; i5++) {
                str3 = a(this.f13129d, bArr, i5);
                if (str3 != null) {
                    break;
                }
            }
        }
        str3 = null;
        if (str3 != null) {
            return ("!" + str3).split("\\.");
        } else if (str == null && str2 == null) {
            return f13123g;
        } else {
            if (str != null) {
                strArr2 = str.split("\\.");
            } else {
                strArr2 = f13122f;
            }
            if (str2 != null) {
                strArr3 = str2.split("\\.");
            } else {
                strArr3 = f13122f;
            }
            return strArr2.length > strArr3.length ? strArr2 : strArr3;
        }
    }

    private static String a(byte[] bArr, byte[][] bArr2, int i2) {
        int i3;
        int i4;
        int i5;
        int length = bArr.length;
        int i6 = 0;
        while (i6 < length) {
            int i7 = (i6 + length) / 2;
            while (i7 > -1 && bArr[i7] != 10) {
                i7--;
            }
            int i8 = i7 + 1;
            int i9 = 1;
            while (true) {
                i3 = i8 + i9;
                if (bArr[i3] == 10) {
                    break;
                }
                i9++;
            }
            int i10 = i3 - i8;
            int i11 = i2;
            boolean z = false;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                if (z) {
                    z = false;
                    i4 = 46;
                } else {
                    i4 = bArr2[i11][i12] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT;
                }
                i5 = i4 - (bArr[i8 + i13] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT);
                if (i5 == 0) {
                    i13++;
                    i12++;
                    if (i13 == i10) {
                        break;
                    } else if (bArr2[i11].length == i12) {
                        if (i11 == bArr2.length - 1) {
                            break;
                        }
                        i11++;
                        z = true;
                        i12 = -1;
                    }
                } else {
                    break;
                }
            }
            if (i5 >= 0) {
                if (i5 <= 0) {
                    int i14 = i10 - i13;
                    int length2 = bArr2[i11].length - i12;
                    while (true) {
                        i11++;
                        if (i11 >= bArr2.length) {
                            break;
                        }
                        length2 += bArr2[i11].length;
                    }
                    if (length2 >= i14) {
                        if (length2 <= i14) {
                            return new String(bArr, i8, i10, c.UTF_8);
                        }
                    }
                }
                i6 = i3 + 1;
            }
            length = i8 - 1;
        }
        return null;
    }

    void a(byte[] bArr, byte[] bArr2) {
        this.f13128c = bArr;
        this.f13129d = bArr2;
        this.f13126a.set(true);
        this.f13127b.countDown();
    }
}
