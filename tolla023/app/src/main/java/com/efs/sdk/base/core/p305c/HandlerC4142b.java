package com.efs.sdk.base.core.p305c;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.arialyy.aria.core.loader.IRecordHandler;
import com.efs.sdk.base.core.config.C4162b;
import com.efs.sdk.base.core.config.p306a.C4157c;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p311f.C4187f;
import com.efs.sdk.base.core.util.C4191a;
import com.efs.sdk.base.core.util.C4197b;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.p312a.C4192a;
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
public class HandlerC4142b extends Handler {

    /* renamed from: a */
    private static final Map<String, Long> f15349a = new HashMap<String, Long>() { // from class: com.efs.sdk.base.core.c.b.1
        {
            put("flow_5min", 300000L);
            put("flow_hour", 3600000L);
            put("flow_day", 86400000L);
        }
    };

    /* renamed from: b */
    private static final Map<String, Long> f15350b = new HashMap<String, Long>() { // from class: com.efs.sdk.base.core.c.b.2
        {
            Long valueOf = Long.valueOf((long) IRecordHandler.SUB_LEN);
            put("flow_5min", valueOf);
            put("flow_hour", valueOf);
            put("flow_day", 2097152L);
        }
    };

    /* renamed from: c */
    private Map<String, AtomicInteger> f15351c;

    /* renamed from: d */
    private volatile SharedPreferences f15352d;

    /* renamed from: e */
    private volatile SharedPreferences.Editor f15353e;

    /* renamed from: f */
    private Context f15354f;

    /* renamed from: g */
    private String f15355g;

    /* renamed from: com.efs.sdk.base.core.c.b$a */
    /* loaded from: classes.dex */
    public static class C4145a {

        /* renamed from: a */
        private static final HandlerC4142b f15356a = new HandlerC4142b((byte) 0);
    }

