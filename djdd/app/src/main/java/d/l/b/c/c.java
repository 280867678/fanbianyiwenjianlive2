package d.l.b.c;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import d.l.b.a.d;
import d.l.b.b.b;
import d.l.c.g0;
import d.l.c.h6;
import d.l.c.m9;
import d.l.c.z;
import java.io.BufferedOutputStream;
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

/* loaded from: classes.dex */
public class c implements a {

    /* renamed from: a  reason: collision with root package name */
    protected Context f10031a;

    /* renamed from: b  reason: collision with root package name */
    private HashMap<String, ArrayList<d>> f10032b;

    public c(Context context) {
        a(context);
    }

    public static String a(d dVar) {
        return String.valueOf(dVar.f10010a);
    }

    private void a(d[] dVarArr, String str) {
        Throwable th;
        Exception e2;
        if (dVarArr != null && dVarArr.length > 0 && !TextUtils.isEmpty(str)) {
            BufferedOutputStream bufferedOutputStream = null;
            try {
                try {
                    bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(new File(str), true));
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e3) {
                e2 = e3;
            }
            try {
                for (d dVar : dVarArr) {
                    if (dVar != null) {
                        byte[] a2 = a(dVar.c());
                        if (a2 != null && a2.length >= 1 && a2.length <= 4096) {
                            bufferedOutputStream.write(d.l.c.d.a(-573785174));
                            bufferedOutputStream.write(d.l.c.d.a(a2.length));
                            bufferedOutputStream.write(a2);
                            bufferedOutputStream.flush();
                        }
                        d.l.a.a.a.c.d("event data throw a invalid item ");
                    }
                }
                m9.a(bufferedOutputStream);
            } catch (Exception e4) {
                e2 = e4;
                bufferedOutputStream = bufferedOutputStream;
                d.l.a.a.a.c.a("event data write to cache file failed cause exception", e2);
                m9.a(bufferedOutputStream);
            } catch (Throwable th3) {
                th = th3;
                m9.a(bufferedOutputStream);
                throw th;
            }
        }
    }

