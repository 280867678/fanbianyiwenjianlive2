package cn.jpush.android.p166y;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.cache.C1351Sp;
import cn.jpush.android.cache.Key;
import cn.jpush.android.helper.C1374c;
import cn.jpush.android.helper.Logger;
import io.agora.rtc.Constants;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: cn.jpush.android.y.e */
/* loaded from: classes.dex */
public class C1530e {

    /* renamed from: a */
    private static final Object f7327a = new Object();

    /* renamed from: b */
    private static Queue<String> f7328b;

    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0047  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static org.json.JSONArray m17521a(android.content.Context r3) {
        /*
            cn.jpush.android.cache.Key r0 = cn.jpush.android.cache.Key.NotiCancel()
            java.lang.Object r3 = cn.jpush.android.cache.C1351Sp.get(r3, r0)
            java.lang.String r3 = (java.lang.String) r3
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto L_0x0043
            java.lang.String r0 = "NotificationRecords"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: Throwable -> 0x002c
            r1.<init>()     // Catch: Throwable -> 0x002c
            java.lang.String r2 = "read="
            r1.append(r2)     // Catch: Throwable -> 0x002c
            r1.append(r3)     // Catch: Throwable -> 0x002c
            java.lang.String r1 = r1.toString()     // Catch: Throwable -> 0x002c
            cn.jpush.android.helper.Logger.m18398d(r0, r1)     // Catch: Throwable -> 0x002c
            org.json.JSONArray r0 = new org.json.JSONArray     // Catch: Throwable -> 0x002c
            r0.<init>(r3)     // Catch: Throwable -> 0x002c
            goto L_0x0044
        L_0x002c:
            r3 = move-exception
            java.lang.String r0 = "NotificationRecords"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "read NotiCancel e:"
            r1.append(r2)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            cn.jpush.android.helper.Logger.m18388w(r0, r3)
        L_0x0043:
            r0 = 0
        L_0x0044:
            if (r0 == 0) goto L_0x0047
            goto L_0x004c
        L_0x0047:
            org.json.JSONArray r0 = new org.json.JSONArray
            r0.<init>()
        L_0x004c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.p166y.C1530e.m17521a(android.content.Context):org.json.JSONArray");
    }

    /* renamed from: a */
    public static void m17518a(Context context, List<String> list) {
        try {
            JSONArray a = m17521a(context);
            JSONArray jSONArray = new JSONArray();
            long currentTimeMillis = System.currentTimeMillis();
            for (int i = 0; i < a.length(); i++) {
                JSONObject jSONObject = a.getJSONObject(i);
                String string = jSONObject.getString("id");
                if (list != null && list.remove(string)) {
                    jSONObject.put("time", currentTimeMillis);
                }
                if (currentTimeMillis < jSONObject.getLong("time") + JConstants.DAY) {
                    jSONArray.put(jSONObject);
                }
            }
            if (list != null) {
                for (String str : list) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("time", currentTimeMillis);
                    jSONObject2.put("id", str);
                    jSONArray.put(jSONObject2);
                }
            }
            String jSONArray2 = jSONArray.length() > 0 ? jSONArray.toString() : null;
            Logger.m18398d("NotificationRecords", "saveString=" + jSONArray2);
            C1351Sp.set(context, Key.NotiCancel().set(jSONArray2));
        } catch (Throwable th) {
            Logger.m18388w("NotificationRecords", "save NotiCancel e:" + th);
        }
    }

    /* renamed from: a */
    public static boolean m17520a(Context context, String str) {
        m17517b(context);
        return f7328b.contains(str);
    }

    /* renamed from: a */
    public static boolean m17519a(Context context, String str, String str2) {
        try {
            JSONArray a = m17521a(context);
            if (!(a == null || a.length() == 0)) {
                JSONArray jSONArray = new JSONArray();
                long currentTimeMillis = System.currentTimeMillis();
                boolean z = false;
                for (int i = 0; i < a.length(); i++) {
                    JSONObject jSONObject = a.getJSONObject(i);
                    if (currentTimeMillis < jSONObject.getLong("time") + JConstants.DAY) {
                        jSONArray.put(jSONObject);
                        if (!z) {
                            String string = jSONObject.getString("id");
                            if (!TextUtils.isEmpty(str) && str.equals(string)) {
                                C1374c.m18377a(str, Constants.WARN_ADM_PLAYOUT_AUDIO_LOWLEVEL, context);
                            } else if (!TextUtils.isEmpty(str2) && str2.equals(string)) {
                                C1374c.m18377a(str, 1033, context);
                            }
                            z = true;
                        }
                    }
                }
                if (jSONArray.length() != a.length()) {
                    String jSONArray2 = jSONArray.length() > 0 ? jSONArray.toString() : null;
                    Logger.m18398d("NotificationRecords", "saveString when check=" + jSONArray2);
                    C1351Sp.set(context, Key.NotiCancel().set(jSONArray2));
                }
                return z;
            }
            return false;
        } catch (Throwable th) {
            Logger.m18388w("NotificationRecords", "isAlreadyCancel e:" + th);
            return false;
        }
    }

    /* renamed from: b */
    private static void m17517b(Context context) {
        String[] split;
        if (f7328b == null) {
            synchronized (f7327a) {
                if (f7328b == null) {
                    f7328b = new ConcurrentLinkedQueue();
                    String str = (String) C1351Sp.get(context, Key.NotiShow());
                    if (!TextUtils.isEmpty(str)) {
                        for (String str2 : str.split(",")) {
                            if (!TextUtils.isEmpty(str2)) {
                                f7328b.offer(str2);
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public static void m17516b(Context context, String str) {
        try {
            m17517b(context);
            if (!TextUtils.isEmpty(str)) {
                synchronized (f7327a) {
                    if (f7328b.size() >= 70) {
                        f7328b.poll();
                    }
                    f7328b.offer(str);
                    StringBuilder sb = new StringBuilder();
                    Iterator<String> it2 = f7328b.iterator();
                    while (it2.hasNext()) {
                        sb.append(it2.next() + ",");
                    }
                    C1351Sp.set(context, Key.NotiShow().set(sb.toString()));
                }
            }
        } catch (Throwable unused) {
            Logger.m18396e("NotificationRecords", "saveNotiHistory failed,messageId = " + str);
        }
    }
}
