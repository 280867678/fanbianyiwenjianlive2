package cn.jiguang.p119i;

import android.annotation.TargetApi;
import android.util.ArrayMap;
import cn.jiguang.internal.JConstants;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p129s.C1242a;
import com.huawei.hms.framework.common.ExceptionCode;
import com.p416ut.device.AidConstants;
import io.agora.rtc.internal.RtcEngineEvent;
import java.util.ArrayList;
import java.util.Date;
import java.util.Map;

@TargetApi(19)
/* renamed from: cn.jiguang.i.a */
/* loaded from: classes.dex */
public class C1199a {

    /* renamed from: c */
    private static Map<String, Integer> f6151c = new ArrayMap();

    /* renamed from: d */
    private static Map<Integer, Boolean> f6152d = new ArrayMap();

    /* renamed from: e */
    private static ArrayList<Integer> f6153e = new ArrayList<>();

    /* renamed from: f */
    private static Map<Integer, Integer[]> f6154f = new ArrayMap();

    /* renamed from: g */
    private static C1199a f6155g = null;

    /* renamed from: a */
    public ArrayList<String[]> f6156a;

    /* renamed from: b */
    private Map<Integer, C1242a> f6157b;

    static {
        f6151c.put("JDevice", Integer.valueOf((int) AidConstants.EVENT_REQUEST_STARTED));
        f6151c.put("JAppAll", 1100);
        f6151c.put("JAppMovement", Integer.valueOf((int) RtcEngineEvent.EvtType.EVT_TRANSPORT_QUALITY));
        f6151c.put("JAppSdk", Integer.valueOf((int) ExceptionCode.CRASH_EXCEPTION));
        f6151c.put("JAppRunning", 1102);
        f6151c.put("JDeviceBattery", 1200);
        f6151c.put("JLocation", 1500);
        f6151c.put("JLocationv2", 1500);
        f6151c.put("JArp", 1600);
        f6151c.put("JDeviceIds", 1900);
        f6151c.put("CopyManager", 1400);
        f6151c.put("JBt", 1450);
        f6151c.put("JAppActive", 1104);
        f6153e.add(1800);
        f6154f.put(1022, new Integer[]{1023, 1024, 1025});
    }

    private C1199a() {
    }

    /* renamed from: a */
    private long m19300a(Date date) {
        if (date == null) {
            return 0L;
        }
        Date date2 = new Date();
        date2.setHours(date.getHours());
        date2.setMinutes(date.getMinutes());
        date2.setSeconds(date.getSeconds());
        return (date2.getTime() / 1000) * 1000;
    }

    /* renamed from: a */
    public static C1199a m19304a() {
        if (f6155g == null) {
            synchronized (C1199a.class) {
                if (f6155g == null) {
                    f6155g = new C1199a();
                }
                f6155g.f6156a = new ArrayList<>();
                f6155g.f6157b = new ArrayMap();
            }
        }
        return f6155g;
    }

    /* renamed from: a */
    public void m19302a(C1242a aVar) {
        int a;
        try {
            if (this.f6157b == null) {
                this.f6157b = new ArrayMap();
            }
            if (aVar != null && !this.f6157b.containsKey(Integer.valueOf(aVar.m19041a()))) {
                this.f6157b.put(Integer.valueOf(aVar.m19041a()), aVar);
            }
            if (aVar != null && aVar.m19041a() < 2000 && (a = (aVar.m19041a() / 100) * 100) != 1100 && a != 1450 && !this.f6157b.containsKey(Integer.valueOf(a))) {
                C1242a aVar2 = new C1242a();
                aVar2.m19040a(a);
                aVar2.m19039a(true);
                aVar2.m19037b(aVar.m19036c());
                aVar2.m19033d(aVar.m19032e());
                aVar2.m19035c(aVar.m19034d());
                aVar2.m19031e(aVar.m19030f());
                this.f6157b.put(Integer.valueOf(a), aVar2);
            }
        } catch (Throwable th) {
            C0972a.m20675e("JDataConfigManager", "addConfig failed :" + th);
        }
    }

    /* renamed from: a */
    public synchronized void m19301a(String str) {
        try {
            if (f6151c != null) {
                Integer num = f6151c.get(str);
                if (!(f6152d == null || num == null || f6152d.containsKey(num))) {
                    C0972a.m20678b("JDataConfigManager", "mark first collect delay :" + str + ":" + num);
                    f6152d.put(num, true);
                }
            }
        } catch (Throwable th) {
            C0972a.m20675e("JDataConfigManager", "mark first collect delay failed :" + th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f8  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m19303a(int r13) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p119i.C1199a.m19303a(int):boolean");
    }

    /* renamed from: b */
    public synchronized int m19298b(int i) {
        C1242a aVar;
        try {
        } catch (Throwable th) {
            C0972a.m20675e("JDataConfigManager", "get clt delay  failed :" + th);
        }
        if (f6152d != null && f6152d.containsKey(Integer.valueOf(i))) {
            return 0;
        }
        if (!(this.f6157b == null || !this.f6157b.containsKey(Integer.valueOf(i)) || (aVar = this.f6157b.get(Integer.valueOf(i))) == null)) {
            return aVar.m19036c() * AidConstants.EVENT_REQUEST_STARTED;
        }
        return 0;
    }

    /* renamed from: b */
    public long m19297b(String str) {
        C1242a aVar;
        try {
            if (f6151c == null) {
                return JConstants.DAY;
            }
            Integer num = f6151c.get(str);
            return (this.f6157b == null || num == null || !this.f6157b.containsKey(num) || (aVar = this.f6157b.get(num)) == null) ? JConstants.DAY : aVar.m19032e() * 60 * AidConstants.EVENT_REQUEST_STARTED;
        } catch (Throwable th) {
            C0972a.m20675e("JDataConfigManager", "get clt interval  failed :" + th);
            return JConstants.DAY;
        }
    }

    /* renamed from: b */
    public void m19299b() {
        this.f6156a = new ArrayList<>();
        this.f6157b = new ArrayMap();
    }

    /* renamed from: c */
    public long m19296c(String str) {
        C1242a aVar;
        try {
            if (f6151c == null) {
                return JConstants.DAY;
            }
            Integer num = f6151c.get(str);
            return (this.f6157b == null || num == null || !this.f6157b.containsKey(num) || (aVar = this.f6157b.get(num)) == null) ? JConstants.DAY : aVar.m19030f() * 60 * AidConstants.EVENT_REQUEST_STARTED;
        } catch (Throwable th) {
            C0972a.m20675e("JDataConfigManager", "get rpt interval  failed :" + th);
            return JConstants.DAY;
        }
    }
}
