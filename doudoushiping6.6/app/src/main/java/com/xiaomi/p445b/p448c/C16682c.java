package com.xiaomi.p445b.p448c;

import android.content.Context;
import android.support.p019v4.app.NotificationCompat;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.util.Base64;
import com.tencent.smtt.sdk.TbsReaderView;
import com.xiaomi.mipush.sdk.C16737c;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.p445b.p446a.C16666b;
import com.xiaomi.p445b.p446a.C16668d;
import com.xiaomi.p445b.p447b.C16671b;
import com.xiaomi.push.C16800as;
import com.xiaomi.push.C16804aw;
import com.xiaomi.push.C16948f;
import com.xiaomi.push.C16993gi;
import com.xiaomi.push.C17083jk;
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
/* loaded from: classes3.dex */
public class C16682c implements AbstractC16680a {

    /* renamed from: a */
    protected Context f52440a;

    /* renamed from: b */
    private HashMap<String, ArrayList<C16668d>> f52441b;

    public C16682c(Context context) {
        m21946a(context);
    }

    /* renamed from: a */
    public static String m21945a(C16668d dVar) {
        return String.valueOf(dVar.f52415e);
    }

    /* renamed from: a */
    private void m21944a(RandomAccessFile randomAccessFile, FileLock fileLock) {
        if (fileLock != null && fileLock.isValid()) {
            try {
                fileLock.release();
            } catch (IOException e) {
                AbstractC16662c.m22020a(e);
            }
        }
        C17083jk.m19626a(randomAccessFile);
    }

