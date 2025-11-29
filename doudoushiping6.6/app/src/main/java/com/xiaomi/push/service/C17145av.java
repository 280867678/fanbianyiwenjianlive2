package com.xiaomi.push.service;

import android.content.Context;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import com.one.cucumber.constants.AbstractC8888a;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.service.XMPushService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.xiaomi.push.service.av */
/* loaded from: classes5.dex */
public class C17145av {

    /* renamed from: a */
    private static C17145av f54613a;

    /* renamed from: b */
    private ConcurrentHashMap<String, HashMap<String, C17147b>> f54614b = new ConcurrentHashMap<>();

    /* renamed from: c */
    private List<AbstractC17146a> f54615c = new ArrayList();

    /* renamed from: com.xiaomi.push.service.av$a */
    /* loaded from: classes5.dex */
    public interface AbstractC17146a {
        /* renamed from: a */
        void mo19369a();
    }

    /* renamed from: com.xiaomi.push.service.av$b */
    /* loaded from: classes5.dex */
    public static class C17147b {

        /* renamed from: a */
        public String f54616a;

        /* renamed from: b */
        public String f54617b;

        /* renamed from: c */
        public String f54618c;

        /* renamed from: d */
        public String f54619d;

        /* renamed from: e */
        public boolean f54620e;

        /* renamed from: f */
        public String f54621f;

        /* renamed from: g */
        public String f54622g;

        /* renamed from: h */
        public String f54623h;

        /* renamed from: i */
        public String f54624i;

        /* renamed from: j */
        public String f54625j;

        /* renamed from: k */
        public C17167bi f54626k;

        /* renamed from: l */
        public Context f54627l;

        /* renamed from: o */
        Messenger f54630o;

        /* renamed from: t */
        private XMPushService f54635t;

        /* renamed from: m */
        EnumC17151c f54628m = EnumC17151c.unbind;

        /* renamed from: r */
        private int f54633r = 0;

        /* renamed from: s */
        private List<AbstractC17148a> f54634s = new ArrayList();

        /* renamed from: n */
        EnumC17151c f54629n = null;

        /* renamed from: u */
        private boolean f54636u = false;

        /* renamed from: v */
        private XMPushService.C17103b f54637v = new XMPushService.C17103b(this);

        /* renamed from: p */
        IBinder.DeathRecipient f54631p = null;

        /* renamed from: q */
        final C17149b f54632q = new C17149b();

        /* renamed from: com.xiaomi.push.service.av$b$a */
        /* loaded from: classes5.dex */
        public interface AbstractC17148a {
            /* renamed from: a */
            void mo19077a(EnumC17151c cVar, EnumC17151c cVar2, int i);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.xiaomi.push.service.av$b$b */
        /* loaded from: classes5.dex */
        public class C17149b extends XMPushService.AbstractC17110i {

            /* renamed from: a */
            int f54638a;

            /* renamed from: b */
            int f54639b;

            /* renamed from: c */
            String f54640c;

            /* renamed from: d */
            String f54641d;

            public C17149b() {
                super(0);
            }

            /* renamed from: a */
            public XMPushService.AbstractC17110i m19379a(int i, int i2, String str, String str2) {
                this.f54638a = i;
                this.f54639b = i2;
                this.f54641d = str2;
                this.f54640c = str;
                return this;
            }

            @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
            /* renamed from: a */
            public void mo19076a() {
                if (C17147b.this.m19392a(this.f54638a, this.f54639b, this.f54641d)) {
                    C17147b.this.m19391a(this.f54638a, this.f54639b, this.f54640c, this.f54641d);
                    return;
                }
                AbstractC16662c.m22018b(" ignore notify client :" + C17147b.this.f54623h);
            }

