package com.xiaomi.push.service;

import android.content.Context;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import com.p416ut.device.AidConstants;
import com.tencent.connect.common.Constants;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.service.XMPushService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.xiaomi.push.service.av */
/* loaded from: classes2.dex */
public class C6671av {

    /* renamed from: a */
    private static C6671av f25886a;

    /* renamed from: a */
    private ConcurrentHashMap<String, HashMap<String, C6673b>> f25888a = new ConcurrentHashMap<>();

    /* renamed from: a */
    private List<AbstractC6672a> f25887a = new ArrayList();

    /* renamed from: com.xiaomi.push.service.av$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6672a {
        /* renamed from: a */
        void mo553a();
    }

    /* renamed from: com.xiaomi.push.service.av$b */
    /* loaded from: classes2.dex */
    public static class C6673b {

        /* renamed from: a */
        public Context f25890a;

        /* renamed from: a */
        Messenger f25892a;

        /* renamed from: a */
        private XMPushService f25894a;

        /* renamed from: a */
        public C6720e f25897a;

        /* renamed from: a */
        public String f25898a;

        /* renamed from: a */
        public boolean f25900a;

        /* renamed from: b */
        public String f25902b;

        /* renamed from: c */
        public String f25904c;

        /* renamed from: d */
        public String f25905d;

        /* renamed from: e */
        public String f25906e;

        /* renamed from: f */
        public String f25907f;

        /* renamed from: g */
        public String f25908g;

        /* renamed from: h */
        public String f25909h;

        /* renamed from: i */
        public String f25910i;

        /* renamed from: a */
        EnumC6677c f25896a = EnumC6677c.unbind;

        /* renamed from: a */
        private int f25889a = 0;

        /* renamed from: a */
        private List<AbstractC6674a> f25899a = new ArrayList();

        /* renamed from: b */
        EnumC6677c f25901b = null;

        /* renamed from: b */
        private boolean f25903b = false;

        /* renamed from: a */
        private XMPushService.C6625b f25893a = new XMPushService.C6625b(this);

        /* renamed from: a */
        IBinder.DeathRecipient f25891a = null;

        /* renamed from: a */
        final C6675b f25895a = new C6675b();

        /* renamed from: com.xiaomi.push.service.av$b$a */
        /* loaded from: classes2.dex */
        public interface AbstractC6674a {
            /* renamed from: a */
            void mo625a(EnumC6677c cVar, EnumC6677c cVar2, int i);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.xiaomi.push.service.av$b$b */
        /* loaded from: classes2.dex */
        public class C6675b extends XMPushService.AbstractC6632i {

            /* renamed from: a */
            String f25912a;

            /* renamed from: b */
            int f25913b;

            /* renamed from: b */
            String f25914b;

            /* renamed from: c */
            int f25915c;

            public C6675b() {
                super(0);
            }

            /* renamed from: a */
            public XMPushService.AbstractC6632i m626a(int i, int i2, String str, String str2) {
                this.f25913b = i;
                this.f25915c = i2;
                this.f25914b = str2;
                this.f25912a = str;
                return this;
            }

            @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
            /* renamed from: a */
            public String mo26389a() {
                return "notify job";
            }

            @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
            /* renamed from: a  reason: collision with other method in class */
            public void mo26389a() {
                if (C6673b.this.m638a(this.f25913b, this.f25915c, this.f25914b)) {
                    C6673b.this.m637a(this.f25913b, this.f25915c, this.f25912a, this.f25914b);
                    return;
                }
                AbstractC6188c.m3168b(" ignore notify client :" + C6673b.this.f25908g);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.xiaomi.push.service.av$b$c */
        /* loaded from: classes2.dex */
        public class C6676c implements IBinder.DeathRecipient {

            /* renamed from: a */
            final Messenger f25916a;

            /* renamed from: a */
            final C6673b f25917a;

            C6676c(C6673b bVar, Messenger messenger) {
                this.f25917a = bVar;
                this.f25916a = messenger;
            }

            @Override // android.os.IBinder.DeathRecipient
            public void binderDied() {
                AbstractC6188c.m3168b("peer died, chid = " + this.f25917a.f25908g);
                C6673b.this.f25894a.m877a(new C6679ax(this, 0), 0L);
                if ("9".equals(this.f25917a.f25908g) && "com.xiaomi.xmsf".equals(C6673b.this.f25894a.getPackageName())) {
                    C6673b.this.f25894a.m877a(new C6680ay(this, 0), JConstants.MIN);
                }
            }
        }

        public C6673b() {
        }

        public C6673b(XMPushService xMPushService) {
            this.f25894a = xMPushService;
            m635a(new C6678aw(this));
        }

        /* renamed from: a */
        public static String m629a(String str) {
            int lastIndexOf;
            return (!TextUtils.isEmpty(str) && (lastIndexOf = str.lastIndexOf("/")) != -1) ? str.substring(lastIndexOf + 1) : "";
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m637a(int i, int i2, String str, String str2) {
            EnumC6677c cVar = this.f25896a;
            this.f25901b = cVar;
            if (i == 2) {
                this.f25897a.m547a(this.f25890a, this, i2);
            } else if (i == 3) {
                this.f25897a.m546a(this.f25890a, this, str2, str);
            } else if (i == 1) {
                boolean z = cVar == EnumC6677c.binded;
                if (!z && "wait".equals(str2)) {
                    this.f25889a++;
                } else if (z) {
                    this.f25889a = 0;
                    if (this.f25892a != null) {
                        try {
                            this.f25892a.send(Message.obtain(null, 16, this.f25894a.f25774a));
                        } catch (RemoteException unused) {
                        }
                    }
                }
                this.f25897a.m545a(this.f25894a, this, z, i2, str);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public boolean m638a(int i, int i2, String str) {
            boolean z;
            StringBuilder sb;
            String str2;
            EnumC6677c cVar = this.f25901b;
            if (cVar == null || !(z = this.f25903b)) {
                return true;
            }
            if (cVar == this.f25896a) {
                sb = new StringBuilder();
                str2 = " status recovered, don't notify client:";
            } else if (this.f25892a == null || !z) {
                sb = new StringBuilder();
                str2 = "peer died, ignore notify ";
            } else {
                AbstractC6188c.m3168b("Peer alive notify status to client:" + this.f25908g);
                return true;
            }
            sb.append(str2);
            sb.append(this.f25908g);
            AbstractC6188c.m3168b(sb.toString());
            return false;
        }

        /* renamed from: b */
        private boolean m628b(int i, int i2, String str) {
            switch (i) {
                case 1:
                    return this.f25896a != EnumC6677c.binded && this.f25894a.m846c() && i2 != 21 && (i2 != 7 || !"wait".equals(str));
                case 2:
                    return this.f25894a.m846c();
                case 3:
                    return !"wait".equals(str);
                default:
                    return false;
            }
        }

        /* renamed from: a */
        public long m641a() {
            return (((long) ((Math.random() * 20.0d) - 10.0d)) + ((this.f25889a + 1) * 15)) * 1000;
        }

        /* renamed from: a */
        public String m639a(int i) {
            switch (i) {
                case 1:
                    return "OPEN";
                case 2:
                    return "CLOSE";
                case 3:
                    return "KICK";
                default:
                    return "unknown";
            }
        }

        /* renamed from: a */
        void m640a() {
            try {
                Messenger messenger = this.f25892a;
                if (!(messenger == null || this.f25891a == null)) {
                    messenger.getBinder().unlinkToDeath(this.f25891a, 0);
                }
            } catch (Exception unused) {
            }
            this.f25901b = null;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void m636a(Messenger messenger) {
            m640a();
            try {
                if (messenger != null) {
                    this.f25892a = messenger;
                    this.f25903b = true;
                    this.f25891a = new C6676c(this, messenger);
                    messenger.getBinder().linkToDeath(this.f25891a, 0);
                } else {
                    AbstractC6188c.m3168b("peer linked with old sdk chid = " + this.f25908g);
                }
            } catch (Exception e) {
                AbstractC6188c.m3168b("peer linkToDeath err: " + e.getMessage());
                this.f25892a = null;
                this.f25903b = false;
            }
        }

        /* renamed from: a */
        public void m635a(AbstractC6674a aVar) {
            synchronized (this.f25899a) {
                this.f25899a.add(aVar);
            }
        }

        /* renamed from: a */
        public void m630a(EnumC6677c cVar, int i, int i2, String str, String str2) {
            boolean z;
            synchronized (this.f25899a) {
                for (AbstractC6674a aVar : this.f25899a) {
                    aVar.mo625a(this.f25896a, cVar, i2);
                }
            }
            EnumC6677c cVar2 = this.f25896a;
            int i3 = 0;
            if (cVar2 != cVar) {
                AbstractC6188c.m3173a(String.format("update the client %7$s status. %1$s->%2$s %3$s %4$s %5$s %6$s", cVar2, cVar, m639a(i), AbstractC6681az.m624a(i2), str, str2, this.f25908g));
                this.f25896a = cVar;
            }
            if (this.f25897a == null) {
                AbstractC6188c.m3163d("status changed while the client dispatcher is missing");
            } else if (cVar != EnumC6677c.binding) {
                if (this.f25901b != null && (z = this.f25903b)) {
                    i3 = (this.f25892a == null || !z) ? Constants.REQUEST_API : AidConstants.EVENT_REQUEST_STARTED;
                }
                this.f25894a.m851b(this.f25895a);
                if (m628b(i, i2, str2)) {
                    m637a(i, i2, str, str2);
                } else {
                    this.f25894a.m877a(this.f25895a.m626a(i, i2, str, str2), i3);
                }
            }
        }

        /* renamed from: b */
        public void m627b(AbstractC6674a aVar) {
            synchronized (this.f25899a) {
                this.f25899a.remove(aVar);
            }
        }
    }

    /* renamed from: com.xiaomi.push.service.av$c */
    /* loaded from: classes2.dex */
    public enum EnumC6677c {
        unbind,
        binding,
        binded
    }

    private C6671av() {
    }

    /* renamed from: a */
    public static synchronized C6671av m655a() {
        C6671av avVar;
        synchronized (C6671av.class) {
            if (f25886a == null) {
                f25886a = new C6671av();
            }
            avVar = f25886a;
        }
        return avVar;
    }

    /* renamed from: a */
    private String m648a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int indexOf = str.indexOf("@");
        return indexOf > 0 ? str.substring(0, indexOf) : str;
    }

    /* renamed from: a */
    public synchronized int m656a() {
        return this.f25888a.size();
    }

    /* renamed from: a */
    public synchronized C6673b m644a(String str, String str2) {
        HashMap<String, C6673b> hashMap = this.f25888a.get(str);
        if (hashMap == null) {
            return null;
        }
        return hashMap.get(m648a(str2));
    }

    /* renamed from: a */
    public synchronized ArrayList<C6673b> m654a() {
        ArrayList<C6673b> arrayList;
        arrayList = new ArrayList<>();
        for (HashMap<String, C6673b> hashMap : this.f25888a.values()) {
            arrayList.addAll(hashMap.values());
        }
        return arrayList;
    }

    /* renamed from: a */
    public synchronized Collection<C6673b> m647a(String str) {
        if (!this.f25888a.containsKey(str)) {
            return new ArrayList();
        }
        return ((HashMap) this.f25888a.get(str).clone()).values();
    }

    /* renamed from: a */
    public synchronized List<String> m646a(String str) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (HashMap<String, C6673b> hashMap : this.f25888a.values()) {
            for (C6673b bVar : hashMap.values()) {
                if (str.equals(bVar.f25898a)) {
                    arrayList.add(bVar.f25908g);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public synchronized void m653a() {
        Iterator<C6673b> it2 = m654a().iterator();
        while (it2.hasNext()) {
            it2.next().m640a();
        }
        this.f25888a.clear();
    }

    /* renamed from: a */
    public synchronized void m652a(Context context) {
        for (HashMap<String, C6673b> hashMap : this.f25888a.values()) {
            for (C6673b bVar : hashMap.values()) {
                bVar.m630a(EnumC6677c.unbind, 1, 3, (String) null, (String) null);
            }
        }
    }

    /* renamed from: a */
    public synchronized void m651a(Context context, int i) {
        for (HashMap<String, C6673b> hashMap : this.f25888a.values()) {
            for (C6673b bVar : hashMap.values()) {
                bVar.m630a(EnumC6677c.unbind, 2, i, (String) null, (String) null);
            }
        }
    }

    /* renamed from: a */
    public synchronized void m650a(AbstractC6672a aVar) {
        this.f25887a.add(aVar);
    }

    /* renamed from: a */
    public synchronized void m649a(C6673b bVar) {
        HashMap<String, C6673b> hashMap = this.f25888a.get(bVar.f25908g);
        if (hashMap == null) {
            hashMap = new HashMap<>();
            this.f25888a.put(bVar.f25908g, hashMap);
        }
        hashMap.put(m648a(bVar.f25902b), bVar);
        for (AbstractC6672a aVar : this.f25887a) {
            aVar.mo553a();
        }
    }

    /* renamed from: a */
    public synchronized void m645a(String str) {
        HashMap<String, C6673b> hashMap = this.f25888a.get(str);
        if (hashMap != null) {
            for (C6673b bVar : hashMap.values()) {
                bVar.m640a();
            }
            hashMap.clear();
            this.f25888a.remove(str);
        }
        for (AbstractC6672a aVar : this.f25887a) {
            aVar.mo553a();
        }
    }

    /* renamed from: a */
    public synchronized void m643a(String str, String str2) {
        HashMap<String, C6673b> hashMap = this.f25888a.get(str);
        if (hashMap != null) {
            C6673b bVar = hashMap.get(m648a(str2));
            if (bVar != null) {
                bVar.m640a();
            }
            hashMap.remove(m648a(str2));
            if (hashMap.isEmpty()) {
                this.f25888a.remove(str);
            }
        }
        for (AbstractC6672a aVar : this.f25887a) {
            aVar.mo553a();
        }
    }

    /* renamed from: b */
    public synchronized void m642b() {
        this.f25887a.clear();
    }
}
