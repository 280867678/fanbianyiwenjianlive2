package com.kwad.sdk.mvp;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import com.kwad.sdk.api.core.ResContext;
import com.kwad.sdk.core.d.b;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes6.dex */
public class Presenter {

    /* renamed from: b  reason: collision with root package name */
    private View f3656b;
    private Object c;

    /* renamed from: a  reason: collision with root package name */
    private final List<Presenter> f3655a = new ArrayList();
    private PresenterState d = PresenterState.INIT;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public enum PresenterState {
        INIT(0) { // from class: com.kwad.sdk.mvp.Presenter.PresenterState.1
            @Override // com.kwad.sdk.mvp.Presenter.PresenterState
            public final void performCallState(Presenter presenter) {
            }
        },
        CREATE(1) { // from class: com.kwad.sdk.mvp.Presenter.PresenterState.2
            @Override // com.kwad.sdk.mvp.Presenter.PresenterState
            public final void performCallState(Presenter presenter) {
                for (Presenter presenter2 : presenter.f3655a) {
                    try {
                        presenter2.c(presenter.f3656b);
                    } catch (Exception e) {
                        com.kwad.sdk.service.a.a(e);
                        b.a(e);
                    }
                }
            }
        },
        BIND(2) { // from class: com.kwad.sdk.mvp.Presenter.PresenterState.3
            @Override // com.kwad.sdk.mvp.Presenter.PresenterState
            final void performCallState(Presenter presenter) {
                for (Presenter presenter2 : presenter.f3655a) {
                    try {
                        presenter2.a(presenter.c);
                    } catch (Exception e) {
                        com.kwad.sdk.service.a.a(e);
                        b.a(e);
                    }
                }
            }
        },
        UNBIND(3) { // from class: com.kwad.sdk.mvp.Presenter.PresenterState.4
            @Override // com.kwad.sdk.mvp.Presenter.PresenterState
            final void performCallState(Presenter presenter) {
                for (Presenter presenter2 : presenter.f3655a) {
                    try {
                        presenter2.o();
                    } catch (Exception e) {
                        com.kwad.sdk.service.a.a(e);
                        b.a(e);
                    }
                }
            }
        },
        DESTROY(4) { // from class: com.kwad.sdk.mvp.Presenter.PresenterState.5
            @Override // com.kwad.sdk.mvp.Presenter.PresenterState
            final void performCallState(Presenter presenter) {
                for (Presenter presenter2 : presenter.f3655a) {
                    try {
                        presenter2.p();
                    } catch (Exception e) {
                        com.kwad.sdk.service.a.a(e);
                        b.a(e);
                    }
                }
            }
        };
        
        private int mIndex;

        PresenterState(int i) {
            this.mIndex = i;
        }

        public int index() {
            return this.mIndex;
        }

        abstract void performCallState(Presenter presenter);
    }

    private boolean d() {
        return this.d.index() >= PresenterState.CREATE.index();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a() {
    }

    public final void a(Presenter presenter) {
        this.f3655a.add(presenter);
        if (!d() || presenter.d()) {
            return;
        }
        c(this.f3656b);
    }

    public final void a(Object obj) {
        if (this.d != PresenterState.INIT) {
            PresenterState presenterState = PresenterState.DESTROY;
        }
        if (this.d == PresenterState.BIND) {
            o();
        }
        this.d = PresenterState.BIND;
        this.c = obj;
        a();
        this.d.performCallState(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final <T extends View> T b(int i) {
        return (T) this.f3656b.findViewById(i);
    }

    public final void c(View view) {
        this.d = PresenterState.CREATE;
        this.f3656b = view;
        i_();
        this.d.performCallState(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void e_() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void i_() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void k_() {
    }

    public final void o() {
        this.d = PresenterState.UNBIND;
        k_();
        this.d.performCallState(this);
    }

    public final void p() {
        if (this.d == PresenterState.BIND) {
            o();
        }
        this.d = PresenterState.DESTROY;
        e_();
        this.d.performCallState(this);
    }

    public final View q() {
        return this.f3656b;
    }

    public final List<Presenter> r() {
        return this.f3655a;
    }

    public final Activity s() {
        Context u = u();
        HashSet hashSet = new HashSet();
        do {
            hashSet.add(u);
            if (!(u instanceof ContextWrapper)) {
                return null;
            }
            if (u instanceof Activity) {
                return (Activity) u;
            }
            if (u instanceof ResContext) {
                Context delegatedContext = ((ResContext) u).getDelegatedContext();
                if (delegatedContext instanceof Activity) {
                    return (Activity) delegatedContext;
                }
            }
            u = ((ContextWrapper) u).getBaseContext();
        } while (!hashSet.contains(u));
        return null;
    }

    public final Object t() {
        return this.c;
    }

    public final Context u() {
        View view = this.f3656b;
        if (view == null) {
            return null;
        }
        return view.getContext();
    }
}
