package com.one.cucumber.utils;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.media.MediaScannerConnection;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Proxy;
import android.net.Uri;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.provider.Settings;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.content.FileProvider;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.TranslateAnimation;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import co.tinode.tinodesdk.model.VCard;
import com.alipay.sdk.util.C2794j;
import com.amazonaws.services.p092s3.internal.crypto.JceEncryptionConstants;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.base.BaseApplication;
import com.one.cucumber.base.BaseFragment;
import com.one.cucumber.constants.C8890b;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.GameBean;
import com.one.cucumber.entity.SignListBean;
import com.one.cucumber.entity.TopicBean;
import com.one.cucumber.entity.UploadInfo;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p282e.p284b.C8945d;
import com.one.cucumber.p287g.C8967c;
import com.one.cucumber.p290i.C8987b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.login.BindPhoneActivity;
import com.one.cucumber.p292ui.mine.EditUploadArticleActivity;
import com.one.cucumber.p292ui.mine.EditUploadInfoActivity;
import com.one.cucumber.p292ui.mine.UploadActivity;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.widget.C11019c;
import com.one.cucumber.widget.C11055j;
import com.one.cucumber.widget.GridItemDecoration;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.success.wtsecret.wtsecret.C12034g;
import com.success.wtsecret.wtsecret.C12038i;
import com.tbruyelle.rxpermissions2.RxPermissions;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import com.umeng.commonsdk.proguard.C16075n;
import com.umeng.socialize.net.dplus.C16398a;
import com.umeng.socialize.net.utils.C16443b;
import com.xiaomi.mipush.sdk.C16737c;
import com.zhihu.matisse.C17381b;
import com.zhihu.matisse.C17384c;
import com.zhihu.matisse.MimeType;
import com.zhihu.matisse.internal.entity.C17399a;
import com.zhihu.matisse.internal.p456ui.widget.CropImageView;
import com.zhihu.matisse.p452b.p453a.C17383a;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.jetbrains.annotations.AbstractC21187e;
import org.xutils.common.Callback;

/* renamed from: com.one.cucumber.utils.c */
/* loaded from: classes3.dex */
public class C10680c {

    /* renamed from: b */
    public static final int f36274b = 20190101;

    /* renamed from: c */
    public static final int f36275c = 828374729;

    /* renamed from: g */
    private static final String f36279g = "16-Bytes--String";

    /* renamed from: a */
    public static List<String> f36273a = new ArrayList();

    /* renamed from: f */
    private static Context f36278f = BaseApplication.application();

    /* renamed from: d */
    static char f36276d = 1;

    /* renamed from: e */
    public static long f36277e = 0;

    /* renamed from: h */
    private static Map<String, Long> f36280h = new HashMap();

    /* renamed from: a */
    public static void m36337a(Activity activity, boolean z, Callback.SampleCallback<String> sampleCallback) {
    }

    /* renamed from: a */
    private static boolean m36347a(char c) {
        return c == 0 || c == '\t' || c == '\n' || c == '\r' || (c >= ' ' && c <= 55295) || ((c >= 57344 && c <= 65533) || (c >= 0 && c <= 65535));
    }

    static {
        m36350B();
    }

