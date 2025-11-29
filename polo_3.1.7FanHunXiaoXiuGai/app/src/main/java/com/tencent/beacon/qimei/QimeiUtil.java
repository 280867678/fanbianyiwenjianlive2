package com.tencent.beacon.qimei;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.Toast;
import com.tencent.beacon.p023a.p025b.AttaReport;
import com.tencent.beacon.p023a.p026c.SDKInfo;
import com.tencent.beacon.p023a.p027d.BeaconProperties;
import com.tencent.beacon.p023a.p027d.PropertiesFile;
import com.tencent.beacon.p023a.p028e.ELog;
import com.tencent.beacon.p029b.p030a.BeaconSharedPrefs;
import com.tencent.beacon.p034c.StrategyHolder;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.tencent.beacon.qimei.f */
/* loaded from: classes2.dex */
public final class QimeiUtil {

    /* renamed from: a */
    public static PropertiesFile f10210a;

    /* compiled from: QimeiUtil.java */
    /* renamed from: com.tencent.beacon.qimei.f$a */
    /* loaded from: classes2.dex */
    public static class RunnableC3311a implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ Context f10211b;

        /* renamed from: c */
        public final /* synthetic */ String f10212c;

        public RunnableC3311a(Context context, String str) {
            this.f10211b = context;
            this.f10212c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(this.f10211b, this.f10212c, 1).show();
            ClipboardManager clipboardManager = (ClipboardManager) this.f10211b.getSystemService("clipboard");
            if (clipboardManager != null) {
                clipboardManager.setPrimaryClip(ClipData.newPlainText("beacon", this.f10212c));
            }
        }
    }

    /* renamed from: a */
    public static String m12517a(Context context) {
        String str;
        PropertiesFile b = m12513b(context);
        if (b != null) {
            String str2 = (String) b.m12956a("Q_V3", "");
            if (!TextUtils.isEmpty(str2)) {
                return str2;
            }
        }
        BeaconSharedPrefs a = BeaconSharedPrefs.m12883a();
        if (SDKInfo.m12968a() != 1) {
            str = a.m12880a("BEACON_QIMEI_1", "");
        } else {
            str = a.m12879a("QIMEI_DENGTA", "qimei_v2", "");
        }
        return TextUtils.isEmpty(str) ? a.m12880a("QIMEI_DENGTA", "") : str;
    }

    /* renamed from: b */
    public static synchronized PropertiesFile m12513b(Context context) {
        PropertiesFile gVar;
        synchronized (QimeiUtil.class) {
            if (f10210a == null) {
                try {
                    f10210a = PropertiesFile.m12962a(context, "Q_V3");
                } catch (Exception e) {
                    ELog.m12909a("[qimei] qimeiFile create error: " + e.getMessage(), new Object[0]);
                    AttaReport.m13056b().m13059a("511", "getQimeiStoreFile error", e);
                }
            }
            gVar = f10210a;
        }
        return gVar;
    }

    /* renamed from: c */
    public static boolean m12511c() {
        String a = StrategyHolder.m12715b().m12717a("updateQimei");
        return !"n".equalsIgnoreCase(a) && "y".equalsIgnoreCase(a);
    }

    /* renamed from: d */
    public static void m12510d() {
        PropertiesFile gVar = f10210a;
        if (gVar != null) {
            gVar.m12944c();
        }
    }

    /* renamed from: b */
    public static boolean m12514b() {
        String a = StrategyHolder.m12715b().m12717a("qimeiZeroPeak");
        return a != null && "y".equalsIgnoreCase(a) && Calendar.getInstance().get(11) == 0;
    }

    /* renamed from: b */
    public static void m12512b(Context context, String str) {
        if (ELog.m12912a()) {
            new Handler(Looper.getMainLooper()).post(new RunnableC3311a(context, str));
        }
    }

    /* renamed from: a */
    public static void m12516a(Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            m12513b(context).m12947b("Q_V3", str);
        }
    }

    /* renamed from: a */
    public static HashMap<String, String> m12515a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        HashMap<String, String> hashMap = new HashMap<>(3);
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> keys = jSONObject.keys();
            if (keys != null) {
                while (keys.hasNext()) {
                    String next = keys.next();
                    hashMap.put(next, jSONObject.getString(next));
                }
                return hashMap;
            }
        } catch (JSONException e) {
            ELog.m12909a("[qimei] jsonToMap error: " + e.getMessage(), new Object[0]);
            hashMap.put("A3", str);
        }
        return hashMap;
    }

    /* renamed from: a */
    public static boolean m12519a() {
        long j = BeaconProperties.m12967a().getLong("q_i_t", 0L);
        boolean z = j == 0 || System.currentTimeMillis() - j >= 86400000;
        ELog.m12909a("[qimei] lastUpdateQimei time: " + j + ", isOver24h: " + z, new Object[0]);
        return z;
    }

    /* renamed from: a */
    public static void m12518a(long j) {
        BeaconProperties.m12967a().edit().putLong("q_i_t", j);
    }
}
