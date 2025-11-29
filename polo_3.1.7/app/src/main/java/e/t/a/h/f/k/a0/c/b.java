package e.t.a.h.f.k.a0.c;

import android.view.View;
import com.slzhibo.library.ui.view.widget.rxbinding2.internal.Notification;
import f.a.m;
import f.a.r;

/* compiled from: ViewClickObservable.java */
/* loaded from: classes2.dex */
public final class b extends m<Object> {

    /* renamed from: b  reason: collision with root package name */
    public final View f13139b;

    /* compiled from: ViewClickObservable.java */
    /* loaded from: classes2.dex */
    public static final class a extends f.a.x.a implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        public final View f13140b;

        /* renamed from: c  reason: collision with root package name */
        public final r<? super Object> f13141c;

        public a(View view, r<? super Object> rVar) {
            this.f13140b = view;
            this.f13141c = rVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!isDisposed()) {
                this.f13141c.onNext(Notification.INSTANCE);
            }
        }

        @Override // f.a.x.a
        public void onDispose() {
            this.f13140b.setOnClickListener(null);
        }
    }

    public b(View view) {
        this.f13139b = view;
    }

    @Override // f.a.m
    public void b(r<? super Object> rVar) {
        if (e.t.a.h.f.k.a0.b.a.a(rVar)) {
            a aVar = new a(this.f13139b, rVar);
            rVar.onSubscribe(aVar);
            this.f13139b.setOnClickListener(aVar);
        }
    }
}
