package cn.jpush.android.p141ad;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.AppOpsManager;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.ContentProvider;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.p156p.C1406b;
import cn.jpush.android.p162ui.PopWinActivity;
import cn.jpush.android.p162ui.PushActivity;
import cn.jpush.android.service.JCommonService;
import cn.jpush.android.service.JNotifyActivity;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: cn.jpush.android.ad.a */
/* loaded from: classes.dex */
public class C1320a {

    /* renamed from: a */
    private static String f6518a = null;

    /* renamed from: b */
    private static String f6519b = "";

    /* renamed from: c */
    private static String f6520c;

    /* renamed from: a */
    public static int m18664a(String str, String str2) {
        if (str.equals(str2)) {
            return 0;
        }
        try {
            String[] split = str.split("[._]");
            String[] split2 = str2.split("[._]");
            if (split.length > split2.length) {
                split2 = (String[]) Arrays.copyOf(split2, split.length);
            } else if (split.length < split2.length) {
                split = (String[]) Arrays.copyOf(split, split2.length);
            }
            for (int i = 0; i < split.length; i++) {
                int i2 = (((TextUtils.isEmpty(split[i]) ? 0L : Long.parseLong(split[i])) - (TextUtils.isEmpty(split2[i]) ? 0L : Long.parseLong(split2[i]))) > 0L ? 1 : (((TextUtils.isEmpty(split[i]) ? 0L : Long.parseLong(split[i])) - (TextUtils.isEmpty(split2[i]) ? 0L : Long.parseLong(split2[i]))) == 0L ? 0 : -1));
                if (i2 > 0) {
                    return 1;
                }
                if (i2 < 0) {
                    return -1;
                }
            }
            return 0;
        } catch (Throwable unused) {
            return str.compareTo(str2);
        }
    }

