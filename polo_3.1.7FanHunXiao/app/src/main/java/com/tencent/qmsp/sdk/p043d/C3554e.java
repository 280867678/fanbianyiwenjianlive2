package com.tencent.qmsp.sdk.p043d;

import android.util.Base64;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.header.internal.MaterialProgressDrawable;
import com.tencent.beacon.pack.JceStruct;
import com.tencent.cos.xml.p039s3.Base64Codec;
import com.tencent.qmsp.sdk.p045f.C3573k;
import com.tencent.smtt.sdk.TbsListener;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* renamed from: com.tencent.qmsp.sdk.d.e */
/* loaded from: classes2.dex */
public class C3554e {

    /* renamed from: a */
    public static final byte[] f10614a = {8, 89, -108, 70, 3, 26, 39, -38, 6, 67, -94, 103, 29, 18, 117, -82, 1, 65, -106, 98, 15, 10, 66, -36, 4, 36, -108, 110, 15, 31, 84, -33, 44, 65, -104, 98, 41, 10, 83, -48, 63, 32, -108, 73, 5, 42, 66, -52, 43, 96, -67, 83, 13, 51, 34, -18, 52, 73, -65, 118, 10, 54, 92, -12, 116, 105, -71, 105, 13, 21, 124, -10, 3, 114, -87, 97, 43, 15, 118, -54, 35, 63, -93, 101, 0, 48, 66, -55, 17, PublicSuffixDatabase.EXCEPTION_MARKER, -22, 108, JceStruct.STRUCT_END, 99, 81, -54, 43, 36, -21, 99, 120, 104, 66, -46, 6, 88, -126, 85, 27, Base64Codec.PAD, PublicSuffixDatabase.EXCEPTION_MARKER, -86, 52, 105, -76, 99, 8, 14, 86, -19, 18, 37, -8, 18, 126, 12, 83, -88, 22, 113, -80, 98, MaterialProgressDrawable.CIRCLE_DIAMETER, 63, 109, -16, 48, 118, -68, 72, 45, 24, 86, -25, 35, 88, -28, 106, 123, PublicSuffixDatabase.EXCEPTION_MARKER, 114, -45, 117, 81, -94, 111, 3, 60, 120, -86, 110, 123, -28, 105, 101, 52, 94, -19, 31, 97, -67, 104, 3, 41, 117, -84, 51, 82, -65, 86, 6, 57, 60, -86, 124, 115, -89, 23, 30, JceStruct.STRUCT_END, 60, -39, 52, 67, -125, 66, 36, 41, 60, -7, 20, 69, -80, 111, 120, 41, 89, -10, 47, 103, -102, 100, 15, 10, 86, -33};

    /* renamed from: b */
    public static final byte[] f10615b = {8, 84, -26, 87, 39, 47, Byte.MAX_VALUE, -49, 22, 81};

    /* renamed from: c */
    public static final byte[] f10616c = {23, 67, -110};

    /* renamed from: com.tencent.qmsp.sdk.d.e$b */
    /* loaded from: classes2.dex */
    public static class C3556b {

        /* renamed from: a */
        public int f10617a;

        /* renamed from: b */
        public int f10618b;

        /* renamed from: c */
        public int f10619c;

        /* renamed from: d */
        public byte[] f10620d;

        public C3556b() {
        }
    }

