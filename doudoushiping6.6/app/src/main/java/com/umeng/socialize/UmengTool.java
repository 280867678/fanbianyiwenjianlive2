package com.umeng.socialize;

import android.annotation.TargetApi;
import android.app.AlertDialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.widget.Toast;
import com.umeng.commonsdk.proguard.C16075n;
import com.umeng.socialize.PlatformConfig;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.net.utils.C16443b;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.ByteArrayInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.List;

/* loaded from: classes5.dex */
public class UmengTool {

    /* renamed from: a */
    private static final char[] f50719a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a */
    private static String m23364a(PackageInfo packageInfo) {
        try {
            Signature[] signatureArr = packageInfo.signatures;
            if (signatureArr.length <= 0) {
                return null;
            }
            Signature signature = signatureArr[0];
            MessageDigest messageDigest = MessageDigest.getInstance("SHA");
            messageDigest.update(signature.toByteArray());
            return Base64.encodeToString(messageDigest.digest(), 0);
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    /* renamed from: a */
    private static String m23363a(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            String hexString = Integer.toHexString(bArr[i]);
            int length = hexString.length();
            if (length == 1) {
                hexString = "0" + hexString;
            }
            if (length > 2) {
                hexString = hexString.substring(length - 2, length);
            }
            sb.append(hexString.toUpperCase());
            if (i < bArr.length - 1) {
                sb.append(':');
            }
        }
        return sb.toString();
    }

    /* renamed from: b */
    private static String m23362b(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            byte b = bArr[i];
            int i2 = i * 2;
            char[] cArr2 = f50719a;
            cArr[i2] = cArr2[(b >>> 4) & 15];
            cArr[i2 + 1] = cArr2[b & C16075n.f50006m];
        }
        return new String(cArr);
    }

    public static void checkAlipay(Context context) {
        String packageName = context.getPackageName();
        try {
            if (Class.forName(packageName + ".apshare.ShareEntryActivity") == null) {
                showDialog(context, "没有配置支付宝回调activity或配置不正确");
            } else {
                showDialog(context, "支付宝配置正确");
            }
        } catch (ClassNotFoundException e) {
            showDialog(context, "没有配置支付宝回调activity或配置不正确");
            e.printStackTrace();
        }
    }

