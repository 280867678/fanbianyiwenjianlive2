package e.t.a.i;

import android.content.Context;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.rxlifecycle2.LifecycleProvider;
import com.slzhibo.library.utils.rxlifecycle2.android.ActivityEvent;
import com.slzhibo.library.utils.rxlifecycle2.android.FragmentEvent;
import com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity;
import f.a.m;
import java.util.concurrent.TimeUnit;

/* compiled from: RxTimerUtils.java */
/* loaded from: classes2.dex */
public class u {

    /* compiled from: RxTimerUtils.java */
    /* loaded from: classes2.dex */
    public class a extends SimpleRxObserver<Long> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ d f14071b;

        public a(u uVar, d dVar) {
            this.f14071b = dVar;
        }

        /* renamed from: a */
        public void accept(Long l) {
            d dVar = this.f14071b;
            if (dVar != null) {
                dVar.a(l.longValue());
            }
        }
    }

    /* compiled from: RxTimerUtils.java */
    /* loaded from: classes2.dex */
    public class b extends SimpleRxObserver<Long> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ d f14072b;

        public b(u uVar, d dVar) {
            this.f14072b = dVar;
        }

        /* renamed from: a */
        public void accept(Long l) {
            d dVar = this.f14072b;
            if (dVar != null) {
                dVar.a(l.longValue());
            }
        }
    }

    /* compiled from: RxTimerUtils.java */
    /* loaded from: classes2.dex */
    public class c extends SimpleRxObserver<Long> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ d f14073b;

        public c(u uVar, d dVar) {
            this.f14073b = dVar;
        }

        /* renamed from: a */
        public void accept(Long l) {
            d dVar = this.f14073b;
            if (dVar != null) {
                dVar.a(l.longValue());
            }
        }
    }

    /* compiled from: RxTimerUtils.java */
    /* loaded from: classes2.dex */
    public interface d {
        void a(long j);
    }

    /* compiled from: RxTimerUtils.java */
    /* loaded from: classes2.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        public static final u f14074a = new u(null);
    }

    public /* synthetic */ u(a aVar) {
        this();
    }

    public static u a() {
        return e.f14074a;
    }

    public u() {
    }

    public void a(Context context, long j, TimeUnit timeUnit, d dVar) {
        if (context instanceof RxAppCompatActivity) {
            m.e(j, timeUnit).a(f.a.x.c.a.a()).a(((RxAppCompatActivity) context).bindUntilEvent(ActivityEvent.DESTROY)).a(new a(this, dVar));
        } else {
            m.e(j, timeUnit).a(f.a.x.c.a.a()).a(new b(this, dVar));
        }
    }

    public void a(LifecycleProvider<FragmentEvent> lifecycleProvider, long j, TimeUnit timeUnit, d dVar) {
        m.e(j, timeUnit).a(f.a.x.c.a.a()).a(lifecycleProvider.bindUntilEvent(FragmentEvent.DESTROY)).a(new c(this, dVar));
    }
}
