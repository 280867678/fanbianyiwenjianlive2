package com.coloros.ocs.base.common.p130a;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.coloros.ocs.base.common.AuthResult;
import com.coloros.ocs.base.common.C4059a;
import com.coloros.ocs.base.common.HandlerC4094b;
import com.coloros.ocs.base.common.p130a.C4060a;
import com.coloros.ocs.base.common.p130a.C4060a.AbstractC4064d;
import com.coloros.ocs.base.common.p131b.C4096b;
import com.coloros.ocs.base.internal.C4098a;
import com.coloros.ocs.base.p128a.C4014b;
import com.coloros.ocs.base.p128a.C4015c;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.coloros.ocs.base.common.a.k */
/* loaded from: classes2.dex */
public class C4089k<O extends C4060a.AbstractC4064d> implements Handler.Callback {

    /* renamed from: d */
    private static volatile C4089k f11860d;

    /* renamed from: e */
    private static Map<C4060a.C4071g, AbstractC4078d> f11861e = new ConcurrentHashMap();

    /* renamed from: f */
    private static Map<C4060a.C4071g, AbstractC4078d> f11862f = new ConcurrentHashMap();

    /* renamed from: a */
    HandlerC4094b f11863a;

    /* renamed from: b */
    private Context f11864b;

    /* renamed from: c */
    private Looper f11865c;

    /* renamed from: a */
    public static C4089k m56945a(Context context) {
        if (f11860d == null) {
            synchronized (C4089k.class) {
                if (f11860d == null) {
                    HandlerThread handlerThread = new HandlerThread("ColorApiManager", 9);
                    handlerThread.start();
                    f11860d = new C4089k(context, handlerThread.getLooper());
                }
            }
        }
        return f11860d;
    }

