package p522h.p523a.p524a;

import android.os.Looper;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p522h.p523a.p524a.Logger;
import p522h.p523a.p524a.MainThreadSupport;
import p522h.p523a.p524a.p525q.AndroidLogger;
import p522h.p523a.p524a.p526r.SubscriberInfoIndex;

/* renamed from: h.a.a.d */
/* loaded from: classes2.dex */
public class EventBusBuilder {

    /* renamed from: m */
    public static final ExecutorService f20953m = Executors.newCachedThreadPool();

    /* renamed from: e */
    public boolean f20958e;

    /* renamed from: g */
    public boolean f20960g;

    /* renamed from: h */
    public boolean f20961h;

    /* renamed from: j */
    public List<SubscriberInfoIndex> f20963j;

    /* renamed from: k */
    public Logger f20964k;

    /* renamed from: l */
    public MainThreadSupport f20965l;

    /* renamed from: a */
    public boolean f20954a = true;

    /* renamed from: b */
    public boolean f20955b = true;

    /* renamed from: c */
    public boolean f20956c = true;

    /* renamed from: d */
    public boolean f20957d = true;

    /* renamed from: f */
    public boolean f20959f = true;

    /* renamed from: i */
    public ExecutorService f20962i = f20953m;

    /* renamed from: c */
    public static Object m305c() {
        try {
            return Looper.getMainLooper();
        } catch (RuntimeException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public Logger m307a() {
        Logger fVar = this.f20964k;
        return fVar != null ? fVar : Logger.C6263a.m304a();
    }

    /* renamed from: b */
    public MainThreadSupport m306b() {
        Object c;
        MainThreadSupport gVar = this.f20965l;
        if (gVar != null) {
            return gVar;
        }
        if (!AndroidLogger.m281a() || (c = m305c()) == null) {
            return null;
        }
        return new MainThreadSupport.C6265a((Looper) c);
    }
}
