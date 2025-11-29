package com.ali.auth.third.core.util;

import android.app.Application;
import android.content.pm.PackageInfo;
import com.ali.auth.third.core.context.KernelContext;
import com.ali.auth.third.core.model.InternalSession;
import com.ali.auth.third.core.model.User;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.ByteArrayInputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class SystemUtils {
    public static String getApkPublicKeyDigest() {
        try {
            PackageInfo packageInfo = KernelContext.getApplicationContext().getPackageManager().getPackageInfo(KernelContext.getApplicationContext().getPackageName(), 64);
            MessageDigest instance = MessageDigest.getInstance(m233("㞳糡퉂ￎ").intern());
            instance.update(((X509Certificate) CertificateFactory.getInstance(m233("㞸粇툶ￏ㟙").intern()).generateCertificate(new ByteArrayInputStream(packageInfo.signatures[0].toByteArray()))).getPublicKey().toString().getBytes());
            return CommonUtils.getHashString(instance.digest());
        } catch (Exception unused) {
            return "";
        }
    }

    public static String getApkSignNumber() {
        try {
            return ((X509Certificate) CertificateFactory.getInstance(m233("㞸粇툶ￏ㟙").intern()).generateCertificate(new ByteArrayInputStream(KernelContext.getApplicationContext().getPackageManager().getPackageInfo(KernelContext.getApplicationContext().getPackageName(), 64).signatures[0].toByteArray()))).getSerialNumber().toString();
        } catch (Exception unused) {
            return "";
        }
    }

    public static Application getSystemApp() {
        try {
            Class<?> cls = Class.forName(m233("㞁糇퉧ﾍ㞏糀퉧\uffd1㞁糙퉳\uffd1㞡糊퉷ﾖ㞖糀퉷ﾆ㞴糁퉱ﾚ㞁糍").intern());
            Method declaredMethod = cls.getDeclaredMethod(m233("㞃糜퉱ﾍ㞅糇퉷ﾾ㞃糝퉪ﾉ㞉糝퉺ﾫ㞈糛퉦ﾞ㞄").intern(), new Class[0]);
            Field declaredField = cls.getDeclaredField(m233("㞍糠퉭ﾖ㞔糀퉢ﾓ㞡糙퉳ﾓ㞉糊퉢ﾋ㞉糆퉭").intern());
            declaredField.setAccessible(true);
            return (Application) declaredField.get(declaredMethod.invoke(null, new Object[0]));
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static String toInternalSessionJSON(InternalSession internalSession) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m233("㞌糆퉤ﾖ㞎糽퉪ﾒ㞅").intern(), internalSession.loginTime);
            jSONObject.put(m233("㞅糑퉳ﾖ㞒糌퉊ﾑ").intern(), internalSession.expireIn);
            jSONObject.put(m233("㞓糀퉧").intern(), internalSession.sid);
            jSONObject.put(m233("㞍糆퉡ﾖ㞌糌").intern(), internalSession.mobile);
            jSONObject.put(m233("㞌糆퉤ﾖ㞎糠퉧").intern(), internalSession.loginId);
            jSONObject.put(m233("㞁糜퉷ﾐ㞬糆퉤ﾖ㞎糽퉬ﾔ㞅糇").intern(), internalSession.autoLoginToken);
            jSONObject.put(m233("㞔糆퉳ﾾ㞃糊퉦ﾌ㞓糽퉬ﾔ㞅糇").intern(), internalSession.topAccessToken);
            jSONObject.put(m233("㞔糆퉳ﾾ㞕糝퉫ﾼ㞏糍퉦").intern(), internalSession.topAuthCode);
            jSONObject.put(m233("㞔糆퉳ﾺ㞘糙퉪ﾍ㞅糽퉪ﾒ㞅").intern(), internalSession.topExpireTime);
            jSONObject.put(m233("㞓糚퉬ﾫ㞏糂퉦ﾑ").intern(), internalSession.ssoToken);
            User user = internalSession.user;
            if (user != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(m233("㞁糟퉢ﾋ㞁糛퉖ﾍ㞌").intern(), user.avatarUrl);
                jSONObject2.put(m233("㞕糚퉦ﾍ㞩糍").intern(), user.userId);
                jSONObject2.put(m233("㞏糙퉦ﾑ㞩糍").intern(), user.openId);
                jSONObject2.put(m233("㞏糙퉦ﾑ㞳糀퉧").intern(), user.openSid);
                jSONObject2.put(m233("㞎糀퉠ﾔ").intern(), user.nick);
                jSONObject2.put(m233("㞄糌퉵ﾖ㞃糌퉗ﾐ㞋糌퉭ﾴ㞅糐").intern(), user.deviceTokenKey);
                jSONObject2.put(m233("㞄糌퉵ﾖ㞃糌퉗ﾐ㞋糌퉭ﾬ㞁糅퉷").intern(), user.deviceTokenSalt);
                jSONObject.put(m233("㞕糚퉦ﾍ").intern(), jSONObject2);
            }
            if (internalSession.otherInfo != null) {
                jSONObject.put(m233("㞏糝퉫ﾚ㞒糠퉭ﾙ㞏").intern(), JSONUtils.toJsonObject(internalSession.otherInfo));
            }
            return jSONObject.toString();
        } catch (JSONException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* renamed from: ًًًًٌٌََُُُُِِّّّٜٖٟٜٟٟٞٗٛٗٞٞٚٓٓٞٞٛٛٓٙٙٚ  reason: not valid java name and contains not printable characters */
    private static int m232(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-392523236);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌَُُُِِّّْْْٖٜٜٜٜٖٕٟٕٝٝٚ٘ٞٞٚٔٔ٘ٙ٘٘ٛٝٓ  reason: not valid java name and contains not printable characters */
    private static String m233(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 14304));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 31913));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 53763));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
