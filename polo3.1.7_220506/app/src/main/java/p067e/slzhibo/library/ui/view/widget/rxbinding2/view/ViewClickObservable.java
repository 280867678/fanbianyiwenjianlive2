package p067e.slzhibo.library.ui.view.widget.rxbinding2.view;

import android.view.View;
import com.slzhibo.library.ui.view.widget.rxbinding2.internal.Notification;
import p067e.slzhibo.library.ui.view.widget.rxbinding2.internal.C5792a;
import io1.reactivex.Observable;
import io1.reactivex.Observer;
import io1.reactivex.android.MainThreadDisposable;

/* renamed from: e.t.a.h.f.k.a0.c.b */
/* loaded from: classes2.dex */
public final class ViewClickObservable extends Observable<Object> {

    /* renamed from: b */
    public final View f19062b;

    /* compiled from: ViewClickObservable.java */
    /* renamed from: e.t.a.h.f.k.a0.c.b$a */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC5793a extends MainThreadDisposable implements View.OnClickListener {

        /* renamed from: b */
        public final View f19063b;

        /* renamed from: c */
        public final Observer<? super Object> f19064c;

        public View$OnClickListenerC5793a(View view, Observer<? super Object> rVar) {
            this.f19063b = view;
            this.f19064c = rVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!isDisposed()) {
                this.f19064c.onNext(Notification.INSTANCE);
            }
        }

        @Override // p481f.p482a.p504x.MainThreadDisposable
        public void onDispose() {
            this.f19063b.setOnClickListener(null);
        }
    }

    public ViewClickObservable(View view) {
        this.f19062b = view;
    }

    @Override // p481f.p482a.Observable
    /* renamed from: b */
    public void mo100b(Observer<? super Object> rVar) {
        if (C5792a.m2840a(rVar)) {
            View$OnClickListenerC5793a aVar = new View$OnClickListenerC5793a(this.f19062b, rVar);
            rVar.onSubscribe(aVar);
            this.f19062b.setOnClickListener(aVar);
        }
    }
}
