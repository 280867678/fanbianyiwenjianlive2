package com.umeng.socialize.utils;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.support.p019v4.app.NotificationCompat;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.alipay.sdk.p086g.C2773a;
import com.blankj.utilcode.p116a.C3549d;
import com.umeng.commonsdk.proguard.C16075n;
import com.umeng.socialize.Config;
import com.umeng.socialize.net.dplus.cache.C16421d;
import com.umeng.socialize.p418c.C16310c;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLDecoder;
import java.security.MessageDigest;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* renamed from: com.umeng.socialize.utils.e */
/* loaded from: classes5.dex */
public class C16506e {

    /* renamed from: a */
    protected static final String f51711a = "SocializeUtils";

    /* renamed from: c */
    private static final char[] f51713c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: b */
    public static Set<Uri> f51712b = new HashSet();

    /* renamed from: d */
    private static Pattern f51714d = null;

    /* renamed from: e */
    private static int f51715e = 0;

    /* renamed from: a */
    public static String m22542a(Context context) {
        if (context == null) {
            return "";
        }
        String str = C16310c.f50900n;
        if (TextUtils.isEmpty(str)) {
            try {
                ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
                if (applicationInfo != null) {
                    Object obj = applicationInfo.metaData.get("UMENG_APPKEY");
                    if (obj != null) {
                        str = obj.toString();
                    } else {
                        C16504c.m22577b("com.umeng.socialize", "Could not read UMENG_APPKEY meta-data from AndroidManifest.xml.");
                    }
                }
            } catch (Exception e) {
                C16504c.m22576b("com.umeng.socialize", "Could not read UMENG_APPKEY meta-data from AndroidManifest.xml.", e);
            }
        }
        return str;
    }

    /* renamed from: a */
    public static void m22543a(Dialog dialog) {
        if (dialog != null) {
            try {
                if (dialog.isShowing()) {
                    dialog.dismiss();
                }
            } catch (Exception e) {
                C16504c.m22576b(f51711a, "dialog dismiss error", e);
            }
        }
    }

