package com.google.android.exoplayer2.p217ui;

import android.content.Context;
import android.util.AttributeSet;
import com.google.android.exoplayer2.AbstractC6039d;
import com.google.android.exoplayer2.C6087e;
import com.google.android.exoplayer2.p217ui.PlayerControlView;

@Deprecated
/* renamed from: com.google.android.exoplayer2.ui.PlaybackControlView */
/* loaded from: classes4.dex */
public class PlaybackControlView extends PlayerControlView {
    @Deprecated

    /* renamed from: a */
    public static final AbstractC6700a f21923a = new C6701b();

    /* renamed from: b */
    public static final int f21924b = 15000;

    /* renamed from: c */
    public static final int f21925c = 5000;

    /* renamed from: d */
    public static final int f21926d = 5000;

    /* renamed from: e */
    public static final int f21927e = 0;

    /* renamed from: f */
    public static final int f21928f = 100;

    @Deprecated
    /* renamed from: com.google.android.exoplayer2.ui.PlaybackControlView$a */
    /* loaded from: classes4.dex */
    public interface AbstractC6700a extends AbstractC6039d {
    }

    @Deprecated
    /* renamed from: com.google.android.exoplayer2.ui.PlaybackControlView$c */
    /* loaded from: classes4.dex */
    public interface AbstractC6702c extends PlayerControlView.AbstractC6706b {
    }

    /* renamed from: com.google.android.exoplayer2.ui.PlaybackControlView$b */
    /* loaded from: classes4.dex */
    private static final class C6701b extends C6087e implements AbstractC6700a {
        private C6701b() {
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
