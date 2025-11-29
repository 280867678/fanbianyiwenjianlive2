package cn.jpush.android.helper;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import cn.jpush.android.api.NotificationMessage;
import cn.jpush.android.cache.C1352a;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.p141ad.C1320a;
import cn.jpush.android.p141ad.C1322b;
import cn.jpush.android.p144d.C1356d;
import cn.jpush.android.p159s.C1438g;
import cn.jpush.android.service.JPushMessageReceiver;
import io.agora.rtc.internal.RtcEngineEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: cn.jpush.android.helper.i */
/* loaded from: classes.dex */
public class C1384i {

    /* renamed from: d */
    private static Map<String, Map<String, Integer[]>> f6807d;

    /* renamed from: g */
    private static long f6810g;

    /* renamed from: h */
    private static int f6811h;

    /* renamed from: c */
    private static Map<String, Integer> f6806c = new HashMap();

    /* renamed from: a */
    private static List<String> f6804a = new ArrayList();

    /* renamed from: b */
    private static List<String> f6805b = new ArrayList();

    /* renamed from: f */
    private static List<String> f6809f = new ArrayList();

    /* renamed from: e */
    private static Map<String, Integer> f6808e = new HashMap();

    /* renamed from: i */
    private static String f6812i = "";

    /* renamed from: j */
    private static String f6813j = "";

    /* renamed from: k */
    private static String f6814k = "";

    static {
        f6806c.put("xiaomi", 1);
        f6806c.put("lge", 1);
        f6804a.add("Smartisan");
        f6804a.add("Lenovo");
        f6805b.add("MI 5C");
        f6809f.add("nubia");
        f6808e.put("galaxy nexus", 1);
        m18339a();
    }

    /* renamed from: a */
    public static int m18337a(Context context) {
        if (context == null || context.getResources().getIdentifier("push_notification_banner_layout", "id", context.getPackageName()) <= 0) {
            return 0;
        }
        for (int i = 1; i < 100; i++) {
            Resources resources = context.getResources();
            if (resources.getIdentifier("layout_version_" + i, "id", context.getPackageName()) > 0) {
                return i;
            }
        }
        return 0;
    }

    /* renamed from: a */
    public static int m18336a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0033 A[Catch: Throwable -> 0x010d, TRY_ENTER, TryCatch #1 {Throwable -> 0x010d, blocks: (B:6:0x0007, B:14:0x0033, B:16:0x0037, B:18:0x003b, B:22:0x005b, B:24:0x006b, B:25:0x0073, B:27:0x0079, B:29:0x007f, B:31:0x0089, B:33:0x00a9, B:37:0x00c6, B:38:0x00ce, B:40:0x00d4, B:42:0x00fc), top: B:49:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0037 A[Catch: Throwable -> 0x010d, TryCatch #1 {Throwable -> 0x010d, blocks: (B:6:0x0007, B:14:0x0033, B:16:0x0037, B:18:0x003b, B:22:0x005b, B:24:0x006b, B:25:0x0073, B:27:0x0079, B:29:0x007f, B:31:0x0089, B:33:0x00a9, B:37:0x00c6, B:38:0x00ce, B:40:0x00d4, B:42:0x00fc), top: B:49:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006b A[Catch: Throwable -> 0x010d, TryCatch #1 {Throwable -> 0x010d, blocks: (B:6:0x0007, B:14:0x0033, B:16:0x0037, B:18:0x003b, B:22:0x005b, B:24:0x006b, B:25:0x0073, B:27:0x0079, B:29:0x007f, B:31:0x0089, B:33:0x00a9, B:37:0x00c6, B:38:0x00ce, B:40:0x00d4, B:42:0x00fc), top: B:49:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0079 A[Catch: Throwable -> 0x010d, TryCatch #1 {Throwable -> 0x010d, blocks: (B:6:0x0007, B:14:0x0033, B:16:0x0037, B:18:0x003b, B:22:0x005b, B:24:0x006b, B:25:0x0073, B:27:0x0079, B:29:0x007f, B:31:0x0089, B:33:0x00a9, B:37:0x00c6, B:38:0x00ce, B:40:0x00d4, B:42:0x00fc), top: B:49:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00fc A[Catch: Throwable -> 0x010d, TRY_LEAVE, TryCatch #1 {Throwable -> 0x010d, blocks: (B:6:0x0007, B:14:0x0033, B:16:0x0037, B:18:0x003b, B:22:0x005b, B:24:0x006b, B:25:0x0073, B:27:0x0079, B:29:0x007f, B:31:0x0089, B:33:0x00a9, B:37:0x00c6, B:38:0x00ce, B:40:0x00d4, B:42:0x00fc), top: B:49:0x0007 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m18335a(android.content.Context r12, int r13, long r14) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.helper.C1384i.m18335a(android.content.Context, int, long):int");
    }

    /* renamed from: a */
    public static int m18333a(Context context, String str, int i) {
        String b;
        if (context == null) {
            return 0;
        }
        try {
            b = C1438g.m18013b(context);
        } catch (Throwable th) {
            Logger.m18388w("SSPHelper", "[checkInAppAndSSPContent] error: " + th.getMessage());
        }
        if (TextUtils.isEmpty(b)) {
            Logger.m18398d("SSPHelper", "[checkInAppAndSSPContent] getLatestInAppInfo, info: " + b);
            return 0;
        }
        String[] split = b.split(",");
        String valueOf = String.valueOf(split[0]);
        long parseLong = Long.parseLong(split[1]);
        long currentTimeMillis = System.currentTimeMillis();
        Logger.m18398d("SSPHelper", "in-app md5-content: " + valueOf + "; md5-sspContent: " + str + ", currentTime: " + currentTimeMillis + ", inAppTime: " + parseLong);
        if (!TextUtils.isEmpty(valueOf) && C1322b.m18622a(currentTimeMillis, parseLong)) {
            Logger.m18398d("SSPHelper", "latest ssp and in-app show in same day");
            if (currentTimeMillis - parseLong <= i) {
                if (!valueOf.equals(str)) {
                    Logger.m18388w("SSPHelper", "not same content in-app message show recently(3min),ssp delay 3min to notify");
                    return 1;
                }
                Logger.m18388w("SSPHelper", "same content in-app display now by interval time, drop this ssp message");
                return 2;
            }
        }
        return 0;
    }

    /* renamed from: a */
    private static int m18332a(String str) {
        if (!Build.MANUFACTURER.toLowerCase().contains("meizu")) {
            return -2;
        }
        return (str.startsWith("Flyme 8") || str.startsWith("Flyme 7.1")) ? 0 : 1;
    }

