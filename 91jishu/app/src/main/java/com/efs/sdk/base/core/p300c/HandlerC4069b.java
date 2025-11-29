package com.efs.sdk.base.core.p300c;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.arialyy.aria.core.loader.IRecordHandler;
import com.efs.sdk.base.core.config.C4089b;
import com.efs.sdk.base.core.config.p301a.C4084c;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p306f.C4114f;
import com.efs.sdk.base.core.util.C4118a;
import com.efs.sdk.base.core.util.C4124b;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.p307a.C4119a;
import com.efs.sdk.base.newsharedpreferences.SharedPreferencesUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.efs.sdk.base.core.c.b */
/* loaded from: classes.dex */
public class HandlerC4069b extends Handler {

    /* renamed from: a */
    private static final Map<String, Long> f15176a = new HashMap<String, Long>() { // from class: com.efs.sdk.base.core.c.b.1
        {
            put("flow_5min", 300000L);
            put("flow_hour", 3600000L);
            put("flow_day", 86400000L);
        }
    };

    /* renamed from: b */
    private static final Map<String, Long> f15177b = new HashMap<String, Long>() { // from class: com.efs.sdk.base.core.c.b.2
        {
            Long valueOf = Long.valueOf((long) IRecordHandler.SUB_LEN);
            put("flow_5min", valueOf);
            put("flow_hour", valueOf);
            put("flow_day", 2097152L);
        }
    };

    /* renamed from: c */
    private Map<String, AtomicInteger> f15178c;

    /* renamed from: d */
    private volatile SharedPreferences f15179d;

    /* renamed from: e */
    private volatile SharedPreferences.Editor f15180e;

    /* renamed from: f */
    private Context f15181f;

    /* renamed from: g */
    private String f15182g;

    /* renamed from: com.efs.sdk.base.core.c.b$a */
    /* loaded from: classes.dex */
    public static class C4072a {

        /* renamed from: a */
        private static final HandlerC4069b f15183a = new HandlerC4069b((byte) 0);
    }

