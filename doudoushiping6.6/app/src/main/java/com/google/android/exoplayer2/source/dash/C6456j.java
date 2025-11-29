package com.google.android.exoplayer2.source.dash;

import android.os.Handler;
import android.os.Message;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.C6300n;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.AbstractC6140f;
import com.google.android.exoplayer2.extractor.AbstractC6234o;
import com.google.android.exoplayer2.metadata.C6270c;
import com.google.android.exoplayer2.metadata.emsg.C6275a;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.p194c.C6033e;
import com.google.android.exoplayer2.source.C6585w;
import com.google.android.exoplayer2.source.dash.p205a.C6407b;
import com.google.android.exoplayer2.source.p204a.AbstractC6358c;
import com.google.android.exoplayer2.upstream.AbstractC6750b;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6836r;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: com.google.android.exoplayer2.source.dash.j */
/* loaded from: classes4.dex */
public final class C6456j implements Handler.Callback {

    /* renamed from: a */
    private static final int f20333a = 1;

    /* renamed from: b */
    private static final int f20334b = 2;

    /* renamed from: c */
    private final AbstractC6750b f20335c;

    /* renamed from: d */
    private final AbstractC6458b f20336d;

    /* renamed from: h */
    private C6407b f20340h;

    /* renamed from: i */
    private boolean f20341i;

    /* renamed from: j */
    private long f20342j;

    /* renamed from: m */
    private boolean f20345m;

    /* renamed from: n */
    private boolean f20346n;

    /* renamed from: g */
    private final TreeMap<Long, Long> f20339g = new TreeMap<>();

    /* renamed from: f */
    private final Handler f20338f = new Handler(this);

    /* renamed from: e */
    private final C6275a f20337e = new C6275a();

    /* renamed from: k */
    private long f20343k = C6011c.f17743b;

    /* renamed from: l */
    private long f20344l = C6011c.f17743b;

    /* renamed from: com.google.android.exoplayer2.source.dash.j$b */
    /* loaded from: classes4.dex */
    public interface AbstractC6458b {
        /* renamed from: a */
        void mo49287a();

        /* renamed from: a */
        void mo49286a(long j);

        /* renamed from: b */
        void mo49285b();
    }

    public C6456j(C6407b bVar, AbstractC6458b bVar2, AbstractC6750b bVar3) {
        this.f20340h = bVar;
        this.f20336d = bVar2;
        this.f20335c = bVar3;
    }

    /* renamed from: a */
    public void m49302a(C6407b bVar) {
        this.f20345m = false;
        this.f20342j = C6011c.f17743b;
        this.f20340h = bVar;
        m49292d();
    }

    /* renamed from: a */
    boolean m49306a(long j) {
        if (!this.f20340h.f20118d) {
            return false;
        }
        boolean z = true;
        if (this.f20345m) {
            return true;
        }
        if (!this.f20341i) {
            Map.Entry<Long, Long> b = m49298b(this.f20340h.f20122h);
            if (b == null || b.getValue().longValue() >= j) {
                z = false;
            } else {
                this.f20342j = b.getKey().longValue();
                m49290e();
            }
        }
        if (z) {
            m49288g();
        }
        return z;
    }

    /* renamed from: a */
    boolean m49303a(AbstractC6358c cVar) {
        if (!this.f20340h.f20118d) {
            return false;
        }
        if (this.f20345m) {
            return true;
        }
        long j = this.f20343k;
        if (!(j != C6011c.f17743b && j < cVar.f19921g)) {
            return false;
        }
        m49288g();
        return true;
    }

    /* renamed from: b */
    void m49296b(AbstractC6358c cVar) {
        if (this.f20343k != C6011c.f17743b || cVar.f19922h > this.f20343k) {
            this.f20343k = cVar.f19922h;
        }
    }

    /* renamed from: a */
    public static boolean m49300a(String str, String str2) {
        return "urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2));
    }

    /* renamed from: a */
    public C6459c m49307a() {
        return new C6459c(new C6585w(this.f20335c));
    }

    /* renamed from: b */
    public void m49299b() {
        this.f20346n = true;
        this.f20338f.removeCallbacksAndMessages(null);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (this.f20346n) {
            return true;
        }
        int i = message.what;
        if (i == 1) {
            m49294c();
            return true;
        } else if (i != 2) {
            return false;
        } else {
            C6457a aVar = (C6457a) message.obj;
            m49305a(aVar.f20347a, aVar.f20348b);
            return true;
        }
    }

    /* renamed from: a */
    private void m49305a(long j, long j2) {
        Long l = this.f20339g.get(Long.valueOf(j2));
        if (l == null) {
            this.f20339g.put(Long.valueOf(j2), Long.valueOf(j));
        } else if (l.longValue() > j) {
            this.f20339g.put(Long.valueOf(j2), Long.valueOf(j));
        }
    }

    /* renamed from: c */
    private void m49294c() {
        this.f20341i = true;
        m49289f();
    }

