package com.google.android.exoplayer2.offline;

import android.os.ConditionVariable;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.support.annotation.AbstractC0209ag;
import android.util.Log;
import com.google.android.exoplayer2.offline.AbstractC6307b;
import com.google.android.exoplayer2.upstream.AbstractC6782h;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import org.eclipse.jetty.util.p573b.AbstractC20884a;

/* renamed from: com.google.android.exoplayer2.offline.d */
/* loaded from: classes4.dex */
public final class C6314d {

    /* renamed from: a */
    public static final int f19723a = 1;

    /* renamed from: b */
    public static final int f19724b = 5;

    /* renamed from: c */
    private static final String f19725c = "DownloadManager";

    /* renamed from: d */
    private static final boolean f19726d = false;

    /* renamed from: e */
    private final C6327f f19727e;

    /* renamed from: f */
    private final int f19728f;

    /* renamed from: g */
    private final int f19729g;

    /* renamed from: h */
    private final C6306a f19730h;

    /* renamed from: i */
    private final AbstractC6307b.AbstractC6308a[] f19731i;

    /* renamed from: j */
    private final ArrayList<RunnableC6320b> f19732j;

    /* renamed from: k */
    private final ArrayList<RunnableC6320b> f19733k;

    /* renamed from: l */
    private final Handler f19734l;

    /* renamed from: m */
    private final HandlerThread f19735m;

    /* renamed from: n */
    private final Handler f19736n;

    /* renamed from: o */
    private final CopyOnWriteArraySet<AbstractC6319a> f19737o;

    /* renamed from: p */
    private int f19738p;

    /* renamed from: q */
    private boolean f19739q;

    /* renamed from: r */
    private boolean f19740r;

    /* renamed from: s */
    private boolean f19741s;

    /* renamed from: com.google.android.exoplayer2.offline.d$a */
    /* loaded from: classes4.dex */
    public interface AbstractC6319a {
        /* renamed from: a */
        void mo49772a(C6314d dVar);

        /* renamed from: a */
        void mo49771a(C6314d dVar, C6324c cVar);

