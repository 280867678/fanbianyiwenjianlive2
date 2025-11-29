package com.efs.sdk.base.core.p301c;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.arialyy.aria.core.loader.IRecordHandler;
import com.efs.sdk.base.core.config.C4068b;
import com.efs.sdk.base.core.config.p302a.C4063c;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p307f.C4093f;
import com.efs.sdk.base.core.util.C4097a;
import com.efs.sdk.base.core.util.C4103b;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.p308a.C4098a;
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
public class HandlerC4048b extends Handler {

    /* renamed from: a */
    private static final Map<String, Long> f15165a = new HashMap<String, Long>() { // from class: com.efs.sdk.base.core.c.b.1
        {
            put("flow_5min", 300000L);
            put("flow_hour", 3600000L);
            put("flow_day", 86400000L);
        }
    };

    /* renamed from: b */
    private static final Map<String, Long> f15166b = new HashMap<String, Long>() { // from class: com.efs.sdk.base.core.c.b.2
        {
            Long valueOf = Long.valueOf((long) IRecordHandler.SUB_LEN);
            put("flow_5min", valueOf);
            put("flow_hour", valueOf);
            put("flow_day", 2097152L);
        }
    };

    /* renamed from: c */
    private Map<String, AtomicInteger> f15167c;

    /* renamed from: d */
    private volatile SharedPreferences f15168d;

    /* renamed from: e */
    private volatile SharedPreferences.Editor f15169e;

    /* renamed from: f */
    private Context f15170f;

    /* renamed from: g */
    private String f15171g;

    /* renamed from: com.efs.sdk.base.core.c.b$a */
    /* loaded from: classes.dex */
    public static class C4051a {

        /* renamed from: a */
        private static final HandlerC4048b f15172a = new HandlerC4048b((byte) 0);
    }

