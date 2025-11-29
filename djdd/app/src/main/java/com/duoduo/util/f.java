package com.duoduo.util;

import android.app.DownloadManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.support.v4.app.FragmentActivity;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.webkit.URLUtil;
import com.duoduo.dj.App;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import d.e.b.g.q;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Enumeration;
import java.util.List;

/* compiled from: CommonUtils.java */
/* loaded from: classes.dex */
public class f {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommonUtils.java */
    /* loaded from: classes.dex */
    public static class a implements Html.ImageGetter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ float f4813a;

        a(float f2) {
            this.f4813a = f2;
        }

        /* renamed from: ًًٌٌٍٍََََُِّْْْٕٕٖٕٜٜٕٜٖٞٗ٘ٚٗ٘ٛٓٚٙٚٚ٘ٗٚ  reason: not valid java name and contains not printable characters */
        private static String m3931(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 53691));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 4903));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 58751));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٌٌََُُُُِّّْْْٖٖٜٕٜٛٛٓٔٞٞٛٞٞ٘ٗٗ٘ٚٚ٘ٞ  reason: not valid java name and contains not printable characters */
        private static int m3932(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1096591774);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* JADX WARN: Type inference failed for: r4v1, types: [android.app.Application, com.duoduo.dj.App] */
        @Override // android.text.Html.ImageGetter
        public Drawable getDrawable(String str) {
            Drawable drawable = App.d().getResources().getDrawable(m3932(493511581));
            drawable.setBounds(0, 0, (int) (drawable.getIntrinsicWidth() * this.f4813a), (int) (drawable.getIntrinsicHeight() * this.f4813a));
            return drawable;
        }
    }

    /* compiled from: CommonUtils.java */
    /* loaded from: classes.dex */
    public enum b {
        cm,
        ct,
        cu,
        none;

        /* renamed from: ًًًًٌٌٌٍٍٍٍٍَََََُُِِّّّّٜٖٜٕٙٝٓٚٗٗٗٝٙٞٗ  reason: not valid java name and contains not printable characters */
        private static int m3933(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1043119803);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٍٍٍٍَََُُِِِْْْْٕٜٖٟٟٟٟٖٜٜٕٞٛٛٔٓٗٚٗٝٗ  reason: not valid java name and contains not printable characters */
        private static String m3934(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 45967));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 40355));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 9247));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    public static String a(int i2) {
        File file = new File(i.a(23), q.k().c() + m3930("\ue320").intern() + i2 + m3930("\ue351坷ጠﾘ").intern());
        if (!file.exists()) {
            return null;
        }
        return file.getPath();
    }

    public static Uri b(int i2) {
        String str = q.k().c() + m3930("\ue320").intern() + i2 + m3930("\ue351坷ጠﾘ").intern();
        if (!f0.a("" + i2, false)) {
            return null;
        }
        File file = new File(i.a(23), str);
        if (!file.exists()) {
            return null;
        }
        return Uri.fromFile(file);
    }

    public static b c(String str) {
        String b2 = b(str);
        if (b2.equals(m3930("\ue34e").intern())) {
            return b.cu;
        }
        if (b2.equals(m3930("\ue34d").intern())) {
            return b.cm;
        }
        if (b2.equals(m3930("\ue34c").intern())) {
            return b.ct;
        }
        return b.none;
    }

    public static long d(String str) {
        return e(str) / 1000;
    }

    public static long e(String str) {
        try {
            return new SimpleDateFormat(m3930("\ue306坤ጩﾆ\ue352坐ጝￒ\ue31b坹፰ﾷ\ue337圧ጽﾒ\ue345坮ጣ").intern()).parse(str).getTime();
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0L;
        }
    }

    public static boolean f(String str) {
        return m3930("\ue34d").intern().equals(b(str));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.app.Application, com.duoduo.dj.App] */
    public static boolean g(String str) {
        List<PackageInfo> installedPackages = App.d().getPackageManager().getInstalledPackages(0);
        if (installedPackages != null) {
            for (int i2 = 0; i2 < installedPackages.size(); i2++) {
                if (str.equals(installedPackages.get(i2).packageName)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: ٌٌٌٍٍََُِِِّْٟٟٕٖٕٙٝٝٞٙٓٙٓ٘ٞٗٚٗٔٚٔٝٙٝٓ٘ٙ  reason: not valid java name and contains not printable characters */
    private static int m3929(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 355230325;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٌٌٍٍَُُِِِّّّْْْٟٟٜٕٕٟٝٗٓٓٙٝٙٝٗٝٝٓٛٝ  reason: not valid java name and contains not printable characters */
    private static String m3930(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 58239));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 22301));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 4944));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static Html.ImageGetter a(float f2) {
        return new a(f2);
    }

    public static CharSequence a(String str, float f2) {
        return Html.fromHtml(str, a(f2), null);
    }

    private static String b(String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        String intern = m3930("\ue34f").intern();
        if (isEmpty) {
            return intern;
        }
        String trim = str.trim();
        if (trim.startsWith(intern) || trim.startsWith(m3930("\ue354圥፦ￏ").intern())) {
            trim = trim.substring(trim.indexOf(intern) + 1);
        } else if (trim.startsWith(m3930("\ue354圥፦").intern())) {
            trim = trim.substring(3);
        }
        if (trim.length() < 11) {
            return intern;
        }
        if (m3930("\ue34e圮፤\uffd0\ue34e圮፥\uffd0\ue34e圮፦\uffd0\ue34e圮፧\uffd0\ue34e圮፨\uffd0\ue34e圮፩\uffd0\ue34e圩፧\uffd0\ue34e在፠\uffd0\ue34e在፡\uffd0\ue34e在።\uffd0\ue34e在፧\uffd0\ue34e在፨\uffd0\ue34e在፩\uffd0\ue34e圥።\uffd0\ue34e圥፣\uffd0\ue34e圥፤\uffd0\ue34e圥፧\uffd0\ue34e圥፨\uffd0\ue34e圪፨").intern().contains(trim.substring(0, 3))) {
            return m3930("\ue34d").intern();
        }
        if (m3930("\ue34e圮፠\uffd0\ue34e圮፡\uffd0\ue34e圮።\uffd0\ue34e圩፥\uffd0\ue34e在፥\uffd0\ue34e在፦\uffd0\ue34e圥፥\uffd0\ue34e圥፦\uffd0\ue34e圪፥\uffd0\ue34e圪፦").intern().contains(trim.substring(0, 3))) {
            return m3930("\ue34e").intern();
        }
        return m3930("\ue34e圮፣\uffd0\ue34e在፣\uffd0\ue34e圥፠\uffd0\ue34e圥፡\uffd0\ue34e圥፩\uffd0\ue34e圪፧\uffd0\ue34e圪፠\uffd0\ue34e圪፣\uffd0\ue34e圤፩").intern().contains(trim.substring(0, 3)) ? m3930("\ue34c").intern() : intern;
    }

    public static CharSequence a(String str) {
        return a(str, 1.0f);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.app.Application, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r0v13, types: [android.app.Application, com.duoduo.dj.App] */
    public static String a() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) App.e().getSystemService(m3930("\ue31c坲ጾﾑ\ue31a坾ጤﾖ\ue309坴ጤﾆ").intern())).getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return null;
        }
        if (activeNetworkInfo.getType() == 0) {
            try {
                Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
                while (networkInterfaces.hasMoreElements()) {
                    Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                    while (inetAddresses.hasMoreElements()) {
                        InetAddress nextElement = inetAddresses.nextElement();
                        if (!nextElement.isLoopbackAddress() && (nextElement instanceof Inet4Address)) {
                            return nextElement.getHostAddress();
                        }
                    }
                }
                return null;
            } catch (SocketException e2) {
                e2.printStackTrace();
                return null;
            }
        } else if (activeNetworkInfo.getType() == 1) {
            return c(((WifiManager) StubApp.getOrigApplicationContext(App.e().getApplicationContext()).getSystemService(m3930("\ue308坴ጶﾖ").intern())).getConnectionInfo().getIpAddress());
        } else {
            return null;
        }
    }

    public static String c(int i2) {
        StringBuilder sb = new StringBuilder();
        sb.append(i2 & ISdkLite.REGION_UNSET);
        String intern = m3930("\ue351").intern();
        sb.append(intern);
        sb.append((i2 >> 8) & ISdkLite.REGION_UNSET);
        sb.append(intern);
        sb.append((i2 >> 16) & ISdkLite.REGION_UNSET);
        sb.append(intern);
        sb.append((i2 >> 24) & ISdkLite.REGION_UNSET);
        return sb.toString();
    }

    public static boolean c() {
        return g(m3930("\ue31c坲ጽ\uffd1\ue30b坼ጿﾝ\ue31e坲\u137eﾋ\ue31e坲ጲﾞ\ue310").intern());
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [android.app.Application, com.duoduo.dj.App] */
    public static boolean b() {
        Intent intent = new Intent();
        intent.setAction(m3930("\ue31e坳ጴﾍ\ue310坴ጴ\uffd1\ue316坳ጤﾚ\ue311坩\u137eﾞ\ue31c坩ጹﾐ\ue311圳ጆﾶ\ue33a坊").intern());
        intent.addCategory(m3930("\ue31e坳ጴﾍ\ue310坴ጴ\uffd1\ue316坳ጤﾚ\ue311坩\u137eﾜ\ue31e坩ጵﾘ\ue310坯ጩ\uffd1\ue33b坘\u1316ﾾ\ue32a坑ጄ").intern());
        intent.setData(Uri.parse(m3930("\ue312坼ጢﾔ\ue31a坩፪\uffd0\ue350坹ጵﾋ\ue31e坴ጼﾌ\ue340坴ጴￂ").intern()));
        List<ResolveInfo> queryIntentActivities = App.d().getPackageManager().queryIntentActivities(intent, 0);
        return (queryIntentActivities == null || queryIntentActivities.size() == 0) ? false : true;
    }

    public static void a(Context context, String str, String str2, String str3) {
        String encode;
        if (context != null && !k0.e(str)) {
            try {
                DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
                request.allowScanningByMediaScanner();
                request.setNotificationVisibility(1);
                request.setDescription(str2);
                request.setMimeType(str3);
                if (Build.VERSION.SDK_INT >= 16) {
                    request.setAllowedOverMetered(true);
                }
                if (Build.VERSION.SDK_INT >= 24) {
                    request.setRequiresCharging(true);
                }
                request.setVisibleInDownloadsUi(true);
                request.setAllowedOverRoaming(true);
                request.setAllowedNetworkTypes(3);
                try {
                    encode = URLEncoder.encode(URLUtil.guessFileName(str, str2, str3), m3930("\ue32a坉\u1316ￒ\ue347").intern());
                } catch (UnsupportedEncodingException e2) {
                    e2.printStackTrace();
                }
                request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, encode);
                DownloadManager downloadManager = (DownloadManager) context.getSystemService(m3930("\ue31b坲ጧﾑ\ue313坲ጱﾛ").intern());
                if (downloadManager != null) {
                    String str4 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + m3930("\ue350").intern() + encode;
                    if (!k.a().a(str4)) {
                        long enqueue = downloadManager.enqueue(request);
                        n0.a(m3930("뱿໖嵛炂\ue351圳\u137e").intern());
                        k.a().a(enqueue, str4);
                        return;
                    }
                    n0.a(m3930("蠜5嵛炂").intern());
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    public static void a(FragmentActivity fragmentActivity, View view) {
        InputMethodManager inputMethodManager;
        if (fragmentActivity != null && view != null && (inputMethodManager = (InputMethodManager) fragmentActivity.getSystemService(m3930("\ue316坳ጠﾊ\ue30b坂ጽﾚ\ue30b坵ጿﾛ").intern())) != null) {
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 2);
        }
    }

    public static void a(FragmentActivity fragmentActivity) {
        InputMethodManager inputMethodManager;
        if (fragmentActivity != null && (inputMethodManager = (InputMethodManager) fragmentActivity.getSystemService(m3930("\ue316坳ጠﾊ\ue30b坂ጽﾚ\ue30b坵ጿﾛ").intern())) != null) {
            inputMethodManager.toggleSoftInput(1, 2);
        }
    }
}
