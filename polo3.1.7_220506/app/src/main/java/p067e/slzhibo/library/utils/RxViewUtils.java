package p067e.slzhibo.library.utils;

import android.content.Context;
import android.view.View;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.rxlifecycle2.android.ActivityEvent;
import com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity;
import java.util.concurrent.TimeUnit;
import p067e.slzhibo.library.ui.view.widget.rxbinding2.view.RxView;
import io1.reactivex.ObservableTransformer;
import io1.reactivex.Observer;

/* renamed from: e.t.a.i.v */
/* loaded from: classes2.dex */
public class RxViewUtils {

    /* compiled from: RxViewUtils.java */
    /* renamed from: e.t.a.i.v$a */
    /* loaded from: classes2.dex */
    public class C6053a extends SimpleRxObserver<Object> {

        /* renamed from: b */
        public final /* synthetic */ AbstractC6055c f20326b;

        public C6053a(RxViewUtils vVar, AbstractC6055c cVar) {
            this.f20326b = cVar;
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            AbstractC6055c cVar = this.f20326b;
            if (cVar != null) {
                cVar.mo1118a(obj);
            }
        }
    }

    /* compiled from: RxViewUtils.java */
    /* renamed from: e.t.a.i.v$b */
    /* loaded from: classes2.dex */
    public class C6054b extends SimpleRxObserver<Object> {

        /* renamed from: b */
        public final /* synthetic */ AbstractC6055c f20327b;

        public C6054b(RxViewUtils vVar, AbstractC6055c cVar) {
            this.f20327b = cVar;
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            AbstractC6055c cVar = this.f20327b;
            if (cVar != null) {
                cVar.mo1118a(obj);
            }
        }
    }

    /* compiled from: RxViewUtils.java */
    /* renamed from: e.t.a.i.v$c */
    /* loaded from: classes2.dex */
    public interface AbstractC6055c {
        /* renamed from: a */
        void mo1118a(Object obj);
    }

    /* compiled from: RxViewUtils.java */
    /* renamed from: e.t.a.i.v$d */
    /* loaded from: classes2.dex */
    public static class C6056d {

        /* renamed from: a */
        public static final RxViewUtils f20328a = new RxViewUtils(null);
    }

    public /* synthetic */ RxViewUtils(C6053a aVar) {
        this();
    }

    /* renamed from: a */
    public static RxViewUtils m1121a() {
        return C6056d.f20328a;
    }

    public RxViewUtils() {
    }

    /* renamed from: a */
    public void m1120a(View view, int i, AbstractC6055c cVar) {
        m1119a(view, i, TimeUnit.MILLISECONDS, cVar);
    }

    /* renamed from: a */
    public void m1119a(View view, long j, TimeUnit timeUnit, AbstractC6055c cVar) {
        if (view != null) {
            Context context = view.getContext();
            if (context instanceof RxAppCompatActivity) {
                RxView.m2838a(view).m486c(j, timeUnit).m508a((ObservableTransformer<? super Object, ? extends R>) ((RxAppCompatActivity) context).bindUntilEvent(ActivityEvent.DESTROY)).mo118a(new C6053a(this, cVar));
            } else {
                RxView.m2838a(view).m486c(j, timeUnit).mo118a((Observer<? super Object>) new C6054b(this, cVar));
            }
        }
    }
}
