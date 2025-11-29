package com.seven.movie.player.mvp.ui.widget;

import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnTouchListener;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$PlayerDialogFrameLayout$PQswK4MTjvdKrrazy8fdDPzXkM0 implements OnTouchListener {
    private final /* synthetic */ PlayerDialogFrameLayout f$0;

    public /* synthetic */ -$$Lambda$PlayerDialogFrameLayout$PQswK4MTjvdKrrazy8fdDPzXkM0(PlayerDialogFrameLayout playerDialogFrameLayout) {
        this.f$0 = playerDialogFrameLayout;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f$0.lambda$setCanceledOnTouchOutside$0$PlayerDialogFrameLayout(view, motionEvent);
    }
}