    /* renamed from: a */
    private void m21942a(String str, String str2) {
        C16671b a = C16671b.m21971a(this.f52440a);
        C16666b a2 = a.m21972a(TbsReaderView.ReaderCallback.HIDDEN_BAR, "24:" + str + C16737c.f52602r + str2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(a2.mo21981c());
        mo20817a(arrayList);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x003a, code lost:
        com.xiaomi.p442a.p443a.p444a.AbstractC16662c.m22013d(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0063, code lost:
        r9 = "eventData read from cache file failed cause lengthBuffer < 1 || lengthBuffer > 4K";
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.util.List<java.lang.String> m21938b(java.lang.String r9) {
        /*
            r8 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 4
            byte[] r2 = new byte[r1]
            byte[] r3 = new byte[r1]
            r4 = 0
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L72
            java.io.File r6 = new java.io.File     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L72
            r6.<init>(r9)     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L72
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L72
        L15:
            int r9 = r5.read(r2)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6c
            r4 = -1
            if (r9 != r4) goto L1d
            goto L66
        L1d:
            java.lang.String r6 = "eventData read from cache file failed because magicNumber error"
            if (r9 == r1) goto L25
        L21:
            com.xiaomi.p442a.p443a.p444a.AbstractC16662c.m22013d(r6)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6c
            goto L66
        L25:
            int r9 = com.xiaomi.push.C16948f.m20586a(r2)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6c
            r7 = -573785174(0xffffffffddccbbaa, float:-1.84407149E18)
            if (r9 == r7) goto L2f
            goto L21
        L2f:
            int r9 = r5.read(r3)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6c
            if (r9 != r4) goto L36
            goto L66
        L36:
            if (r9 == r1) goto L3e
            java.lang.String r9 = "eventData read from cache file failed cause lengthBuffer error"
        L3a:
            com.xiaomi.p442a.p443a.p444a.AbstractC16662c.m22013d(r9)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6c
            goto L66
        L3e:
            int r9 = com.xiaomi.push.C16948f.m20586a(r3)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6c
            r4 = 1
            if (r9 < r4) goto L63
            r4 = 4096(0x1000, float:5.74E-42)
            if (r9 <= r4) goto L4a
            goto L63
        L4a:
            byte[] r4 = new byte[r9]     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6c
            int r6 = r5.read(r4)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6c
            if (r6 == r9) goto L55
            java.lang.String r9 = "eventData read from cache file failed cause buffer size not equal length"
            goto L3a
        L55:
            java.lang.String r9 = r8.mo21940a(r4)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6c
            boolean r4 = android.text.TextUtils.isEmpty(r9)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6c
            if (r4 != 0) goto L15
            r0.add(r9)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6c
            goto L15
        L63:
            java.lang.String r9 = "eventData read from cache file failed cause lengthBuffer < 1 || lengthBuffer > 4K"
            goto L3a
        L66:
            com.xiaomi.push.C17083jk.m19626a(r5)
            goto L79
        L6a:
            r9 = move-exception
            goto L7a
        L6c:
            r9 = move-exception
            r4 = r5
            goto L73
        L6f:
            r9 = move-exception
            r5 = r4
            goto L7a
        L72:
            r9 = move-exception
        L73:
            com.xiaomi.p442a.p443a.p444a.AbstractC16662c.m22020a(r9)     // Catch: java.lang.Throwable -> L6f
            com.xiaomi.push.C17083jk.m19626a(r4)
        L79:
            return r0
        L7a:
            com.xiaomi.push.C17083jk.m19626a(r5)
            goto L7f
        L7e:
            throw r9
        L7f:
            goto L7e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.p445b.p448c.C16682c.m21938b(java.lang.String):java.util.List");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.nio.channels.FileLock] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* renamed from: b */
    private C16668d[] m21937b(C16668d[] dVarArr) {
        Throwable th;
        Closeable closeable;
        RandomAccessFile randomAccessFile;
        BufferedOutputStream bufferedOutputStream;
        Exception e;
        String c = m21936c(dVarArr[0]);
        FileLock isEmpty = TextUtils.isEmpty(c);
        try {
            if (isEmpty != 0) {
                return null;
            }
            try {
                File file = new File(c + ".lock");
                C17083jk.m19618c(file);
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
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(new File(c), true));
                try {
                    int i = 0;
                    for (C16668d dVar : dVarArr) {
                        if (dVar != null) {
                            byte[] a = mo21943a(dVar.mo21981c());
                            if (a != null && a.length >= 1 && a.length <= 4096) {
                                if (!C16804aw.m21331b(this.f52440a, c)) {
                                    int length = dVarArr.length - i;
                                    C16668d[] dVarArr2 = new C16668d[length];
                                    System.arraycopy(dVarArr, i, dVarArr2, 0, length);
                                    C17083jk.m19626a(bufferedOutputStream);
                                    m21944a(randomAccessFile, (FileLock) isEmpty);
                                    return dVarArr2;
                                }
                                bufferedOutputStream.write(C16948f.m20587a(-573785174));
                                bufferedOutputStream.write(C16948f.m20587a(a.length));
                                bufferedOutputStream.write(a);
                                bufferedOutputStream.flush();
                                i++;
                            }
                            AbstractC16662c.m22013d("event data throw a invalid item ");
                        }
                    }
                } catch (Exception e4) {
                    e = e4;
                    AbstractC16662c.m22021a("event data write to cache file failed cause exception", e);
                    C17083jk.m19626a(bufferedOutputStream);
                    m21944a(randomAccessFile, isEmpty);
                    return null;
                }
            } catch (Exception e5) {
                e = e5;
                bufferedOutputStream = null;
            } catch (Throwable th4) {
                th = th4;
                closeable = null;
                C17083jk.m19626a(closeable);
                m21944a(randomAccessFile, isEmpty);
                throw th;
            }
            C17083jk.m19626a(bufferedOutputStream);
            m21944a(randomAccessFile, isEmpty);
            return null;
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* renamed from: c */
    private String m21936c(C16668d dVar) {
        File externalFilesDir = this.f52440a.getExternalFilesDir(NotificationCompat.CATEGORY_EVENT);
        String a = m21945a(dVar);
        if (externalFilesDir == null) {
            return null;
        }
        String str = externalFilesDir.getAbsolutePath() + File.separator + a;
        for (int i = 0; i < 100; i++) {
            String str2 = str + i;
            if (C16804aw.m21331b(this.f52440a, str2)) {
                return str2;
            }
        }
        return null;
    }

    @Override // com.xiaomi.p445b.p448c.AbstractC16680a
    /* renamed from: a */
    public String mo21940a(byte[] bArr) {
        byte[] a;
        if (bArr != null && bArr.length >= 1) {
            if (!C16671b.m21971a(this.f52440a).m21973a().m22007b()) {
                return C16800as.m21350a(bArr);
            }
            String a2 = C16804aw.m21337a(this.f52440a);
            if (!TextUtils.isEmpty(a2) && (a = C16804aw.m21333a(a2)) != null && a.length > 0) {
                try {
                    return C16800as.m21350a(Base64.decode(C16993gi.m20404a(a, bArr), 2));
                } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e) {
                    AbstractC16662c.m22020a(e);
                }
            }
        }
        return null;
    }

    @Override // com.xiaomi.p445b.p448c.AbstractC16684e
    /* renamed from: a */
    public void mo21930a() {
        Throwable th;
        Exception e;
        C16804aw.m21335a(this.f52440a, NotificationCompat.CATEGORY_EVENT, "eventUploading");
        File[] c = C16804aw.m21330c(this.f52440a, "eventUploading");
        if (c != null && c.length > 0) {
            FileLock fileLock = null;
            RandomAccessFile randomAccessFile = null;
            File file = null;
            for (File file2 : c) {
                if (file2 == null) {
                    if (fileLock != null && fileLock.isValid()) {
                        try {
                            fileLock.release();
                        } catch (IOException e2) {
                            AbstractC16662c.m22020a(e2);
                        }
                    }
                    C17083jk.m19626a(randomAccessFile);
                    if (file == null) {
                    }
                    file.delete();
                } else {
                    try {
                        try {
                        } catch (Exception e3) {
                            e = e3;
                        }
                        if (file2.length() > 5242880) {
                            AbstractC16662c.m22013d("eventData read from cache file failed because " + file2.getName() + " is too big, length " + file2.length());
                            m21942a(file2.getName(), Formatter.formatFileSize(this.f52440a, file2.length()));
                            file2.delete();
                            if (fileLock != null && fileLock.isValid()) {
                                try {
                                    fileLock.release();
                                } catch (IOException e4) {
                                    AbstractC16662c.m22020a(e4);
                                }
                            }
                            C17083jk.m19626a(randomAccessFile);
                            if (file == null) {
                            }
                            file.delete();
                        } else {
                            String absolutePath = file2.getAbsolutePath();
                            File file3 = new File(absolutePath + ".lock");
                            try {
                                C17083jk.m19618c(file3);
                                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file3, "rw");
                                try {
                                    fileLock = randomAccessFile2.getChannel().lock();
                                    mo20817a(m21938b(absolutePath));
                                    file2.delete();
                                    if (fileLock != null && fileLock.isValid()) {
                                        try {
                                            fileLock.release();
                                        } catch (IOException e5) {
                                            AbstractC16662c.m22020a(e5);
                                        }
                                    }
                                    C17083jk.m19626a(randomAccessFile2);
                                    file3.delete();
                                    randomAccessFile = randomAccessFile2;
                                    file = file3;
                                } catch (Exception e6) {
                                    e = e6;
                                    randomAccessFile = randomAccessFile2;
                                    file = file3;
                                    AbstractC16662c.m22020a(e);
                                    if (fileLock != null && fileLock.isValid()) {
                                        try {
                                            fileLock.release();
                                        } catch (IOException e7) {
                                            AbstractC16662c.m22020a(e7);
                                        }
                                    }
                                    C17083jk.m19626a(randomAccessFile);
                                    if (file == null) {
                                    }
                                    file.delete();
                                } catch (Throwable th2) {
                                    th = th2;
                                    randomAccessFile = randomAccessFile2;
                                    file = file3;
                                    if (fileLock != null && fileLock.isValid()) {
                                        try {
                                            fileLock.release();
                                        } catch (IOException e8) {
                                            AbstractC16662c.m22020a(e8);
                                        }
                                    }
                                    C17083jk.m19626a(randomAccessFile);
                                    if (file != null) {
                                        file.delete();
                                    }
                                    throw th;
                                }
                            } catch (Exception e9) {
                                e = e9;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void m21946a(Context context) {
        this.f52440a = context;
    }

    @Override // com.xiaomi.p445b.p448c.AbstractC16680a
    /* renamed from: a */
    public void mo21941a(HashMap<String, ArrayList<C16668d>> hashMap) {
        this.f52441b = hashMap;
    }

    /* renamed from: a */
    public void mo20817a(List<String> list) {
        C16804aw.m21334a(this.f52440a, list);
    }

    /* renamed from: a */
    public void m21939a(C16668d[] dVarArr) {
        if (dVarArr == null || dVarArr.length == 0 || dVarArr[0] == null) {
            AbstractC16662c.m22023a("event data write to cache file failed because data null");
            return;
        }
        do {
            dVarArr = m21937b(dVarArr);
            if (dVarArr == null || dVarArr.length <= 0) {
                return;
            }
        } while (dVarArr[0] != null);
    }

    @Override // com.xiaomi.p445b.p448c.AbstractC16680a
    /* renamed from: a */
    public byte[] mo21943a(String str) {
        byte[] a;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!C16671b.m21971a(this.f52440a).m21973a().m22007b()) {
            return C16800as.m21346c(str);
        }
        String a2 = C16804aw.m21337a(this.f52440a);
        byte[] c = C16800as.m21346c(str);
        if (!TextUtils.isEmpty(a2) && c != null && c.length > 1 && (a = C16804aw.m21333a(a2)) != null) {
            try {
                if (a.length > 1) {
                    return C16993gi.m20403b(a, Base64.encode(c, 2));
                }
            } catch (Exception e) {
                AbstractC16662c.m22020a(e);
            }
        }
        return null;
    }

    @Override // com.xiaomi.p445b.p448c.AbstractC16685f
    /* renamed from: b */
    public void mo21929b() {
        HashMap<String, ArrayList<C16668d>> hashMap = this.f52441b;
        if (hashMap != null) {
            if (hashMap.size() > 0) {
                for (String str : this.f52441b.keySet()) {
                    ArrayList<C16668d> arrayList = this.f52441b.get(str);
                    if (arrayList != null && arrayList.size() > 0) {
                        C16668d[] dVarArr = new C16668d[arrayList.size()];
                        arrayList.toArray(dVarArr);
                        m21939a(dVarArr);
                    }
                }
            }
            this.f52441b.clear();
        }
    }

    @Override // com.xiaomi.p445b.p448c.AbstractC16685f
    /* renamed from: b */
    public void mo21928b(C16668d dVar) {
        if ((dVar instanceof C16666b) && this.f52441b != null) {
            C16666b bVar = (C16666b) dVar;
            String a = m21945a(bVar);
            ArrayList<C16668d> arrayList = this.f52441b.get(a);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            arrayList.add(bVar);
            this.f52441b.put(a, arrayList);
        }
    }
}
