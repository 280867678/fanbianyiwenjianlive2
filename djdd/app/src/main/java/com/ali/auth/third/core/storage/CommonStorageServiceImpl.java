package com.ali.auth.third.core.storage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.text.TextUtils;
import com.ali.auth.third.core.context.KernelContext;
import com.ali.auth.third.core.exception.SecRuntimeException;
import com.ali.auth.third.core.model.Constants;
import com.ali.auth.third.core.service.StorageService;
import com.ali.auth.third.core.storage.aes.AESCrypt;
import com.ali.auth.third.core.storage.aes.MD5;
import com.pgl.sys.ces.out.ISdkLite;
import e.a.a.c.b;
import java.security.GeneralSecurityException;
import java.util.TreeMap;

/* loaded from: classes.dex */
public class CommonStorageServiceImpl implements StorageService {

    /* renamed from: c  reason: collision with root package name */
    private String f997c;

    /* renamed from: b  reason: collision with root package name */
    private Context f996b = KernelContext.getApplicationContext();

    /* renamed from: a  reason: collision with root package name */
    private SharedPreferences f995a = this.f996b.getSharedPreferences(Constants.TB_SESSION, 0);

    /* renamed from: ًًًٍٍٍٍٍَُِّّّّْْْٜٜٜٟٜٕٓٓٚٗٝٚٗ٘٘ٔٛٓٓ٘ٝ٘  reason: not valid java name and contains not printable characters */
    private static String m158(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 1420));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 16612));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 61431));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍٍَََُِِّّّْْْٟٕٕٜٜٜٟٕٟٟٟٖٕٕٟٜٚ٘ٝٝٚٗٝٚ  reason: not valid java name and contains not printable characters */
    private static int m159(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 586132917;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.ali.auth.third.core.service.StorageService
    public String decrypt(String str) {
        return str;
    }

    @Override // com.ali.auth.third.core.service.StorageService
    public String encode(String str) {
        return str;
    }

    @Override // com.ali.auth.third.core.service.StorageService
    public String getAppKey() {
        Object obj;
        try {
            ApplicationInfo applicationInfo = this.f996b.getPackageManager().getApplicationInfo(this.f996b.getPackageName(), b.FILTER_TYPE_DUPLICATE_MERGE);
            if (!(applicationInfo.metaData == null || (obj = applicationInfo.metaData.get(m158("\u05ef䂋\uef9a\uffd1\u05ed䂈\uef9eﾝ\u05ed䂆\uef96\uffd1\u05ed䂔\uef87\uffd1\u05ed䂔\uef87ﾔש䂝").intern())) == null)) {
                return obj.toString();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.ali.auth.third.core.service.StorageService
    public String getDDpExValue(String str) {
        return null;
    }

    @Override // com.ali.auth.third.core.service.StorageService
    public String getUmid() {
        return this.f997c;
    }

    @Override // com.ali.auth.third.core.service.StorageService
    public String getValue(String str, boolean z) {
        String string = this.f995a.getString(str, "");
        if (TextUtils.isEmpty(string)) {
            return string;
        }
        return symDecrypt(string, MD5.getMD5(KernelContext.timestamp + ""));
    }

    @Override // com.ali.auth.third.core.service.StorageService
    public void putDDpExValue(String str, String str2) {
    }

    @Override // com.ali.auth.third.core.service.StorageService
    @SuppressLint({"NewApi"})
    public void putValue(String str, String str2, boolean z) {
        String symEncrypt = symEncrypt(str2, MD5.getMD5(KernelContext.timestamp + ""));
        if (Build.VERSION.SDK_INT >= 9) {
            this.f995a.edit().putString(str, symEncrypt).apply();
        } else {
            this.f995a.edit().putString(str, symEncrypt).commit();
        }
    }

    @Override // com.ali.auth.third.core.service.StorageService
    public void removeDDpExValue(String str) {
    }

    @Override // com.ali.auth.third.core.service.StorageService
    public void removeSafeToken(String str) {
    }

    @Override // com.ali.auth.third.core.service.StorageService
    public void removeValue(String str, boolean z) {
        this.f995a.edit().remove(str);
    }

    @Override // com.ali.auth.third.core.service.StorageService
    public boolean saveSafeToken(String str, String str2) {
        return false;
    }

    @Override // com.ali.auth.third.core.service.StorageService
    public void setUmid(String str) {
        this.f997c = str;
    }

    @Override // com.ali.auth.third.core.service.StorageService
    public String signMap(String str, TreeMap<String, String> treeMap) {
        return null;
    }

    @Override // com.ali.auth.third.core.service.StorageService
    public String symDecrypt(String str, String str2) {
        try {
            return AESCrypt.decrypt(str2, str);
        } catch (GeneralSecurityException e2) {
            throw new SecRuntimeException(-2, e2);
        }
    }

    @Override // com.ali.auth.third.core.service.StorageService
    public String symEncrypt(String str, String str2) {
        try {
            return AESCrypt.encrypt(str2, str);
        } catch (GeneralSecurityException e2) {
            throw new SecRuntimeException(-1, e2);
        }
    }
}