    /* renamed from: a */
    public static ComponentInfo m18670a(Context context, String str, Class<?> cls) {
        ComponentInfo[] componentInfoArr;
        if (context == null || TextUtils.isEmpty(str) || cls == null) {
            Logger.m18388w("AndroidUtil", "Action - hasComponent, invalide param, context:" + context + ",packageName:" + str + ",cls:" + cls);
            return null;
        }
        try {
            int i = Service.class.isAssignableFrom(cls) ? 4 : BroadcastReceiver.class.isAssignableFrom(cls) ? 2 : Activity.class.isAssignableFrom(cls) ? 1 : ContentProvider.class.isAssignableFrom(cls) ? 8 : 0;
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, i);
            if (i == 4) {
                componentInfoArr = packageInfo.services;
            } else if (i != 8) {
                switch (i) {
                    case 1:
                        componentInfoArr = packageInfo.activities;
                        break;
                    case 2:
                        componentInfoArr = packageInfo.receivers;
                        break;
                    default:
                        componentInfoArr = null;
                        break;
                }
            } else {
                componentInfoArr = packageInfo.providers;
            }
        } catch (Throwable th) {
            Logger.m18387ww("AndroidUtil", "hasComponent error:" + th.getMessage());
        }
        if (componentInfoArr == null) {
            return null;
        }
        for (ComponentInfo componentInfo : componentInfoArr) {
            if (cls.isAssignableFrom(Class.forName(componentInfo.name, false, cls.getClassLoader()))) {
                return componentInfo;
            }
        }
        return null;
    }

    /* renamed from: a */
    private static String m18676a(int i) {
        Logger.m18390v("AndroidUtil", "getNetworkClass networkType:" + i);
        switch (i) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return "2g";
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return "3g";
            case 13:
                return "4g";
            default:
                switch (i) {
                    case 16:
                        return "2g";
                    case 17:
                        return "3g";
                    case 18:
                    case 19:
                        return "4g";
                    case 20:
                        return "5g";
                    default:
                        return "unknown";
                }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0071, code lost:
        if (r7 != null) goto L_0x0073;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0073, code lost:
        r7.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0098, code lost:
        if (r7 == null) goto L_0x009b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x009b, code lost:
        return null;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String m18668a(android.content.Context r7, java.lang.String r8, java.lang.String r9, java.lang.String r10) {
        /*
            r0 = 0
            android.content.res.AssetManager r7 = r7.getAssets()     // Catch: Throwable -> 0x007c
            java.io.InputStream r7 = r7.open(r8)     // Catch: Throwable -> 0x007c
            org.xmlpull.v1.XmlPullParserFactory r8 = org.xmlpull.v1.XmlPullParserFactory.newInstance()     // Catch: Throwable -> 0x0077
            r1 = 1
            r8.setNamespaceAware(r1)     // Catch: Throwable -> 0x0077
            org.xmlpull.v1.XmlPullParser r8 = r8.newPullParser()     // Catch: Throwable -> 0x0077
            java.lang.String r2 = "utf-8"
            r8.setInput(r7, r2)     // Catch: Throwable -> 0x0077
            int r2 = r8.getEventType()     // Catch: Throwable -> 0x0077
        L_0x001e:
            if (r2 == r1) goto L_0x0071
            int r2 = r8.next()     // Catch: Throwable -> 0x0077
            r3 = 2
            if (r2 != r3) goto L_0x001e
            java.lang.String r3 = r8.getName()     // Catch: Throwable -> 0x0077
            boolean r3 = r3.equals(r9)     // Catch: Throwable -> 0x0077
            if (r3 == 0) goto L_0x001e
            int r3 = r8.getAttributeCount()     // Catch: Throwable -> 0x0077
            r4 = 0
        L_0x0036:
            if (r4 >= r3) goto L_0x001e
            java.lang.String r5 = r8.getAttributeName(r4)     // Catch: Throwable -> 0x0077
            java.lang.String r6 = r8.getAttributeValue(r4)     // Catch: Throwable -> 0x0077
            java.lang.String r6 = r6.trim()     // Catch: Throwable -> 0x0077
            boolean r5 = r5.equals(r10)     // Catch: Throwable -> 0x0077
            if (r5 == 0) goto L_0x006e
            java.lang.String r8 = "AndroidUtil"
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: Throwable -> 0x0077
            r9.<init>()     // Catch: Throwable -> 0x0077
            java.lang.String r1 = "[getValueFromAssetFile] key = "
            r9.append(r1)     // Catch: Throwable -> 0x0077
            r9.append(r10)     // Catch: Throwable -> 0x0077
            java.lang.String r10 = ", value="
            r9.append(r10)     // Catch: Throwable -> 0x0077
            r9.append(r6)     // Catch: Throwable -> 0x0077
            java.lang.String r9 = r9.toString()     // Catch: Throwable -> 0x0077
            cn.jpush.android.helper.Logger.m18398d(r8, r9)     // Catch: Throwable -> 0x0077
            if (r7 == 0) goto L_0x006d
            r7.close()     // Catch: IOException -> 0x006d
        L_0x006d:
            return r6
        L_0x006e:
            int r4 = r4 + 1
            goto L_0x0036
        L_0x0071:
            if (r7 == 0) goto L_0x009b
        L_0x0073:
            r7.close()     // Catch: IOException -> 0x009b
            goto L_0x009b
        L_0x0077:
            r8 = move-exception
            goto L_0x007e
        L_0x0079:
            r8 = move-exception
            r7 = r0
            goto L_0x009d
        L_0x007c:
            r8 = move-exception
            r7 = r0
        L_0x007e:
            java.lang.String r9 = "AndroidUtil"
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: all -> 0x009c
            r10.<init>()     // Catch: all -> 0x009c
            java.lang.String r1 = "[getValueFromAssetFile] parseConfig error :"
            r10.append(r1)     // Catch: all -> 0x009c
            java.lang.String r8 = r8.getMessage()     // Catch: all -> 0x009c
            r10.append(r8)     // Catch: all -> 0x009c
            java.lang.String r8 = r10.toString()     // Catch: all -> 0x009c
            cn.jpush.android.helper.Logger.m18388w(r9, r8)     // Catch: all -> 0x009c
            if (r7 == 0) goto L_0x009b
            goto L_0x0073
        L_0x009b:
            return r0
        L_0x009c:
            r8 = move-exception
        L_0x009d:
            if (r7 == 0) goto L_0x00a2
            r7.close()     // Catch: IOException -> 0x00a2
        L_0x00a2:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.p141ad.C1320a.m18668a(android.content.Context, java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }

    /* renamed from: a */
    public static String m18665a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            int indexOf = str.indexOf("?");
            if (indexOf > 0) {
                str = str.substring(0, indexOf);
                if (TextUtils.isEmpty(str)) {
                    return "";
                }
            }
            return str.substring(str.lastIndexOf("."));
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: a */
    public static String m18662a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        try {
            MessageDigest instance = MessageDigest.getInstance("MD5");
            instance.update(bArr);
            return m18654b(instance.digest());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static void m18673a(Context context, Intent intent, String str) {
        if (intent != null) {
            String action = intent.getAction();
            if (JPushInterface.ACTION_NOTIFICATION_RECEIVED.equals(action) || JPushInterface.ACTION_NOTIFICATION_OPENED.equals(action)) {
                List<String> b = m18658b(context, intent, str);
                if (b == null || b.isEmpty()) {
                    Logger.m18387ww("AndroidUtil", "sendBroadcast failed again: receiver not found, action:" + intent.getAction());
                    return;
                }
                for (String str2 : b) {
                    try {
                        Intent intent2 = (Intent) intent.clone();
                        intent2.setComponent(new ComponentName(context.getPackageName(), str2));
                        if (TextUtils.isEmpty(str)) {
                            context.sendBroadcast(intent2);
                        } else {
                            context.sendBroadcast(intent2, str);
                        }
                    } catch (Exception e) {
                        Logger.m18387ww("AndroidUtil", "sendBroadcast failed again:" + e.getMessage() + ", action:" + intent.getAction());
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public static void m18667a(WebSettings webSettings) {
        webSettings.setUseWideViewPort(true);
        webSettings.setLoadWithOverviewMode(true);
        webSettings.setDomStorageEnabled(true);
        webSettings.setJavaScriptEnabled(true);
        webSettings.setDefaultTextEncodingName("UTF-8");
        webSettings.setSupportZoom(true);
        webSettings.setBuiltInZoomControls(true);
        if (Build.VERSION.SDK_INT >= 11) {
            webSettings.setDisplayZoomControls(false);
        }
        webSettings.setCacheMode(2);
        webSettings.setSaveFormData(false);
        webSettings.setSavePassword(false);
    }

    /* renamed from: a */
    public static void m18666a(final WebView webView) {
        try {
            if (Build.VERSION.SDK_INT >= 11) {
                webView.removeJavascriptInterface("searchBoxJavaBridge_");
                webView.removeJavascriptInterface("accessibility");
                webView.removeJavascriptInterface("accessibilityTraversal");
            }
            if (Build.VERSION.SDK_INT >= 21) {
                webView.getSettings().setMixedContentMode(0);
            }
        } catch (Throwable th) {
            Logger.m18396e("AndroidUtil", "fixSecure failed, error:" + th);
            if (Build.VERSION.SDK_INT >= 12) {
                webView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: cn.jpush.android.ad.a.1
                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewAttachedToWindow(View view) {
                        WebSettings settings = webView.getSettings();
                        if (settings != null) {
                            try {
                                Method declaredMethod = settings.getClass().getDeclaredMethod("removeJavascriptInterface", String.class);
                                if (declaredMethod != null) {
                                    declaredMethod.invoke(webView, "searchBoxJavaBridge_");
                                    declaredMethod.invoke(webView, "accessibility");
                                    declaredMethod.invoke(webView, "accessibilityTraversal");
                                }
                            } catch (Throwable th2) {
                                Logger.m18396e("AndroidUtil", "removeJavascriptInterface failed, error:" + th2);
                            }
                        }
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewDetachedFromWindow(View view) {
                    }
                });
            }
        }
    }

    /* renamed from: a */
    private static void m18663a(StringBuffer stringBuffer, byte b) {
        stringBuffer.append("0123456789ABCDEF".charAt((b >> 4) & 15));
        stringBuffer.append("0123456789ABCDEF".charAt(b & 15));
    }

    /* renamed from: a */
    public static boolean m18677a() {
        boolean z;
        try {
            z = Environment.getExternalStorageState().equals("mounted");
        } catch (Throwable th) {
            Logger.m18388w("AndroidUtil", "isSdcardExist exception: " + th);
            z = false;
        }
        if (!z) {
            Logger.m18398d("AndroidUtil", "SDCard is not mounted");
        }
        return z;
    }

    /* renamed from: a */
    public static boolean m18675a(Activity activity) {
        if (activity != null) {
            try {
                TypedArray obtainStyledAttributes = activity.getTheme().obtainStyledAttributes(new int[]{16842838, 16842841, 16842836, 16842840, 16843435});
                boolean z = obtainStyledAttributes.getBoolean(0, false);
                Drawable drawable = obtainStyledAttributes.getDrawable(1);
                int color = obtainStyledAttributes.getColor(2, -1);
                boolean z2 = obtainStyledAttributes.getBoolean(3, false);
                Drawable drawable2 = obtainStyledAttributes.getDrawable(4);
                Logger.m18398d("AndroidUtil", "notitle:" + z + ", overlay:" + drawable + ", color:" + color + ", translucent:" + z2 + "background:" + drawable2);
                obtainStyledAttributes.recycle();
                if (z && z2 && drawable == null && drawable2 == null && color == activity.getResources().getColor(17170445)) {
                    Logger.m18398d("AndroidUtil", "activity is Translucent theme");
                    return true;
                }
            } catch (Throwable th) {
                Logger.m18388w("AndroidUtil", "check TranslucentNotitleTheme failed: " + th.getMessage());
            }
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m18674a(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                return activeNetworkInfo.isConnected();
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m18672a(Context context, Class<?> cls) {
        if (context != null) {
            try {
                boolean z = !context.getPackageManager().queryIntentActivities(new Intent(context, cls), 0).isEmpty();
                return !z ? m18670a(context, context.getPackageName(), cls) != null : z;
            } catch (Throwable th) {
                Logger.m18397dd("AndroidUtil", "hasActivityResolves error:" + th.getMessage());
            }
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m18671a(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            Logger.m18388w("AndroidUtil", "[hasPermissionDefined] unexpected error, context: " + context + ", thePermission: " + str);
            return false;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                for (String str2 : packageManager.getPackageInfo(context.getPackageName(), 4096).requestedPermissions) {
                    if (str.equals(str2)) {
                        Logger.m18398d("AndroidUtil", "find permission: " + str);
                        return true;
                    }
                }
            }
        } catch (Throwable th) {
            Logger.m18387ww("AndroidUtil", "hasPermissionDefined error:" + th.getMessage());
        }
        Logger.m18388w("AndroidUtil", "not find permission: " + str);
        return false;
    }

    /* renamed from: a */
    public static boolean m18669a(Context context, String str, String str2) {
        if (m18646d(context, str)) {
            return true;
        }
        Logger.m18398d("AndroidUtil", "p not:" + str);
        try {
            return m18656b(context, str, str2);
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m18661a(Signature[] signatureArr) {
        for (Signature signature : signatureArr) {
            if (signature.toCharsString().toLowerCase().equals("308202eb30820254a00302010202044d36f7a4300d06092a864886f70d01010505003081b9310b300906035504061302383631123010060355040813094775616e67646f6e673111300f060355040713085368656e7a68656e31353033060355040a132c54656e63656e7420546563686e6f6c6f6779285368656e7a68656e2920436f6d70616e79204c696d69746564313a3038060355040b133154656e63656e74204775616e677a686f7520526573656172636820616e6420446576656c6f706d656e742043656e7465723110300e0603550403130754656e63656e74301e170d3131303131393134333933325a170d3431303131313134333933325a3081b9310b300906035504061302383631123010060355040813094775616e67646f6e673111300f060355040713085368656e7a68656e31353033060355040a132c54656e63656e7420546563686e6f6c6f6779285368656e7a68656e2920436f6d70616e79204c696d69746564313a3038060355040b133154656e63656e74204775616e677a686f7520526573656172636820616e6420446576656c6f706d656e742043656e7465723110300e0603550403130754656e63656e7430819f300d06092a864886f70d010101050003818d0030818902818100c05f34b231b083fb1323670bfbe7bdab40c0c0a6efc87ef2072a1ff0d60cc67c8edb0d0847f210bea6cbfaa241be70c86daf56be08b723c859e52428a064555d80db448cdcacc1aea2501eba06f8bad12a4fa49d85cacd7abeb68945a5cb5e061629b52e3254c373550ee4e40cb7c8ae6f7a8151ccd8df582d446f39ae0c5e930203010001300d06092a864886f70d0101050500038181009c8d9d7f2f908c42081b4c764c377109a8b2c70582422125ce545842d5f520aea69550b6bd8bfd94e987b75a3077eb04ad341f481aac266e89d3864456e69fba13df018acdc168b9a19dfd7ad9d9cc6f6ace57c746515f71234df3a053e33ba93ece5cd0fc15f3e389a3f365588a9fcb439e069d3629cd7732a13fff7b891499")) {
                Logger.m18398d("AndroidUtil", "check wx Signature validate pass");
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static String m18659b(Context context) {
        if (!TextUtils.isEmpty(f6519b)) {
            return f6519b;
        }
        try {
            f6519b = context.getPackageManager().getApplicationLabel(context.getPackageManager().getApplicationInfo(context.getPackageName(), 0)).toString();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return f6519b;
    }

    /* renamed from: b */
    public static String m18654b(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (byte b : bArr) {
            m18663a(stringBuffer, b);
        }
        return stringBuffer.toString();
    }

    /* renamed from: b */
    private static List<Class<?>> m18660b() {
        ArrayList arrayList = new ArrayList();
        try {
            arrayList.add(Class.forName("android.support.v4.content.FileProvider"));
        } catch (Throwable unused) {
        }
        try {
            arrayList.add(Class.forName("androidx.core.content.FileProvider"));
        } catch (Throwable unused2) {
        }
        return arrayList;
    }

    /* renamed from: b */
    public static List<String> m18658b(Context context, Intent intent, String str) {
        ArrayList arrayList = new ArrayList();
        try {
            List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
            PackageManager packageManager = context.getPackageManager();
            for (ResolveInfo resolveInfo : queryBroadcastReceivers) {
                if (resolveInfo.activityInfo != null) {
                    String str2 = resolveInfo.activityInfo.name;
                    if (!TextUtils.isEmpty(str2)) {
                        boolean z = true;
                        if (!TextUtils.isEmpty(str) && packageManager.checkPermission(str, resolveInfo.activityInfo.packageName) != 0) {
                            z = false;
                        }
                        if (z) {
                            arrayList.add(str2);
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return arrayList;
    }

    /* renamed from: b */
    public static boolean m18657b(Context context, String str) {
        try {
            boolean z = true;
            if (Build.VERSION.SDK_INT >= 23) {
                if (context.getApplicationInfo().targetSdkVersion < 23) {
                    String permissionToOp = AppOpsManager.permissionToOp(str);
                    if (!(permissionToOp == null || ((AppOpsManager) context.getSystemService("appops")).noteProxyOpNoThrow(permissionToOp, context.getPackageName()) == 0)) {
                        z = false;
                    }
                    return z;
                } else if (context.checkSelfPermission(str) != 0) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            Logger.m18388w("AndroidUtil", "checkPermission error:" + th.getMessage());
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m18656b(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        Logger.m18398d("AndroidUtil", "try d:" + str2);
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str2));
        if (!TextUtils.isEmpty(str)) {
            intent.setPackage(str);
        }
        return context.getPackageManager().resolveActivity(intent, 0) != null;
    }

    /* renamed from: b */
    public static boolean m18655b(String str) {
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            String trim = str.trim();
            z = trim.matches("^https?(.*)\\.(png|jpg|jpeg)(\\?.*)?$");
            if (!z) {
                Logger.m18388w("AndroidUtil", "Invalid url - " + trim);
            }
        } catch (Throwable unused) {
        }
        return z;
    }

    /* renamed from: c */
    private static String m18653c() {
        try {
            Class<?> cls = Class.forName("com.umeng.socialize.PlatformConfig");
            if (cls == null) {
                return null;
            }
            Field declaredField = cls.getDeclaredField("configs");
            declaredField.setAccessible(true);
            Map map = (Map) declaredField.get(cls);
            Class<?> cls2 = Class.forName("com.umeng.socialize.bean.SHARE_MEDIA");
            if (map == null) {
                return null;
            }
            Field declaredField2 = cls2.getDeclaredField("WEIXIN");
            declaredField2.setAccessible(true);
            Enum r1 = (Enum) declaredField2.get(cls2);
            Logger.m18398d("AndroidUtil", "[appid] enum weixin =" + r1.ordinal());
            Object obj = map.get(r1);
            Field declaredField3 = Class.forName("com.umeng.socialize.PlatformConfig$APPIDPlatform").getDeclaredField("appId");
            declaredField3.setAccessible(true);
            Object obj2 = declaredField3.get(obj);
            Logger.m18398d("AndroidUtil", "[getWxAppidByUmeng] wx appid =" + obj2);
            if (obj2 instanceof String) {
                return (String) obj2;
            }
            return null;
        } catch (Throwable th) {
            Logger.m18388w("AndroidUtil", "[getWxAppidByUmeng] failed  e=" + th.getMessage());
            return null;
        }
    }

    /* renamed from: c */
    public static List<String> m18651c(Context context, Intent intent, String str) {
        ArrayList arrayList = new ArrayList();
        try {
            List<ResolveInfo> queryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
            PackageManager packageManager = context.getPackageManager();
            for (ResolveInfo resolveInfo : queryIntentServices) {
                if (resolveInfo.serviceInfo != null) {
                    String str2 = resolveInfo.serviceInfo.name;
                    if (!TextUtils.isEmpty(str2)) {
                        boolean z = true;
                        if (!TextUtils.isEmpty(str) && packageManager.checkPermission(str, resolveInfo.activityInfo.packageName) != 0) {
                            z = false;
                        }
                        if (z) {
                            arrayList.add(str2);
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return arrayList;
    }

    /* renamed from: c */
    public static void m18650c(Context context, String str) {
        try {
            Intent g = m18640g(context);
            if (g != null) {
                if (!TextUtils.isEmpty(str)) {
                    g.putExtra("extra", str);
                }
                context.startActivity(g);
            }
        } catch (Throwable th) {
            Logger.m18397dd("AndroidUtil", "startMainActivity error:" + th.getMessage());
        }
    }

    /* renamed from: c */
    public static boolean m18652c(Context context) {
        if (m18671a(context, "android.permission.SYSTEM_ALERT_WINDOW")) {
            if (Build.VERSION.SDK_INT < 23) {
                return true;
            }
            if (Settings.canDrawOverlays(context)) {
                Logger.m18398d("AndroidUtil", "can over lay...");
                return true;
            }
            Logger.m18398d("AndroidUtil", "user no open draw overlay permission");
        }
        return false;
    }

    /* renamed from: c */
    public static boolean m18649c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String trim = str.trim();
        boolean matches = trim.matches("^[http|https]+://.*");
        if (!matches) {
            Logger.m18388w("AndroidUtil", "Invalid url - " + trim);
        }
        return matches;
    }

    /* renamed from: d */
    private static String m18648d() {
        Field[] declaredFields;
        Field[] declaredFields2;
        try {
            Class<?> cls = Class.forName("cn.jiguang.share.android.api.JShareInterface");
            if (cls == null) {
                return null;
            }
            for (Field field : cls.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(cls);
                Logger.m18398d("AndroidUtil", "platFormManager =" + obj);
                if (obj != null) {
                    for (Field field2 : obj.getClass().getDeclaredFields()) {
                        field2.setAccessible(true);
                        Object obj2 = field2.get(obj);
                        if (obj2 instanceof HashMap) {
                            Object obj3 = ((HashMap) obj2).get("Wechat");
                            if (obj3 instanceof HashMap) {
                                String str = (String) ((HashMap) obj3).get("AppId");
                                Logger.m18398d("AndroidUtil", "[getWxAppidByJiguang] wx appid=" + str);
                                return str;
                            }
                        }
                    }
                    continue;
                }
            }
            return null;
        } catch (Throwable th) {
            Logger.m18388w("AndroidUtil", "[getWxAppidByJiguangCode] failed " + th.getMessage());
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0039, code lost:
        cn.jpush.android.p141ad.C1320a.f6520c = r1.processName;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m18647d(android.content.Context r3) {
        /*
            java.lang.String r0 = cn.jpush.android.p141ad.C1320a.f6520c
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x000b
            java.lang.String r3 = cn.jpush.android.p141ad.C1320a.f6520c
            return r3
        L_0x000b:
            android.content.Context r3 = cn.jpush.android.local.JPushConstants.getAppContext(r3)     // Catch: Throwable -> 0x003e
            r0 = 0
            if (r3 == 0) goto L_0x001b
            java.lang.String r0 = "activity"
            java.lang.Object r3 = r3.getSystemService(r0)     // Catch: Throwable -> 0x003e
            r0 = r3
            android.app.ActivityManager r0 = (android.app.ActivityManager) r0     // Catch: Throwable -> 0x003e
        L_0x001b:
            if (r0 == 0) goto L_0x0059
            int r3 = android.os.Process.myPid()     // Catch: Throwable -> 0x003e
            java.util.List r0 = r0.getRunningAppProcesses()     // Catch: Throwable -> 0x003e
            java.util.Iterator r0 = r0.iterator()     // Catch: Throwable -> 0x003e
        L_0x0029:
            boolean r1 = r0.hasNext()     // Catch: Throwable -> 0x003e
            if (r1 == 0) goto L_0x0059
            java.lang.Object r1 = r0.next()     // Catch: Throwable -> 0x003e
            android.app.ActivityManager$RunningAppProcessInfo r1 = (android.app.ActivityManager.RunningAppProcessInfo) r1     // Catch: Throwable -> 0x003e
            int r2 = r1.pid     // Catch: Throwable -> 0x003e
            if (r2 != r3) goto L_0x0029
            java.lang.String r3 = r1.processName     // Catch: Throwable -> 0x003e
            cn.jpush.android.p141ad.C1320a.f6520c = r3     // Catch: Throwable -> 0x003e
            goto L_0x0059
        L_0x003e:
            r3 = move-exception
            java.lang.String r0 = "AndroidUtil"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "#unexcepted - getCurProcessName failed:"
            r1.append(r2)
            java.lang.String r3 = r3.getMessage()
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            cn.jpush.android.helper.Logger.m18387ww(r0, r3)
        L_0x0059:
            java.lang.String r3 = cn.jpush.android.p141ad.C1320a.f6520c
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.p141ad.C1320a.m18647d(android.content.Context):java.lang.String");
    }

    /* renamed from: d */
    public static String m18645d(String str) {
        if (str == null || "".equals(str)) {
            return null;
        }
        return m18662a(str.getBytes());
    }

    /* renamed from: d */
    public static boolean m18646d(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return context.getPackageManager().getPackageInfo(str, 0) != null;
    }

    /* renamed from: e */
    public static void m18644e(Context context) {
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                String d = m18647d(context);
                String packageName = context.getPackageName();
                if (d != null && packageName != null && !packageName.equals(d)) {
                    WebView.setDataDirectorySuffix(d);
                    Logger.m18398d("AndroidUtil", "setDataDirectorySuffix =" + d);
                }
            }
        } catch (Throwable th) {
            Logger.m18396e("AndroidUtil", "fixWebViewProcess e:" + th);
        }
    }

    /* renamed from: e */
    public static boolean m18643e(Context context, String str) {
        try {
            PackageManager packageManager = context.getPackageManager();
            Intent intent = new Intent(str);
            intent.addCategory(context.getPackageName());
            return !packageManager.queryIntentActivities(intent, 0).isEmpty();
        } catch (Throwable th) {
            Logger.m18397dd("AndroidUtil", "hasActivityIntentFilter error:" + th.getMessage());
            return true;
        }
    }

    /* renamed from: f */
    public static String m18641f(Context context, String str) {
        return context.getPackageName() + "." + str;
    }

    /* renamed from: f */
    public static void m18642f(Context context) {
        m18650c(context, null);
    }

    /* renamed from: g */
    public static Intent m18640g(Context context) {
        Throwable th;
        Intent intent = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            String packageName = context.getApplicationContext().getPackageName();
            if (!TextUtils.isEmpty(packageName)) {
                Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(packageName);
                try {
                    if (launchIntentForPackage == null) {
                        Logger.m18387ww("AndroidUtil", "Can't get launch intent for this package!");
                        return null;
                    }
                    int i = 268435456;
                    if (Build.VERSION.SDK_INT >= 11) {
                        i = 268468224;
                    }
                    launchIntentForPackage.addFlags(i);
                    return launchIntentForPackage;
                } catch (Throwable th2) {
                    th = th2;
                    intent = launchIntentForPackage;
                    Logger.m18388w("AndroidUtil", "getLaunchIntent error:" + th.getMessage());
                    return intent;
                }
            } else {
                Logger.m18387ww("AndroidUtil", "The package with the given name cannot be found!");
                return null;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: g */
    public static String m18639g(Context context, String str) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 64);
            if (packageInfo == null) {
                return null;
            }
            return m18662a(packageInfo.signatures[0].toByteArray());
        } catch (Throwable th) {
            Logger.m18398d("AndroidUtil", "[getAppSignMD5] failed :" + th.getMessage());
            return null;
        }
    }

    /* renamed from: h */
    public static int m18637h(Context context, String str) {
        if (context == null) {
            return -1;
        }
        try {
            return context.getPackageManager().getPackageInfo(str, 0).versionCode;
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* renamed from: h */
    public static boolean m18638h(Context context) {
        String str;
        String str2;
        Logger.m18397dd("AndroidUtil", "action:checkValidManifest");
        if (!m18672a(context, PushActivity.class)) {
            Logger.m18388w("AndroidUtil", "AndroidManifest.xml missing required activity: " + PushActivity.class.getCanonicalName());
        }
        if (!m18672a(context, PopWinActivity.class)) {
            Logger.m18387ww("AndroidUtil", "AndroidManifest.xml missing activity: " + PopWinActivity.class.getCanonicalName());
            Logger.m18387ww("AndroidUtil", "You will unable to use pop-window rich push type.");
        }
        if (!m18643e(context, "cn.jpush.android.ui.PushActivity")) {
            Logger.m18388w("AndroidUtil", "AndroidManifest.xml missing required intent filter for PushActivity: cn.jpush.android.ui.PushActivity");
        }
        if (!m18672a(context, JNotifyActivity.class)) {
            str = "AndroidUtil";
            str2 = "AndroidManifest.xml missing required activity: " + JNotifyActivity.class.getCanonicalName();
        } else if (TextUtils.isEmpty(JPushConstants.getMessageReceiverClass(context))) {
            str = "AndroidUtil";
            str2 = "AndroidManifest.xml missing required receiver: please custom receiver extends JPushMessageReceiver";
        } else {
            boolean i = m18636i(context);
            C1406b.m18211a(context, i);
            if (i) {
                return true;
            }
            Logger.m18387ww("AndroidUtil", "You will unable to use install app of in-app message.");
            return true;
        }
        Logger.m18394ee(str, str2);
        return false;
    }

    /* renamed from: i */
    public static boolean m18636i(Context context) {
        boolean k = m18634k(context);
        if (!k) {
            Logger.m18387ww("AndroidUtil", "AndroidManifest.xml missing required FileProvider or meta-data is wrong");
        }
        if (Build.VERSION.SDK_INT >= 24) {
            Logger.m18398d("AndroidUtil", "current android version large N, check permission: android.permission.REQUEST_INSTALL_PACKAGES");
            if (k && !(k = m18671a(context, "android.permission.REQUEST_INSTALL_PACKAGES"))) {
                Logger.m18387ww("AndroidUtil", "AndroidManifest.xml missing apk install required permission, android.permission.REQUEST_INSTALL_PACKAGES");
            }
        }
        return k;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006d A[Catch: Throwable -> 0x0125, TryCatch #0 {Throwable -> 0x0125, blocks: (B:15:0x0040, B:17:0x005a, B:19:0x006d, B:21:0x0095, B:22:0x0099, B:24:0x009f, B:27:0x00ae, B:29:0x00b6, B:31:0x00e2, B:32:0x00e6, B:34:0x00ec, B:36:0x0102, B:37:0x011d), top: B:45:0x0040 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.content.pm.ProviderInfo m18635j(android.content.Context r11) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.p141ad.C1320a.m18635j(android.content.Context):android.content.pm.ProviderInfo");
    }

    /* renamed from: k */
    public static boolean m18634k(Context context) {
        try {
        } catch (Throwable th) {
            Logger.m18397dd("AndroidUtil", "hasFileProviderResolves error:" + th.getMessage());
        }
        if (Build.VERSION.SDK_INT < 24) {
            Logger.m18398d("AndroidUtil", "current android version low N, not check FileProvider");
            return true;
        } else if (context == null) {
            Logger.m18388w("AndroidUtil", "[hasFileProviderResolves] unexpected context is null");
            return false;
        } else {
            ProviderInfo j = m18635j(context);
            if (j == null) {
                Logger.m18387ww("AndroidUtil", "not found FileProvider");
            } else if (j.grantUriPermissions) {
                Logger.m18397dd("AndroidUtil", "find authority: " + j.authority + " and uri permission is ok");
                return true;
            } else {
                Logger.m18387ww("AndroidUtil", "Found ProviderFile, but no authority: " + j.authority + ", not grant uri permission");
            }
            return false;
        }
    }

    /* renamed from: l */
    public static boolean m18633l(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        try {
            runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
        } catch (Throwable th) {
            Logger.m18387ww("AndroidUtil", "[isAppOnForeground] error:" + th.getMessage());
        }
        if (runningAppProcesses == null) {
            return C1406b.f6884b;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.processName.equals(context.getPackageName()) && runningAppProcessInfo.importance == 100) {
                return true;
            }
        }
        return C1406b.f6884b;
    }

    /* renamed from: m */
    public static boolean m18632m(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.tencent.mm", 64);
            if (packageInfo == null) {
                return false;
            }
            return m18661a(packageInfo.signatures);
        } catch (Throwable th) {
            Logger.m18398d("AndroidUtil", "[isWXAppInstalled] check failed :" + th.getMessage());
            return false;
        }
    }

    /* renamed from: n */
    public static boolean m18631n(Context context) {
        try {
            if (context.getPackageManager().getApplicationInfo("com.tencent.mm", 128).metaData.getInt("com.tencent.mm.BuildInfo.OPEN_SDK_VERSION", 0) >= 620823808) {
            }
        } catch (Throwable unused) {
        }
        return true;
    }

    /* renamed from: o */
    public static String m18630o(Context context) {
        String c = m18653c();
        if (TextUtils.isEmpty(c)) {
            c = m18624u(context);
            if (TextUtils.isEmpty(c)) {
                c = m18623v(context);
                if (TextUtils.isEmpty(c)) {
                    c = m18648d();
                    if (TextUtils.isEmpty(c)) {
                        c = m18625t(context);
                        if (!TextUtils.isEmpty(c)) {
                        }
                    }
                }
            }
        }
        return c;
    }

    /* renamed from: p */
    public static int m18629p(Context context) {
        String q = m18628q(context);
        if (TextUtils.isEmpty(q)) {
            return 0;
        }
        if ("wifi".equals(q)) {
            return 1;
        }
        if ("2g".equals(q)) {
            return 2;
        }
        if ("3g".equals(q)) {
            return 3;
        }
        if ("4g".equals(q)) {
            return 4;
        }
        return "5g".equals(q) ? 5 : 0;
    }

    /* renamed from: q */
    public static String m18628q(Context context) {
        String a;
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                return "unknown";
            }
            if (activeNetworkInfo.getType() == 1) {
                a = "wifi";
            } else if (activeNetworkInfo.getType() != 0) {
                return "unknown";
            } else {
                a = m18676a(activeNetworkInfo.getSubtype());
            }
            return a;
        } catch (Throwable th) {
            Logger.m18388w("AndroidUtil", "get current net type no permission, " + th.getMessage());
            return "unknown";
        }
    }

    /* renamed from: r */
    public static String m18627r(Context context) {
        ComponentInfo a;
        try {
        } catch (Throwable th) {
            Logger.m18398d("AndroidUtil", "getUserServiceClass failed:" + th);
        }
        if (f6518a != null) {
            return f6518a;
        }
        Intent intent = new Intent();
        intent.setAction(JConstants.USER_SERVICE_ACTION);
        intent.setPackage(context.getPackageName());
        List<String> c = m18651c(context, intent, "");
        if (c != null && c.size() >= 1 && JCommonService.class.isAssignableFrom(Class.forName(c.get(0)))) {
            f6518a = c.get(0);
            Logger.m18391ii("AndroidUtil", "found userServiceClass :" + f6518a + " by getCommonServiceNames");
        }
        if (TextUtils.isEmpty(f6518a) && (a = m18670a(context, context.getPackageName(), JCommonService.class)) != null) {
            f6518a = a.name;
            Logger.m18391ii("AndroidUtil", "found userServiceClass :" + f6518a + " by getComponentInfo");
        }
        if (TextUtils.isEmpty(f6518a)) {
            f6518a = "";
        }
        return f6518a;
    }

    /* renamed from: s */
    public static Activity m18626s(Context context) {
        if (context != null) {
            try {
                Class<?> cls = Class.forName("android.app.ActivityThread");
                Object invoke = cls.getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
                Field declaredField = cls.getDeclaredField("mActivities");
                declaredField.setAccessible(true);
                Map map = (Map) declaredField.get(invoke);
                if (map == null) {
                    Logger.m18388w("AndroidUtil", "get current activities for currentActivityThread, activities is null");
                    return null;
                }
                for (Object obj : map.values()) {
                    Class<?> cls2 = obj.getClass();
                    Field declaredField2 = cls2.getDeclaredField("paused");
                    declaredField2.setAccessible(true);
                    if (!declaredField2.getBoolean(obj)) {
                        Field declaredField3 = cls2.getDeclaredField("activity");
                        declaredField3.setAccessible(true);
                        Activity activity = (Activity) declaredField3.get(obj);
                        if (activity == null) {
                            Logger.m18388w("AndroidUtil", "[getCurrentActivity] activity is null");
                            return null;
                        } else if (!activity.getPackageName().equals(context.getPackageName())) {
                            Logger.m18388w("AndroidUtil", "current activity packageName: " + activity.getPackageName() + ", appPackageName: " + context.getPackageName());
                            return null;
                        } else {
                            Logger.m18398d("AndroidUtil", "getCurrentActivity: " + activity.getLocalClassName());
                            return activity;
                        }
                    }
                }
            } catch (Throwable th) {
                Logger.m18388w("AndroidUtil", "[getCurrentActivity] error: " + th.getMessage());
            }
        }
        return null;
    }

    /* renamed from: t */
    private static String m18625t(Context context) {
        try {
            if (Class.forName("cn.jiguang.share.android.api.JShareInterface") == null) {
                return null;
            }
            String a = m18668a(context, "JGShareSDK.xml", "Wechat", "AppId");
            if (TextUtils.isEmpty(a)) {
                a = m18668a(context, "JGShareSDK.conf", "Wechat", "AppId");
            }
            Logger.m18398d("AndroidUtil", "[getWxAppidByJiguangFile] wx appid=" + a);
            return a;
        } catch (Throwable th) {
            Logger.m18388w("AndroidUtil", "[getWxAppidByJiguangFile]  failed :" + th.getMessage());
            return null;
        }
    }

    /* renamed from: u */
    private static String m18624u(Context context) {
        try {
            if (Class.forName("cn.jiguang.share.android.api.JShareInterface") == null) {
                return null;
            }
            String string = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getString("wxAppId");
            Logger.m18398d("AndroidUtil", "[getWxAppidByShareMeta] share sdk meta wxid=" + string);
            return string;
        } catch (Throwable th) {
            Logger.m18388w("AndroidUtil", "[getWxAppidByShareMeta]  error :" + th.getMessage());
            return null;
        }
    }

    /* renamed from: v */
    private static String m18623v(Context context) {
        try {
            if (Class.forName("cn.sharesdk.onekeyshare.OnekeyShare") == null) {
                return null;
            }
            String a = m18668a(context, "ShareSDK.xml", "Wechat", "AppId");
            Logger.m18398d("AndroidUtil", "[getWxAppidByShareFile] share sdk wxid=" + a);
            return a;
        } catch (Throwable th) {
            Logger.m18388w("AndroidUtil", "[getWxAppidByShareFile] failed :" + th.getMessage());
            return null;
        }
    }
}