            @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
            /* renamed from: b */
            public String mo19075b() {
                return "notify job";
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.xiaomi.push.service.av$b$c */
        /* loaded from: classes5.dex */
        public class C17150c implements IBinder.DeathRecipient {

            /* renamed from: a */
            final C17147b f54643a;

            /* renamed from: b */
            final Messenger f54644b;

            C17150c(C17147b bVar, Messenger messenger) {
                this.f54643a = bVar;
                this.f54644b = messenger;
            }

            @Override // android.os.IBinder.DeathRecipient
            public void binderDied() {
                AbstractC16662c.m22018b("peer died, chid = " + this.f54643a.f54623h);
                C17147b.this.f54635t.m19572a(new C17226y(this, 0), 0L);
                if (AbstractC8888a.f28879i.equals(this.f54643a.f54623h) && "com.xiaomi.xmsf".equals(C17147b.this.f54635t.getPackageName())) {
                    C17147b.this.f54635t.m19572a(new C17227z(this, 0), 60000L);
                }
            }
        }

        public C17147b() {
        }

        public C17147b(XMPushService xMPushService) {
            this.f54635t = xMPushService;
            m19389a(new C17225x(this));
        }

        /* renamed from: a */
        public static String m19384a(String str) {
            int lastIndexOf;
            return (!TextUtils.isEmpty(str) && (lastIndexOf = str.lastIndexOf("/")) != -1) ? str.substring(lastIndexOf + 1) : "";
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m19391a(int i, int i2, String str, String str2) {
            EnumC17151c cVar = this.f54628m;
            this.f54629n = cVar;
            if (i == 2) {
                this.f54626k.m19363a(this.f54627l, this, i2);
            } else if (i == 3) {
                this.f54626k.m19362a(this.f54627l, this, str2, str);
            } else if (i == 1) {
                boolean z = cVar == EnumC17151c.binded;
                if (!z && "wait".equals(str2)) {
                    this.f54633r++;
                } else if (z) {
                    this.f54633r = 0;
                    if (this.f54630o != null) {
                        try {
                            this.f54630o.send(Message.obtain(null, 16, this.f54635t.f54469b));
                        } catch (RemoteException unused) {
                        }
                    }
                }
                this.f54626k.m19361a(this.f54635t, this, z, i2, str);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public boolean m19392a(int i, int i2, String str) {
            boolean z;
            StringBuilder sb;
            String str2;
            EnumC17151c cVar = this.f54629n;
            if (cVar == null || !(z = this.f54636u)) {
                return true;
            }
            if (cVar == this.f54628m) {
                sb = new StringBuilder();
                str2 = " status recovered, don't notify client:";
            } else if (this.f54630o == null || !z) {
                sb = new StringBuilder();
                str2 = "peer died, ignore notify ";
            } else {
                AbstractC16662c.m22018b("Peer alive notify status to client:" + this.f54623h);
                return true;
            }
            sb.append(str2);
            sb.append(this.f54623h);
            AbstractC16662c.m22018b(sb.toString());
            return false;
        }

        /* renamed from: b */
        private boolean m19382b(int i, int i2, String str) {
            if (i == 1) {
                return this.f54628m != EnumC17151c.binded && this.f54635t.m19540f() && i2 != 21 && (i2 != 7 || !"wait".equals(str));
            }
            if (i == 2) {
                return this.f54635t.m19540f();
            }
            if (i != 3) {
                return false;
            }
            return !"wait".equals(str);
        }

        /* renamed from: a */
        public String m19393a(int i) {
            return i != 1 ? i != 2 ? i != 3 ? "unknown" : "KICK" : "CLOSE" : "OPEN";
        }

        /* renamed from: a */
        void m19394a() {
            try {
                Messenger messenger = this.f54630o;
                if (!(messenger == null || this.f54631p == null)) {
                    messenger.getBinder().unlinkToDeath(this.f54631p, 0);
                }
            } catch (Exception unused) {
            }
            this.f54629n = null;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void m19390a(Messenger messenger) {
            m19394a();
            try {
                if (messenger != null) {
                    this.f54630o = messenger;
                    this.f54636u = true;
                    this.f54631p = new C17150c(this, messenger);
                    messenger.getBinder().linkToDeath(this.f54631p, 0);
                } else {
                    AbstractC16662c.m22018b("peer linked with old sdk chid = " + this.f54623h);
                }
            } catch (Exception e) {
                AbstractC16662c.m22018b("peer linkToDeath err: " + e.getMessage());
                this.f54630o = null;
                this.f54636u = false;
            }
        }

        /* renamed from: a */
        public void m19389a(AbstractC17148a aVar) {
            synchronized (this.f54634s) {
                this.f54634s.add(aVar);
            }
        }

        /* renamed from: a */
        public void m19385a(EnumC17151c cVar, int i, int i2, String str, String str2) {
            boolean z;
            synchronized (this.f54634s) {
                for (AbstractC17148a aVar : this.f54634s) {
                    aVar.mo19077a(this.f54628m, cVar, i2);
                }
            }
            EnumC17151c cVar2 = this.f54628m;
            int i3 = 0;
            if (cVar2 != cVar) {
                AbstractC16662c.m22023a(String.format("update the client %7$s status. %1$s->%2$s %3$s %4$s %5$s %6$s", cVar2, cVar, m19393a(i), AbstractC17120aa.m19477a(i2), str, str2, this.f54623h));
                this.f54628m = cVar;
            }
            if (this.f54626k == null) {
                AbstractC16662c.m22013d("status changed while the client dispatcher is missing");
            } else if (cVar != EnumC17151c.binding) {
                if (this.f54629n != null && (z = this.f54636u)) {
                    i3 = (this.f54630o == null || !z) ? 10100 : 1000;
                }
                this.f54635t.m19554b(this.f54632q);
                if (m19382b(i, i2, str2)) {
                    m19391a(i, i2, str, str2);
                } else {
                    this.f54635t.m19572a(this.f54632q.m19379a(i, i2, str, str2), i3);
                }
            }
        }

        /* renamed from: b */
        public long m19383b() {
            return (((long) ((Math.random() * 20.0d) - 10.0d)) + ((this.f54633r + 1) * 15)) * 1000;
        }

        /* renamed from: b */
        public void m19381b(AbstractC17148a aVar) {
            synchronized (this.f54634s) {
                this.f54634s.remove(aVar);
            }
        }
    }

    /* renamed from: com.xiaomi.push.service.av$c */
    /* loaded from: classes5.dex */
    public enum EnumC17151c {
        unbind,
        binding,
        binded
    }

    private C17145av() {
    }

    /* renamed from: a */
    public static synchronized C17145av m19409a() {
        C17145av avVar;
        synchronized (C17145av.class) {
            if (f54613a == null) {
                f54613a = new C17145av();
            }
            avVar = f54613a;
        }
        return avVar;
    }

    /* renamed from: d */
    private String m19396d(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int indexOf = str.indexOf("@");
        return indexOf > 0 ? str.substring(0, indexOf) : str;
    }

    /* renamed from: a */
    public synchronized void m19408a(Context context) {
        for (HashMap<String, C17147b> hashMap : this.f54614b.values()) {
            for (C17147b bVar : hashMap.values()) {
                bVar.m19385a(EnumC17151c.unbind, 1, 3, (String) null, (String) null);
            }
        }
    }

    /* renamed from: a */
    public synchronized void m19407a(Context context, int i) {
        for (HashMap<String, C17147b> hashMap : this.f54614b.values()) {
            for (C17147b bVar : hashMap.values()) {
                bVar.m19385a(EnumC17151c.unbind, 2, i, (String) null, (String) null);
            }
        }
    }

    /* renamed from: a */
    public synchronized void m19406a(AbstractC17146a aVar) {
        this.f54615c.add(aVar);
    }

    /* renamed from: a */
    public synchronized void m19405a(C17147b bVar) {
        HashMap<String, C17147b> hashMap = this.f54614b.get(bVar.f54623h);
        if (hashMap == null) {
            hashMap = new HashMap<>();
            this.f54614b.put(bVar.f54623h, hashMap);
        }
        hashMap.put(m19396d(bVar.f54617b), bVar);
        for (AbstractC17146a aVar : this.f54615c) {
            aVar.mo19369a();
        }
    }

    /* renamed from: a */
    public synchronized void m19404a(String str) {
        HashMap<String, C17147b> hashMap = this.f54614b.get(str);
        if (hashMap != null) {
            for (C17147b bVar : hashMap.values()) {
                bVar.m19394a();
            }
            hashMap.clear();
            this.f54614b.remove(str);
        }
        for (AbstractC17146a aVar : this.f54615c) {
            aVar.mo19369a();
        }
    }

    /* renamed from: a */
    public synchronized void m19403a(String str, String str2) {
        HashMap<String, C17147b> hashMap = this.f54614b.get(str);
        if (hashMap != null) {
            C17147b bVar = hashMap.get(m19396d(str2));
            if (bVar != null) {
                bVar.m19394a();
            }
            hashMap.remove(m19396d(str2));
            if (hashMap.isEmpty()) {
                this.f54614b.remove(str);
            }
        }
        for (AbstractC17146a aVar : this.f54615c) {
            aVar.mo19369a();
        }
    }

    /* renamed from: b */
    public synchronized C17147b m19400b(String str, String str2) {
        HashMap<String, C17147b> hashMap = this.f54614b.get(str);
        if (hashMap == null) {
            return null;
        }
        return hashMap.get(m19396d(str2));
    }

    /* renamed from: b */
    public synchronized ArrayList<C17147b> m19402b() {
        ArrayList<C17147b> arrayList;
        arrayList = new ArrayList<>();
        for (HashMap<String, C17147b> hashMap : this.f54614b.values()) {
            arrayList.addAll(hashMap.values());
        }
        return arrayList;
    }

    /* renamed from: b */
    public synchronized List<String> m19401b(String str) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (HashMap<String, C17147b> hashMap : this.f54614b.values()) {
            for (C17147b bVar : hashMap.values()) {
                if (str.equals(bVar.f54616a)) {
                    arrayList.add(bVar.f54623h);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public synchronized int m19399c() {
        return this.f54614b.size();
    }

    /* renamed from: c */
    public synchronized Collection<C17147b> m19398c(String str) {
        if (!this.f54614b.containsKey(str)) {
            return new ArrayList();
        }
        return ((HashMap) this.f54614b.get(str).clone()).values();
    }

    /* renamed from: d */
    public synchronized void m19397d() {
        Iterator<C17147b> it2 = m19402b().iterator();
        while (it2.hasNext()) {
            it2.next().m19394a();
        }
        this.f54614b.clear();
    }

    /* renamed from: e */
    public synchronized void m19395e() {
        this.f54615c.clear();
    }
}