    /* renamed from: a */
    public static C3556b m12143a(DataInputStream dataInputStream) {
        C3556b bVar = new C3556b();
        try {
            bVar.f10617a = dataInputStream.readInt();
            bVar.f10618b = dataInputStream.readInt();
            bVar.f10619c = dataInputStream.readInt();
            if (bVar.f10619c > 0 && bVar.f10619c <= 256) {
                bVar.f10620d = new byte[bVar.f10619c];
                dataInputStream.read(bVar.f10620d);
                return bVar;
            }
            return null;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static PublicKey m12140a(String str) {
        if (str == null) {
            str = C3573k.m12111a(f10614a);
        }
        try {
            return KeyFactory.getInstance(C3573k.m12111a(f10616c)).generatePublic(new X509EncodedKeySpec(Base64.decode(str, 0)));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static boolean m12142a(DataInputStream dataInputStream, int i, byte[] bArr, PublicKey publicKey) {
        try {
            Signature instance = Signature.getInstance(C3573k.m12111a(f10615b));
            instance.initVerify(publicKey);
            byte[] bArr2 = new byte[8192];
            while (true) {
                int read = i < 8192 ? dataInputStream.read(bArr2, 0, i) : dataInputStream.read(bArr2);
                if (read == 0 || read == -1) {
                    break;
                }
                instance.update(bArr2, 0, read);
                i -= read;
            }
            return instance.verify(bArr);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m12139a(byte[] bArr, byte[] bArr2, PublicKey publicKey) {
        try {
            Signature instance = Signature.getInstance(C3573k.m12111a(f10615b));
            instance.initVerify(publicKey);
            instance.update(bArr);
            return instance.verify(bArr2);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0083, code lost:
        if (r0 == null) goto L_0x008d;
     */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0092 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] m12141a(java.io.File r5, java.lang.String r6) {
        /*
            boolean r0 = r5.exists()
            r1 = 0
            if (r0 != 0) goto L_0x0008
            return r1
        L_0x0008:
            java.io.DataInputStream r0 = new java.io.DataInputStream     // Catch: all -> 0x007c, IOException -> 0x007e
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: all -> 0x007c, IOException -> 0x007e
            r2.<init>(r5)     // Catch: all -> 0x007c, IOException -> 0x007e
            r0.<init>(r2)     // Catch: all -> 0x007c, IOException -> 0x007e
            int r5 = r0.available()     // Catch: IOException -> 0x007a, all -> 0x008e
            r2 = 8
            if (r5 < r2) goto L_0x0071
            r3 = 5242880(0x500000, float:7.34684E-39)
            if (r5 <= r3) goto L_0x001f
            goto L_0x0071
        L_0x001f:
            int r3 = r0.readInt()     // Catch: IOException -> 0x007a, all -> 0x008e
            r4 = 1364419939(0x51536563, float:5.6746193E10)
            if (r3 == r4) goto L_0x0031
            r0.close()     // Catch: IOException -> 0x002c
            goto L_0x0030
        L_0x002c:
            r5 = move-exception
            r5.printStackTrace()
        L_0x0030:
            return r1
        L_0x0031:
            int r3 = r0.readInt()     // Catch: IOException -> 0x007a, all -> 0x008e
            if (r3 <= 0) goto L_0x0068
            r4 = 256(0x100, float:3.59E-43)
            if (r3 > r4) goto L_0x0068
            int r5 = r5 - r2
            if (r3 < r5) goto L_0x003f
            goto L_0x0068
        L_0x003f:
            java.security.PublicKey r6 = m12140a(r6)     // Catch: IOException -> 0x007a, all -> 0x008e
            if (r6 != 0) goto L_0x004e
            r0.close()     // Catch: IOException -> 0x0049
            goto L_0x004d
        L_0x0049:
            r5 = move-exception
            r5.printStackTrace()
        L_0x004d:
            return r1
        L_0x004e:
            byte[] r2 = new byte[r3]     // Catch: IOException -> 0x007a, all -> 0x008e
            int r5 = r5 - r3
            byte[] r5 = new byte[r5]     // Catch: IOException -> 0x007a, all -> 0x008e
            r0.read(r2)     // Catch: IOException -> 0x007a, all -> 0x008e
            r0.read(r5)     // Catch: IOException -> 0x007a, all -> 0x008e
            boolean r6 = m12139a(r5, r2, r6)     // Catch: IOException -> 0x007a, all -> 0x008e
            if (r6 == 0) goto L_0x0085
            r0.close()     // Catch: IOException -> 0x0063
            goto L_0x0067
        L_0x0063:
            r6 = move-exception
            r6.printStackTrace()
        L_0x0067:
            return r5
        L_0x0068:
            r0.close()     // Catch: IOException -> 0x006c
            goto L_0x0070
        L_0x006c:
            r5 = move-exception
            r5.printStackTrace()
        L_0x0070:
            return r1
        L_0x0071:
            r0.close()     // Catch: IOException -> 0x0075
            goto L_0x0079
        L_0x0075:
            r5 = move-exception
            r5.printStackTrace()
        L_0x0079:
            return r1
        L_0x007a:
            r5 = move-exception
            goto L_0x0080
        L_0x007c:
            r5 = move-exception
            goto L_0x0090
        L_0x007e:
            r5 = move-exception
            r0 = r1
        L_0x0080:
            r5.printStackTrace()     // Catch: all -> 0x008e
            if (r0 == 0) goto L_0x008d
        L_0x0085:
            r0.close()     // Catch: IOException -> 0x0089
            goto L_0x008d
        L_0x0089:
            r5 = move-exception
            r5.printStackTrace()
        L_0x008d:
            return r1
        L_0x008e:
            r5 = move-exception
            r1 = r0
        L_0x0090:
            if (r1 == 0) goto L_0x009a
            r1.close()     // Catch: IOException -> 0x0096
            goto L_0x009a
        L_0x0096:
            r6 = move-exception
            r6.printStackTrace()
        L_0x009a:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qmsp.sdk.p043d.C3554e.m12141a(java.io.File, java.lang.String):byte[]");
    }

    /* renamed from: b */
    public static boolean m12138b(File file, String str) {
        Throwable th;
        DataInputStream dataInputStream;
        IOException e;
        if (!file.exists()) {
            return false;
        }
        DataInputStream dataInputStream2 = null;
        try {
            try {
                dataInputStream = new DataInputStream(new FileInputStream(file));
                try {
                    int available = dataInputStream.available();
                    if (available <= 140) {
                        try {
                            dataInputStream.close();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                        return false;
                    }
                    int i = available - TbsListener.ErrorCode.NEEDDOWNLOAD_1;
                    dataInputStream.skipBytes(i);
                    C3556b a = m12143a(dataInputStream);
                    if (a == null) {
                        try {
                            dataInputStream.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                        return false;
                    } else if (a.f10617a != 1364419939) {
                        try {
                            dataInputStream.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                        return false;
                    } else {
                        if (a.f10618b > 0 && a.f10618b <= 5242880) {
                            if (i != a.f10618b) {
                                try {
                                    dataInputStream.close();
                                } catch (IOException e5) {
                                    e5.printStackTrace();
                                }
                                return false;
                            }
                            PublicKey a2 = m12140a(str);
                            if (a2 == null) {
                                try {
                                    dataInputStream.close();
                                } catch (IOException e6) {
                                    e6.printStackTrace();
                                }
                                return false;
                            }
                            DataInputStream dataInputStream3 = new DataInputStream(new FileInputStream(file));
                            try {
                                boolean a3 = m12142a(dataInputStream3, a.f10618b, a.f10620d, a2);
                                try {
                                    dataInputStream.close();
                                } catch (IOException e7) {
                                    e7.printStackTrace();
                                }
                                try {
                                    dataInputStream3.close();
                                } catch (IOException e8) {
                                    e8.printStackTrace();
                                }
                                return a3;
                            } catch (IOException e9) {
                                e = e9;
                                dataInputStream2 = dataInputStream3;
                                e.printStackTrace();
                                if (dataInputStream != null) {
                                    try {
                                        dataInputStream.close();
                                    } catch (IOException e10) {
                                        e10.printStackTrace();
                                    }
                                }
                                if (dataInputStream2 != null) {
                                    try {
                                        dataInputStream2.close();
                                    } catch (IOException e11) {
                                        e11.printStackTrace();
                                    }
                                }
                                return false;
                            } catch (Throwable th2) {
                                th = th2;
                                dataInputStream2 = dataInputStream3;
                                if (dataInputStream != null) {
                                    try {
                                        dataInputStream.close();
                                    } catch (IOException e12) {
                                        e12.printStackTrace();
                                    }
                                }
                                if (dataInputStream2 != null) {
                                    try {
                                        dataInputStream2.close();
                                    } catch (IOException e13) {
                                        e13.printStackTrace();
                                    }
                                }
                                throw th;
                            }
                        }
                        try {
                            dataInputStream.close();
                        } catch (IOException e14) {
                            e14.printStackTrace();
                        }
                        return false;
                    }
                } catch (IOException e15) {
                    e = e15;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e16) {
            e = e16;
            dataInputStream = null;
        } catch (Throwable th4) {
            th = th4;
            dataInputStream = null;
        }
    }
}