    /* renamed from: B */
    private static void m36350B() {
        try {
            InputStream open = f36278f.getAssets().open("oldVersions.txt");
            if (open != null) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(open));
                while (true) {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            return;
                        }
                        if (!readLine.startsWith("#")) {
                            f36273a.add(readLine);
                        }
                    } catch (IOException unused) {
                        return;
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public static Resources m36349a() {
        return f36278f.getResources();
    }

    /* renamed from: b */
    public static boolean m36318b() {
        return Build.VERSION.SDK_INT >= 23;
    }

    /* renamed from: c */
    public static boolean m36306c() {
        return Build.VERSION.SDK_INT >= 24;
    }

    /* renamed from: d */
    public static boolean m36302d() {
        return Build.VERSION.SDK_INT >= 26;
    }

    /* renamed from: a */
    public static String m36321a(boolean z) {
        StringBuffer stringBuffer = new StringBuffer();
        if (!m36318b()) {
            stringBuffer.append(m36298e());
            stringBuffer.append(C2794j.f5764b);
        } else if (z) {
            stringBuffer.append(m36298e());
            stringBuffer.append(C2794j.f5764b);
        }
        stringBuffer.append(m36295f());
        stringBuffer.append(C2794j.f5764b);
        stringBuffer.append(m36292g());
        stringBuffer.append(C2794j.f5764b);
        return !TextUtils.isEmpty(stringBuffer) ? C10625ah.m36632b(stringBuffer.toString()) : "";
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: e */
    public static String m36298e() {
        return ((TelephonyManager) f36278f.getSystemService("phone")).getDeviceId();
    }

    /* renamed from: f */
    public static String m36295f() {
        return Build.SERIAL;
    }

    /* renamed from: g */
    public static String m36292g() {
        return Settings.Secure.getString(BaseApplication.application().getContentResolver(), C16443b.f51489a);
    }

    /* renamed from: h */
    public static String m36289h() {
        String f = C10633an.m36595a().m36566f(C8911g.f29067c);
        if (!TextUtils.isEmpty(f)) {
            return f;
        }
        String a = C10620ad.m36684a();
        StringBuffer stringBuffer = new StringBuffer(a.substring(0, a.length() - 1));
        stringBuffer.insert(20, 2);
        C10633an.m36595a().m36582a(C8911g.f29067c, stringBuffer.toString());
        C10624ag.m36660a("Apputil", "getSeq :" + ((Object) stringBuffer));
        return stringBuffer.toString();
    }

    /* renamed from: i */
    public static String m36287i() {
        return Build.MODEL;
    }

    /* renamed from: j */
    public static String m36285j() {
        return Build.BRAND;
    }

    /* renamed from: k */
    public static String m36283k() {
        return Build.VERSION.RELEASE;
    }

    /* renamed from: l */
    public static String m36281l() {
        String f = C10633an.m36595a().m36566f(C8911g.f29071g);
        if (!TextUtils.isEmpty(f)) {
            return f;
        }
        WifiManager wifiManager = (WifiManager) BaseApplication.application().getApplicationContext().getSystemService(AopConstants.WIFI);
        if (!wifiManager.isWifiEnabled()) {
            try {
                Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
                while (networkInterfaces.hasMoreElements()) {
                    Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                    while (inetAddresses.hasMoreElements()) {
                        InetAddress nextElement = inetAddresses.nextElement();
                        if (!nextElement.isLoopbackAddress()) {
                            f = nextElement.getHostAddress();
                        }
                    }
                }
            } catch (SocketException e) {
                e.printStackTrace();
            }
        } else {
            f = m36301d(wifiManager.getConnectionInfo().getIpAddress());
        }
        C10633an.m36595a().m36582a(C8911g.f29071g, f);
        return f;
    }

    /* renamed from: d */
    private static String m36301d(int i) {
        return (i & 255) + "." + ((i >> 8) & 255) + "." + ((i >> 16) & 255) + "." + ((i >> 24) & 255);
    }

    /* renamed from: m */
    public static String m36279m() {
        try {
            WifiManager wifiManager = (WifiManager) f36278f.getSystemService(AopConstants.WIFI);
            WifiInfo connectionInfo = wifiManager == null ? null : wifiManager.getConnectionInfo();
            if (connectionInfo == null || TextUtils.isEmpty(connectionInfo.getMacAddress())) {
                return "00:00:00:00:00:00";
            }
            return connectionInfo.getMacAddress();
        } catch (Exception e) {
            e.printStackTrace();
            return "00:00:00:00:00:00";
        }
    }

    /* renamed from: n */
    public static String m36277n() {
        try {
            Bundle bundle = f36278f.getPackageManager().getApplicationInfo(f36278f.getPackageName(), 128).metaData;
            if (bundle == null) {
                return "cucumber_android";
            }
            String string = bundle.getString("CHANNEL");
            return TextUtils.isEmpty(string) ? "cucumber_android" : string;
        } catch (Exception e) {
            e.printStackTrace();
            return "cucumber_android";
        }
    }

    /* renamed from: o */
    public static boolean m36275o() {
        Resources a = m36349a();
        int identifier = a.getIdentifier("config_showNavigationBar", "bool", "android");
        boolean z = identifier > 0 ? a.getBoolean(identifier) : false;
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            String str = (String) cls.getMethod("get", String.class).invoke(cls, "qemu.hw.mainkeys");
            if ("1".equals(str)) {
                return false;
            }
            if ("0".equals(str)) {
                return true;
            }
            return z;
        } catch (Exception unused) {
            return z;
        }
    }

    /* renamed from: p */
    public static List<String> m36273p() {
        ArrayList arrayList = new ArrayList();
        Intent intent = new Intent();
        intent.setAction("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.APP_MARKET");
        List<ResolveInfo> queryIntentActivities = f36278f.getPackageManager().queryIntentActivities(intent, 0);
        int size = queryIntentActivities.size();
        for (int i = 0; i < size; i++) {
            String str = queryIntentActivities.get(i).activityInfo.packageName;
            C10624ag.m36657b("UpdateManager", "应用市场包名：" + str);
            arrayList.add(str);
        }
        return arrayList;
    }

    /* renamed from: q */
    public static void m36271q() {
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.APP_MARKET");
        intent.addFlags(C16398a.f51297ad);
        f36278f.startActivity(intent);
    }

    /* renamed from: r */
    public static void m36269r() {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse("market://details?id=" + m36263u()));
        f36278f.startActivity(intent);
    }

