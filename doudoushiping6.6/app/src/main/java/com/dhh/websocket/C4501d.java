package com.dhh.websocket;

import android.os.SystemClock;
import android.util.Log;
import io.reactivex.AbstractC17737ab;
import io.reactivex.AbstractC17738ac;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p468c.AbstractC17767a;
import io.reactivex.p468c.AbstractC17772f;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p468c.AbstractC17784r;
import io.reactivex.p471f.C17800b;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.AbstractC19983ag;
import okhttp3.AbstractC19985ah;
import okhttp3.C19971ab;
import okhttp3.C19977ad;
import okhttp3.C20164z;
import okio.ByteString;

@Deprecated
/* renamed from: com.dhh.websocket.d */
/* loaded from: classes2.dex */
public class C4501d {

    /* renamed from: a */
    private static C4501d f13142a;

    /* renamed from: b */
    private C20164z f13143b;

    /* renamed from: c */
    private Map<String, AbstractC18590z<C4523g>> f13144c;

    /* renamed from: d */
    private Map<String, AbstractC19983ag> f13145d;

    /* renamed from: e */
    private boolean f13146e;

    /* renamed from: f */
    private String f13147f = "RxWebSocket";

    /* renamed from: g */
    private long f13148g = 1;

    /* renamed from: h */
    private TimeUnit f13149h = TimeUnit.SECONDS;

    private C4501d() {
        try {
            Class.forName("okhttp3.z");
            try {
                Class.forName("io.reactivex.z");
                try {
                    Class.forName("io.reactivex.a.b.a");
                    this.f13144c = new ConcurrentHashMap();
                    this.f13145d = new ConcurrentHashMap();
                    this.f13143b = new C20164z();
                } catch (ClassNotFoundException unused) {
                    throw new RuntimeException("Must be dependency rxandroid 2.x");
                }
            } catch (ClassNotFoundException unused2) {
                throw new RuntimeException("Must be dependency rxjava 2.x");
            }
        } catch (ClassNotFoundException unused3) {
            throw new RuntimeException("Must be dependency okhttp3 !");
        }
    }

    @Deprecated
    /* renamed from: a */
    public static C4501d m55526a() {
        if (f13142a == null) {
            synchronized (C4501d.class) {
                if (f13142a == null) {
                    f13142a = new C4501d();
                }
            }
        }
        return f13142a;
    }

    /* renamed from: a */
    public void m55517a(C20164z zVar) {
        if (zVar != null) {
            this.f13143b = zVar;
            return;
        }
        throw new NullPointerException(" Are you kidding me ? client == null");
    }

    /* renamed from: a */
    public void m55518a(SSLSocketFactory sSLSocketFactory, X509TrustManager x509TrustManager) {
        this.f13143b = this.f13143b.m7599B().m7545a(sSLSocketFactory, x509TrustManager).m7525c();
    }

    /* renamed from: a */
    public void m55516a(boolean z) {
        this.f13146e = z;
    }

    /* renamed from: a */
    public void m55515a(boolean z, String str) {
        m55516a(z);
        this.f13147f = str;
    }

    /* renamed from: a */
    public void m55525a(long j, TimeUnit timeUnit) {
        this.f13148g = j;
        this.f13149h = timeUnit;
    }

