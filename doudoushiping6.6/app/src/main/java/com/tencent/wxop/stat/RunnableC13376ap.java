package com.tencent.wxop.stat;

import android.content.Context;
import com.alipay.sdk.util.C2794j;
import com.tencent.bugly.BuglyStrategy;
import com.tencent.wxop.stat.common.StatLogger;
import com.tencent.wxop.stat.event.C13421i;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;

/* renamed from: com.tencent.wxop.stat.ap */
/* loaded from: classes5.dex */
class RunnableC13376ap implements Runnable {

    /* renamed from: a */
    private Context f46788a;

    /* renamed from: b */
    private Map<String, Integer> f46789b;

    /* renamed from: c */
    private StatSpecifyReportedInfo f46790c;

    public RunnableC13376ap(Context context, Map<String, Integer> map, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        this.f46788a = null;
        this.f46789b = null;
        this.f46790c = null;
        this.f46788a = context;
        this.f46790c = statSpecifyReportedInfo;
        if (map != null) {
            this.f46789b = map;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private NetworkMonitor m26336a(String str, int i) {
        int i2;
        StatLogger statLogger;
        StatLogger statLogger2;
        StatLogger statLogger3;
        StatLogger statLogger4;
        StatLogger statLogger5;
        NetworkMonitor networkMonitor = new NetworkMonitor();
        Socket socket = new Socket();
        try {
            try {
                networkMonitor.setDomain(str);
                networkMonitor.setPort(i);
                long currentTimeMillis = System.currentTimeMillis();
                InetSocketAddress inetSocketAddress = new InetSocketAddress(str, i);
                socket.connect(inetSocketAddress, BuglyStrategy.C12196a.MAX_USERDATA_VALUE_LENGTH);
                networkMonitor.setMillisecondsConsume(System.currentTimeMillis() - currentTimeMillis);
                networkMonitor.setRemoteIp(inetSocketAddress.getAddress().getHostAddress());
                socket.close();
                try {
                    socket.close();
                } catch (Throwable th) {
                    statLogger5 = StatServiceImpl.f46738q;
                    statLogger5.m26286e(th);
                }
                i2 = 0;
                socket = socket;
            } catch (Throwable th2) {
                try {
                    socket.close();
                } catch (Throwable th3) {
                    statLogger4 = StatServiceImpl.f46738q;
                    statLogger4.m26286e(th3);
                }
                throw th2;
            }
        } catch (IOException e) {
            statLogger = StatServiceImpl.f46738q;
            statLogger.m26286e((Throwable) e);
            try {
                socket.close();
                statLogger2 = socket;
            } catch (Throwable th4) {
                statLogger3 = StatServiceImpl.f46738q;
                statLogger3.m26286e(th4);
                statLogger2 = statLogger3;
            }
            i2 = -1;
            socket = statLogger2;
        }
        networkMonitor.setStatusCode(i2);
        return networkMonitor;
    }

    /* renamed from: a */
    private Map<String, Integer> m26337a() {
        String str;
        StatLogger statLogger;
        HashMap hashMap = new HashMap();
        String a = StatConfig.m26390a("__MTA_TEST_SPEED__", (String) null);
        if (!(a == null || a.trim().length() == 0)) {
            for (String str2 : a.split(C2794j.f5764b)) {
                String[] split = str2.split(C16737c.f52602r);
                if (!(split == null || split.length != 2 || (str = split[0]) == null || str.trim().length() == 0)) {
                    try {
                        hashMap.put(str, Integer.valueOf(Integer.valueOf(split[1]).intValue()));
                    } catch (NumberFormatException e) {
                        statLogger = StatServiceImpl.f46738q;
                        statLogger.m26286e((Throwable) e);
                    }
                }
            }
        }
        return hashMap;
    }

    @Override // java.lang.Runnable
    public void run() {
        StatLogger statLogger;
        StatLogger statLogger2;
        StatLogger statLogger3;
        String str;
        try {
            if (this.f46789b == null) {
                this.f46789b = m26337a();
            }
            if (!(this.f46789b == null || this.f46789b.size() == 0)) {
                JSONArray jSONArray = new JSONArray();
                for (Map.Entry<String, Integer> entry : this.f46789b.entrySet()) {
                    String key = entry.getKey();
                    if (!(key == null || key.length() == 0)) {
                        if (entry.getValue() == null) {
                            statLogger3 = StatServiceImpl.f46738q;
                            str = "port is null for " + key;
                            statLogger3.m26283w(str);
                        } else {
                            jSONArray.put(m26336a(entry.getKey(), entry.getValue().intValue()).toJSONObject());
                        }
                    }
                    statLogger3 = StatServiceImpl.f46738q;
                    str = "empty domain name.";
                    statLogger3.m26283w(str);
                }
                if (jSONArray.length() != 0) {
                    C13421i iVar = new C13421i(this.f46788a, StatServiceImpl.m26375a(this.f46788a, false, this.f46790c), this.f46790c);
                    iVar.m26173a(jSONArray.toString());
                    new C13377aq(iVar).m26335a();
                    return;
                }
                return;
            }
            statLogger2 = StatServiceImpl.f46738q;
            statLogger2.m26285i("empty domain list.");
        } catch (Throwable th) {
            statLogger = StatServiceImpl.f46738q;
            statLogger.m26286e(th);
        }
    }
}
