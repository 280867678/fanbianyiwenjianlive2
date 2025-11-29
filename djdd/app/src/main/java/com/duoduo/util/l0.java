package com.duoduo.util;

import android.app.Activity;
import android.app.DownloadManager;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import com.duoduo.dj.App;
import com.duoduo.util.v0.a;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* compiled from: SysTaskUtils.java */
/* loaded from: classes.dex */
public class l0 {

    /* renamed from: a  reason: collision with root package name */
    private static final int f4862a = 123;

    /* renamed from: b  reason: collision with root package name */
    private static final String f4863b = "com.oppo.market";

    /* renamed from: c  reason: collision with root package name */
    private static final String f4864c = "com.bbk.appstore";

    /* renamed from: d  reason: collision with root package name */
    private static final String f4865d = "com.huawei.appmarket";

    /* renamed from: e  reason: collision with root package name */
    private static final String f4866e = "com.xiaomi.market";

    /* renamed from: f  reason: collision with root package name */
    private static final String f4867f = "com.lenovo.leos.appstore";

    /* renamed from: g  reason: collision with root package name */
    private static final String f4868g = "com.gionee.aora.market";

    /* renamed from: h  reason: collision with root package name */
    private static final String f4869h = "com.meizu.mstore";

    /* renamed from: i  reason: collision with root package name */
    private static final String f4870i = "com.letv.app.appstore";

    /* renamed from: j  reason: collision with root package name */
    private static final String f4871j = "com.tencent.android.qqdownloader";

    /* renamed from: k  reason: collision with root package name */
    private static final String f4872k = "com.baidu.appsearch";
    private static final String l = "com.qihoo.appstore";
    private static final String m = "com.wandoujia.phoenix2";
    private static final String n = "com.pp.assistant";
    private static final String o = "cn.goapk.market";
    private static final String p = "SysTaskUtils";