    @TargetApi(9)
    public static String checkFBByself(Context context) {
        try {
            context.getPackageManager().getActivityInfo(new ComponentName(context.getPackageName(), "com.umeng.facebook.FacebookActivity"), 0);
            try {
                context.getPackageManager().getProviderInfo(new ComponentName(context.getPackageName(), "com.umeng.facebook.FacebookContentProvider"), 0);
                try {
                    ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
                    if (applicationInfo != null) {
                        if (applicationInfo.metaData.get("com.facebook.sdk.ApplicationId") == null) {
                            return "没有在AndroidManifest中配置facebook的appid";
                        }
                    }
                    if (context.getResources().getIdentifier("facebook_app_id", "string", context.getPackageName()) <= 0) {
                        return "没有找到facebook_app_id，facebook的id必须写在string文件中且名字必须用facebook_app_id";
                    }
                    try {
                        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 64);
                        return "facebook 配置正确，请检查fb后台签名:" + m23364a(packageInfo);
                    } catch (PackageManager.NameNotFoundException e) {
                        e.printStackTrace();
                        return "";
                    }
                } catch (Exception unused) {
                    return "没有在AndroidManifest中配置facebook的appid";
                }
            } catch (PackageManager.NameNotFoundException unused2) {
                return "没有在AndroidManifest.xml中配置com.umeng.facebook.FacebookContentProvider,请阅读友盟官方文档";
            }
        } catch (PackageManager.NameNotFoundException unused3) {
            return "没有在AndroidManifest.xml中配置com.umeng.facebook.FacebookActivity,请阅读友盟官方文档";
        }
    }

    public static void checkFacebook(Context context) {
        showDialog(context, checkFBByself(context));
    }

    public static String checkKakao(Context context) {
        String packageName = context.getPackageName();
        context.getPackageManager();
        if (TextUtils.isEmpty(packageName)) {
            return "包名为空";
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 64);
            return "kakao 配置正确，请检查kakao后台签名:" + m23364a(packageInfo);
        } catch (PackageManager.NameNotFoundException unused) {
            return "签名获取失败";
        }
    }

    public static String checkLinkin(Context context) {
        String packageName = context.getPackageName();
        context.getPackageManager();
        if (TextUtils.isEmpty(packageName)) {
            return "包名为空";
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 64);
            return "领英 配置正确，请检查领英后台签名:" + m23364a(packageInfo);
        } catch (PackageManager.NameNotFoundException unused) {
            return "签名获取失败";
        }
    }

    public static void checkQQ(Context context) {
        showDialog(context, checkQQByself(context));
    }

    public static String checkQQByself(Context context) {
        StringBuilder sb;
        String str;
        boolean z;
        try {
            z = false;
            context.getPackageManager().getActivityInfo(new ComponentName(context.getPackageName(), "com.tencent.tauth.AuthActivity"), 0);
        } catch (PackageManager.NameNotFoundException unused) {
            sb = new StringBuilder();
            sb.append("没有在AndroidManifest.xml中检测到");
            sb.append("com.tencent.tauth.AuthActivity");
            sb.append(",请加上");
            sb.append("com.tencent.tauth.AuthActivity");
            sb.append(",并配置<data android:scheme=\"tencent");
            sb.append("appid");
            str = "\" />,详细信息请查看官网文档.";
        }
        try {
            ComponentName componentName = new ComponentName(context.getPackageName(), "com.tencent.connect.common.AssistActivity");
            PackageManager packageManager = context.getPackageManager();
            packageManager.getActivityInfo(componentName, 0);
            if (packageManager.checkPermission("android.permission.WRITE_EXTERNAL_STORAGE", context.getPackageName()) == 0) {
                z = true;
            }
            if (!z) {
                return "qq 权限配置不正确，缺少android.permission.WRITE_EXTERNAL_STORAGE";
            }
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.addCategory("android.intent.category.DEFAULT");
            intent.addCategory("android.intent.category.BROWSABLE");
            PlatformConfig.APPIDPlatform aPPIDPlatform = (PlatformConfig.APPIDPlatform) PlatformConfig.getPlatform(SHARE_MEDIA.QQ);
            if (aPPIDPlatform == null || TextUtils.isEmpty(aPPIDPlatform.appId)) {
                return "qq配置不正确，没有检测到qq的id配置";
            }
            intent.setData(Uri.parse(C16443b.f51483T + aPPIDPlatform.appId + C16737c.f52579I));
            List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 64);
            if (queryIntentActivities.size() > 0) {
                for (ResolveInfo resolveInfo : queryIntentActivities) {
                    if (resolveInfo.activityInfo != null && resolveInfo.activityInfo.packageName.equals(context.getPackageName())) {
                        return "qq配置正确";
                    }
                }
            }
            return "qq配置不正确，AndroidManifest中AuthActivity的data中要加入自己的qq应用id";
        } catch (PackageManager.NameNotFoundException unused2) {
            sb = new StringBuilder();
            sb.append("没有在AndroidManifest.xml中检测到");
            sb.append("com.tencent.connect.common.AssistActivity");
            sb.append(",请加上");
            sb.append("com.tencent.connect.common.AssistActivity");
            str = ",详细信息请查看官网文档.";
            sb.append(str);
            return sb.toString();
        }
    }

    public static void checkSina(Context context) {
        showDialog(context, checkSinaBySelf(context));
    }

    public static String checkSinaBySelf(Context context) {
        PackageInfo packageInfo;
        String packageName = context.getPackageName();
        try {
            packageInfo = context.getPackageManager().getPackageInfo(packageName, 64);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            packageInfo = null;
        }
        String signatureDigest = getSignatureDigest(packageInfo);
        if (Config.isUmengSina.booleanValue()) {
            try {
                if (Class.forName("com.umeng.socialize.editorpage.ShareActivity") == null) {
                    return "umeng_social_shareview.jar配置不正确，请添加umeng_social_shareview.jar及对应的资源文件";
                }
                return "请检查sina后台注册签名：" + signatureDigest.toLowerCase() + "\n包名：" + packageName + "\n回调地址：" + getStrRedicrectUrl() + "新浪配置正确";
            } catch (ClassNotFoundException e2) {
                e2.printStackTrace();
                return "umeng_social_shareview.jar配置不正确，请添加umeng_social_shareview.jar及对应的资源文件";
            }
        } else {
            try {
                if (Class.forName(packageName + ".WBShareActivity") == null) {
                    return "请检查sina后台注册签名：" + signatureDigest.toLowerCase() + "\n包名：" + packageName + "\n回调地址：" + getStrRedicrectUrl() + "\n没有配置新浪回调activity或配置不正确";
                }
                return "请检查sina后台注册签名：" + signatureDigest.toLowerCase() + "\n包名：" + packageName + "\n回调地址：" + getStrRedicrectUrl() + "新浪配置正确";
            } catch (ClassNotFoundException e3) {
                e3.printStackTrace();
                return "请检查sina后台注册签名：" + signatureDigest.toLowerCase() + "\n包名：" + packageName + "\n回调地址：" + getStrRedicrectUrl() + "没有配置新浪回调activity或配置不正确";
            }
        }
    }

    public static void checkVK(Context context) {
        showDialog(context, checkVKByself(context));
    }

    public static String checkVKByself(Context context) {
        String packageName = context.getPackageName();
        PackageManager packageManager = context.getPackageManager();
        if (TextUtils.isEmpty(packageName)) {
            return "包名为空";
        }
        try {
            String certificateSHA1Fingerprint = getCertificateSHA1Fingerprint(packageManager.getPackageInfo(packageName, 64));
            return "你使用的签名：" + certificateSHA1Fingerprint.replace(C16737c.f52579I, "");
        } catch (PackageManager.NameNotFoundException unused) {
            return "签名获取失败";
        }
    }

    public static void checkWx(Context context) {
        showDialog(context, checkWxBySelf(context));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003a A[Catch: ClassNotFoundException -> 0x00d1, TryCatch #2 {ClassNotFoundException -> 0x00d1, blocks: (B:11:0x0034, B:13:0x003a, B:15:0x005d, B:18:0x0065), top: B:33:0x0034 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005d A[Catch: ClassNotFoundException -> 0x00d1, TRY_LEAVE, TryCatch #2 {ClassNotFoundException -> 0x00d1, blocks: (B:11:0x0034, B:13:0x003a, B:15:0x005d, B:18:0x0065), top: B:33:0x0034 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String checkWxBySelf(android.content.Context r11) {
        /*
            java.lang.String r0 = "没有配置微信回调activity或配置不正确"
            java.lang.String r1 = "包名："
            java.lang.String r2 = "请检查微信后台注册签名："
            java.lang.String r3 = "\n"
            java.lang.String r4 = r11.getPackageName()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r4)
            java.lang.String r6 = ".wxapi.WXEntryActivity"
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r6 = 0
            android.content.pm.PackageManager r7 = r11.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2b
            r8 = 64
            android.content.pm.PackageInfo r6 = r7.getPackageInfo(r4, r8)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L29
            goto L30
        L29:
            r8 = move-exception
            goto L2d
        L2b:
            r8 = move-exception
            r7 = r6
        L2d:
            r8.printStackTrace()
        L30:
            java.lang.String r6 = getSignatureDigest(r6)
            java.lang.Class r8 = java.lang.Class.forName(r5)     // Catch: java.lang.ClassNotFoundException -> Ld1
            if (r8 != 0) goto L5d
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.ClassNotFoundException -> Ld1
            r11.<init>()     // Catch: java.lang.ClassNotFoundException -> Ld1
            r11.append(r2)     // Catch: java.lang.ClassNotFoundException -> Ld1
            java.lang.String r5 = r6.toLowerCase()     // Catch: java.lang.ClassNotFoundException -> Ld1
            r11.append(r5)     // Catch: java.lang.ClassNotFoundException -> Ld1
            r11.append(r3)     // Catch: java.lang.ClassNotFoundException -> Ld1
            r11.append(r1)     // Catch: java.lang.ClassNotFoundException -> Ld1
            r11.append(r4)     // Catch: java.lang.ClassNotFoundException -> Ld1
            r11.append(r3)     // Catch: java.lang.ClassNotFoundException -> Ld1
            r11.append(r0)     // Catch: java.lang.ClassNotFoundException -> Ld1
            java.lang.String r11 = r11.toString()     // Catch: java.lang.ClassNotFoundException -> Ld1
            return r11
        L5d:
            java.lang.Class r9 = r8.getSuperclass()     // Catch: java.lang.ClassNotFoundException -> Ld1
            java.lang.String r10 = "WXEntryActivity配置不正确，您使用的是完整版，请使WXEntryActivity继承com.umeng.socialize.weixin.view.WXCallbackActivity"
            if (r9 == 0) goto Ld0
            java.lang.Class r8 = r8.getSuperclass()     // Catch: java.lang.ClassNotFoundException -> Ld1
            java.lang.String r8 = r8.toString()     // Catch: java.lang.ClassNotFoundException -> Ld1
            java.lang.String r9 = "com.umeng.socialize"
            boolean r0 = r8.contains(r9)     // Catch: java.lang.ClassNotFoundException -> Ld1
            if (r0 == 0) goto Ld0
            android.content.ComponentName r0 = new android.content.ComponentName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La7
            java.lang.String r11 = r11.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La7
            r0.<init>(r11, r5)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La7
            r11 = 0
            r7.getActivityInfo(r0, r11)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La7
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La7
            r11.<init>()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La7
            r11.append(r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La7
            java.lang.String r0 = r6.toLowerCase()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La7
            r11.append(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La7
            r11.append(r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La7
            r11.append(r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La7
            r11.append(r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La7
            r11.append(r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La7
            java.lang.String r0 = "Activity微信配置正确"
            r11.append(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La7
            java.lang.String r11 = r11.toString()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La7
            return r11
        La7:
            r11 = move-exception
            r11.printStackTrace()
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r2)
            java.lang.String r0 = r6.toLowerCase()
            r11.append(r0)
            r11.append(r3)
            r11.append(r1)
            r11.append(r4)
            r11.append(r3)
            java.lang.String r0 = "没有配置微信回调activity没有在Manifest中配置"
        Lc8:
            r11.append(r0)
            java.lang.String r11 = r11.toString()
            return r11
        Ld0:
            return r10
        Ld1:
            r11 = move-exception
            r11.printStackTrace()
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r2)
            java.lang.String r2 = r6.toLowerCase()
            r11.append(r2)
            r11.append(r3)
            r11.append(r1)
            r11.append(r4)
            r11.append(r3)
            goto Lc8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.socialize.UmengTool.checkWxBySelf(android.content.Context):java.lang.String");
    }

    public static String getCertificateSHA1Fingerprint(PackageInfo packageInfo) {
        CertificateFactory certificateFactory;
        X509Certificate x509Certificate;
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(packageInfo.signatures[0].toByteArray());
        try {
            certificateFactory = CertificateFactory.getInstance("X509");
        } catch (CertificateException e) {
            e.printStackTrace();
            certificateFactory = null;
        }
        try {
            x509Certificate = (X509Certificate) certificateFactory.generateCertificate(byteArrayInputStream);
        } catch (CertificateException e2) {
            e2.printStackTrace();
            x509Certificate = null;
        }
        try {
            return m23363a(MessageDigest.getInstance("SHA1").digest(x509Certificate.getEncoded()));
        } catch (NoSuchAlgorithmException e3) {
            e3.printStackTrace();
            return null;
        } catch (CertificateEncodingException e4) {
            e4.printStackTrace();
            return null;
        }
    }

    public static void getREDICRECT_URL(Context context) {
        showDialog(context, getStrRedicrectUrl());
    }

    public static void getSignature(Context context) {
        String packageName = context.getPackageName();
        if (TextUtils.isEmpty(packageName)) {
            Toast.makeText(context, "应用程序的包名不能为空！", 0).show();
            return;
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 64);
            String signatureDigest = getSignatureDigest(packageInfo);
            showDialog(context, "包名：" + packageName + "\n签名:" + signatureDigest.toLowerCase() + "\nfacebook keyhash:" + m23364a(packageInfo));
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static String getSignatureDigest(PackageInfo packageInfo) {
        if (packageInfo.signatures.length <= 0) {
            return "";
        }
        Signature signature = packageInfo.signatures[0];
        MessageDigest messageDigest = null;
        try {
            messageDigest = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
        return m23362b(messageDigest.digest(signature.toByteArray()));
    }

    public static String getStrRedicrectUrl() {
        return ((PlatformConfig.APPIDPlatform) PlatformConfig.configs.get(SHARE_MEDIA.SINA)).redirectUrl;
    }

    public static void showDialog(Context context, String str) {
        new AlertDialog.Builder(context).setTitle("友盟Debug模式自检").setMessage(str).setPositiveButton("关闭", (DialogInterface.OnClickListener) null).show();
    }

    public static void showDialogWithURl(final Context context, String str, final String str2) {
        new AlertDialog.Builder(context).setTitle("友盟Debug模式自检").setMessage(str).setPositiveButton("关闭", (DialogInterface.OnClickListener) null).setNeutralButton("解决方案", new DialogInterface.OnClickListener() { // from class: com.umeng.socialize.UmengTool.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                intent.setData(Uri.parse(str2));
                context.startActivity(intent);
            }
        }).show();
    }
}
