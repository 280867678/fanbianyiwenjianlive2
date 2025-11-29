package com.bytedance.sdk.openadsdk.utils;

import a.b.a.h0;
import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTLocation;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.n;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* compiled from: AdLocationUtils.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private static long f3498a = 1800000;

    /* renamed from: b  reason: collision with root package name */
    private static Handler f3499b = new Handler(Looper.getMainLooper());

    /* renamed from: c  reason: collision with root package name */
    private static ExecutorService f3500c = Executors.newSingleThreadExecutor();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AdLocationUtils.java */
    /* loaded from: classes.dex */
    public static class a implements Callable<TTLocation> {
        private a() {
        }

        /* renamed from: ًًٌٌٌٍِِِِِّّْٖٖٟٖٛٝٝ٘٘ٓٚ٘٘ٓ٘ٔٝٔٝٝ٘ٚٙٛٚٗ  reason: not valid java name and contains not printable characters */
        private static String m2451(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 23827));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 26564));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 32849));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًًٌٍٍٍََََُُِِِِّّٖٕٜٕٖٕٙٚٗٞٔٚٛٔٚٗٓٝٚٚ  reason: not valid java name and contains not printable characters */
        private static int m2452(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1815580821);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: a */
        public TTLocation call() throws Exception {
            return h.b().c().getTTLocation();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AdLocationUtils.java */
    /* loaded from: classes.dex */
    public static class b implements Callable<Location> {

        /* renamed from: a  reason: collision with root package name */
        private LocationManager f3507a;

        /* renamed from: b  reason: collision with root package name */
        private String f3508b;

        public b(LocationManager locationManager, String str) {
            this.f3507a = locationManager;
            this.f3508b = str;
        }

        /* renamed from: ًًٌٌٌٍٍَُُّّْٜٕٖٟٟٕٕٖٟٓ٘ٚٞٚٙ٘ٔٞٝ٘ٙٙٗ٘ٛ٘ٞ  reason: not valid java name and contains not printable characters */
        private static String m2453(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 21227));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 42946));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 37789));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٌٌٌٍٍٍٍََِّْْْٜٕٖٖٖٖٜٖٖٜٛٔٚٞٛٚٗٞٞٓٓ٘  reason: not valid java name and contains not printable characters */
        private static int m2454(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 294366435;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: a */
        public Location call() throws Exception {
            long currentTimeMillis = System.currentTimeMillis();
            Location lastKnownLocation = this.f3507a.getLastKnownLocation(this.f3508b);
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            s.b(m2453("努Ꞧ鏑ﾐ劈ꞣ鏩ﾖ劄\ua7ac鏈ﾋ劂\ua7ae鏮").intern(), m2453("劇\ua7ad鏾ﾞ功\ua7ab鏲ﾑ勑").intern() + lastKnownLocation + m2453("勇ꞥ鏸ﾋ劧ꞣ鏮ﾋ加\ua7ac鏲ﾈ劅ꞎ鏲ﾜ劊\ua7b6鏴ﾐ劅\ua7e2鏨ﾌ劎\ua7e2鏩ﾖ劆ꞧ鎽ￅ").intern() + currentTimeMillis2);
            return lastKnownLocation;
        }
    }

    private static boolean b(Context context) {
        long longValue = com.bytedance.sdk.openadsdk.core.d.a(context).b(m2443("㇚\ud840ٶﾋ㇟\ud84f٠").intern(), -1L).longValue();
        return longValue == -1 || System.currentTimeMillis() - longValue > f3498a;
    }

    @h0
    private static c c(Context context) {
        com.bytedance.sdk.openadsdk.core.d a2 = com.bytedance.sdk.openadsdk.core.d.a(context);
        float b2 = a2.b(m2443("㇚\ud843ٱﾖ㇂\ud857١ﾚ").intern(), -1.0f);
        float b3 = a2.b(m2443("㇚\ud84d٫ﾘ㇟\ud856ٰﾛ㇓").intern(), -1.0f);
        if (b2 == -1.0f || b3 == -1.0f) {
            return null;
        }
        return new c(b2, b3);
    }

    private static c d(final Context context) {
        c cVar = null;
        if (!h.b().c().isCanUseLocation()) {
            try {
                TTLocation a2 = a();
                if (a2 != null) {
                    a(context, a2);
                    return new c(Double.valueOf(a2.getLatitude()).floatValue(), Double.valueOf(a2.getLongitude()).floatValue());
                }
            } catch (Throwable unused) {
            }
            return null;
        }
        final LocationManager locationManager = (LocationManager) context.getSystemService(m2443("㇚\ud84d٦ﾞ㇂\ud84b٪ﾑ").intern());
        if (locationManager != null) {
            try {
                Location a3 = a(locationManager);
                if (a3 != null && b(a3)) {
                    b(context, a3);
                    cVar = new c((float) a3.getLatitude(), (float) a3.getLongitude());
                }
                if (Looper.myLooper() != Looper.getMainLooper()) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.d.1
                        /* renamed from: ًٌٌٌٍَََََُُِِِِّّْٟٖٖٕٕٜٜٟ٘ٓٞٞ٘ٛ٘ٗٝٙٔٚٙ  reason: not valid java name and contains not printable characters */
                        private static String m2445(String str) {
                            StringBuilder sb = new StringBuilder();
                            char[] charArray = str.toCharArray();
                            for (int i2 = 0; i2 < charArray.length; i2++) {
                                switch (i2 % 4) {
                                    case 0:
                                        sb.append((char) (charArray[i2] ^ 20755));
                                        break;
                                    case 1:
                                        sb.append((char) (charArray[i2] ^ 29392));
                                        break;
                                    case 2:
                                        sb.append((char) (charArray[i2] ^ 26338));
                                        break;
                                    default:
                                        sb.append((char) (charArray[i2] ^ 65535));
                                        break;
                                }
                            }
                            return sb.toString();
                        }

                        /* renamed from: ًًٌٌٍََُُّْْٟٕٟٟٜٟٕٟٜٜٖٝ٘ٚٔ٘ٚٗٛٓٔٚٞٗٓٝٝٔ  reason: not valid java name and contains not printable characters */
                        private static int m2446(int i2) {
                            int[] iArr = new int[4];
                            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                            iArr[0] = i2 & ISdkLite.REGION_UNSET;
                            for (int i3 = 0; i3 < iArr.length; i3++) {
                                iArr[i3] = iArr[i3] ^ (-1013106449);
                            }
                            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            d.b(context, locationManager);
                        }
                    });
                } else {
                    b(context, locationManager);
                }
            } catch (Throwable th) {
                if (s.c()) {
                    th.printStackTrace();
                }
            }
        }
        return cVar;
    }

    /* renamed from: ٌٌٍََََُُُُِِّْْٕٕٕٖٖٟٖٕ٘ٞ٘ٚٛٙٗٝٔٓٔٔٚٝٛ٘  reason: not valid java name and contains not printable characters */
    private static String m2443(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 12726));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 55330));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 1541));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٌٍٍٍٍََُّّّْٟٜٕٜٟٖٖٓٗٝٗٛٓٓٞٚ٘ٓٝٝٙٙٞٚٔٓٛ  reason: not valid java name and contains not printable characters */
    private static int m2444(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-944183337);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    private static String b(LocationManager locationManager) {
        String intern = m2443("㇑\ud852ٶ").intern();
        if (locationManager.isProviderEnabled(intern)) {
            return intern;
        }
        String intern2 = m2443("㇘\ud847ٱﾈ㇙\ud850ٮ").intern();
        if (locationManager.isProviderEnabled(intern2)) {
            return intern2;
        }
        String intern3 = m2443("㇆\ud843ٶﾌ㇟\ud854٠").intern();
        if (locationManager.isProviderEnabled(intern3)) {
            return intern3;
        }
        return null;
    }

    @h0
    public static c a(Context context) {
        if (!h.b().c().isCanUseLocation() && h.b().c().getTTLocation() == null) {
            return null;
        }
        Context a2 = context == null ? n.a() : StubApp.getOrigApplicationContext(context.getApplicationContext());
        f3498a = n.h().i() * 60 * 1000;
        return !b(a2) ? c(a2) : d(a2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(final Context context, final LocationManager locationManager) {
        if (context != null && locationManager != null) {
            final LocationListener locationListener = new LocationListener() { // from class: com.bytedance.sdk.openadsdk.utils.d.2
                /* renamed from: ًٌٍٍَََُِّّْْٜٜٜٕٕٙٙ٘٘ٛٓٔٔٛٗٝٝٝٔٔٙٓ٘ٗ٘ٓٔ  reason: not valid java name and contains not printable characters */
                private static int m2447(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-1007382639);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًٌٍٍُُِِِّْٟٕٜٜٟٜٟٖٟٙٞٔٞٙٚ٘ٚٛٔٞٓٙ٘ٚٛٔٚٓٞ  reason: not valid java name and contains not printable characters */
                private static String m2448(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 28739));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 50145));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 15721));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                @Override // android.location.LocationListener
                public void onLocationChanged(Location location) {
                    if (location != null && d.b(location)) {
                        d.b(context, location);
                    }
                    d.b(locationManager, this);
                }

                @Override // android.location.LocationListener
                public void onProviderDisabled(String str) {
                }

                @Override // android.location.LocationListener
                public void onProviderEnabled(String str) {
                }

                @Override // android.location.LocationListener
                public void onStatusChanged(String str, int i2, Bundle bundle) {
                }
            };
            try {
                String b2 = b(locationManager);
                if (!TextUtils.isEmpty(b2)) {
                    locationManager.requestSingleUpdate(b2, locationListener, Looper.getMainLooper());
                    f3499b.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.d.3
                        /* renamed from: ًٍٍُُِِِّّّٕٟٕٕٜٕٜٕٟٖٕٕٗٞٝ٘ٞٛٚٛٗٚ٘ٚٔٔٝٔٝ  reason: not valid java name and contains not printable characters */
                        private static int m2449(int i2) {
                            int[] iArr = new int[4];
                            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                            iArr[0] = i2 & ISdkLite.REGION_UNSET;
                            for (int i3 = 0; i3 < iArr.length; i3++) {
                                iArr[i3] = iArr[i3] ^ 736312366;
                            }
                            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                        }

                        /* renamed from: ًٍَََََُِّٟٖٖٕٖٖٟٙ٘ٛ٘ٗٝٚٛٗٝٙٚٞٗٚٝ٘ٚٔٛٚ٘ٛ  reason: not valid java name and contains not printable characters */
                        private static String m2450(String str) {
                            StringBuilder sb = new StringBuilder();
                            char[] charArray = str.toCharArray();
                            for (int i2 = 0; i2 < charArray.length; i2++) {
                                switch (i2 % 4) {
                                    case 0:
                                        sb.append((char) (charArray[i2] ^ 15410));
                                        break;
                                    case 1:
                                        sb.append((char) (charArray[i2] ^ 17316));
                                        break;
                                    case 2:
                                        sb.append((char) (charArray[i2] ^ 43201));
                                        break;
                                    default:
                                        sb.append((char) (charArray[i2] ^ 65535));
                                        break;
                                }
                            }
                            return sb.toString();
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            d.b(locationManager, locationListener);
                        }
                    }, 30000L);
                }
            } catch (Throwable th) {
                if (s.c()) {
                    th.printStackTrace();
                }
                b(locationManager, locationListener);
            }
        }
    }

    private static Location a(LocationManager locationManager) {
        Location a2 = a(locationManager, m2443("㇑\ud852ٶ").intern());
        if (a2 == null) {
            a2 = a(locationManager, m2443("㇘\ud847ٱﾈ㇙\ud850ٮ").intern());
        }
        return a2 == null ? a(locationManager, m2443("㇆\ud843ٶﾌ㇟\ud854٠").intern()) : a2;
    }

    private static Location a(LocationManager locationManager, String str) {
        try {
            FutureTask futureTask = new FutureTask(new b(locationManager, str));
            f3500c.execute(futureTask);
            Location location = (Location) futureTask.get(1L, TimeUnit.SECONDS);
            String intern = m2443("ㇷ\ud846ىﾐ㇕\ud843ٱﾖ㇙\ud84cِﾋ㇟\ud84eٶ").intern();
            s.b(intern, m2443("㇚\ud84d٦ﾞ㇂\ud84b٪ﾑㆌ").intern() + location);
            return location;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(LocationManager locationManager, LocationListener locationListener) {
        if (locationManager != null && locationListener != null) {
            try {
                locationManager.removeUpdates(locationListener);
            } catch (Throwable th) {
                if (s.c()) {
                    th.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Context context, Location location) {
        if (b(location)) {
            com.bytedance.sdk.openadsdk.core.d a2 = com.bytedance.sdk.openadsdk.core.d.a(context);
            a2.a(m2443("㇚\ud843ٱﾖ㇂\ud857١ﾚ").intern(), (float) location.getLatitude());
            a2.a(m2443("㇚\ud84d٫ﾘ㇟\ud856ٰﾛ㇓").intern(), (float) location.getLongitude());
            a2.a(m2443("㇚\ud840ٶﾋ㇟\ud84f٠").intern(), System.currentTimeMillis());
        }
    }

    private static TTLocation a() {
        try {
            FutureTask futureTask = new FutureTask(new a());
            f3500c.execute(futureTask);
            TTLocation tTLocation = (TTLocation) futureTask.get(1L, TimeUnit.SECONDS);
            String intern = m2443("ㇷ\ud846ىﾐ㇕\ud843ٱﾖ㇙\ud84cِﾋ㇟\ud84eٶ").intern();
            s.b(intern, m2443("㇚\ud84d٦ﾞ㇂\ud84b٪ﾑ㆖\ud846٠ﾉㆌ").intern() + tTLocation);
            return tTLocation;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(Location location) {
        return (location.getLatitude() == 0.0d || location.getLongitude() == 0.0d) ? false : true;
    }

    private static void a(Context context, TTLocation tTLocation) {
        if (tTLocation != null && tTLocation.getLatitude() != 0.0d && tTLocation.getLongitude() != 0.0d) {
            com.bytedance.sdk.openadsdk.core.d a2 = com.bytedance.sdk.openadsdk.core.d.a(context);
            a2.a(m2443("㇚\ud843ٱﾖ㇂\ud857١ﾚ").intern(), (float) tTLocation.getLatitude());
            a2.a(m2443("㇚\ud84d٫ﾘ㇟\ud856ٰﾛ㇓").intern(), (float) tTLocation.getLongitude());
            a2.a(m2443("㇚\ud840ٶﾋ㇟\ud84f٠").intern(), System.currentTimeMillis());
        }
    }
}
