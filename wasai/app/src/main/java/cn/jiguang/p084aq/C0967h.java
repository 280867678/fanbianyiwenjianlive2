package cn.jiguang.p084aq;

import android.content.Context;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p125o.C1232d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* renamed from: cn.jiguang.aq.h */
/* loaded from: classes.dex */
public class C0967h {

    /* renamed from: b */
    private static String f5364b = "WifiHelper";

    /* renamed from: a */
    protected int f5365a;

    /* renamed from: c */
    private C0965f f5366c;

    /* renamed from: d */
    private Comparator<ScanResult> f5367d;

    /* renamed from: e */
    private Comparator<Long> f5368e;

    /* renamed from: f */
    private C0966g<Long> f5369f;

    /* renamed from: g */
    private List<ScanResult> f5370g;

    /* renamed from: h */
    private WifiManager f5371h;

    /* renamed from: i */
    private Context f5372i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.jiguang.aq.h$a */
    /* loaded from: classes.dex */
    public class C0968a implements Comparator<Long> {
        C0968a() {
        }

        /* renamed from: a */
        public int compare(Long l, Long l2) {
            if (l.longValue() == l2.longValue()) {
                return 0;
            }
            return l.longValue() > l2.longValue() ? 1 : -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.jiguang.aq.h$b */
    /* loaded from: classes.dex */
    public class C0969b implements Comparator<ScanResult> {
        C0969b() {
        }

        /* renamed from: a */
        public int compare(ScanResult scanResult, ScanResult scanResult2) {
            return scanResult2.level - scanResult.level;
        }
    }

    public C0967h(Context context) {
        this.f5372i = context;
        m20687b();
    }

    /* renamed from: b */
    private void m20687b() {
        this.f5370g = new ArrayList();
        this.f5367d = new C0969b();
        this.f5368e = new C0968a();
        this.f5369f = new C0966g<>(this.f5368e);
        this.f5365a = 101;
        this.f5371h = (WifiManager) this.f5372i.getSystemService("wifi");
        if (C0961c.f5349o == null) {
            C0961c.f5349o = new ArrayList<>();
        } else if (!C0961c.f5349o.isEmpty()) {
            Collections.sort(C0961c.f5349o, this.f5368e);
        }
    }

    /* renamed from: b */
    private void m20686b(List<ScanResult> list) {
        List<Long> a;
        try {
            ArrayList arrayList = new ArrayList();
            if (!(list == null || list.size() == 0)) {
                Collections.sort(list, this.f5367d);
                int i = 0;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    ScanResult scanResult = list.get(i2);
                    if (scanResult != null) {
                        long parseLong = Long.parseLong(scanResult.BSSID.replaceAll(":", ""), 16);
                        if (parseLong != 0 && scanResult.level > C0961c.f5342h && !arrayList.contains(Long.valueOf(parseLong))) {
                            if (i >= C0961c.f5341g) {
                                break;
                            }
                            arrayList.add(Long.valueOf(parseLong));
                            this.f5370g.add(scanResult);
                            i++;
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    Collections.sort(arrayList, this.f5368e);
                    if (!C0961c.f5349o.isEmpty() && (a = this.f5369f.m20691a(arrayList, C0961c.f5349o)) != null && !a.isEmpty() && ((int) (((arrayList.size() - a.size()) / arrayList.size()) * 100.0d)) < C0961c.f5343i) {
                        m20685c();
                        return;
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                m20688a(arrayList);
            }
            this.f5366c.m20702a(this.f5370g);
        } catch (Throwable th) {
            String str = f5364b;
            C0972a.m20678b(str, "" + th);
        }
        this.f5365a = 101;
    }

    /* renamed from: c */
    private void m20685c() {
        try {
            this.f5370g.clear();
            C0972a.m20678b(f5364b, "clearWifiData ");
        } catch (Throwable th) {
            String str = f5364b;
            C0972a.m20678b(str, "" + th);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m20690a() {
        try {
            if (C0961c.f5335a && this.f5365a == 101) {
                boolean b = C0962d.m20715a().m20712b();
                boolean z = false;
                if (this.f5372i != null) {
                    z = C1232d.m19125a(this.f5372i, "android.permission.ACCESS_WIFI_STATE");
                }
                String str = f5364b;
                C0972a.m20678b(str, "doSample checkSafeStatus = " + b + "  , wifi permission:" + z);
                if (!b || !z) {
                    this.f5365a = 101;
                    return;
                }
                this.f5370g.clear();
                this.f5365a = 100;
                m20686b(this.f5371h.getScanResults());
            }
        } catch (Throwable th) {
            String str2 = f5364b;
            C0972a.m20675e(str2, "[WifiHelper] startScan error:" + th);
        }
    }

    /* renamed from: a */
    public void m20689a(C0965f fVar) {
        this.f5366c = fVar;
    }

    /* renamed from: a */
    public void m20688a(List<Long> list) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    C0961c.f5349o.clear();
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < list.size(); i++) {
                        long longValue = list.get(i).longValue();
                        C0961c.f5349o.add(Long.valueOf(longValue));
                        sb.append(longValue);
                        if (i < list.size() - 1) {
                            sb.append(",");
                        }
                    }
                }
            } catch (Throwable th) {
                String str = f5364b;
                C0972a.m20678b(str, "" + th);
            }
        }
    }
}