    private C4089k(Context context, Looper looper) {
        this.f11864b = context.getApplicationContext();
        this.f11865c = looper;
        this.f11863a = new HandlerC4094b(this.f11865c, this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m56939a(final AbstractC4077c cVar, C4098a aVar) {
        C4015c.m57128a(cVar, "colorApi not be null");
        C4015c.m57128a(aVar, "clientsettings not be null");
        if (!f11861e.containsKey(cVar.m56980a().m57027c())) {
            C4014b.m57132b("ColorApiManager", "addColorClient");
            final C4092l lVar = new C4092l(this.f11864b, cVar.m56980a(), cVar.f11832a, aVar);
            lVar.mo56929a(new AbstractC4093m() { // from class: com.coloros.ocs.base.common.a.k.1
                @Override // com.coloros.ocs.base.common.p130a.AbstractC4093m
                /* renamed from: a */
                public final void mo56920a() {
                    C4089k.m56944a(cVar.m56980a().m57027c());
                    C4089k.f11862f.put(cVar.m56980a().m57027c(), lVar);
                }
            });
            C4014b.m57133a("TAG", "getClientKey " + cVar.m56980a().m57027c());
            f11861e.put(cVar.m56980a().m57027c(), lVar);
            C4014b.m57132b("ColorApiManager", "handlerConnect");
            Message obtainMessage = this.f11863a.obtainMessage();
            obtainMessage.what = 0;
            obtainMessage.obj = cVar;
            this.f11863a.sendMessage(obtainMessage);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m56941a(AbstractC4077c cVar, final AbstractC4082g gVar, @Nullable Handler handler) {
        AbstractC4078d dVar;
        C4015c.m57128a(cVar, "colorApi not be null");
        if (f11861e.containsKey(cVar.m56980a().m57027c()) && (dVar = f11861e.get(cVar.m56980a().m57027c())) != null) {
            if (cVar.m56971c()) {
                new Handler(handler == null ? Looper.getMainLooper() : handler.getLooper()) { // from class: com.coloros.ocs.base.common.a.k.2
                    @Override // android.os.Handler
                    public final void handleMessage(Message message) {
                        super.handleMessage(message);
                        gVar.onConnectionSucceed();
                    }
                }.sendEmptyMessage(0);
            } else {
                dVar.mo56931a(gVar, handler);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m56942a(AbstractC4077c cVar, AbstractC4081f fVar, @Nullable Handler handler) {
        AbstractC4078d dVar;
        C4015c.m57128a(cVar, "colorApi not be null");
        if (f11861e.containsKey(cVar.m56980a().m57027c())) {
            AbstractC4078d dVar2 = f11861e.get(cVar.m56980a().m57027c());
            if (dVar2 != null) {
                dVar2.mo56932a(fVar, handler);
            }
        } else if (f11862f.containsKey(cVar.m56980a().m57027c()) && (dVar = f11862f.get(cVar.m56980a().m57027c())) != null && fVar != null) {
            fVar.m56956a(new C4059a(m56938a(dVar)));
        }
    }

    /* renamed from: a */
    private static int m56938a(@NonNull AbstractC4078d dVar) {
        if (dVar.mo56921i() != null) {
            return dVar.mo56921i().m57042e();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static IBinder m56943a(AbstractC4077c cVar) {
        AbstractC4078d dVar;
        C4015c.m57128a(cVar, "colorApi not be null");
        if (!f11861e.containsKey(cVar.m56980a().m57027c()) || (dVar = f11861e.get(cVar.m56980a().m57027c())) == null) {
            return null;
        }
        return dVar.mo56923g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m56936b(AbstractC4077c cVar) {
        AbstractC4078d dVar;
        C4015c.m57128a(cVar, "colorApi not be null");
        if (!f11861e.containsKey(cVar.m56980a().m57027c()) || (dVar = f11861e.get(cVar.m56980a().m57027c())) == null) {
            return 0;
        }
        return dVar.mo56922h();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static AuthResult m56935c(AbstractC4077c cVar) {
        AbstractC4078d dVar;
        C4015c.m57128a(cVar, "colorApi not be null");
        if (!f11861e.containsKey(cVar.m56980a().m57027c()) || (dVar = f11861e.get(cVar.m56980a().m57027c())) == null) {
            return null;
        }
        return dVar.mo56921i();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static boolean m56934d(AbstractC4077c cVar) {
        AbstractC4078d dVar;
        C4015c.m57128a(cVar, "colorApi not be null");
        if (!f11861e.containsKey(cVar.m56980a().m57027c()) || (dVar = f11861e.get(cVar.m56980a().m57027c())) == null) {
            return false;
        }
        return dVar.mo56925e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <T> void m56940a(AbstractC4077c cVar, C4083h<T> hVar) {
        AbstractC4078d dVar;
        C4014b.m57132b("ColorApiManager", "addQueue " + cVar.getClass().getSimpleName());
        C4015c.m57128a(cVar, "colorApi not be null");
        if (f11861e.containsKey(cVar.m56980a().m57027c())) {
            AbstractC4078d dVar2 = f11861e.get(cVar.m56980a().m57027c());
            if (dVar2 != null) {
                dVar2.mo56930a(hVar);
            }
        } else if (f11862f.containsKey(cVar.m56980a().m57027c()) && (dVar = f11862f.get(cVar.m56980a().m57027c())) != null && hVar.m56951c() != null) {
            int a = m56938a(dVar);
            hVar.m56951c().mo56949a(hVar.m56955a(), a, C4096b.m56919a(a));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m56944a(C4060a.C4071g gVar) {
        f11861e.remove(gVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m56937b(C4060a.C4071g gVar) {
        f11862f.remove(gVar);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        AbstractC4078d dVar;
        AbstractC4077c cVar;
        AbstractC4078d dVar2;
        C4014b.m57132b("ColorApiManager", "handle message " + message.what);
        int i = message.what;
        if (i == 0) {
            C4014b.m57132b("ColorApiManager", "handle connect");
            AbstractC4077c cVar2 = (AbstractC4077c) message.obj;
            if (cVar2 == null || cVar2.m56980a().m57027c() == null || (dVar = f11861e.get(cVar2.m56980a().m57027c())) == null) {
                return false;
            }
            C4014b.m57133a("ColorApiManager", "colorApiClient is not null,will connect");
            dVar.mo56928b();
            return false;
        } else if (i != 1 || (cVar = (AbstractC4077c) message.obj) == null || cVar.m56980a().m57027c() == null || (dVar2 = f11861e.get(cVar.m56980a().m57027c())) == null) {
            return false;
        } else {
            C4014b.m57133a("ColorApiManager", "colorApiClient is not null,will disconnect");
            dVar2.mo56927c();
            m56944a(cVar.m56980a().m57027c());
            m56937b(cVar.m56980a().m57027c());
            return false;
        }
    }
}
