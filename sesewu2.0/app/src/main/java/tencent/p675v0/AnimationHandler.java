package tencent.p675v0;

import android.view.Choreographer;
import java.util.ArrayList;
import tencent.p643u.SimpleArrayMap;

/* renamed from: tencent.v0.a */
/* loaded from: classes.dex */
public class AnimationHandler {

    /* renamed from: g */
    public static final ThreadLocal<AnimationHandler> f21642g = new ThreadLocal<>();

    /* renamed from: d */
    public AbstractC5694c f21646d;

    /* renamed from: a */
    public final SimpleArrayMap<AbstractC5693b, Long> f21643a = new SimpleArrayMap<>();

    /* renamed from: b */
    public final ArrayList<AbstractC5693b> f21644b = new ArrayList<>();

    /* renamed from: c */
    public final C5692a f21645c = new C5692a();

    /* renamed from: e */
    public long f21647e = 0;

    /* renamed from: f */
    public boolean f21648f = false;

    /* compiled from: AnimationHandler.java */
    /* renamed from: tencent.v0.a$a */
    /* loaded from: classes.dex */
    public class C5692a {
        public C5692a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0046 A[SYNTHETIC] */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void m2950a() {
            /*
                r10 = this;
                tencent.v0.a r0 = tencent.p675v0.AnimationHandler.this
                long r1 = android.os.SystemClock.uptimeMillis()
                r0.f21647e = r1
                tencent.v0.a r0 = tencent.p675v0.AnimationHandler.this
                long r1 = r0.f21647e
                long r3 = android.os.SystemClock.uptimeMillis()
                r5 = 0
                r6 = r5
            L12:
                java.util.ArrayList<tencent.v0.a$b> r7 = r0.f21644b
                int r7 = r7.size()
                if (r6 >= r7) goto L49
                java.util.ArrayList<tencent.v0.a$b> r7 = r0.f21644b
                java.lang.Object r7 = r7.get(r6)
                tencent.v0.a$b r7 = (tencent.p675v0.AnimationHandler.AbstractC5693b) r7
                if (r7 != 0) goto L25
                goto L46
            L25:
                tencent.u.h<tencent.v0.a$b, java.lang.Long> r8 = r0.f21643a
                r9 = 0
                java.lang.Object r8 = r8.getOrDefault(r7, r9)
                java.lang.Long r8 = (java.lang.Long) r8
                if (r8 != 0) goto L31
                goto L3e
            L31:
                long r8 = r8.longValue()
                int r8 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
                if (r8 >= 0) goto L40
                tencent.u.h<tencent.v0.a$b, java.lang.Long> r8 = r0.f21643a
                r8.remove(r7)
            L3e:
                r8 = 1
                goto L41
            L40:
                r8 = r5
            L41:
                if (r8 == 0) goto L46
                r7.mo2949a(r1)
            L46:
                int r6 = r6 + 1
                goto L12
            L49:
                boolean r1 = r0.f21648f
                if (r1 == 0) goto L67
                java.util.ArrayList<tencent.v0.a$b> r1 = r0.f21644b
                int r1 = r1.size()
            L53:
                int r1 = r1 + (-1)
                if (r1 < 0) goto L65
                java.util.ArrayList<tencent.v0.a$b> r2 = r0.f21644b
                java.lang.Object r2 = r2.get(r1)
                if (r2 != 0) goto L53
                java.util.ArrayList<tencent.v0.a$b> r2 = r0.f21644b
                r2.remove(r1)
                goto L53
            L65:
                r0.f21648f = r5
            L67:
                tencent.v0.a r0 = tencent.p675v0.AnimationHandler.this
                java.util.ArrayList<tencent.v0.a$b> r0 = r0.f21644b
                int r0 = r0.size()
                if (r0 <= 0) goto L8b
                tencent.v0.a r0 = tencent.p675v0.AnimationHandler.this
                tencent.v0.a$c r1 = r0.f21646d
                if (r1 != 0) goto L80
                tencent.v0.a$d r1 = new tencent.v0.a$d
                tencent.v0.a$a r2 = r0.f21645c
                r1.<init>(r2)
                r0.f21646d = r1
            L80:
                tencent.v0.a$c r0 = r0.f21646d
                tencent.v0.a$d r0 = (tencent.p675v0.AnimationHandler.C5695d) r0
                android.view.Choreographer r1 = r0.f21650b
                android.view.Choreographer$FrameCallback r0 = r0.f21651c
                r1.postFrameCallback(r0)
            L8b:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p675v0.AnimationHandler.C5692a.m2950a():void");
        }
    }

    /* compiled from: AnimationHandler.java */
    /* renamed from: tencent.v0.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC5693b {
        /* renamed from: a */
        boolean mo2949a(long j);
    }

    /* compiled from: AnimationHandler.java */
    /* renamed from: tencent.v0.a$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC5694c {

        /* renamed from: a */
        public final C5692a f21649a;

        public AbstractC5694c(C5692a aVar) {
            this.f21649a = aVar;
        }
    }

    /* compiled from: AnimationHandler.java */
    /* renamed from: tencent.v0.a$d */
    /* loaded from: classes.dex */
    public static class C5695d extends AbstractC5694c {

        /* renamed from: b */
        public final Choreographer f21650b = Choreographer.getInstance();

        /* renamed from: c */
        public final Choreographer.FrameCallback f21651c = new Choreographer$FrameCallbackC5696a();

        /* compiled from: AnimationHandler.java */
        /* renamed from: tencent.v0.a$d$a */
        /* loaded from: classes.dex */
        public class Choreographer$FrameCallbackC5696a implements Choreographer.FrameCallback {
            public Choreographer$FrameCallbackC5696a() {
            }

            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long j) {
                C5695d.this.f21649a.m2950a();
            }
        }

        public C5695d(C5692a aVar) {
            super(aVar);
        }
    }

    /* renamed from: a */
    public static AnimationHandler m2951a() {
        ThreadLocal<AnimationHandler> threadLocal = f21642g;
        if (threadLocal.get() == null) {
            threadLocal.set(new AnimationHandler());
        }
        return threadLocal.get();
    }
}
