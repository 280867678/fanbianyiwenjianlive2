package tencent.p605sn;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJVideoModel;
import com.qq.ssw6.R;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.NetworkInterface;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONObject;
import tencent.p077bq.PMUtil;
import tencent.p108cp.YTApi;
import tencent.p127dc.C1554s0;
import tencent.p127dc.C1564x0;
import tencent.p127dc.C1568z0;
import tencent.p266hp.YouShouApi;
import tencent.p358ko.XiongMaoApi;
import tencent.p421mp.YouShouGenerateRequestTokenUtil;
import tencent.p461o3.AbstractApplicationC3661k;
import tencent.p578rr.Single;
import tencent.p583s1.outline;
import tencent.p636tn.XiangYaoApi;
import tencent.p703vs.C5964j;
import tencent.p762xp.SPRepo;

/* renamed from: tencent.sn.a */
/* loaded from: classes.dex */
public class XJUtil {
    /* renamed from: A */
    public static String m3485A(Context context) {
        try {
            return m3467k(context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures[0].toByteArray());
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: B */
    public static String m3484B(int i) {
        return AbstractApplicationC3661k.f15444c.getResources().getString(i);
    }

    /* renamed from: C */
    public static boolean m3483C(XJVideoModel xJVideoModel) {
        return xJVideoModel.getIsvip().equals("1") || xJVideoModel.getIslimit().equals("1") || xJVideoModel.getIslimitv3().equals("1");
    }

    /* renamed from: D */
    public static boolean m3482D(Context context) {
        return (context.getResources().getConfiguration().screenLayout & 15) >= 3;
    }

    /* renamed from: E */
    public static String m3481E(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.reset();
            messageDigest.update(str.getBytes("UTF-8"));
            return new String(m3478H(messageDigest.digest()).getBytes("UTF-8"), "UTF-8");
        } catch (UnsupportedEncodingException | NoSuchAlgorithmException unused) {
            return "md5hash E";
        }
    }

    /* renamed from: F */
    public static /* synthetic */ Single m3480F(XiangYaoApi aVar, String str, String str2, int i, String str3, int i2, Object obj) {
        String str4;
        String str5 = null;
        if ((i2 & 1) != 0) {
            str4 = C1554s0.f7715a;
            C5964j.m2154d(str4, "DEVICE_ID");
        } else {
            str4 = null;
        }
        if ((i2 & 8) != 0) {
            String str6 = C1554s0.f7715a;
            str5 = "27";
            C5964j.m2154d(str5, "VERSION_CODE");
        }
        return aVar.m3292d(str4, str2, i, str5);
    }

    /* renamed from: G */
    public static /* synthetic */ Single m3479G(YouShouApi eVar, String str, int i, int i2, String str2, int i3, Object obj) {
        String str3;
        if ((i3 & 1) != 0) {
            str3 = YouShouGenerateRequestTokenUtil.m6996a();
            C5964j.m2154d(str3, "generateRequestToken()");
        } else {
            str3 = null;
        }
        if ((i3 & 4) != 0) {
            i2 = 10;
        }
        return eVar.m8235e(str3, i, i2, str2);
    }

    /* renamed from: H */
    public static String m3478H(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            if ((bArr[i] & 255) < 16) {
                stringBuffer.append("0");
            }
            stringBuffer.append(Long.toString(bArr[i] & 255, 16));
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public static String m3477a(String str) {
        try {
            byte[] digest = MessageDigest.getInstance("MD5").digest(str.getBytes(Charset.forName("UTF-8")));
            StringBuilder sb = new StringBuilder(digest.length * 2);
            for (byte b : digest) {
                String hexString = Integer.toHexString(b);
                if (b < 16) {
                    hexString = '0' + hexString;
                }
                sb.append(hexString.substring(hexString.length() - 2));
            }
            return sb.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: b */
    public static String m3476b(String str) {
        if (Uri.parse(str).getScheme() != null) {
            return str;
        }
        return SPRepo.m1193e().m1197a() + str;
    }

    /* renamed from: c */
    public static String m3475c(XJVideoModel xJVideoModel) {
        if (!m3483C(xJVideoModel)) {
            return xJVideoModel.getPlay_url();
        }
        return xJVideoModel.getPlay_url() + "LimitV01ttIP";
    }

    /* renamed from: d */
    public static TreeMap<String, String> m3474d(TreeMap<String, String> treeMap) {
        String str;
        String str2 = "";
        treeMap.put("auth", str2);
        treeMap.put("NET", "WIFI");
        treeMap.put("PLAT", "android");
        treeMap.put("PLATV", Build.VERSION.RELEASE);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(TimeZone.getTimeZone("GMT+8"));
        long timeInMillis = calendar.getTimeInMillis();
        treeMap.put("TIME", (timeInMillis / 1000) + str2);
        StringBuilder sb = new StringBuilder();
        sb.append("35");
        outline.m3618k0(Build.BOARD, 10, sb);
        outline.m3618k0(Build.BRAND, 10, sb);
        outline.m3618k0(Build.CPU_ABI, 10, sb);
        outline.m3618k0(Build.DEVICE, 10, sb);
        outline.m3618k0(Build.DISPLAY, 10, sb);
        outline.m3618k0(Build.HOST, 10, sb);
        outline.m3618k0(Build.ID, 10, sb);
        outline.m3618k0(Build.MANUFACTURER, 10, sb);
        outline.m3618k0(Build.MODEL, 10, sb);
        outline.m3618k0(Build.PRODUCT, 10, sb);
        outline.m3618k0(Build.TAGS, 10, sb);
        outline.m3618k0(Build.TYPE, 10, sb);
        sb.append(Build.USER.length() % 10);
        String sb2 = sb.toString();
        try {
            str = new UUID(sb2.hashCode(), Build.class.getField("SERIAL").get(null).toString().hashCode()).toString();
        } catch (Exception unused) {
            str = new UUID(sb2.hashCode(), -905839116).toString();
        }
        treeMap.put("UUID", str);
        treeMap.put("random", UUID.randomUUID().toString());
        treeMap.put("V", C1568z0.f7803b);
        treeMap.put("CHANNEL", str2);
        treeMap.put("EXT", str2);
        StringBuilder sb3 = new StringBuilder();
        for (Map.Entry<String, String> entry : treeMap.entrySet()) {
            sb3.append(entry.getKey());
            sb3.append("=");
            sb3.append(entry.getValue());
            sb3.append("&");
        }
        String substring = sb3.substring(0, sb3.length() - 1);
        if (!TextUtils.isEmpty(substring)) {
            try {
                String str3 = str2;
                for (byte b : MessageDigest.getInstance("MD5").digest(substring.getBytes())) {
                    String hexString = Integer.toHexString(b & 255);
                    if (hexString.length() == 1) {
                        hexString = "0" + hexString;
                    }
                    str3 = str3 + hexString;
                }
                str2 = str3;
            } catch (NoSuchAlgorithmException e) {
                e.printStackTrace();
            }
        }
        treeMap.put("SIGN", str2.toUpperCase());
        return treeMap;
    }

    /* renamed from: e */
    public static String m3473e(String str) {
        return str != null ? str : "";
    }

    /* renamed from: f */
    public static byte[] m3472f(String str) {
        return Base64.decode(str, 0);
    }

    /* renamed from: g */
    public static String m3471g(String str) {
        try {
            JSONObject jSONObject = new JSONObject(new String(m3472f(str)));
            return m3469i(jSONObject.getString("value"), m3472f("I9pVM912U7p8o6cAa5lo+9Z2jjSBtUtdxhvu0ibHavQ="), m3472f(jSONObject.getString("iv")));
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: h */
    public static String m3470h(String str, String str2, String str3) {
        try {
            IvParameterSpec ivParameterSpec = new IvParameterSpec(str3.getBytes("UTF-8"));
            SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes("UTF-8"), "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7PADDING");
            cipher.init(2, secretKeySpec, ivParameterSpec);
            return new String(cipher.doFinal(Base64.decode(str, 2)));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: i */
    public static String m3469i(String str, byte[] bArr, byte[] bArr2) {
        if (bArr.length != 32) {
            byte[] bArr3 = new byte[32];
            for (int i = 0; i < 32 && i < bArr.length; i++) {
                bArr3[i] = bArr[i];
            }
            bArr = bArr3;
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        if (bArr2.length != 16) {
            byte[] bArr4 = new byte[16];
            for (int i2 = 0; i2 < 16 && i2 < bArr2.length; i2++) {
                bArr4[i2] = bArr2[i2];
            }
            bArr2 = bArr4;
        }
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr2);
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, secretKeySpec, ivParameterSpec);
        return new String(cipher.doFinal(m3472f(str)));
    }

    /* renamed from: j */
    public static byte[] m3468j(byte[] bArr) {
        byte[] bArr2;
        int length = bArr.length;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        byte b = bArr[0];
        byte b2 = bArr[1];
        byte b3 = bArr[2];
        boolean z = (b == -1 && b2 == -40) ? false : true;
        if (b == -119 && b2 == 80 && b3 == 78) {
            z = false;
        }
        if (b == 82 && b2 == 73 && b3 == 70) {
            z = false;
        }
        if (b == 71 && b2 == 73 && b3 == 70) {
            z = false;
        }
        if (z) {
            byte b4 = bArr[0];
            int i = length - 1;
            byte[] bArr3 = new byte[i];
            for (int i2 = 1; i2 < length; i2++) {
                bArr3[i2 - 1] = (byte) (bArr[i2] ^ b4);
            }
            byteArrayOutputStream.write(bArr3, 0, i);
        } else {
            byteArrayOutputStream2.write(bArr, 0, length);
        }
        if (z) {
            bArr2 = byteArrayOutputStream.toByteArray();
        } else {
            bArr2 = byteArrayOutputStream2.toByteArray();
        }
        try {
            byteArrayOutputStream.close();
            byteArrayOutputStream2.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return bArr2;
    }

    /* renamed from: k */
    public static String m3467k(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.reset();
            messageDigest.update(bArr);
            byte[] digest = messageDigest.digest();
            for (int i = 0; i < digest.length; i++) {
                if (Integer.toHexString(digest[i] & 255).length() == 1) {
                    stringBuffer.append("0");
                    stringBuffer.append(Integer.toHexString(digest[i] & 255));
                } else {
                    stringBuffer.append(Integer.toHexString(digest[i] & 255));
                }
            }
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
        return stringBuffer.toString();
    }

    /* renamed from: l */
    public static /* synthetic */ Single m3466l(XiangYaoApi aVar, String str, int i, String str2, String str3, int i2, Object obj) {
        String str4;
        String str5 = null;
        if ((i2 & 1) != 0) {
            str4 = C1554s0.f7715a;
            C5964j.m2154d(str4, "DEVICE_ID");
        } else {
            str4 = null;
        }
        if ((i2 & 8) != 0) {
            String str6 = C1554s0.f7715a;
            str5 = "27";
            C5964j.m2154d(str5, "VERSION_CODE");
        }
        return aVar.m3293c(str4, i, str2, str5);
    }

    /* renamed from: m */
    public static /* synthetic */ Single m3465m(XiangYaoApi aVar, String str, int i, String str2, int i2, Object obj) {
        String str3;
        String str4 = null;
        if ((i2 & 1) != 0) {
            str3 = C1554s0.f7715a;
            C5964j.m2154d(str3, "DEVICE_ID");
        } else {
            str3 = null;
        }
        if ((i2 & 4) != 0) {
            String str5 = C1554s0.f7715a;
            str4 = "27";
            C5964j.m2154d(str4, "VERSION_CODE");
        }
        return aVar.m3294b(str3, i, str4);
    }

    /* renamed from: n */
    public static /* synthetic */ Single m3464n(XiongMaoApi aVar, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        return aVar.m7336a(i, i2);
    }

    /* renamed from: o */
    public static int m3463o(XJVideoModel xJVideoModel) {
        if (xJVideoModel.getDefinition().equals("4")) {
            return R.drawable.xj_icon_1080p;
        }
        if (xJVideoModel.getDefinition().equals("3")) {
            return R.drawable.xj_icon_720;
        }
        return -1;
    }

    /* renamed from: p */
    public static /* synthetic */ Single m3462p(XiongMaoApi aVar, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 1;
        }
        return aVar.m7330g(i);
    }

    /* renamed from: q */
    public static List<String> m3461q() {
        Intent intent = new Intent();
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.setAction("android.intent.action.MAIN");
        List<ResolveInfo> queryIntentActivities = AbstractApplicationC3661k.f15444c.getPackageManager().queryIntentActivities(intent, 131072);
        ArrayList arrayList = new ArrayList();
        for (ResolveInfo resolveInfo : queryIntentActivities) {
            if (resolveInfo.activityInfo.packageName.contains("com.qq.ssw")) {
                arrayList.add(resolveInfo.activityInfo.packageName);
            }
        }
        Collections.sort(arrayList, new PMUtil());
        return arrayList;
    }

    /* renamed from: r */
    public static /* synthetic */ Single m3460r(YouShouApi eVar, String str, int i, Object obj) {
        String str2;
        if ((i & 1) != 0) {
            str2 = YouShouGenerateRequestTokenUtil.m6996a();
            C5964j.m2154d(str2, "generateRequestToken()");
        } else {
            str2 = null;
        }
        return eVar.m8236d(str2);
    }

    /* renamed from: s */
    public static Intent m3459s(String str) {
        Intent intent;
        Intent intent2 = new Intent();
        intent2.setAction("com.jr1024ks328uhuqzk.MAIN");
        intent2.setPackage(str);
        List<ResolveInfo> queryIntentActivities = AbstractApplicationC3661k.f15444c.getPackageManager().queryIntentActivities(intent2, 131072);
        Intent intent3 = null;
        if (!queryIntentActivities.isEmpty()) {
            intent = new Intent();
            ActivityInfo activityInfo = queryIntentActivities.get(0).activityInfo;
            intent.setClassName(activityInfo.packageName, activityInfo.name);
            intent.setFlags(268435456);
        } else {
            intent = null;
        }
        if (intent != null) {
            return intent;
        }
        Intent intent4 = new Intent();
        intent4.addCategory("android.intent.category.LAUNCHER");
        intent4.setAction("android.intent.action.MAIN");
        intent4.setPackage(str);
        List<ResolveInfo> queryIntentActivities2 = AbstractApplicationC3661k.f15444c.getPackageManager().queryIntentActivities(intent4, 131072);
        if (!queryIntentActivities2.isEmpty()) {
            intent3 = new Intent();
            ActivityInfo activityInfo2 = queryIntentActivities2.get(0).activityInfo;
            intent3.setClassName(activityInfo2.packageName, activityInfo2.name);
            intent3.setFlags(268435456);
        }
        return intent3;
    }

    /* renamed from: t */
    public static /* synthetic */ Single m3458t(XiangYaoApi aVar, String str, int i, String str2, String str3, int i2, Object obj) {
        String str4;
        String str5 = null;
        if ((i2 & 1) != 0) {
            str4 = C1554s0.f7715a;
            C5964j.m2154d(str4, "DEVICE_ID");
        } else {
            str4 = null;
        }
        if ((i2 & 8) != 0) {
            String str6 = C1554s0.f7715a;
            str5 = "27";
            C5964j.m2154d(str5, "VERSION_CODE");
        }
        return aVar.m3291e(str4, i, str2, str5);
    }

    /* renamed from: u */
    public static /* synthetic */ Single m3457u(YTApi iVar, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i, Object obj) {
        String str11;
        String str12;
        String str13 = null;
        if ((i & 1) != 0) {
            str11 = "android";
            C5964j.m2154d(str11, "XX_DEVICE_TYPE");
        } else {
            str11 = null;
        }
        if ((i & 2) != 0) {
            str12 = C1564x0.f7782g;
            C5964j.m2154d(str12, "DEVICE_TOKEN");
        } else {
            str12 = null;
        }
        String str14 = "";
        String str15 = (i & 4) != 0 ? str14 : str3;
        String str16 = (i & 8) != 0 ? str14 : null;
        String str17 = (i & 16) != 0 ? str14 : null;
        String str18 = (i & 32) != 0 ? "user_recommend" : str6;
        String str19 = (i & 64) != 0 ? str14 : str7;
        String str20 = (i & RecyclerView.AbstractC0155d0.FLAG_IGNORE) != 0 ? str14 : str8;
        if ((i & 256) == 0) {
            str14 = null;
        }
        if ((i & 512) != 0) {
            str13 = "10";
        }
        return iVar.m9332c(str11, str12, str15, str16, str17, str18, str19, str20, str14, str13);
    }

    /* renamed from: v */
    public static String m3456v(int i, String str) {
        if (i < 1) {
            i = 10;
        }
        Random random = new Random();
        StringBuilder sb = new StringBuilder(i);
        for (int i2 = 0; i2 < i; i2++) {
            sb.append(str.charAt(random.nextInt(str.length())));
        }
        return sb.toString();
    }

    /* renamed from: w */
    public static String m3455w() {
        try {
            Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
            while (it.hasNext()) {
                NetworkInterface networkInterface = (NetworkInterface) it.next();
                if (networkInterface.getName().equals("wlan0")) {
                    byte[] hardwareAddress = networkInterface.getHardwareAddress();
                    if (hardwareAddress == null) {
                        return "";
                    }
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < hardwareAddress.length; i++) {
                        sb.append(String.format("%02X:", Byte.valueOf(hardwareAddress[i])));
                    }
                    if (!TextUtils.isEmpty(sb)) {
                        sb.deleteCharAt(sb.length() - 1);
                    }
                    return sb.toString();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "";
    }

    /* renamed from: x */
    public static String m3454x(int i) {
        return m3456v(i, "0123456789qwertyuiopasdfghjklzxcvbnm");
    }

    /* renamed from: y */
    public static int m3453y(int i) {
        return AbstractApplicationC3661k.f15444c.getResources().getColor(i);
    }

    /* renamed from: z */
    public static String m3452z(int i) {
        return m3456v(i, "123456789");
    }
}