    private HandlerC4069b() {
        super(C4119a.f15295a.getLooper());
        this.f15178c = new ConcurrentHashMap(5);
        this.f15181f = ControllerCenter.getGlobalEnvStruct().mAppContext;
        this.f15182g = ControllerCenter.getGlobalEnvStruct().getAppid();
        m12653b();
        File m12556c = C4118a.m12556c(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
        if (m12556c.exists()) {
            C4124b.m12540b(m12556c);
        }
    }

    /* synthetic */ HandlerC4069b(byte b) {
        this();
    }

    /* renamed from: a */
    private static long m12654a(Map<String, String> map, String str, String str2) {
        long longValue = f15177b.get(str).longValue();
        if (map == null || !map.containsKey(str2) || TextUtils.isEmpty(map.get(str2))) {
            return longValue;
        }
        try {
            return Long.parseLong(map.get(str2));
        } catch (Throwable th) {
            Log.m12562w("efs.flow", "get max flow error", th);
            return longValue;
        }
    }

    /* renamed from: a */
    public static HandlerC4069b m12659a() {
        return C4072a.f15183a;
    }

    /* renamed from: a */
    private static List<String> m12655a(String str, String str2, String str3) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str + "_" + str2);
        }
        if (!TextUtils.isEmpty(str3) && !"unknown".equalsIgnoreCase(str3)) {
            arrayList.add(str + "_" + str3);
        }
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            arrayList.add(str + "_" + str2 + "_" + str3);
        }
        return arrayList;
    }

    /* renamed from: a */
    private void m12658a(String str) {
        C4114f c4114f;
        C4114f c4114f2;
        if (!this.f15178c.containsKey(str) || this.f15178c.get(str) == null || this.f15178c.get(str).get() <= 10) {
            c4114f = C4114f.C4115a.f15287a;
            c4114f.m12586a(C4084c.m12636a().f15226d.f15216a, str);
            if (str.equals("flow_day")) {
                c4114f2 = C4114f.C4115a.f15287a;
                c4114f2.m12587a(C4084c.m12636a().f15226d.f15216a);
            }
            if (!this.f15178c.containsKey(str)) {
                this.f15178c.put(str, new AtomicInteger());
            }
            this.f15178c.get(str).incrementAndGet();
        }
    }

    /* renamed from: a */
    private boolean m12656a(String str, long j, String str2, String str3, long j2) {
        m12653b();
        if (this.f15179d == null) {
            Log.m12563w("efs.flow", "sharedpreferences is null, cann't get last flow stat");
            return false;
        }
        List<String> m12655a = m12655a(str, str2, str3);
        Map<String, String> m12628c = C4084c.m12636a().m12628c();
        for (String str4 : m12655a) {
            if (Math.abs(System.currentTimeMillis() - this.f15179d.getLong("curr_time_".concat(String.valueOf(str)), System.currentTimeMillis())) > j) {
                Message obtain = Message.obtain();
                obtain.what = 1;
                obtain.obj = str;
                obtain.arg1 = Long.valueOf(j).intValue();
                sendMessage(obtain);
            }
            long m12654a = m12654a(m12628c, str, str4);
            long j3 = this.f15179d.getLong(str4, 0L);
            if (j3 + j2 > m12654a) {
                Log.m12571i("efs.flow", "flow limit, key: " + str4 + ", max: " + m12654a + ", now: " + j3 + ", size: " + j2);
                m12658a(str4);
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    private void m12653b() {
        try {
            m12652c();
        } catch (Throwable th) {
            Log.m12574e("efs.flow", "init sharedpreferences error", th);
        }
    }

    /* renamed from: c */
    private void m12652c() {
        if (this.f15179d == null) {
            synchronized (HandlerC4069b.class) {
                if (this.f15179d == null) {
                    this.f15179d = SharedPreferencesUtils.getSharedPreferences(this.f15181f, this.f15182g.toLowerCase() + "_flow");
                }
            }
        }
        if (this.f15180e == null) {
            synchronized (HandlerC4069b.class) {
                if (this.f15180e == null) {
                    this.f15180e = this.f15179d.edit();
                }
            }
        }
    }

    /* renamed from: a */
    public final boolean m12657a(String str, long j) {
        C4089b c4089b;
        c4089b = C4089b.C4090a.f15237a;
        String m12613a = c4089b.m12613a();
        boolean z = true;
        for (Map.Entry<String, Long> entry : f15176a.entrySet()) {
            z = m12656a(entry.getKey(), entry.getValue().longValue(), str, m12613a, j);
            if (!z) {
                break;
            }
        }
        return z;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        C4089b c4089b;
        super.handleMessage(message);
        int i = message.what;
        if (i == 0) {
            m12653b();
            if (this.f15179d == null) {
                Log.m12563w("efs.flow", "sharedpreferences is null, cann't get last flow stat");
            } else if (this.f15180e == null) {
                Log.m12563w("efs.flow", "sharedpreferences editor is null, cann't refresh flow stat");
            } else {
                String valueOf = String.valueOf(message.obj);
                long j = message.arg1;
                c4089b = C4089b.C4090a.f15237a;
                String m12613a = c4089b.m12613a();
                for (String str : f15176a.keySet()) {
                    String concat = "curr_time_".concat(String.valueOf(str));
                    if (!this.f15179d.contains(concat)) {
                        this.f15180e.putLong(concat, System.currentTimeMillis());
                    }
                    for (String str2 : m12655a(str, valueOf, m12613a)) {
                        this.f15180e.putLong(str2, this.f15179d.getLong(str2, 0L) + j);
                    }
                }
                this.f15180e.apply();
            }
        } else if (i != 1) {
            Log.m12563w("efs.flow", "flow stat listener not support action '" + message.what + "'");
        } else {
            String valueOf2 = String.valueOf(message.obj);
            long j2 = message.arg1;
            m12653b();
            if (this.f15179d == null) {
                Log.m12563w("efs.flow", "sharedpreferences is null, cann't get last refresh timestamp");
            } else if (this.f15180e == null) {
                Log.m12563w("efs.flow", "sharedpreferences editor is null, cann't refresh timestamp");
            } else {
                String concat2 = "curr_time_".concat(valueOf2);
                if (Math.abs(System.currentTimeMillis() - this.f15179d.getLong(concat2, System.currentTimeMillis())) < j2) {
                    return;
                }
                for (String str3 : this.f15179d.getAll().keySet()) {
                    if (str3.startsWith(valueOf2)) {
                        this.f15180e.putLong(str3, 0L);
                    }
                }
                this.f15180e.putLong(concat2, System.currentTimeMillis());
                this.f15180e.apply();
                this.f15178c.clear();
            }
        }
    }
}
