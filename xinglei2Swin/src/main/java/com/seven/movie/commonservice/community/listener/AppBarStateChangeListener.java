package com.seven.movie.commonservice.community.listener;

import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener;

public abstract class AppBarStateChangeListener implements OnOffsetChangedListener {
    private State mCurrentState = State.IDLE;

    public enum State {
        EXPANDED,
        COLLAPSED,
        IDLE
    }

    public abstract void onStateChanged(AppBarLayout appBarLayout, State state);

    public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
        State state;
        if (i == 0) {
            i = this.mCurrentState;
            state = State.EXPANDED;
            if (i != state) {
                onStateChanged(appBarLayout, state);
            }
            this.mCurrentState = State.EXPANDED;
        } else if (Math.abs(i) >= appBarLayout.getTotalScrollRange()) {
            i = this.mCurrentState;
            state = State.COLLAPSED;
            if (i != state) {
                onStateChanged(appBarLayout, state);
            }
            this.mCurrentState = State.COLLAPSED;
        } else {
            i = this.mCurrentState;
            state = State.IDLE;
            if (i != state) {
                onStateChanged(appBarLayout, state);
            }
            this.mCurrentState = State.IDLE;
        }
    }
}
