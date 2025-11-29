package com.fanchen.imovie.view.callback;

import com.google.android.material.appbar.AppBarLayout;

/* loaded from: classes.dex */
public abstract class AppBarStateChangeListener implements AppBarLayout.OnOffsetChangedListener {

    /* renamed from: a */
    public State f12978a = State.IDLE;

    /* loaded from: classes.dex */
    public enum State {
        EXPANDED,
        COLLAPSED,
        IDLE
    }

    @Override // com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
    /* renamed from: a */
    public final void mo8481a(AppBarLayout appBarLayout, int i) {
        if (i == 0) {
            State state = this.f12978a;
            State state2 = State.EXPANDED;
            if (state != state2) {
                m31463a(appBarLayout, state2);
            }
            this.f12978a = State.EXPANDED;
        } else if (Math.abs(i) >= appBarLayout.getTotalScrollRange()) {
            State state3 = this.f12978a;
            State state4 = State.COLLAPSED;
            if (state3 != state4) {
                m31463a(appBarLayout, state4);
            }
            this.f12978a = State.COLLAPSED;
        } else {
            State state5 = this.f12978a;
            State state6 = State.IDLE;
            if (state5 != state6) {
                m31463a(appBarLayout, state6);
            }
            this.f12978a = State.IDLE;
        }
    }

    /* renamed from: a */
    public abstract void m31463a(AppBarLayout appBarLayout, State state);
}
