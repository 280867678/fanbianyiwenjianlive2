package com.jakewharton.rxbinding2.p261b;

import android.database.DataSetObserver;
import android.widget.Adapter;
import com.jakewharton.rxbinding2.AbstractC7743a;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.AbstractC17742ag;
import io.reactivex.p464a.AbstractC17726a;

/* renamed from: com.jakewharton.rxbinding2.b.c */
/* loaded from: classes4.dex */
final class C7915c<T extends Adapter> extends AbstractC7743a<T> {

    /* renamed from: a */
    private final T f25916a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7915c(T t) {
        this.f25916a = t;
    }

    @Override // com.jakewharton.rxbinding2.AbstractC7743a
    /* renamed from: b */
    protected void mo43747b(AbstractC17742ag<? super T> agVar) {
        if (C7951c.m43716a(agVar)) {
            C7916a aVar = new C7916a(this.f25916a, agVar);
            this.f25916a.registerDataSetObserver(aVar.f25917a);
            agVar.onSubscribe(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public T mo43748a() {
        return this.f25916a;
    }

    /* renamed from: com.jakewharton.rxbinding2.b.c$a */
    /* loaded from: classes4.dex */
    static final class C7916a<T extends Adapter> extends AbstractC17726a {

        /* renamed from: a */
        final DataSetObserver f25917a;

        /* renamed from: b */
        private final T f25918b;

        C7916a(final T t, final AbstractC17742ag<? super T> agVar) {
            this.f25918b = t;
            this.f25917a = new DataSetObserver() { // from class: com.jakewharton.rxbinding2.b.c.a.1
                @Override // android.database.DataSetObserver
                public void onChanged() {
                    if (!C7916a.this.isDisposed()) {
                        agVar.onNext(t);
                    }
                }
            };
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25918b.unregisterDataSetObserver(this.f25917a);
        }
    }
}
