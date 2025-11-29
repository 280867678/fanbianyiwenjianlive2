package com.efs.sdk.launch;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.efs.sdk.base.Constants;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.integrationtesting.IntegrationTestingUtil;
import com.efs.sdk.base.protocol.record.EfsJSONLog;
import com.umeng.umcrash.UMCrash;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.efs.sdk.launch.b */
/* loaded from: classes.dex */
public final class C4147b {

    /* renamed from: a */
    private static long f15336a;

    /* renamed from: b */
    private static long f15337b;

    /* renamed from: c */
    private static long f15338c;

    /* renamed from: d */
    private static long f15339d;

    /* renamed from: e */
    private static long f15340e;

    /* renamed from: f */
    private static boolean f15341f;

    /* renamed from: g */
    private static boolean f15342g;

    /* renamed from: h */
    private static boolean f15343h;

    /* renamed from: i */
    private static long f15344i;

    /* renamed from: j */
    private static long f15345j;

    /* renamed from: k */
    private static int f15346k;

    /* renamed from: l */
    private static List<EfsJSONLog> f15347l = new ArrayList();

    /* renamed from: m */
    private static Map<String, Long[]> f15348m = new HashMap();

    /* renamed from: a */
    public static void m12503a(Activity activity, String str, boolean z) {
        long currentTimeMillis;
        Context applicationContext;
        String name;
        int i;
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        long j9;
        if (TextUtils.equals(str, LaunchManager.PAGE_ON_CREATE)) {
            if (!z) {
                return;
            }
            if (LaunchManager.isDebug) {
                Log.i("LaunchTrace", "onCreate");
            }
            f15339d = System.currentTimeMillis();
        } else if (TextUtils.equals(str, LaunchManager.PAGE_ON_RE_START)) {
            if (!z || f15346k != 0) {
                return;
            }
            if (LaunchManager.isDebug) {
                Log.i("LaunchTrace", "onRestart");
            }
            f15340e = System.currentTimeMillis();
            f15342g = true;
        } else if (TextUtils.equals(str, LaunchManager.PAGE_ON_START)) {
            if (!z) {
                return;
            }
            if (LaunchManager.isDebug) {
                Log.i("LaunchTrace", "onStart");
            }
            f15346k++;
            f15343h = true;
        } else if (!TextUtils.equals(str, LaunchManager.PAGE_ON_RESUME)) {
            if (!TextUtils.equals(str, LaunchManager.PAGE_ON_STOP) || !z) {
                return;
            }
            if (LaunchManager.isDebug) {
                Log.i("LaunchTrace", "onStop");
            }
            f15346k--;
        } else if (z) {
        } else {
            if (LaunchManager.isDebug) {
                Log.i("LaunchTrace", "onResume");
            }
            if (f15341f) {
                f15341f = false;
                long currentTimeMillis2 = System.currentTimeMillis();
                long j10 = currentTimeMillis2 - f15338c;
                if (LaunchManager.isDebug) {
                    Log.i("LaunchTrace", "loadTime is ".concat(String.valueOf(j10)));
                }
                long j11 = currentTimeMillis2 - f15336a;
                if (LaunchManager.isDebug) {
                    Log.i("LaunchTrace", "======>>>>>> coldTime is ".concat(String.valueOf(j11)));
                }
                int i2 = !C4148c.m12492d(activity.getApplicationContext()) ? 1 : 0;
                if (LaunchManager.isDebug) {
                    Log.i("LaunchTrace", "type is ".concat(String.valueOf(i2)));
                }
                m12502a(activity.getApplicationContext(), i2, activity.getClass().getName(), j11, f15336a, f15337b, f15344i, f15338c, f15345j, currentTimeMillis2, j10, 0L, 0L, f15348m);
            } else if (f15346k == 1) {
                if (f15342g) {
                    f15342g = false;
                    j9 = System.currentTimeMillis() - f15340e;
                    if (LaunchManager.isDebug) {
                        Log.i("LaunchTrace", "======>>>>>> hotTime is ".concat(String.valueOf(j9)));
                    }
                    applicationContext = activity.getApplicationContext();
                    name = activity.getClass().getName();
                    i = 2;
                    j = 0;
                    j2 = 0;
                    j3 = 0;
                    j4 = 0;
                    j5 = 0;
                    j6 = 0;
                    j7 = 0;
                    j8 = 0;
                    currentTimeMillis = 0;
                } else if (f15343h) {
                    currentTimeMillis = System.currentTimeMillis() - f15339d;
                    if (LaunchManager.isDebug) {
                        Log.i("LaunchTrace", "======>>>>>> warmTime is ".concat(String.valueOf(currentTimeMillis)));
                    }
                    applicationContext = activity.getApplicationContext();
                    name = activity.getClass().getName();
                    i = 3;
                    j = 0;
                    j2 = 0;
                    j3 = 0;
                    j4 = 0;
                    j5 = 0;
                    j6 = 0;
                    j7 = 0;
                    j8 = 0;
                    j9 = 0;
                }
                m12502a(applicationContext, i, name, j, j2, j3, j4, j5, j6, j7, j8, j9, currentTimeMillis, f15348m);
            }
            f15343h = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:166:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:168:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m12502a(Context context, int i, String str, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, Map<String, Long[]> map) {
        String str2;
        String str3;
        int i2;
        List<EfsJSONLog> list;
        StringBuilder sb;
        String generateString;
        Long valueOf;
        if (LaunchManager.isInit()) {
            LaunchConfigManager launchConfigManager = LaunchManager.getLaunchConfigManager();
            if ((launchConfigManager == null || !launchConfigManager.enableTracer()) && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                if (!LaunchManager.isDebug) {
                    return;
                }
                Log.i("LaunchTrace", "launch --->>> config no init or enable is false");
                return;
            }
            EfsJSONLog efsJSONLog = new EfsJSONLog(Constants.LOG_TYPE_STARTPERF);
            efsJSONLog.put("w_type", Integer.valueOf(i));
            efsJSONLog.put("w_url", str);
            efsJSONLog.put("l_version", "0.0.3.umeng");
            if (i == 0 || i == 1) {
                efsJSONLog.put("wl_avgv", Long.valueOf(j));
                efsJSONLog.put("wd_init", Long.valueOf(j2));
                efsJSONLog.put("wd_inittm", Long.valueOf(j3));
                efsJSONLog.put("wl_init", Long.valueOf(j4));
                efsJSONLog.put("wd_build", Long.valueOf(j3));
                efsJSONLog.put("wd_buildtm", Long.valueOf(j5));
                efsJSONLog.put("wl_build", Long.valueOf(j6));
                efsJSONLog.put("wd_page", Long.valueOf(j5));
                efsJSONLog.put("wd_pagetm", Long.valueOf(j7));
                efsJSONLog.put("wl_page", Long.valueOf(j8));
                if (map != null && !map.isEmpty()) {
                    JSONObject jSONObject = new JSONObject();
                    for (Map.Entry<String, Long[]> entry : map.entrySet()) {
                        String key = entry.getKey();
                        Long[] value = entry.getValue();
                        if (key != null && value != null) {
                            try {
                                JSONArray jSONArray = new JSONArray();
                                jSONArray.put(value[0]);
                                jSONArray.put(value[1]);
                                jSONObject.put(key, jSONArray);
                            } catch (Throwable unused) {
                            }
                        }
                    }
                    efsJSONLog.put("userExtra", jSONObject);
                }
            } else {
                if (i == 2) {
                    valueOf = Long.valueOf(j9);
                } else if (i == 3) {
                    valueOf = Long.valueOf(j10);
                }
                efsJSONLog.put("wl_avgv", valueOf);
            }
            String m12496a = C4148c.m12496a(context);
            if (LaunchManager.isDebug) {
                Log.i("LaunchTrace", "umid is ".concat(String.valueOf(m12496a)));
            }
            if (m12496a != null && !TextUtils.isEmpty(m12496a)) {
                if (LaunchManager.isDebug) {
                    Log.i("LaunchTrace", "send current launch report --->>> " + efsJSONLog.generateString());
                }
                EfsReporter reporter = LaunchManager.getReporter();
                if (reporter == null) {
                    return;
                }
                reporter.send(efsJSONLog);
                return;
            }
            List<EfsJSONLog> list2 = f15347l;
            if (list2 == null || list2.size() >= 3) {
                if (!LaunchManager.isDebug) {
                    return;
                }
                Log.i("LaunchTrace", "cache launch size over!");
                return;
            }
            f15347l.add(efsJSONLog);
            if (!LaunchManager.isDebug) {
                return;
            }
            sb = new StringBuilder("cache launch report --->>> ");
            generateString = efsJSONLog.generateString();
        } else if (i == 0) {
            if (LaunchManager.isDebug) {
                Log.i("LaunchTrace", "no init, local cache cold launch, type is 0 !");
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("w_type", i);
                jSONObject2.put("w_url", str);
                jSONObject2.put("l_version", "0.0.3.umeng");
                jSONObject2.put("wl_avgv", j);
                jSONObject2.put("wd_init", j2);
                jSONObject2.put("wd_inittm", j3);
                jSONObject2.put("wl_init", j4);
                jSONObject2.put("wd_build", j3);
                jSONObject2.put("wd_buildtm", j5);
                jSONObject2.put("wl_build", j6);
                jSONObject2.put("wd_page", j5);
                jSONObject2.put("wd_pagetm", j7);
                jSONObject2.put("wl_page", j8);
                if (map != null && !map.isEmpty()) {
                    JSONObject jSONObject3 = new JSONObject();
                    for (Map.Entry<String, Long[]> entry2 : map.entrySet()) {
                        String key2 = entry2.getKey();
                        Long[] value2 = entry2.getValue();
                        if (key2 != null && value2 != null) {
                            try {
                                JSONArray jSONArray2 = new JSONArray();
                                jSONArray2.put(value2[0]);
                                jSONArray2.put(value2[1]);
                                jSONObject3.put(key2, jSONArray2);
                            } catch (Throwable unused2) {
                            }
                        }
                    }
                    jSONObject2.put("userExtra", jSONObject3);
                }
                C4148c.m12495a(context, jSONObject2.toString());
                if (!LaunchManager.isDebug) {
                    return;
                }
                Log.i("LaunchTrace", "no init, cache first launch, content is " + jSONObject2.toString());
                return;
            } catch (Throwable th) {
                th.printStackTrace();
                return;
            }
        } else {
            if (LaunchManager.isDebug) {
                str2 = "wd_pagetm";
                str3 = "wd_page";
                Log.i("LaunchTrace", "no init, cache launch, type is ".concat(String.valueOf(i)));
            } else {
                str2 = "wd_pagetm";
                str3 = "wd_page";
            }
            EfsJSONLog efsJSONLog2 = new EfsJSONLog(Constants.LOG_TYPE_STARTPERF);
            efsJSONLog2.put("w_type", Integer.valueOf(i));
            efsJSONLog2.put("w_url", str);
            efsJSONLog2.put("l_version", "0.0.3.umeng");
            if (i == 1) {
                efsJSONLog2.put("wl_avgv", Long.valueOf(j));
                efsJSONLog2.put("wd_init", Long.valueOf(j2));
                efsJSONLog2.put("wd_inittm", Long.valueOf(j3));
                efsJSONLog2.put("wl_init", Long.valueOf(j4));
                efsJSONLog2.put("wd_build", Long.valueOf(j3));
                efsJSONLog2.put("wd_buildtm", Long.valueOf(j5));
                efsJSONLog2.put("wl_build", Long.valueOf(j6));
                efsJSONLog2.put(str3, Long.valueOf(j5));
                efsJSONLog2.put(str2, Long.valueOf(j7));
                efsJSONLog2.put("wl_page", Long.valueOf(j8));
                if (map != null && !map.isEmpty()) {
                    JSONObject jSONObject4 = new JSONObject();
                    for (Map.Entry<String, Long[]> entry3 : map.entrySet()) {
                        String key3 = entry3.getKey();
                        Long[] value3 = entry3.getValue();
                        if (key3 != null && value3 != null) {
                            try {
                                JSONArray jSONArray3 = new JSONArray();
                                try {
                                    jSONArray3.put(value3[0]);
                                    try {
                                        jSONArray3.put(value3[1]);
                                        jSONObject4.put(key3, jSONArray3);
                                    } catch (Throwable unused3) {
                                    }
                                } catch (Throwable unused4) {
                                }
                            } catch (Throwable unused5) {
                            }
                        }
                    }
                    efsJSONLog2.put("userExtra", jSONObject4);
                }
            } else if (i == 2) {
                efsJSONLog2.put("wl_avgv", Long.valueOf(j9));
            } else {
                i2 = 3;
                if (i == 3) {
                    efsJSONLog2.put("wl_avgv", Long.valueOf(j10));
                }
                list = f15347l;
                if (list != null || list.size() >= i2) {
                    if (LaunchManager.isDebug) {
                        return;
                    }
                    Log.i("LaunchTrace", "cache launch size over!");
                    return;
                }
                f15347l.add(efsJSONLog2);
                if (!LaunchManager.isDebug) {
                    return;
                }
                sb = new StringBuilder("cache launch report --->>> ");
                generateString = efsJSONLog2.generateString();
            }
            i2 = 3;
            list = f15347l;
            if (list != null) {
            }
            if (LaunchManager.isDebug) {
            }
        }
        sb.append(generateString);
        Log.i("LaunchTrace", sb.toString());
    }

    /* renamed from: a */
    public static void m12501a(Context context, String str) {
        if (LaunchManager.isDebug) {
            Log.i("LaunchTrace", "begin sendLaunchCache");
        }
        if (str == null || TextUtils.isEmpty(str)) {
            str = C4148c.m12496a(context);
        }
        if (str == null || TextUtils.isEmpty(str)) {
            return;
        }
        HashMap hashMap = new HashMap(1);
        hashMap.put(UMCrash.KEY_HEADER_UMID, str);
        if (LaunchManager.getReporter() != null) {
            LaunchManager.getReporter().addPublicParams(hashMap);
        }
        String m12494b = C4148c.m12494b(context);
        if (m12494b != null && !TextUtils.isEmpty(m12494b)) {
            try {
                JSONObject jSONObject = new JSONObject(m12494b);
                jSONObject.put(UMCrash.KEY_HEADER_UMID, str);
                if (m12498a(jSONObject)) {
                    C4148c.m12493c(context);
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        List<EfsJSONLog> list = f15347l;
        if (list == null || list.size() <= 0) {
            return;
        }
        for (EfsJSONLog efsJSONLog : f15347l) {
            if (efsJSONLog != null) {
                if (LaunchManager.isDebug) {
                    Log.i("LaunchTrace", "send cache launch report --->>> " + efsJSONLog.generateString());
                }
                EfsReporter reporter = LaunchManager.getReporter();
                if (reporter != null) {
                    reporter.send(efsJSONLog);
                }
            }
        }
        f15347l.clear();
        f15347l = null;
    }

    /* renamed from: a */
    public static void m12500a(String str, long j) {
        Map<String, Long[]> map = f15348m;
        if (map == null || map.containsKey(str) || f15348m.size() >= 10) {
            if (!LaunchManager.isDebug) {
                return;
            }
            Log.e("LaunchTrace", "--->>> method name already exists or over quantity !");
            return;
        }
        Long[] lArr = new Long[2];
        lArr[0] = Long.valueOf(j);
        f15348m.put(str, lArr);
    }

    /* renamed from: a */
    public static void m12499a(String str, boolean z) {
        if (!TextUtils.equals(str, LaunchManager.APP_CONSTRUCT)) {
            if (!TextUtils.equals(str, LaunchManager.APP_ATTACH_BASE_CONTEXT)) {
                if (!TextUtils.equals(str, LaunchManager.APP_ON_CREATE) || z) {
                    return;
                }
                long currentTimeMillis = System.currentTimeMillis();
                f15338c = currentTimeMillis;
                f15345j = currentTimeMillis - f15337b;
                if (!LaunchManager.isDebug) {
                    return;
                }
                Log.i("LaunchTrace", "buildTime is " + f15345j);
            } else if (z) {
                f15336a = System.currentTimeMillis();
                f15341f = true;
            } else {
                long currentTimeMillis2 = System.currentTimeMillis();
                f15337b = currentTimeMillis2;
                f15344i = currentTimeMillis2 - f15336a;
                if (!LaunchManager.isDebug) {
                    return;
                }
                Log.i("LaunchTrace", "initTime is " + f15344i);
            }
        }
    }

    /* renamed from: a */
    private static boolean m12498a(JSONObject jSONObject) {
        try {
            EfsJSONLog efsJSONLog = new EfsJSONLog(Constants.LOG_TYPE_STARTPERF);
            efsJSONLog.put("w_type", jSONObject.opt("w_type"));
            efsJSONLog.put("w_url", jSONObject.opt("w_url"));
            efsJSONLog.put("l_version", jSONObject.opt("l_version"));
            efsJSONLog.put("wl_avgv", jSONObject.opt("wl_avgv"));
            efsJSONLog.put("wd_init", jSONObject.opt("wd_init"));
            efsJSONLog.put("wd_inittm", jSONObject.opt("wd_inittm"));
            efsJSONLog.put("wl_init", jSONObject.opt("wl_init"));
            efsJSONLog.put("wd_build", jSONObject.opt("wd_build"));
            efsJSONLog.put("wd_buildtm", jSONObject.opt("wd_buildtm"));
            efsJSONLog.put("wl_build", jSONObject.opt("wl_build"));
            efsJSONLog.put("wd_page", jSONObject.opt("wd_page"));
            efsJSONLog.put("wd_pagetm", jSONObject.opt("wd_pagetm"));
            efsJSONLog.put("wl_page", jSONObject.opt("wl_page"));
            efsJSONLog.put("userExtra", jSONObject.opt("userExtra"));
            if (LaunchManager.isDebug) {
                Log.i("LaunchTrace", "send cache cold launch report --->>> " + efsJSONLog.generateString());
            }
            EfsReporter reporter = LaunchManager.getReporter();
            if (reporter == null) {
                return false;
            }
            reporter.send(efsJSONLog);
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    /* renamed from: b */
    public static void m12497b(String str, long j) {
        Map<String, Long[]> map = f15348m;
        if (map == null || !map.containsKey(str)) {
            if (!LaunchManager.isDebug) {
                return;
            }
            Log.e("LaunchTrace", "--->>> method name non-existent or over quantity !");
            return;
        }
        Long[] lArr = f15348m.get(str);
        lArr[1] = Long.valueOf(j);
        f15348m.put(str, lArr);
    }
}