        /* renamed from: b */
        void mo49770b(C6314d dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m49791b(String str) {
    }

    public C6314d(Cache cache, AbstractC6782h.AbstractC6783a aVar, File file, AbstractC6307b.AbstractC6308a... aVarArr) {
        this(new C6327f(cache, aVar), file, aVarArr);
    }

    public C6314d(C6327f fVar, File file, AbstractC6307b.AbstractC6308a... aVarArr) {
        this(fVar, 1, 5, file, aVarArr);
    }

    public C6314d(C6327f fVar, int i, int i2, File file, AbstractC6307b.AbstractC6308a... aVarArr) {
        C6808a.m47823a(aVarArr.length > 0, "At least one Deserializer is required.");
        this.f19727e = fVar;
        this.f19728f = i;
        this.f19729g = i2;
        this.f19730h = new C6306a(file);
        this.f19731i = aVarArr;
        this.f19741s = true;
        this.f19732j = new ArrayList<>();
        this.f19733k = new ArrayList<>();
        Looper myLooper = Looper.myLooper();
        this.f19734l = new Handler(myLooper == null ? Looper.getMainLooper() : myLooper);
        this.f19735m = new HandlerThread("DownloadManager file i/o");
        this.f19735m.start();
        this.f19736n = new Handler(this.f19735m.getLooper());
        this.f19737o = new CopyOnWriteArraySet<>();
        m49774k();
        m49791b("Created");
    }

    /* renamed from: a */
    public void m49806a(AbstractC6319a aVar) {
        this.f19737o.add(aVar);
    }

    /* renamed from: b */
    public void m49795b(AbstractC6319a aVar) {
        this.f19737o.remove(aVar);
    }

    /* renamed from: a */
    public void m49809a() {
        C6808a.m47822b(!this.f19740r);
        if (this.f19741s) {
            this.f19741s = false;
            m49777i();
            m49791b("Downloads are started");
        }
    }

    /* renamed from: b */
    public void m49797b() {
        C6808a.m47822b(!this.f19740r);
        if (!this.f19741s) {
            this.f19741s = true;
            for (int i = 0; i < this.f19733k.size(); i++) {
                this.f19733k.get(i).m49746k();
            }
            m49791b("Downloads are stopping");
        }
    }

    /* renamed from: a */
    public int m49798a(byte[] bArr) throws IOException {
        C6808a.m47822b(!this.f19740r);
        return m49807a(AbstractC6307b.m49813a(this.f19731i, new ByteArrayInputStream(bArr)));
    }

    /* renamed from: a */
    public int m49807a(AbstractC6307b bVar) {
        C6808a.m47822b(!this.f19740r);
        RunnableC6320b b = m49796b(bVar);
        if (this.f19739q) {
            m49773l();
            m49777i();
            if (b.f19756h == 0) {
                m49794b(b);
            }
        }
        return b.f19752d;
    }

    /* renamed from: c */
    public int m49789c() {
        C6808a.m47822b(!this.f19740r);
        return this.f19732j.size();
    }

    /* renamed from: d */
    public int m49787d() {
        int i = 0;
        for (int i2 = 0; i2 < this.f19732j.size(); i2++) {
            if (!this.f19732j.get(i2).f19754f.f19713d) {
                i++;
            }
        }
        return i;
    }

    @AbstractC0209ag
    /* renamed from: a */
    public C6324c m49808a(int i) {
        C6808a.m47822b(!this.f19740r);
        for (int i2 = 0; i2 < this.f19732j.size(); i2++) {
            RunnableC6320b bVar = this.f19732j.get(i2);
            if (bVar.f19752d == i) {
                return bVar.m49769a();
            }
        }
        return null;
    }

    /* renamed from: e */
    public C6324c[] m49785e() {
        C6808a.m47822b(!this.f19740r);
        C6324c[] cVarArr = new C6324c[this.f19732j.size()];
        for (int i = 0; i < cVarArr.length; i++) {
            cVarArr[i] = this.f19732j.get(i).m49769a();
        }
        return cVarArr;
    }

    /* renamed from: f */
    public boolean m49783f() {
        C6808a.m47822b(!this.f19740r);
        return this.f19739q;
    }

    /* renamed from: g */
    public boolean m49781g() {
        C6808a.m47822b(!this.f19740r);
        if (!this.f19739q) {
            return false;
        }
        for (int i = 0; i < this.f19732j.size(); i++) {
            if (this.f19732j.get(i).m49759c()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: h */
    public void m49779h() {
        if (!this.f19740r) {
            this.f19740r = true;
            for (int i = 0; i < this.f19732j.size(); i++) {
                this.f19732j.get(i).m49746k();
            }
            final ConditionVariable conditionVariable = new ConditionVariable();
            this.f19736n.post(new Runnable() { // from class: com.google.android.exoplayer2.offline.d.1
                @Override // java.lang.Runnable
                public void run() {
                    conditionVariable.open();
                }
            });
            conditionVariable.block();
            this.f19735m.quit();
            m49791b("Released");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public RunnableC6320b m49796b(AbstractC6307b bVar) {
        int i = this.f19738p;
        this.f19738p = i + 1;
        RunnableC6320b bVar2 = new RunnableC6320b(i, this, bVar, this.f19729g);
        this.f19732j.add(bVar2);
        m49790b("Task is added", bVar2);
        return bVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m49777i() {
        AbstractC6307b bVar;
        boolean z;
        if (this.f19739q && !this.f19740r) {
            boolean z2 = this.f19741s || this.f19733k.size() == this.f19728f;
            for (int i = 0; i < this.f19732j.size(); i++) {
                RunnableC6320b bVar2 = this.f19732j.get(i);
                if (bVar2.m49748i() && ((z = (bVar = bVar2.f19754f).f19713d) || !z2)) {
                    int i2 = 0;
                    boolean z3 = true;
                    while (true) {
                        if (i2 >= i) {
                            break;
                        }
                        RunnableC6320b bVar3 = this.f19732j.get(i2);
                        if (bVar3.f19754f.mo49739a(bVar)) {
                            if (z) {
                                m49791b(bVar2 + " clashes with " + bVar3);
                                bVar3.m49747j();
                                z3 = false;
                            } else if (bVar3.f19754f.f19713d) {
                                z2 = true;
                                z3 = false;
                                break;
                            }
                        }
                        i2++;
                    }
                    if (z3) {
                        bVar2.m49749h();
                        if (!z) {
                            this.f19733k.add(bVar2);
                            z2 = this.f19733k.size() == this.f19728f;
                        }
                    }
                }
            }
        }
    }

    /* renamed from: j */
    private void m49775j() {
        if (m49781g()) {
            m49791b("Notify idle state");
            Iterator<AbstractC6319a> it2 = this.f19737o.iterator();
            while (it2.hasNext()) {
                it2.next().mo49770b(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m49805a(RunnableC6320b bVar) {
        if (!this.f19740r) {
            boolean z = !bVar.m49759c();
            if (z) {
                this.f19733k.remove(bVar);
            }
            m49794b(bVar);
            if (bVar.m49761b()) {
                this.f19732j.remove(bVar);
                m49773l();
            }
            if (z) {
                m49777i();
                m49775j();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m49794b(RunnableC6320b bVar) {
        m49790b("Task state is changed", bVar);
        C6324c a = bVar.m49769a();
        Iterator<AbstractC6319a> it2 = this.f19737o.iterator();
        while (it2.hasNext()) {
            it2.next().mo49771a(this, a);
        }
    }

    /* renamed from: k */
    private void m49774k() {
        this.f19736n.post(new Runnable() { // from class: com.google.android.exoplayer2.offline.d.2
            @Override // java.lang.Runnable
            public void run() {
                final AbstractC6307b[] bVarArr;
                try {
                    bVarArr = C6314d.this.f19730h.m49817a(C6314d.this.f19731i);
                    C6314d.m49791b("Action file is loaded.");
                } catch (Throwable th) {
                    Log.e(C6314d.f19725c, "Action file loading failed.", th);
                    bVarArr = new AbstractC6307b[0];
                }
                C6314d.this.f19734l.post(new Runnable() { // from class: com.google.android.exoplayer2.offline.d.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!C6314d.this.f19740r) {
                            ArrayList arrayList = new ArrayList(C6314d.this.f19732j);
                            C6314d.this.f19732j.clear();
                            for (AbstractC6307b bVar : bVarArr) {
                                C6314d.this.m49796b(bVar);
                            }
                            C6314d.m49791b("Tasks are created.");
                            C6314d.this.f19739q = true;
                            Iterator it2 = C6314d.this.f19737o.iterator();
                            while (it2.hasNext()) {
                                ((AbstractC6319a) it2.next()).mo49772a(C6314d.this);
                            }
                            if (!arrayList.isEmpty()) {
                                C6314d.this.f19732j.addAll(arrayList);
                                C6314d.this.m49773l();
                            }
                            C6314d.this.m49777i();
                            for (int i = 0; i < C6314d.this.f19732j.size(); i++) {
                                RunnableC6320b bVar2 = (RunnableC6320b) C6314d.this.f19732j.get(i);
                                if (bVar2.f19756h == 0) {
                                    C6314d.this.m49794b(bVar2);
                                }
                            }
                        }
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void m49773l() {
        if (!this.f19740r) {
            final AbstractC6307b[] bVarArr = new AbstractC6307b[this.f19732j.size()];
            for (int i = 0; i < this.f19732j.size(); i++) {
                bVarArr[i] = this.f19732j.get(i).f19754f;
            }
            this.f19736n.post(new Runnable() { // from class: com.google.android.exoplayer2.offline.d.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        C6314d.this.f19730h.m49816a(bVarArr);
                        C6314d.m49791b("Actions persisted.");
                    } catch (IOException e) {
                        Log.e(C6314d.f19725c, "Persisting actions failed.", e);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m49790b(String str, RunnableC6320b bVar) {
        m49791b(str + ": " + bVar);
    }

    /* renamed from: com.google.android.exoplayer2.offline.d$c */
    /* loaded from: classes4.dex */
    public static final class C6324c {

        /* renamed from: a */
        public static final int f19763a = 0;

        /* renamed from: b */
        public static final int f19764b = 1;

        /* renamed from: c */
        public static final int f19765c = 2;

        /* renamed from: d */
        public static final int f19766d = 3;

        /* renamed from: e */
        public static final int f19767e = 4;

        /* renamed from: f */
        public final int f19768f;

        /* renamed from: g */
        public final AbstractC6307b f19769g;

        /* renamed from: h */
        public final int f19770h;

        /* renamed from: i */
        public final float f19771i;

        /* renamed from: j */
        public final long f19772j;

        /* renamed from: k */
        public final Throwable f19773k;

        @Retention(RetentionPolicy.SOURCE)
        /* renamed from: com.google.android.exoplayer2.offline.d$c$a */
        /* loaded from: classes3.dex */
        public @interface AbstractC6325a {
        }

        /* renamed from: a */
        public static String m49744a(int i) {
            if (i == 0) {
                return "QUEUED";
            }
            if (i == 1) {
                return AbstractC20884a.STARTED;
            }
            if (i == 2) {
                return "COMPLETED";
            }
            if (i == 3) {
                return "CANCELED";
            }
            if (i == 4) {
                return AbstractC20884a.FAILED;
            }
            throw new IllegalStateException();
        }

        private C6324c(int i, AbstractC6307b bVar, int i2, float f, long j, Throwable th) {
            this.f19768f = i;
            this.f19769g = bVar;
            this.f19770h = i2;
            this.f19771i = f;
            this.f19772j = j;
            this.f19773k = th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.offline.d$b */
    /* loaded from: classes4.dex */
    public static final class RunnableC6320b implements Runnable {

        /* renamed from: a */
        public static final int f19749a = 5;

        /* renamed from: b */
        public static final int f19750b = 6;

        /* renamed from: c */
        public static final int f19751c = 7;

        /* renamed from: d */
        private final int f19752d;

        /* renamed from: e */
        private final C6314d f19753e;

        /* renamed from: f */
        private final AbstractC6307b f19754f;

        /* renamed from: g */
        private final int f19755g;

        /* renamed from: h */
        private volatile int f19756h;

        /* renamed from: i */
        private volatile AbstractC6326e f19757i;

        /* renamed from: j */
        private Thread f19758j;

        /* renamed from: k */
        private Throwable f19759k;

        @Retention(RetentionPolicy.SOURCE)
        /* renamed from: com.google.android.exoplayer2.offline.d$b$a */
        /* loaded from: classes3.dex */
        public @interface AbstractC6323a {
        }

        private RunnableC6320b(int i, C6314d dVar, AbstractC6307b bVar, int i2) {
            this.f19752d = i;
            this.f19753e = dVar;
            this.f19754f = bVar;
            this.f19756h = 0;
            this.f19755g = i2;
        }

        /* renamed from: a */
        public C6324c m49769a() {
            return new C6324c(this.f19752d, this.f19754f, m49751g(), m49757d(), m49755e(), this.f19759k);
        }

        /* renamed from: b */
        public boolean m49761b() {
            return this.f19756h == 4 || this.f19756h == 2 || this.f19756h == 3;
        }

        /* renamed from: c */
        public boolean m49759c() {
            return this.f19756h == 5 || this.f19756h == 1 || this.f19756h == 7 || this.f19756h == 6;
        }

        /* renamed from: d */
        public float m49757d() {
            if (this.f19757i != null) {
                return this.f19757i.mo49729d();
            }
            return -1.0f;
        }

        /* renamed from: e */
        public long m49755e() {
            if (this.f19757i != null) {
                return this.f19757i.mo49730c();
            }
            return 0L;
        }

        public String toString() {
            return super.toString();
        }

        /* renamed from: a */
        private static String m49762a(byte[] bArr) {
            if (bArr.length > 100) {
                return "<data is too long>";
            }
            return '\'' + C6812ad.m47767a(bArr) + '\'';
        }

        /* renamed from: f */
        private String m49753f() {
            int i = this.f19756h;
            return (i == 5 || i == 6) ? "CANCELING" : i != 7 ? C6324c.m49744a(this.f19756h) : AbstractC20884a.STOPPING;
        }

        /* renamed from: g */
        private int m49751g() {
            int i = this.f19756h;
            if (i == 5) {
                return 0;
            }
            if (i == 6 || i == 7) {
                return 1;
            }
            return this.f19756h;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public void m49749h() {
            if (m49767a(0, 1)) {
                this.f19758j = new Thread(this);
                this.f19758j.start();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public boolean m49748i() {
            return this.f19756h == 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: j */
        public void m49747j() {
            if (m49767a(0, 5)) {
                this.f19753e.f19734l.post(new Runnable() { // from class: com.google.android.exoplayer2.offline.d.b.1
                    @Override // java.lang.Runnable
                    public void run() {
                        RunnableC6320b.this.m49767a(5, 3);
                    }
                });
            } else if (m49767a(1, 6)) {
                m49745l();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public void m49746k() {
            if (m49767a(1, 7)) {
                C6314d.m49790b("Stopping", this);
                this.f19758j.interrupt();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public boolean m49767a(int i, int i2) {
            return m49766a(i, i2, (Throwable) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public boolean m49766a(int i, int i2, Throwable th) {
            boolean z = false;
            if (this.f19756h != i) {
                return false;
            }
            this.f19756h = i2;
            this.f19759k = th;
            if (this.f19756h != m49751g()) {
                z = true;
            }
            if (!z) {
                this.f19753e.m49805a(this);
            }
            return true;
        }

        /* renamed from: l */
        private void m49745l() {
            if (this.f19757i != null) {
                this.f19757i.mo49731b();
            }
            this.f19758j.interrupt();
        }

        @Override // java.lang.Runnable
        public void run() {
            final Throwable th;
            C6314d.m49790b("Task is started", this);
            try {
                this.f19757i = this.f19754f.mo48969a(this.f19753e.f19727e);
                if (this.f19754f.f19713d) {
                    this.f19757i.mo49728e();
                } else {
                    long j = -1;
                    int i = 0;
                    while (!Thread.interrupted()) {
                        try {
                            this.f19757i.mo49733a();
                            break;
                        } catch (IOException e) {
                            long c = this.f19757i.mo49730c();
                            if (c != j) {
                                C6314d.m49790b("Reset error count. downloadedBytes = " + c, this);
                                j = c;
                                i = 0;
                            }
                            if (this.f19756h != 1 || (i = i + 1) > this.f19755g) {
                                throw e;
                            }
                            C6314d.m49790b("Download error. Retry " + i, this);
                            Thread.sleep((long) m49768a(i));
                        }
                    }
                }
                th = null;
            } catch (Throwable th2) {
                th = th2;
            }
            this.f19753e.f19734l.post(new Runnable() { // from class: com.google.android.exoplayer2.offline.d.b.2
                @Override // java.lang.Runnable
                public void run() {
                    if (!RunnableC6320b.this.m49766a(1, th != null ? 4 : 2, th) && !RunnableC6320b.this.m49767a(6, 3) && !RunnableC6320b.this.m49767a(7, 0)) {
                        throw new IllegalStateException();
                    }
                }
            });
        }

        /* renamed from: a */
        private int m49768a(int i) {
            return Math.min((i - 1) * 1000, 5000);
        }
    }
}
