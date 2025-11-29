package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.util.AttributeSet;
import com.google.android.exoplayer2.ControlDispatcher;
import com.google.android.exoplayer2.ui.PlayerControlView;

@Deprecated
/* loaded from: classes.dex */
public class PlaybackControlView extends PlayerControlView {
    @Deprecated
    public static final b k1 = new c();
    public static final int l1 = 15000;
    public static final int m1 = 5000;
    public static final int n1 = 5000;
    public static final int o1 = 0;
    public static final int p1 = 100;

    @Deprecated
    /* loaded from: classes.dex */
    public interface b extends ControlDispatcher {
    }

    /* loaded from: classes.dex */
    private static final class c extends com.google.android.exoplayer2.d implements b {
        private c() {
        }
    }

    @Deprecated
    /* loaded from: classes.dex */
    public interface d extends PlayerControlView.d {
    }

    public PlaybackControlView(Context context) {
        super(context);
    }

    public PlaybackControlView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public PlaybackControlView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public PlaybackControlView(Context context, AttributeSet attributeSet, int i, AttributeSet attributeSet2) {
        super(context, attributeSet, i, attributeSet2);
    }
}
