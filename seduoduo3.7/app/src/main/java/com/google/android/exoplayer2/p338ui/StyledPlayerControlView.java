package com.google.android.exoplayer2.p338ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.res.ResourcesCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.C2980C;
import com.google.android.exoplayer2.ControlDispatcher;
import com.google.android.exoplayer2.DefaultControlDispatcher;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.PlaybackPreparer;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.p338ui.StyledPlayerControlView;
import com.google.android.exoplayer2.p338ui.TimeBar;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.MappingTrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.RepeatModeUtil;
import com.google.android.exoplayer2.util.Util;
import com.tencent.smtt.sdk.TbsReaderView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView */
/* loaded from: classes.dex */
public class StyledPlayerControlView extends FrameLayout {

    /* renamed from: A */
    public final Drawable f18843A;
    @Nullable

    /* renamed from: Aa */
    public View f18844Aa;

    /* renamed from: B */
    public final Drawable f18845B;
    @Nullable

    /* renamed from: Ba */
    public View f18846Ba;

    /* renamed from: C */
    public final float f18847C;
    @Nullable

    /* renamed from: Ca */
    public View f18848Ca;

    /* renamed from: D */
    public final float f18849D;

    /* renamed from: E */
    public final String f18850E;

    /* renamed from: F */
    public final String f18851F;

    /* renamed from: G */
    public final Drawable f18852G;

    /* renamed from: H */
    public final Drawable f18853H;

    /* renamed from: I */
    public final String f18854I;

    /* renamed from: J */
    public final String f18855J;

    /* renamed from: K */
    public final Drawable f18856K;

    /* renamed from: L */
    public final Drawable f18857L;

    /* renamed from: M */
    public final String f18858M;

    /* renamed from: N */
    public final String f18859N;
    @Nullable

    /* renamed from: O */
    public Player f18860O;

    /* renamed from: P */
    public ControlDispatcher f18861P;
    @Nullable

    /* renamed from: Q */
    public ProgressUpdateListener f18862Q;
    @Nullable

    /* renamed from: R */
    public PlaybackPreparer f18863R;
    @Nullable

    /* renamed from: S */
    public OnFullScreenModeChangedListener f18864S;

    /* renamed from: T */
    public boolean f18865T;

    /* renamed from: U */
    public boolean f18866U;

    /* renamed from: V */
    public boolean f18867V;

    /* renamed from: W */
    public boolean f18868W;

    /* renamed from: a */
    public final ComponentListener f18869a;

    /* renamed from: aa */
    public boolean f18870aa;

    /* renamed from: b */
    public final CopyOnWriteArrayList<VisibilityListener> f18871b;

    /* renamed from: ba */
    public int f18872ba;
    @Nullable

    /* renamed from: c */
    public final View f18873c;

    /* renamed from: ca */
    public int f18874ca;
    @Nullable

    /* renamed from: d */
    public final View f18875d;

    /* renamed from: da */
    public int f18876da;
    @Nullable

    /* renamed from: e */
    public final View f18877e;

    /* renamed from: ea */
    public long[] f18878ea;
    @Nullable

    /* renamed from: f */
    public final View f18879f;

    /* renamed from: fa */
    public boolean[] f18880fa;
    @Nullable

    /* renamed from: g */
    public final View f18881g;

    /* renamed from: ga */
    public long[] f18882ga;
    @Nullable

    /* renamed from: h */
    public final TextView f18883h;

    /* renamed from: ha */
    public boolean[] f18884ha;
    @Nullable

    /* renamed from: i */
    public final TextView f18885i;

    /* renamed from: ia */
    public long f18886ia;
    @Nullable

    /* renamed from: j */
    public final ImageView f18887j;

    /* renamed from: ja */
    public long f18888ja;
    @Nullable

    /* renamed from: k */
    public final ImageView f18889k;

    /* renamed from: ka */
    public long f18890ka;
    @Nullable

    /* renamed from: l */
    public final View f18891l;

    /* renamed from: la */
    public StyledPlayerControlViewLayoutManager f18892la;
    @Nullable

    /* renamed from: m */
    public final TextView f18893m;

    /* renamed from: ma */
    public Resources f18894ma;
    @Nullable

    /* renamed from: n */
    public final TextView f18895n;

    /* renamed from: na */
    public RecyclerView f18896na;
    @Nullable

    /* renamed from: o */
    public final TimeBar f18897o;

    /* renamed from: oa */
    public SettingsAdapter f18898oa;

    /* renamed from: p */
    public final StringBuilder f18899p;

    /* renamed from: pa */
    public PlaybackSpeedAdapter f18900pa;

    /* renamed from: q */
    public final Formatter f18901q;

    /* renamed from: qa */
    public PopupWindow f18902qa;

    /* renamed from: r */
    public final Timeline.Period f18903r;

    /* renamed from: ra */
    public boolean f18904ra;

    /* renamed from: s */
    public final Timeline.Window f18905s;

    /* renamed from: sa */
    public int f18906sa;

    /* renamed from: t */
    public final Runnable f18907t;
    @Nullable

    /* renamed from: ta */
    public DefaultTrackSelector f18908ta;

    /* renamed from: u */
    public final Drawable f18909u;

    /* renamed from: ua */
    public TrackSelectionAdapter f18910ua;

    /* renamed from: v */
    public final Drawable f18911v;

    /* renamed from: va */
    public TrackSelectionAdapter f18912va;

    /* renamed from: w */
    public final Drawable f18913w;

    /* renamed from: wa */
    public TrackNameProvider f18914wa;

    /* renamed from: x */
    public final String f18915x;
    @Nullable

    /* renamed from: xa */
    public ImageView f18916xa;

    /* renamed from: y */
    public final String f18917y;
    @Nullable

    /* renamed from: ya */
    public ImageView f18918ya;

    /* renamed from: z */
    public final String f18919z;
    @Nullable

    /* renamed from: za */
    public ImageView f18920za;

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$OnFullScreenModeChangedListener */
    /* loaded from: classes.dex */
    public interface OnFullScreenModeChangedListener {
        /* renamed from: a */
        void m26179a(boolean z);
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$ProgressUpdateListener */
    /* loaded from: classes.dex */
    public interface ProgressUpdateListener {
        /* renamed from: a */
        void m26174a(long j, long j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$SettingViewHolder */
    /* loaded from: classes.dex */
    public final class SettingViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public final TextView f18924a;

        /* renamed from: b */
        public final TextView f18925b;

        /* renamed from: c */
        public final ImageView f18926c;

        public SettingViewHolder(View view) {
            super(view);
            if (Util.f19577a < 26) {
                view.setFocusable(true);
            }
            this.f18924a = (TextView) view.findViewById(C3120R.C3123id.exo_main_text);
            this.f18925b = (TextView) view.findViewById(C3120R.C3123id.exo_sub_text);
            this.f18926c = (ImageView) view.findViewById(C3120R.C3123id.exo_icon);
            view.setOnClickListener(new View.OnClickListener() { // from class: c.b.a.a.n.m
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    StyledPlayerControlView.SettingViewHolder.this.m26173a(view2);
                }
            });
        }

