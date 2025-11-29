package cn.jiguang.p121k;

import android.content.Context;
import android.net.TrafficStats;
import android.os.Build;
import android.text.TextUtils;
import cn.jiguang.common.app.entity.C1160a;
import cn.jiguang.common.app.entity.C1162c;
import cn.jiguang.common.app.entity.C1163d;
import cn.jiguang.common.app.helper.C1169c;
import cn.jiguang.p085ar.C0972a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* renamed from: cn.jiguang.k.c */
/* loaded from: classes.dex */
public class C1213c extends C1211a {

    /* renamed from: a */
    private static String f6197a = "/proc/uid_stat";

    /* renamed from: b */
    private static String f6198b = "tcp_rcv";

    /* renamed from: c */
    private static String f6199c = "tcp_snd";

    /* renamed from: a */
    private int m19275a(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 128).applicationInfo.uid;
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* renamed from: a */
    private long m19274a(List<C1162c> list, String str) {
        long j = 0;
        if (list != null && !list.isEmpty()) {
            for (C1162c cVar : list) {
                try {
                    if (!TextUtils.isEmpty(cVar.f6028d) && cVar.f6028d.contains(str) && cVar.f6031g > j) {
                        j = cVar.f6031g;
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return j;
    }

    /* renamed from: b */
    private List<C1163d> m19273b(Context context, List<String> list) {
        ArrayList arrayList = new ArrayList();
        List<C1162c> a = C1169c.m19605a(1);
        for (String str : list) {
            long a2 = m19274a(a, str);
            if (a2 > 0) {
                C1163d dVar = new C1163d();
                dVar.f6048c = str;
                dVar.f6051f = a2;
                arrayList.add(dVar);
            } else {
                int a3 = m19275a(context, str);
                if (a3 != 0) {
                    long uidRxBytes = TrafficStats.getUidRxBytes(a3);
                    long uidTxBytes = TrafficStats.getUidTxBytes(a3);
                    if (uidRxBytes > 0 && uidTxBytes > 0) {
                        C1163d dVar2 = new C1163d();
                        dVar2.f6048c = str;
                        dVar2.f6046a = a3;
                        dVar2.f6049d = uidRxBytes;
                        dVar2.f6050e = uidTxBytes;
                        arrayList.add(dVar2);
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // cn.jiguang.p121k.C1211a
    /* renamed from: a */
    public HashMap<String, C1160a> mo19271a(Context context, List<String> list) {
        C1160a aVar;
        HashMap<String, C1160a> hashMap = new HashMap<>();
        if (!(context == null || list == null)) {
            try {
            } catch (Throwable th) {
                C0972a.m20675e("CollectByTrafficUsage", "get app traffic usage data failed, " + th.getMessage());
            }
            if (!list.isEmpty()) {
                C0972a.m20678b("CollectByTrafficUsage", "start collect active data by traffic usage, package size: " + list.size());
                List<C1163d> b = m19273b(context, list);
                if (b.isEmpty()) {
                    C0972a.m20678b("CollectByTrafficUsage", "no traffic usage, os_version: " + Build.VERSION.SDK_INT);
                    return hashMap;
                }
                for (C1163d dVar : b) {
                    if (!hashMap.containsKey(dVar.f6048c) || (aVar = hashMap.get(dVar.f6048c)) == null || aVar.f6016d.isEmpty() || aVar.f6016d.get(0).longValue() < dVar.f6051f) {
                        if (dVar.f6049d > 0 || dVar.f6050e > 0 || dVar.f6051f > 0) {
                            C1160a aVar2 = new C1160a();
                            aVar2.f6013a = dVar.f6048c;
                            aVar2.f6018f.add(Long.valueOf(dVar.f6049d + dVar.f6050e));
                            aVar2.f6016d.add(Long.valueOf(dVar.f6051f));
                            hashMap.put(dVar.f6048c, aVar2);
                        }
                    }
                }
                C0972a.m20678b("CollectByTrafficUsage", "collect app active data by traffic usage, size: " + hashMap.size());
                return hashMap;
            }
        }
        C0972a.m20675e("CollectByTrafficUsage", "exception error, null is occur");
        return hashMap;
    }
}