    /* renamed from: a */
    public AbstractC18590z<C4523g> m55521a(final String str, long j, TimeUnit timeUnit) {
        AbstractC18590z<C4523g> zVar = this.f13144c.get(str);
        if (zVar == null) {
            zVar = AbstractC18590z.m15461a((AbstractC17738ac) new C4513a(str)).m15090q(j, timeUnit).m15188e((AbstractC17784r<? super Throwable>) new AbstractC17784r<Throwable>() { // from class: com.dhh.websocket.d.5
                /* renamed from: a */
                public boolean test(Throwable th) throws Exception {
                    return (th instanceof IOException) || (th instanceof TimeoutException);
                }
            }).m15249c(new AbstractC17767a() { // from class: com.dhh.websocket.d.4
                @Override // io.reactivex.p468c.AbstractC17767a
                public void run() throws Exception {
                    C4501d.this.f13144c.remove(str);
                    C4501d.this.f13145d.remove(str);
                    if (C4501d.this.f13146e) {
                        Log.d(C4501d.this.f13147f, "OnDispose");
                    }
                }
            }).m15158g((AbstractC17773g) new AbstractC17773g<C4523g>() { // from class: com.dhh.websocket.d.1
                /* renamed from: a */
                public void accept(C4523g gVar) throws Exception {
                    if (gVar.m55473e()) {
                        C4501d.this.f13145d.put(str, gVar.m55476b());
                    }
                }
            }).m15515H().m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a());
            this.f13144c.put(str, zVar);
        } else {
            AbstractC19983ag agVar = this.f13145d.get(str);
            if (agVar != null) {
                zVar = zVar.m15112l((AbstractC18590z<C4523g>) new C4523g(agVar, true));
            }
        }
        return zVar.m15425a(C17730a.m17310a());
    }

    /* renamed from: a */
    public AbstractC18590z<C4523g> m55522a(String str) {
        return m55521a(str, 30L, TimeUnit.DAYS);
    }

    /* renamed from: b */
    public AbstractC18590z<String> m55513b(String str) {
        return m55522a(str).m15241c(new AbstractC17784r<C4523g>() { // from class: com.dhh.websocket.d.7
            /* renamed from: a */
            public boolean test(C4523g gVar) throws Exception {
                return gVar.m55475c() != null;
            }
        }).m15073u(new AbstractC17774h<C4523g, String>() { // from class: com.dhh.websocket.d.6
            /* renamed from: a */
            public String apply(C4523g gVar) throws Exception {
                return gVar.m55475c();
            }
        });
    }

    /* renamed from: c */
    public AbstractC18590z<ByteString> m55509c(String str) {
        return m55522a(str).m15241c(new AbstractC17784r<C4523g>() { // from class: com.dhh.websocket.d.9
            /* renamed from: a */
            public boolean test(C4523g gVar) throws Exception {
                return gVar.m55474d() != null;
            }
        }).m15073u(new AbstractC17774h<C4523g, ByteString>() { // from class: com.dhh.websocket.d.8
            /* renamed from: a */
            public ByteString apply(C4523g gVar) throws Exception {
                return gVar.m55474d();
            }
        });
    }

    /* renamed from: d */
    public AbstractC18590z<AbstractC19983ag> m55507d(String str) {
        return m55522a(str).m15241c(new AbstractC17784r<C4523g>() { // from class: com.dhh.websocket.d.11
            /* renamed from: a */
            public boolean test(C4523g gVar) throws Exception {
                return gVar.m55476b() != null;
            }
        }).m15073u(new AbstractC17774h<C4523g, AbstractC19983ag>() { // from class: com.dhh.websocket.d.10
            /* renamed from: a */
            public AbstractC19983ag apply(C4523g gVar) throws Exception {
                return gVar.m55476b();
            }
        });
    }

    /* renamed from: a */
    public void m55520a(String str, String str2) {
        AbstractC19983ag agVar = this.f13145d.get(str);
        if (agVar != null) {
            agVar.mo7921a(str2);
            return;
        }
        throw new IllegalStateException("The WebSokcet not open");
    }

    /* renamed from: a */
    public void m55519a(String str, ByteString byteString) {
        AbstractC19983ag agVar = this.f13145d.get(str);
        if (agVar != null) {
            agVar.mo7917a(byteString);
            return;
        }
        throw new IllegalStateException("The WebSokcet not open");
    }

    /* renamed from: b */
    public void m55512b(String str, final String str2) {
        m55507d(str).m15181f(1L).m15126j(new AbstractC17773g<AbstractC19983ag>() { // from class: com.dhh.websocket.d.2
            /* renamed from: a */
            public void accept(AbstractC19983ag agVar) throws Exception {
                agVar.mo7921a(str2);
            }
        });
    }

    /* renamed from: b */
    public void m55511b(String str, final ByteString byteString) {
        m55507d(str).m15181f(1L).m15126j(new AbstractC17773g<AbstractC19983ag>() { // from class: com.dhh.websocket.d.3
            /* renamed from: a */
            public void accept(AbstractC19983ag agVar) throws Exception {
                agVar.mo7917a(byteString);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public C19971ab m55505e(String str) {
        return new C19971ab.C19972a().m8561a().m8558a(str).m8544d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.dhh.websocket.d$a */
    /* loaded from: classes2.dex */
    public final class C4513a implements AbstractC17738ac<C4523g> {

        /* renamed from: b */
        private String f13166b;

        /* renamed from: c */
        private AbstractC19983ag f13167c;

        public C4513a(String str) {
            this.f13166b = str;
        }

        @Override // io.reactivex.AbstractC17738ac
        public void subscribe(AbstractC17737ab<C4523g> abVar) throws Exception {
            if (this.f13167c != null && !"main".equals(Thread.currentThread().getName())) {
                long millis = C4501d.this.f13149h.toMillis(C4501d.this.f13148g);
                if (millis == 0) {
                    millis = 1000;
                }
                SystemClock.sleep(millis);
                abVar.onNext(C4523g.m55480a());
            }
            m55491a(abVar);
        }

        /* renamed from: a */
        private void m55491a(final AbstractC17737ab<C4523g> abVar) {
            this.f13167c = C4501d.this.f13143b.mo7595a(C4501d.this.m55505e(this.f13166b), new AbstractC19985ah() { // from class: com.dhh.websocket.d.a.1
                @Override // okhttp3.AbstractC19985ah
                /* renamed from: a */
                public void mo8487a(AbstractC19983ag agVar, C19977ad adVar) {
                    if (C4501d.this.f13146e) {
                        String str = C4501d.this.f13147f;
                        Log.d(str, C4513a.this.f13166b + " --> onOpen");
                    }
                    C4501d.this.f13145d.put(C4513a.this.f13166b, agVar);
                    if (!abVar.isDisposed()) {
                        abVar.onNext(new C4523g(agVar, true));
                    }
                }

                @Override // okhttp3.AbstractC19985ah
                /* renamed from: a */
                public void mo8489a(AbstractC19983ag agVar, String str) {
                    if (!abVar.isDisposed()) {
                        abVar.onNext(new C4523g(agVar, str));
                    }
                }

                @Override // okhttp3.AbstractC19985ah
                /* renamed from: a */
                public void mo8486a(AbstractC19983ag agVar, ByteString byteString) {
                    if (!abVar.isDisposed()) {
                        abVar.onNext(new C4523g(agVar, byteString));
                    }
                }

                @Override // okhttp3.AbstractC19985ah
                /* renamed from: a */
                public void mo8488a(AbstractC19983ag agVar, Throwable th, C19977ad adVar) {
                    if (C4501d.this.f13146e) {
                        String str = C4501d.this.f13147f;
                        Log.e(str, th.toString() + agVar.mo7926a().m8572a().m7708b().getPath());
                    }
                    if (!abVar.isDisposed()) {
                        abVar.onError(th);
                    }
                }

                @Override // okhttp3.AbstractC19985ah
                /* renamed from: a */
                public void mo8490a(AbstractC19983ag agVar, int i, String str) {
                    agVar.mo7925a(1000, null);
                }

                @Override // okhttp3.AbstractC19985ah
                /* renamed from: b */
                public void mo8485b(AbstractC19983ag agVar, int i, String str) {
                    if (C4501d.this.f13146e) {
                        String str2 = C4501d.this.f13147f;
                        Log.d(str2, C4513a.this.f13166b + " --> onClosed:code= " + i);
                    }
                }
            });
            abVar.setCancellable(new AbstractC17772f() { // from class: com.dhh.websocket.d.a.2
                @Override // io.reactivex.p468c.AbstractC17772f
                /* renamed from: a */
                public void mo17150a() throws Exception {
                    C4513a.this.f13167c.mo7925a(3000, "close WebSocket");
                    if (C4501d.this.f13146e) {
                        String str = C4501d.this.f13147f;
                        Log.d(str, C4513a.this.f13166b + " --> cancel ");
                    }
                }
            });
        }
    }
}