    @AbstractC0209ag
    /* renamed from: b */
    private Map.Entry<Long, Long> m49298b(long j) {
        return this.f20339g.ceilingEntry(Long.valueOf(j));
    }

    /* renamed from: d */
    private void m49292d() {
        Iterator<Map.Entry<Long, Long>> it2 = this.f20339g.entrySet().iterator();
        while (it2.hasNext()) {
            if (it2.next().getKey().longValue() < this.f20340h.f20122h) {
                it2.remove();
            }
        }
    }

    /* renamed from: e */
    private void m49290e() {
        this.f20336d.mo49286a(this.f20342j);
    }

    /* renamed from: f */
    private void m49289f() {
        this.f20336d.mo49285b();
    }

    /* renamed from: g */
    private void m49288g() {
        long j = this.f20344l;
        if (j == C6011c.f17743b || j != this.f20343k) {
            this.f20345m = true;
            this.f20344l = this.f20343k;
            this.f20336d.mo49287a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static long m49293c(EventMessage eventMessage) {
        try {
            return C6812ad.m47731g(new String(eventMessage.f19568f));
        } catch (ParserException unused) {
            return C6011c.f17743b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static boolean m49291d(EventMessage eventMessage) {
        return eventMessage.f19566d == 0 && eventMessage.f19565c == 0;
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.j$c */
    /* loaded from: classes4.dex */
    public final class C6459c implements AbstractC6234o {

        /* renamed from: b */
        private final C6585w f20350b;

        /* renamed from: c */
        private final C6300n f20351c = new C6300n();

        /* renamed from: d */
        private final C6270c f20352d = new C6270c();

        C6459c(C6585w wVar) {
            this.f20350b = wVar;
        }

        @Override // com.google.android.exoplayer2.extractor.AbstractC6234o
        /* renamed from: a */
        public void mo48808a(Format format) {
            this.f20350b.mo48808a(format);
        }

        @Override // com.google.android.exoplayer2.extractor.AbstractC6234o
        /* renamed from: a */
        public int mo48805a(AbstractC6140f fVar, int i, boolean z) throws IOException, InterruptedException {
            return this.f20350b.mo48805a(fVar, i, z);
        }

        @Override // com.google.android.exoplayer2.extractor.AbstractC6234o
        /* renamed from: a */
        public void mo48801a(C6836r rVar, int i) {
            this.f20350b.mo48801a(rVar, i);
        }

        @Override // com.google.android.exoplayer2.extractor.AbstractC6234o
        /* renamed from: a */
        public void mo48812a(long j, int i, int i2, int i3, AbstractC6234o.C6235a aVar) {
            this.f20350b.mo48812a(j, i, i2, i3, aVar);
            m49279b();
        }

        /* renamed from: a */
        public boolean m49283a(long j) {
            return C6456j.this.m49306a(j);
        }

        /* renamed from: a */
        public void m49280a(AbstractC6358c cVar) {
            C6456j.this.m49296b(cVar);
        }

        /* renamed from: b */
        public boolean m49278b(AbstractC6358c cVar) {
            return C6456j.this.m49303a(cVar);
        }

        /* renamed from: a */
        public void m49284a() {
            this.f20350b.m48815a();
        }

        /* renamed from: b */
        private void m49279b() {
            while (this.f20350b.m48792d()) {
                C6270c c = m49277c();
                if (c != null) {
                    long j = c.f17826f;
                    EventMessage eventMessage = (EventMessage) C6456j.this.f20337e.mo49851a(c).m49942a(0);
                    if (C6456j.m49300a(eventMessage.f19563a, eventMessage.f19564b)) {
                        m49281a(j, eventMessage);
                    }
                }
            }
            this.f20350b.m48782l();
        }

        @AbstractC0209ag
        /* renamed from: c */
        private C6270c m49277c() {
            this.f20352d.mo48456a();
            if (this.f20350b.m48804a(this.f20351c, (C6033e) this.f20352d, false, false, 0L) != -4) {
                return null;
            }
            this.f20352d.m50760h();
            return this.f20352d;
        }

        /* renamed from: a */
        private void m49281a(long j, EventMessage eventMessage) {
            long c = C6456j.m49293c(eventMessage);
            if (c != C6011c.f17743b) {
                if (C6456j.m49291d(eventMessage)) {
                    m49276d();
                } else {
                    m49282a(j, c);
                }
            }
        }

        /* renamed from: d */
        private void m49276d() {
            C6456j.this.f20338f.sendMessage(C6456j.this.f20338f.obtainMessage(1));
        }

        /* renamed from: a */
        private void m49282a(long j, long j2) {
            C6456j.this.f20338f.sendMessage(C6456j.this.f20338f.obtainMessage(2, new C6457a(j, j2)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.dash.j$a */
    /* loaded from: classes4.dex */
    public static final class C6457a {

        /* renamed from: a */
        public final long f20347a;

        /* renamed from: b */
        public final long f20348b;

        public C6457a(long j, long j2) {
            this.f20347a = j;
            this.f20348b = j2;
        }
    }
}
