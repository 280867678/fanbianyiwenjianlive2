package com.p271e.p272a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.p271e.p272a.NetworkRequestHandler;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Dispatcher.java */
/* renamed from: com.e.a.i */
/* loaded from: classes.dex */
public class C2979i {

    /* renamed from: b */
    final Context f14656b;

    /* renamed from: c */
    final ExecutorService f14657c;

    /* renamed from: d */
    final Downloader f14658d;

    /* renamed from: j */
    final Handler f14664j;

    /* renamed from: k */
    final AbstractC2975d f14665k;

    /* renamed from: l */
    final Stats f14666l;

    /* renamed from: o */
    final boolean f14669o;

    /* renamed from: p */
    boolean f14670p;

    /* renamed from: a */
    final HandlerThreadC2982b f14655a = new HandlerThreadC2982b();

    /* renamed from: e */
    final Map<String, BitmapHunter> f14659e = new LinkedHashMap();

    /* renamed from: f */
    final Map<Object, Action> f14660f = new WeakHashMap();

    /* renamed from: g */
    final Map<Object, Action> f14661g = new WeakHashMap();

    /* renamed from: h */
    final Set<Object> f14662h = new HashSet();

    /* renamed from: i */
    final Handler f14663i = new HandlerC2980a(this.f14655a.getLooper(), this);

    /* renamed from: m */
    final List<BitmapHunter> f14667m = new ArrayList(4);

