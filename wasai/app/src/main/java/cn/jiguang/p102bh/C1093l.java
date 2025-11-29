package cn.jiguang.p102bh;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import cn.jiguang.internal.JConstants;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p099be.C1054b;
import cn.jiguang.p101bg.C1065g;
import cn.jiguang.p104bj.C1116b;
import cn.jiguang.p117g.C1192a;
import cn.jiguang.p117g.C1193b;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* renamed from: cn.jiguang.bh.l */
/* loaded from: classes.dex */
public class C1093l {

    /* renamed from: a */
    private static volatile C1093l f5789a;

    /* renamed from: b */
    private static final Object f5790b = new Object();

    /* renamed from: c */
    private long f5791c = JConstants.DAY;

    /* renamed from: d */
    private long f5792d = 1800000;

    /* renamed from: e */
    private final Map<String, Pair<LinkedHashSet<C1065g>, Long>> f5793e = new HashMap();

    /* renamed from: cn.jiguang.bh.l$a */
    /* loaded from: classes.dex */
    static class CallableC1094a implements Callable<LinkedHashSet<C1065g>> {

        /* renamed from: a */
        private String f5794a;

        /* renamed from: b */
        private C1093l f5795b;

        CallableC1094a(String str, C1093l lVar) {
            this.f5794a = str;
            this.f5795b = lVar;
        }

        /* renamed from: a */
        public LinkedHashSet<C1065g> call() {
            LinkedHashSet<C1065g> a = C1093l.m20016a(this.f5794a);
            if (a != null && a.size() > 0) {
                this.f5795b.m20013a(this.f5794a, new Pair(a, Long.valueOf(System.currentTimeMillis())));
            }
            return a;
        }
    }

    private C1093l() {
    }

    /* renamed from: a */
    private Pair<LinkedHashSet<C1065g>, Boolean> m20014a(String str, long j, long j2) {
        Pair<LinkedHashSet<C1065g>, Long> pair = this.f5793e.get(str);
        boolean z = false;
        boolean z2 = pair == null || pair.first == null || ((LinkedHashSet) pair.first).size() == 0;
        long longValue = ((Long) (z2 ? C1193b.m19325a((Context) null, C1192a.m19352e(str)) : pair.second)).longValue();
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis > longValue + j) {
            return null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (z2) {
            String str2 = (String) C1193b.m19325a((Context) null, C1192a.m19355d(str));
            if (!TextUtils.isEmpty(str2)) {
                for (String str3 : str2.split(",")) {
                    C1065g a = C1065g.m20194a(str3);
                    if (a != null && a.m20195a()) {
                        linkedHashSet.add(a);
                    }
                }
                this.f5793e.put(str, new Pair<>(linkedHashSet, Long.valueOf(System.currentTimeMillis())));
            }
        } else {
            linkedHashSet = (LinkedHashSet) pair.first;
        }
        if (linkedHashSet.isEmpty()) {
            return null;
        }
        if (currentTimeMillis > longValue + j2) {
            z = true;
        }
        return new Pair<>(linkedHashSet, Boolean.valueOf(z));
    }

    /* renamed from: a */
    public static C1093l m20018a() {
        if (f5789a == null) {
            synchronized (f5790b) {
                if (f5789a == null) {
                    f5789a = new C1093l();
                }
            }
        }
        return f5789a;
    }

