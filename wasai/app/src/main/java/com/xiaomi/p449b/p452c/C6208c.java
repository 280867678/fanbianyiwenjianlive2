package com.xiaomi.p449b.p452c;

import android.content.Context;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.util.Base64;
import com.amap.api.fence.GeoFence;
import com.autonavi.amap.mapcore.tools.GLMapStaticValue;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.p449b.p450a.C6192b;
import com.xiaomi.p449b.p450a.C6194d;
import com.xiaomi.p449b.p451b.C6197b;
import com.xiaomi.push.C6296ac;
import com.xiaomi.push.C6347bm;
import com.xiaomi.push.C6351bq;
import com.xiaomi.push.C6537h;
import com.xiaomi.push.C6754y;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* renamed from: com.xiaomi.b.c.c */
/* loaded from: classes2.dex */
public class C6208c implements AbstractC6206a {

    /* renamed from: a */
    protected Context f23794a;

    /* renamed from: a */
    private HashMap<String, ArrayList<C6194d>> f23795a;

    public C6208c(Context context) {
        m3100a(context);
    }

    /* renamed from: a */
    public static String m3099a(C6194d dVar) {
        return String.valueOf(dVar.f23769e);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0062, code lost:
        r8 = "eventData read from cache file failed cause lengthBuffer < 1 || lengthBuffer > 4K";
        r4 = r4;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.util.List<java.lang.String> m3097a(java.lang.String r8) {
        /*
            r7 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 4
            byte[] r2 = new byte[r1]
            byte[] r3 = new byte[r1]
            r4 = 0
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch: all -> 0x006e, Exception -> 0x0071
            java.io.File r6 = new java.io.File     // Catch: all -> 0x006e, Exception -> 0x0071
            r6.<init>(r8)     // Catch: all -> 0x006e, Exception -> 0x0071
            r5.<init>(r6)     // Catch: all -> 0x006e, Exception -> 0x0071
        L_0x0015:
            int r8 = r5.read(r2)     // Catch: all -> 0x0069, Exception -> 0x006b
            r4 = -1
            if (r8 != r4) goto L_0x001d
            goto L_0x0065
        L_0x001d:
            if (r8 == r1) goto L_0x0025
            java.lang.String r8 = "eventData read from cache file failed because magicNumber error"
        L_0x0021:
            com.xiaomi.p446a.p447a.p448a.AbstractC6188c.m3163d(r8)     // Catch: all -> 0x0069, Exception -> 0x006b
            goto L_0x0065
        L_0x0025:
            int r8 = com.xiaomi.push.C6296ac.m2695a(r2)     // Catch: all -> 0x0069, Exception -> 0x006b
            r6 = -573785174(0xffffffffddccbbaa, float:-1.84407149E18)
            if (r8 == r6) goto L_0x0031
            java.lang.String r8 = "eventData read from cache file failed because magicNumber error"
            goto L_0x0021
        L_0x0031:
            int r8 = r5.read(r3)     // Catch: all -> 0x0069, Exception -> 0x006b
            if (r8 != r4) goto L_0x0038
            goto L_0x0065
        L_0x0038:
            if (r8 == r1) goto L_0x003d
            java.lang.String r8 = "eventData read from cache file failed cause lengthBuffer error"
            goto L_0x0021
        L_0x003d:
            int r8 = com.xiaomi.push.C6296ac.m2695a(r3)     // Catch: all -> 0x0069, Exception -> 0x006b
            r4 = 1
            if (r8 < r4) goto L_0x0062
            r4 = 4096(0x1000, float:5.74E-42)
            if (r8 <= r4) goto L_0x0049
            goto L_0x0062
        L_0x0049:
            byte[] r4 = new byte[r8]     // Catch: all -> 0x0069, Exception -> 0x006b
            int r6 = r5.read(r4)     // Catch: all -> 0x0069, Exception -> 0x006b
            if (r6 == r8) goto L_0x0054
            java.lang.String r8 = "eventData read from cache file failed cause buffer size not equal length"
            goto L_0x0021
        L_0x0054:
            java.lang.String r8 = r7.bytesToString(r4)     // Catch: all -> 0x0069, Exception -> 0x006b
            boolean r4 = android.text.TextUtils.isEmpty(r8)     // Catch: all -> 0x0069, Exception -> 0x006b
            if (r4 != 0) goto L_0x0015
            r0.add(r8)     // Catch: all -> 0x0069, Exception -> 0x006b
            goto L_0x0015
        L_0x0062:
            java.lang.String r8 = "eventData read from cache file failed cause lengthBuffer < 1 || lengthBuffer > 4K"
            goto L_0x0021
        L_0x0065:
            com.xiaomi.push.C6754y.m407a(r5)
            goto L_0x0078
        L_0x0069:
            r8 = move-exception
            goto L_0x0079
        L_0x006b:
            r8 = move-exception
            r4 = r5
            goto L_0x0072
        L_0x006e:
            r8 = move-exception
            r5 = r4
            goto L_0x0079
        L_0x0071:
            r8 = move-exception
        L_0x0072:
            com.xiaomi.p446a.p447a.p448a.AbstractC6188c.m3170a(r8)     // Catch: all -> 0x006e
            com.xiaomi.push.C6754y.m407a(r4)
        L_0x0078:
            return r0
        L_0x0079:
            com.xiaomi.push.C6754y.m407a(r5)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.p449b.p452c.C6208c.m3097a(java.lang.String):java.util.List");
    }

    /* renamed from: a */
    private void m3098a(RandomAccessFile randomAccessFile, FileLock fileLock) {
        if (fileLock != null && fileLock.isValid()) {
            try {
                fileLock.release();
            } catch (IOException e) {
                AbstractC6188c.m3170a(e);
            }
        }
        C6754y.m407a(randomAccessFile);
    }

    /* renamed from: a */
    private void m3096a(String str, String str2) {
        C6197b a = C6197b.m3125a(this.f23794a);
        C6192b a2 = a.m3126a(GLMapStaticValue.AM_PARAMETERNAME_NETWORK, "24:" + str + "," + str2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(a2.mo3133b());
        mo2056a(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.nio.channels.FileLock] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* renamed from: a */
    private C6194d[] m3094a(C6194d[] dVarArr) {
        Throwable th;
        Closeable closeable;
        RandomAccessFile randomAccessFile;
        BufferedOutputStream bufferedOutputStream;
        Exception e;
        String b = m3093b(dVarArr[0]);
        FileLock isEmpty = TextUtils.isEmpty(b);
        try {
            if (isEmpty != 0) {
                return null;
            }
            try {
                File file = new File(b + ".lock");
                C6754y.m404a(file);
                randomAccessFile = new RandomAccessFile(file, "rw");
                try {
                    isEmpty = randomAccessFile.getChannel().lock();
                } catch (Exception e2) {
                    e = e2;
                    isEmpty = 0;
                    bufferedOutputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    isEmpty = 0;
                    closeable = null;
                }
            } catch (Exception e3) {
                e = e3;
                isEmpty = 0;
                randomAccessFile = null;
                bufferedOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                isEmpty = 0;
                randomAccessFile = null;
                closeable = null;
            }
            try {
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(new File(b), true));
                try {
                    int i = 0;
                    for (C6194d dVar : dVarArr) {
                        if (dVar != null) {
                            byte[] stringToBytes = stringToBytes(dVar.mo3133b());
                            if (stringToBytes != null && stringToBytes.length >= 1 && stringToBytes.length <= 4096) {
                                if (!C6351bq.m2501a(this.f23794a, b)) {
                                    int length = dVarArr.length - i;
                                    C6194d[] dVarArr2 = new C6194d[length];
                                    System.arraycopy(dVarArr, i, dVarArr2, 0, length);
                                    C6754y.m407a(bufferedOutputStream);
                                    m3098a(randomAccessFile, (FileLock) isEmpty);
                                    return dVarArr2;
                                }
                                bufferedOutputStream.write(C6296ac.m2696a(-573785174));
                                bufferedOutputStream.write(C6296ac.m2696a(stringToBytes.length));
                                bufferedOutputStream.write(stringToBytes);
                                bufferedOutputStream.flush();
                                i++;
                            }
                            AbstractC6188c.m3163d("event data throw a invalid item ");
                        }
                    }
                } catch (Exception e4) {
                    e = e4;
                    AbstractC6188c.m3171a("event data write to cache file failed cause exception", e);
                    C6754y.m407a(bufferedOutputStream);
                    m3098a(randomAccessFile, isEmpty);
                    return null;
                }
            } catch (Exception e5) {
                e = e5;
                bufferedOutputStream = null;
            } catch (Throwable th4) {
                th = th4;
                closeable = null;
                C6754y.m407a(closeable);
                m3098a(randomAccessFile, isEmpty);
                throw th;
            }
            C6754y.m407a(bufferedOutputStream);
            m3098a(randomAccessFile, isEmpty);
            return null;
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* renamed from: b */
    private String m3093b(C6194d dVar) {
        File externalFilesDir = this.f23794a.getExternalFilesDir(GeoFence.BUNDLE_KEY_FENCESTATUS);
        String a = m3099a(dVar);
        if (externalFilesDir == null) {
            return null;
        }
        String str = externalFilesDir.getAbsolutePath() + File.separator + a;
        for (int i = 0; i < 100; i++) {
            String str2 = str + i;
            if (C6351bq.m2501a(this.f23794a, str2)) {
                return str2;
            }
        }
        return null;
    }

    @Override // com.xiaomi.p449b.p452c.AbstractC6210e
    /* renamed from: a */
    public void mo3088a() {
        Throwable th;
        Exception e;
        RandomAccessFile randomAccessFile;
        C6351bq.m2499a(this.f23794a, GeoFence.BUNDLE_KEY_FENCESTATUS, "eventUploading");
        File[] a = C6351bq.m2500a(this.f23794a, "eventUploading");
        if (a != null && a.length > 0) {
            FileLock fileLock = null;
            RandomAccessFile randomAccessFile2 = null;
            File file = null;
            for (File file2 : a) {
                if (file2 == null) {
                    if (fileLock != null && fileLock.isValid()) {
                        try {
                            fileLock.release();
                        } catch (IOException e2) {
                            AbstractC6188c.m3170a(e2);
                        }
                    }
                    C6754y.m407a(randomAccessFile2);
                    if (file == null) {
                    }
                    file.delete();
                } else {
                    try {
                        try {
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Exception e3) {
                        e = e3;
                    }
                    if (file2.length() > 5242880) {
                        AbstractC6188c.m3163d("eventData read from cache file failed because " + file2.getName() + " is too big, length " + file2.length());
                        m3096a(file2.getName(), Formatter.formatFileSize(this.f23794a, file2.length()));
                        file2.delete();
                        if (fileLock != null && fileLock.isValid()) {
                            try {
                                fileLock.release();
                            } catch (IOException e4) {
                                AbstractC6188c.m3170a(e4);
                            }
                        }
                        C6754y.m407a(randomAccessFile2);
                        if (file == null) {
                        }
                        file.delete();
                    } else {
                        String absolutePath = file2.getAbsolutePath();
                        File file3 = new File(absolutePath + ".lock");
                        try {
                            C6754y.m404a(file3);
                            randomAccessFile = new RandomAccessFile(file3, "rw");
                        } catch (Exception e5) {
                            e = e5;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                        try {
                            fileLock = randomAccessFile.getChannel().lock();
                            mo2056a(m3097a(absolutePath));
                            file2.delete();
                            if (fileLock != null && fileLock.isValid()) {
                                try {
                                    fileLock.release();
                                } catch (IOException e6) {
                                    AbstractC6188c.m3170a(e6);
                                }
                            }
                            C6754y.m407a(randomAccessFile);
                            file3.delete();
                            randomAccessFile2 = randomAccessFile;
                            file = file3;
                        } catch (Exception e7) {
                            e = e7;
                            randomAccessFile2 = randomAccessFile;
                            file = file3;
                            AbstractC6188c.m3170a(e);
                            if (fileLock != null && fileLock.isValid()) {
                                try {
                                    fileLock.release();
                                } catch (IOException e8) {
                                    AbstractC6188c.m3170a(e8);
                                }
                            }
                            C6754y.m407a(randomAccessFile2);
                            if (file == null) {
                            }
                            file.delete();
                        } catch (Throwable th4) {
                            th = th4;
                            randomAccessFile2 = randomAccessFile;
                            file = file3;
                            if (fileLock != null && fileLock.isValid()) {
                                try {
                                    fileLock.release();
                                } catch (IOException e9) {
                                    AbstractC6188c.m3170a(e9);
                                }
                            }
                            C6754y.m407a(randomAccessFile2);
                            if (file != null) {
                                file.delete();
                            }
                            throw th;
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void m3100a(Context context) {
        this.f23794a = context;
    }

    @Override // com.xiaomi.p449b.p452c.AbstractC6211f
    /* renamed from: a */
    public void mo3087a(C6194d dVar) {
        if ((dVar instanceof C6192b) && this.f23795a != null) {
            C6192b bVar = (C6192b) dVar;
            String a = m3099a((C6194d) bVar);
            ArrayList<C6194d> arrayList = this.f23795a.get(a);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            arrayList.add(bVar);
            this.f23795a.put(a, arrayList);
        }
    }

    /* renamed from: a */
    public void mo2056a(List<String> list) {
        C6351bq.m2498a(this.f23794a, list);
    }

    /* renamed from: a */
    public void m3095a(C6194d[] dVarArr) {
        if (dVarArr == null || dVarArr.length == 0 || dVarArr[0] == null) {
            AbstractC6188c.m3173a("event data write to cache file failed because data null");
            return;
        }
        do {
            dVarArr = m3094a(dVarArr);
            if (dVarArr == null || dVarArr.length <= 0) {
                return;
            }
        } while (dVarArr[0] != null);
    }

    @Override // com.xiaomi.p449b.p452c.AbstractC6211f
    /* renamed from: b */
    public void mo3086b() {
        HashMap<String, ArrayList<C6194d>> hashMap = this.f23795a;
        if (hashMap != null) {
            if (hashMap.size() > 0) {
                for (String str : this.f23795a.keySet()) {
                    ArrayList<C6194d> arrayList = this.f23795a.get(str);
                    if (arrayList != null && arrayList.size() > 0) {
                        C6194d[] dVarArr = new C6194d[arrayList.size()];
                        arrayList.toArray(dVarArr);
                        m3095a(dVarArr);
                    }
                }
            }
            this.f23795a.clear();
        }
    }

    public String bytesToString(byte[] bArr) {
        byte[] a;
        if (bArr != null && bArr.length >= 1) {
            if (!C6197b.m3125a(this.f23794a).m3127a().m3157b()) {
                return C6347bm.m2515a(bArr);
            }
            String a2 = C6351bq.m2504a(this.f23794a);
            if (!TextUtils.isEmpty(a2) && (a = C6351bq.m2497a(a2)) != null && a.length > 0) {
                try {
                    return C6347bm.m2515a(Base64.decode(C6537h.m1667a(a, bArr), 2));
                } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e) {
                    AbstractC6188c.m3170a(e);
                }
            }
        }
        return null;
    }

    @Override // com.xiaomi.p449b.p452c.AbstractC6206a
    public void setEventMap(HashMap<String, ArrayList<C6194d>> hashMap) {
        this.f23795a = hashMap;
    }

    public byte[] stringToBytes(String str) {
        byte[] a;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!C6197b.m3125a(this.f23794a).m3127a().m3157b()) {
            return C6347bm.m2519a(str);
        }
        String a2 = C6351bq.m2504a(this.f23794a);
        byte[] a3 = C6347bm.m2519a(str);
        if (!TextUtils.isEmpty(a2) && a3 != null && a3.length > 1 && (a = C6351bq.m2497a(a2)) != null) {
            try {
                if (a.length > 1) {
                    return C6537h.m1666b(a, Base64.encode(a3, 2));
                }
            } catch (Exception e) {
                AbstractC6188c.m3170a(e);
            }
        }
        return null;
    }
}