    /* renamed from: n */
    final C2983c f14668n = new C2983c(this);

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2979i(Context context, ExecutorService executorService, Handler handler, Downloader jVar, AbstractC2975d dVar, Stats aaVar) {
        this.f14655a.start();
        C2962ae.m10203a(this.f14655a.getLooper());
        this.f14656b = context;
        this.f14657c = executorService;
        this.f14658d = jVar;
        this.f14664j = handler;
        this.f14665k = dVar;
        this.f14666l = aaVar;
        this.f14670p = C2962ae.m10186d(this.f14656b);
        this.f14669o = C2962ae.m10190b(context, "android.permission.ACCESS_NETWORK_STATE");
        this.f14668n.m10127a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m10148a(Action aVar) {
        Handler handler = this.f14663i;
        handler.sendMessage(handler.obtainMessage(1, aVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m10139b(Action aVar) {
        Handler handler = this.f14663i;
        handler.sendMessage(handler.obtainMessage(2, aVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m10146a(BitmapHunter cVar) {
        Handler handler = this.f14663i;
        handler.sendMessage(handler.obtainMessage(4, cVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m10138b(BitmapHunter cVar) {
        Handler handler = this.f14663i;
        handler.sendMessageDelayed(handler.obtainMessage(5, cVar), 500L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m10134c(BitmapHunter cVar) {
        Handler handler = this.f14663i;
        handler.sendMessage(handler.obtainMessage(6, cVar));
    }

    /* renamed from: a */
    void m10149a(NetworkInfo networkInfo) {
        Handler handler = this.f14663i;
        handler.sendMessage(handler.obtainMessage(9, networkInfo));
    }

    /* renamed from: a */
    void m10142a(boolean z) {
        Handler handler = this.f14663i;
        handler.sendMessage(handler.obtainMessage(10, z ? 1 : 0, 0));
    }

    /* renamed from: c */
    void m10135c(Action aVar) {
        m10147a(aVar, true);
    }

    /* renamed from: a */
    void m10147a(Action aVar, boolean z) {
        if (this.f14662h.contains(aVar.m10230l())) {
            this.f14661g.put(aVar.m10238d(), aVar);
            if (aVar.m10232j().f14725l) {
                String a = aVar.f14570b.m10077a();
                C2962ae.m10193a("Dispatcher", "paused", a, "because tag '" + aVar.m10230l() + "' is paused");
                return;
            }
            return;
        }
        BitmapHunter cVar = this.f14659e.get(aVar.m10237e());
        if (cVar != null) {
            cVar.m10180a(aVar);
        } else if (!this.f14657c.isShutdown()) {
            BitmapHunter a2 = BitmapHunter.m10179a(aVar.m10232j(), this, this.f14665k, this.f14666l, aVar);
            a2.f14637n = this.f14657c.submit(a2);
            this.f14659e.put(aVar.m10237e(), a2);
            if (z) {
                this.f14660f.remove(aVar.m10238d());
            }
            if (aVar.m10232j().f14725l) {
                C2962ae.m10194a("Dispatcher", "enqueued", aVar.f14570b.m10077a());
            }
        } else if (aVar.m10232j().f14725l) {
            C2962ae.m10193a("Dispatcher", "ignored", aVar.f14570b.m10077a(), "because shut down");
        }
    }

    /* renamed from: d */
    void m10133d(Action aVar) {
        String e = aVar.m10237e();
        BitmapHunter cVar = this.f14659e.get(e);
        if (cVar != null) {
            cVar.m10171b(aVar);
            if (cVar.m10172b()) {
                this.f14659e.remove(e);
                if (aVar.m10232j().f14725l) {
                    C2962ae.m10194a("Dispatcher", "canceled", aVar.m10239c().m10077a());
                }
            }
        }
        if (this.f14662h.contains(aVar.m10230l())) {
            this.f14661g.remove(aVar.m10238d());
            if (aVar.m10232j().f14725l) {
                C2962ae.m10193a("Dispatcher", "canceled", aVar.m10239c().m10077a(), "because paused request got canceled");
            }
        }
        Action remove = this.f14660f.remove(aVar.m10238d());
        if (remove != null && remove.m10232j().f14725l) {
            C2962ae.m10193a("Dispatcher", "canceled", remove.m10239c().m10077a(), "from replaying");
        }
    }

    /* renamed from: a */
    void m10144a(Object obj) {
        if (this.f14662h.add(obj)) {
            Iterator<BitmapHunter> it2 = this.f14659e.values().iterator();
            while (it2.hasNext()) {
                BitmapHunter next = it2.next();
                boolean z = next.m10163j().f14725l;
                Action i = next.m10164i();
                List<Action> k = next.m10162k();
                boolean z2 = k != null && !k.isEmpty();
                if (i != null || z2) {
                    if (i != null && i.m10230l().equals(obj)) {
                        next.m10171b(i);
                        this.f14661g.put(i.m10238d(), i);
                        if (z) {
                            C2962ae.m10193a("Dispatcher", "paused", i.f14570b.m10077a(), "because tag '" + obj + "' was paused");
                        }
                    }
                    if (z2) {
                        for (int size = k.size() - 1; size >= 0; size--) {
                            Action aVar = k.get(size);
                            if (aVar.m10230l().equals(obj)) {
                                next.m10171b(aVar);
                                this.f14661g.put(aVar.m10238d(), aVar);
                                if (z) {
                                    C2962ae.m10193a("Dispatcher", "paused", aVar.f14570b.m10077a(), "because tag '" + obj + "' was paused");
                                }
                            }
                        }
                    }
                    if (next.m10172b()) {
                        it2.remove();
                        if (z) {
                            C2962ae.m10193a("Dispatcher", "canceled", C2962ae.m10202a(next), "all actions paused");
                        }
                    }
                }
            }
        }
    }

    /* renamed from: b */
    void m10137b(Object obj) {
        if (this.f14662h.remove(obj)) {
            ArrayList arrayList = null;
            Iterator<Action> it2 = this.f14661g.values().iterator();
            while (it2.hasNext()) {
                Action next = it2.next();
                if (next.m10230l().equals(obj)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(next);
                    it2.remove();
                }
            }
            if (arrayList != null) {
                Handler handler = this.f14664j;
                handler.sendMessage(handler.obtainMessage(13, arrayList));
            }
        }
    }

    /* renamed from: d */
    void m10132d(BitmapHunter cVar) {
        if (!cVar.m10170c()) {
            boolean z = false;
            if (this.f14657c.isShutdown()) {
                m10145a(cVar, false);
                return;
            }
            NetworkInfo networkInfo = null;
            if (this.f14669o) {
                networkInfo = ((ConnectivityManager) C2962ae.m10206a(this.f14656b, "connectivity")).getActiveNetworkInfo();
            }
            boolean z2 = networkInfo != null && networkInfo.isConnected();
            boolean a = cVar.m10173a(this.f14670p, networkInfo);
            boolean d = cVar.m10169d();
            if (!a) {
                if (this.f14669o && d) {
                    z = true;
                }
                m10145a(cVar, z);
                if (z) {
                    m10129f(cVar);
                }
            } else if (!this.f14669o || z2) {
                if (cVar.m10163j().f14725l) {
                    C2962ae.m10194a("Dispatcher", "retrying", C2962ae.m10202a(cVar));
                }
                if (cVar.m10161l() instanceof NetworkRequestHandler.C2988a) {
                    cVar.f14632i |= NetworkPolicy.NO_CACHE.f14710d;
                }
                cVar.f14637n = this.f14657c.submit(cVar);
            } else {
                m10145a(cVar, d);
                if (d) {
                    m10129f(cVar);
                }
            }
        }
    }

    /* renamed from: e */
    void m10130e(BitmapHunter cVar) {
        if (MemoryPolicy.m10107b(cVar.m10166g())) {
            this.f14665k.mo10116a(cVar.m10167f(), cVar.m10168e());
        }
        this.f14659e.remove(cVar.m10167f());
        m10128g(cVar);
        if (cVar.m10163j().f14725l) {
            C2962ae.m10193a("Dispatcher", "batched", C2962ae.m10202a(cVar), "for completion");
        }
    }

    /* renamed from: a */
    void m10150a() {
        ArrayList arrayList = new ArrayList(this.f14667m);
        this.f14667m.clear();
        Handler handler = this.f14664j;
        handler.sendMessage(handler.obtainMessage(8, arrayList));
        m10143a((List<BitmapHunter>) arrayList);
    }

    /* renamed from: a */
    void m10145a(BitmapHunter cVar, boolean z) {
        if (cVar.m10163j().f14725l) {
            String a = C2962ae.m10202a(cVar);
            StringBuilder sb = new StringBuilder();
            sb.append("for error");
            sb.append(z ? " (will replay)" : "");
            C2962ae.m10193a("Dispatcher", "batched", a, sb.toString());
        }
        this.f14659e.remove(cVar.m10167f());
        m10128g(cVar);
    }

    /* renamed from: b */
    void m10136b(boolean z) {
        this.f14670p = z;
    }

    /* renamed from: b */
    void m10140b(NetworkInfo networkInfo) {
        ExecutorService executorService = this.f14657c;
        if (executorService instanceof PicassoExecutorService) {
            ((PicassoExecutorService) executorService).m10079a(networkInfo);
        }
        if (networkInfo != null && networkInfo.isConnected()) {
            m10141b();
        }
    }

    /* renamed from: b */
    private void m10141b() {
        if (!this.f14660f.isEmpty()) {
            Iterator<Action> it2 = this.f14660f.values().iterator();
            while (it2.hasNext()) {
                Action next = it2.next();
                it2.remove();
                if (next.m10232j().f14725l) {
                    C2962ae.m10194a("Dispatcher", "replaying", next.m10239c().m10077a());
                }
                m10147a(next, false);
            }
        }
    }

    /* renamed from: f */
    private void m10129f(BitmapHunter cVar) {
        Action i = cVar.m10164i();
        if (i != null) {
            m10131e(i);
        }
        List<Action> k = cVar.m10162k();
        if (k != null) {
            int size = k.size();
            for (int i2 = 0; i2 < size; i2++) {
                m10131e(k.get(i2));
            }
        }
    }

    /* renamed from: e */
    private void m10131e(Action aVar) {
        Object d = aVar.m10238d();
        if (d != null) {
            aVar.f14579k = true;
            this.f14660f.put(d, aVar);
        }
    }

    /* renamed from: g */
    private void m10128g(BitmapHunter cVar) {
        if (!cVar.m10170c()) {
            this.f14667m.add(cVar);
            if (!this.f14663i.hasMessages(7)) {
                this.f14663i.sendEmptyMessageDelayed(7, 200L);
            }
        }
    }

    /* renamed from: a */
    private void m10143a(List<BitmapHunter> list) {
        if (!(list == null || list.isEmpty() || !list.get(0).m10163j().f14725l)) {
            StringBuilder sb = new StringBuilder();
            for (BitmapHunter cVar : list) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(C2962ae.m10202a(cVar));
            }
            C2962ae.m10194a("Dispatcher", "delivered", sb.toString());
        }
    }

    /* compiled from: Dispatcher.java */
    /* renamed from: com.e.a.i$a */
    /* loaded from: classes.dex */
    private static class HandlerC2980a extends Handler {

        /* renamed from: a */
        private final C2979i f14671a;

        public HandlerC2980a(Looper looper, C2979i iVar) {
            super(looper);
            this.f14671a = iVar;
        }

        @Override // android.os.Handler
        public void handleMessage(final Message message) {
            boolean z = false;
            switch (message.what) {
                case 1:
                    this.f14671a.m10135c((Action) message.obj);
                    return;
                case 2:
                    this.f14671a.m10133d((Action) message.obj);
                    return;
                case 3:
                case 8:
                default:
                    Picasso.f14714a.post(new Runnable() { // from class: com.e.a.i.a.1
                        @Override // java.lang.Runnable
                        public void run() {
                            throw new AssertionError("Unknown handler message received: " + message.what);
                        }
                    });
                    return;
                case 4:
                    this.f14671a.m10130e((BitmapHunter) message.obj);
                    return;
                case 5:
                    this.f14671a.m10132d((BitmapHunter) message.obj);
                    return;
                case 6:
                    this.f14671a.m10145a((BitmapHunter) message.obj, false);
                    return;
                case 7:
                    this.f14671a.m10150a();
                    return;
                case 9:
                    this.f14671a.m10140b((NetworkInfo) message.obj);
                    return;
                case 10:
                    C2979i iVar = this.f14671a;
                    if (message.arg1 == 1) {
                        z = true;
                    }
                    iVar.m10136b(z);
                    return;
                case 11:
                    this.f14671a.m10144a(message.obj);
                    return;
                case 12:
                    this.f14671a.m10137b(message.obj);
                    return;
            }
        }
    }

    /* compiled from: Dispatcher.java */
    /* renamed from: com.e.a.i$b */
    /* loaded from: classes.dex */
    static class HandlerThreadC2982b extends HandlerThread {
        HandlerThreadC2982b() {
            super("Picasso-Dispatcher", 10);
        }
    }

    /* compiled from: Dispatcher.java */
    /* renamed from: com.e.a.i$c */
    /* loaded from: classes.dex */
    static class C2983c extends BroadcastReceiver {

        /* renamed from: a */
        private final C2979i f14674a;

        C2983c(C2979i iVar) {
            this.f14674a = iVar;
        }

        /* renamed from: a */
        void m10127a() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.AIRPLANE_MODE");
            if (this.f14674a.f14669o) {
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            }
            this.f14674a.f14656b.registerReceiver(this, intentFilter);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                String action = intent.getAction();
                if ("android.intent.action.AIRPLANE_MODE".equals(action)) {
                    if (intent.hasExtra("state")) {
                        this.f14674a.m10142a(intent.getBooleanExtra("state", false));
                    }
                } else if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
                    this.f14674a.m10149a(((ConnectivityManager) C2962ae.m10206a(context, "connectivity")).getActiveNetworkInfo());
                }
            }
        }
    }
}
