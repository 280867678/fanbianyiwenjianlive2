package com.vivo.push.p424g;

import android.content.Context;
import android.os.Environment;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/* renamed from: com.vivo.push.g.y */
/* loaded from: classes2.dex */
final class SdcardCache implements AbstractC4597i {

    /* renamed from: a */
    private static final String f19267a = Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + ".vivo/pushsdk/config";

    /* renamed from: b */
    private static final String f19268b = f19267a + File.separator + "config.txt";

    /* renamed from: c */
    private static String f19269c = "SdcardCache";

    /* renamed from: d */
    private File f19270d;

    @Override // com.vivo.push.p424g.AbstractC4597i
    /* renamed from: a */
    public final boolean mo5101a(Context context) {
        if (!"mounted".equals(Environment.getExternalStorageState())) {
            return false;
        }
        File file = new File(f19267a);
        boolean mkdirs = !file.exists() ? file.mkdirs() : true;
        if (!mkdirs) {
            return mkdirs;
        }
        this.f19270d = new File(f19268b);
        if (this.f19270d.exists()) {
            return mkdirs;
        }
        try {
            this.f19270d.createNewFile();
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.vivo.push.p424g.AbstractC4597i
    /* renamed from: a */
    public final String mo5100a(String str, String str2) {
        return m5102a().getProperty(str, str2);
    }

    @Override // com.vivo.push.p424g.AbstractC4597i
    /* renamed from: b */
    public final void mo5099b(String str, String str2) {
        Throwable th;
        Exception e;
        FileOutputStream fileOutputStream;
        Properties a = m5102a();
        String str3 = f19268b;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                a.setProperty(str, str2);
                fileOutputStream = new FileOutputStream(str3);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
        }
        try {
            a.store(fileOutputStream, (String) null);
            fileOutputStream.flush();
            try {
                fileOutputStream.close();
            } catch (Exception unused) {
            }
        } catch (Exception e3) {
            e = e3;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (Exception unused2) {
                }
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (Exception unused3) {
                }
            }
            throw th;
        }
    }

    /* renamed from: a */
    private static Properties m5102a() {
        Throwable th;
        Exception e;
        BufferedInputStream bufferedInputStream;
        Properties properties = new Properties();
        BufferedInputStream bufferedInputStream2 = null;
        try {
            try {
                try {
                    bufferedInputStream = new BufferedInputStream(new FileInputStream(f19268b));
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (IOException unused) {
        }
        try {
            properties.load(bufferedInputStream);
            bufferedInputStream.close();
        } catch (Exception e3) {
            e = e3;
            bufferedInputStream2 = bufferedInputStream;
            e.printStackTrace();
            if (bufferedInputStream2 != null) {
                bufferedInputStream2.close();
            }
            return properties;
        } catch (Throwable th3) {
            th = th3;
            bufferedInputStream2 = bufferedInputStream;
            if (bufferedInputStream2 != null) {
                try {
                    bufferedInputStream2.close();
                } catch (IOException unused2) {
                }
            }
            throw th;
        }
        return properties;
    }
}