    private HandlerC4048b() {
        super(C4098a.f15284a.getLooper());
        this.f15167c = new ConcurrentHashMap(5);
        this.f15170f = ControllerCenter.getGlobalEnvStruct().mAppContext;
        this.f15171g = ControllerCenter.getGlobalEnvStruct().getAppid();
        m17772b();
        File m17879c = C4097a.m17879c(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
        if (m17879c.exists()) {
            C4103b.m17897b(m17879c);
        }
    }

    /* synthetic */ HandlerC4048b(byte b) {
        this();
    }

    /* renamed from: a */
    private static long m17767a(Map<String, String> map, String str, String str2) {
        long longValue = f15166b.get(str).longValue();
        if (map == null || !map.containsKey(str2) || TextUtils.isEmpty(map.get(str2))) {
            return longValue;
        }
        try {
            return Long.parseLong(map.get(str2));
        } catch (Throwable th) {
            Log.m17873w("efs.flow", "get max flow error", th);
            return longValue;
        }
    }

    /* renamed from: a */
    public static HandlerC4048b m17768a() {
        return C4051a.f15172a;
    }

    /* renamed from: a */
    private static List<String> m17769a(String str, String str2, String str3) {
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
    private void m17770a(String str) {
        C4093f c4093f;
        C4093f c4093f2;
        if (!this.f15167c.containsKey(str) || this.f15167c.get(str) == null || this.f15167c.get(str).get() <= 10) {
            c4093f = C4093f.C4094a.f15276a;
            c4093f.mo14511a(C4063c.m17791a().f15215d.f15205a, str);
            if (str.equals("flow_day")) {
                c4093f2 = C4093f.C4094a.f15276a;
                c4093f2.mo14510a(C4063c.m17791a().f15215d.f15205a);
            }
            if (!this.f15167c.containsKey(str)) {
                this.f15167c.put(str, new AtomicInteger());
            }
            this.f15167c.get(str).incrementAndGet();
        }
    }

    /* renamed from: a */
    private boolean m17771a(String str, long j, String str2, String str3, long j2) {
        m17772b();
        if (this.f15168d == null) {
            Log.m17872w("efs.flow", "sharedpreferences is null, cann't get last flow stat");
            return false;
        }
        List<String> m17769a = m17769a(str, str2, str3);
        Map<String, String> mo14469c = C4063c.m17791a().mo14469c();
        for (String str4 : m17769a) {
            if (Math.abs(System.currentTimeMillis() - this.f15168d.getLong("curr_time_".concat(String.valueOf(str)), System.currentTimeMillis())) > j) {
                Message obtain = Message.obtain();
                obtain.what = 1;
                obtain.obj = str;
                obtain.arg1 = Long.valueOf(j).intValue();
                sendMessage(obtain);
            }
            long m17767a = m17767a(mo14469c, str, str4);
            long j3 = this.f15168d.getLong(str4, 0L);
            if (j3 + j2 > m17767a) {
                Log.m17864i("efs.flow", "flow limit, key: " + str4 + ", max: " + m17767a + ", now: " + j3 + ", size: " + j2);
                m17770a(str4);
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    private void m17772b() {
        try {
            m17773c();
        } catch (Throwable th) {
            Log.m17861e("efs.flow", "init sharedpreferences error", th);
        }
    }

    /* renamed from: c */
    private void m17773c() {
        if (this.f15168d == null) {
            synchronized (HandlerC4048b.class) {
                if (this.f15168d == null) {
                    this.f15168d = SharedPreferencesUtils.getSharedPreferences(this.f15170f, this.f15171g.toLowerCase() + "_flow");
                }
            }
        }
        if (this.f15169e == null) {
            synchronized (HandlerC4048b.class) {
                if (this.f15169e == null) {
                    this.f15169e = this.f15168d.edit();
                }
            }
        }
    }

    /* renamed from: a */
    public final boolean mo14427a(String str, long j) {
        C4068b c4068b;
        c4068b = C4068b.C4069a.f15226a;
        String mo14476a = c4068b.mo14476a();
        boolean z = true;
        for (Map.Entry<String, Long> entry : f15165a.entrySet()) {
            z = m17771a(entry.getKey(), entry.getValue().longValue(), str, mo14476a, j);
            if (!z) {
                break;
            }
        }
        return z;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        C4068b c4068b;
        super.handleMessage(message);
        int i = message.what;
        if (i == 0) {
            m17772b();
            if (this.f15168d == null) {
                Log.m17872w("efs.flow", "sharedpreferences is null, cann't get last flow stat");
            } else if (this.f15169e == null) {
                Log.m17872w("efs.flow", "sharedpreferences editor is null, cann't refresh flow stat");
            } else {
                String valueOf = String.valueOf(message.obj);
                long j = message.arg1;
                c4068b = C4068b.C4069a.f15226a;
                String mo14476a = c4068b.mo14476a();
                for (String str : f15165a.keySet()) {
                    String concat = "curr_time_".concat(String.valueOf(str));
                    if (!this.f15168d.contains(concat)) {
                        this.f15169e.putLong(concat, System.currentTimeMillis());
                    }
                    for (String str2 : m17769a(str, valueOf, mo14476a)) {
                        this.f15169e.putLong(str2, this.f15168d.getLong(str2, 0L) + j);
                    }
                }
                this.f15169e.apply();
            }
        } else if (i != 1) {
            Log.m17872w("efs.flow", "flow stat listener not support action '" + message.what + "'");
        } else {
            String valueOf2 = String.valueOf(message.obj);
            long j2 = message.arg1;
            m17772b();
            if (this.f15168d == null) {
                Log.m17872w("efs.flow", "sharedpreferences is null, cann't get last refresh timestamp");
            } else if (this.f15169e == null) {
                Log.m17872w("efs.flow", "sharedpreferences editor is null, cann't refresh timestamp");
            } else {
                String concat2 = "curr_time_".concat(valueOf2);
                if (Math.abs(System.currentTimeMillis() - this.f15168d.getLong(concat2, System.currentTimeMillis())) < j2) {
                    return;
                }
                for (String str3 : this.f15168d.getAll().keySet()) {
                    if (str3.startsWith(valueOf2)) {
                        this.f15169e.putLong(str3, 0L);
                    }
                }
                this.f15169e.putLong(concat2, System.currentTimeMillis());
                this.f15169e.apply();
                this.f15167c.clear();
            }
        }
    }
}
