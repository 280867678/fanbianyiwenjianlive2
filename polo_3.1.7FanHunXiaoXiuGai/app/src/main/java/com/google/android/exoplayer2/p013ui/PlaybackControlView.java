package com.google.android.exoplayer2.p013ui;

import android.content.Context;
import android.util.AttributeSet;
import p067e.p170j.p171a.p172a.ControlDispatcher;
import p067e.p170j.p171a.p172a.DefaultControlDispatcher;

@Deprecated
/* renamed from: com.google.android.exoplayer2.ui.PlaybackControlView */
/* loaded from: classes.dex */
public class PlaybackControlView extends PlayerControlView {

    @Deprecated
    /* renamed from: com.google.android.exoplayer2.ui.PlaybackControlView$b */
    /* loaded from: classes.dex */
    public interface AbstractC1494b extends ControlDispatcher {
    }

    @Deprecated
    /* renamed from: com.google.android.exoplayer2.ui.PlaybackControlView$c */
    /* loaded from: classes.dex */
    public static final class C1495c extends DefaultControlDispatcher implements AbstractC1494b {
        public C1495c() {
        }
    }

    static {
        new C1495c();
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
}
