package e.t.a.i;

import android.content.Context;
import android.view.View;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.rxlifecycle2.android.ActivityEvent;
import com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity;
import f.a.q;
import f.a.r;
import java.util.concurrent.TimeUnit;

/* compiled from: RxViewUtils.java */
/* loaded from: classes2.dex */
public class v {

    /* compiled from: RxViewUtils.java */
    /* loaded from: classes2.dex */
    public class a extends SimpleRxObserver<Object> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ c f14075b;

        public a(v vVar, c cVar) {
            this.f14075b = cVar;
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            c cVar = this.f14075b;
            if (cVar != null) {
                cVar.a(obj);
            }
        }
    }

    /* compiled from: RxViewUtils.java */
    /* loaded from: classes2.dex */
    public class b extends SimpleRxObserver<Object> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ c f14076b;

        public b(v vVar, c cVar) {
            this.f14076b = cVar;
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            c cVar = this.f14076b;
            if (cVar != null) {
                cVar.a(obj);
            }
        }
    }

    /* compiled from: RxViewUtils.java */
    /* loaded from: classes2.dex */
    public interface c {
        void a(Object obj);
    }

    /* compiled from: RxViewUtils.java */
    /* loaded from: classes2.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        public static final v f14077a = new v(null);
    }

    public /* synthetic */ v(a aVar) {
        this();
    }

    public static v a() {
        return d.f14077a;
    }

    public v() {
    }

    public void a(View view, int i2, c cVar) {
        a(view, i2, TimeUnit.MILLISECONDS, cVar);
    }

    public void a(View view, long j, TimeUnit timeUnit, c cVar) {
        if (view != null) {
            Context context = view.getContext();
            if (context instanceof RxAppCompatActivity) {
                e.t.a.h.f.k.a0.c.a.a(view).c(j, timeUnit).a((q<? super Object, ? extends R>) ((RxAppCompatActivity) context).bindUntilEvent(ActivityEvent.DESTROY)).a(new a(this, cVar));
            } else {
                e.t.a.h.f.k.a0.c.a.a(view).c(j, timeUnit).a((r<? super Object>) new b(this, cVar));
            }
        }
    }
}
