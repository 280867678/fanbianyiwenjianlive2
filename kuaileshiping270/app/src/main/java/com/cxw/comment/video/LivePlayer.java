package com.cxw.comment.video;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.cxw.comment.R$id;
import com.cxw.comment.R$layout;
import com.cxw.comment.ext.view.DYLoadingView;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.o000O00O;

/* loaded from: classes3.dex */
public final class LivePlayer extends o000O00O {
    public DYLoadingView dYLoading;
    public boolean init = true;

    /* loaded from: classes3.dex */
    public static final class OooO00o implements Runnable {
        public OooO00o() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ProgressBar progressBar = LivePlayer.this.bottomProgressBar;
            C1907tw.OooO0Oo(progressBar, "bottomProgressBar");
            C1768q.OooO0Oo(progressBar);
        }
    }

    public LivePlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.google.android.exoplayer2.util.o000O00O
    public void changeUIToPreparingPlaying() {
        super.changeUIToPreparingPlaying();
        ViewGroup viewGroup = this.bottomContainer;
        C1907tw.OooO0Oo(viewGroup, "bottomContainer");
        C1768q.OooO0Oo(viewGroup);
        ProgressBar progressBar = this.loadingProgressBar;
        C1907tw.OooO0Oo(progressBar, "loadingProgressBar");
        C1768q.OooO0Oo(progressBar);
        if (this.init) {
            ImageView imageView = this.posterImageView;
            C1907tw.OooO0Oo(imageView, "posterImageView");
            C1768q.OooO0oo(imageView);
        }
        DYLoadingView dYLoadingView = this.dYLoading;
        if (dYLoadingView != null) {
            C1768q.OooO0oo(dYLoadingView);
        }
        DYLoadingView dYLoadingView2 = this.dYLoading;
        if (dYLoadingView2 != null) {
            dYLoadingView2.OooO0oO();
        }
    }

    @Override // com.google.android.exoplayer2.util.o000O00O
    public void changeUiToPlayingShow() {
        super.changeUiToPlayingShow();
        ImageView imageView = this.startButton;
        C1907tw.OooO0Oo(imageView, "startButton");
        C1768q.OooO0Oo(imageView);
        ViewGroup viewGroup = this.bottomContainer;
        C1907tw.OooO0Oo(viewGroup, "bottomContainer");
        C1768q.OooO0Oo(viewGroup);
    }

    @Override // com.google.android.exoplayer2.util.o000O00O
    public void changeUiToPreparing() {
        super.changeUiToPreparing();
        ProgressBar progressBar = this.loadingProgressBar;
        C1907tw.OooO0Oo(progressBar, "loadingProgressBar");
        C1768q.OooO0Oo(progressBar);
        ImageView imageView = this.posterImageView;
        C1907tw.OooO0Oo(imageView, "posterImageView");
        C1768q.OooO0oo(imageView);
        DYLoadingView dYLoadingView = this.dYLoading;
        if (dYLoadingView != null) {
            C1768q.OooO0oo(dYLoadingView);
        }
        DYLoadingView dYLoadingView2 = this.dYLoading;
        if (dYLoadingView2 != null) {
            dYLoadingView2.OooO0oO();
        }
    }

    @Override // com.google.android.exoplayer2.util.o000O00O
    public void dissmissControlView() {
        super.dissmissControlView();
        post(new OooO00o());
    }

    @Override // com.google.android.exoplayer2.util.o000O00O, com.google.android.exoplayer2.util.o000O00
    public int getLayoutId() {
        return R$layout.tik_tok_layout_std;
    }

    @Override // com.google.android.exoplayer2.util.o000O00O, com.google.android.exoplayer2.util.o000O00
    public void init(Context context) {
        super.init(context);
        this.dYLoading = (DYLoadingView) findViewById(R$id.dy_loading);
    }

    @Override // com.google.android.exoplayer2.util.o000O00O, com.google.android.exoplayer2.util.o000O00
    public void onStateError() {
        super.onStateError();
        DYLoadingView dYLoadingView = this.dYLoading;
        if (dYLoadingView != null) {
            C1768q.OooO0Oo(dYLoadingView);
        }
        DYLoadingView dYLoadingView2 = this.dYLoading;
        if (dYLoadingView2 != null) {
            dYLoadingView2.OooO0oo();
        }
    }

    @Override // com.google.android.exoplayer2.util.o000O00O, com.google.android.exoplayer2.util.o000O00
    public void onStateNormal() {
        super.onStateNormal();
        ImageView imageView = this.startButton;
        C1907tw.OooO0Oo(imageView, "startButton");
        C1768q.OooO0Oo(imageView);
        ProgressBar progressBar = this.bottomProgressBar;
        C1907tw.OooO0Oo(progressBar, "bottomProgressBar");
        C1768q.OooO0Oo(progressBar);
    }

    @Override // com.google.android.exoplayer2.util.o000O00O, com.google.android.exoplayer2.util.o000O00
    public void onStatePlaying() {
        super.onStatePlaying();
        this.init = false;
        DYLoadingView dYLoadingView = this.dYLoading;
        if (dYLoadingView != null) {
            C1768q.OooO0Oo(dYLoadingView);
        }
        DYLoadingView dYLoadingView2 = this.dYLoading;
        if (dYLoadingView2 != null) {
            dYLoadingView2.OooO0oo();
        }
        ProgressBar progressBar = this.bottomProgressBar;
        C1907tw.OooO0Oo(progressBar, "bottomProgressBar");
        C1768q.OooO0Oo(progressBar);
    }

    @Override // com.google.android.exoplayer2.util.o000O00O, com.google.android.exoplayer2.util.o000O00
    public void reset() {
        super.reset();
        DYLoadingView dYLoadingView = this.dYLoading;
        if (dYLoadingView != null) {
            dYLoadingView.OooO0oo();
        }
    }
}
