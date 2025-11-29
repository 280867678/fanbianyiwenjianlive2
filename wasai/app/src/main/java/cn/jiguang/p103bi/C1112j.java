package cn.jiguang.p103bi;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p101bg.C1058c;
import cn.jiguang.p105bk.C1120b;
import cn.jiguang.p107bm.AbstractC1126a;
import cn.jiguang.p107bm.C1127b;
import com.tencent.bugly.BuglyStrategy;
import java.util.HashMap;
import java.util.Map;

/* renamed from: cn.jiguang.bi.j */
/* loaded from: classes.dex */
public class C1112j {

    /* renamed from: a */
    private static volatile C1112j f5867a;

    /* renamed from: b */
    private static final Object f5868b = new Object();

    /* renamed from: e */
    private static long f5869e = 1;

    /* renamed from: d */
    private AbstractC1126a f5871d = new AbstractC1126a() { // from class: cn.jiguang.bi.j.1
        @Override // cn.jiguang.p107bm.AbstractC1126a
        /* renamed from: a */
        public void mo18996a(Message message) {
            long j = message.what - BuglyStrategy.C3872a.MAX_USERDATA_VALUE_LENGTH;
            Bundle bundle = new Bundle();
            bundle.putLong("rid", j);
            C1106h.m19962a().m19959a(JCoreManager.getAppContext(null), "tcp_a6", bundle);
        }
    };

    /* renamed from: c */
    private Map<Long, C1101d> f5870c = new HashMap();

    private C1112j() {
    }

    /* renamed from: a */
    public static C1112j m19892a() {
        if (f5867a == null) {
            synchronized (f5868b) {
                if (f5867a == null) {
                    f5867a = new C1112j();
                }
            }
        }
        return f5867a;
    }

    /* renamed from: a */
    private byte[] m19886a(Context context, C1101d dVar) {
        return C1120b.m19849a(context, dVar.f5811d, dVar.f5812e, dVar.f5813f, dVar.f5814g, 0L);
    }

    /* renamed from: b */
    public static long m19885b() {
        f5869e++;
        if (f5869e >= 2147483647L) {
            f5869e = 1L;
        }
        return f5869e;
    }

    /* renamed from: a */
    public C1101d m19891a(long j) {
        return this.f5870c.get(Long.valueOf(j));
    }

    /* renamed from: a */
    public void m19890a(Context context) {
        if (this.f5870c.isEmpty()) {
            C1037c.m20344c("TcpRequestManager", "no cache request");
            return;
        }
        for (Map.Entry<Long, C1101d> entry : this.f5870c.entrySet()) {
            if (entry.getValue().f5817j) {
                long nanoTime = System.nanoTime() - entry.getValue().f5815h;
                if (entry.getValue().f5816i - nanoTime >= 10000) {
                    entry.getValue().m19973a();
                    C1037c.m20344c("TcpRequestManager", "send again:" + entry.getValue());
                    C1106h.m19962a().m19946c().m20183d().mo19836a(m19886a(context, entry.getValue()));
                } else {
                    C1037c.m20344c("TcpRequestManager", "shoud not send again by 10000ms,hasRequestTime:" + nanoTime + ",timeout:" + entry.getValue().f5816i);
                }
            }
        }
    }

    /* renamed from: a */
    public void m19889a(Context context, long j) {
        C1101d remove = this.f5870c.remove(Long.valueOf(j));
        if (remove != null) {
            if (remove.f5817j) {
                C1127b.m19834a().m19829b((int) (j + 100000));
            }
            C1037c.m20344c("TcpRequestManager", "handle reponse :" + remove);
        }
    }

    /* renamed from: a */
    public void m19888a(Context context, long j, int i, int i2, byte[] bArr, String str) {
        long c = C1058c.m20212c(context);
        if (this.f5870c.containsKey(Long.valueOf(c))) {
            C1037c.m20336h("TcpRequestManager", "Generator same rid,not do this msg");
            return;
        }
        C1101d dVar = new C1101d(j, str, i, i2, c, 0L, bArr);
        if (C1106h.m19962a().m19940d()) {
            C1106h.m19962a().m19946c().m20183d().mo19836a(m19886a(context, dVar));
        }
        this.f5870c.put(Long.valueOf(c), dVar);
    }

    /* renamed from: a */
    public void m19887a(Context context, long j, int i, int i2, byte[] bArr, String str, long j2) {
        long j3;
        if (i == 10) {
            j3 = j;
        } else {
            long c = C1058c.m20212c(context);
            C1037c.m20344c("TcpRequestManager", "Generator new rid:" + c);
            if (this.f5870c.containsKey(Long.valueOf(c))) {
                C1037c.m20336h("TcpRequestManager", "Generator same rid,not do this msg");
                return;
            }
            j3 = c;
        }
        long j4 = j2 <= 0 ? 10000L : j2;
        C1101d dVar = new C1101d(j, str, i, i2, j3, j4, bArr);
        if (C1106h.m19962a().m19940d()) {
            C1106h.m19962a().m19946c().m20183d().mo19836a(m19886a(context, dVar));
        }
        dVar.f5815h = System.nanoTime();
        this.f5870c.put(Long.valueOf(j3), dVar);
        C1127b.m19834a().m19828b((int) (j3 + 100000), j4, this.f5871d);
    }

    /* renamed from: b */
    public void m19884b(Context context, long j) {
        C1101d remove = this.f5870c.remove(Long.valueOf(j));
        if (remove == null) {
            C1037c.m20337g("TcpRequestManager", "not found requst by rid:" + j);
            return;
        }
        C1037c.m20344c("TcpRequestManager", "request time out:" + remove);
        C1099b.m19994a().m19989a(context, remove.f5810c, remove.f5809b, remove.f5811d);
    }
}
