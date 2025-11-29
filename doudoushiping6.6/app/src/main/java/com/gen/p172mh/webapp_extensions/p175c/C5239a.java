package com.gen.p172mh.webapp_extensions.p175c;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import okhttp3.AbstractC19983ag;
import okhttp3.AbstractC19985ah;
import okhttp3.C19971ab;
import okhttp3.C20164z;
import okio.ByteString;

/* renamed from: com.gen.mh.webapp_extensions.c.a */
/* loaded from: classes4.dex */
public class C5239a {

    /* renamed from: a */
    private Context f15564a;

    /* renamed from: b */
    private String f15565b;

    /* renamed from: c */
    private AbstractC19983ag f15566c;

    /* renamed from: d */
    private C20164z f15567d;

    /* renamed from: e */
    private C19971ab f15568e;

    /* renamed from: g */
    private boolean f15570g;

    /* renamed from: l */
    private AbstractC19985ah f15575l;

    /* renamed from: f */
    private int f15569f = -1;

    /* renamed from: h */
    private boolean f15571h = false;

    /* renamed from: j */
    private Handler f15573j = new Handler(Looper.getMainLooper());

    /* renamed from: k */
    private int f15574k = 0;

    /* renamed from: m */
    private Runnable f15576m = new Runnable() { // from class: com.gen.mh.webapp_extensions.c.a.1
        @Override // java.lang.Runnable
        public void run() {
            Log.i("websocket", "服务器重连中。。。");
            C5239a.this.m52268g();
        }
    };

    /* renamed from: i */
    private Lock f15572i = new ReentrantLock();

    /* renamed from: a */
    public void m52276a(AbstractC19985ah ahVar) {
        this.f15575l = ahVar;
    }

    /* renamed from: a */
    public void m52277a(AbstractC19983ag agVar) {
        this.f15566c = agVar;
    }

    public C5239a(C5241a aVar) {
        this.f15564a = aVar.f15578a;
        this.f15565b = aVar.f15579b;
        this.f15570g = aVar.f15580c;
        this.f15567d = aVar.f15581d;
    }

    /* renamed from: a */
    public void m52284a() {
        if (this.f15567d == null) {
            this.f15567d = new C20164z.C20166a().m7522c(true).m7525c();
        }
        if (this.f15568e == null) {
            this.f15568e = new C19971ab.C19972a().m8558a(this.f15565b).m8544d();
        }
        this.f15567d.m7574v().m7796d();
        try {
            this.f15572i.lockInterruptibly();
            this.f15567d.mo7595a(this.f15568e, this.f15575l);
            this.f15572i.unlock();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: b */
    public synchronized int m52274b() {
        return this.f15569f;
    }

    /* renamed from: a */
    public synchronized void m52283a(int i) {
        this.f15569f = i;
    }

    /* renamed from: c */
    public void m52272c() {
        this.f15571h = false;
        m52268g();
    }

    /* renamed from: a */
    public void m52282a(int i, String str) {
        this.f15571h = true;
        m52273b(i, str);
    }

    /* renamed from: e */
    private void m52270e() {
        if (!(!this.f15570g) && !this.f15571h) {
            Log.e("WsManager", "reconnectCount2222222[" + this.f15574k + "]");
            if (!m52281a(this.f15564a)) {
                m52283a(-1);
                Log.e("WsManager", "[请您检查网络，未连接]");
            }
            m52283a(2);
            Log.e("WsManager", "reconnectCount11111111[" + this.f15574k + "]");
            int i = this.f15574k;
            this.f15573j.postDelayed(this.f15576m, 10000L);
            Log.e("WsManager", "reconnectCount[" + this.f15574k + "]");
            this.f15574k = this.f15574k + 1;
        }
    }

    /* renamed from: f */
    private void m52269f() {
        this.f15573j.removeCallbacks(this.f15576m);
        this.f15574k = 0;
    }

    /* renamed from: d */
    public void m52271d() {
        m52269f();
    }

    /* renamed from: b */
    private void m52273b(int i, String str) {
        if (str == null) {
            str = "normal_close";
        }
        if (this.f15569f != -1) {
            m52269f();
            AbstractC19983ag agVar = this.f15566c;
            if (agVar != null && !agVar.mo7925a(i, str)) {
                Log.e("websocket", "服务器连接失败");
            }
            m52283a(-1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public synchronized void m52268g() {
        m52281a(this.f15564a);
        int b = m52274b();
        if (!(b == 0 || b == 1)) {
            m52283a(0);
            m52284a();
        }
    }

    /* renamed from: a */
    public boolean m52278a(String str) {
        return m52279a((Object) str);
    }

    /* renamed from: a */
    public boolean m52275a(ByteString byteString) {
        return m52279a((Object) byteString);
    }

    /* renamed from: a */
    private boolean m52279a(Object obj) {
        AbstractC19983ag agVar = this.f15566c;
        boolean z = false;
        if (agVar != null && this.f15569f == 1) {
            if (obj instanceof String) {
                z = agVar.mo7921a((String) obj);
            } else if (obj instanceof ByteString) {
                z = agVar.mo7917a((ByteString) obj);
            }
            if (!z) {
                m52270e();
            }
        }
        return z;
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: a */
    private boolean m52281a(Context context) {
        NetworkInfo activeNetworkInfo;
        if (context == null || (activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo()) == null) {
            return false;
        }
        return activeNetworkInfo.isAvailable();
    }

    /* renamed from: com.gen.mh.webapp_extensions.c.a$a */
    /* loaded from: classes4.dex */
    public static final class C5241a {

        /* renamed from: a */
        private Context f15578a;

        /* renamed from: b */
        private String f15579b;

        /* renamed from: c */
        private boolean f15580c = true;

        /* renamed from: d */
        private C20164z f15581d;

        public C5241a(Context context) {
            this.f15578a = context;
        }

        /* renamed from: a */
        public C5241a m52265a(String str) {
            this.f15579b = str;
            return this;
        }

        /* renamed from: a */
        public C5241a m52263a(boolean z) {
            this.f15580c = z;
            return this;
        }

        /* renamed from: a */
        public C5241a m52264a(C20164z zVar) {
            this.f15581d = zVar;
            return this;
        }

        /* renamed from: a */
        public C5239a m52267a() {
            return new C5239a(this);
        }
    }
}
