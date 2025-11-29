package com.lody.virtual.client.hook.providers;

import android.os.Build;
import android.os.Bundle;
import com.lody.virtual.client.VClientImpl;
import com.lody.virtual.client.hook.base.MethodBox;
import com.lody.virtual.server.p371pm.VUserManagerService;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class SettingsProviderHook extends ExternalProviderHook {
    public static final int METHOD_GET = 0;
    public static final int METHOD_PUT = 1;
    public static final Map<String, String> PRE_SET_VALUES = new HashMap();
    public static final String TAG = "SettingsProviderHook";

    static {
        PRE_SET_VALUES.put("user_setup_complete", "1");
        PRE_SET_VALUES.put("install_non_market_apps", "0");
    }

    public SettingsProviderHook(Object obj) {
        super(obj);
    }

    public static int getMethodType(String str) {
        if (str.startsWith("GET_")) {
            return 0;
        }
        return str.startsWith("PUT_") ? 1 : -1;
    }

    public static boolean isSecureMethod(String str) {
        return str.endsWith("secure");
    }

    private Bundle wrapBundle(String str, String str2) {
        Bundle bundle = new Bundle();
        if (Build.VERSION.SDK_INT >= 24) {
            bundle.putString(VUserManagerService.TAG_NAME, str);
            bundle.putString("value", str2);
        } else {
            bundle.putString(str, str2);
        }
        return bundle;
    }

    @Override // com.lody.virtual.client.hook.providers.ProviderHook
    public Bundle call(MethodBox methodBox, String str, String str2, Bundle bundle) throws InvocationTargetException {
        if (!VClientImpl.get().isBound()) {
            return (Bundle) methodBox.call();
        }
        int methodType = getMethodType(str);
        if (methodType == 0) {
            String str3 = PRE_SET_VALUES.get(str2);
            if (str3 != null) {
                return wrapBundle(str2, str3);
            }
            if ("android_id".equals(str2)) {
                return wrapBundle("android_id", VClientImpl.get().getDeviceInfo().androidId);
            }
        }
        if (1 == methodType && isSecureMethod(str)) {
            return null;
        }
        try {
            return (Bundle) methodBox.call();
        } catch (InvocationTargetException e) {
            if (e.getCause() instanceof SecurityException) {
                return null;
            }
            throw e;
        }
    }

    @Override // com.lody.virtual.client.hook.providers.ExternalProviderHook, com.lody.virtual.client.hook.providers.ProviderHook
    public void processArgs(Method method, Object... objArr) {
        super.processArgs(method, objArr);
    }
}
