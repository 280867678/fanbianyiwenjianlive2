package com.tencent.beacon.qimei;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.Toast;
import com.tencent.beacon.a.b.d;
import com.tencent.beacon.a.d.g;
import com.tencent.beacon.a.e.c;
import com.tencent.beacon.b.a.b;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: QimeiUtil.java */
/* loaded from: classes2.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    public static g f6253a;

    /* compiled from: QimeiUtil.java */
    /* loaded from: classes2.dex */
    public static class a implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Context f6254b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ String f6255c;

        public a(Context context, String str) {
            this.f6254b = context;
            this.f6255c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(this.f6254b, this.f6255c, 1).show();
            ClipboardManager clipboardManager = (ClipboardManager) this.f6254b.getSystemService("clipboard");
            if (clipboardManager != null) {
                clipboardManager.setPrimaryClip(ClipData.newPlainText("beacon", this.f6255c));
            }
        }
    }

    public static String a(Context context) {
        String str;
        g b2 = b(context);
        if (b2 != null) {
            String str2 = (String) b2.a("Q_V3", "");
            if (!TextUtils.isEmpty(str2)) {
                return str2;
            }
        }
        b a2 = b.a();
        if (com.tencent.beacon.a.c.f.a() != 1) {
            str = a2.a("BEACON_QIMEI_1", "");
        } else {
            str = a2.a("QIMEI_DENGTA", "qimei_v2", "");
        }
        return TextUtils.isEmpty(str) ? a2.a("QIMEI_DENGTA", "") : str;
    }

    public static synchronized g b(Context context) {
        g gVar;
        synchronized (f.class) {
            if (f6253a == null) {
                try {
                    f6253a = g.a(context, "Q_V3");
                } catch (Exception e2) {
                    c.a("[qimei] qimeiFile create error: " + e2.getMessage(), new Object[0]);
                    d.b().a("511", "getQimeiStoreFile error", e2);
                }
            }
            gVar = f6253a;
        }
        return gVar;
    }

    public static boolean c() {
        String a2 = com.tencent.beacon.c.g.b().a("updateQimei");
        return !"n".equalsIgnoreCase(a2) && "y".equalsIgnoreCase(a2);
    }

    public static void d() {
        g gVar = f6253a;
        if (gVar != null) {
            gVar.c();
        }
    }

    public static boolean b() {
        String a2 = com.tencent.beacon.c.g.b().a("qimeiZeroPeak");
        return a2 != null && "y".equalsIgnoreCase(a2) && Calendar.getInstance().get(11) == 0;
    }

    public static void b(Context context, String str) {
        if (c.a()) {
            new Handler(Looper.getMainLooper()).post(new a(context, str));
        }
    }

    public static void a(Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            b(context).b("Q_V3", str);
        }
    }

    public static HashMap<String, String> a(String str) {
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
        } catch (JSONException e2) {
            c.a("[qimei] jsonToMap error: " + e2.getMessage(), new Object[0]);
            hashMap.put("A3", str);
        }
        return hashMap;
    }

    public static boolean a() {
        long j = com.tencent.beacon.a.d.a.a().getLong("q_i_t", 0L);
        boolean z = j == 0 || System.currentTimeMillis() - j >= 86400000;
        c.a("[qimei] lastUpdateQimei time: " + j + ", isOver24h: " + z, new Object[0]);
        return z;
    }

    public static void a(long j) {
        com.tencent.beacon.a.d.a.a().edit().putLong("q_i_t", j);
    }
}
