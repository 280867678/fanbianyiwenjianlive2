package com.amap.api.maps;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.amap.api.p213a.p214a.AuthConfigManager;
import com.amap.api.p213a.p214a.BaseNetManager;
import com.amap.api.p213a.p214a.HttpsDecisionUtil;
import com.amap.api.p213a.p214a.MapFragmentDelegateImp;

/* loaded from: classes.dex */
public final class MapsInitializer {
    public static final int HTTP = 1;
    public static final int HTTPS = 2;

    /* renamed from: a */
    private static boolean f11927a = true;

    /* renamed from: b */
    private static boolean f11928b = true;

    /* renamed from: c */
    private static boolean f11929c = false;

    /* renamed from: d */
    private static int f11930d = 1;
    public static String sdcardDir = "";

    public static String getVersion() {
        return "6.5.0";
    }

    public static void setBuildingHeight(int i) {
    }

    public static void initialize(Context context) throws RemoteException {
        if (context != null) {
            MapFragmentDelegateImp.f10817a = context.getApplicationContext();
        } else {
            Log.w("MapsInitializer", "the context is null");
        }
    }

    public static void setNetWorkEnable(boolean z) {
        f11927a = z;
    }

    public static boolean getNetWorkEnable() {
        return f11927a;
    }

    public static void setApiKey(String str) {
        if (str != null && str.trim().length() > 0) {
            AuthConfigManager.m15043a(MapFragmentDelegateImp.f10817a, str);
        }
    }

    public static void loadWorldGridMap(boolean z) {
        f11929c = z;
    }

    public static boolean isLoadWorldGridMap() {
        return f11929c;
    }

    public static void setDownloadCoordinateConvertLibrary(boolean z) {
        f11928b = z;
    }

    public static boolean isDownloadCoordinateConvertLibrary() {
        return f11928b;
    }

    public static void setHost(String str) {
        if (TextUtils.isEmpty(str)) {
            BaseNetManager.f10283a = -1;
            BaseNetManager.f10284b = "";
            return;
        }
        BaseNetManager.f10283a = 1;
        BaseNetManager.f10284b = str;
    }

    public static void setProtocol(int i) {
        f11930d = i;
        HttpsDecisionUtil.m14963a().m14959a(f11930d == 2);
    }

    public static int getProtocol() {
        return f11930d;
    }
}