    private String b(d dVar) {
        File externalFilesDir = this.f10031a.getExternalFilesDir("event");
        String a2 = a(dVar);
        if (externalFilesDir == null) {
            return null;
        }
        String str = externalFilesDir.getAbsolutePath() + File.separator + a2;
        for (int i2 = 0; i2 < 100; i2++) {
            String str2 = str + i2;
            if (g0.m5702a(this.f10031a, str2)) {
                return str2;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x003a, code lost:
        d.l.a.a.a.c.d(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005d, code lost:
        r9 = "eventData read from cache file failed cause lengthBuffer < 1 || lengthBuffer > 4K";
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.util.List<java.lang.String> b(java.lang.String r9) {
        /*
            r8 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 4
            byte[] r2 = new byte[r1]
            byte[] r3 = new byte[r1]
            r4 = 0
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch: all -> 0x0069, Exception -> 0x006c
            java.io.File r6 = new java.io.File     // Catch: all -> 0x0069, Exception -> 0x006c
            r6.<init>(r9)     // Catch: all -> 0x0069, Exception -> 0x006c
            r5.<init>(r6)     // Catch: all -> 0x0069, Exception -> 0x006c
        L_0x0015:
            int r9 = r5.read(r2)     // Catch: all -> 0x0064, Exception -> 0x0066
            r4 = -1
            if (r9 != r4) goto L_0x001d
            goto L_0x0060
        L_0x001d:
            java.lang.String r6 = "eventData read from cache file failed because magicNumber error"
            if (r9 == r1) goto L_0x0025
        L_0x0021:
            d.l.a.a.a.c.d(r6)     // Catch: all -> 0x0064, Exception -> 0x0066
            goto L_0x0060
        L_0x0025:
            int r9 = d.l.c.d.a(r2)     // Catch: all -> 0x0064, Exception -> 0x0066
            r7 = -573785174(0xffffffffddccbbaa, float:-1.84407149E18)
            if (r9 == r7) goto L_0x002f
            goto L_0x0021
        L_0x002f:
            int r9 = r5.read(r3)     // Catch: all -> 0x0064, Exception -> 0x0066
            if (r9 != r4) goto L_0x0036
            goto L_0x0060
        L_0x0036:
            if (r9 == r1) goto L_0x003e
            java.lang.String r9 = "eventData read from cache file failed cause lengthBuffer error"
        L_0x003a:
            d.l.a.a.a.c.d(r9)     // Catch: all -> 0x0064, Exception -> 0x0066
            goto L_0x0060
        L_0x003e:
            int r9 = d.l.c.d.a(r3)     // Catch: all -> 0x0064, Exception -> 0x0066
            r4 = 1
            if (r9 < r4) goto L_0x005d
            r4 = 4096(0x1000, float:5.74E-42)
            if (r9 <= r4) goto L_0x004a
            goto L_0x005d
        L_0x004a:
            byte[] r4 = new byte[r9]     // Catch: all -> 0x0064, Exception -> 0x0066
            int r6 = r5.read(r4)     // Catch: all -> 0x0064, Exception -> 0x0066
            if (r6 == r9) goto L_0x0055
            java.lang.String r9 = "eventData read from cache file failed cause buffer size not equal length"
            goto L_0x003a
        L_0x0055:
            java.lang.String r9 = r8.a(r4)     // Catch: all -> 0x0064, Exception -> 0x0066
            r0.add(r9)     // Catch: all -> 0x0064, Exception -> 0x0066
            goto L_0x0015
        L_0x005d:
            java.lang.String r9 = "eventData read from cache file failed cause lengthBuffer < 1 || lengthBuffer > 4K"
            goto L_0x003a
        L_0x0060:
            d.l.c.m9.a(r5)
            goto L_0x0073
        L_0x0064:
            r9 = move-exception
            goto L_0x0074
        L_0x0066:
            r9 = move-exception
            r4 = r5
            goto L_0x006d
        L_0x0069:
            r9 = move-exception
            r5 = r4
            goto L_0x0074
        L_0x006c:
            r9 = move-exception
        L_0x006d:
            d.l.a.a.a.c.a(r9)     // Catch: all -> 0x0069
            d.l.c.m9.a(r4)
        L_0x0073:
            return r0
        L_0x0074:
            d.l.c.m9.a(r5)
            goto L_0x0079
        L_0x0078:
            throw r9
        L_0x0079:
            goto L_0x0078
        */
        throw new UnsupportedOperationException("Method not decompiled: d.l.b.c.c.b(java.lang.String):java.util.List");
    }

    @Override // d.l.b.c.a
    public String a(byte[] bArr) {
        byte[] a2;
        if (bArr != null && bArr.length >= 1) {
            if (!b.a(this.f10031a).a().d()) {
                return z.a(bArr);
            }
            String a3 = g0.a(this.f10031a);
            if (!TextUtils.isEmpty(a3) && (a2 = g0.a(a3)) != null && a2.length > 0) {
                try {
                    return z.a(Base64.decode(h6.a(a2, bArr), 2));
                } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e2) {
                    d.l.a.a.a.c.a(e2);
                }
            }
        }
        return null;
    }

    @Override // d.l.b.c.e
    public void a() {
        Throwable th;
        Exception e2;
        String absolutePath;
        File file;
        RandomAccessFile randomAccessFile;
        g0.a(this.f10031a, "event", "eventUploading");
        File[] a2 = g0.m5703a(this.f10031a, "eventUploading");
        if (a2 != null && a2.length > 0) {
            FileLock fileLock = null;
            RandomAccessFile randomAccessFile2 = null;
            File file2 = null;
            for (File file3 : a2) {
                if (file3 == null) {
                    if (fileLock != null && fileLock.isValid()) {
                        try {
                            fileLock.release();
                        } catch (IOException e3) {
                            d.l.a.a.a.c.a(e3);
                        }
                    }
                    m9.a(randomAccessFile2);
                    if (file2 == null) {
                    }
                    file2.delete();
                } else {
                    try {
                        try {
                            absolutePath = file3.getAbsolutePath();
                            file = new File(absolutePath + ".lock");
                            try {
                                m9.m5857a(file);
                                randomAccessFile = new RandomAccessFile(file, "rw");
                            } catch (Exception e4) {
                                e2 = e4;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } catch (Exception e5) {
                            e2 = e5;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                    try {
                        fileLock = randomAccessFile.getChannel().lock();
                        a(b(absolutePath));
                        file3.delete();
                        if (fileLock != null && fileLock.isValid()) {
                            try {
                                fileLock.release();
                            } catch (IOException e6) {
                                d.l.a.a.a.c.a(e6);
                            }
                        }
                        m9.a(randomAccessFile);
                        file.delete();
                        randomAccessFile2 = randomAccessFile;
                        file2 = file;
                    } catch (Exception e7) {
                        e2 = e7;
                        randomAccessFile2 = randomAccessFile;
                        file2 = file;
                        d.l.a.a.a.c.a(e2);
                        if (fileLock != null && fileLock.isValid()) {
                            try {
                                fileLock.release();
                            } catch (IOException e8) {
                                d.l.a.a.a.c.a(e8);
                            }
                        }
                        m9.a(randomAccessFile2);
                        if (file2 == null) {
                        }
                        file2.delete();
                    } catch (Throwable th4) {
                        th = th4;
                        randomAccessFile2 = randomAccessFile;
                        file2 = file;
                        if (fileLock != null && fileLock.isValid()) {
                            try {
                                fileLock.release();
                            } catch (IOException e9) {
                                d.l.a.a.a.c.a(e9);
                            }
                        }
                        m9.a(randomAccessFile2);
                        if (file2 != null) {
                            file2.delete();
                        }
                        throw th;
                    }
                }
            }
        }
    }

    public void a(Context context) {
        this.f10031a = context;
    }

    @Override // d.l.b.c.f
    /* renamed from: a  reason: collision with other method in class */
    public void mo5606a(d dVar) {
        if ((dVar instanceof d.l.b.a.b) && this.f10032b != null) {
            d.l.b.a.b bVar = (d.l.b.a.b) dVar;
            String a2 = a((d) bVar);
            ArrayList<d> arrayList = this.f10032b.get(a2);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            arrayList.add(bVar);
            this.f10032b.put(a2, arrayList);
        }
    }

    @Override // d.l.b.c.a
    public void a(HashMap<String, ArrayList<d>> hashMap) {
        this.f10032b = hashMap;
    }

    public void a(List<String> list) {
        g0.a(this.f10031a, list);
    }

    public void a(d[] dVarArr) {
        Throwable th;
        RandomAccessFile randomAccessFile;
        IOException e2;
        Exception e3;
        if (dVarArr != null && dVarArr.length > 0) {
            if (dVarArr[0] != null) {
                String b2 = b(dVarArr[0]);
                if (!TextUtils.isEmpty(b2)) {
                    FileLock fileLock = null;
                    try {
                        File file = new File(b2 + ".lock");
                        m9.m5857a(file);
                        randomAccessFile = new RandomAccessFile(file, "rw");
                        try {
                            try {
                                fileLock = randomAccessFile.getChannel().lock();
                                for (d dVar : dVarArr) {
                                    if (dVar != null) {
                                        a(dVarArr, b2);
                                    }
                                }
                                if (fileLock != null && fileLock.isValid()) {
                                    try {
                                        fileLock.release();
                                    } catch (IOException e4) {
                                        e2 = e4;
                                        d.l.a.a.a.c.a(e2);
                                        m9.a(randomAccessFile);
                                    }
                                }
                            } catch (Exception e5) {
                                e3 = e5;
                                d.l.a.a.a.c.a(e3);
                                if (fileLock != null && fileLock.isValid()) {
                                    try {
                                        fileLock.release();
                                    } catch (IOException e6) {
                                        e2 = e6;
                                        d.l.a.a.a.c.a(e2);
                                        m9.a(randomAccessFile);
                                    }
                                }
                                m9.a(randomAccessFile);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            if (fileLock != null && fileLock.isValid()) {
                                try {
                                    fileLock.release();
                                } catch (IOException e7) {
                                    d.l.a.a.a.c.a(e7);
                                }
                            }
                            m9.a(randomAccessFile);
                            throw th;
                        }
                    } catch (Exception e8) {
                        e3 = e8;
                        randomAccessFile = null;
                    } catch (Throwable th3) {
                        th = th3;
                        randomAccessFile = null;
                        if (fileLock != null) {
                            fileLock.release();
                        }
                        m9.a(randomAccessFile);
                        throw th;
                    }
                    m9.a(randomAccessFile);
                }
            }
        }
    }

    @Override // d.l.b.c.a
    public byte[] a(String str) {
        byte[] a2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!b.a(this.f10031a).a().d()) {
            return z.m6000a(str);
        }
        String a3 = g0.a(this.f10031a);
        byte[] a4 = z.m6000a(str);
        if (!TextUtils.isEmpty(a3) && a4 != null && a4.length > 1 && (a2 = g0.a(a3)) != null) {
            try {
                if (a2.length > 1) {
                    return h6.b(a2, Base64.encode(a4, 2));
                }
            } catch (Exception e2) {
                d.l.a.a.a.c.a(e2);
            }
        }
        return null;
    }

    @Override // d.l.b.c.f
    public void b() {
        HashMap<String, ArrayList<d>> hashMap = this.f10032b;
        if (hashMap != null) {
            if (hashMap.size() > 0) {
                for (String str : this.f10032b.keySet()) {
                    ArrayList<d> arrayList = this.f10032b.get(str);
                    if (arrayList != null && arrayList.size() > 0) {
                        d[] dVarArr = new d[arrayList.size()];
                        arrayList.toArray(dVarArr);
                        a(dVarArr);
                    }
                }
            }
            this.f10032b.clear();
        }
    }
}
