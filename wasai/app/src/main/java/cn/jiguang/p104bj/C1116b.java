package cn.jiguang.p104bj;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p099be.C1054b;
import cn.jiguang.p116f.C1189g;
import cn.jiguang.p117g.C1192a;
import cn.jiguang.p117g.C1193b;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* renamed from: cn.jiguang.bj.b */
/* loaded from: classes.dex */
public class C1116b {

    /* renamed from: a */
    private static volatile C1116b f5878a;

    /* renamed from: b */
    private static final Object f5879b = new Object();

    /* renamed from: c */
    private long f5880c = 36000000;

    /* renamed from: d */
    private long f5881d = 900000;

    /* renamed from: e */
    private final Map<String, Pair<InetAddress[], Long>> f5882e = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.jiguang.bj.b$a */
    /* loaded from: classes.dex */
    public static class CallableC1117a implements Callable<InetAddress[]> {

        /* renamed from: a */
        private Context f5883a;

        /* renamed from: b */
        private String f5884b;

        /* renamed from: c */
        private C1116b f5885c;

        CallableC1117a(Context context, String str, C1116b bVar) {
            this.f5883a = context;
            this.f5884b = str;
            this.f5885c = bVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x0054  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.net.InetAddress[] call() {
            /*
                Method dump skipped, instructions count: 234
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p104bj.C1116b.CallableC1117a.call():java.net.InetAddress[]");
        }
    }

    private C1116b() {
    }

    /* renamed from: a */
    private Pair<InetAddress[], Boolean> m19871a(Context context, String str, long j, long j2) {
        InetAddress[] inetAddressArr;
        Pair<InetAddress[], Long> pair = this.f5882e.get(str);
        boolean z = false;
        boolean z2 = pair == null || pair.first == null;
        long longValue = ((Long) (z2 ? C1193b.m19325a(context, C1192a.m19358c(str)) : pair.second)).longValue();
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis > longValue + j) {
            return null;
        }
        if (z2) {
            inetAddressArr = m19872a(context, str);
            if (inetAddressArr != null) {
                this.f5882e.put(str, new Pair<>(inetAddressArr, Long.valueOf(longValue)));
            }
        } else {
            inetAddressArr = (InetAddress[]) pair.first;
        }
        if (inetAddressArr == null) {
            return null;
        }
        if (currentTimeMillis > longValue + j2) {
            z = true;
        }
        return new Pair<>(inetAddressArr, Boolean.valueOf(z));
    }

    /* renamed from: a */
    public static C1116b m19873a() {
        if (f5878a == null) {
            synchronized (f5879b) {
                if (f5878a == null) {
                    f5878a = new C1116b();
                }
            }
        }
        return f5878a;
    }

    /* renamed from: a */
    private InetAddress m19868a(String str) {
        if (C1189g.m19413f(str) || C1189g.m19412g(str)) {
            try {
                return InetAddress.getByName(str);
            } catch (UnknownHostException e) {
                C1037c.m20337g("DNSLoader", "dns resolve failed:" + e);
            }
        }
        return null;
    }

    /* renamed from: a */
    private InetAddress[] m19872a(Context context, String str) {
        String str2 = (String) C1193b.m19325a(context, C1192a.m19361b(str));
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        String[] split = str2.split(",");
        LinkedList linkedList = new LinkedList();
        for (String str3 : split) {
            InetAddress a = m19868a(str3);
            if (a != null) {
                linkedList.add(a);
            }
        }
        if (linkedList.isEmpty()) {
            return null;
        }
        return (InetAddress[]) linkedList.toArray(new InetAddress[0]);
    }

    /* renamed from: a */
    public InetAddress m19870a(Context context, String str, long j, boolean z) {
        InetAddress[] b = m19867b(context, str, j, z);
        if (b == null || b.length <= 0) {
            return null;
        }
        return b[0];
    }

    /* renamed from: b */
    public InetAddress[] m19867b(Context context, String str, long j, boolean z) {
        InetAddress[] inetAddressArr;
        InetAddress[] inetAddressArr2;
        String str2;
        StringBuilder sb;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        InetAddress a = m19868a(str);
        if (a != null) {
            return new InetAddress[]{a};
        }
        Pair<InetAddress[], Boolean> a2 = m19871a(context, str, this.f5880c, this.f5881d);
        if (a2 != null) {
            inetAddressArr = a2.first != null ? (InetAddress[]) a2.first : null;
            if (!((Boolean) a2.second).booleanValue()) {
                if (z) {
                    C1054b.m20235d(new FutureTask(new CallableC1117a(context, str, this)), new int[0]);
                }
                str2 = "DNSLoader";
                sb = new StringBuilder();
                sb.append("use cache=");
                sb.append(Arrays.toString(inetAddressArr));
                C1037c.m20344c(str2, sb.toString());
                return inetAddressArr;
            }
        } else {
            inetAddressArr = null;
        }
        FutureTask futureTask = new FutureTask(new CallableC1117a(context, str, this));
        C1054b.m20235d(futureTask, new int[0]);
        if (j == 0) {
            str2 = "DNSLoader";
            sb = new StringBuilder();
        } else {
            try {
                C1037c.m20344c("DNSLoader", "waiting dns for " + str);
                inetAddressArr2 = (InetAddress[]) futureTask.get(j, TimeUnit.MILLISECONDS);
            } catch (Throwable th) {
                C1037c.m20337g("DNSLoader", "run futureTask e:" + th);
                inetAddressArr2 = null;
            }
            if (inetAddressArr2 != null) {
                C1037c.m20344c("DNSLoader", "use resolved result=" + Arrays.toString(inetAddressArr2));
                return inetAddressArr2;
            }
            str2 = "DNSLoader";
            sb = new StringBuilder();
        }
        sb.append("use cache=");
        sb.append(Arrays.toString(inetAddressArr));
        C1037c.m20344c(str2, sb.toString());
        return inetAddressArr;
    }
}
