package com.amap.api.p213a.p214a;

import android.app.Activity;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.os.Environment;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Field;

/* renamed from: com.amap.api.a.a.fp */
/* loaded from: classes.dex */
public class ServiceUtils {

    /* renamed from: b */
    private static AssetManager f9718b = null;

    /* renamed from: c */
    private static Resources f9719c = null;

    /* renamed from: d */
    private static Resources f9720d = null;

    /* renamed from: e */
    private static boolean f9721e = true;

    /* renamed from: f */
    private static Context f9722f = null;

    /* renamed from: g */
    private static String f9723g = "amap_resource";

    /* renamed from: h */
    private static String f9724h = "1_0_0";

    /* renamed from: j */
    private static String f9726j = ".jar";

    /* renamed from: k */
    private static String f9727k = f9723g + f9724h + f9726j;

    /* renamed from: i */
    private static String f9725i = ".png";

    /* renamed from: l */
    private static String f9728l = f9723g + f9724h + f9725i;

    /* renamed from: m */
    private static String f9729m = "";

    /* renamed from: n */
    private static String f9730n = f9729m + f9727k;

    /* renamed from: o */
    private static Resources.Theme f9731o = null;

    /* renamed from: p */
    private static Resources.Theme f9732p = null;

    /* renamed from: q */
    private static Field f9733q = null;

    /* renamed from: r */
    private static Field f9734r = null;

    /* renamed from: s */
    private static Activity f9735s = null;

    /* renamed from: a */
    public static int f9717a = -1;

    /* renamed from: a */
    public static boolean m15125a(Context context) {
        try {
            f9722f = context;
            File b = m15119b(f9722f);
            if (b != null) {
                f9729m = b.getAbsolutePath() + "/";
            }
            f9730n = f9729m + f9727k;
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (!f9721e) {
            return true;
        }
        if (!m15116c(context)) {
            return false;
        }
        f9718b = m15121a(f9730n);
        f9719c = m15123a(context, f9718b);
        return true;
    }

    /* renamed from: b */
    private static File m15119b(Context context) {
        File file;
        try {
            if (context == null) {
                if (context != null) {
                    context.getFilesDir();
                }
                return null;
            }
            try {
                if (!Environment.getExternalStorageState().equals("mounted")) {
                    file = context.getFilesDir();
                } else if (!Environment.getExternalStorageDirectory().canWrite()) {
                    file = context.getFilesDir();
                } else {
                    file = context.getExternalFilesDir("LBS");
                }
                if (file == null && context != null) {
                    context.getFilesDir();
                }
                return file;
            } catch (Exception e) {
                e.printStackTrace();
                if (0 != 0 || context == null) {
                    return null;
                }
                return context.getFilesDir();
            }
        } catch (Throwable th) {
            if (0 == 0 && context != null) {
                context.getFilesDir();
            }
            throw th;
        }
    }

    /* renamed from: a */
    public static Resources m15126a() {
        Resources resources = f9719c;
        return resources == null ? f9722f.getResources() : resources;
    }

    /* renamed from: a */
    private static Resources m15123a(Context context, AssetManager assetManager) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        displayMetrics.setToDefaults();
        return new Resources(assetManager, displayMetrics, context.getResources().getConfiguration());
    }

    /* renamed from: a */
    private static AssetManager m15121a(String str) {
        AssetManager assetManager;
        Throwable th;
        try {
            Class<?> cls = Class.forName("android.content.res.AssetManager");
            assetManager = (AssetManager) cls.getConstructor(null).newInstance(null);
            try {
                cls.getDeclaredMethod("addAssetPath", String.class).invoke(assetManager, str);
            } catch (Throwable th2) {
                th = th2;
                SDKLogHandler.m14807c(th, "ResourcesUtil", "getAssetManager(String apkPath)");
                return assetManager;
            }
        } catch (Throwable th3) {
            th = th3;
            assetManager = null;
        }
        return assetManager;
    }

    /* renamed from: c */
    private static boolean m15116c(Context context) {
        m15114d(context);
        InputStream inputStream = null;
        try {
            inputStream = context.getResources().getAssets().open(f9728l);
            if (m15118b(inputStream)) {
                return true;
            }
            m15113e();
            OutputStream a = m15122a(inputStream);
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                    SDKLogHandler.m14807c(e, "ResourcesUtil", "copyResourceJarToAppFilesDir(Context ctx)");
                }
            }
            if (a != null) {
                a.close();
            }
            return true;
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                SDKLogHandler.m14807c(th, "ResourcesUtil", "copyResourceJarToAppFilesDir(Context ctx)");
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                        SDKLogHandler.m14807c(e2, "ResourcesUtil", "copyResourceJarToAppFilesDir(Context ctx)");
                    }
                }
                return false;
            } finally {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                        SDKLogHandler.m14807c(e3, "ResourcesUtil", "copyResourceJarToAppFilesDir(Context ctx)");
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private static OutputStream m15122a(InputStream inputStream) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(new File(f9729m, f9727k));
        byte[] bArr = new byte[1024];
        while (true) {
            int read = inputStream.read(bArr);
            if (read <= 0) {
                return fileOutputStream;
            }
            fileOutputStream.write(bArr, 0, read);
        }
    }

    /* renamed from: b */
    private static boolean m15118b(InputStream inputStream) throws IOException {
        File file = new File(f9730n);
        long length = file.length();
        int available = inputStream.available();
        if (!file.exists() || length != available) {
            return false;
        }
        inputStream.close();
        return true;
    }

    /* renamed from: e */
    private static void m15113e() {
        File[] listFiles = new File(f9729m).listFiles(new C2083a());
        if (listFiles != null && listFiles.length > 0) {
            for (File file : listFiles) {
                file.delete();
            }
        }
    }

    /* renamed from: d */
    private static void m15114d(Context context) {
        f9729m = context.getFilesDir().getAbsolutePath();
        f9730n = f9729m + "/" + f9727k;
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    public static View m15124a(Context context, int i, ViewGroup viewGroup) {
        XmlResourceParser xml = m15126a().getXml(i);
        if (!f9721e) {
            return LayoutInflater.from(context).inflate(xml, viewGroup);
        }
        try {
            View inflate = LayoutInflater.from(new PluginContext(context, f9717a == -1 ? 0 : f9717a, ServiceUtils.class.getClassLoader())).inflate(xml, viewGroup);
            xml.close();
            return inflate;
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                SDKLogHandler.m14807c(th, "ResourcesUtil", "selfInflate(Activity activity, int resource, ViewGroup root)");
                xml.close();
                return null;
            } catch (Throwable th2) {
                xml.close();
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ServiceUtils.java */
    /* renamed from: com.amap.api.a.a.fp$a */
    /* loaded from: classes.dex */
    public static class C2083a implements FilenameFilter {
        C2083a() {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            StringBuilder sb = new StringBuilder();
            sb.append(ServiceUtils.f9724h);
            sb.append(ServiceUtils.f9726j);
            return str.startsWith(ServiceUtils.f9723g) && !str.endsWith(sb.toString());
        }
    }
}
