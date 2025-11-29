package com.limit.cache.p348ui.page.chat.emoji;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.limit.cache.ApplicationC5437b;
import com.umeng.analytics.pro.C6827aq;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.limit.cache.ui.page.chat.emoji.b */
/* loaded from: classes.dex */
public class C5982b {

    /* renamed from: a */
    private static C5982b f24261a;

    /* renamed from: b */
    private String f24262b;

    private C5982b() {
        try {
            this.f24262b = m6802a("emoji.db");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0099, code lost:
        if (r6 != null) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00aa  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m6802a(String str) {
        FileOutputStream fileOutputStream;
        Throwable th;
        InputStream inputStream;
        IOException e;
        File file = new File("data/data/" + ApplicationC5437b.f23061h.getPackageName() + "/databases");
        if (!file.exists() || !file.isDirectory()) {
            file.mkdir();
        }
        File file2 = new File(file, str);
        if (!file2.exists()) {
            try {
                file2.createNewFile();
                inputStream = ApplicationC5437b.f23061h.getClass().getClassLoader().getResourceAsStream("assets/" + str);
            } catch (IOException e2) {
                fileOutputStream = null;
                e = e2;
                inputStream = null;
            } catch (Throwable th2) {
                fileOutputStream = null;
                th = th2;
                inputStream = null;
            }
            try {
                fileOutputStream = new FileOutputStream(file2);
                try {
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int read = inputStream.read(bArr);
                            if (read == -1) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, read);
                        }
                        fileOutputStream.flush();
                        fileOutputStream.close();
                    } catch (IOException e3) {
                        e = e3;
                        e.printStackTrace();
                        if (fileOutputStream != null) {
                            fileOutputStream.flush();
                            fileOutputStream.close();
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (fileOutputStream != null) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                    }
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    throw th;
                }
            } catch (IOException e4) {
                fileOutputStream = null;
                e = e4;
            } catch (Throwable th4) {
                fileOutputStream = null;
                th = th4;
                if (fileOutputStream != null) {
                }
                if (inputStream != null) {
                }
                throw th;
            }
            inputStream.close();
        }
        return file2.getPath();
    }

    /* renamed from: c */
    public static C5982b m6800c() {
        if (f24261a == null) {
            synchronized (C5982b.class) {
                if (f24261a == null) {
                    f24261a = new C5982b();
                }
            }
        }
        return f24261a;
    }

    /* renamed from: b */
    public List<C5981a> m6801b() {
        ArrayList arrayList = new ArrayList();
        Cursor query = SQLiteDatabase.openDatabase(this.f24262b, null, 1).query("emoji", new String[]{"unicodeInt", C6827aq.f27042d}, null, null, null, null, null);
        while (query.moveToNext()) {
            C5981a c5981a = new C5981a();
            int i = query.getInt(0);
            int i2 = query.getInt(1);
            c5981a.m6803e(i);
            c5981a.m6804d(i2);
            arrayList.add(c5981a);
        }
        return arrayList;
    }
}
