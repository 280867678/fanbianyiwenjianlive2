package com.coloros.ocs.base.common.p130a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.coloros.ocs.base.AbstractC4019b;
import com.coloros.ocs.base.common.AuthResult;
import com.coloros.ocs.base.common.C4059a;
import com.coloros.ocs.base.common.CapabilityInfo;
import com.coloros.ocs.base.common.p130a.C4060a;
import com.coloros.ocs.base.p128a.C4014b;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

/* renamed from: com.coloros.ocs.base.common.a.b */
/* loaded from: classes2.dex */
public abstract class AbstractC4073b<T extends IBinder> implements C4060a.AbstractC4070f {

    /* renamed from: a */
    static final String f11815a = "b";

    /* renamed from: c */
    Context f11817c;

    /* renamed from: d */
    CapabilityInfo f11818d;

    /* renamed from: f */
    AbstractC4093m f11820f;

    /* renamed from: h */
    AbstractC4019b f11822h;

    /* renamed from: i */
    private Looper f11823i;

    /* renamed from: k */
    private HandlerC4087i f11825k;

    /* renamed from: m */
    private boolean f11827m;

    /* renamed from: b */
    volatile int f11816b = 4;

    /* renamed from: e */
    AbstractC4073b<T>.ServiceConnectionC4076a f11819e = null;

    /* renamed from: j */
    private Queue<C4083h> f11824j = new LinkedList();

    /* renamed from: g */
    HandlerC4088j f11821g = null;

    /* renamed from: l */
    private int f11826l = 3;