    private HandlerC4142b() {
        super(C4192a.f15468a.getLooper());
        this.f15351c = new ConcurrentHashMap(5);
        this.f15354f = ControllerCenter.getGlobalEnvStruct().mAppContext;
        this.f15355g = ControllerCenter.getGlobalEnvStruct().getAppid();
        m13564b();
        File m13467c = C4191a.m13467c(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
        if (m13467c.exists()) {
            C4197b.m13451b(m13467c);
        }
    }

    /* synthetic */ HandlerC4142b(byte b) {
        this();
    }

    /* renamed from: a */
    private static long m13565a(Map<String, String> map, String str, String str2) {
        long longValue = f15350b.get(str).longValue();
        if (map == null || !map.containsKey(str2) || TextUtils.isEmpty(map.get(str2))) {
            return longValue;
        }
        try {
            return Long.parseLong(map.get(str2));
        } catch (Throwable th) {
            Log.m13473w("efs.flow", "get max flow error", th);
            return longValue;
        }
    }

    /* renamed from: a */
    public static HandlerC4142b m13570a() {
        return C4145a.f15356a;
    }

    /* renamed from: a */
    private static List<String> m13566a(String str, String str2, String str3) {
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
    private void m13569a(String str) {
        C4187f c4187f;
        C4187f c4187f2;
        if (!this.f15351c.containsKey(str) || this.f15351c.get(str) == null || this.f15351c.get(str).get() <= 10) {
            c4187f = C4187f.C4188a.f15460a;
            c4187f.m13497a(C4157c.m13547a().f15399d.f15389a, str);
            if (str.equals("flow_day")) {
                c4187f2 = C4187f.C4188a.f15460a;
                c4187f2.m13498a(C4157c.m13547a().f15399d.f15389a);
            }
            if (!this.f15351c.containsKey(str)) {
                this.f15351c.put(str, new AtomicInteger());
            }
            this.f15351c.get(str).incrementAndGet();
        }
    }

    /* renamed from: a */
    private boolean m13567a(String str, long j, String str2, String str3, long j2) {
        m13564b();
        if (this.f15352d == null) {
            Log.m13474w("efs.flow", "sharedpreferences is null, cann't get last flow stat");
            return false;
        }
        List<String> m13566a = m13566a(str, str2, str3);
        Map<String, String> m13539c = C4157c.m13547a().m13539c();
        for (String str4 : m13566a) {
            if (Math.abs(System.currentTimeMillis() - this.f15352d.getLong("curr_time_".concat(String.valueOf(str)), System.currentTimeMillis())) > j) {
                Message obtain = Message.obtain();
                obtain.what = 1;
                obtain.obj = str;
                obtain.arg1 = Long.valueOf(j).intValue();
                sendMessage(obtain);
            }
            long m13565a = m13565a(m13539c, str, str4);
            long j3 = this.f15352d.getLong(str4, 0L);
            if (j3 + j2 > m13565a) {
                Log.m13482i("efs.flow", "flow limit, key: " + str4 + ", max: " + m13565a + ", now: " + j3 + ", size: " + j2);
                m13569a(str4);
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    private void m13564b() {
        try {
            m13563c();
        } catch (Throwable th) {
            Log.m13485e("efs.flow", "init sharedpreferences error", th);
        }
    }

    /* renamed from: c */
    private void m13563c() {
        if (this.f15352d == null) {
            synchronized (HandlerC4142b.class) {
                if (this.f15352d == null) {
                    this.f15352d = SharedPreferencesUtils.getSharedPreferences(this.f15354f, this.f15355g.toLowerCase() + "_flow");
                }
            }
        }
        if (this.f15353e == null) {
            synchronized (HandlerC4142b.class) {
                if (this.f15353e == null) {
                    this.f15353e = this.f15352d.edit();
                }
            }
        }
    }

    /* renamed from: a */
    public final boolean m13568a(String str, long j) {
        C4162b c4162b;
        c4162b = C4162b.C4163a.f15410a;
        String m13524a = c4162b.m13524a();
        boolean z = true;
        for (Map.Entry<String, Long> entry : f15349a.entrySet()) {
            z = m13567a(entry.getKey(), entry.getValue().longValue(), str, m13524a, j);
            if (!z) {
                break;
            }
        }
        return z;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        C4162b c4162b;
        super.handleMessage(message);
        int i = message.what;
        if (i == 0) {
            m13564b();
            if (this.f15352d == null) {
                Log.m13474w("efs.flow", "sharedpreferences is null, cann't get last flow stat");
            } else if (this.f15353e == null) {
                Log.m13474w("efs.flow", "sharedpreferences editor is null, cann't refresh flow stat");
            } else {
                String valueOf = String.valueOf(message.obj);
                long j = message.arg1;
                c4162b = C4162b.C4163a.f15410a;
                String m13524a = c4162b.m13524a();
                for (String str : f15349a.keySet()) {
                    String concat = "curr_time_".concat(String.valueOf(str));
                    if (!this.f15352d.contains(concat)) {
                        this.f15353e.putLong(concat, System.currentTimeMillis());
                    }
                    for (String str2 : m13566a(str, valueOf, m13524a)) {
                        this.f15353e.putLong(str2, this.f15352d.getLong(str2, 0L) + j);
                    }
                }
                this.f15353e.apply();
            }
        } else if (i != 1) {
            Log.m13474w("efs.flow", "flow stat listener not support action '" + message.what + "'");
        } else {
            String valueOf2 = String.valueOf(message.obj);
            long j2 = message.arg1;
            m13564b();
            if (this.f15352d == null) {
                Log.m13474w("efs.flow", "sharedpreferences is null, cann't get last refresh timestamp");
            } else if (this.f15353e == null) {
                Log.m13474w("efs.flow", "sharedpreferences editor is null, cann't refresh timestamp");
            } else {
                String concat2 = "curr_time_".concat(valueOf2);
                if (Math.abs(System.currentTimeMillis() - this.f15352d.getLong(concat2, System.currentTimeMillis())) < j2) {
                    return;
                }
                for (String str3 : this.f15352d.getAll().keySet()) {
                    if (str3.startsWith(valueOf2)) {
                        this.f15353e.putLong(str3, 0L);
                    }
                }
                this.f15353e.putLong(concat2, System.currentTimeMillis());
                this.f15353e.apply();
                this.f15351c.clear();
            }
        }
    }
}