    /* renamed from: a */
    public static void m22540a(Context context, String str) throws Exception {
        if (Config.isJumptoAppStore) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse("market://details?id=" + str));
            context.startActivity(intent);
        }
    }

    /* renamed from: b */
    public static void m22533b(Dialog dialog) {
        if (dialog != null) {
            try {
                if (!dialog.isShowing()) {
                    dialog.show();
                }
            } catch (Exception e) {
                C16504c.m22576b(f51711a, "dialog show error", e);
            }
        }
    }

    /* renamed from: a */
    public static Bundle m22537a(String str) {
        try {
            URL url = new URL(str);
            Bundle b = m22530b(url.getQuery());
            b.putAll(m22530b(url.getRef()));
            return b;
        } catch (MalformedURLException unused) {
            return new Bundle();
        }
    }

    /* renamed from: b */
    public static Bundle m22530b(String str) {
        Bundle bundle = new Bundle();
        if (str != null) {
            for (String str2 : str.split(C2773a.f5664b)) {
                String[] split = str2.split("=");
                bundle.putString(URLDecoder.decode(split[0]), URLDecoder.decode(split[1]));
            }
        }
        return bundle;
    }

    /* renamed from: c */
    public static int m22527c(String str) {
        int i;
        String trim = str.trim();
        int i2 = 0;
        while (m22534b().matcher(trim).find()) {
            i2++;
        }
        int length = trim.length() - i2;
        if (length % 2 != 0) {
            i = (length + 1) / 2;
        } else {
            i = length / 2;
        }
        return i2 + i;
    }

    /* renamed from: b */
    private static Pattern m22534b() {
        if (f51714d == null) {
            f51714d = Pattern.compile(C3549d.f10630l);
        }
        return f51714d;
    }

    /* renamed from: b */
    public static int[] m22532b(Context context) {
        if (context == null) {
            return new int[2];
        }
        return new int[]{580, 350};
    }

    /* renamed from: c */
    public static boolean m22528c(Context context) {
        if (context != null && C16310c.f50892f) {
            if (f51715e == 0) {
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                Display defaultDisplay = windowManager.getDefaultDisplay();
                int width = defaultDisplay.getWidth();
                int height = defaultDisplay.getHeight();
                if (width <= height) {
                    height = width;
                }
                DisplayMetrics displayMetrics = new DisplayMetrics();
                windowManager.getDefaultDisplay().getMetrics(displayMetrics);
                f51715e = (int) ((height / displayMetrics.density) + 0.5f);
            }
            if ((context.getResources().getConfiguration().screenLayout & 15) >= 3 && f51715e >= 550) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static Uri m22531b(Context context, String str) {
        if (!TextUtils.isEmpty(str) && new File(str).exists()) {
            try {
                String insertImage = MediaStore.Images.Media.insertImage(context.getContentResolver(), str, "umeng_social_shareimg", (String) null);
                if (TextUtils.isEmpty(insertImage)) {
                    return null;
                }
                return Uri.parse(insertImage);
            } catch (IllegalArgumentException e) {
                C16504c.m22576b("com.umeng.socialize", "", e);
            } catch (Exception e2) {
                C16504c.m22576b("com.umeng.socialize", "", e2);
            }
        }
        return null;
    }

    /* renamed from: a */
    public static int m22541a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: d */
    public static Map<String, String> m22526d(String str) {
        HashMap hashMap = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                hashMap.put(next, jSONObject.get(next) + "");
            }
        } catch (Exception e) {
            C16504c.m22577b(NotificationCompat.CATEGORY_SOCIAL, "jsontomap fail=" + e);
        }
        return hashMap;
    }

    /* renamed from: a */
    public static byte[] m22538a(File file) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    fileInputStream.close();
                    byteArrayOutputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
            }
        } catch (FileNotFoundException e) {
            C16504c.m22575c(C16508g.f51769b + e.getMessage());
            return null;
        } catch (IOException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static Map<String, String> m22539a(Bundle bundle) {
        if (bundle == null || bundle.isEmpty()) {
            return null;
        }
        Set<String> keySet = bundle.keySet();
        HashMap hashMap = new HashMap();
        for (String str : keySet) {
            if (str.equals("com.sina.weibo.intent.extra.USER_ICON")) {
                hashMap.put("icon_url", bundle.getString(str));
            }
            hashMap.put(str, bundle.getString(str));
        }
        return hashMap;
    }

    /* renamed from: a */
    public static Bundle m22536a(Map<String, String> map) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            bundle.putString(str, map.get(str));
        }
        return bundle;
    }

    /* renamed from: a */
    public static boolean m22535a(byte[] bArr) {
        return bArr != null && bArr.length > 0;
    }

    /* renamed from: a */
    public static boolean m22544a(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(System.currentTimeMillis()));
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(new Date(j));
        return calendar2.get(1) == calendar.get(1) && calendar2.get(6) - calendar.get(6) == 0;
    }

    /* renamed from: a */
    public static boolean m22545a() {
        File a = C16421d.m22859a("s_e");
        File a2 = C16421d.m22859a("auth");
        File a3 = C16421d.m22859a("userinfo");
        File a4 = C16421d.m22859a("dau");
        File a5 = C16421d.m22859a("stats");
        return ((a == null || a.listFiles() == null || a.listFiles().length <= 0) && (a2 == null || a2.listFiles() == null || a2.listFiles().length <= 0) && ((a3 == null || a3.listFiles() == null || a3.listFiles().length <= 0) && ((a4 == null || a4.listFiles() == null || a4.listFiles().length <= 0) && (a5 == null || a5.listFiles() == null || a5.listFiles().length <= 0)))) ? false : true;
    }

    /* renamed from: e */
    public static String m22525e(String str) {
        try {
            return m22529b(str.getBytes());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public static String m22529b(byte[] bArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            byte[] digest = messageDigest.digest();
            char[] cArr = new char[32];
            int i = 0;
            for (int i2 = 0; i2 < 16; i2++) {
                byte b = digest[i2];
                int i3 = i + 1;
                cArr[i] = f51713c[(b >>> 4) & 15];
                i = i3 + 1;
                cArr[i3] = f51713c[b & C16075n.f50006m];
            }
            return new String(cArr);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
