package com.amap.api.p213a.p214a;

import com.amap.api.p213a.p214a.SDKInfo;
import com.autonavi.amap.mapcore.Inner_3dMap_location;
import com.tencent.connect.common.Constants;

/* compiled from: Util.java */
/* renamed from: com.amap.api.a.a.kr */
/* loaded from: classes.dex */
public final class C2180kr {

    /* renamed from: b */
    private static final String[] f10477b = {"com.amap.api.maps", "com.amap.api.mapcore", "com.autonavi.amap.mapcore", "com.amap.api.3dmap.admic", "com.amap.api.trace", "com.amap.api.trace.core"};

    /* renamed from: c */
    private static final String[] f10478c = {"com.amap.api.mapcore2d", "com.amap.api.maps2d"};

    /* renamed from: d */
    private static final String[] f10479d = {"com.amap.trace"};

    /* renamed from: a */
    static SDKInfo f10476a = null;

    /* renamed from: a */
    public static SDKInfo m14244a() throws AMapCoreException {
        Class<?> cls;
        Class<?> cls2;
        SDKInfo a;
        SDKInfo glVar = f10476a;
        if (glVar != null) {
            return glVar;
        }
        try {
            cls = Class.forName("com.amap.api.maps.MapsInitializer");
        } catch (Throwable unused) {
            cls = null;
        }
        try {
            if (cls != null) {
                String str = (String) Reflect.m14127a(cls, "getVersion", (Object[]) null, (Class<?>[]) null);
                a = new SDKInfo.C2108a("3dmap", str, "AMAP_SDK_Android_Map_" + str).m14898a(f10477b).m14901a();
            } else {
                cls = Class.forName("com.amap.api.maps2d.MapsInitializer");
                String str2 = (String) Reflect.m14127a(cls, "getVersion", (Object[]) null, (Class<?>[]) null);
                a = new SDKInfo.C2108a("2dmap", str2, "AMAP_SDK_Android_2DMap_" + str2).m14898a(f10478c).m14901a();
            }
            f10476a = a;
        } catch (Throwable unused2) {
        }
        if (cls == null) {
            try {
                cls2 = Class.forName("com.amap.trace.AMapTraceClient");
            } catch (Throwable unused3) {
                cls2 = null;
            }
            if (cls2 != null) {
                try {
                    String str3 = (String) Reflect.m14127a(cls2, "getVersion", (Object[]) null, (Class<?>[]) null);
                    f10476a = new SDKInfo.C2108a("trace", str3, "AMAP_TRACE_Android_" + str3).m14898a(f10479d).m14901a();
                } catch (Throwable unused4) {
                }
            }
        }
        return f10476a;
    }

    /* renamed from: a */
    public static boolean m14243a(MapLocationModel knVar) {
        if (knVar != null && !knVar.m14271d().equals(Constants.VIA_SHARE_TYPE_PUBLISHVIDEO) && !knVar.m14271d().equals("5") && !knVar.m14271d().equals(Constants.VIA_SHARE_TYPE_INFO)) {
            return m14242a((Inner_3dMap_location) knVar);
        }
        return false;
    }

    /* renamed from: a */
    private static boolean m14242a(Inner_3dMap_location inner_3dMap_location) {
        double longitude = inner_3dMap_location.getLongitude();
        double latitude = inner_3dMap_location.getLatitude();
        return !(longitude == 0.0d && latitude == 0.0d) && longitude <= 180.0d && latitude <= 90.0d && longitude >= -180.0d && latitude >= -90.0d;
    }
}
