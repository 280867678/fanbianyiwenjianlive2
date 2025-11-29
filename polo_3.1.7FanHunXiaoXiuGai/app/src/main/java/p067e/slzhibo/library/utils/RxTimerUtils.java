package p067e.slzhibo.library.utils;

import android.content.Context;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.rxlifecycle2.LifecycleProvider;
import com.slzhibo.library.utils.rxlifecycle2.android.ActivityEvent;
import com.slzhibo.library.utils.rxlifecycle2.android.FragmentEvent;
import com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity;
import java.util.concurrent.TimeUnit;
import io1.reactivex.Observable;
import io1.reactivex.android.schedulers.AndroidSchedulers;

/* renamed from: e.t.a.i.u */
/* loaded from: classes2.dex */
public class RxTimerUtils {

    /* compiled from: RxTimerUtils.java */
    /* renamed from: e.t.a.i.u$a */
    /* loaded from: classes2.dex */
    public class C6048a extends SimpleRxObserver<Long> {

        /* renamed from: b */
        public final /* synthetic */ AbstractC6051d f20322b;

        public C6048a(RxTimerUtils uVar, AbstractC6051d dVar) {
            this.f20322b = dVar;
        }

        /* renamed from: a */
        public void accept(Long l) {
            AbstractC6051d dVar = this.f20322b;
            if (dVar != null) {
                dVar.mo1123a(l.longValue());
            }
        }
    }

    /* compiled from: RxTimerUtils.java */
    /* renamed from: e.t.a.i.u$b */
    /* loaded from: classes2.dex */
    public class C6049b extends SimpleRxObserver<Long> {

        /* renamed from: b */
        public final /* synthetic */ AbstractC6051d f20323b;

        public C6049b(RxTimerUtils uVar, AbstractC6051d dVar) {
            this.f20323b = dVar;
        }

        /* renamed from: a */
        public void accept(Long l) {
            AbstractC6051d dVar = this.f20323b;
            if (dVar != null) {
                dVar.mo1123a(l.longValue());
            }
        }
    }

    /* compiled from: RxTimerUtils.java */
    /* renamed from: e.t.a.i.u$c */
    /* loaded from: classes2.dex */
    public class C6050c extends SimpleRxObserver<Long> {

        /* renamed from: b */
        public final /* synthetic */ AbstractC6051d f20324b;

        public C6050c(RxTimerUtils uVar, AbstractC6051d dVar) {
            this.f20324b = dVar;
        }

        /* renamed from: a */
        public void accept(Long l) {
            AbstractC6051d dVar = this.f20324b;
            if (dVar != null) {
                dVar.mo1123a(l.longValue());
            }
        }
    }

    /* compiled from: RxTimerUtils.java */
    /* renamed from: e.t.a.i.u$d */
    /* loaded from: classes2.dex */
    public interface AbstractC6051d {
        /* renamed from: a */
        void mo1123a(long j);
    }

    /* compiled from: RxTimerUtils.java */
    /* renamed from: e.t.a.i.u$e */
    /* loaded from: classes2.dex */
    public static class C6052e {

        /* renamed from: a */
        public static final RxTimerUtils f20325a = new RxTimerUtils(null);
    }

    public /* synthetic */ RxTimerUtils(C6048a aVar) {
        this();
    }

    /* renamed from: a */
    public static RxTimerUtils m1129a() {
        return C6052e.f20325a;
    }

    public RxTimerUtils() {
    }

    /* renamed from: a */
    public void m1128a(Context context, long j, TimeUnit timeUnit, AbstractC6051d dVar) {
        if (context instanceof RxAppCompatActivity) {
            Observable.m477e(j, timeUnit).m507a(AndroidSchedulers.m453a()).m508a(((RxAppCompatActivity) context).bindUntilEvent(ActivityEvent.DESTROY)).mo118a(new C6048a(this, dVar));
        } else {
            Observable.m477e(j, timeUnit).m507a(AndroidSchedulers.m453a()).mo118a(new C6049b(this, dVar));
        }
    }

    /* renamed from: a */
    public void m1127a(LifecycleProvider<FragmentEvent> lifecycleProvider, long j, TimeUnit timeUnit, AbstractC6051d dVar) {
        Observable.m477e(j, timeUnit).m507a(AndroidSchedulers.m453a()).m508a(lifecycleProvider.bindUntilEvent(FragmentEvent.DESTROY)).mo118a(new C6050c(this, dVar));
    }
}
