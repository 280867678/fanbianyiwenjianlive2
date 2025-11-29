package org.greenrobot.eventbus;

import android.os.Looper;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.greenrobot.eventbus.Logger;
import org.greenrobot.eventbus.MainThreadSupport;
import org.greenrobot.eventbus.meta.SubscriberInfoIndex;

/* loaded from: classes3.dex */
public class EventBusBuilder {

    /* renamed from: a */
    public static final ExecutorService f44259a = Executors.newCachedThreadPool();

    /* renamed from: f */
    public boolean f44264f;

    /* renamed from: h */
    public boolean f44266h;

    /* renamed from: i */
    public boolean f44267i;

    /* renamed from: k */
    public List<SubscriberInfoIndex> f44269k;

    /* renamed from: l */
    public Logger f44270l;

    /* renamed from: m */
    public MainThreadSupport f44271m;

    /* renamed from: b */
    public boolean f44260b = true;

    /* renamed from: c */
    public boolean f44261c = true;

    /* renamed from: d */
    public boolean f44262d = true;

    /* renamed from: e */
    public boolean f44263e = true;

    /* renamed from: g */
    public boolean f44265g = true;

    /* renamed from: j */
    public ExecutorService f44268j = f44259a;

    /* renamed from: a */
    public Object m402a() {
        try {
            return Looper.getMainLooper();
        } catch (RuntimeException unused) {
            return null;
        }
    }

    /* renamed from: b */
    public Logger m401b() {
        Logger logger = this.f44270l;
        return logger != null ? logger : (!Logger.AndroidLogger.m399a() || m402a() == null) ? new Logger.SystemOutLogger() : new Logger.AndroidLogger("EventBus");
    }

    /* renamed from: c */
    public MainThreadSupport m400c() {
        Object a;
        MainThreadSupport mainThreadSupport = this.f44271m;
        if (mainThreadSupport != null) {
            return mainThreadSupport;
        }
        if (!Logger.AndroidLogger.m399a() || (a = m402a()) == null) {
            return null;
        }
        return new MainThreadSupport.AndroidHandlerMainThreadSupport((Looper) a);
    }
}