        /* renamed from: a */
        public /* synthetic */ void m26173a(View view) {
            StyledPlayerControlView.this.m26228b(getAdapterPosition());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$SubSettingViewHolder */
    /* loaded from: classes.dex */
    public static class SubSettingViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public final TextView f18930a;

        /* renamed from: b */
        public final View f18931b;

        public SubSettingViewHolder(View view) {
            super(view);
            if (Util.f19577a < 26) {
                view.setFocusable(true);
            }
            this.f18930a = (TextView) view.findViewById(C3120R.C3123id.exo_text);
            this.f18931b = view.findViewById(C3120R.C3123id.exo_check);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$TrackInfo */
    /* loaded from: classes.dex */
    public static final class TrackInfo {

        /* renamed from: a */
        public final int f18932a;

        /* renamed from: b */
        public final int f18933b;

        /* renamed from: c */
        public final int f18934c;

        /* renamed from: d */
        public final String f18935d;

        /* renamed from: e */
        public final boolean f18936e;

        public TrackInfo(int i, int i2, int i3, String str, boolean z) {
            this.f18932a = i;
            this.f18933b = i2;
            this.f18934c = i3;
            this.f18935d = str;
            this.f18936e = z;
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$VisibilityListener */
    /* loaded from: classes.dex */
    public interface VisibilityListener {
        /* renamed from: c */
        void mo26074c(int i);
    }

    static {
        ExoPlayerLibraryInfo.m30543a("goog.exo.ui");
    }

    public StyledPlayerControlView(Context context) {
        this(context, null);
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    public static boolean m26252a(int i) {
        return i == 90 || i == 89 || i == 85 || i == 79 || i == 126 || i == 127 || i == 87 || i == 88;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlaybackSpeed(float f) {
        Player player = this.f18860O;
        if (player != null) {
            this.f18861P.mo30766a(player, player.mo30226a().m30285a(f));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return m26250a(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    @Nullable
    public Player getPlayer() {
        return this.f18860O;
    }

    public int getRepeatToggleModes() {
        return this.f18876da;
    }

    public boolean getShowShuffleButton() {
        return this.f18892la.m26144b(this.f18889k);
    }

    public boolean getShowSubtitleButton() {
        return this.f18892la.m26144b(this.f18916xa);
    }

    public int getShowTimeoutMs() {
        return this.f18872ba;
    }

    public boolean getShowVrButton() {
        return this.f18892la.m26144b(this.f18891l);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f18892la.m26127h();
        this.f18866U = true;
        if (m26221d()) {
            this.f18892la.m26121l();
        }
        m26209j();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f18892la.m26125i();
        this.f18866U = false;
        removeCallbacks(this.f18907t);
        this.f18892la.m26122k();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.f18892la.m26147a(z, i, i2, i3, i4);
    }

    public void setAnimationEnabled(boolean z) {
        this.f18892la.m26148a(z);
    }

    public void setControlDispatcher(ControlDispatcher controlDispatcher) {
        if (this.f18861P != controlDispatcher) {
            this.f18861P = controlDispatcher;
            m26205l();
        }
    }

    public void setOnFullScreenModeChangedListener(@Nullable OnFullScreenModeChangedListener onFullScreenModeChangedListener) {
        this.f18864S = onFullScreenModeChangedListener;
        boolean z = true;
        m26246a((View) this.f18918ya, onFullScreenModeChangedListener != null);
        ImageView imageView = this.f18920za;
        if (onFullScreenModeChangedListener == null) {
            z = false;
        }
        m26246a((View) imageView, z);
    }

    @Deprecated
    public void setPlaybackPreparer(@Nullable PlaybackPreparer playbackPreparer) {
        this.f18863R = playbackPreparer;
    }

    public void setPlayer(@Nullable Player player) {
        boolean z = true;
        Assertions.m25710b(Looper.myLooper() == Looper.getMainLooper());
        if (!(player == null || player.mo30145n() == Looper.getMainLooper())) {
            z = false;
        }
        Assertions.m25714a(z);
        Player player2 = this.f18860O;
        if (player2 != player) {
            if (player2 != null) {
                player2.mo30215a(this.f18869a);
            }
            this.f18860O = player;
            if (player != null) {
                player.mo30183b(this.f18869a);
            }
            if (player instanceof ExoPlayer) {
                TrackSelector d = ((ExoPlayer) player).mo30164d();
                if (d instanceof DefaultTrackSelector) {
                    this.f18908ta = (DefaultTrackSelector) d;
                }
            } else {
                this.f18908ta = null;
            }
            m26209j();
        }
    }

    public void setProgressUpdateListener(@Nullable ProgressUpdateListener progressUpdateListener) {
        this.f18862Q = progressUpdateListener;
    }

    public void setRepeatToggleModes(int i) {
        this.f18876da = i;
        Player player = this.f18860O;
        boolean z = false;
        if (player != null) {
            int repeatMode = player.getRepeatMode();
            if (i == 0 && repeatMode != 0) {
                this.f18861P.mo30769a(this.f18860O, 0);
            } else if (i == 1 && repeatMode == 2) {
                this.f18861P.mo30769a(this.f18860O, 1);
            } else if (i == 2 && repeatMode == 1) {
                this.f18861P.mo30769a(this.f18860O, 2);
            }
        }
        StyledPlayerControlViewLayoutManager styledPlayerControlViewLayoutManager = this.f18892la;
        ImageView imageView = this.f18887j;
        if (i != 0) {
            z = true;
        }
        styledPlayerControlViewLayoutManager.m26153a(imageView, z);
        m26197p();
    }

    public void setShowFastForwardButton(boolean z) {
        this.f18892la.m26153a(this.f18879f, z);
        m26205l();
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        this.f18867V = z;
        m26189t();
    }

    public void setShowNextButton(boolean z) {
        this.f18892la.m26153a(this.f18875d, z);
        m26205l();
    }

    public void setShowPreviousButton(boolean z) {
        this.f18892la.m26153a(this.f18873c, z);
        m26205l();
    }

    public void setShowRewindButton(boolean z) {
        this.f18892la.m26153a(this.f18881g, z);
        m26205l();
    }

    public void setShowShuffleButton(boolean z) {
        this.f18892la.m26153a(this.f18889k, z);
        m26191s();
    }

    public void setShowSubtitleButton(boolean z) {
        this.f18892la.m26153a(this.f18916xa, z);
    }

    public void setShowTimeoutMs(int i) {
        this.f18872ba = i;
        if (m26221d()) {
            this.f18892la.m26121l();
        }
    }

    public void setShowVrButton(boolean z) {
        this.f18892la.m26153a(this.f18891l, z);
    }

    public void setTimeBarMinUpdateInterval(int i) {
        this.f18874ca = Util.m25361a(i, 16, 1000);
    }

    public void setVrButtonListener(@Nullable View.OnClickListener onClickListener) {
        View view = this.f18891l;
        if (view != null) {
            view.setOnClickListener(onClickListener);
            m26230a(onClickListener != null, this.f18891l);
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$ComponentListener */
    /* loaded from: classes.dex */
    private final class ComponentListener implements Player.EventListener, TimeBar.OnScrubListener, View.OnClickListener, PopupWindow.OnDismissListener {
        public ComponentListener() {
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        @Deprecated
        /* renamed from: a */
        public /* synthetic */ void mo22a() {
            p013c.p017b.p018a.p019a.Player.m36103a(this);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        /* renamed from: a */
        public /* synthetic */ void mo20a(int i) {
            p013c.p017b.p018a.p019a.Player.m36088b(this, i);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        /* renamed from: a */
        public /* synthetic */ void mo16a(@Nullable MediaItem mediaItem, int i) {
            p013c.p017b.p018a.p019a.Player.m36100a(this, mediaItem, i);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        /* renamed from: a */
        public /* synthetic */ void mo15a(MediaMetadata mediaMetadata) {
            p013c.p017b.p018a.p019a.Player.m36099a(this, mediaMetadata);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        /* renamed from: a */
        public /* synthetic */ void mo14a(Player.Commands commands) {
            p013c.p017b.p018a.p019a.Player.m36097a(this, commands);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        /* renamed from: a */
        public /* synthetic */ void mo12a(Timeline timeline, int i) {
            p013c.p017b.p018a.p019a.Player.m36094a(this, timeline, i);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        @Deprecated
        /* renamed from: a */
        public /* synthetic */ void mo11a(Timeline timeline, @Nullable Object obj, int i) {
            p013c.p017b.p018a.p019a.Player.m36093a(this, timeline, obj, i);
        }

        @Override // com.google.android.exoplayer2.p338ui.TimeBar.OnScrubListener
        /* renamed from: a */
        public void mo26052a(TimeBar timeBar, long j) {
            if (StyledPlayerControlView.this.f18895n != null) {
                StyledPlayerControlView.this.f18895n.setText(Util.m25328a(StyledPlayerControlView.this.f18899p, StyledPlayerControlView.this.f18901q, j));
            }
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        /* renamed from: a */
        public /* synthetic */ void mo9a(List<Metadata> list) {
            p013c.p017b.p018a.p019a.Player.m36091a(this, list);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        @Deprecated
        /* renamed from: a */
        public /* synthetic */ void mo8a(boolean z) {
            p013c.p017b.p018a.p019a.Player.m36084c(this, z);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        @Deprecated
        /* renamed from: a */
        public /* synthetic */ void mo7a(boolean z, int i) {
            p013c.p017b.p018a.p019a.Player.m36086b(this, z, i);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        @Deprecated
        /* renamed from: b */
        public /* synthetic */ void mo5b(int i) {
            p013c.p017b.p018a.p019a.Player.m36085c(this, i);
        }

        @Override // com.google.android.exoplayer2.p338ui.TimeBar.OnScrubListener
        /* renamed from: b */
        public void mo26050b(TimeBar timeBar, long j) {
            StyledPlayerControlView.this.f18870aa = true;
            if (StyledPlayerControlView.this.f18895n != null) {
                StyledPlayerControlView.this.f18895n.setText(Util.m25328a(StyledPlayerControlView.this.f18899p, StyledPlayerControlView.this.f18901q, j));
            }
            StyledPlayerControlView.this.f18892la.m26122k();
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        /* renamed from: b */
        public /* synthetic */ void mo4b(boolean z) {
            p013c.p017b.p018a.p019a.Player.m36087b(this, z);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Player player = StyledPlayerControlView.this.f18860O;
            if (player != null) {
                StyledPlayerControlView.this.f18892la.m26121l();
                if (StyledPlayerControlView.this.f18875d == view) {
                    StyledPlayerControlView.this.f18861P.mo30755e(player);
                } else if (StyledPlayerControlView.this.f18873c == view) {
                    StyledPlayerControlView.this.f18861P.mo30756d(player);
                } else if (StyledPlayerControlView.this.f18879f == view) {
                    if (player.getPlaybackState() != 4) {
                        StyledPlayerControlView.this.f18861P.mo30762b(player);
                    }
                } else if (StyledPlayerControlView.this.f18881g == view) {
                    StyledPlayerControlView.this.f18861P.mo30770a(player);
                } else if (StyledPlayerControlView.this.f18877e == view) {
                    StyledPlayerControlView.this.m26223c(player);
                } else if (StyledPlayerControlView.this.f18887j == view) {
                    StyledPlayerControlView.this.f18861P.mo30769a(player, RepeatModeUtil.m25461a(player.getRepeatMode(), StyledPlayerControlView.this.f18876da));
                } else if (StyledPlayerControlView.this.f18889k == view) {
                    StyledPlayerControlView.this.f18861P.mo30765a(player, !player.mo30134x());
                } else if (StyledPlayerControlView.this.f18844Aa == view) {
                    StyledPlayerControlView.this.f18892la.m26122k();
                    StyledPlayerControlView styledPlayerControlView = StyledPlayerControlView.this;
                    styledPlayerControlView.m26244a(styledPlayerControlView.f18898oa);
                } else if (StyledPlayerControlView.this.f18846Ba == view) {
                    StyledPlayerControlView.this.f18892la.m26122k();
                    StyledPlayerControlView styledPlayerControlView2 = StyledPlayerControlView.this;
                    styledPlayerControlView2.m26244a(styledPlayerControlView2.f18900pa);
                } else if (StyledPlayerControlView.this.f18848Ca == view) {
                    StyledPlayerControlView.this.f18892la.m26122k();
                    StyledPlayerControlView styledPlayerControlView3 = StyledPlayerControlView.this;
                    styledPlayerControlView3.m26244a(styledPlayerControlView3.f18912va);
                } else if (StyledPlayerControlView.this.f18916xa == view) {
                    StyledPlayerControlView.this.f18892la.m26122k();
                    StyledPlayerControlView styledPlayerControlView4 = StyledPlayerControlView.this;
                    styledPlayerControlView4.m26244a(styledPlayerControlView4.f18910ua);
                }
            }
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            if (StyledPlayerControlView.this.f18904ra) {
                StyledPlayerControlView.this.f18892la.m26121l();
            }
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onIsLoadingChanged(boolean z) {
            p013c.p017b.p018a.p019a.Player.m36090a(this, z);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onPlayWhenReadyChanged(boolean z, int i) {
            p013c.p017b.p018a.p019a.Player.m36089a(this, z, i);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
            p013c.p017b.p018a.p019a.Player.m36098a(this, playbackParameters);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onPlaybackStateChanged(int i) {
            p013c.p017b.p018a.p019a.Player.m36102a(this, i);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onPlayerError(ExoPlaybackException exoPlaybackException) {
            p013c.p017b.p018a.p019a.Player.m36101a(this, exoPlaybackException);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
            p013c.p017b.p018a.p019a.Player.m36096a(this, positionInfo, positionInfo2, i);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onRepeatModeChanged(int i) {
            p013c.p017b.p018a.p019a.Player.m36083d(this, i);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
            p013c.p017b.p018a.p019a.Player.m36082d(this, z);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onTracksChanged(TrackGroupArray trackGroupArray, TrackSelectionArray trackSelectionArray) {
            p013c.p017b.p018a.p019a.Player.m36092a(this, trackGroupArray, trackSelectionArray);
        }

        @Override // com.google.android.exoplayer2.p338ui.TimeBar.OnScrubListener
        /* renamed from: a */
        public void mo26051a(TimeBar timeBar, long j, boolean z) {
            StyledPlayerControlView.this.f18870aa = false;
            if (!z && StyledPlayerControlView.this.f18860O != null) {
                StyledPlayerControlView styledPlayerControlView = StyledPlayerControlView.this;
                styledPlayerControlView.m26241a(styledPlayerControlView.f18860O, j);
            }
            StyledPlayerControlView.this.f18892la.m26121l();
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        /* renamed from: a */
        public void mo13a(Player player, Player.Events events) {
            if (events.m30270a(5, 6)) {
                StyledPlayerControlView.this.m26203m();
            }
            if (events.m30270a(5, 6, 8)) {
                StyledPlayerControlView.this.m26199o();
            }
            if (events.m30271a(9)) {
                StyledPlayerControlView.this.m26197p();
            }
            if (events.m30271a(10)) {
                StyledPlayerControlView.this.m26191s();
            }
            if (events.m30270a(9, 10, 12, 0)) {
                StyledPlayerControlView.this.m26205l();
            }
            if (events.m30270a(12, 0)) {
                StyledPlayerControlView.this.m26189t();
            }
            if (events.m30271a(13)) {
                StyledPlayerControlView.this.m26201n();
            }
            if (events.m30271a(2)) {
                StyledPlayerControlView.this.m26187u();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$PlaybackSpeedAdapter */
    /* loaded from: classes.dex */
    public final class PlaybackSpeedAdapter extends RecyclerView.Adapter<SubSettingViewHolder> {

        /* renamed from: c */
        public final String[] f18921c;

        /* renamed from: d */
        public final int[] f18922d;

        /* renamed from: e */
        public int f18923e;

        public PlaybackSpeedAdapter(String[] strArr, int[] iArr) {
            this.f18921c = strArr;
            this.f18922d = iArr;
        }

        /* renamed from: a */
        public void m26178a(float f) {
            int round = Math.round(f * 100.0f);
            int i = 0;
            int i2 = 0;
            int i3 = Integer.MAX_VALUE;
            while (true) {
                int[] iArr = this.f18922d;
                if (i < iArr.length) {
                    int abs = Math.abs(round - iArr[i]);
                    if (abs < i3) {
                        i2 = i;
                        i3 = abs;
                    }
                    i++;
                } else {
                    this.f18923e = i2;
                    return;
                }
            }
        }

        /* renamed from: f */
        public String m26175f() {
            return this.f18921c[this.f18923e];
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: b  reason: avoid collision after fix types in other method */
        public SubSettingViewHolder mo8887b(ViewGroup viewGroup, int i) {
            return new SubSettingViewHolder(LayoutInflater.from(StyledPlayerControlView.this.getContext()).inflate(C3120R.C3124layout.exo_styled_sub_settings_list_item, viewGroup, false));
        }

        /* renamed from: a */
        public void mo8886b(SubSettingViewHolder subSettingViewHolder, final int i) {
            String[] strArr = this.f18921c;
            if (i < strArr.length) {
                subSettingViewHolder.f18930a.setText(strArr[i]);
            }
            subSettingViewHolder.f18931b.setVisibility(i == this.f18923e ? 0 : 4);
            subSettingViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: c.b.a.a.n.l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    StyledPlayerControlView.PlaybackSpeedAdapter.this.m26177a(i, view);
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: b */
        public int mo8888b() {
            return this.f18921c.length;
        }

        /* renamed from: a */
        public /* synthetic */ void m26177a(int i, View view) {
            if (i != this.f18923e) {
                StyledPlayerControlView.this.setPlaybackSpeed(this.f18922d[i] / 100.0f);
            }
            StyledPlayerControlView.this.f18902qa.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$SettingsAdapter */
    /* loaded from: classes.dex */
    public class SettingsAdapter extends RecyclerView.Adapter<SettingViewHolder> {

        /* renamed from: c */
        public final String[] f18927c;

        /* renamed from: d */
        public final String[] f18928d;

        /* renamed from: e */
        public final Drawable[] f18929e;

        public SettingsAdapter(String[] strArr, Drawable[] drawableArr) {
            this.f18927c = strArr;
            this.f18928d = new String[strArr.length];
            this.f18929e = drawableArr;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: a */
        public long mo20548a(int i) {
            return i;
        }

        /* renamed from: a */
        public void mo8886b(SettingViewHolder settingViewHolder, int i) {
            settingViewHolder.f18924a.setText(this.f18927c[i]);
            if (this.f18928d[i] == null) {
                settingViewHolder.f18925b.setVisibility(8);
            } else {
                settingViewHolder.f18925b.setText(this.f18928d[i]);
            }
            if (this.f18929e[i] == null) {
                settingViewHolder.f18926c.setVisibility(8);
            } else {
                settingViewHolder.f18926c.setImageDrawable(this.f18929e[i]);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: b  reason: avoid collision after fix types in other method */
        public SettingViewHolder mo8887b(ViewGroup viewGroup, int i) {
            return new SettingViewHolder(LayoutInflater.from(StyledPlayerControlView.this.getContext()).inflate(C3120R.C3124layout.exo_styled_settings_list_item, viewGroup, false));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: b */
        public int mo8888b() {
            return this.f18927c.length;
        }

        /* renamed from: a */
        public void m26169a(int i, String str) {
            this.f18928d[i] = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$TrackSelectionAdapter */
    /* loaded from: classes.dex */
    public abstract class TrackSelectionAdapter extends RecyclerView.Adapter<SubSettingViewHolder> {

        /* renamed from: c */
        public List<Integer> f18937c = new ArrayList();

        /* renamed from: d */
        public List<TrackInfo> f18938d = new ArrayList();
        @Nullable

        /* renamed from: e */
        public MappingTrackSelector.MappedTrackInfo f18939e = null;

        public TrackSelectionAdapter() {
        }

        /* renamed from: a */
        public abstract void mo26166a(SubSettingViewHolder subSettingViewHolder);

        /* renamed from: a */
        public void mo8886b(SubSettingViewHolder subSettingViewHolder, int i) {
            if (StyledPlayerControlView.this.f18908ta != null && this.f18939e != null) {
                if (i == 0) {
                    mo26166a(subSettingViewHolder);
                    return;
                }
                boolean z = true;
                final TrackInfo trackInfo = this.f18938d.get(i - 1);
                TrackGroupArray c = this.f18939e.m26519c(trackInfo.f18932a);
                DefaultTrackSelector defaultTrackSelector = StyledPlayerControlView.this.f18908ta;
                Assertions.m25717a(defaultTrackSelector);
                boolean b = defaultTrackSelector.m26568f().m26556b(trackInfo.f18932a, c);
                int i2 = 0;
                if (!b || !trackInfo.f18936e) {
                    z = false;
                }
                subSettingViewHolder.f18930a.setText(trackInfo.f18935d);
                View view = subSettingViewHolder.f18931b;
                if (!z) {
                    i2 = 4;
                }
                view.setVisibility(i2);
                subSettingViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: c.b.a.a.n.o
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        StyledPlayerControlView.TrackSelectionAdapter.this.m26164a(trackInfo, view2);
                    }
                });
            }
        }

        /* renamed from: a */
        public abstract void mo26163a(String str);

        /* renamed from: a */
        public abstract void mo26162a(List<Integer> list, List<TrackInfo> list2, MappingTrackSelector.MappedTrackInfo mappedTrackInfo);

        /* renamed from: f */
        public void m26161f() {
            this.f18938d = Collections.emptyList();
            this.f18939e = null;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: b  reason: avoid collision after fix types in other method */
        public SubSettingViewHolder mo8887b(ViewGroup viewGroup, int i) {
            return new SubSettingViewHolder(LayoutInflater.from(StyledPlayerControlView.this.getContext()).inflate(C3120R.C3124layout.exo_styled_sub_settings_list_item, viewGroup, false));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: b */
        public int mo8888b() {
            if (this.f18938d.isEmpty()) {
                return 0;
            }
            return this.f18938d.size() + 1;
        }

        /* renamed from: a */
        public /* synthetic */ void m26164a(TrackInfo trackInfo, View view) {
            if (!(this.f18939e == null || StyledPlayerControlView.this.f18908ta == null)) {
                DefaultTrackSelector.ParametersBuilder a = StyledPlayerControlView.this.f18908ta.m26568f().m26565a();
                for (int i = 0; i < this.f18937c.size(); i++) {
                    int intValue = this.f18937c.get(i).intValue();
                    if (intValue == trackInfo.f18932a) {
                        MappingTrackSelector.MappedTrackInfo mappedTrackInfo = this.f18939e;
                        Assertions.m25717a(mappedTrackInfo);
                        a = a.m26551a(intValue, mappedTrackInfo.m26519c(intValue), new DefaultTrackSelector.SelectionOverride(trackInfo.f18933b, trackInfo.f18934c)).m26550a(intValue, false);
                    } else {
                        a = a.m26553a(intValue).m26550a(intValue, true);
                    }
                }
                DefaultTrackSelector defaultTrackSelector = StyledPlayerControlView.this.f18908ta;
                Assertions.m25717a(defaultTrackSelector);
                defaultTrackSelector.m26580a(a);
                mo26163a(trackInfo.f18935d);
                StyledPlayerControlView.this.f18902qa.dismiss();
            }
        }
    }

    public StyledPlayerControlView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: b */
    public void m26226b(VisibilityListener visibilityListener) {
        this.f18871b.remove(visibilityListener);
    }

    /* renamed from: c */
    public final void m26224c() {
        DefaultTrackSelector defaultTrackSelector;
        MappingTrackSelector.MappedTrackInfo c;
        this.f18910ua.m26161f();
        this.f18912va.m26161f();
        if (!(this.f18860O == null || (defaultTrackSelector = this.f18908ta) == null || (c = defaultTrackSelector.m26527c()) == null)) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            for (int i = 0; i < c.m26526a(); i++) {
                if (c.m26520b(i) == 3 && this.f18892la.m26144b(this.f18916xa)) {
                    m26239a(c, i, arrayList);
                    arrayList3.add(Integer.valueOf(i));
                } else if (c.m26520b(i) == 1) {
                    m26239a(c, i, arrayList2);
                    arrayList4.add(Integer.valueOf(i));
                }
            }
            this.f18910ua.mo26162a(arrayList3, arrayList, c);
            this.f18912va.mo26162a(arrayList4, arrayList2, c);
        }
    }

    /* renamed from: d */
    public boolean m26221d() {
        return this.f18892la.m26129g();
    }

    /* renamed from: e */
    public boolean m26219e() {
        return getVisibility() == 0;
    }

    /* renamed from: f */
    public void m26217f() {
        Iterator<VisibilityListener> it = this.f18871b.iterator();
        while (it.hasNext()) {
            it.next().mo26074c(getVisibility());
        }
    }

    /* renamed from: g */
    public void m26215g() {
        View view = this.f18877e;
        if (view != null) {
            view.requestFocus();
        }
    }

    /* renamed from: h */
    public final boolean m26213h() {
        Player player = this.f18860O;
        return (player == null || player.getPlaybackState() == 4 || this.f18860O.getPlaybackState() == 1 || !this.f18860O.mo30139q()) ? false : true;
    }

    /* renamed from: i */
    public void m26211i() {
        this.f18892la.m26120m();
    }

    /* renamed from: j */
    public void m26209j() {
        m26203m();
        m26205l();
        m26197p();
        m26191s();
        m26187u();
        m26201n();
        m26189t();
    }

    /* renamed from: k */
    public final void m26207k() {
        ControlDispatcher controlDispatcher = this.f18861P;
        if (controlDispatcher instanceof DefaultControlDispatcher) {
            this.f18890ka = ((DefaultControlDispatcher) controlDispatcher).m30760c();
        }
        int i = (int) (this.f18890ka / 1000);
        TextView textView = this.f18883h;
        if (textView != null) {
            textView.setText(String.valueOf(i));
        }
        View view = this.f18879f;
        if (view != null) {
            view.setContentDescription(this.f18894ma.getQuantityString(C3120R.plurals.exo_controls_fastforward_by_amount_description, i, Integer.valueOf(i)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m26205l() {
        /*
            r8 = this;
            boolean r0 = r8.m26219e()
            if (r0 == 0) goto La1
            boolean r0 = r8.f18866U
            if (r0 != 0) goto Lc
            goto La1
        Lc:
            com.google.android.exoplayer2.Player r0 = r8.f18860O
            r1 = 0
            if (r0 == 0) goto L78
            com.google.android.exoplayer2.Timeline r2 = r0.mo30147m()
            boolean r3 = r2.m30081c()
            if (r3 != 0) goto L78
            boolean r3 = r0.mo30189b()
            if (r3 != 0) goto L78
            r3 = 4
            boolean r3 = r0.mo30282a(r3)
            int r4 = r0.mo30159g()
            com.google.android.exoplayer2.Timeline$Window r5 = r8.f18905s
            r2.m30086a(r4, r5)
            r2 = 1
            if (r3 != 0) goto L44
            com.google.android.exoplayer2.Timeline$Window r4 = r8.f18905s
            boolean r4 = r4.m30057f()
            if (r4 == 0) goto L44
            r4 = 6
            boolean r4 = r0.mo30282a(r4)
            if (r4 == 0) goto L42
            goto L44
        L42:
            r4 = 0
            goto L45
        L44:
            r4 = 1
        L45:
            if (r3 == 0) goto L51
            com.google.android.exoplayer2.ControlDispatcher r5 = r8.f18861P
            boolean r5 = r5.mo30772a()
            if (r5 == 0) goto L51
            r5 = 1
            goto L52
        L51:
            r5 = 0
        L52:
            if (r3 == 0) goto L5e
            com.google.android.exoplayer2.ControlDispatcher r6 = r8.f18861P
            boolean r6 = r6.mo30764b()
            if (r6 == 0) goto L5e
            r6 = 1
            goto L5f
        L5e:
            r6 = 0
        L5f:
            com.google.android.exoplayer2.Timeline$Window r7 = r8.f18905s
            boolean r7 = r7.m30057f()
            if (r7 == 0) goto L6d
            com.google.android.exoplayer2.Timeline$Window r7 = r8.f18905s
            boolean r7 = r7.f14350m
            if (r7 != 0) goto L74
        L6d:
            r7 = 5
            boolean r0 = r0.mo30282a(r7)
            if (r0 == 0) goto L75
        L74:
            r1 = 1
        L75:
            r0 = r1
            r1 = r5
            goto L7c
        L78:
            r0 = 0
            r3 = 0
            r4 = 0
            r6 = 0
        L7c:
            if (r1 == 0) goto L81
            r8.m26195q()
        L81:
            if (r6 == 0) goto L86
            r8.m26207k()
        L86:
            android.view.View r2 = r8.f18873c
            r8.m26230a(r4, r2)
            android.view.View r2 = r8.f18881g
            r8.m26230a(r1, r2)
            android.view.View r1 = r8.f18879f
            r8.m26230a(r6, r1)
            android.view.View r1 = r8.f18875d
            r8.m26230a(r0, r1)
            com.google.android.exoplayer2.ui.TimeBar r0 = r8.f18897o
            if (r0 == 0) goto La1
            r0.setEnabled(r3)
        La1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.p338ui.StyledPlayerControlView.m26205l():void");
    }

    /* renamed from: m */
    public final void m26203m() {
        if (m26219e() && this.f18866U && this.f18877e != null) {
            if (m26213h()) {
                ((ImageView) this.f18877e).setImageDrawable(this.f18894ma.getDrawable(C3120R.C3122drawable.exo_styled_controls_pause));
                this.f18877e.setContentDescription(this.f18894ma.getString(C3120R.string.exo_controls_pause_description));
                return;
            }
            ((ImageView) this.f18877e).setImageDrawable(this.f18894ma.getDrawable(C3120R.C3122drawable.exo_styled_controls_play));
            this.f18877e.setContentDescription(this.f18894ma.getString(C3120R.string.exo_controls_play_description));
        }
    }

    /* renamed from: n */
    public final void m26201n() {
        Player player = this.f18860O;
        if (player != null) {
            this.f18900pa.m26178a(player.mo30226a().f14191c);
            this.f18898oa.m26169a(0, this.f18900pa.m26175f());
        }
    }

    /* renamed from: o */
    public final void m26199o() {
        long j;
        if (m26219e() && this.f18866U) {
            Player player = this.f18860O;
            long j2 = 0;
            if (player != null) {
                j2 = this.f18886ia + player.mo30136t();
                j = this.f18886ia + player.mo30133y();
            } else {
                j = 0;
            }
            TextView textView = this.f18895n;
            if (textView != null && !this.f18870aa) {
                textView.setText(Util.m25328a(this.f18899p, this.f18901q, j2));
            }
            TimeBar timeBar = this.f18897o;
            if (timeBar != null) {
                timeBar.setPosition(j2);
                this.f18897o.setBufferedPosition(j);
            }
            ProgressUpdateListener progressUpdateListener = this.f18862Q;
            if (progressUpdateListener != null) {
                progressUpdateListener.m26174a(j2, j);
            }
            removeCallbacks(this.f18907t);
            int playbackState = player == null ? 1 : player.getPlaybackState();
            long j3 = 1000;
            if (player != null && player.isPlaying()) {
                TimeBar timeBar2 = this.f18897o;
                long min = Math.min(timeBar2 != null ? timeBar2.getPreferredUpdateDelay() : 1000L, 1000 - (j2 % 1000));
                float f = player.mo30226a().f14191c;
                if (f > 0.0f) {
                    j3 = ((float) min) / f;
                }
                postDelayed(this.f18907t, Util.m25302b(j3, this.f18874ca, 1000L));
            } else if (playbackState != 4 && playbackState != 1) {
                postDelayed(this.f18907t, 1000L);
            }
        }
    }

    /* renamed from: p */
    public final void m26197p() {
        ImageView imageView;
        if (m26219e() && this.f18866U && (imageView = this.f18887j) != null) {
            if (this.f18876da == 0) {
                m26230a(false, (View) imageView);
                return;
            }
            Player player = this.f18860O;
            if (player == null) {
                m26230a(false, (View) imageView);
                this.f18887j.setImageDrawable(this.f18909u);
                this.f18887j.setContentDescription(this.f18915x);
                return;
            }
            m26230a(true, (View) imageView);
            int repeatMode = player.getRepeatMode();
            if (repeatMode == 0) {
                this.f18887j.setImageDrawable(this.f18909u);
                this.f18887j.setContentDescription(this.f18915x);
            } else if (repeatMode == 1) {
                this.f18887j.setImageDrawable(this.f18911v);
                this.f18887j.setContentDescription(this.f18917y);
            } else if (repeatMode == 2) {
                this.f18887j.setImageDrawable(this.f18913w);
                this.f18887j.setContentDescription(this.f18919z);
            }
        }
    }

    /* renamed from: q */
    public final void m26195q() {
        ControlDispatcher controlDispatcher = this.f18861P;
        if (controlDispatcher instanceof DefaultControlDispatcher) {
            this.f18888ja = ((DefaultControlDispatcher) controlDispatcher).m30757d();
        }
        int i = (int) (this.f18888ja / 1000);
        TextView textView = this.f18885i;
        if (textView != null) {
            textView.setText(String.valueOf(i));
        }
        View view = this.f18881g;
        if (view != null) {
            view.setContentDescription(this.f18894ma.getQuantityString(C3120R.plurals.exo_controls_rewind_by_amount_description, i, Integer.valueOf(i)));
        }
    }

    /* renamed from: r */
    public final void m26193r() {
        this.f18896na.measure(0, 0);
        this.f18902qa.setWidth(Math.min(this.f18896na.getMeasuredWidth(), getWidth() - (this.f18906sa * 2)));
        this.f18902qa.setHeight(Math.min(getHeight() - (this.f18906sa * 2), this.f18896na.getMeasuredHeight()));
    }

    /* renamed from: s */
    public final void m26191s() {
        ImageView imageView;
        String str;
        if (m26219e() && this.f18866U && (imageView = this.f18889k) != null) {
            Player player = this.f18860O;
            if (!this.f18892la.m26144b(imageView)) {
                m26230a(false, (View) this.f18889k);
            } else if (player == null) {
                m26230a(false, (View) this.f18889k);
                this.f18889k.setImageDrawable(this.f18845B);
                this.f18889k.setContentDescription(this.f18851F);
            } else {
                m26230a(true, (View) this.f18889k);
                this.f18889k.setImageDrawable(player.mo30134x() ? this.f18843A : this.f18845B);
                ImageView imageView2 = this.f18889k;
                if (player.mo30134x()) {
                    str = this.f18850E;
                } else {
                    str = this.f18851F;
                }
                imageView2.setContentDescription(str);
            }
        }
    }

    /* renamed from: t */
    public final void m26189t() {
        int i;
        Timeline.Window window;
        Player player = this.f18860O;
        if (player != null) {
            boolean z = true;
            this.f18868W = this.f18867V && m26240a(player.mo30147m(), this.f18905s);
            long j = 0;
            this.f18886ia = 0L;
            Timeline m = player.mo30147m();
            if (!m.m30081c()) {
                int g = player.mo30159g();
                int i2 = this.f18868W ? 0 : g;
                int b = this.f18868W ? m.mo27793b() - 1 : g;
                long j2 = 0;
                i = 0;
                while (true) {
                    if (i2 > b) {
                        break;
                    }
                    if (i2 == g) {
                        this.f18886ia = C2980C.m30773b(j2);
                    }
                    m.m30086a(i2, this.f18905s);
                    Timeline.Window window2 = this.f18905s;
                    if (window2.f14355r == -9223372036854775807L) {
                        Assertions.m25710b(this.f18868W ^ z);
                        break;
                    }
                    int i3 = window2.f14356s;
                    while (true) {
                        window = this.f18905s;
                        if (i3 <= window.f14357t) {
                            m.m30088a(i3, this.f18903r);
                            int a = this.f18903r.m30080a();
                            int i4 = i;
                            for (int i5 = 0; i5 < a; i5++) {
                                long b2 = this.f18903r.m30072b(i5);
                                if (b2 == Long.MIN_VALUE) {
                                    long j3 = this.f18903r.f14330e;
                                    if (j3 != -9223372036854775807L) {
                                        b2 = j3;
                                    }
                                }
                                long f = b2 + this.f18903r.m30064f();
                                if (f >= 0) {
                                    long[] jArr = this.f18878ea;
                                    if (i4 == jArr.length) {
                                        int length = jArr.length == 0 ? 1 : jArr.length * 2;
                                        this.f18878ea = Arrays.copyOf(this.f18878ea, length);
                                        this.f18880fa = Arrays.copyOf(this.f18880fa, length);
                                    }
                                    this.f18878ea[i4] = C2980C.m30773b(j2 + f);
                                    this.f18880fa[i4] = this.f18903r.m30066d(i5);
                                    i4++;
                                }
                            }
                            i3++;
                            i = i4;
                        }
                    }
                    j2 += window.f14355r;
                    i2++;
                    z = true;
                }
                j = j2;
            } else {
                i = 0;
            }
            long b3 = C2980C.m30773b(j);
            TextView textView = this.f18893m;
            if (textView != null) {
                textView.setText(Util.m25328a(this.f18899p, this.f18901q, b3));
            }
            TimeBar timeBar = this.f18897o;
            if (timeBar != null) {
                timeBar.setDuration(b3);
                int length2 = this.f18882ga.length;
                int i6 = i + length2;
                long[] jArr2 = this.f18878ea;
                if (i6 > jArr2.length) {
                    this.f18878ea = Arrays.copyOf(jArr2, i6);
                    this.f18880fa = Arrays.copyOf(this.f18880fa, i6);
                }
                System.arraycopy(this.f18882ga, 0, this.f18878ea, i, length2);
                System.arraycopy(this.f18884ha, 0, this.f18880fa, i, length2);
                this.f18897o.mo26053a(this.f18878ea, this.f18880fa, i6);
            }
            m26199o();
        }
    }

    /* renamed from: u */
    public final void m26187u() {
        m26224c();
        m26230a(this.f18910ua.mo8888b() > 0, this.f18916xa);
    }

    public StyledPlayerControlView(Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, attributeSet);
    }

    /* renamed from: b */
    public void m26229b() {
        this.f18892la.m26138d();
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [com.google.android.exoplayer2.ui.StyledPlayerControlView$1, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    public StyledPlayerControlView(Context context, @Nullable AttributeSet attributeSet, int i, @Nullable AttributeSet attributeSet2) {
        super(context, attributeSet, i);
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        ?? r8;
        boolean z10;
        boolean z11;
        int i2 = C3120R.C3124layout.exo_styled_player_control_view;
        this.f18888ja = 5000L;
        this.f18890ka = 15000L;
        this.f18872ba = TbsReaderView.ReaderCallback.GET_BAR_ANIMATING;
        this.f18876da = 0;
        this.f18874ca = 200;
        if (attributeSet2 != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, C3120R.styleable.StyledPlayerControlView, 0, 0);
            try {
                this.f18888ja = obtainStyledAttributes.getInt(C3120R.styleable.StyledPlayerControlView_rewind_increment, (int) this.f18888ja);
                this.f18890ka = obtainStyledAttributes.getInt(C3120R.styleable.StyledPlayerControlView_fastforward_increment, (int) this.f18890ka);
                i2 = obtainStyledAttributes.getResourceId(C3120R.styleable.StyledPlayerControlView_controller_layout_id, i2);
                this.f18872ba = obtainStyledAttributes.getInt(C3120R.styleable.StyledPlayerControlView_show_timeout, this.f18872ba);
                this.f18876da = m26251a(obtainStyledAttributes, this.f18876da);
                boolean z12 = obtainStyledAttributes.getBoolean(C3120R.styleable.StyledPlayerControlView_show_rewind_button, true);
                boolean z13 = obtainStyledAttributes.getBoolean(C3120R.styleable.StyledPlayerControlView_show_fastforward_button, true);
                boolean z14 = obtainStyledAttributes.getBoolean(C3120R.styleable.StyledPlayerControlView_show_previous_button, true);
                boolean z15 = obtainStyledAttributes.getBoolean(C3120R.styleable.StyledPlayerControlView_show_next_button, true);
                z6 = obtainStyledAttributes.getBoolean(C3120R.styleable.StyledPlayerControlView_show_shuffle_button, false);
                z5 = obtainStyledAttributes.getBoolean(C3120R.styleable.StyledPlayerControlView_show_subtitle_button, false);
                z4 = obtainStyledAttributes.getBoolean(C3120R.styleable.StyledPlayerControlView_show_vr_button, false);
                setTimeBarMinUpdateInterval(obtainStyledAttributes.getInt(C3120R.styleable.StyledPlayerControlView_time_bar_min_update_interval, this.f18874ca));
                z3 = obtainStyledAttributes.getBoolean(C3120R.styleable.StyledPlayerControlView_animation_enabled, true);
                obtainStyledAttributes.recycle();
                z2 = z12;
                z = z13;
                z7 = z14;
                z8 = z15;
            } catch (Throwable th) {
                obtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            z8 = true;
            z7 = true;
            z6 = false;
            z5 = false;
            z4 = false;
            z3 = true;
            z2 = true;
            z = true;
        }
        LayoutInflater.from(context).inflate(i2, this);
        setDescendantFocusability(262144);
        this.f18869a = new ComponentListener();
        this.f18871b = new CopyOnWriteArrayList<>();
        this.f18903r = new Timeline.Period();
        this.f18905s = new Timeline.Window();
        this.f18899p = new StringBuilder();
        this.f18901q = new Formatter(this.f18899p, Locale.getDefault());
        this.f18878ea = new long[0];
        this.f18880fa = new boolean[0];
        this.f18882ga = new long[0];
        this.f18884ha = new boolean[0];
        boolean z16 = z8;
        this.f18861P = new DefaultControlDispatcher(this.f18890ka, this.f18888ja);
        this.f18907t = new Runnable() { // from class: c.b.a.a.n.z
            @Override // java.lang.Runnable
            public final void run() {
                StyledPlayerControlView.this.m26199o();
            }
        };
        this.f18893m = (TextView) findViewById(C3120R.C3123id.exo_duration);
        this.f18895n = (TextView) findViewById(C3120R.C3123id.exo_position);
        this.f18916xa = (ImageView) findViewById(C3120R.C3123id.exo_subtitle);
        ImageView imageView = this.f18916xa;
        if (imageView != null) {
            imageView.setOnClickListener(this.f18869a);
        }
        this.f18918ya = (ImageView) findViewById(C3120R.C3123id.exo_fullscreen);
        m26247a(this.f18918ya, new View.OnClickListener() { // from class: c.b.a.a.n.C
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StyledPlayerControlView.this.m26249a(view);
            }
        });
        this.f18920za = (ImageView) findViewById(C3120R.C3123id.exo_minimal_fullscreen);
        m26247a(this.f18920za, new View.OnClickListener() { // from class: c.b.a.a.n.C
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StyledPlayerControlView.this.m26249a(view);
            }
        });
        this.f18844Aa = findViewById(C3120R.C3123id.exo_settings);
        View view = this.f18844Aa;
        if (view != null) {
            view.setOnClickListener(this.f18869a);
        }
        this.f18846Ba = findViewById(C3120R.C3123id.exo_playback_speed);
        View view2 = this.f18846Ba;
        if (view2 != null) {
            view2.setOnClickListener(this.f18869a);
        }
        this.f18848Ca = findViewById(C3120R.C3123id.exo_audio_track);
        View view3 = this.f18848Ca;
        if (view3 != null) {
            view3.setOnClickListener(this.f18869a);
        }
        TimeBar timeBar = (TimeBar) findViewById(C3120R.C3123id.exo_progress);
        View findViewById = findViewById(C3120R.C3123id.exo_progress_placeholder);
        if (timeBar != null) {
            this.f18897o = timeBar;
            z9 = z16;
            z10 = z7;
            r8 = 0;
        } else if (findViewById != null) {
            r8 = 0;
            z9 = z16;
            z10 = z7;
            DefaultTimeBar defaultTimeBar = new DefaultTimeBar(context, null, 0, attributeSet2, C3120R.C3125style.ExoStyledControls_TimeBar);
            defaultTimeBar.setId(C3120R.C3123id.exo_progress);
            defaultTimeBar.setLayoutParams(findViewById.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) findViewById.getParent();
            int indexOfChild = viewGroup.indexOfChild(findViewById);
            viewGroup.removeView(findViewById);
            viewGroup.addView(defaultTimeBar, indexOfChild);
            this.f18897o = defaultTimeBar;
        } else {
            z9 = z16;
            z10 = z7;
            r8 = 0;
            this.f18897o = null;
        }
        TimeBar timeBar2 = this.f18897o;
        if (timeBar2 != null) {
            timeBar2.mo26054a(this.f18869a);
        }
        this.f18877e = findViewById(C3120R.C3123id.exo_play_pause);
        View view4 = this.f18877e;
        if (view4 != null) {
            view4.setOnClickListener(this.f18869a);
        }
        this.f18873c = findViewById(C3120R.C3123id.exo_prev);
        View view5 = this.f18873c;
        if (view5 != null) {
            view5.setOnClickListener(this.f18869a);
        }
        this.f18875d = findViewById(C3120R.C3123id.exo_next);
        View view6 = this.f18875d;
        if (view6 != null) {
            view6.setOnClickListener(this.f18869a);
        }
        Typeface b = ResourcesCompat.m40075b(context, C3120R.font.roboto_medium_numbers);
        View findViewById2 = findViewById(C3120R.C3123id.exo_rew);
        this.f18885i = findViewById2 == null ? (TextView) findViewById(C3120R.C3123id.exo_rew_with_amount) : r8;
        TextView textView = this.f18885i;
        if (textView != null) {
            textView.setTypeface(b);
        }
        this.f18881g = findViewById2 == null ? this.f18885i : findViewById2;
        View view7 = this.f18881g;
        if (view7 != null) {
            view7.setOnClickListener(this.f18869a);
        }
        View findViewById3 = findViewById(C3120R.C3123id.exo_ffwd);
        this.f18883h = findViewById3 == null ? (TextView) findViewById(C3120R.C3123id.exo_ffwd_with_amount) : r8;
        TextView textView2 = this.f18883h;
        if (textView2 != null) {
            textView2.setTypeface(b);
        }
        this.f18879f = findViewById3 == null ? this.f18883h : findViewById3;
        View view8 = this.f18879f;
        if (view8 != null) {
            view8.setOnClickListener(this.f18869a);
        }
        this.f18887j = (ImageView) findViewById(C3120R.C3123id.exo_repeat_toggle);
        ImageView imageView2 = this.f18887j;
        if (imageView2 != null) {
            imageView2.setOnClickListener(this.f18869a);
        }
        this.f18889k = (ImageView) findViewById(C3120R.C3123id.exo_shuffle);
        ImageView imageView3 = this.f18889k;
        if (imageView3 != null) {
            imageView3.setOnClickListener(this.f18869a);
        }
        this.f18894ma = context.getResources();
        this.f18847C = this.f18894ma.getInteger(C3120R.integer.exo_media_button_opacity_percentage_enabled) / 100.0f;
        this.f18849D = this.f18894ma.getInteger(C3120R.integer.exo_media_button_opacity_percentage_disabled) / 100.0f;
        this.f18891l = findViewById(C3120R.C3123id.exo_vr);
        View view9 = this.f18891l;
        if (view9 != null) {
            m26230a(false, view9);
        }
        this.f18892la = new StyledPlayerControlViewLayoutManager(this);
        this.f18892la.m26148a(z3);
        this.f18898oa = new SettingsAdapter(new String[]{this.f18894ma.getString(C3120R.string.exo_controls_playback_speed), this.f18894ma.getString(C3120R.string.exo_track_selection_title_audio)}, new Drawable[]{this.f18894ma.getDrawable(C3120R.C3122drawable.exo_styled_controls_speed), this.f18894ma.getDrawable(C3120R.C3122drawable.exo_styled_controls_audiotrack)});
        this.f18906sa = this.f18894ma.getDimensionPixelSize(C3120R.dimen.exo_settings_offset);
        this.f18896na = (RecyclerView) LayoutInflater.from(context).inflate(C3120R.C3124layout.exo_styled_settings_list, (ViewGroup) r8);
        this.f18896na.setAdapter(this.f18898oa);
        this.f18896na.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f18902qa = new PopupWindow((View) this.f18896na, -2, -2, true);
        if (Util.f19577a < 23) {
            z11 = false;
            this.f18902qa.setBackgroundDrawable(new ColorDrawable(0));
        } else {
            z11 = false;
        }
        this.f18902qa.setOnDismissListener(this.f18869a);
        this.f18904ra = true;
        this.f18914wa = new DefaultTrackNameProvider(getResources());
        this.f18852G = this.f18894ma.getDrawable(C3120R.C3122drawable.exo_styled_controls_subtitle_on);
        this.f18853H = this.f18894ma.getDrawable(C3120R.C3122drawable.exo_styled_controls_subtitle_off);
        this.f18854I = this.f18894ma.getString(C3120R.string.exo_controls_cc_enabled_description);
        this.f18855J = this.f18894ma.getString(C3120R.string.exo_controls_cc_disabled_description);
        this.f18910ua = new TextTrackSelectionAdapter();
        this.f18912va = new AudioTrackSelectionAdapter();
        this.f18900pa = new PlaybackSpeedAdapter(this.f18894ma.getStringArray(C3120R.array.exo_playback_speeds), this.f18894ma.getIntArray(C3120R.array.exo_speed_multiplied_by_100));
        this.f18856K = this.f18894ma.getDrawable(C3120R.C3122drawable.exo_styled_controls_fullscreen_exit);
        this.f18857L = this.f18894ma.getDrawable(C3120R.C3122drawable.exo_styled_controls_fullscreen_enter);
        this.f18909u = this.f18894ma.getDrawable(C3120R.C3122drawable.exo_styled_controls_repeat_off);
        this.f18911v = this.f18894ma.getDrawable(C3120R.C3122drawable.exo_styled_controls_repeat_one);
        this.f18913w = this.f18894ma.getDrawable(C3120R.C3122drawable.exo_styled_controls_repeat_all);
        this.f18843A = this.f18894ma.getDrawable(C3120R.C3122drawable.exo_styled_controls_shuffle_on);
        this.f18845B = this.f18894ma.getDrawable(C3120R.C3122drawable.exo_styled_controls_shuffle_off);
        this.f18858M = this.f18894ma.getString(C3120R.string.exo_controls_fullscreen_exit_description);
        this.f18859N = this.f18894ma.getString(C3120R.string.exo_controls_fullscreen_enter_description);
        this.f18915x = this.f18894ma.getString(C3120R.string.exo_controls_repeat_off_description);
        this.f18917y = this.f18894ma.getString(C3120R.string.exo_controls_repeat_one_description);
        this.f18919z = this.f18894ma.getString(C3120R.string.exo_controls_repeat_all_description);
        this.f18850E = this.f18894ma.getString(C3120R.string.exo_controls_shuffle_on_description);
        this.f18851F = this.f18894ma.getString(C3120R.string.exo_controls_shuffle_off_description);
        this.f18892la.m26153a((View) ((ViewGroup) findViewById(C3120R.C3123id.exo_bottom_bar)), true);
        this.f18892la.m26153a(this.f18879f, z);
        this.f18892la.m26153a(this.f18881g, z2);
        this.f18892la.m26153a(this.f18873c, z10);
        this.f18892la.m26153a(this.f18875d, z9);
        this.f18892la.m26153a(this.f18889k, z6);
        this.f18892la.m26153a(this.f18916xa, z5);
        this.f18892la.m26153a(this.f18891l, z4);
        this.f18892la.m26153a(this.f18887j, this.f18876da != 0 ? true : z11);
        addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: c.b.a.a.n.c
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view10, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                StyledPlayerControlView.this.m26248a(view10, i3, i4, i5, i6, i7, i8, i9, i10);
            }
        });
    }

    /* renamed from: b */
    public final void m26228b(int i) {
        if (i == 0) {
            m26244a(this.f18900pa);
        } else if (i == 1) {
            m26244a(this.f18912va);
        } else {
            this.f18902qa.dismiss();
        }
    }

    /* renamed from: b */
    public final void m26227b(Player player) {
        int playbackState = player.getPlaybackState();
        if (playbackState == 1) {
            PlaybackPreparer playbackPreparer = this.f18863R;
            if (playbackPreparer != null) {
                playbackPreparer.m30283a();
            } else {
                this.f18861P.mo30759c(player);
            }
        } else if (playbackState == 4) {
            m26242a(player, player.mo30159g(), -9223372036854775807L);
        }
        this.f18861P.mo30758c(player, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$AudioTrackSelectionAdapter */
    /* loaded from: classes.dex */
    public final class AudioTrackSelectionAdapter extends TrackSelectionAdapter {
        public AudioTrackSelectionAdapter() {
            super();
        }

        @Override // com.google.android.exoplayer2.p338ui.StyledPlayerControlView.TrackSelectionAdapter
        /* renamed from: a */
        public void mo26166a(SubSettingViewHolder subSettingViewHolder) {
            boolean z;
            subSettingViewHolder.f18930a.setText(C3120R.string.exo_track_selection_auto);
            DefaultTrackSelector defaultTrackSelector = StyledPlayerControlView.this.f18908ta;
            Assertions.m25717a(defaultTrackSelector);
            DefaultTrackSelector.Parameters f = defaultTrackSelector.m26568f();
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= this.f18937c.size()) {
                    z = false;
                    break;
                }
                int intValue = this.f18937c.get(i2).intValue();
                MappingTrackSelector.MappedTrackInfo mappedTrackInfo = this.f18939e;
                Assertions.m25717a(mappedTrackInfo);
                if (f.m26556b(intValue, mappedTrackInfo.m26519c(intValue))) {
                    z = true;
                    break;
                }
                i2++;
            }
            View view = subSettingViewHolder.f18931b;
            if (z) {
                i = 4;
            }
            view.setVisibility(i);
            subSettingViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: c.b.a.a.n.k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    StyledPlayerControlView.AudioTrackSelectionAdapter.this.m26180a(view2);
                }
            });
        }

        /* renamed from: a */
        public /* synthetic */ void m26180a(View view) {
            if (StyledPlayerControlView.this.f18908ta != null) {
                DefaultTrackSelector.ParametersBuilder a = StyledPlayerControlView.this.f18908ta.m26568f().m26565a();
                for (int i = 0; i < this.f18937c.size(); i++) {
                    a = a.m26553a(this.f18937c.get(i).intValue());
                }
                DefaultTrackSelector defaultTrackSelector = StyledPlayerControlView.this.f18908ta;
                Assertions.m25717a(defaultTrackSelector);
                defaultTrackSelector.m26580a(a);
            }
            StyledPlayerControlView.this.f18898oa.m26169a(1, StyledPlayerControlView.this.getResources().getString(C3120R.string.exo_track_selection_auto));
            StyledPlayerControlView.this.f18902qa.dismiss();
        }

        @Override // com.google.android.exoplayer2.p338ui.StyledPlayerControlView.TrackSelectionAdapter
        /* renamed from: a */
        public void mo26163a(String str) {
            StyledPlayerControlView.this.f18898oa.m26169a(1, str);
        }

        @Override // com.google.android.exoplayer2.p338ui.StyledPlayerControlView.TrackSelectionAdapter
        /* renamed from: a */
        public void mo26162a(List<Integer> list, List<TrackInfo> list2, MappingTrackSelector.MappedTrackInfo mappedTrackInfo) {
            boolean z;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= list.size()) {
                    z = false;
                    break;
                }
                int intValue = list.get(i2).intValue();
                TrackGroupArray c = mappedTrackInfo.m26519c(intValue);
                if (StyledPlayerControlView.this.f18908ta != null && StyledPlayerControlView.this.f18908ta.m26568f().m26556b(intValue, c)) {
                    z = true;
                    break;
                }
                i2++;
            }
            if (!list2.isEmpty()) {
                if (z) {
                    while (true) {
                        if (i >= list2.size()) {
                            break;
                        }
                        TrackInfo trackInfo = list2.get(i);
                        if (trackInfo.f18936e) {
                            StyledPlayerControlView.this.f18898oa.m26169a(1, trackInfo.f18935d);
                            break;
                        }
                        i++;
                    }
                } else {
                    StyledPlayerControlView.this.f18898oa.m26169a(1, StyledPlayerControlView.this.getResources().getString(C3120R.string.exo_track_selection_auto));
                }
            } else {
                StyledPlayerControlView.this.f18898oa.m26169a(1, StyledPlayerControlView.this.getResources().getString(C3120R.string.exo_track_selection_none));
            }
            this.f18937c = list;
            this.f18938d = list2;
            this.f18939e = mappedTrackInfo;
        }
    }

    /* renamed from: a */
    public void m26238a(VisibilityListener visibilityListener) {
        Assertions.m25717a(visibilityListener);
        this.f18871b.add(visibilityListener);
    }

    /* renamed from: a */
    public void m26253a() {
        this.f18892la.m26160a();
    }

    /* renamed from: a */
    public final void m26239a(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, int i, List<TrackInfo> list) {
        TrackGroupArray c = mappedTrackInfo.m26519c(i);
        Player player = this.f18860O;
        Assertions.m25717a(player);
        TrackSelection a = player.mo30143o().m26506a(i);
        for (int i2 = 0; i2 < c.f16881b; i2++) {
            TrackGroup a2 = c.m27960a(i2);
            for (int i3 = 0; i3 < a2.f16877a; i3++) {
                Format a3 = a2.m27966a(i3);
                if (mappedTrackInfo.m26524a(i, i2, i3) == 4) {
                    list.add(new TrackInfo(i, i2, i3, this.f18914wa.mo26049a(a3), (a == null || a.mo26511a(a3) == -1) ? false : true));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$TextTrackSelectionAdapter */
    /* loaded from: classes.dex */
    public final class TextTrackSelectionAdapter extends TrackSelectionAdapter {
        public TextTrackSelectionAdapter() {
            super();
        }

        @Override // com.google.android.exoplayer2.p338ui.StyledPlayerControlView.TrackSelectionAdapter
        /* renamed from: a */
        public void mo26163a(String str) {
        }

        @Override // com.google.android.exoplayer2.p338ui.StyledPlayerControlView.TrackSelectionAdapter
        /* renamed from: a */
        public void mo26162a(List<Integer> list, List<TrackInfo> list2, MappingTrackSelector.MappedTrackInfo mappedTrackInfo) {
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= list2.size()) {
                    break;
                } else if (list2.get(i).f18936e) {
                    z = true;
                    break;
                } else {
                    i++;
                }
            }
            if (StyledPlayerControlView.this.f18916xa != null) {
                StyledPlayerControlView.this.f18916xa.setImageDrawable(z ? StyledPlayerControlView.this.f18852G : StyledPlayerControlView.this.f18853H);
                StyledPlayerControlView.this.f18916xa.setContentDescription(z ? StyledPlayerControlView.this.f18854I : StyledPlayerControlView.this.f18855J);
            }
            this.f18937c = list;
            this.f18938d = list2;
            this.f18939e = mappedTrackInfo;
        }

        @Override // com.google.android.exoplayer2.p338ui.StyledPlayerControlView.TrackSelectionAdapter
        /* renamed from: a */
        public void mo26166a(SubSettingViewHolder subSettingViewHolder) {
            boolean z;
            subSettingViewHolder.f18930a.setText(C3120R.string.exo_track_selection_none);
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= this.f18938d.size()) {
                    z = true;
                    break;
                } else if (this.f18938d.get(i2).f18936e) {
                    z = false;
                    break;
                } else {
                    i2++;
                }
            }
            View view = subSettingViewHolder.f18931b;
            if (!z) {
                i = 4;
            }
            view.setVisibility(i);
            subSettingViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: c.b.a.a.n.n
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    StyledPlayerControlView.TextTrackSelectionAdapter.this.m26167a(view2);
                }
            });
        }

        /* renamed from: a */
        public /* synthetic */ void m26167a(View view) {
            if (StyledPlayerControlView.this.f18908ta != null) {
                DefaultTrackSelector.ParametersBuilder a = StyledPlayerControlView.this.f18908ta.m26568f().m26565a();
                for (int i = 0; i < this.f18937c.size(); i++) {
                    int intValue = this.f18937c.get(i).intValue();
                    a = a.m26553a(intValue).m26550a(intValue, true);
                }
                DefaultTrackSelector defaultTrackSelector = StyledPlayerControlView.this.f18908ta;
                Assertions.m25717a(defaultTrackSelector);
                defaultTrackSelector.m26580a(a);
                StyledPlayerControlView.this.f18902qa.dismiss();
            }
        }

        @Override // com.google.android.exoplayer2.p338ui.StyledPlayerControlView.TrackSelectionAdapter
        /* renamed from: a */
        public void mo8886b(SubSettingViewHolder subSettingViewHolder, int i) {
            super.mo8886b(subSettingViewHolder, i);
            if (i > 0) {
                subSettingViewHolder.f18931b.setVisibility(this.f18938d.get(i + (-1)).f18936e ? 0 : 4);
            }
        }
    }

    /* renamed from: c */
    public final void m26223c(Player player) {
        int playbackState = player.getPlaybackState();
        if (playbackState == 1 || playbackState == 4 || !player.mo30139q()) {
            m26227b(player);
        } else {
            m26243a(player);
        }
    }

    /* renamed from: a */
    public final void m26244a(RecyclerView.Adapter<?> adapter) {
        this.f18896na.setAdapter(adapter);
        m26193r();
        this.f18904ra = false;
        this.f18902qa.dismiss();
        this.f18904ra = true;
        this.f18902qa.showAsDropDown(this, (getWidth() - this.f18902qa.getWidth()) - this.f18906sa, (-this.f18902qa.getHeight()) - this.f18906sa);
    }

    /* renamed from: a */
    public final void m26230a(boolean z, @Nullable View view) {
        if (view != null) {
            view.setEnabled(z);
            view.setAlpha(z ? this.f18847C : this.f18849D);
        }
    }

    /* renamed from: a */
    public final void m26241a(Player player, long j) {
        int i;
        Timeline m = player.mo30147m();
        if (this.f18868W && !m.m30081c()) {
            int b = m.mo27793b();
            i = 0;
            while (true) {
                long d = m.m30086a(i, this.f18905s).m30059d();
                if (j < d) {
                    break;
                } else if (i == b - 1) {
                    j = d;
                    break;
                } else {
                    j -= d;
                    i++;
                }
            }
        } else {
            i = player.mo30159g();
        }
        m26242a(player, i, j);
        m26199o();
    }

    /* renamed from: a */
    public final boolean m26242a(Player player, int i, long j) {
        return this.f18861P.mo30768a(player, i, j);
    }

    /* renamed from: a */
    public final void m26249a(View view) {
        if (this.f18864S != null) {
            this.f18865T = !this.f18865T;
            m26245a(this.f18918ya, this.f18865T);
            m26245a(this.f18920za, this.f18865T);
            OnFullScreenModeChangedListener onFullScreenModeChangedListener = this.f18864S;
            if (onFullScreenModeChangedListener != null) {
                onFullScreenModeChangedListener.m26179a(this.f18865T);
            }
        }
    }

    /* renamed from: a */
    public final void m26245a(@Nullable ImageView imageView, boolean z) {
        if (imageView != null) {
            if (z) {
                imageView.setImageDrawable(this.f18856K);
                imageView.setContentDescription(this.f18858M);
                return;
            }
            imageView.setImageDrawable(this.f18857L);
            imageView.setContentDescription(this.f18859N);
        }
    }

    /* renamed from: a */
    public boolean m26250a(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        Player player = this.f18860O;
        if (player == null || !m26252a(keyCode)) {
            return false;
        }
        if (keyEvent.getAction() != 0) {
            return true;
        }
        if (keyCode == 90) {
            if (player.getPlaybackState() == 4) {
                return true;
            }
            this.f18861P.mo30762b(player);
            return true;
        } else if (keyCode == 89) {
            this.f18861P.mo30770a(player);
            return true;
        } else if (keyEvent.getRepeatCount() != 0) {
            return true;
        } else {
            if (keyCode == 79 || keyCode == 85) {
                m26223c(player);
                return true;
            } else if (keyCode == 87) {
                this.f18861P.mo30755e(player);
                return true;
            } else if (keyCode == 88) {
                this.f18861P.mo30756d(player);
                return true;
            } else if (keyCode == 126) {
                m26227b(player);
                return true;
            } else if (keyCode != 127) {
                return true;
            } else {
                m26243a(player);
                return true;
            }
        }
    }

    /* renamed from: a */
    public final void m26248a(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = i4 - i2;
        int i10 = i8 - i6;
        if (!(i3 - i == i7 - i5 && i9 == i10) && this.f18902qa.isShowing()) {
            m26193r();
            this.f18902qa.update(view, (getWidth() - this.f18902qa.getWidth()) - this.f18906sa, (-this.f18902qa.getHeight()) - this.f18906sa, -1, -1);
        }
    }

    /* renamed from: a */
    public final void m26243a(Player player) {
        this.f18861P.mo30758c(player, false);
    }

    /* renamed from: a */
    public static boolean m26240a(Timeline timeline, Timeline.Window window) {
        if (timeline.mo27793b() > 100) {
            return false;
        }
        int b = timeline.mo27793b();
        for (int i = 0; i < b; i++) {
            if (timeline.m30086a(i, window).f14355r == -9223372036854775807L) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static void m26247a(View view, View.OnClickListener onClickListener) {
        if (view != null) {
            view.setVisibility(8);
            view.setOnClickListener(onClickListener);
        }
    }

    /* renamed from: a */
    public static void m26246a(@Nullable View view, boolean z) {
        if (view != null) {
            if (z) {
                view.setVisibility(0);
            } else {
                view.setVisibility(8);
            }
        }
    }

    /* renamed from: a */
    public static int m26251a(TypedArray typedArray, int i) {
        return typedArray.getInt(C3120R.styleable.StyledPlayerControlView_repeat_toggle_modes, i);
    }
}