    /* JADX WARN: Type inference failed for: r9v1, types: [android.app.Application, com.duoduo.dj.App] */
    public static void a(String str, String str2, String str3, long j2) {
        StringBuilder sb = new StringBuilder();
        sb.append(i.a(12));
        sb.append(str3);
        String intern = m3966("⨃\uf2a8坄ﾔ").intern();
        sb.append(intern);
        String sb2 = sb.toString();
        if (j2 > 0) {
            File file = new File(sb2);
            if (file.exists()) {
                if (file.length() == j2) {
                    a(file);
                    return;
                }
                file.delete();
            }
        }
        DownloadManager downloadManager = (DownloadManager) App.d().getSystemService(m3966("⩉\uf2a6坃ﾑ⩁\uf2a6坕ﾛ").intern());
        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str2));
        request.setTitle(str);
        request.setAllowedNetworkTypes(2);
        request.setShowRunningNotification(true);
        if (Build.VERSION.SDK_INT >= 11) {
            request.setNotificationVisibility(1);
        }
        request.setVisibleInDownloadsUi(true);
        request.setDestinationInExternalPublicDir(m3966("⨂\uf28d坾ﾻ⩩\uf2e6坵ﾻ").intern(), str3 + intern);
        DuoDownloadReceiver.a((int) downloadManager.enqueue(request), sb2);
    }

    public static void b(Activity activity) {
        try {
            activity.startActivity(new Intent(m3966("⩌\uf2a7坐ﾍ⩂\uf2a0坐\uffd1⩞\uf2ac址ﾋ⩄\uf2a7坓ﾌ⨃\uf288坤ﾯ⩡\uf280坷ﾾ⩹\uf280坻ﾱ⩲\uf28d坱ﾩ⩨\uf285坻ﾯ⩠\uf28c坺ﾫ⩲\uf29a坱ﾫ⩹\uf280坺ﾸ⩾").intern()));
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ًًٌٌٍَََُِِّّْٜٜٕٜٜٟٖٟٓٔٙٙٗٚٚٝٔٙٚٗٚٝ٘ٗٛٔ  reason: not valid java name and contains not printable characters */
    private static int m3965(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1854177422;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٍُُِّّْْٕٜٕٕٕٕٕٟٟٔٞ٘ٛٛٓٔٙٛٗ٘ٞٓٞٙٝٔٙٓ  reason: not valid java name and contains not printable characters */
    private static String m3966(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 10797));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 62153));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 22324));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [android.app.Application, com.duoduo.dj.App] */
    public static void a(File file) {
        if (file.exists()) {
            a.b(m3966("⩾\uf2b0均ﾫ⩌\uf2ba坟ﾪ⩙\uf2a0坘ﾌ").intern(), m3966("⩄\uf2a7均ﾋ⩌\uf2a5坘ￅ⨗").intern() + file.getAbsolutePath());
            Intent intent = new Intent();
            intent.setAction(m3966("⩌\uf2a7坐ﾍ⩂\uf2a0坐\uffd1⩄\uf2a7址ﾚ⩃\uf2bd圚ﾞ⩎\uf2bd坝ﾐ⩃\uf2e7坢ﾶ⩨\uf29e").intern());
            intent.addFlags(268435456);
            intent.setDataAndType(Uri.fromFile(file), m3966("⩌\uf2b9坄ﾓ⩄\uf2aa坕ﾋ⩄\uf2a6坚\uffd0⩛\uf2a7坐\uffd1⩌\uf2a7坐ﾍ⩂\uf2a0坐\uffd1⩝\uf2a8块ﾔ⩌\uf2ae坑ￒ⩌\uf2bb块ﾗ⩄\uf2bf坑").intern());
            App.d().startActivity(intent);
        }
    }

    public static void a(Activity activity, String str) {
        if (activity != null && !k0.e(str)) {
            try {
                activity.startActivity(new Intent(m3966("⩌\uf2a7坐ﾍ⩂\uf2a0坐\uffd1⩄\uf2a7址ﾚ⩃\uf2bd圚ﾞ⩎\uf2bd坝ﾐ⩃\uf2e7坢ﾶ⩨\uf29e").intern(), Uri.parse(str)));
            } catch (Throwable unused) {
            }
        }
    }

    public static String a(Activity activity) {
        if (activity == null) {
            return null;
        }
        Intent intent = new Intent(m3966("⩌\uf2a7坐ﾍ⩂\uf2a0坐\uffd1⩀\uf2ac坐ﾖ⩌\uf2e7坕ﾜ⩙\uf2a0坛ﾑ⨃\uf280坹ﾾ⩪\uf28c坫ﾼ⩬\uf299坠ﾪ⩿\uf28c").intern());
        if (intent.resolveActivity(activity.getPackageManager()) == null) {
            return null;
        }
        try {
            File a2 = a();
            intent.putExtra(m3966("⩂\uf2bc址ﾏ⩘\uf2bd").intern(), Uri.fromFile(a2));
            activity.startActivityForResult(intent, f4862a);
            return a2.getAbsolutePath();
        } catch (IOException e2) {
            e2.printStackTrace();
            n0.a(m3966("⩹\uf2a1坑ﾍ⩈\uf2e9坃ﾞ⩞\uf2e9坕\uffdf⩝\uf2bb坛ﾝ⩁\uf2ac坙\uffdf⩞\uf2a8坂ﾖ⩃\uf2ae圔ﾋ⩅\uf2ac圔ﾏ⩅\uf2a6址ﾐ⨃\uf2e7圚").intern());
            return null;
        }
    }

    private static File a() throws IOException {
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) SimpleDateFormat.getInstance();
        simpleDateFormat.applyPattern(m3966("⩔\uf2b0坍ﾆ⩠\uf284坐ﾛ⩲\uf281坼ﾒ⩀\uf2ba均").intern());
        String str = m3966("⩧\uf299坱ﾸ⩲").intern() + simpleDateFormat.format(new Date()) + m3966("⩲").intern();
        File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
        if (!externalStoragePublicDirectory.exists()) {
            externalStoragePublicDirectory.mkdirs();
        }
        return File.createTempFile(str, m3966("⨃\uf2a3坄ﾘ").intern(), externalStoragePublicDirectory);
    }
}
