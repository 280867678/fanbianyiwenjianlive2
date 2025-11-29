package com.ali.auth.third.core.context;

import android.content.Context;
import android.content.res.Resources;
import com.ali.auth.third.core.WebViewProxy;
import com.ali.auth.third.core.config.AuthOption;
import com.ali.auth.third.core.config.ConfigManager;
import com.ali.auth.third.core.config.Environment;
import com.ali.auth.third.core.registry.ServiceRegistration;
import com.ali.auth.third.core.registry.a;
import com.ali.auth.third.core.registry.a.b;
import com.ali.auth.third.core.service.CredentialService;
import com.ali.auth.third.core.service.MemberExecutorService;
import com.ali.auth.third.core.service.RpcService;
import com.ali.auth.third.core.service.StorageService;
import com.ali.auth.third.core.service.UserTrackerService;
import com.ali.auth.third.core.util.SystemUtils;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes.dex */
public class KernelContext {
    public static final String SDK_VERSION_MINI;
    public static final String SDK_VERSION_STD;
    public static final String TAG = "kernel";
    public static String UUID = null;
    public static volatile Context context = null;
    public static CredentialService credentialService = null;
    public static volatile Boolean isInitOk = null;
    public static boolean isMini = true;
    public static WebViewProxy mWebViewProxy;
    public static String packageName;
    public static Resources resources;
    public static String sdkVersion;
    public static StorageService storageService;
    public static boolean supportOfflineLogin;
    public static volatile boolean syncInitialized;
    public static long timestamp;
    public static AuthOption authOption = AuthOption.NORMAL;
    public static AuthOption sOneTimeAuthOption = null;
    public static final ReentrantLock initLock = new ReentrantLock();
    public static volatile a serviceRegistry = new com.ali.auth.third.core.registry.a.a();
    public static MemberExecutorService executorService = new com.ali.auth.third.core.service.impl.a();

    static {
        StringBuilder sb = new StringBuilder();
        String intern = m35("ᄴ佚").intern();
        sb.append(intern);
        sb.append(ConfigManager.SDK_VERSION.toString());
        sb.append(m35("ᅸ佨酭ﾑᄼ").intern());
        SDK_VERSION_MINI = sb.toString();
        SDK_VERSION_STD = intern + ConfigManager.SDK_VERSION.toString() + m35("ᅸ佶酰ﾛ").intern();
        sdkVersion = SDK_VERSION_MINI;
    }

    public static boolean checkServiceValid() {
        return (context == null || serviceRegistry == null || getServices(RpcService.class) == null || getServices(StorageService.class) == null || getServices(UserTrackerService.class) == null || getServices(CredentialService.class) == null || storageService == null || credentialService == null) ? false : true;
    }

    public static String getAppKey() {
        return storageService.getAppKey();
    }

    public static synchronized Context getApplicationContext() {
        synchronized (KernelContext.class) {
            if (context != null) {
                return context;
            }
            return SystemUtils.getSystemApp();
        }
    }

    public static Environment getEnvironment() {
        return ConfigManager.getInstance().getEnvironment();
    }

    public static <T> T getService(Class<T> cls) {
        return (T) serviceRegistry.a(cls, null);
    }

    public static <T> T getService(Class<T> cls, Map<String, String> map) {
        return (T) serviceRegistry.a(cls, map);
    }

    public static <T> T[] getServices(Class<T> cls) {
        return (T[]) serviceRegistry.b(cls, null);
    }

    public static ServiceRegistration registerService(Class<?>[] clsArr, Object obj, Map<String, String> map) {
        return serviceRegistry.a(clsArr, obj, map == null ? new HashMap() : new HashMap(map));
    }

    public static void wrapServiceRegistry() {
        if (!(serviceRegistry instanceof b)) {
            serviceRegistry = new b(serviceRegistry);
        }
    }

    /* renamed from: ًًًٌٍٍَُُِِّّْٕٖٕٕٕٟٕٞٓٗٞٔٙٙٛٞٞٝٚٓٞٙٔٞٛٓ  reason: not valid java name and contains not printable characters */
    private static int m34(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 729600989;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌٌٌٍٍٍَََْْٟٕٖٕٖٕٕٟٔ٘ٗٞٓٛٔٔٙٞٔٞ٘ٔٔٓٙ٘ٗٔٙ  reason: not valid java name and contains not printable characters */
    private static String m35(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 4437));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 20229));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 37124));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