    /* renamed from: n */
    private IBinder.DeathRecipient f11828n = new IBinder.DeathRecipient() { // from class: com.coloros.ocs.base.common.a.b.2
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            C4014b.m57130d(AbstractC4073b.f11815a, "binderDied()");
            AbstractC4073b.this.f11819e = null;
            if (!(AbstractC4073b.this.f11822h == null || AbstractC4073b.this.f11822h.asBinder() == null || !AbstractC4073b.this.f11822h.asBinder().isBinderAlive())) {
                AbstractC4073b.this.f11822h.asBinder().unlinkToDeath(AbstractC4073b.this.f11828n, 0);
                AbstractC4073b.this.f11822h = null;
            }
            if (AbstractC4073b.this.f11827m && AbstractC4073b.this.f11818d != null) {
                AbstractC4073b.this.f11816b = 13;
                AbstractC4073b.this.mo57017a();
            }
        }
    };

    /* renamed from: l */
    public abstract String mo56989l();

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC4073b(Context context, Looper looper) {
        if (context != null) {
            this.f11817c = context;
            if (looper != null) {
                this.f11823i = looper;
                this.f11825k = HandlerC4087i.m56947a(this);
                String str = f11815a;
                StringBuilder sb = new StringBuilder("build client, ");
                sb.append(mo56989l() == null ? "" : mo56989l());
                C4014b.m57132b(str, sb.toString());
                return;
            }
            throw new NullPointerException("Looper must not be null");
        }
        throw new NullPointerException("null reference");
    }

    @RequiresApi(api = 4)
    /* renamed from: p */
    private static Intent m56985p() {
        Intent intent = new Intent("com.coloros.opencapabilityservice");
        C4014b.m57133a(f11815a, "packageName = ".concat("com.coloros.ocs.opencapabilityservice"));
        intent.setComponent(new ComponentName("com.coloros.ocs.opencapabilityservice", "com.coloros.ocs.opencapabilityservice.service.ColorOcsService"));
        return intent;
    }

    @Override // com.coloros.ocs.base.common.p130a.C4060a.AbstractC4070f
    @RequiresApi(api = 4)
    /* renamed from: a */
    public void mo57017a() {
        m57007a(true);
    }

    /* renamed from: a */
    private void m57007a(boolean z) {
        if (z) {
            this.f11826l = 3;
        }
        C4014b.m57132b(f11815a, "connect");
        this.f11816b = 2;
        this.f11819e = new ServiceConnectionC4076a(this, (byte) 0);
        boolean bindService = this.f11817c.getApplicationContext().bindService(m56985p(), this.f11819e, 1);
        C4014b.m57131c(f11815a, "connect state ".concat(String.valueOf(bindService)));
        if (!bindService) {
            m56984q();
        }
    }

    /* renamed from: q */
    private void m56984q() {
        C4014b.m57131c(f11815a, "retry");
        int i = this.f11826l;
        if (i != 0) {
            this.f11826l = i - 1;
            m57007a(false);
            return;
        }
        this.f11818d = m57005b(3);
        m57016a(3);
        AbstractC4093m mVar = this.f11820f;
        if (mVar != null) {
            mVar.mo56920a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public final void m56990k() {
        AbstractC4073b<T>.ServiceConnectionC4076a aVar;
        if (!this.f11827m && (aVar = this.f11819e) != null && aVar != null) {
            C4014b.m57132b(f11815a, "disconnect service.");
            this.f11817c.getApplicationContext().unbindService(this.f11819e);
            this.f11816b = 5;
            if (!this.f11827m) {
                this.f11822h = null;
            }
        }
    }

    @Override // com.coloros.ocs.base.common.p130a.C4060a.AbstractC4070f
    /* renamed from: b */
    public void mo57006b() {
        if (this.f11819e != null) {
            C4014b.m57131c(f11815a, "disconnect service.");
            this.f11818d = null;
            this.f11817c.getApplicationContext().unbindService(this.f11819e);
            this.f11816b = 4;
        }
    }

    /* renamed from: r */
    private void m56983r() {
        if (!mo57002c()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    @Override // com.coloros.ocs.base.common.p130a.C4060a.AbstractC4070f
    /* renamed from: i */
    public T mo56992i() {
        m56983r();
        return (T) this.f11818d.m57037d();
    }

    @Override // com.coloros.ocs.base.common.p130a.C4060a.AbstractC4070f
    /* renamed from: h */
    public int mo56993h() {
        m56983r();
        return this.f11818d.m57039b();
    }

    @Override // com.coloros.ocs.base.common.p130a.C4060a.AbstractC4070f
    /* renamed from: j */
    public AuthResult mo56991j() {
        return this.f11818d.m57038c();
    }

    @Override // com.coloros.ocs.base.common.p130a.C4060a.AbstractC4070f
    /* renamed from: g */
    public String mo56995g() {
        return this.f11817c.getPackageName();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m57015a(@Nullable Handler handler) {
        HandlerC4088j jVar = this.f11821g;
        if (jVar == null) {
            if (handler == null) {
                this.f11821g = new HandlerC4088j(this.f11823i, this.f11825k);
            } else {
                this.f11821g = new HandlerC4088j(handler.getLooper(), this.f11825k);
            }
        } else if (handler != null && jVar.getLooper() != handler.getLooper()) {
            C4014b.m57132b(f11815a, "the new handler looper is not the same as the old one.");
        }
    }

    @Override // com.coloros.ocs.base.common.p130a.C4060a.AbstractC4070f
    /* renamed from: a */
    public void mo57011a(AbstractC4082g gVar, @Nullable Handler handler) {
        CapabilityInfo capabilityInfo = this.f11818d;
        if (capabilityInfo == null || capabilityInfo.m57038c() == null || this.f11818d.m57038c().m57042e() != 1001) {
            m57015a(handler);
            this.f11821g.f11856a = gVar;
        } else if (gVar != null) {
            gVar.onConnectionSucceed();
        }
    }

    @Override // com.coloros.ocs.base.common.p130a.C4060a.AbstractC4070f
    /* renamed from: a */
    public void mo57012a(AbstractC4081f fVar, @Nullable Handler handler) {
        CapabilityInfo capabilityInfo = this.f11818d;
        if (capabilityInfo == null || capabilityInfo.m57038c() == null || this.f11818d.m57038c().m57042e() == 1001) {
            m57015a(handler);
            this.f11821g.f11857b = fVar;
        } else if (fVar != null) {
            fVar.m56956a(new C4059a(this.f11818d.m57038c().m57042e()));
        }
    }

    @Override // com.coloros.ocs.base.common.p130a.C4060a.AbstractC4070f
    /* renamed from: a */
    public void mo57008a(AbstractC4093m mVar) {
        this.f11820f = mVar;
    }

    @Override // com.coloros.ocs.base.common.p130a.C4060a.AbstractC4070f
    /* renamed from: d */
    public Looper mo57000d() {
        return this.f11823i;
    }

    @Override // com.coloros.ocs.base.common.p130a.C4060a.AbstractC4070f
    /* renamed from: c */
    public boolean mo57002c() {
        return this.f11816b == 1 || this.f11816b == 5;
    }

    @Override // com.coloros.ocs.base.common.p130a.C4060a.AbstractC4070f
    /* renamed from: e */
    public boolean mo56998e() {
        return this.f11816b == 2;
    }

    @Override // com.coloros.ocs.base.common.p130a.C4060a.AbstractC4070f
    /* renamed from: a */
    public <T> void mo57010a(C4083h<T> hVar) {
        if (!mo57002c()) {
            if (this.f11816b == 13) {
                m57009a((C4083h) hVar, true);
            } else {
                m57009a((C4083h) hVar, false);
            }
        } else if (this.f11827m) {
            AbstractC4019b bVar = this.f11822h;
            if (bVar == null || bVar.asBinder() == null || !this.f11822h.asBinder().isBinderAlive()) {
                m57009a((C4083h) hVar, true);
            } else {
                m57003b(hVar);
            }
        } else {
            m57003b(hVar);
        }
    }

    /* renamed from: a */
    private void m57009a(C4083h hVar, boolean z) {
        C4014b.m57132b(f11815a, "add taskListenerHolder to queue,but whether is connect ".concat(String.valueOf(z)));
        this.f11824j.add(hVar);
        if (z) {
            m57007a(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public final void m56988m() {
        while (this.f11824j.size() > 0) {
            C4014b.m57132b(f11815a, "handleQue");
            m57003b(this.f11824j.poll());
        }
        C4014b.m57132b(f11815a, "task queue is end");
    }

    /* renamed from: b */
    private void m57003b(C4083h hVar) {
        CapabilityInfo capabilityInfo = this.f11818d;
        if (capabilityInfo != null && capabilityInfo.m57038c() != null) {
            if (this.f11818d.m57038c().m57042e() == 1001) {
                hVar.m56954a(0);
            } else {
                hVar.m56954a(this.f11818d.m57038c().m57042e());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m57016a(int i) {
        C4014b.m57132b(f11815a, "handleAuthenticateFailure");
        if (this.f11821g == null) {
            m57015a((Handler) null);
        }
        Message obtain = Message.obtain();
        obtain.what = 101;
        obtain.arg1 = i;
        this.f11821g.sendMessage(obtain);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public final void m56987n() {
        C4014b.m57132b(f11815a, "onReconnectSucceed");
        this.f11816b = 1;
        try {
            this.f11818d.m57040a(this.f11822h.mo57114a(mo56989l(), "1.0.1"));
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        m56988m();
        m56990k();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static CapabilityInfo m57005b(int i) {
        return new CapabilityInfo(new ArrayList(), 1, new AuthResult("", 0, 0, i, new byte[0]));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.coloros.ocs.base.common.a.b$a */
    /* loaded from: classes2.dex */
    public class ServiceConnectionC4076a implements ServiceConnection {
        private ServiceConnectionC4076a() {
        }

        /* synthetic */ ServiceConnectionC4076a(AbstractC4073b bVar, byte b) {
            this();
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            C4014b.m57132b(AbstractC4073b.f11815a, "onServiceConnected");
            AbstractC4073b.this.f11822h = AbstractC4019b.AbstractBinderC4021b.m57117a(iBinder);
            try {
                AbstractC4073b.this.f11822h.asBinder().linkToDeath(AbstractC4073b.this.f11828n, 0);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
            if (AbstractC4073b.this.f11818d == null) {
                C4014b.m57132b(AbstractC4073b.f11815a, "handle authenticate");
                AbstractC4073b.this.f11825k.sendEmptyMessage(3);
                return;
            }
            C4014b.m57132b(AbstractC4073b.f11815a, "handle reconnect");
            Message obtain = Message.obtain();
            obtain.what = 4;
            AbstractC4073b.this.f11825k.sendMessage(obtain);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            C4014b.m57130d(AbstractC4073b.f11815a, "onServiceDisconnected()");
            AbstractC4073b.this.f11816b = 13;
            AbstractC4073b.this.f11819e = null;
            AbstractC4073b.this.f11822h = null;
        }
    }
}
