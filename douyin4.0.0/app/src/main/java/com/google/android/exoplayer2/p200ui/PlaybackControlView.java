package com.google.android.exoplayer2.p200ui;

import android.content.Context;
import android.util.AttributeSet;
import com.google.android.exoplayer2.ControlDispatcher;
import com.google.android.exoplayer2.DefaultControlDispatcher;
import com.google.android.exoplayer2.p200ui.PlayerControlView;

@Deprecated
/* renamed from: com.google.android.exoplayer2.ui.PlaybackControlView */
/* loaded from: classes.dex */
public class PlaybackControlView extends PlayerControlView {
    @Deprecated

    /* renamed from: a */
    public static final AbstractC2807a f19800a = new C2808b();

    /* renamed from: b */
    public static final int f19801b = 15000;

    /* renamed from: c */
    public static final int f19802c = 5000;

    /* renamed from: d */
    public static final int f19803d = 5000;

    /* renamed from: e */
    public static final int f19804e = 0;

    /* renamed from: f */
    public static final int f19805f = 100;

    @Deprecated
    /* renamed from: com.google.android.exoplayer2.ui.PlaybackControlView$a */
    /* loaded from: classes.dex */
    public interface AbstractC2807a extends ControlDispatcher {
    }

    @Deprecated
    /* renamed from: com.google.android.exoplayer2.ui.PlaybackControlView$c */
    /* loaded from: classes.dex */
    public interface AbstractC2809c extends PlayerControlView.AbstractC2813b {
    }

    /* renamed from: com.google.android.exoplayer2.ui.PlaybackControlView$b */
    /* loaded from: classes.dex */
    private static final class C2808b extends DefaultControlDispatcher implements AbstractC2807a {
        private C2808b() {
        }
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