    /* renamed from: a */
    public static Map<String, Integer[]> m18338a(int i) {
        try {
            String a = C1383h.m18349a();
            Logger.m18398d("SSPHelper", "get os version = " + a);
            if (!TextUtils.isEmpty(a)) {
                for (Map.Entry<String, Map<String, Integer[]>> entry : f6807d.entrySet()) {
                    String[] split = entry.getKey().split("@lv");
                    if (split.length == 2) {
                        String str = split[0];
                        if (a.startsWith(str)) {
                            Map<String, Map<String, Integer[]>> map = f6807d;
                            Map<String, Integer[]> map2 = map.get(str + "@lv" + i);
                            if (map2 != null) {
                                return map2;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            Logger.m18388w("SSPHelper", "getLocationMap failed:" + th);
        }
        Map<String, Map<String, Integer[]>> map3 = f6807d;
        return map3.get("default@lv" + i);
    }

    /* renamed from: a */
    public static void m18339a() {
        f6807d = new LinkedHashMap();
        HashMap hashMap = new HashMap();
        hashMap.put("100", new Integer[]{10, 12, 0, 0});
        hashMap.put("101", new Integer[]{0, 1, 0, 1});
        hashMap.put("102", new Integer[]{4, 0, 0, 0});
        hashMap.put("104", new Integer[]{0, 10, 0, 0});
        hashMap.put("105", new Integer[]{0, 2, 0, 0});
        hashMap.put("107", new Integer[]{1});
        hashMap.put("103", new Integer[]{8, 0, 0, 0});
        hashMap.put("106", new Integer[]{0, 8, 8, 0});
        hashMap.put("116", new Integer[]{0, 0, 12, 0});
        hashMap.put("108", new Integer[]{8});
        f6807d.put("EmotionUI_10.0@lv1", hashMap);
        hashMap.put("104", new Integer[]{0, 5, 0, 0});
        f6807d.put("EmotionUI_10.0@lv0", hashMap);
        HashMap hashMap2 = new HashMap();
        hashMap2.put("101", new Integer[]{0, 1, 0, 1});
        hashMap2.put("100", new Integer[]{15, 2, 15, 4});
        hashMap2.put("112", new Integer[]{0, 8, 0, 0});
        hashMap2.put("116", new Integer[]{0, 8, 0, 0});
        hashMap2.put("106", new Integer[]{6, 0, 0, 6});
        hashMap2.put("102", new Integer[]{5, 0, 0, 0});
        hashMap2.put("107", new Integer[]{1});
        hashMap2.put("103", new Integer[]{6, 0, 0, 0});
        hashMap2.put("108", new Integer[]{8});
        f6807d.put("EmotionUI_10.0@lv2", hashMap2);
        HashMap hashMap3 = new HashMap();
        hashMap3.put("100", new Integer[]{10, 12, 7, 0});
        hashMap3.put("101", new Integer[]{0, 1, 0, 1});
        hashMap3.put("102", new Integer[]{4, 0, 0, 0});
        hashMap3.put("104", new Integer[]{0, 10, 0, 0});
        hashMap3.put("105", new Integer[]{0, 2, 0, 0});
        hashMap3.put("107", new Integer[]{1});
        hashMap3.put("103", new Integer[]{8, 0, 0, 0});
        hashMap3.put("106", new Integer[]{7, 7, 0, 0});
        hashMap3.put("116", new Integer[]{0, 0, 6, 0});
        hashMap3.put("108", new Integer[]{8});
        f6807d.put("EmotionUI_10.1@lv1", hashMap3);
        hashMap3.put("104", new Integer[]{0, 5, 0, 0});
        f6807d.put("EmotionUI_10.1@lv0", hashMap3);
        HashMap hashMap4 = new HashMap();
        hashMap4.put("101", new Integer[]{0, 2, 2, 0});
        hashMap4.put("100", new Integer[]{16, 2, 16, 2});
        hashMap4.put("112", new Integer[]{0, 8, 0, 0});
        hashMap4.put("116", new Integer[]{0, 8, 0, 0});
        hashMap4.put("106", new Integer[]{8, 0, 0, 8});
        hashMap4.put("102", new Integer[]{3, 0, 0, 0});
        hashMap4.put("107", new Integer[]{1});
        hashMap4.put("108", new Integer[]{8});
        hashMap4.put("103", new Integer[]{8, 0, 0, 0});
        f6807d.put("EmotionUI_10.1@lv2", hashMap4);
        HashMap hashMap5 = new HashMap();
        hashMap5.put("100", new Integer[]{7, 2, 4, 6});
        hashMap5.put("101", new Integer[]{0, 1, 0, 1});
        hashMap5.put("102", new Integer[]{4, 0, 0, 0});
        hashMap5.put("104", new Integer[]{0, 0, 0, 0});
        hashMap5.put("105", new Integer[]{0, 2, 0, 0});
        hashMap5.put("107", new Integer[]{1});
        hashMap5.put("103", new Integer[]{8, 0, 0, 0});
        hashMap5.put("106", new Integer[]{8, 0, 0, 8});
        hashMap5.put("116", new Integer[]{0, 6, 6, 0});
        hashMap5.put("117", new Integer[]{0});
        f6807d.put("EmotionUI_9.1.1@lv1", hashMap5);
        f6807d.put("EmotionUI_9.1.1@lv0", hashMap5);
        HashMap hashMap6 = new HashMap();
        hashMap6.put("101", new Integer[]{0, 2, 2, 0});
        hashMap6.put("100", new Integer[]{12, 0, 12, 2});
        hashMap6.put("112", new Integer[]{0, 8, 0, 0});
        hashMap6.put("116", new Integer[]{0, 8, 0, 0});
        hashMap6.put("106", new Integer[]{8, 0, 0, 8});
        hashMap6.put("102", new Integer[]{3, 0, 0, 0});
        hashMap6.put("107", new Integer[]{1});
        hashMap6.put("103", new Integer[]{4, 0, 0, 0});
        hashMap6.put("117", new Integer[]{0});
        f6807d.put("EmotionUI_9.1.1@lv2", hashMap6);
        HashMap hashMap7 = new HashMap();
        hashMap7.put("100", new Integer[]{7, 2, 1, 6});
        hashMap7.put("101", new Integer[]{0, 1, 0, 1});
        hashMap7.put("102", new Integer[]{4, 0, 0, 0});
        hashMap7.put("104", new Integer[]{0, 0, 0, 0});
        hashMap7.put("105", new Integer[]{0, 0, 0, 0});
        hashMap7.put("107", new Integer[]{1});
        hashMap7.put("103", new Integer[]{8, 0, 0, 0});
        hashMap7.put("106", new Integer[]{4, 0, 4, 0});
        hashMap7.put("116", new Integer[]{0, 6, 8, 0});
        hashMap7.put("117", new Integer[]{0});
        f6807d.put("EmotionUI_9.0.0@lv1", hashMap7);
        f6807d.put("EmotionUI_9.0.0@lv0", hashMap7);
        HashMap hashMap8 = new HashMap();
        hashMap8.put("101", new Integer[]{0, 2, 2, 0});
        hashMap8.put("100", new Integer[]{12, 0, 12, 2});
        hashMap8.put("112", new Integer[]{0, 8, 0, 0});
        hashMap8.put("116", new Integer[]{0, 8, 0, 0});
        hashMap8.put("106", new Integer[]{8, 8, 0, 0});
        hashMap8.put("102", new Integer[]{3, 0, 0, 0});
        hashMap8.put("107", new Integer[]{1});
        hashMap8.put("103", new Integer[]{4, 0, 0, 0});
        hashMap8.put("117", new Integer[]{0});
        f6807d.put("EmotionUI_9.0.0@lv2", hashMap8);
        HashMap hashMap9 = new HashMap();
        hashMap9.put("100", new Integer[]{7, 7, 4, 0});
        hashMap9.put("101", new Integer[]{0, 1, 0, 1});
        hashMap9.put("102", new Integer[]{4, 0, 0, 0});
        hashMap9.put("104", new Integer[]{0, 10, 0, 0});
        hashMap9.put("105", new Integer[]{0, 2, 0, 0});
        hashMap9.put("107", new Integer[]{1});
        hashMap9.put("103", new Integer[]{8, 0, 0, 0});
        hashMap9.put("106", new Integer[]{8, 8, 0, 0});
        hashMap9.put("116", new Integer[]{0, 0, 6, 0});
        f6807d.put("EmotionUI_9@lv1", hashMap9);
        hashMap9.put("104", new Integer[]{0, 5, 0, 0});
        f6807d.put("EmotionUI_9@lv0", hashMap9);
        HashMap hashMap10 = new HashMap();
        hashMap10.put("101", new Integer[]{0, 2, 2, 0});
        hashMap10.put("100", new Integer[]{12, 0, 12, 2});
        hashMap10.put("112", new Integer[]{0, 8, 0, 0});
        hashMap10.put("116", new Integer[]{0, 8, 0, 0});
        hashMap10.put("106", new Integer[]{8, 0, 0, 8});
        hashMap10.put("102", new Integer[]{3, 0, 0, 0});
        hashMap10.put("107", new Integer[]{1});
        hashMap10.put("103", new Integer[]{4, 0, 0, 0});
        hashMap10.put("117", new Integer[]{0});
        f6807d.put("EmotionUI_9@lv2", hashMap10);
        HashMap hashMap11 = new HashMap();
        hashMap11.put("100", new Integer[]{12, 9, 0, 0});
        hashMap11.put("101", new Integer[]{0, 1, 0, 1});
        hashMap11.put("102", new Integer[]{0, 0, 0, 0});
        hashMap11.put("104", new Integer[]{0, 3, 0, 0});
        hashMap11.put("105", new Integer[]{0, 2, 0, 0});
        hashMap11.put("107", new Integer[]{1});
        hashMap11.put("103", new Integer[]{8, 0, 0, 0});
        hashMap11.put("106", new Integer[]{0, 4, 4, 0});
        hashMap11.put("116", new Integer[]{0, 0, 12, 0});
        hashMap11.put("108", new Integer[]{8});
        f6807d.put("EmotionUI_8@lv1", hashMap11);
        f6807d.put("EmotionUI_8@lv0", hashMap11);
        HashMap hashMap12 = new HashMap();
        hashMap12.put("101", new Integer[]{0, 2, 2, 0});
        hashMap12.put("100", new Integer[]{16, 0, 16, 2});
        hashMap12.put("112", new Integer[]{0, 8, 0, 0});
        hashMap12.put("116", new Integer[]{0, 8, 0, 0});
        hashMap12.put("106", new Integer[]{8, 8, 0, 8});
        hashMap12.put("102", new Integer[]{0, 0, 0, 0});
        hashMap12.put("107", new Integer[]{1});
        hashMap12.put("103", new Integer[]{4, 0, 0, 0});
        hashMap12.put("117", new Integer[]{0});
        f6807d.put("EmotionUI_8@lv2", hashMap12);
        HashMap hashMap13 = new HashMap();
        hashMap13.put("100", new Integer[]{12, 11, 2, 0});
        hashMap13.put("101", new Integer[]{0, 1, 0, 1});
        hashMap13.put("102", new Integer[]{0, 0, 0, 0});
        hashMap13.put("104", new Integer[]{0, 4, 0, 0});
        hashMap13.put("105", new Integer[]{0, 1, 0, 0});
        hashMap13.put("107", new Integer[]{1});
        hashMap13.put("103", new Integer[]{8, 0, 0, 0});
        hashMap13.put("106", new Integer[]{0, 4, 4, 0});
        hashMap13.put("116", new Integer[]{0, 0, 12, 0});
        hashMap13.put("108", new Integer[]{8});
        hashMap13.put("111", new Integer[]{8});
        f6807d.put("EmotionUI_5@lv1", hashMap13);
        f6807d.put("EmotionUI_6@lv1", hashMap13);
        f6807d.put("EmotionUI_7@lv1", hashMap13);
        f6807d.put("EmotionUI_5@lv0", hashMap13);
        f6807d.put("EmotionUI_6@lv0", hashMap13);
        f6807d.put("EmotionUI_7@lv0", hashMap13);
        HashMap hashMap14 = new HashMap();
        hashMap14.put("101", new Integer[]{0, 2, 2, 0});
        hashMap14.put("100", new Integer[]{16, 0, 16, 2});
        hashMap14.put("112", new Integer[]{0, 8, 0, 0});
        hashMap14.put("116", new Integer[]{0, 8, 0, 0});
        hashMap14.put("106", new Integer[]{8, 8, 0, 8});
        hashMap14.put("102", new Integer[]{0, 0, 0, 0});
        hashMap14.put("107", new Integer[]{1});
        hashMap14.put("103", new Integer[]{4, 0, 0, 0});
        hashMap14.put("117", new Integer[]{0});
        f6807d.put("EmotionUI_5@lv2", hashMap14);
        f6807d.put("EmotionUI_6@lv2", hashMap14);
        f6807d.put("EmotionUI_7@lv2", hashMap14);
        HashMap hashMap15 = new HashMap();
        hashMap15.put("100", new Integer[]{1, 0, 0, 0});
        hashMap15.put("102", new Integer[]{7, 11, 0, -1});
        hashMap15.put("103", new Integer[]{0, 11, 0, 0});
        hashMap15.put("105", new Integer[]{7, -1, 0, 0});
        hashMap15.put("107", new Integer[]{1});
        hashMap15.put("106", new Integer[]{3, 11, 9, 1});
        hashMap15.put("115", new Integer[]{10});
        hashMap15.put("116", new Integer[]{0, 12, 0, 0});
        f6807d.put("MIUI_V9@lv1", hashMap15);
        f6807d.put("MIUI_V9@lv0", hashMap15);
        HashMap hashMap16 = new HashMap();
        hashMap16.put("101", new Integer[]{0, 0, 0, 0});
        hashMap16.put("102", new Integer[]{14, 8, 0, 0});
        hashMap16.put("100", new Integer[]{14, 5, 0, 4});
        hashMap16.put("105", new Integer[]{14, 0, 0, 0});
        hashMap16.put("107", new Integer[]{1});
        hashMap16.put("106", new Integer[]{2, 4, 2, 0});
        f6807d.put("MIUI_V9@lv2", hashMap16);
        HashMap hashMap17 = new HashMap();
        hashMap17.put("100", new Integer[]{-1, 0, 0, 0});
        hashMap17.put("102", new Integer[]{-1, 3, 0, 0});
        hashMap17.put("103", new Integer[]{0, 5, 0, 0});
        hashMap17.put("105", new Integer[]{-1, 2, 0, 0});
        hashMap17.put("107", new Integer[]{1});
        hashMap17.put("106", new Integer[]{5, 10, 14, 9});
        hashMap17.put("116", new Integer[]{0, 9, 0, 0});
        f6807d.put("MIUI_V10@lv1", hashMap17);
        f6807d.put("MIUI_V10@lv0", hashMap17);
        HashMap hashMap18 = new HashMap();
        hashMap18.put("101", new Integer[]{0, 0, 0, 0});
        hashMap18.put("102", new Integer[]{0, 8, 0, 0});
        hashMap18.put("100", new Integer[]{0, 5, 0, 0});
        hashMap18.put("105", new Integer[]{0, 0, 0, 0});
        hashMap18.put("107", new Integer[]{1});
        hashMap18.put("106", new Integer[]{4, 14, 14, 4});
        hashMap18.put("117", new Integer[]{0});
        f6807d.put("MIUI_V10@lv2", hashMap18);
        HashMap hashMap19 = new HashMap();
        hashMap19.put("100", new Integer[]{0, 0, 0, 0});
        hashMap19.put("102", new Integer[]{0, 3, 0, 0});
        hashMap19.put("103", new Integer[]{0, 5, 0, 0});
        hashMap19.put("105", new Integer[]{0, 2, 0, 0});
        hashMap19.put("107", new Integer[]{1});
        hashMap19.put("106", new Integer[]{2, 6, 10, 6});
        hashMap19.put("116", new Integer[]{0, 8, 0, 0});
        f6807d.put("MIUI_V11@lv1", hashMap19);
        f6807d.put("MIUI_V11@lv0", hashMap19);
        HashMap hashMap20 = new HashMap();
        hashMap20.put("101", new Integer[]{0, 0, 0, 0});
        hashMap20.put("102", new Integer[]{0, 8, 0, 0});
        hashMap20.put("100", new Integer[]{0, 5, 0, 4});
        hashMap20.put("105", new Integer[]{0, 0, 0, 0});
        hashMap20.put("107", new Integer[]{1});
        hashMap20.put("106", new Integer[]{0, 10, 12, 2});
        f6807d.put("MIUI_V11@lv2", hashMap20);
        HashMap hashMap21 = new HashMap();
        hashMap21.put("101", new Integer[]{0, 0, 0, 0});
        hashMap21.put("102", new Integer[]{0, 3, 0, 0});
        hashMap21.put("100", new Integer[]{0, 0, 14, 0});
        hashMap21.put("105", new Integer[]{2, 0, 0, 0});
        hashMap21.put("107", new Integer[]{2});
        hashMap21.put("106", new Integer[]{12, 0, 12, 24});
        hashMap21.put("111", new Integer[]{8});
        f6807d.put("MIUI_V12@lv2", hashMap21);
        HashMap hashMap22 = new HashMap();
        hashMap22.put("100", new Integer[]{10, 12, 0, 0});
        hashMap22.put("101", new Integer[]{0, 0, 0, 0});
        hashMap22.put("102", new Integer[]{0, 0, 0, 0});
        hashMap22.put("104", new Integer[]{0, 7, 0, 0});
        hashMap22.put("105", new Integer[]{0, 0, 0, 0});
        hashMap22.put("107", new Integer[]{1});
        hashMap22.put("103", new Integer[]{8, 0, 0, 0});
        hashMap22.put("106", new Integer[]{4, 8, 4, 0});
        hashMap22.put("116", new Integer[]{0, 0, 10, 0});
        hashMap22.put("108", new Integer[]{8});
        hashMap22.put("111", new Integer[]{8});
        f6807d.put("OPPO_V6@lv1", hashMap22);
        f6807d.put("OPPO_V6@lv0", hashMap22);
        HashMap hashMap23 = new HashMap();
        hashMap23.put("101", new Integer[]{0, 2, 0, 0});
        hashMap23.put("100", new Integer[]{14, 2, 14, 4});
        hashMap23.put("112", new Integer[]{0, 10, 0, 0});
        hashMap23.put("116", new Integer[]{0, 10, 0, 0});
        hashMap23.put("106", new Integer[]{10, 10, 2, 2});
        hashMap23.put("102", new Integer[]{2, 0, 0, 0});
        hashMap23.put("105", new Integer[]{0, 0, 0, 5});
        hashMap23.put("107", new Integer[]{1});
        hashMap23.put("108", new Integer[]{8});
        hashMap23.put("111", new Integer[]{8});
        f6807d.put("OPPO_V6@lv2", hashMap23);
        HashMap hashMap24 = new HashMap();
        hashMap24.put("100", new Integer[]{10, 12, 0, 0});
        hashMap24.put("101", new Integer[]{0, 2, 0, 2});
        hashMap24.put("102", new Integer[]{0, 0, 0, 0});
        hashMap24.put("104", new Integer[]{0, 7, 0, 0});
        hashMap24.put("105", new Integer[]{0, 0, 0, 0});
        hashMap24.put("107", new Integer[]{1});
        hashMap24.put("103", new Integer[]{8, 0, 0, 0});
        hashMap24.put("106", new Integer[]{5, 10, 5, 0});
        hashMap24.put("116", new Integer[]{0, 0, 10, 0});
        f6807d.put("OPPO_V7@lv1", hashMap24);
        f6807d.put("OPPO_V7@lv0", hashMap24);
        HashMap hashMap25 = new HashMap();
        hashMap25.put("101", new Integer[]{4, 4, 0, 0});
        hashMap25.put("100", new Integer[]{15, 2, 15, 4});
        hashMap25.put("112", new Integer[]{0, 8, 0, 0});
        hashMap25.put("116", new Integer[]{0, 8, 0, 0});
        hashMap25.put("106", new Integer[]{12, 6, 2, 8});
        hashMap25.put("102", new Integer[]{4, 0, 0, 0});
        hashMap25.put("107", new Integer[]{1});
        hashMap25.put("103", new Integer[]{4, 0, 0, 0});
        f6807d.put("OPPO_V7@lv2", hashMap25);
        HashMap hashMap26 = new HashMap();
        hashMap26.put("101", new Integer[]{0, 0, 0, 0});
        hashMap26.put("100", new Integer[]{14, 2, 14, 4});
        hashMap26.put("112", new Integer[]{0, 8, 0, 0});
        hashMap26.put("116", new Integer[]{0, 8, 0, 0});
        hashMap26.put("106", new Integer[]{10, 10, 2, 2});
        hashMap26.put("102", new Integer[]{4, 0, 0, 0});
        hashMap26.put("107", new Integer[]{1});
        hashMap26.put("103", new Integer[]{4, 0, 0, 0});
        f6807d.put("OPPO_V5.1@lv2", hashMap26);
        HashMap hashMap27 = new HashMap();
        hashMap27.put("100", new Integer[]{5, 4, 0, 0});
        hashMap27.put("101", new Integer[]{0, 1, 0, 1});
        hashMap27.put("102", new Integer[]{0, 0, 0, 0});
        hashMap27.put("104", new Integer[]{0, 7, 0, 0});
        hashMap27.put("105", new Integer[]{0, 0, 0, 0});
        hashMap27.put("107", new Integer[]{1});
        hashMap27.put("103", new Integer[]{8, 0, 0, 0});
        hashMap27.put("106", new Integer[]{10, 12, 2, 0});
        hashMap27.put("116", new Integer[]{0, 6, 10, 0});
        f6807d.put("OPPO_V5@lv1", hashMap27);
        f6807d.put("OPPO_V5@lv0", hashMap27);
        HashMap hashMap28 = new HashMap();
        hashMap28.put("101", new Integer[]{0, 2, 0, 0});
        hashMap28.put("100", new Integer[]{10, 0, 10, 4});
        hashMap28.put("112", new Integer[]{0, 8, 0, 0});
        hashMap28.put("116", new Integer[]{0, 8, 0, 0});
        hashMap28.put("106", new Integer[]{12, 10, 2, 4});
        hashMap28.put("102", new Integer[]{4, 0, 0, 0});
        hashMap28.put("107", new Integer[]{1});
        hashMap28.put("103", new Integer[]{4, 0, 0, 0});
        f6807d.put("OPPO_V5@lv2", hashMap28);
        HashMap hashMap29 = new HashMap();
        hashMap29.put("100", new Integer[]{8, 3, 0, 0});
        hashMap29.put("112", new Integer[]{2, 0, 0, 0});
        hashMap29.put("101", new Integer[]{0, 0, 0, 0});
        hashMap29.put("102", new Integer[]{5, 0, 0, 0});
        hashMap29.put("104", new Integer[]{0, 0, 0, 0});
        hashMap29.put("105", new Integer[]{0, 0, 6, 0});
        hashMap29.put("107", new Integer[]{2});
        hashMap29.put("103", new Integer[]{0, 0, 0, 0});
        hashMap29.put("106", new Integer[]{6, 12, 6, 0});
        hashMap29.put("116", new Integer[]{0, 6, 12, 0});
        hashMap29.put("118", new Integer[]{8});
        f6807d.put("Funtouch OS_4.5@lv1", hashMap29);
        f6807d.put("Funtouch OS_4.5@lv0", hashMap29);
        HashMap hashMap30 = new HashMap();
        hashMap30.put("101", new Integer[]{0, 0, 0, 0});
        hashMap30.put("100", new Integer[]{13, 5, 13, 4});
        hashMap30.put("106", new Integer[]{12, 7, 2, 7});
        hashMap30.put("102", new Integer[]{5, 0, 0, 0});
        hashMap30.put("107", new Integer[]{2});
        f6807d.put("Funtouch OS_4.5@lv2", hashMap30);
        HashMap hashMap31 = new HashMap();
        hashMap31.put("100", new Integer[]{9, 3, 0, 0});
        hashMap31.put("112", new Integer[]{2, 0, 0, 0});
        hashMap31.put("101", new Integer[]{0, 0, 0, 0});
        hashMap31.put("102", new Integer[]{3, 0, 0, 0});
        hashMap31.put("104", new Integer[]{0, 0, 0, 0});
        hashMap31.put("105", new Integer[]{0, 0, 6, 0});
        hashMap31.put("107", new Integer[]{2});
        hashMap31.put("103", new Integer[]{8, 0, 0, 0});
        hashMap31.put("106", new Integer[]{6, 12, 6, 0});
        hashMap31.put("116", new Integer[]{0, 6, 12, 0});
        hashMap31.put("118", new Integer[]{8});
        f6807d.put("Funtouch OS_4@lv1", hashMap31);
        f6807d.put("Funtouch OS_4@lv0", hashMap31);
        HashMap hashMap32 = new HashMap();
        hashMap32.put("101", new Integer[]{0, 0, 0, 0});
        hashMap32.put("100", new Integer[]{13, 5, 13, 4});
        hashMap32.put("106", new Integer[]{12, 0, 2, 14});
        hashMap32.put("102", new Integer[]{5, 0, 0, 0});
        hashMap32.put("107", new Integer[]{2});
        f6807d.put("Funtouch OS_4@lv2", hashMap32);
        HashMap hashMap33 = new HashMap();
        hashMap33.put("100", new Integer[]{8, 5, 0, 0});
        hashMap33.put("112", new Integer[]{3, 0, 0, 0});
        hashMap33.put("101", new Integer[]{0, 0, 0, 0});
        hashMap33.put("102", new Integer[]{5, 0, 0, 0});
        hashMap33.put("104", new Integer[]{0, 5, 0, 0});
        hashMap33.put("105", new Integer[]{0, 0, 6, 4});
        hashMap33.put("107", new Integer[]{2});
        hashMap33.put("103", new Integer[]{8, 0, 0, 0});
        hashMap33.put("106", new Integer[]{5, 0, 7, 0});
        hashMap33.put("116", new Integer[]{0, 6, 12, 0});
        hashMap33.put("118", new Integer[]{8});
        f6807d.put("Funtouch OS_9@lv1", hashMap33);
        f6807d.put("Funtouch OS_9@lv0", hashMap33);
        HashMap hashMap34 = new HashMap();
        hashMap34.put("101", new Integer[]{0, 0, 0, 0});
        hashMap34.put("100", new Integer[]{13, 2, 13, 4});
        hashMap34.put("112", new Integer[]{0, 8, 0, 0});
        hashMap34.put("116", new Integer[]{0, 8, 0, 0});
        hashMap34.put("106", new Integer[]{12, 0, 2, 14});
        hashMap34.put("102", new Integer[]{5, 0, 0, 0});
        hashMap34.put("107", new Integer[]{2});
        f6807d.put("Funtouch OS_9@lv2", hashMap34);
        HashMap hashMap35 = new HashMap();
        hashMap35.put("100", new Integer[]{8, 5, 0, 0});
        hashMap35.put("112", new Integer[]{3, 0, 0, 0});
        hashMap35.put("101", new Integer[]{0, 0, 0, 0});
        hashMap35.put("102", new Integer[]{5, 0, 0, 0});
        hashMap35.put("104", new Integer[]{0, 5, 0, 0});
        hashMap35.put("105", new Integer[]{0, 0, 6, 4});
        hashMap35.put("107", new Integer[]{2});
        hashMap35.put("103", new Integer[]{8, 0, 0, 0});
        hashMap35.put("106", new Integer[]{10, 0, 8, 18});
        hashMap35.put("116", new Integer[]{0, 6, 12, 0});
        f6807d.put("Funtouch OS_10@lv1", hashMap35);
        f6807d.put("Funtouch OS_10@lv0", hashMap35);
        HashMap hashMap36 = new HashMap();
        hashMap36.put("101", new Integer[]{0, 0, 1, 0});
        hashMap36.put("100", new Integer[]{14, 2, 14, 4});
        hashMap36.put("112", new Integer[]{0, 8, 0, 0});
        hashMap36.put("116", new Integer[]{0, 8, 0, 0});
        hashMap36.put("106", new Integer[]{16, 4, 2, 14});
        hashMap36.put("102", new Integer[]{5, 0, 0, 0});
        hashMap36.put("107", new Integer[]{1});
        f6807d.put("Funtouch OS_10@lv2", hashMap36);
        HashMap hashMap37 = new HashMap();
        hashMap37.put("100", new Integer[]{22, 4, 18, 0});
        hashMap37.put("112", new Integer[]{0, 10, 0, 0});
        hashMap37.put("116", new Integer[]{0, 10, 0, 0});
        hashMap37.put("101", new Integer[]{2, 2, 2, 2});
        hashMap37.put("102", new Integer[]{0, 0, 0, 0});
        hashMap37.put("104", new Integer[]{0, 0, 0, 2});
        hashMap37.put("108", new Integer[]{8});
        hashMap37.put("103", new Integer[]{8, 0, 0, 0});
        hashMap37.put("107", new Integer[]{1});
        hashMap37.put("106", new Integer[]{6, 6, 6, 6});
        f6807d.put("SAMSUNG_ONEUI_1.5@lv2", hashMap37);
        HashMap hashMap38 = new HashMap();
        hashMap38.put("100", new Integer[]{18, 11, 9, 0});
        hashMap38.put("101", new Integer[]{2, 2, 2, 2});
        hashMap38.put("102", new Integer[]{0, 0, 0, 0});
        hashMap38.put("104", new Integer[]{0, 8, 0, 0});
        hashMap38.put("103", new Integer[]{8, 0, 0, 0});
        hashMap38.put("105", new Integer[]{0, 2, 6, 10});
        hashMap38.put("107", new Integer[]{1});
        hashMap38.put("106", new Integer[]{0, 0, 0, 0});
        hashMap38.put("108", new Integer[]{8});
        hashMap38.put("116", new Integer[]{0, 0, 13, 0});
        f6807d.put("SAMSUNG_ONEUI_1@lv1", hashMap38);
        f6807d.put("SAMSUNG_ONEUI_1@lv0", hashMap38);
        HashMap hashMap39 = new HashMap();
        hashMap39.put("100", new Integer[]{24, 4, 18, 0});
        hashMap39.put("112", new Integer[]{0, 10, 0, 0});
        hashMap39.put("116", new Integer[]{0, 10, 0, 0});
        hashMap39.put("101", new Integer[]{2, 2, 2, 2});
        hashMap39.put("102", new Integer[]{0, 0, 0, 0});
        hashMap39.put("104", new Integer[]{0, 0, 0, 2});
        hashMap39.put("108", new Integer[]{8});
        hashMap39.put("103", new Integer[]{8, 0, 0, 0});
        hashMap39.put("107", new Integer[]{1});
        hashMap39.put("106", new Integer[]{0, 0, 0, 0});
        f6807d.put("SAMSUNG_ONEUI_1@lv2", hashMap39);
        HashMap hashMap40 = new HashMap();
        hashMap40.put("100", new Integer[]{18, 11, 9, 0});
        hashMap40.put("101", new Integer[]{2, 2, 2, 2});
        hashMap40.put("102", new Integer[]{0, 0, 0, 0});
        hashMap40.put("104", new Integer[]{0, 8, 12, 0});
        hashMap40.put("103", new Integer[]{8, 0, 0, 0});
        hashMap40.put("105", new Integer[]{0, 2, 12, 10});
        hashMap40.put("107", new Integer[]{1});
        hashMap40.put("106", new Integer[]{5, 0, 6, 11});
        hashMap40.put("108", new Integer[]{8});
        hashMap40.put("116", new Integer[]{0, 0, 13, 0});
        f6807d.put("SAMSUNG_ONEUI_2@lv1", hashMap40);
        f6807d.put("SAMSUNG_ONEUI_2@lv0", hashMap40);
        HashMap hashMap41 = new HashMap();
        hashMap41.put("100", new Integer[]{22, 4, 18, 4});
        hashMap41.put("112", new Integer[]{0, 10, 0, 0});
        hashMap41.put("116", new Integer[]{0, 10, 0, 0});
        hashMap41.put("101", new Integer[]{2, 2, 2, 2});
        hashMap41.put("102", new Integer[]{0, 0, 0, 0});
        hashMap41.put("104", new Integer[]{0, 0, 12, 2});
        hashMap41.put("105", new Integer[]{0, 1, 12, 0});
        hashMap41.put("108", new Integer[]{8});
        hashMap41.put("103", new Integer[]{8, 0, 0, 0});
        hashMap41.put("107", new Integer[]{1});
        hashMap41.put("106", new Integer[]{6, 6, 6, 6});
        f6807d.put("SAMSUNG_ONEUI_2@lv2", hashMap41);
        HashMap hashMap42 = new HashMap();
        hashMap42.put("100", new Integer[]{18, 8, 9, 0});
        hashMap42.put("101", new Integer[]{2, 2, 2, 2});
        hashMap42.put("102", new Integer[]{0, 0, 0, 0});
        hashMap42.put("104", new Integer[]{0, 6, 12, 0});
        hashMap42.put("103", new Integer[]{8, 0, 0, 0});
        hashMap42.put("105", new Integer[]{0, 2, 12, 10});
        hashMap42.put("107", new Integer[]{1});
        hashMap42.put("106", new Integer[]{5, 0, 6, 11});
        hashMap42.put("108", new Integer[]{8});
        hashMap42.put("116", new Integer[]{0, 0, 13, 0});
        f6807d.put("SAMSUNG_EXUI_9@lv1", hashMap42);
        f6807d.put("SAMSUNG_EXUI_9@lv0", hashMap42);
        HashMap hashMap43 = new HashMap();
        hashMap43.put("100", new Integer[]{22, 4, 16, 4});
        hashMap43.put("112", new Integer[]{0, 10, 0, 0});
        hashMap43.put("116", new Integer[]{0, 10, 0, 0});
        hashMap43.put("101", new Integer[]{2, 2, 2, 2});
        hashMap43.put("102", new Integer[]{0, 0, 0, 0});
        hashMap43.put("104", new Integer[]{0, 0, 12, 2});
        hashMap43.put("105", new Integer[]{0, 1, 12, 0});
        hashMap43.put("108", new Integer[]{8});
        hashMap43.put("103", new Integer[]{8, 0, 0, 0});
        hashMap43.put("107", new Integer[]{1});
        hashMap43.put("106", new Integer[]{5, 5, 5, 5});
        f6807d.put("SAMSUNG_EXUI_9@lv2", hashMap43);
        HashMap hashMap44 = new HashMap();
        hashMap44.put("100", new Integer[]{-5, -2, -5, -10});
        hashMap44.put("101", new Integer[]{2, 2, 2, 2});
        hashMap44.put("102", new Integer[]{3, 0, 0, 0});
        hashMap44.put("104", new Integer[]{0, 9, 12, 0});
        hashMap44.put("105", new Integer[]{0, 2, 12, 10});
        hashMap44.put("107", new Integer[]{1});
        hashMap44.put("113", new Integer[]{8});
        hashMap44.put("108", new Integer[]{8});
        hashMap44.put("111", new Integer[]{8});
        hashMap44.put("116", new Integer[]{0, 0, 8, 0});
        hashMap44.put("117", new Integer[]{0});
        f6807d.put("Flyme 8@lv1", hashMap44);
        f6807d.put("Flyme 8@lv0", hashMap44);
        HashMap hashMap45 = new HashMap();
        hashMap45.put("100", new Integer[]{1, 0, 0, -10});
        hashMap45.put("113", new Integer[]{8});
        hashMap45.put("108", new Integer[]{8});
        hashMap45.put("111", new Integer[]{8});
        hashMap45.put("107", new Integer[]{1});
        hashMap45.put("117", new Integer[]{0});
        hashMap45.put("105", new Integer[]{0, 2, 0, 0});
        f6807d.put("Flyme 8@lv2", hashMap45);
        f6807d.put("Flyme 7@lv2", hashMap45);
        HashMap hashMap46 = new HashMap();
        hashMap46.put("100", new Integer[]{12, 10, 0, 0});
        hashMap46.put("101", new Integer[]{0, 0, 0, 0});
        hashMap46.put("102", new Integer[]{0, 0, 0, 0});
        hashMap46.put("104", new Integer[]{0, 9, 3, 0});
        hashMap46.put("105", new Integer[]{0, 0, 3, 10});
        hashMap46.put("107", new Integer[]{1});
        hashMap46.put("106", new Integer[]{2, 4, 9, 7});
        hashMap46.put("116", new Integer[]{0, 4, 15, 0});
        f6807d.put("Hydrogen OS 9@lv1", hashMap46);
        f6807d.put("OXYGEN_9@lv1", hashMap46);
        f6807d.put("ONEPLUS_9@lv1", hashMap46);
        f6807d.put("ONEPLUS_10@lv1", hashMap46);
        f6807d.put("Hydrogen OS 9@lv0", hashMap46);
        f6807d.put("OXYGEN_9@lv0", hashMap46);
        f6807d.put("ONEPLUS_9@lv0", hashMap46);
        f6807d.put("ONEPLUS_10@lv0", hashMap46);
        HashMap hashMap47 = new HashMap();
        hashMap47.put("100", new Integer[]{14, 2, 14, 0});
        hashMap47.put("112", new Integer[]{0, 8, 0, 0});
        hashMap47.put("116", new Integer[]{0, 8, 0, 0});
        hashMap47.put("107", new Integer[]{1});
        hashMap47.put("106", new Integer[]{8, 5, 2, 5});
        hashMap47.put("103", new Integer[]{2, 0, 0, 0});
        f6807d.put("Hydrogen OS 9@lv2", hashMap47);
        f6807d.put("OXYGEN_9@lv2", hashMap47);
        f6807d.put("ONEPLUS_9@lv2", hashMap47);
        f6807d.put("ONEPLUS_10@lv2", hashMap47);
        HashMap hashMap48 = new HashMap();
        hashMap48.put("100", new Integer[]{6, 14, 0, 0});
        hashMap48.put("101", new Integer[]{1, 1, 1, 1});
        hashMap48.put("102", new Integer[]{0, 0, 0, 0});
        hashMap48.put("104", new Integer[]{0, 4, 12, 0});
        hashMap48.put("105", new Integer[]{0, 2, 12, 10});
        hashMap48.put("107", new Integer[]{1});
        hashMap48.put("106", new Integer[]{16, 9, 3, 10});
        hashMap48.put("108", new Integer[]{8});
        hashMap48.put("111", new Integer[]{8});
        hashMap48.put("114", new Integer[]{5});
        hashMap48.put("116", new Integer[]{0, 0, 10, 0});
        f6807d.put("MEIOS_3@lv1", hashMap48);
        f6807d.put("MEIOS_4@lv1", hashMap48);
        f6807d.put("MEIOS_3@lv0", hashMap48);
        f6807d.put("MEIOS_4@lv0", hashMap48);
        HashMap hashMap49 = new HashMap();
        hashMap49.put("100", new Integer[]{10, 4, 10, 10});
        hashMap49.put("112", new Integer[]{0, 12, 0, 0});
        hashMap49.put("106", new Integer[]{20, 10, 0, 10});
        hashMap49.put("104", new Integer[]{0, 0, 0, 0});
        hashMap49.put("103", new Integer[]{2, 0, 0, 0});
        hashMap49.put("107", new Integer[]{1});
        hashMap49.put("108", new Integer[]{8});
        hashMap49.put("111", new Integer[]{8});
        hashMap49.put("117", new Integer[]{0});
        f6807d.put("MEIOS_3@lv2", hashMap49);
        f6807d.put("MEIOS_4@lv2", hashMap49);
        f6807d.put("default@lv0", new HashMap());
        HashMap hashMap50 = new HashMap();
        hashMap50.put("101", new Integer[]{2, 0, 0, 0});
        hashMap50.put("100", new Integer[]{8, 4, 0, 4});
        hashMap50.put("103", new Integer[]{4, 0, 0, 0});
        f6807d.put("default@lv1", hashMap50);
        HashMap hashMap51 = new HashMap();
        hashMap51.put("101", new Integer[]{2, 0, 0, 0});
        hashMap51.put("100", new Integer[]{8, 6, 8, 4});
        hashMap51.put("103", new Integer[]{4, 0, 0, 0});
        f6807d.put("default@lv2", hashMap51);
    }

    /* renamed from: a */
    public static boolean m18334a(Context context, C1356d dVar) {
        if (!(context == null || dVar == null)) {
            try {
                if (dVar.f6619C != null && new JSONObject(dVar.f6619C).optInt("in_allow_intercept", 0) == 1) {
                    String messageReceiverClass = JPushConstants.getMessageReceiverClass(context);
                    if (Class.forName(messageReceiverClass).getMethod("onSspNotificationWillShow", Context.class, NotificationMessage.class, String.class) == null) {
                        Logger.m18398d("SSPHelper", "not found onSspNotificationShow method");
                        return false;
                    } else if (!TextUtils.isEmpty(messageReceiverClass) && !((JPushMessageReceiver) Class.forName(messageReceiverClass).newInstance()).onSspNotificationWillShow(context, dVar.m18423b(), C1320a.m18647d(context))) {
                        Logger.m18398d("SSPHelper", "user do not show ssp notification");
                        C1374c.m18377a(dVar.f6711c, RtcEngineEvent.EvtType.EVT_AUDIO_DEVICE_STATE_CHANGED, context);
                        return false;
                    }
                }
            } catch (Throwable th) {
                Logger.m18388w("SSPHelper", "[isUserSspNotifShow]  error. " + th.getMessage());
            }
        }
        return true;
    }

    /* renamed from: b */
    public static byte m18330b(Context context) {
        String messageReceiverClass;
        if (context == null) {
            return (byte) 0;
        }
        try {
            messageReceiverClass = JPushConstants.getMessageReceiverClass(context);
        } catch (Throwable th) {
            Logger.m18388w("SSPHelper", "[onCheckSspNotificationState]  error. " + th.getMessage());
        }
        if (Class.forName(messageReceiverClass).getMethod("onCheckSspNotificationState", Context.class, String.class) == null) {
            Logger.m18398d("SSPHelper", "not found onCheckSspNotificationState method");
            return (byte) 0;
        }
        if (!TextUtils.isEmpty(messageReceiverClass)) {
            byte onCheckSspNotificationState = ((JPushMessageReceiver) Class.forName(messageReceiverClass).newInstance()).onCheckSspNotificationState(context, C1320a.m18647d(context));
            Logger.m18397dd("SSPHelper", "check SspNotificationState:" + ((int) onCheckSspNotificationState));
            return onCheckSspNotificationState;
        }
        return (byte) 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0083 A[Catch: Throwable -> 0x009e, TRY_LEAVE, TryCatch #0 {Throwable -> 0x009e, blocks: (B:11:0x0062, B:12:0x0066, B:13:0x006b, B:15:0x0071, B:17:0x007b, B:20:0x0083), top: B:30:0x0060 }] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int m18328b(java.lang.String r6) {
        /*
            r0 = -2
            if (r6 == 0) goto L_0x00b6
            java.lang.String r1 = r6.trim()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 == 0) goto L_0x000f
            goto L_0x00b6
        L_0x000f:
            java.lang.String r1 = "Funtouch"
            java.lang.String r2 = ""
            java.lang.String r6 = r6.replace(r1, r2)
            java.lang.String r1 = "OS_"
            java.lang.String r2 = ""
            java.lang.String r6 = r6.replace(r1, r2)
            java.lang.String r6 = r6.trim()
            java.lang.String r1 = "3.1"
            boolean r1 = r6.startsWith(r1)
            r2 = -1
            if (r1 == 0) goto L_0x002d
            return r2
        L_0x002d:
            java.lang.String r1 = "SSPHelper"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "replaceVivoVersion:"
            r3.append(r4)
            r3.append(r6)
            java.lang.String r3 = r3.toString()
            cn.jpush.android.helper.Logger.m18398d(r1, r3)
            java.lang.String r1 = "."
            int r1 = r6.indexOf(r1)
            java.lang.String r3 = "SSPHelper"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "strStartIndex:"
            r4.append(r5)
            r4.append(r1)
            java.lang.String r4 = r4.toString()
            cn.jpush.android.helper.Logger.m18398d(r3, r4)
            r3 = 0
            if (r1 >= 0) goto L_0x006b
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: Throwable -> 0x009e
        L_0x0066:
            int r6 = r6.intValue()     // Catch: Throwable -> 0x009e
            goto L_0x0081
        L_0x006b:
            java.lang.String r6 = r6.substring(r3, r1)     // Catch: Throwable -> 0x009e
            if (r6 == 0) goto L_0x0080
            java.lang.String r1 = r6.trim()     // Catch: Throwable -> 0x009e
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: Throwable -> 0x009e
            if (r1 != 0) goto L_0x0080
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: Throwable -> 0x009e
            goto L_0x0066
        L_0x0080:
            r6 = -1
        L_0x0081:
            if (r6 == r2) goto L_0x00b5
            java.lang.String r1 = "SSPHelper"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: Throwable -> 0x009e
            r4.<init>()     // Catch: Throwable -> 0x009e
            java.lang.String r5 = "firstVersion:"
            r4.append(r5)     // Catch: Throwable -> 0x009e
            r4.append(r6)     // Catch: Throwable -> 0x009e
            java.lang.String r4 = r4.toString()     // Catch: Throwable -> 0x009e
            cn.jpush.android.helper.Logger.m18396e(r1, r4)     // Catch: Throwable -> 0x009e
            r0 = 3
            if (r6 > r0) goto L_0x009d
            return r2
        L_0x009d:
            return r3
        L_0x009e:
            r6 = move-exception
            java.lang.String r1 = "SSPHelper"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "[getVivoNotificationStyle] parse vivo version failed:"
            r2.append(r3)
            r2.append(r6)
            java.lang.String r6 = r2.toString()
            cn.jpush.android.helper.Logger.m18396e(r1, r6)
        L_0x00b5:
            return r0
        L_0x00b6:
            java.lang.String r6 = "SSPHelper"
            java.lang.String r1 = "vivo rom version was empty"
            cn.jpush.android.helper.Logger.m18398d(r6, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.helper.C1384i.m18328b(java.lang.String):int");
    }

    /* renamed from: b */
    public static void m18329b(Context context, C1356d dVar) {
        try {
            String str = dVar.f6728t;
            String str2 = dVar.f6730v;
            long currentTimeMillis = System.currentTimeMillis();
            int i = dVar.f6712d;
            String d = C1320a.m18645d(str + str2);
            Logger.m18398d("SSPHelper", "ssp contentMd5: " + d + "; notificationId: " + i + ", currentTime: " + currentTimeMillis);
            if (!TextUtils.isEmpty(d)) {
                C1352a.m18457i(context, i + "," + d + "," + currentTimeMillis);
            }
        } catch (Throwable th) {
            Logger.m18388w("SSPHelper", "setLatestSSPInfo failed, " + th.getMessage());
        }
    }

    /* renamed from: b */
    public static boolean m18331b() {
        String a = C1383h.m18349a();
        return (a == null || (!a.startsWith("MIUI") && !a.startsWith("Flyme") && !a.startsWith("MEIOS"))) && Build.VERSION.SDK_INT >= 28;
    }

    /* renamed from: c */
    private static String m18325c(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            String str2 = (String) cls.getDeclaredMethod("get", String.class).invoke(cls, str);
            Logger.m18392i("SSPHelper", "get " + str + " version is:" + str2);
            return str2;
        } catch (Throwable th) {
            Logger.m18396e("SSPHelper", " get " + str + "wrong error:" + th.getMessage());
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002d A[Catch: Throwable -> 0x007d, TRY_ENTER, TryCatch #0 {Throwable -> 0x007d, blocks: (B:2:0x0000, B:10:0x002d, B:12:0x0031, B:14:0x0035, B:17:0x003c, B:19:0x0042, B:20:0x0043), top: B:25:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0031 A[Catch: Throwable -> 0x007d, TryCatch #0 {Throwable -> 0x007d, blocks: (B:2:0x0000, B:10:0x002d, B:12:0x0031, B:14:0x0035, B:17:0x003c, B:19:0x0042, B:20:0x0043), top: B:25:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0042 A[Catch: Throwable -> 0x007d, TryCatch #0 {Throwable -> 0x007d, blocks: (B:2:0x0000, B:10:0x002d, B:12:0x0031, B:14:0x0035, B:17:0x003c, B:19:0x0042, B:20:0x0043), top: B:25:0x0000 }] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m18326c(android.content.Context r10) {
        /*
            long r0 = java.lang.System.currentTimeMillis()     // Catch: Throwable -> 0x007d
            java.lang.String r2 = cn.jpush.android.cache.C1352a.m18450o(r10)     // Catch: Throwable -> 0x007d
            r3 = 0
            r5 = 1
            r6 = 0
            java.lang.String r7 = ","
            java.lang.String[] r2 = r2.split(r7)     // Catch: Throwable -> 0x0027
            r7 = r2[r6]     // Catch: Throwable -> 0x0027
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch: Throwable -> 0x0027
            int r7 = r7.intValue()     // Catch: Throwable -> 0x0027
            r2 = r2[r5]     // Catch: Throwable -> 0x0028
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch: Throwable -> 0x0028
            long r8 = r2.longValue()     // Catch: Throwable -> 0x0028
            goto L_0x0029
        L_0x0027:
            r7 = 0
        L_0x0028:
            r8 = r3
        L_0x0029:
            int r2 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r2 != 0) goto L_0x002f
            long r8 = cn.jpush.android.helper.C1384i.f6810g     // Catch: Throwable -> 0x007d
        L_0x002f:
            if (r7 != 0) goto L_0x0034
            int r2 = cn.jpush.android.helper.C1384i.f6811h     // Catch: Throwable -> 0x007d
            goto L_0x0035
        L_0x0034:
            r2 = r7
        L_0x0035:
            boolean r3 = cn.jpush.android.p141ad.C1322b.m18622a(r0, r8)     // Catch: Throwable -> 0x007d
            if (r3 != 0) goto L_0x003c
            r2 = 0
        L_0x003c:
            boolean r3 = cn.jpush.android.p141ad.C1322b.m18622a(r0, r8)     // Catch: Throwable -> 0x007d
            if (r3 == 0) goto L_0x0043
            int r5 = r5 + r2
        L_0x0043:
            cn.jpush.android.helper.C1384i.f6810g = r0     // Catch: Throwable -> 0x007d
            cn.jpush.android.helper.C1384i.f6811h = r5     // Catch: Throwable -> 0x007d
            java.lang.String r2 = "SSPHelper"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: Throwable -> 0x007d
            r3.<init>()     // Catch: Throwable -> 0x007d
            java.lang.String r4 = "setSSPState sspCount:"
            r3.append(r4)     // Catch: Throwable -> 0x007d
            r3.append(r5)     // Catch: Throwable -> 0x007d
            java.lang.String r4 = ",sspTime:"
            r3.append(r4)     // Catch: Throwable -> 0x007d
            r3.append(r0)     // Catch: Throwable -> 0x007d
            java.lang.String r3 = r3.toString()     // Catch: Throwable -> 0x007d
            cn.jpush.android.helper.Logger.m18398d(r2, r3)     // Catch: Throwable -> 0x007d
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: Throwable -> 0x007d
            r2.<init>()     // Catch: Throwable -> 0x007d
            r2.append(r5)     // Catch: Throwable -> 0x007d
            java.lang.String r3 = ","
            r2.append(r3)     // Catch: Throwable -> 0x007d
            r2.append(r0)     // Catch: Throwable -> 0x007d
            java.lang.String r0 = r2.toString()     // Catch: Throwable -> 0x007d
            cn.jpush.android.cache.C1352a.m18461g(r10, r0)     // Catch: Throwable -> 0x007d
            goto L_0x0098
        L_0x007d:
            r10 = move-exception
            java.lang.String r0 = "SSPHelper"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "setSSPState error:"
            r1.append(r2)
            java.lang.String r10 = r10.getMessage()
            r1.append(r10)
            java.lang.String r10 = r1.toString()
            cn.jpush.android.helper.Logger.m18388w(r0, r10)
        L_0x0098:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.helper.C1384i.m18326c(android.content.Context):void");
    }

    /* renamed from: c */
    public static boolean m18327c() {
        String a = C1383h.m18349a();
        if (a != null) {
            return !a.startsWith("MIUI") && !a.startsWith("Flyme") && !a.startsWith("MEIOS");
        }
        return true;
    }

    /* renamed from: d */
    public static boolean m18324d() {
        String a = C1383h.m18349a();
        if (a == null) {
            return true;
        }
        if (Build.VERSION.SDK_INT == 26 || Build.VERSION.SDK_INT == 27) {
            return !a.startsWith("OPPO_V5") && !a.startsWith("Funtouch OS_4");
        }
        return true;
    }

    /* renamed from: e */
    public static boolean m18323e() {
        try {
            String str = Build.MANUFACTURER;
            if (!TextUtils.isEmpty(str) && f6804a != null && !f6804a.isEmpty()) {
                for (String str2 : f6804a) {
                    if (str2.toLowerCase().equals(str.toLowerCase())) {
                        Logger.m18398d("SSPHelper", "black manufacturer:" + str);
                        return true;
                    }
                }
            }
            if (str.toLowerCase().equals("nubia") && Build.VERSION.SDK_INT < 23) {
                Logger.m18398d("SSPHelper", "black manufacturer:" + str + ",black android version:" + Build.VERSION.SDK_INT);
                return true;
            }
        } catch (Throwable th) {
            Logger.m18398d("SSPHelper", "manufacturer fiflter failed:" + th.getMessage());
        }
        try {
            String str3 = Build.MODEL;
            if (!TextUtils.isEmpty(str3) && f6805b != null && !f6805b.isEmpty()) {
                for (String str4 : f6805b) {
                    if (str4.toLowerCase().equals(str3.toLowerCase())) {
                        Logger.m18398d("SSPHelper", "black model:" + str3);
                        return true;
                    }
                }
            }
        } catch (Throwable th2) {
            Logger.m18398d("SSPHelper", "model fiflter failed:" + th2.getMessage());
        }
        String i = m18319i();
        if (TextUtils.isEmpty(i) || !i.startsWith("EmotionUI_4.0")) {
            return false;
        }
        Logger.m18398d("SSPHelper", "emuiVersion is in black:" + i);
        return true;
    }

    /* renamed from: f */
    public static boolean m18322f() {
        try {
            String j = m18318j();
            Logger.m18398d("SSPHelper", "vivoVersion:" + j);
            if (!Build.MANUFACTURER.equalsIgnoreCase("vivo") && !j.startsWith("Funtouch")) {
                String c = m18325c("ro.iqoo.os.build.display.id");
                Logger.m18398d("SSPHelper", "iqooMonsterUI:" + c);
                if (c == null) {
                    return false;
                }
                if (TextUtils.isEmpty(c.trim())) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: g */
    public static int m18321g() {
        int b;
        try {
            String str = Build.MANUFACTURER;
            if (!TextUtils.isEmpty(str) && f6806c != null && !f6806c.isEmpty() && f6806c.containsKey(str.toLowerCase())) {
                Logger.m18398d("SSPHelper", "found notify style by manufacturer:" + str);
                return f6806c.get(str.toLowerCase()).intValue();
            }
        } catch (Throwable th) {
            Logger.m18398d("SSPHelper", "manufacturer fiflter failed:" + th.getMessage());
        }
        try {
            String str2 = Build.MODEL;
            if (!TextUtils.isEmpty(str2) && f6808e != null && !f6808e.isEmpty() && f6808e.containsKey(str2.toLowerCase())) {
                Logger.m18398d("SSPHelper", "found notify style by model:" + str2);
                return f6808e.get(str2.toLowerCase()).intValue();
            }
        } catch (Throwable th2) {
            Logger.m18398d("SSPHelper", "model fiflter failed:" + th2.getMessage());
        }
        String k = m18317k();
        if (TextUtils.isEmpty(k) || (!k.startsWith("V3.0") && !k.startsWith("V2."))) {
            String j = m18318j();
            if (TextUtils.isEmpty(j) || (b = m18328b(j)) == -2) {
                String b2 = C1383h.m18347b();
                if (TextUtils.isEmpty(b2)) {
                    return 0;
                }
                Logger.m18398d("SSPHelper", "flymeVersion notify style :" + b2);
                int a = m18332a(b2);
                if (a == -2) {
                    return 0;
                }
                Logger.m18398d("SSPHelper", "meizuNotificationStyle notify style :" + a);
                return a;
            }
            Logger.m18398d("SSPHelper", "vivoNotificationStyle notify style :" + b);
            return b;
        }
        Logger.m18398d("SSPHelper", "oppo V2.X/V3.0 version use left-right notify style :" + k);
        return -1;
    }

    /* renamed from: h */
    public static boolean m18320h() {
        try {
            String str = Build.MANUFACTURER;
            if (!TextUtils.isEmpty(str) && f6809f != null && !f6809f.isEmpty()) {
                for (String str2 : f6809f) {
                    if (str2.toLowerCase().equals(str.toLowerCase())) {
                        Logger.m18398d("SSPHelper", "one line manufacturer:" + str);
                        return true;
                    }
                }
            }
        } catch (Throwable th) {
            Logger.m18398d("SSPHelper", "manufacturer fiflter failed:" + th.getMessage());
        }
        String k = m18317k();
        if (TextUtils.isEmpty(k)) {
            return false;
        }
        if (!(k.startsWith("V3.2") || k.startsWith("V3.1"))) {
            return false;
        }
        Logger.m18398d("SSPHelper", "oppo V3.1/V3.2 version use one line  qnotify style :" + k);
        return true;
    }

    /* renamed from: i */
    private static String m18319i() {
        if (!TextUtils.isEmpty(f6812i)) {
            return f6812i;
        }
        f6812i = m18325c("ro.build.version.emui");
        return f6812i;
    }

    /* renamed from: j */
    private static String m18318j() {
        if (!TextUtils.isEmpty(f6814k)) {
            return f6814k;
        }
        f6814k = m18325c("ro.vivo.os.build.display.id");
        return f6814k;
    }

    /* renamed from: k */
    private static String m18317k() {
        if (!TextUtils.isEmpty(f6813j)) {
            return f6813j;
        }
        f6813j = m18325c("ro.build.version.opporom");
        return f6813j;
    }
}
