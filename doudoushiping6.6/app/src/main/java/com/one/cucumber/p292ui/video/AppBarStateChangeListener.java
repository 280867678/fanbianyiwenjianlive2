package com.one.cucumber.p292ui.video;

import android.support.design.widget.AppBarLayout;

/* renamed from: com.one.cucumber.ui.video.AppBarStateChangeListener */
/* loaded from: classes4.dex */
public abstract class AppBarStateChangeListener implements AppBarLayout.AbstractC0347a {

    /* renamed from: a */
    private State f34365a = State.IDLE;

    /* renamed from: com.one.cucumber.ui.video.AppBarStateChangeListener$State */
    /* loaded from: classes4.dex */
    public enum State {
        EXPANDED,
        COLLAPSED,
        IDLE
    }

    /* renamed from: a */
    public abstract void m37826a(AppBarLayout appBarLayout, State state, int i);

    @Override // android.support.design.widget.AppBarLayout.AbstractC0347a
    public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
        if (i == 0) {
            if (this.f34365a != State.EXPANDED) {
                m37826a(appBarLayout, State.EXPANDED, i);
            }
            this.f34365a = State.EXPANDED;
        } else if (Math.abs(i) >= appBarLayout.getTotalScrollRange()) {
            if (this.f34365a != State.COLLAPSED) {
                m37826a(appBarLayout, State.COLLAPSED, i);
            }
            this.f34365a = State.COLLAPSED;
        } else {
            if (this.f34365a != State.IDLE) {
                m37826a(appBarLayout, State.IDLE, i);
            }
            this.f34365a = State.IDLE;
        }
    }
}
