package com.ali.auth.third.securityguard;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.ali.auth.third.core.config.ConfigManager;
import com.ali.auth.third.core.context.KernelContext;
import com.ali.auth.third.core.exception.SecRuntimeException;
import com.ali.auth.third.core.service.StorageService;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.alibaba.wireless.security.open.dynamicdataencrypt.IDynamicDataEncryptComponent;
import com.alibaba.wireless.security.open.safetoken.ISafeTokenComponent;
import com.pgl.sys.ces.out.ISdkLite;
import com.ut.mini.UTAnalytics;
import com.ut.mini.UTHitBuilders;
import java.io.UnsupportedEncodingException;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes.dex */
public class SecurityGuardWrapper implements StorageService {
    public static final String TAG = "SecurityGuardWrapper";

    private SecurityGuardManager a() {
        try {
            return SecurityGuardManager.getInstance(KernelContext.context);
        } catch (SecException e2) {
            throw new SecRuntimeException(e2.getErrorCode(), e2);
        }
    }

    private String a(String str, String str2) {
        try {
            return a().getSafeTokenComp().signWithToken(str, str2.getBytes(m339("뮉赑缦ￒ믤").intern()), 0);
        } catch (UnsupportedEncodingException e2) {
            e2.printStackTrace();
            return null;
        } catch (SecException e3) {
            e3.printStackTrace();
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    private byte[] a(byte[] bArr, String str) {
        try {
            return a().getStaticKeyEncryptComp().encrypt(16, str, bArr);
        } catch (SecException e2) {
            throw new SecRuntimeException(e2.getErrorCode(), e2);
        }
    }

    private byte[] b(byte[] bArr, String str) {
        try {
            return a().getStaticKeyEncryptComp().decrypt(16, str, bArr);
        } catch (SecException e2) {
            throw new SecRuntimeException(e2.getErrorCode(), e2);
        }
    }

    /* renamed from: ًًٍََُِِّّْْْٖٟٕٜٜٜٕٟٕٚٚٗ٘ٝٗٙٗٙ٘ٔٝٞٞٝٛٓ٘  reason: not valid java name and contains not printable characters */
    private static int m338(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1974585164;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌُُُُِِِّّّّٟٖٖٟٜٟٟٙٔٚٞٗٔ٘ٔٔٞٓٞٔٔٓٗٛٔٞٗٔ  reason: not valid java name and contains not printable characters */
    private static String m339(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 48092));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 36101));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 32608));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.ali.auth.third.core.service.StorageService
    public String decrypt(String str) {
        String intern = m339("뮌赤缇ﾚ뮃赀缘ﾋ뮹赫缄").intern();
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            IDynamicDataEncryptComponent dynamicDataEncryptComp = a().getDynamicDataEncryptComp();
            if (dynamicDataEncryptComp != null) {
                String dynamicDecrypt = dynamicDataEncryptComp.dynamicDecrypt(str);
                return TextUtils.isEmpty(dynamicDecrypt) ? str : dynamicDecrypt;
            }
            UTHitBuilders.UTCustomHitBuilder uTCustomHitBuilder = new UTHitBuilders.UTCustomHitBuilder(m339("뮏赠缓ﾌ뮵赪缎ﾲ뮽赫缁ﾘ뮹起缤ﾚ뮿起缙ﾏ뮨赋缕ﾓ뮰").intern());
            uTCustomHitBuilder.setEventPage(intern);
            UTAnalytics.getInstance().getDefaultTracker().send(uTCustomHitBuilder.build());
            return "";
        } catch (Exception e2) {
            UTHitBuilders.UTCustomHitBuilder uTCustomHitBuilder2 = new UTHitBuilders.UTCustomHitBuilder(m339("뮏赠缓ﾌ뮵赪缎ﾲ뮽赫缁ﾘ뮹起缤ﾚ뮿起缙ﾏ뮨赀缘ﾜ뮹赵缔ﾖ뮳赫").intern());
            uTCustomHitBuilder2.setEventPage(intern);
            UTAnalytics.getInstance().getDefaultTracker().send(uTCustomHitBuilder2.build());
            e2.printStackTrace();
            return "";
        }
    }

    @Override // com.ali.auth.third.core.service.StorageService
    public String encode(String str) {
        String intern = m339("뮌赤缇ﾚ뮃赀缘ﾋ뮹赫缄").intern();
        if (!TextUtils.isEmpty(str)) {
            try {
                IDynamicDataEncryptComponent dynamicDataEncryptComp = a().getDynamicDataEncryptComp();
                if (dynamicDataEncryptComp != null) {
                    String dynamicEncrypt = dynamicDataEncryptComp.dynamicEncrypt(str);
                    return TextUtils.isEmpty(dynamicEncrypt) ? str : dynamicEncrypt;
                }
                UTHitBuilders.UTCustomHitBuilder uTCustomHitBuilder = new UTHitBuilders.UTCustomHitBuilder(m339("뮏赠缓ﾌ뮵赪缎ﾲ뮽赫缁ﾘ뮹起缥ﾑ뮿起缙ﾏ뮨赋缕ﾓ뮰").intern());
                uTCustomHitBuilder.setEventPage(intern);
                UTAnalytics.getInstance().getDefaultTracker().send(uTCustomHitBuilder.build());
            } catch (Exception e2) {
                UTHitBuilders.UTCustomHitBuilder uTCustomHitBuilder2 = new UTHitBuilders.UTCustomHitBuilder(m339("뮏赠缓ﾌ뮵赪缎ﾲ뮽赫缁ﾘ뮹起缥ﾑ뮿赪缄ﾚ뮙赽缃ﾚ뮬赱缉ﾐ뮲").intern());
                uTCustomHitBuilder2.setEventPage(intern);
                UTAnalytics.getInstance().getDefaultTracker().send(uTCustomHitBuilder2.build());
                e2.printStackTrace();
            }
        }
        return str;
    }

    @Override // com.ali.auth.third.core.service.StorageService
    public String getAppKey() {
        try {
            return a().getStaticDataStoreComp().getAppKeyByIndex(ConfigManager.getAppKeyIndex(), ConfigManager.POSTFIX_OF_SECURITY_JPG);
        } catch (SecException e2) {
            throw new SecRuntimeException(e2.getErrorCode(), e2);
        }
    }

    @Override // com.ali.auth.third.core.service.StorageService
    public String getDDpExValue(String str) {
        try {
            return a().getDynamicDataStoreComp().getStringDDpEx(str, 0);
        } catch (SecException unused) {
            return null;
        }
    }

    @Override // com.ali.auth.third.core.service.StorageService
    public String getUmid() {
        try {
            return a().getUMIDComp().getSecurityToken();
        } catch (SecException e2) {
            throw new SecRuntimeException(e2.getErrorCode(), e2);
        }
    }

    @Override // com.ali.auth.third.core.service.StorageService
    public String getValue(String str, boolean z) {
        try {
            return z ? a().getDynamicDataStoreComp().getString(str) : a().getStaticDataStoreComp().getExtraData(str, ConfigManager.POSTFIX_OF_SECURITY_JPG);
        } catch (SecException unused) {
            return null;
        }
    }

    @Override // com.ali.auth.third.core.service.StorageService
    public void putDDpExValue(String str, String str2) {
        try {
            a().getDynamicDataStoreComp().putStringDDpEx(str, str2, 0);
        } catch (SecException e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.ali.auth.third.core.service.StorageService
    public void putValue(String str, String str2, boolean z) {
        try {
            a().getDynamicDataStoreComp().putString(str, str2);
        } catch (SecException e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.ali.auth.third.core.service.StorageService
    public void removeDDpExValue(String str) {
        try {
            a().getDynamicDataStoreComp().removeStringDDpEx(str, 0);
        } catch (SecException e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.ali.auth.third.core.service.StorageService
    public void removeSafeToken(String str) {
        try {
            a().getSafeTokenComp().removeToken(str);
        } catch (SecException e2) {
            e2.printStackTrace();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.ali.auth.third.core.service.StorageService
    public void removeValue(String str, boolean z) {
        if (z) {
            try {
                a().getDynamicDataStoreComp().removeString(str);
            } catch (SecException e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // com.ali.auth.third.core.service.StorageService
    public synchronized boolean saveSafeToken(String str, String str2) {
        if (TextUtils.isEmpty(str) || a() == null) {
            return false;
        }
        try {
            ISafeTokenComponent safeTokenComp = a().getSafeTokenComp();
            if (safeTokenComp == null) {
                return false;
            }
            String[] strArr = {"", "", "", ""};
            int length = strArr.length;
            return safeTokenComp.saveToken(str, str2, strArr[0], 0);
        } catch (SecException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    @Override // com.ali.auth.third.core.service.StorageService
    public void setUmid(String str) {
    }

    @Override // com.ali.auth.third.core.service.StorageService
    public String signMap(String str, TreeMap<String, String> treeMap) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : treeMap.entrySet()) {
            sb.append(entry.getKey());
            sb.append(m339("믡").intern());
            sb.append(entry.getValue());
            sb.append(m339("믺").intern());
        }
        String substring = sb.substring(0, sb.length() - 1);
        Log.e(m339("뮈资缧").intern(), m339("뮱赤缐ￂ").intern() + substring);
        return a(str, substring);
    }

    @Override // com.ali.auth.third.core.service.StorageService
    public String symDecrypt(String str, String str2) {
        try {
            byte[] decode = Base64.decode(str, 8);
            if (TextUtils.isEmpty(str2)) {
                str2 = m339("뮯赠缅ﾛ뮃赮缅ﾆ").intern();
            }
            try {
                return new String(b(decode, str2), m339("뮉赑缦ￒ믤").intern());
            } catch (SecRuntimeException e2) {
                throw e2;
            }
        } catch (UnsupportedEncodingException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // com.ali.auth.third.core.service.StorageService
    public String symEncrypt(String str, String str2) {
        try {
            byte[] bytes = str.getBytes(m339("뮉赑缦ￒ믤").intern());
            if (TextUtils.isEmpty(str2)) {
                str2 = m339("뮯赠缅ﾛ뮃赮缅ﾆ").intern();
            }
            try {
                return Base64.encodeToString(a(bytes, str2), 11);
            } catch (SecRuntimeException e2) {
                throw e2;
            }
        } catch (UnsupportedEncodingException unused) {
            throw new RuntimeException();
        }
    }
}
