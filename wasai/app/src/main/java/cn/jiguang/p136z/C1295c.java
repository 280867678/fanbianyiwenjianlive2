package cn.jiguang.p136z;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p125o.C1232d;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Collection;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;
import org.json.JSONObject;

/* renamed from: cn.jiguang.z.c */
/* loaded from: classes.dex */
public class C1295c {
    /* renamed from: a */
    public static JSONObject m18815a(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                synchronized (str) {
                    Object onEvent = JCoreManager.onEvent(context, "JCOMMON", 42, null, null, str);
                    if (!(onEvent instanceof JSONObject)) {
                        return null;
                    }
                    return (JSONObject) onEvent;
                }
            } catch (Throwable th) {
                C0972a.m20675e("JCommonFileHelper", "readJson throwable:" + th.getMessage());
            }
        }
        return null;
    }

    /* renamed from: a */
    public static void m18812a(File file) {
        if (file != null) {
            try {
                if (file.exists()) {
                    file.delete();
                }
            } catch (Throwable th) {
                C0972a.m20675e("JCommonFileHelper", "delete throwable:" + th.getMessage());
            }
        }
    }

    /* renamed from: a */
    private static void m18811a(File file, ZipOutputStream zipOutputStream, String str) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(str.trim().length() == 0 ? "" : File.separator);
            sb.append(file.getName());
            String str2 = new String(sb.toString().getBytes("8859_1"), "GB2312");
            if (file.isDirectory()) {
                File[] listFiles = file.listFiles();
                if (listFiles != null) {
                    for (File file2 : listFiles) {
                        m18811a(file2, zipOutputStream, str2);
                    }
                    return;
                }
                return;
            }
            byte[] bArr = new byte[NTLMConstants.FLAG_UNIDENTIFIED_4];
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file), NTLMConstants.FLAG_UNIDENTIFIED_4);
            zipOutputStream.putNextEntry(new ZipEntry(str2));
            while (true) {
                int read = bufferedInputStream.read(bArr);
                if (read != -1) {
                    zipOutputStream.write(bArr, 0, read);
                } else {
                    bufferedInputStream.close();
                    zipOutputStream.flush();
                    zipOutputStream.closeEntry();
                    return;
                }
            }
        } catch (Throwable th) {
            C0972a.m20675e("JCommonFileHelper", "zipFile throwable:" + th.getMessage());
        }
    }

    /* renamed from: a */
    public static void m18810a(Collection<File> collection, File file) {
        ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(file), NTLMConstants.FLAG_UNIDENTIFIED_4));
        for (File file2 : collection) {
            m18811a(file2, zipOutputStream, "");
        }
        zipOutputStream.close();
    }

    /* renamed from: a */
    public static boolean m18814a(Context context, String str, String str2) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                synchronized (str) {
                    File f = C1232d.m19093f(context, str);
                    if (f == null) {
                        return false;
                    }
                    return C1232d.m19119a(f, str2);
                }
            } catch (Throwable th) {
                C0972a.m20675e("JCommonFileHelper", "writeString throwable:" + th.getMessage());
            }
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m18813a(Context context, String str, JSONObject jSONObject) {
        boolean booleanValue;
        if (!(context == null || TextUtils.isEmpty(str) || jSONObject == null)) {
            try {
                synchronized (str) {
                    Object onEvent = JCoreManager.onEvent(context, "JCOMMON", 41, null, null, str, jSONObject);
                    booleanValue = onEvent instanceof Boolean ? ((Boolean) onEvent).booleanValue() : false;
                }
                return booleanValue;
            } catch (Throwable th) {
                C0972a.m20675e("JCommonFileHelper", "writeJson throwable:" + th.getMessage());
            }
        }
        return false;
    }

    /* renamed from: b */
    public static void m18809b(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                if (!m18813a(context, str, (JSONObject) null)) {
                    synchronized (str) {
                        context.deleteFile(str);
                    }
                }
            } catch (Throwable th) {
                C0972a.m20675e("JCommonFileHelper", "cleanJson throwable:" + th.getMessage());
            }
        }
    }

    /* renamed from: b */
    public static boolean m18808b(Context context, String str, String str2) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                synchronized (str) {
                    if (C1232d.m19093f(context, str) == null) {
                        return false;
                    }
                    return ((Boolean) JCoreManager.onEvent(context, "JCOMMON", 79, null, null, str, str2)).booleanValue();
                }
            } catch (Throwable th) {
                C0972a.m20675e("JCommonFileHelper", "writeString throwable:" + th.getMessage());
            }
        }
        return false;
    }

    /* renamed from: c */
    public static String m18807c(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                synchronized (str) {
                    File f = C1232d.m19093f(context, str);
                    if (f == null) {
                        return null;
                    }
                    return C1232d.m19120a(f);
                }
            } catch (Throwable th) {
                C0972a.m20675e("JCommonFileHelper", "readString throwable:" + th.getMessage());
            }
        }
        return null;
    }

    /* renamed from: d */
    public static void m18806d(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                synchronized (str) {
                    File f = C1232d.m19093f(context, str);
                    if (f != null) {
                        C1232d.m19119a(f, "");
                    }
                }
            } catch (Throwable th) {
                C0972a.m20675e("JCommonFileHelper", "cleanString throwable:" + th.getMessage());
            }
        }
    }
}