    /* renamed from: a */
    public static LinkedHashSet<C1065g> m20016a(String str) {
        String[] a;
        C1086e eVar;
        AbstractC1090i a2;
        C1089h[] b;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            byte[] b2 = m20012b(str);
            C1037c.m20344c("SRVLoader", "srv host:" + str);
            LinkedHashSet<C1065g> linkedHashSet = new LinkedHashSet<>();
            try {
                a = C1092k.m20026b().m20031a();
            } catch (Throwable th) {
                C1037c.m20336h("SRVLoader", "Get default ports error with Exception:" + th);
            }
            if (!(a == null || a.length == 0)) {
                LinkedHashSet<InetAddress> linkedHashSet2 = new LinkedHashSet();
                C1116b a3 = C1116b.m19873a();
                for (String str2 : a) {
                    InetAddress a4 = a3.m19870a((Context) null, str2, 3000L, false);
                    if (a4 != null) {
                        linkedHashSet2.add(a4);
                    }
                }
                for (InetAddress inetAddress : linkedHashSet2) {
                    try {
                        eVar = new C1086e(C1097o.m20001a(null, new InetSocketAddress(inetAddress, 53), b2, System.currentTimeMillis() + 1000));
                        a2 = eVar.m20096a();
                    } catch (IOException e) {
                        C1037c.m20337g("SRVLoader", "tcp send to " + inetAddress.getHostAddress() + " err:" + e);
                    }
                    if (a2 == null) {
                        break;
                    }
                    for (C1089h hVar : eVar.m20089b(1)) {
                        if (hVar.m20052d() == a2.m20034g() && hVar.m20053c() == a2.m20036e() && hVar.m20055b().equals(a2.m20037d())) {
                            Iterator a5 = hVar.m20059a();
                            while (a5.hasNext()) {
                                C1095m mVar = (C1095m) a5.next();
                                if (mVar.m20007j() > 0) {
                                    String gVar = mVar.m20006k().toString();
                                    if (!TextUtils.isEmpty(gVar)) {
                                        if (gVar.endsWith(".")) {
                                            gVar = gVar.substring(0, gVar.length() - 1);
                                        }
                                        C1065g gVar2 = new C1065g(gVar, mVar.m20007j());
                                        if (gVar2.m20195a()) {
                                            linkedHashSet.add(gVar2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return linkedHashSet;
            }
            return linkedHashSet;
        } catch (IOException e2) {
            C1037c.m20337g("SRVLoader", "can't srv, create query:" + e2);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public void m20013a(String str, Pair<LinkedHashSet<C1065g>, Long> pair) {
        if (pair.first != null && ((LinkedHashSet) pair.first).size() > 0 && pair.second != null) {
            this.f5793e.put(str, pair);
            StringBuilder sb = new StringBuilder();
            Iterator it2 = ((LinkedHashSet) pair.first).iterator();
            while (it2.hasNext()) {
                sb.append(((C1065g) it2.next()).toString());
                sb.append(",");
            }
            sb.deleteCharAt(sb.length() - 1);
            C1193b.m19321a((Context) null, C1192a.m19355d(str).m19365a((C1192a<String>) sb.toString()), C1192a.m19352e(str).m19365a((C1192a<Long>) pair.second));
        }
    }

    /* renamed from: b */
    private static byte[] m20012b(String str) {
        return C1086e.m20092a(AbstractC1090i.m20044a(C1088g.m20074a(C1088g.m20073a(str), C1088g.f5767a), 33, 1)).m20088c(65535);
    }

    /* renamed from: a */
    public LinkedHashSet<C1065g> m20015a(String str, long j) {
        LinkedHashSet<C1065g> linkedHashSet;
        LinkedHashSet<C1065g> linkedHashSet2;
        String str2;
        StringBuilder sb;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Pair<LinkedHashSet<C1065g>, Boolean> a = m20014a(str, this.f5791c, this.f5792d);
        if (a != null) {
            linkedHashSet = (a.first == null || ((LinkedHashSet) a.first).size() <= 0) ? null : (LinkedHashSet) a.first;
            if (!((Boolean) a.second).booleanValue()) {
                return linkedHashSet;
            }
        } else {
            linkedHashSet = null;
        }
        FutureTask futureTask = new FutureTask(new CallableC1094a(str, this));
        C1054b.m20235d(futureTask, new int[0]);
        if (j == 0) {
            str2 = "SRVLoader";
            sb = new StringBuilder();
        } else {
            try {
                linkedHashSet2 = (LinkedHashSet) futureTask.get(j, TimeUnit.MILLISECONDS);
            } catch (Throwable th) {
                C1037c.m20337g("SRVLoader", "run futureTask e:" + th);
                linkedHashSet2 = null;
            }
            if (linkedHashSet2 == null || linkedHashSet2.size() <= 0) {
                str2 = "SRVLoader";
                sb = new StringBuilder();
            } else {
                C1037c.m20344c("SRVLoader", "use resolved result=" + linkedHashSet2);
                return linkedHashSet2;
            }
        }
        sb.append("use cache=");
        sb.append(linkedHashSet);
        C1037c.m20344c(str2, sb.toString());
        return linkedHashSet;
    }
}
