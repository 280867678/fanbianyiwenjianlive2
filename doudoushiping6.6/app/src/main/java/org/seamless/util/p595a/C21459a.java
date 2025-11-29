package org.seamless.util.p595a;

import com.one.cucumber.entity.event.WatchPreEvent;
import com.umeng.commonsdk.proguard.C16075n;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilterInputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamClass;
import java.io.OutputStream;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.eclipse.jetty.http.AbstractC20557o;

/* renamed from: org.seamless.util.a.a */
/* loaded from: classes.dex */
public class C21459a {

    /* renamed from: a */
    public static final int f66290a = 0;

    /* renamed from: b */
    public static final int f66291b = 1;

    /* renamed from: c */
    public static final int f66292c = 0;

    /* renamed from: d */
    public static final int f66293d = 2;

    /* renamed from: e */
    public static final int f66294e = 4;

    /* renamed from: f */
    public static final int f66295f = 8;

    /* renamed from: g */
    public static final int f66296g = 16;

    /* renamed from: h */
    public static final int f66297h = 32;

    /* renamed from: j */
    private static final int f66299j = 76;

    /* renamed from: l */
    private static final byte f66301l = 10;

    /* renamed from: m */
    private static final String f66302m = "US-ASCII";

    /* renamed from: o */
    private static final byte f66304o = -1;

    /* renamed from: i */
    static final /* synthetic */ boolean f66298i = !C21459a.class.desiredAssertionStatus();

    /* renamed from: p */
    private static final byte[] f66305p = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

    /* renamed from: n */
    private static final byte f66303n = -5;

    /* renamed from: k */
    private static final byte f66300k = 61;

    /* renamed from: q */
    private static final byte[] f66306q = {-9, -9, -9, -9, -9, -9, -9, -9, -9, f66303n, f66303n, -9, -9, f66303n, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, f66303n, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, -9, 63, 52, 53, 54, 55, 56, 57, AbstractC20557o.f63714a, AbstractC20557o.f63719f, 60, f66300k, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, C16075n.f50005l, C16075n.f50006m, C16075n.f50007n, 17, 18, 19, WatchPreEvent.NO_CHIOCE, 21, 22, 23, 24, 25, -9, -9, -9, -9, -9, -9, 26, 27, 28, 29, WatchPreEvent.CHIOCE, 31, AbstractC20557o.f63715b, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9};

    /* renamed from: r */
    private static final byte[] f66307r = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

    /* renamed from: s */
    private static final byte[] f66308s = {-9, -9, -9, -9, -9, -9, -9, -9, -9, f66303n, f66303n, -9, -9, f66303n, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, f66303n, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, 52, 53, 54, 55, 56, 57, AbstractC20557o.f63714a, AbstractC20557o.f63719f, 60, f66300k, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, C16075n.f50005l, C16075n.f50006m, C16075n.f50007n, 17, 18, 19, WatchPreEvent.NO_CHIOCE, 21, 22, 23, 24, 25, -9, -9, -9, -9, 63, -9, 26, 27, 28, 29, WatchPreEvent.CHIOCE, 31, AbstractC20557o.f63715b, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9};

    /* renamed from: t */
    private static final byte[] f66309t = {45, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 95, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122};

    /* renamed from: u */
    private static final byte[] f66310u = {-9, -9, -9, -9, -9, -9, -9, -9, -9, f66303n, f66303n, -9, -9, f66303n, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, f66303n, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 0, -9, -9, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, -9, -9, -9, -1, -9, -9, -9, 11, 12, 13, C16075n.f50005l, C16075n.f50006m, C16075n.f50007n, 17, 18, 19, WatchPreEvent.NO_CHIOCE, 21, 22, 23, 24, 25, 26, 27, 28, 29, WatchPreEvent.CHIOCE, 31, AbstractC20557o.f63715b, 33, 34, 35, 36, -9, -9, -9, -9, 37, -9, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, AbstractC20557o.f63714a, AbstractC20557o.f63719f, 60, f66300k, 62, 63, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9};