    /* renamed from: a */
    public static void m36327a(String str) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        intent.addFlags(C16398a.f51297ad);
        f36278f.startActivity(intent);
    }

    /* renamed from: s */
    public static int m36267s() {
        try {
            return f36278f.getPackageManager().getPackageInfo(f36278f.getPackageName(), 0).versionCode;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    /* renamed from: t */
    public static String m36265t() {
        try {
            return f36278f.getPackageManager().getPackageInfo(f36278f.getPackageName(), 0).versionName;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: u */
    public static String m36263u() {
        try {
            return f36278f.getPackageManager().getPackageInfo(f36278f.getPackageName(), 0).packageName;
        } catch (Exception e) {
            e.printStackTrace();
            return "com.tape.melbourne";
        }
    }

    /* renamed from: b */
    public static String m36311b(String str) {
        try {
            return f36278f.getPackageManager().getPackageArchiveInfo(str, 1).versionName;
        } catch (Exception e) {
            e.printStackTrace();
            return "0";
        }
    }

    /* renamed from: c */
    public static void m36304c(String str) {
        Uri uri;
        File file = new File(str);
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setFlags(C16398a.f51297ad);
        if (m36306c()) {
            intent.addFlags(1);
            Context context = f36278f;
            uri = FileProvider.getUriForFile(context, m36263u() + ".apkProvider", file);
        } else {
            uri = Uri.fromFile(file);
        }
        intent.setDataAndType(uri, "application/vnd.android.package-archive");
        f36278f.startActivity(intent);
    }

    /* renamed from: a */
    public static boolean m36324a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            String[] split = str.split("\\.");
            String[] split2 = str2.split("\\.");
            int length = split.length;
            int length2 = split2.length;
            if (length2 > length) {
                String[] strArr = new String[length2];
                for (int i = 0; i < length; i++) {
                    strArr[i] = split[i];
                }
                for (int i2 = length; i2 < length2; i2++) {
                    strArr[i2] = "0";
                }
                split = strArr;
            } else if (length2 < length) {
                String[] strArr2 = new String[length];
                for (int i3 = 0; i3 < length2; i3++) {
                    strArr2[i3] = split2[i3];
                }
                while (length2 < length) {
                    strArr2[length2] = "0";
                    length2++;
                }
                split2 = strArr2;
            }
            for (int i4 = 0; i4 < length; i4++) {
                try {
                    int parseInt = Integer.parseInt(split2[i4]);
                    int parseInt2 = Integer.parseInt(split[i4]);
                    if (parseInt < parseInt2) {
                        return false;
                    }
                    if (parseInt > parseInt2) {
                        return true;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return false;
    }

    /* renamed from: v */
    public static void m36262v() {
        C10651az.m36458a().m36441b();
        System.gc();
        Process.killProcess(Process.myPid());
        System.exit(0);
        f36278f = null;
    }

    /* renamed from: w */
    public static boolean m36261w() {
        NetworkInfo activeNetworkInfo;
        Context context = f36278f;
        if (context == null || (activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo()) == null) {
            return false;
        }
        return activeNetworkInfo.isConnected();
    }

    /* renamed from: b */
    public static boolean m36309b(boolean z) {
        if (m36261w() || !z) {
            return false;
        }
        C10650ay.m36466a("无网络连接，请检查网络", 0);
        return true;
    }

    /* renamed from: a */
    public static String m36336a(Context context) {
        String str;
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return "mobile";
        }
        String typeName = activeNetworkInfo.getTypeName();
        if (typeName.equalsIgnoreCase("WIFI")) {
            str = AopConstants.WIFI;
        } else if (typeName.equalsIgnoreCase(VCard.TYPE_MOBILE)) {
            Proxy.getDefaultHost();
            return "mobile";
        } else {
            str = "";
        }
        return str;
    }

    /* renamed from: d */
    public static boolean m36300d(String str) {
        try {
            return Pattern.compile("1\\d{10}").matcher(str).matches();
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: e */
    public static String m36297e(String str) {
        if (TextUtils.isEmpty(str) || str.length() <= 6) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (i < 3 || i > 6) {
                sb.append(charAt);
            } else {
                sb.append('*');
            }
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static String m36345a(int i, Object... objArr) {
        Resources resources = f36278f.getResources();
        return resources != null ? resources.getString(i, objArr) : "";
    }

    /* renamed from: a */
    public static String m36346a(int i) {
        Resources a = m36349a();
        return a != null ? a.getString(i) : "";
    }

    /* renamed from: f */
    public static boolean m36294f(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!m36347a(str.charAt(i))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static void m36332a(LinearLayoutManager linearLayoutManager, RecyclerView recyclerView, int i) {
        int findFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int findLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        if (i <= findFirstVisibleItemPosition) {
            recyclerView.scrollToPosition(i);
        } else if (i <= findLastVisibleItemPosition) {
            recyclerView.scrollBy(0, recyclerView.getChildAt(i - findFirstVisibleItemPosition).getTop());
        } else {
            recyclerView.scrollToPosition(i);
        }
    }

    /* renamed from: g */
    public static final boolean m36291g(String str) {
        if (str == null || "".equals(str.trim())) {
            return false;
        }
        return str.matches("^[0-9]*$");
    }

    /* renamed from: h */
    public static final boolean m36288h(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.matches("^[a-zA-Z][0-9a-zA-Z]{5,19}");
        }
        return false;
    }

    /* renamed from: i */
    public static final String m36286i(String str) {
        String[] split = C12038i.m31565d(str, C12034g.m31585a().m31583b()).split(C16737c.f52602r);
        ArrayList arrayList = new ArrayList();
        for (String str2 : split) {
            arrayList.add(C12038i.m31570b(str2));
        }
        return (String) arrayList.get(0);
    }

    /* renamed from: a */
    public static void m36331a(MotionEvent motionEvent, View view, Activity activity) {
        if (view != null) {
            try {
                if (view instanceof EditText) {
                    int[] iArr = {0, 0};
                    view.getLocationInWindow(iArr);
                    int i = iArr[0];
                    int i2 = iArr[1];
                    int width = view.getWidth() + i;
                    int height = view.getHeight() + i2;
                    if (motionEvent.getRawX() < i || motionEvent.getRawX() > width || motionEvent.getY() < i2 || motionEvent.getRawY() > height) {
                        ((InputMethodManager) activity.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 2);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: b */
    public static final int m36317b(int i) {
        return new Random().nextInt(i);
    }

    /* renamed from: j */
    public static final void m36284j(String str) {
        RuntimeException runtimeException = new RuntimeException("here");
        runtimeException.fillInStackTrace();
        C10624ag.m36653d(str, "Called: " + runtimeException);
    }

    /* renamed from: k */
    public static String m36282k(String str) {
        String str2;
        return C10698f.m36219a((C12038i.m31567c(str + (char) 1 + C10635ap.m36545a(1), System.currentTimeMillis() + C10635ap.m36545a(3)) + (char) 1 + C10698f.m36219a(str2, 8)).replace("\n", ""), 8).replace("\n", "");
    }

    /* renamed from: l */
    public static String m36280l(String str) {
        char[] charArray = str.toCharArray();
        for (int i = 0; i < charArray.length; i++) {
            charArray[i] = (char) (charArray[i] ^ 5013);
        }
        return String.valueOf(charArray);
    }

    /* renamed from: m */
    public static String m36278m(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        char[] charArray = str.toCharArray();
        for (int i = 0; i < charArray.length; i++) {
            charArray[i] = (char) (charArray[i] ^ 65225);
        }
        return String.valueOf(charArray);
    }

    /* renamed from: n */
    public static String m36276n(String str) throws Exception {
        String b = C10698f.m36215b(str, 8);
        String str2 = b.split(f36276d + "")[0];
        String g = m36290g(str2, C10698f.m36215b(b.split(f36276d + "")[1], 8));
        return g.split(f36276d + "")[0];
    }

    /* renamed from: g */
    private static String m36290g(String str, String str2) throws Exception {
        byte[] e = C10698f.m36212e(str);
        SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(), JceEncryptionConstants.f8529a);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(f36279g.getBytes());
        Cipher cipher = Cipher.getInstance(JceEncryptionConstants.f8530b);
        cipher.init(2, secretKeySpec, ivParameterSpec);
        return new String(cipher.doFinal(e), StandardCharsets.UTF_8);
    }

    /* renamed from: a */
    public static void m36330a(View view, float f, float f2, float f3, float f4) {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, f, 1, f2, 1, f3, 1, f4);
        translateAnimation.setDuration(500L);
        translateAnimation.setFillAfter(true);
        translateAnimation.setFillEnabled(true);
        view.startAnimation(translateAnimation);
    }

    /* renamed from: b */
    public static String[] m36310b(String str, String str2) {
        if (str.length() < str2.length()) {
            return m36323a(str, str2, 0, str.length());
        }
        String[] a = m36323a(str2, str, 0, str2.length());
        return new String[]{a[1], a[0]};
    }

    /* renamed from: a */
    private static String[] m36323a(String str, String str2, int i, int i2) {
        String[] strArr = {str, str2};
        int length = strArr[0].length();
        while (length > 0) {
            int i3 = i;
            while (true) {
                if (i3 < (i2 - length) + 1) {
                    int i4 = i3 + length;
                    int indexOf = strArr[1].indexOf(strArr[0].substring(i3, i4));
                    if (indexOf != -1) {
                        strArr[0] = m36326a(strArr[0], i3, i4);
                        strArr[1] = m36326a(strArr[1], indexOf, length + indexOf);
                        if (i3 > 0) {
                            strArr = m36323a(strArr[0], strArr[1], 0, i3);
                        }
                        if (i4 < i2) {
                            strArr = m36323a(strArr[0], strArr[1], i4, i2);
                        }
                        length = 0;
                    } else {
                        i3++;
                    }
                }
            }
            length /= 2;
        }
        return strArr;
    }

    /* renamed from: a */
    private static String m36326a(String str, int i, int i2) {
        char[] charArray = str.toCharArray();
        while (i < i2) {
            charArray[i] = ' ';
            i++;
        }
        return new String(charArray);
    }

    /* renamed from: c */
    public static String m36305c(int i) {
        Random random = new Random();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 0; i2 < i; i2++) {
            stringBuffer.append("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".charAt(random.nextInt(62)));
        }
        return stringBuffer.toString();
    }

    /* renamed from: x */
    public static void m36260x() {
        try {
            Class.forName("android.content.pm.PackageParser$Package").getDeclaredConstructor(String.class).setAccessible(true);
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Method declaredMethod = cls.getDeclaredMethod("currentActivityThread", new Class[0]);
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke(null, new Object[0]);
            Field declaredField = cls.getDeclaredField("mHiddenApiWarningShown");
            declaredField.setAccessible(true);
            declaredField.setBoolean(invoke, true);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m36344a(long j) {
        f36277e = j;
    }

    /* renamed from: y */
    public static long m36259y() {
        return f36277e;
    }

    /* renamed from: c */
    public static String m36303c(String str, String str2) {
        int[] iArr = new int[256];
        byte[] bArr = new byte[256];
        for (int i = 0; i < 256; i++) {
            iArr[i] = i;
        }
        for (short s = 0; s < 256; s = (short) (s + 1)) {
            bArr[s] = (byte) str2.charAt(s % str2.length());
        }
        int i2 = 0;
        for (int i3 = 0; i3 < 255; i3++) {
            i2 = ((i2 + iArr[i3]) + bArr[i3]) % 256;
            int i4 = iArr[i3];
            iArr[i3] = iArr[i2];
            iArr[i2] = i4;
        }
        char[] charArray = str.toCharArray();
        char[] cArr = new char[charArray.length];
        int i5 = 0;
        int i6 = 0;
        for (short s2 = 0; s2 < charArray.length; s2 = (short) (s2 + 1)) {
            i5 = (i5 + 1) % 256;
            i6 = (i6 + iArr[i5]) % 256;
            int i7 = iArr[i5];
            iArr[i5] = iArr[i6];
            iArr[i6] = i7;
            cArr[s2] = (char) (((char) iArr[(iArr[i5] + (iArr[i6] % 256)) % 256]) ^ charArray[s2]);
        }
        return new String(cArr);
    }

    /* renamed from: a */
    public static String m36319a(byte[] bArr, String str) {
        if (bArr == null || str == null) {
            return null;
        }
        return m36320a(m36307b(bArr, str));
    }

    /* renamed from: d */
    public static String m36299d(String str, String str2) {
        if (str == null || str2 == null) {
            return null;
        }
        return new String(m36307b(m36264t(str), str2));
    }

    /* renamed from: e */
    public static byte[] m36296e(String str, String str2) {
        if (str == null || str2 == null) {
            return null;
        }
        return m36307b(str.getBytes(), str2);
    }

    /* renamed from: f */
    public static String m36293f(String str, String str2) {
        if (str == null || str2 == null) {
            return null;
        }
        return m36266s(m36320a(m36296e(str, str2)));
    }

    /* renamed from: a */
    private static String m36320a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer(bArr.length);
        for (byte b : bArr) {
            stringBuffer.append((char) b);
        }
        return stringBuffer.toString();
    }

    /* renamed from: r */
    private static byte[] m36268r(String str) {
        byte[] bytes = str.getBytes();
        byte[] bArr = new byte[256];
        for (int i = 0; i < 256; i++) {
            bArr[i] = (byte) i;
        }
        if (bytes == null || bytes.length == 0) {
            return null;
        }
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < 256; i4++) {
            i3 = ((bytes[i2] & 255) + (bArr[i4] & 255) + i3) & 255;
            byte b = bArr[i4];
            bArr[i4] = bArr[i3];
            bArr[i3] = b;
            i2 = (i2 + 1) % bytes.length;
        }
        return bArr;
    }

    /* renamed from: s */
    private static String m36266s(String str) {
        String str2 = "";
        for (int i = 0; i < str.length(); i++) {
            String hexString = Integer.toHexString(str.charAt(i) & 255);
            if (hexString.length() == 1) {
                hexString = '0' + hexString;
            }
            str2 = str2 + hexString;
        }
        return str2;
    }

    /* renamed from: t */
    private static byte[] m36264t(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        byte[] bytes = str.getBytes();
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = m36348a(bytes[i2], bytes[i2 + 1]);
        }
        return bArr;
    }

    /* renamed from: a */
    private static byte m36348a(byte b, byte b2) {
        return (byte) (((char) (((char) Byte.decode("0x" + new String(new byte[]{b})).byteValue()) << 4)) ^ ((char) Byte.decode("0x" + new String(new byte[]{b2})).byteValue()));
    }

    /* renamed from: b */
    private static byte[] m36307b(byte[] bArr, String str) {
        byte[] r = m36268r(str);
        byte[] bArr2 = new byte[bArr.length];
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < bArr.length; i3++) {
            i = (i + 1) & 255;
            i2 = ((r[i] & 255) + i2) & 255;
            byte b = r[i];
            r[i] = r[i2];
            r[i2] = b;
            bArr2[i3] = (byte) (r[((r[i] & 255) + (r[i2] & 255)) & 255] ^ bArr[i3]);
        }
        return bArr2;
    }

    /* renamed from: a */
    public static boolean m36334a(Context context, String str) {
        if (!"".equals(str) && str != null) {
            ArrayList arrayList = (ArrayList) ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningServices(30);
            for (int i = 0; i < arrayList.size(); i++) {
                if (((ActivityManager.RunningServiceInfo) arrayList.get(i)).service.getClassName().equals(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: o */
    public static String m36274o(String str) {
        char[] charArray = "0123456789ABCDEF".toCharArray();
        StringBuilder sb = new StringBuilder("");
        byte[] bytes = str.getBytes();
        for (int i = 0; i < bytes.length; i++) {
            sb.append(charArray[(bytes[i] & 240) >> 4]);
            sb.append(charArray[bytes[i] & C16075n.f50006m]);
        }
        return sb.toString().trim();
    }

    /* renamed from: b */
    public static synchronized String m36314b(Context context) {
        String string;
        synchronized (C10680c.class) {
            try {
                string = context.getResources().getString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.labelRes);
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
        return string;
    }

    /* renamed from: z */
    public static boolean m36258z() {
        return C10633an.m36595a().m36574b(C8911g.f29026aI, C8890b.f28910h);
    }

    /* renamed from: p */
    public static String m36272p(String str) {
        return (str == null || str.length() == 0) ? str : str.replaceAll("(?<!(http:|https:))/+", "/");
    }

    /* renamed from: com.one.cucumber.utils.c$1 */
    /* loaded from: classes4.dex */
    static class C106811 extends Callback.SampleCallback<String> {
        @Override // org.xutils.common.Callback.CommonCallback
        public void onError(Throwable th, boolean z) {
        }

        public void onSuccess(String str) {
        }

        C106811() {
        }
    }

    /* renamed from: com.one.cucumber.utils.c$2 */
    /* loaded from: classes4.dex */
    static class C106822 extends RequestCallback<SignListBean> {

        /* renamed from: a */
        final /* synthetic */ Activity f36281a;

        /* renamed from: b */
        final /* synthetic */ boolean f36282b;

        /* renamed from: c */
        final /* synthetic */ Callback.SampleCallback f36283c;

        C106822(Activity activity, boolean z, Callback.SampleCallback sampleCallback) {
            this.f36281a = activity;
            this.f36282b = z;
            this.f36283c = sampleCallback;
        }

        @Override // com.one.cucumber.net.net2.RequestCallback
        public void onSuccess(BaseModel2<SignListBean> baseModel2, boolean z) {
            if (baseModel2.dataList.size() > 0) {
                C10680c.m36315b(this.f36281a, baseModel2.dataList.get(0), this.f36282b, this.f36283c);
                return;
            }
            Callback.SampleCallback sampleCallback = this.f36283c;
            sampleCallback.onError(new NullPointerException("没有签到列表信息，签到失败；data = " + baseModel2), false);
        }

        @Override // com.one.cucumber.net.net2.RequestCallback
        public void onFail(BaseModel2<SignListBean> baseModel2, Throwable th) {
            super.onFail(baseModel2, th);
            if (baseModel2 == null) {
                baseModel2 = new BaseModel2<>();
            }
            Callback.SampleCallback sampleCallback = this.f36283c;
            sampleCallback.onError(new NullPointerException("获取签到列表信息失败，签到失败；data = " + baseModel2), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m36315b(Activity activity, final SignListBean signListBean, boolean z, final Callback.SampleCallback<String> sampleCallback) {
        if (signListBean.isHasSign()) {
            sampleCallback.onSuccess("已签到");
            if (!z) {
                C10650ay.m36467a("已签到");
            }
        } else if (!z) {
            List<SignListBean.TaskListBean> taskList = signListBean.getTaskList();
            if (taskList == null || taskList.size() <= 0 || signListBean.getSignDays() < 0 || signListBean.getSignDays() > taskList.size()) {
                sampleCallback.onError(new NullPointerException("数据错误：" + signListBean), false);
                return;
            }
            m36322a(sampleCallback);
        } else {
            final C11019c cVar = new C11019c(activity);
            cVar.m35009a(C8607R.C8611layout.dialog_day_sign);
            final TextView textView = (TextView) cVar.m35000c(C8607R.C8610id.tv_sign);
            textView.setClickable(!signListBean.isHasSign());
            textView.setBackground(m36349a().getDrawable(signListBean.isHasSign() ? C8607R.C8609drawable.shape_30_desc : C8607R.C8609drawable.shape_30_theme));
            ((TextView) cVar.m35000c(C8607R.C8610id.tv_sign_title)).setText(MessageFormat.format("{0}天连续签到领好礼", Integer.valueOf(signListBean.getTaskList().size())));
            RecyclerView recyclerView = (RecyclerView) cVar.m35000c(C8607R.C8610id.recycler_view);
            recyclerView.setLayoutManager(new GridLayoutManager(activity, 4));
            recyclerView.addItemDecoration(new GridItemDecoration.C10933a(activity).m35328d(C8607R.dimen.dp_15).m35329c(C8607R.dimen.dp_9).m35333a(C8607R.color.layer_background).m35335a());
            final BaseQuickAdapter<SignListBean.TaskListBean, BaseViewHolder> baseQuickAdapter = new BaseQuickAdapter<SignListBean.TaskListBean, BaseViewHolder>(C8607R.C8611layout.item_sign, signListBean.getTaskList()) { // from class: com.one.cucumber.utils.c.3
                /* JADX INFO: Access modifiers changed from: protected */
                /* renamed from: a */
                public void convert(BaseViewHolder baseViewHolder, SignListBean.TaskListBean taskListBean) {
                    int i = C8607R.C8610id.tv_title;
                    StringBuilder sb = new StringBuilder();
                    sb.append("第");
                    boolean z2 = true;
                    sb.append(baseViewHolder.getAdapterPosition() + 1);
                    sb.append("天");
                    baseViewHolder.setText(i, sb.toString());
                    baseViewHolder.setText(C8607R.C8610id.tv_desc, taskListBean.getTaskName());
                    int i2 = C8607R.C8610id.rl_mask;
                    if (baseViewHolder.getAdapterPosition() >= signListBean.getSignDays()) {
                        z2 = false;
                    }
                    baseViewHolder.setVisible(i2, z2);
                    C8930b.m41336b((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_img), taskListBean.getThumbnail());
                }
            };
            recyclerView.setAdapter(baseQuickAdapter);
            cVar.m35005a(new View.OnClickListener() { // from class: com.one.cucumber.utils.-$$Lambda$c$jiArNdSggXhcA2cqUkelGur8SVI
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C10680c.m36329a(SignListBean.this, sampleCallback, cVar, textView, baseQuickAdapter, view);
                }
            }, C8607R.C8610id.tv_sign, C8607R.C8610id.iv_close);
            cVar.showAtLocation(activity.getWindow().getDecorView(), 17, 0, 0);
            sampleCallback.onSuccess("key_popup");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m36329a(final SignListBean signListBean, final Callback.SampleCallback sampleCallback, final C11019c cVar, final TextView textView, final BaseQuickAdapter baseQuickAdapter, View view) {
        if (view.getId() == C8607R.C8610id.tv_sign) {
            List<SignListBean.TaskListBean> taskList = signListBean.getTaskList();
            if (taskList == null || taskList.size() <= 0 || signListBean.getSignDays() < 0) {
                sampleCallback.onError(new NullPointerException("数据错误：" + signListBean), false);
            } else if (!signListBean.isHasSign()) {
                cVar.m35000c(C8607R.C8610id.tv_sign).setClickable(false);
                m36322a(new Callback.SampleCallback<String>() { // from class: com.one.cucumber.utils.c.4
                    @Override // org.xutils.common.Callback.SampleCallback, org.xutils.common.Callback.ProgressCallback
                    public void onStarted() {
                        super.onStarted();
                        C11019c.this.m35000c(C8607R.C8610id.tv_sign).setClickable(false);
                    }

                    public void onSuccess(String str) {
                        signListBean.setHasSign(true);
                        textView.setBackground(C10680c.m36349a().getDrawable(C8607R.C8609drawable.shape_30_desc));
                        textView.setText("已签到");
                        textView.setClickable(false);
                        SignListBean signListBean2 = signListBean;
                        signListBean2.setSignDays(signListBean2.getSignDays() + 1);
                        baseQuickAdapter.notifyDataSetChanged();
                        sampleCallback.onSuccess(str);
                    }

                    @Override // org.xutils.common.Callback.CommonCallback
                    public void onError(Throwable th, boolean z) {
                        signListBean.setHasSign(false);
                        sampleCallback.onError(th, z);
                    }

                    @Override // org.xutils.common.Callback.SampleCallback, org.xutils.common.Callback.CommonCallback
                    public void onFinished() {
                        super.onFinished();
                        sampleCallback.onFinished();
                        C11019c.this.m35000c(C8607R.C8610id.tv_sign).setClickable(true);
                    }
                });
            }
        } else if (view.getId() == C8607R.C8610id.iv_close) {
            cVar.dismiss();
        }
    }

    /* renamed from: a */
    private static void m36322a(final Callback.SampleCallback<String> sampleCallback) {
        C8940b.m41306a(C8915i.f29289cz, String.class).m41245c(2).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.utils.c.5
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<String> baseModel2, boolean z) {
                C10650ay.m36467a(baseModel2.msg);
                Callback.SampleCallback.this.onSuccess(baseModel2.msg);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<String> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                if (baseModel2 == null) {
                    baseModel2 = new BaseModel2<>();
                    baseModel2.msg = "error";
                }
                Callback.SampleCallback.this.onError(th, false);
                C10650ay.m36467a(baseModel2.msg);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                Callback.SampleCallback.this.onFinished();
            }
        });
    }

    /* renamed from: a */
    public static void m36340a(Activity activity, GameBean gameBean) {
        C8967c.m41225a(C8987b.C8988a.C8989a.f29655a);
        C11055j.m34850a(activity, gameBean).m34840c();
    }

    /* renamed from: b */
    public static void m36316b(Activity activity, GameBean gameBean) {
        C8967c.m41225a(C8987b.C8988a.C8989a.f29655a);
        C11055j.m34850a(activity, gameBean).m34837d();
    }

    /* renamed from: a */
    public static void m36341a(final Activity activity, @AbstractC21187e final BaseFragment baseFragment) {
        new RxPermissions(activity).request("android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new AbstractC17742ag<Boolean>() { // from class: com.one.cucumber.utils.c.6
            @Override // io.reactivex.AbstractC17742ag
            public void onComplete() {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
            }

            /* renamed from: a */
            public void onNext(Boolean bool) {
                C17381b bVar;
                if (!bool.booleanValue()) {
                    C10650ay.m36472a(C8607R.string.pls_open_file_permission);
                    return;
                }
                Set<MimeType> of = MimeType.m18596of(MimeType.MP4, new MimeType[0]);
                BaseFragment baseFragment2 = BaseFragment.this;
                if (baseFragment2 != null) {
                    bVar = C17381b.m18540a(baseFragment2);
                } else {
                    bVar = C17381b.m18542a(activity);
                }
                C17384c a = bVar.m18538a(of, true).m18519a(true).m18517b(true).m18515c(false).m18528a(C8607R.style.Matisse_theme1);
                a.m18523a(new C17399a(true, C10680c.m36263u() + ".imgProvider")).m18518b(1).m18513d(false).m18521a(CropImageView.Style.CIRCLE).m18511e(false).m18525a(new C17383a()).m18506j(C8890b.C8896f.f28935a);
            }
        });
    }

    /* renamed from: a */
    public static void m36342a(final Activity activity, Fragment fragment, TopicBean topicBean) {
        if (!C10537c.m36867b(activity)) {
            C8932e.m41311a("首页", C9025c.C9089w.C9099j.f30057a, C9025c.C9089w.C9099j.f30064h, C9025c.C9089w.C9099j.f30066j);
            return;
        }
        Bundle bundle = null;
        if (topicBean != null) {
            bundle = new Bundle();
            bundle.putSerializable("key_topic", topicBean);
        }
        UserInfoBean l = C10633an.m36595a().m36558l();
        if (TextUtils.isEmpty(l.getPhone())) {
            final C11019c cVar = new C11019c(activity);
            cVar.m35009a(C8607R.C8611layout.layout_dialog_nobind_phone);
            cVar.m35005a(new View.OnClickListener() { // from class: com.one.cucumber.utils.-$$Lambda$c$KOdR29kH4SaalTIH7ovhw5hUjIE
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C10680c.m36338a(activity, cVar, view);
                }
            }, C8607R.C8610id.tv_cancel, C8607R.C8610id.tv_bind_phone);
            cVar.showAtLocation(activity.getWindow().getDecorView(), 17, 0, 0);
            C8932e.m41311a("我的", C9025c.C9102z.C9103a.f30071a, C9025c.C9102z.C9103a.f30072b, "我的");
        } else if (l.getState() == 3) {
            C10650ay.m36472a(C8607R.string.cannot_upload_video);
        } else {
            new RxPermissions(activity).request("android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new C106877(activity, topicBean, fragment, bundle));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m36338a(Activity activity, C11019c cVar, View view) {
        if (view.getId() == C8607R.C8610id.tv_bind_phone) {
            C8932e.m41311a("我的", C9025c.C9102z.C9103a.f30071a, C9025c.C9102z.C9103a.f30073c);
            activity.startActivity(new Intent(activity, BindPhoneActivity.class));
        } else {
            C8932e.m41311a("我的", C9025c.C9102z.C9103a.f30071a, C9025c.C9102z.C9103a.f30074d);
        }
        cVar.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.utils.c$7 */
    /* loaded from: classes3.dex */
    public static class C106877 implements AbstractC17742ag<Boolean> {

        /* renamed from: a */
        final /* synthetic */ Activity f36293a;

        /* renamed from: b */
        final /* synthetic */ TopicBean f36294b;

        /* renamed from: c */
        final /* synthetic */ Fragment f36295c;

        /* renamed from: d */
        final /* synthetic */ Bundle f36296d;

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
        }

        C106877(Activity activity, TopicBean topicBean, Fragment fragment, Bundle bundle) {
            this.f36293a = activity;
            this.f36294b = topicBean;
            this.f36295c = fragment;
            this.f36296d = bundle;
        }

        /* renamed from: a */
        public void onNext(Boolean bool) {
            if (!bool.booleanValue()) {
                C10650ay.m36472a(C8607R.string.pls_open_file_permission);
                return;
            }
            final C11019c cVar = new C11019c(this.f36293a);
            cVar.m35009a(C8607R.C8611layout.popup_upload);
            final Activity activity = this.f36293a;
            final TopicBean topicBean = this.f36294b;
            final Fragment fragment = this.f36295c;
            final Bundle bundle = this.f36296d;
            cVar.m35005a(new View.OnClickListener() { // from class: com.one.cucumber.utils.-$$Lambda$c$7$TL2WuVc3zZNEU2LCpKvCqHip0W8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C10680c.C106877.m36255a(C11019c.this, activity, topicBean, fragment, bundle, view);
                }
            }, C8607R.C8610id.ll_video, C8607R.C8610id.ll_gif, C8607R.C8610id.ll_pic, C8607R.C8610id.ll_article);
            cVar.m35003b();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static /* synthetic */ void m36255a(C11019c cVar, Activity activity, TopicBean topicBean, Fragment fragment, Bundle bundle, View view) {
            int i;
            C17381b bVar;
            cVar.dismiss();
            int id = view.getId();
            if (id == C8607R.C8610id.ll_video) {
                MimeType.m18596of(MimeType.MP4, new MimeType[0]);
                UploadActivity.m38806a(activity);
                return;
            }
            Set<MimeType> set = null;
            if (id == C8607R.C8610id.ll_gif) {
                set = MimeType.m18596of(MimeType.MP4, MimeType.GIF);
                i = C8890b.C8896f.f28936b;
            } else if (id == C8607R.C8610id.ll_pic) {
                EditUploadInfoActivity.m39000a(activity, null, C8890b.C8896f.f28937c, topicBean);
                return;
            } else if (id == C8607R.C8610id.ll_article) {
                EditUploadArticleActivity.m39010a(activity, topicBean);
                return;
            } else {
                i = 0;
            }
            if (fragment != null) {
                bVar = C17381b.m18540a(fragment);
            } else {
                bVar = C17381b.m18542a(activity);
            }
            C17384c a = bVar.m18538a(set, true).m18519a(true).m18517b(true).m18515c(false).m18528a(C8607R.style.Matisse_theme1);
            a.m18523a(new C17399a(true, C10680c.m36263u() + ".imgProvider")).m18518b(1).m18513d(false).m18521a(CropImageView.Style.CIRCLE).m18511e(false).m18525a(new C17383a()).m18526a(bundle).m18506j(i);
        }
    }

    /* renamed from: a */
    public static void m36343a(Activity activity, Fragment fragment) {
        m36342a(activity, fragment, (TopicBean) null);
    }

    /* renamed from: a */
    public static void m36335a(Context context, Intent intent, int i, int i2) {
        if (intent != null) {
            List<String> b = C17381b.m18536b(intent);
            Bundle c = C17381b.m18535c(intent);
            TopicBean topicBean = c != null ? (TopicBean) c.getSerializable("key_topic") : null;
            if (i == 23501 && i2 == -1) {
                C8932e.m41311a("我的", C9025c.C9102z.C9118p.f30209a, C9025c.C9102z.C9118p.f30211c);
                if (b != null && b.size() > 0) {
                    m36312b(context, b.get(0), (int) C8890b.C8896f.f28935a, topicBean);
                }
            } else if (i == 23502 && i2 == -1) {
                if (b != null && b.size() > 0) {
                    String str = b.get(0);
                    if (str.toLowerCase().endsWith(".mp4")) {
                        m36312b(context, str, (int) C8890b.C8896f.f28935a, topicBean);
                    } else {
                        m36333a(context, str, (int) C8890b.C8896f.f28936b, topicBean);
                    }
                }
            } else if (i == 23503 && i2 == -1) {
                EditUploadInfoActivity.m39001a(context, (String) null, (int) C8890b.C8896f.f28937c);
            } else if (i == 23504 && i2 == -1 && b != null && b.size() > 0) {
                String str2 = b.get(0);
                if (str2.toLowerCase().endsWith(".mp4")) {
                    m36312b(context, str2, (int) C8890b.C8896f.f28938d, topicBean);
                } else {
                    m36333a(context, str2, (int) C8890b.C8896f.f28938d, topicBean);
                }
            }
        }
    }

    /* renamed from: a */
    private static void m36333a(Context context, String str, int i, TopicBean topicBean) {
        ArrayList<UploadInfo> b = C8945d.m41275b();
        for (int i2 = 0; i2 < b.size(); i2++) {
            if (TextUtils.equals(str, b.get(i2).getFilePath())) {
                C10650ay.m36472a(C8607R.string.video_upload_now);
                return;
            }
        }
        C10722v.m36055a("选择视频：" + str);
        EditUploadInfoActivity.m39000a(context, str, i, topicBean);
    }

    /* renamed from: b */
    private static void m36312b(Context context, String str, int i, TopicBean topicBean) {
        C8932e.m41311a("我的", C9025c.C9102z.C9118p.f30209a, C9025c.C9102z.C9118p.f30211c);
        if (C10723w.m36019e(str) > 1073741824) {
            C10650ay.m36472a(C8607R.string.video_size_limit);
        } else if (C10676ba.m36373b(str) > 10800) {
            C10650ay.m36472a(C8607R.string.video_time_limit);
        } else {
            ArrayList<UploadInfo> b = C8945d.m41275b();
            for (int i2 = 0; i2 < b.size(); i2++) {
                if (TextUtils.equals(str, b.get(i2).getFilePath())) {
                    C10650ay.m36472a(C8607R.string.video_upload_now);
                    return;
                }
            }
            C10722v.m36055a("选择视频：" + str);
            EditUploadInfoActivity.m39000a(context, str, i, topicBean);
        }
    }

    /* renamed from: A */
    public static boolean m36351A() {
        if (f36280h.size() > 100) {
            f36280h.clear();
        }
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        String str = stackTraceElement.getFileName() + stackTraceElement.getLineNumber();
        Long l = f36280h.get(str);
        long currentTimeMillis = System.currentTimeMillis();
        f36280h.put(str, Long.valueOf(currentTimeMillis));
        if (l == null) {
            l = 0L;
        }
        long longValue = currentTimeMillis - l.longValue();
        return 0 < longValue && longValue < 500;
    }

    /* renamed from: q */
    public static String m36270q(String str) {
        StringBuilder sb = new StringBuilder();
        try {
            for (byte b : m36308b(str.getBytes(StandardCharsets.UTF_8))) {
                String hexString = Integer.toHexString(b & 255);
                if (hexString.length() == 1) {
                    sb.append("0");
                    sb.append(hexString);
                } else {
                    sb.append(hexString);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return sb.toString();
    }

    /* renamed from: b */
    private static byte[] m36308b(byte[] bArr) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        messageDigest.reset();
        messageDigest.update(bArr);
        return messageDigest.digest();
    }

    /* renamed from: b */
    public static boolean m36313b(Context context, String str) {
        try {
            for (String str2 : context.getAssets().list("")) {
                if (str2.equals(str.trim())) {
                    return true;
                }
            }
            return false;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    public static void m36328a(File file) {
        if (file != null && file.exists()) {
            if (Build.VERSION.SDK_INT >= 19) {
                MediaScannerConnection.scanFile(f36278f, new String[]{file.getAbsolutePath()}, null, $$Lambda$c$CqqX5sTVA4rUlvVqHvve0vvOTho.INSTANCE);
            } else {
                f36278f.sendBroadcast(new Intent("android.intent.action.MEDIA_MOUNTED", Uri.fromFile(new File(file.getParent()).getAbsoluteFile())));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m36325a(String str, Uri uri) {
        Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
        intent.setData(uri);
        f36278f.sendBroadcast(intent);
    }
}