    /* renamed from: b */
    private static final byte[] m1419b(int i) {
        if ((i & 16) == 16) {
            return f66307r;
        }
        if ((i & 32) == 32) {
            return f66309t;
        }
        return f66305p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static final byte[] m1411c(int i) {
        if ((i & 16) == 16) {
            return f66308s;
        }
        if ((i & 32) == 32) {
            return f66310u;
        }
        return f66306q;
    }

    private C21459a() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static byte[] m1412b(byte[] bArr, byte[] bArr2, int i, int i2) {
        m1414b(bArr2, 0, i, bArr, 0, i2);
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static byte[] m1414b(byte[] bArr, int i, int i2, byte[] bArr2, int i3, int i4) {
        byte[] b = m1419b(i4);
        int i5 = 0;
        int i6 = (i2 > 0 ? (bArr[i] << 24) >>> 8 : 0) | (i2 > 1 ? (bArr[i + 1] << 24) >>> 16 : 0);
        if (i2 > 2) {
            i5 = (bArr[i + 2] << 24) >>> 24;
        }
        int i7 = i6 | i5;
        if (i2 == 1) {
            bArr2[i3] = b[i7 >>> 18];
            bArr2[i3 + 1] = b[(i7 >>> 12) & 63];
            bArr2[i3 + 2] = f66300k;
            bArr2[i3 + 3] = f66300k;
            return bArr2;
        } else if (i2 == 2) {
            bArr2[i3] = b[i7 >>> 18];
            bArr2[i3 + 1] = b[(i7 >>> 12) & 63];
            bArr2[i3 + 2] = b[(i7 >>> 6) & 63];
            bArr2[i3 + 3] = f66300k;
            return bArr2;
        } else if (i2 != 3) {
            return bArr2;
        } else {
            bArr2[i3] = b[i7 >>> 18];
            bArr2[i3 + 1] = b[(i7 >>> 12) & 63];
            bArr2[i3 + 2] = b[(i7 >>> 6) & 63];
            bArr2[i3 + 3] = b[i7 & 63];
            return bArr2;
        }
    }

    /* renamed from: a */
    public static void m1429a(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        byte[] bArr = new byte[3];
        byte[] bArr2 = new byte[4];
        while (byteBuffer.hasRemaining()) {
            int min = Math.min(3, byteBuffer.remaining());
            byteBuffer.get(bArr, 0, min);
            m1412b(bArr2, bArr, min, 0);
            byteBuffer2.put(bArr2);
        }
    }

    /* renamed from: a */
    public static void m1428a(ByteBuffer byteBuffer, CharBuffer charBuffer) {
        byte[] bArr = new byte[3];
        byte[] bArr2 = new byte[4];
        while (byteBuffer.hasRemaining()) {
            int min = Math.min(3, byteBuffer.remaining());
            byteBuffer.get(bArr, 0, min);
            m1412b(bArr2, bArr, min, 0);
            for (int i = 0; i < 4; i++) {
                charBuffer.put((char) (bArr2[i] & 255));
            }
        }
    }

    /* renamed from: a */
    public static String m1435a(Serializable serializable) throws IOException {
        return m1434a(serializable, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* renamed from: a */
    public static String m1434a(Serializable serializable, int i) throws IOException {
        GZIPOutputStream gZIPOutputStream;
        IOException e;
        C21462b bVar;
        ObjectOutputStream objectOutputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        if (serializable != null) {
            ObjectOutputStream objectOutputStream2 = null;
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    bVar = new C21462b(byteArrayOutputStream, i | 1);
                    try {
                        if ((i & 2) != 0) {
                            gZIPOutputStream = new GZIPOutputStream(bVar);
                            try {
                                objectOutputStream2 = new ObjectOutputStream(gZIPOutputStream);
                                gZIPOutputStream = gZIPOutputStream;
                            } catch (IOException e2) {
                                e = e2;
                                objectOutputStream = objectOutputStream2;
                                objectOutputStream2 = byteArrayOutputStream;
                                gZIPOutputStream = gZIPOutputStream;
                                try {
                                    throw e;
                                } catch (Throwable th) {
                                    th = th;
                                    objectOutputStream2 = objectOutputStream;
                                    byteArrayOutputStream = objectOutputStream2;
                                    try {
                                        objectOutputStream2.close();
                                    } catch (Exception unused) {
                                    }
                                    try {
                                        gZIPOutputStream.close();
                                    } catch (Exception unused2) {
                                    }
                                    try {
                                        bVar.close();
                                    } catch (Exception unused3) {
                                    }
                                    try {
                                        byteArrayOutputStream.close();
                                    } catch (Exception unused4) {
                                    }
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                objectOutputStream2.close();
                                gZIPOutputStream.close();
                                bVar.close();
                                byteArrayOutputStream.close();
                                throw th;
                            }
                        } else {
                            objectOutputStream2 = new ObjectOutputStream(bVar);
                            gZIPOutputStream = 0;
                        }
                        objectOutputStream2.writeObject(serializable);
                        try {
                            objectOutputStream2.close();
                        } catch (Exception unused5) {
                        }
                        try {
                            gZIPOutputStream.close();
                        } catch (Exception unused6) {
                        }
                        try {
                            bVar.close();
                        } catch (Exception unused7) {
                        }
                        try {
                            byteArrayOutputStream.close();
                        } catch (Exception unused8) {
                        }
                        try {
                            return new String(byteArrayOutputStream.toByteArray(), "US-ASCII");
                        } catch (UnsupportedEncodingException unused9) {
                            return new String(byteArrayOutputStream.toByteArray());
                        }
                    } catch (IOException e3) {
                        e = e3;
                        ObjectOutputStream objectOutputStream3 = objectOutputStream2;
                        objectOutputStream2 = byteArrayOutputStream;
                        objectOutputStream = objectOutputStream3;
                        gZIPOutputStream = objectOutputStream3;
                    } catch (Throwable th3) {
                        th = th3;
                        gZIPOutputStream = objectOutputStream2;
                    }
                } catch (IOException e4) {
                    e = e4;
                    gZIPOutputStream = 0;
                    bVar = null;
                    objectOutputStream2 = byteArrayOutputStream;
                    objectOutputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    gZIPOutputStream = 0;
                    bVar = null;
                }
            } catch (IOException e5) {
                e = e5;
                gZIPOutputStream = 0;
                objectOutputStream = null;
                bVar = null;
            } catch (Throwable th5) {
                th = th5;
                gZIPOutputStream = 0;
                byteArrayOutputStream = 0;
                bVar = null;
            }
        } else {
            throw new NullPointerException("Cannot serialize a null object.");
        }
    }

    /* renamed from: a */
    public static String m1427a(byte[] bArr) {
        String str;
        try {
            str = m1424a(bArr, 0, bArr.length, 0);
        } catch (IOException e) {
            if (f66298i) {
                str = null;
            } else {
                throw new AssertionError(e.getMessage());
            }
        }
        if (f66298i || str != null) {
            return str;
        }
        throw new AssertionError();
    }

    /* renamed from: a */
    public static String m1426a(byte[] bArr, int i) throws IOException {
        return m1424a(bArr, 0, bArr.length, i);
    }

    /* renamed from: a */
    public static String m1425a(byte[] bArr, int i, int i2) {
        String str;
        try {
            str = m1424a(bArr, i, i2, 0);
        } catch (IOException e) {
            if (f66298i) {
                str = null;
            } else {
                throw new AssertionError(e.getMessage());
            }
        }
        if (f66298i || str != null) {
            return str;
        }
        throw new AssertionError();
    }

    /* renamed from: a */
    public static String m1424a(byte[] bArr, int i, int i2, int i3) throws IOException {
        byte[] b = m1415b(bArr, i, i2, i3);
        try {
            return new String(b, "US-ASCII");
        } catch (UnsupportedEncodingException unused) {
            return new String(b);
        }
    }

    /* renamed from: b */
    public static byte[] m1416b(byte[] bArr) {
        try {
            return m1415b(bArr, 0, bArr.length, 0);
        } catch (IOException e) {
            if (f66298i) {
                return null;
            }
            throw new AssertionError("IOExceptions only come from GZipping, which is turned off: " + e.getMessage());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static byte[] m1415b(byte[] bArr, int i, int i2, int i3) throws IOException {
        GZIPOutputStream gZIPOutputStream;
        C21462b bVar;
        IOException e;
        ByteArrayOutputStream byteArrayOutputStream;
        if (bArr == null) {
            throw new NullPointerException("Cannot serialize a null array.");
        } else if (i < 0) {
            throw new IllegalArgumentException("Cannot have negative offset: " + i);
        } else if (i2 < 0) {
            throw new IllegalArgumentException("Cannot have length offset: " + i2);
        } else if (i + i2 > bArr.length) {
            throw new IllegalArgumentException(String.format("Cannot have offset of %d and length of %d with array of length %d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(bArr.length)));
        } else if ((i3 & 2) != 0) {
            GZIPOutputStream gZIPOutputStream2 = null;
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    bVar = new C21462b(byteArrayOutputStream, i3 | 1);
                    try {
                        gZIPOutputStream = new GZIPOutputStream(bVar);
                    } catch (IOException e2) {
                        e = e2;
                        gZIPOutputStream = null;
                    } catch (Throwable th) {
                        th = th;
                        try {
                            gZIPOutputStream2.close();
                        } catch (Exception unused) {
                        }
                        try {
                            bVar.close();
                        } catch (Exception unused2) {
                        }
                        try {
                            byteArrayOutputStream.close();
                        } catch (Exception unused3) {
                        }
                        throw th;
                    }
                } catch (IOException e3) {
                    e = e3;
                    bVar = null;
                    gZIPOutputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    bVar = null;
                }
            } catch (IOException e4) {
                e = e4;
                bVar = null;
                gZIPOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                byteArrayOutputStream = 0;
                bVar = null;
            }
            try {
                gZIPOutputStream.write(bArr, i, i2);
                gZIPOutputStream.close();
                try {
                    gZIPOutputStream.close();
                } catch (Exception unused4) {
                }
                try {
                    bVar.close();
                } catch (Exception unused5) {
                }
                try {
                    byteArrayOutputStream.close();
                } catch (Exception unused6) {
                }
                return byteArrayOutputStream.toByteArray();
            } catch (IOException e5) {
                e = e5;
                gZIPOutputStream2 = byteArrayOutputStream;
                try {
                    throw e;
                } catch (Throwable th4) {
                    th = th4;
                    byteArrayOutputStream = gZIPOutputStream2;
                    gZIPOutputStream2 = gZIPOutputStream;
                    gZIPOutputStream2.close();
                    bVar.close();
                    byteArrayOutputStream.close();
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
                gZIPOutputStream2 = gZIPOutputStream;
                gZIPOutputStream2.close();
                bVar.close();
                byteArrayOutputStream.close();
                throw th;
            }
        } else {
            boolean z = (i3 & 8) != 0;
            int i4 = ((i2 / 3) * 4) + (i2 % 3 > 0 ? 4 : 0);
            if (z) {
                i4 += i4 / 76;
            }
            byte[] bArr2 = new byte[i4];
            int i5 = i2 - 2;
            int i6 = 0;
            int i7 = 0;
            int i8 = 0;
            while (i6 < i5) {
                m1414b(bArr, i6 + i, 3, bArr2, i7, i3);
                int i9 = i8 + 4;
                if (!z || i9 < 76) {
                    i8 = i9;
                } else {
                    bArr2[i7 + 4] = 10;
                    i7++;
                    i8 = 0;
                }
                i6 += 3;
                i7 += 4;
            }
            if (i6 < i2) {
                m1414b(bArr, i6 + i, i2 - i6, bArr2, i7, i3);
                i7 += 4;
            }
            int i10 = i7;
            if (i10 > bArr2.length - 1) {
                return bArr2;
            }
            byte[] bArr3 = new byte[i10];
            System.arraycopy(bArr2, 0, bArr3, 0, i10);
            return bArr3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static int m1413b(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        int i4;
        int i5;
        if (bArr == null) {
            throw new NullPointerException("Source array was null.");
        } else if (bArr2 == null) {
            throw new NullPointerException("Destination array was null.");
        } else if (i < 0 || (i4 = i + 3) >= bArr.length) {
            throw new IllegalArgumentException(String.format("Source array with length %d cannot have offset of %d and still process four bytes.", Integer.valueOf(bArr.length), Integer.valueOf(i)));
        } else if (i2 < 0 || (i5 = i2 + 2) >= bArr2.length) {
            throw new IllegalArgumentException(String.format("Destination array with length %d cannot have offset of %d and still store three bytes.", Integer.valueOf(bArr2.length), Integer.valueOf(i2)));
        } else {
            byte[] c = m1411c(i3);
            int i6 = i + 2;
            if (bArr[i6] == 61) {
                bArr2[i2] = (byte) ((((c[bArr[i + 1]] & 255) << 12) | ((c[bArr[i]] & 255) << 18)) >>> 16);
                return 1;
            } else if (bArr[i4] == 61) {
                int i7 = ((c[bArr[i6]] & 255) << 6) | ((c[bArr[i + 1]] & 255) << 12) | ((c[bArr[i]] & 255) << 18);
                bArr2[i2] = (byte) (i7 >>> 16);
                bArr2[i2 + 1] = (byte) (i7 >>> 8);
                return 2;
            } else {
                int i8 = (c[bArr[i4]] & 255) | ((c[bArr[i + 1]] & 255) << 12) | ((c[bArr[i]] & 255) << 18) | ((c[bArr[i6]] & 255) << 6);
                bArr2[i2] = (byte) (i8 >> 16);
                bArr2[i2 + 1] = (byte) (i8 >> 8);
                bArr2[i5] = (byte) i8;
                return 3;
            }
        }
    }

    /* renamed from: c */
    public static byte[] m1408c(byte[] bArr) throws IOException {
        return m1407c(bArr, 0, bArr.length, 0);
    }

    /* renamed from: c */
    public static byte[] m1407c(byte[] bArr, int i, int i2, int i3) throws IOException {
        int i4;
        if (bArr == null) {
            throw new NullPointerException("Cannot decode null source array.");
        } else if (i < 0 || (i4 = i + i2) > bArr.length) {
            throw new IllegalArgumentException(String.format("Source array with length %d cannot have offset of %d and process %d bytes.", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
        } else if (i2 == 0) {
            return new byte[0];
        } else {
            if (i2 >= 4) {
                byte[] c = m1411c(i3);
                byte[] bArr2 = new byte[(i2 * 3) / 4];
                byte[] bArr3 = new byte[4];
                int i5 = 0;
                int i6 = 0;
                while (i < i4) {
                    byte b = c[bArr[i] & 255];
                    if (b >= -5) {
                        if (b >= -1) {
                            int i7 = i5 + 1;
                            bArr3[i5] = bArr[i];
                            if (i7 > 3) {
                                i6 += m1413b(bArr3, 0, bArr2, i6, i3);
                                if (bArr[i] == 61) {
                                    break;
                                }
                                i5 = 0;
                            } else {
                                i5 = i7;
                            }
                        }
                        i++;
                    } else {
                        throw new IOException(String.format("Bad Base64 input character decimal %d in array position %d", Integer.valueOf(bArr[i] & 255), Integer.valueOf(i)));
                    }
                }
                byte[] bArr4 = new byte[i6];
                System.arraycopy(bArr2, 0, bArr4, 0, i6);
                return bArr4;
            }
            throw new IllegalArgumentException("Base64-encoded string must have at least four characters, but length specified was " + i2);
        }
    }

    /* renamed from: a */
    public static byte[] m1433a(String str) throws IOException {
        return m1432a(str, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.io.ByteArrayInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.ByteArrayInputStream] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.io.ByteArrayInputStream] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x0059 -> B:64:0x0059). Please submit an issue!!! */
    /* renamed from: a */
    public static byte[] m1432a(String str, int i) throws IOException {
        byte[] bArr;
        ?? length;
        IOException e;
        GZIPInputStream gZIPInputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        if (str != null) {
            try {
                bArr = str.getBytes("US-ASCII");
            } catch (UnsupportedEncodingException unused) {
                bArr = str.getBytes();
            }
            byte[] c = m1407c(bArr, 0, bArr.length, i);
            boolean z = (i & 4) != 0;
            if (c != null && (length = c.length) >= 4 && !z && 35615 == ((c[0] & 255) | ((c[1] << 8) & 65280))) {
                byte[] bArr2 = new byte[2048];
                ByteArrayOutputStream byteArrayOutputStream2 = null;
                r0 = null;
                r0 = null;
                GZIPInputStream gZIPInputStream2 = null;
                try {
                    try {
                        byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            length = new ByteArrayInputStream(c);
                            try {
                                gZIPInputStream = new GZIPInputStream(length);
                                while (true) {
                                    try {
                                        int read = gZIPInputStream.read(bArr2);
                                        if (read < 0) {
                                            break;
                                        }
                                        byteArrayOutputStream.write(bArr2, 0, read);
                                    } catch (IOException e2) {
                                        e = e2;
                                        byteArrayOutputStream2 = byteArrayOutputStream;
                                        length = length;
                                        try {
                                            e.printStackTrace();
                                            byteArrayOutputStream2.close();
                                            gZIPInputStream.close();
                                            length.close();
                                            return c;
                                        } catch (Throwable th) {
                                            th = th;
                                            byteArrayOutputStream = byteArrayOutputStream2;
                                            gZIPInputStream2 = gZIPInputStream;
                                            try {
                                                byteArrayOutputStream.close();
                                            } catch (Exception unused2) {
                                            }
                                            try {
                                                gZIPInputStream2.close();
                                            } catch (Exception unused3) {
                                            }
                                            try {
                                                length.close();
                                            } catch (Exception unused4) {
                                            }
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        gZIPInputStream2 = gZIPInputStream;
                                        byteArrayOutputStream.close();
                                        gZIPInputStream2.close();
                                        length.close();
                                        throw th;
                                    }
                                }
                                c = byteArrayOutputStream.toByteArray();
                                byteArrayOutputStream.close();
                            } catch (IOException e3) {
                                e = e3;
                                gZIPInputStream = null;
                            } catch (Throwable th3) {
                                th = th3;
                                byteArrayOutputStream.close();
                                gZIPInputStream2.close();
                                length.close();
                                throw th;
                            }
                        } catch (IOException e4) {
                            e = e4;
                            length = 0;
                            gZIPInputStream = null;
                        } catch (Throwable th4) {
                            th = th4;
                            length = 0;
                        }
                    } catch (Exception unused5) {
                    }
                } catch (IOException e5) {
                    e = e5;
                    length = 0;
                    gZIPInputStream = null;
                } catch (Throwable th5) {
                    th = th5;
                    byteArrayOutputStream = null;
                    length = 0;
                }
                try {
                    gZIPInputStream.close();
                } catch (Exception unused6) {
                }
                try {
                    length.close();
                } catch (Exception unused7) {
                }
            }
            return c;
        }
        throw new NullPointerException("Input string was null.");
    }

    /* renamed from: b */
    public static Object m1418b(String str) throws IOException, ClassNotFoundException {
        return m1431a(str, 0, (ClassLoader) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.ObjectInputStream] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* renamed from: a */
    public static Object m1431a(String str, int i, final ClassLoader classLoader) throws IOException, ClassNotFoundException {
        Throwable th;
        ByteArrayInputStream byteArrayInputStream;
        IOException e;
        ClassNotFoundException e2;
        ObjectInputStream objectInputStream;
        byte[] a = m1432a(str, i);
        ObjectInputStream objectInputStream2 = 0;
        objectInputStream2 = 0;
        objectInputStream2 = null;
        objectInputStream2 = null;
        try {
            try {
                byteArrayInputStream = new ByteArrayInputStream(a);
            } catch (Throwable th2) {
                th = th2;
                byteArrayInputStream = null;
                objectInputStream2 = classLoader;
            }
            try {
                if (classLoader == null) {
                    objectInputStream = new ObjectInputStream(byteArrayInputStream);
                } else {
                    objectInputStream = new ObjectInputStream(byteArrayInputStream) { // from class: org.seamless.util.a.a.1
                        @Override // java.io.ObjectInputStream
                        public Class<?> resolveClass(ObjectStreamClass objectStreamClass) throws IOException, ClassNotFoundException {
                            Class<?> cls = Class.forName(objectStreamClass.getName(), false, classLoader);
                            return cls == null ? super.resolveClass(objectStreamClass) : cls;
                        }
                    };
                }
                objectInputStream2 = objectInputStream;
                Object readObject = objectInputStream2.readObject();
                try {
                    byteArrayInputStream.close();
                } catch (Exception unused) {
                }
                try {
                    objectInputStream2.close();
                } catch (Exception unused2) {
                }
                return readObject;
            } catch (IOException e3) {
                e = e3;
                throw e;
            } catch (ClassNotFoundException e4) {
                e2 = e4;
                throw e2;
            } catch (Throwable th3) {
                th = th3;
                try {
                    byteArrayInputStream.close();
                } catch (Exception unused3) {
                }
                try {
                    objectInputStream2.close();
                } catch (Exception unused4) {
                }
                throw th;
            }
        } catch (IOException e5) {
            e = e5;
        } catch (ClassNotFoundException e6) {
            e2 = e6;
        } catch (Throwable th4) {
            th = th4;
            byteArrayInputStream = null;
        }
    }

    /* renamed from: a */
    public static void m1421a(byte[] bArr, String str) throws IOException {
        Throwable th;
        C21462b bVar;
        if (bArr != null) {
            C21462b bVar2 = null;
            try {
                try {
                    bVar = new C21462b(new FileOutputStream(str), 1);
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    bVar.write(bArr);
                    try {
                        bVar.close();
                    } catch (Exception unused) {
                    }
                } catch (IOException e) {
                } catch (Throwable th3) {
                    th = th3;
                    bVar2 = bVar;
                    try {
                        bVar2.close();
                    } catch (Exception unused2) {
                    }
                    throw th;
                }
            } catch (IOException e2) {
                throw e2;
            }
        } else {
            throw new NullPointerException("Data to encode was null.");
        }
    }

    /* renamed from: a */
    public static void m1430a(String str, String str2) throws IOException {
        Throwable th;
        C21462b bVar;
        C21462b bVar2 = null;
        try {
            try {
                bVar = new C21462b(new FileOutputStream(str2), 0);
            } catch (IOException e) {
                throw e;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            bVar.write(str.getBytes("US-ASCII"));
            try {
                bVar.close();
            } catch (Exception unused) {
            }
        } catch (IOException e2) {
        } catch (Throwable th3) {
            th = th3;
            bVar2 = bVar;
            try {
                bVar2.close();
            } catch (Exception unused2) {
            }
            throw th;
        }
    }

    /* renamed from: c */
    public static byte[] m1410c(String str) throws IOException {
        Throwable th;
        C21461a aVar = null;
        try {
            try {
                File file = new File(str);
                if (file.length() <= 2147483647L) {
                    byte[] bArr = new byte[(int) file.length()];
                    C21461a aVar2 = new C21461a(new BufferedInputStream(new FileInputStream(file)), 0);
                    int i = 0;
                    while (true) {
                        try {
                            int read = aVar2.read(bArr, i, 4096);
                            if (read < 0) {
                                break;
                            }
                            i += read;
                        } catch (IOException e) {
                            throw e;
                        } catch (Throwable th2) {
                            th = th2;
                            aVar = aVar2;
                            try {
                                aVar.close();
                            } catch (Exception unused) {
                            }
                            throw th;
                        }
                    }
                    byte[] bArr2 = new byte[i];
                    System.arraycopy(bArr, 0, bArr2, 0, i);
                    try {
                        aVar2.close();
                    } catch (Exception unused2) {
                    }
                    return bArr2;
                }
                throw new IOException("File is too big for this convenience method (" + file.length() + " bytes).");
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e2) {
            throw e2;
        }
    }

    /* renamed from: d */
    public static String m1406d(String str) throws IOException {
        Throwable th;
        C21461a aVar = null;
        try {
            try {
                File file = new File(str);
                double length = file.length();
                Double.isNaN(length);
                byte[] bArr = new byte[Math.max((int) ((length * 1.4d) + 1.0d), 40)];
                C21461a aVar2 = new C21461a(new BufferedInputStream(new FileInputStream(file)), 1);
                int i = 0;
                while (true) {
                    try {
                        int read = aVar2.read(bArr, i, 4096);
                        if (read < 0) {
                            break;
                        }
                        i += read;
                    } catch (IOException e) {
                        throw e;
                    } catch (Throwable th2) {
                        th = th2;
                        aVar = aVar2;
                        try {
                            aVar.close();
                        } catch (Exception unused) {
                        }
                        throw th;
                    }
                }
                String str2 = new String(bArr, 0, i, "US-ASCII");
                try {
                    aVar2.close();
                } catch (Exception unused2) {
                }
                return str2;
            } catch (IOException e2) {
                throw e2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: b */
    public static void m1417b(String str, String str2) throws IOException {
        Throwable th;
        BufferedOutputStream bufferedOutputStream;
        String d = m1406d(str);
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            try {
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(str2));
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                bufferedOutputStream.write(d.getBytes("US-ASCII"));
                try {
                    bufferedOutputStream.close();
                } catch (Exception unused) {
                }
            } catch (IOException e) {
            } catch (Throwable th3) {
                th = th3;
                bufferedOutputStream2 = bufferedOutputStream;
                try {
                    bufferedOutputStream2.close();
                } catch (Exception unused2) {
                }
                throw th;
            }
        } catch (IOException e2) {
            throw e2;
        }
    }

    /* renamed from: c */
    public static void m1409c(String str, String str2) throws IOException {
        Throwable th;
        BufferedOutputStream bufferedOutputStream;
        byte[] c = m1410c(str);
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            try {
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(str2));
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                bufferedOutputStream.write(c);
                try {
                    bufferedOutputStream.close();
                } catch (Exception unused) {
                }
            } catch (IOException e) {
            } catch (Throwable th3) {
                th = th3;
                bufferedOutputStream2 = bufferedOutputStream;
                try {
                    bufferedOutputStream2.close();
                } catch (Exception unused2) {
                }
                throw th;
            }
        } catch (IOException e2) {
            throw e2;
        }
    }

    /* renamed from: org.seamless.util.a.a$a */
    /* loaded from: classes.dex */
    public static class C21461a extends FilterInputStream {

        /* renamed from: a */
        private boolean f66312a;

        /* renamed from: b */
        private int f66313b;

        /* renamed from: c */
        private byte[] f66314c;

        /* renamed from: d */
        private int f66315d;

        /* renamed from: e */
        private int f66316e;

        /* renamed from: f */
        private int f66317f;

        /* renamed from: g */
        private boolean f66318g;

        /* renamed from: h */
        private int f66319h;

        /* renamed from: i */
        private byte[] f66320i;

        public C21461a(InputStream inputStream) {
            this(inputStream, 0);
        }

        public C21461a(InputStream inputStream, int i) {
            super(inputStream);
            this.f66319h = i;
            boolean z = true;
            this.f66318g = (i & 8) > 0;
            this.f66312a = (i & 1) <= 0 ? false : z;
            this.f66315d = this.f66312a ? 4 : 3;
            this.f66314c = new byte[this.f66315d];
            this.f66313b = -1;
            this.f66317f = 0;
            this.f66320i = C21459a.m1411c(i);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws IOException {
            int read;
            if (this.f66313b < 0) {
                if (this.f66312a) {
                    byte[] bArr = new byte[3];
                    int i = 0;
                    for (int i2 = 0; i2 < 3; i2++) {
                        int read2 = this.in.read();
                        if (read2 < 0) {
                            break;
                        }
                        bArr[i2] = (byte) read2;
                        i++;
                    }
                    if (i <= 0) {
                        return -1;
                    }
                    C21459a.m1414b(bArr, 0, i, this.f66314c, 0, this.f66319h);
                    this.f66313b = 0;
                    this.f66316e = 4;
                } else {
                    byte[] bArr2 = new byte[4];
                    int i3 = 0;
                    while (i3 < 4) {
                        do {
                            read = this.in.read();
                            if (read < 0) {
                                break;
                            }
                        } while (this.f66320i[read & 127] <= -5);
                        if (read < 0) {
                            break;
                        }
                        bArr2[i3] = (byte) read;
                        i3++;
                    }
                    if (i3 == 4) {
                        this.f66316e = C21459a.m1413b(bArr2, 0, this.f66314c, 0, this.f66319h);
                        this.f66313b = 0;
                    } else if (i3 == 0) {
                        return -1;
                    } else {
                        throw new IOException("Improperly padded Base64 input.");
                    }
                }
            }
            int i4 = this.f66313b;
            if (i4 < 0) {
                throw new IOException("Error in Base64 code reading stream.");
            } else if (i4 >= this.f66316e) {
                return -1;
            } else {
                if (!this.f66312a || !this.f66318g || this.f66317f < 76) {
                    this.f66317f++;
                    byte[] bArr3 = this.f66314c;
                    int i5 = this.f66313b;
                    this.f66313b = i5 + 1;
                    byte b = bArr3[i5];
                    if (this.f66313b >= this.f66315d) {
                        this.f66313b = -1;
                    }
                    return b & 255;
                }
                this.f66317f = 0;
                return 10;
            }
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            int i3 = 0;
            while (true) {
                if (i3 >= i2) {
                    break;
                }
                int read = read();
                if (read >= 0) {
                    bArr[i + i3] = (byte) read;
                    i3++;
                } else if (i3 == 0) {
                    return -1;
                }
            }
            return i3;
        }
    }

    /* renamed from: org.seamless.util.a.a$b */
    /* loaded from: classes.dex */
    public static class C21462b extends FilterOutputStream {

        /* renamed from: a */
        private boolean f66321a;

        /* renamed from: b */
        private int f66322b;

        /* renamed from: c */
        private byte[] f66323c;

        /* renamed from: d */
        private int f66324d;

        /* renamed from: e */
        private int f66325e;

        /* renamed from: f */
        private boolean f66326f;

        /* renamed from: g */
        private byte[] f66327g;

        /* renamed from: h */
        private boolean f66328h;

        /* renamed from: i */
        private int f66329i;

        /* renamed from: j */
        private byte[] f66330j;

        public C21462b(OutputStream outputStream) {
            this(outputStream, 1);
        }

        public C21462b(OutputStream outputStream, int i) {
            super(outputStream);
            boolean z = true;
            this.f66326f = (i & 8) != 0;
            this.f66321a = (i & 1) == 0 ? false : z;
            this.f66324d = this.f66321a ? 3 : 4;
            this.f66323c = new byte[this.f66324d];
            this.f66322b = 0;
            this.f66325e = 0;
            this.f66328h = false;
            this.f66327g = new byte[4];
            this.f66329i = i;
            this.f66330j = C21459a.m1411c(i);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(int i) throws IOException {
            if (this.f66328h) {
                this.out.write(i);
            } else if (this.f66321a) {
                byte[] bArr = this.f66323c;
                int i2 = this.f66322b;
                this.f66322b = i2 + 1;
                bArr[i2] = (byte) i;
                if (this.f66322b >= this.f66324d) {
                    this.out.write(C21459a.m1412b(this.f66327g, this.f66323c, this.f66324d, this.f66329i));
                    this.f66325e += 4;
                    if (this.f66326f && this.f66325e >= 76) {
                        this.out.write(10);
                        this.f66325e = 0;
                    }
                    this.f66322b = 0;
                }
            } else {
                byte[] bArr2 = this.f66330j;
                int i3 = i & 127;
                if (bArr2[i3] > -5) {
                    byte[] bArr3 = this.f66323c;
                    int i4 = this.f66322b;
                    this.f66322b = i4 + 1;
                    bArr3[i4] = (byte) i;
                    if (this.f66322b >= this.f66324d) {
                        this.out.write(this.f66327g, 0, C21459a.m1413b(bArr3, 0, this.f66327g, 0, this.f66329i));
                        this.f66322b = 0;
                    }
                } else if (bArr2[i3] != -5) {
                    throw new IOException("Invalid character in Base64 data.");
                }
            }
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
            if (this.f66328h) {
                this.out.write(bArr, i, i2);
                return;
            }
            for (int i3 = 0; i3 < i2; i3++) {
                write(bArr[i + i3]);
            }
        }

        /* renamed from: a */
        public void m1402a() throws IOException {
            if (this.f66322b <= 0) {
                return;
            }
            if (this.f66321a) {
                this.out.write(C21459a.m1412b(this.f66327g, this.f66323c, this.f66322b, this.f66329i));
                this.f66322b = 0;
                return;
            }
            throw new IOException("Base64 input not properly padded.");
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            m1402a();
            super.close();
            this.f66323c = null;
            this.out = null;
        }

        /* renamed from: b */
        public void m1401b() throws IOException {
            m1402a();
            this.f66328h = true;
        }

        /* renamed from: c */
        public void m1400c() {
            this.f66328h = false;
        }
    }

    /* renamed from: d */
    public static byte[] m1405d(byte[] bArr) {
        return m1427a(bArr).getBytes();
    }

    /* renamed from: e */
    public static String m1404e(String str) {
        return m1427a(str.getBytes());
    }

    /* renamed from: f */
    public static String m1403f(String str) {
        try {
            return new String(m1433a(str));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
