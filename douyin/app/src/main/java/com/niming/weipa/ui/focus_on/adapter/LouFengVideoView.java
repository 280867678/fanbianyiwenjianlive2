package com.niming.weipa.ui.focus_on.adapter;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.core.app.NotificationCompat;
import com.blankj.utilcode.util.LogUtils;
import com.niming.framework.b.d;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.ui.hot_video.SampleCoverVideo;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LouFengVideoView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 '2\u00020\u0001:\u0001'B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014J\b\u0010\u0016\u001a\u00020\u0012H\u0014J\u0010\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0019H\u0007J\u0018\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0007H\u0014J\u0010\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0010\u0010!\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u0007H\u0016J\u0010\u0010#\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u0007H\u0014J\u0006\u0010$\u001a\u00020\u0012J\u0006\u0010%\u001a\u00020\u0012J\u0006\u0010&\u001a\u00020\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006("}, d2 = {"Lcom/niming/weipa/ui/focus_on/adapter/LouFengVideoView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", NotificationCompat.l0, "Landroid/widget/ProgressBar;", "getProgress", "()Landroid/widget/ProgressBar;", "videoView", "Lcom/niming/weipa/ui/hot_video/SampleCoverVideo;", "getVideoView", "()Lcom/niming/weipa/ui/hot_video/SampleCoverVideo;", "initVideo", "", "url", "", "cover", "onDetachedFromWindow", "onEventRefresh", "refreshEvent", "Lcom/niming/weipa/model/RefreshEvent;", "onVisibilityChanged", "changedView", "Landroid/view/View;", "visibility", "onWindowFocusChanged", "hasWindowFocus", "", "onWindowSystemUiVisibilityChanged", "visible", "onWindowVisibilityChanged", "pauseVideo", "resumeVideo", "stopVideo", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class LouFengVideoView extends FrameLayout {
    private static int r0;
    @NotNull
    private final SampleCoverVideo o0;
    @NotNull
    private final ProgressBar p0;
    private HashMap q0;
    public static final b u0 = new b(null);
    private static int s0 = 1;
    private static int t0 = 2;

    /* compiled from: LouFengVideoView.kt */
    /* loaded from: classes2.dex */
    public static final class a extends com.shuyu.gsyvideoplayer.g.b {
        a() {
        }

        @Override // com.shuyu.gsyvideoplayer.g.b, com.shuyu.gsyvideoplayer.g.h
        public void f(@Nullable String str, @NotNull Object... objects) {
            Intrinsics.checkParameterIsNotNull(objects, "objects");
            super.f(str, Arrays.copyOf(objects, objects.length));
            LogUtils.b("video onStartPrepared");
        }

        @Override // com.shuyu.gsyvideoplayer.g.b, com.shuyu.gsyvideoplayer.g.h
        public void l(@Nullable String str, @NotNull Object... objects) {
            Intrinsics.checkParameterIsNotNull(objects, "objects");
            super.l(str, Arrays.copyOf(objects, objects.length));
            LogUtils.b("video onPrepared");
            LouFengVideoView.this.getProgress().setVisibility(8);
        }
    }

    /* compiled from: LouFengVideoView.kt */
    /* loaded from: classes2.dex */
    public static final class b {
        private b() {
        }

        public final int a() {
            return LouFengVideoView.s0;
        }

        public final int b() {
            return LouFengVideoView.r0;
        }

        public final int c() {
            return LouFengVideoView.t0;
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(int i) {
            LouFengVideoView.s0 = i;
        }

        public final void b(int i) {
            LouFengVideoView.r0 = i;
        }

        public final void c(int i) {
            LouFengVideoView.t0 = i;
        }
    }

    @JvmOverloads
    public LouFengVideoView(@NotNull Context context) {
        this(context, null, 0, 6, null);
    }

    @JvmOverloads
    public LouFengVideoView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ LouFengVideoView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public View a(int i) {
        if (this.q0 == null) {
            this.q0 = new HashMap();
        }
        View view = (View) this.q0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.q0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void a() {
        HashMap hashMap = this.q0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void a(@NotNull RefreshEvent refreshEvent) {
        Intrinsics.checkParameterIsNotNull(refreshEvent, "refreshEvent");
        if (refreshEvent.getCode() == 29) {
            Object data = refreshEvent.getData();
            if (data != null) {
                int intValue = ((Integer) data).intValue();
                if (intValue == r0) {
                    c();
                } else if (intValue == s0) {
                    b();
                } else if (intValue == t0) {
                    d();
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            }
        }
    }

    @NotNull
    public final ProgressBar getProgress() {
        return this.p0;
    }

    @NotNull
    public final SampleCoverVideo getVideoView() {
        return this.o0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LogUtils.b("LouFengVideoView onDetachedFromWindow");
        d.c(this);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(@NotNull View changedView, int i) {
        Intrinsics.checkParameterIsNotNull(changedView, "changedView");
        super.onVisibilityChanged(changedView, i);
        LogUtils.b("onVisibilityChanged visibility = " + i);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        LogUtils.b("onWindowFocusChanged hasWindowFocus =" + z + ' ');
    }

    @Override // android.view.View
    public void onWindowSystemUiVisibilityChanged(int i) {
        super.onWindowSystemUiVisibilityChanged(i);
        LogUtils.b("onWindowSystemUiVisibilityChanged visible = " + i);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        LogUtils.b("onWindowVisibilityChanged visibility = " + i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LouFengVideoView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkParameterIsNotNull(context, "context");
        View inflate = LayoutInflater.from(context).inflate(R.layout.view_lou_feng_video, (ViewGroup) this, true);
        View findViewById = inflate.findViewById(R.id.sampleCoverVideo);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "inflate.findViewById(R.id.sampleCoverVideo)");
        this.o0 = (SampleCoverVideo) findViewById;
        View findViewById2 = inflate.findViewById(R.id.progressBar);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "inflate.findViewById(R.id.progressBar)");
        this.p0 = (ProgressBar) findViewById2;
        this.o0.setLooping(true);
        this.o0.setNeedShowWifiTip(false);
        this.o0.setKeepScreenOn(true);
        this.o0.setIsTouchWiget(false);
        d.a(this);
        this.o0.setVideoAllCallBack(new a());
    }

    public final void b() {
        LogUtils.b("videoView.currentState = " + this.o0.getCurrentState());
        if (this.o0.getCurrentState() == 2) {
            this.o0.Z();
        }
    }

    public final void c() {
        LogUtils.b("videoView.currentState = " + this.o0.getCurrentState());
        if (this.o0.getCurrentState() == 5 || this.o0.getCurrentState() == 0) {
            this.o0.Z();
        }
    }

    public final void d() {
        this.o0.I();
    }

    public final void a(@NotNull String url, @NotNull String cover) {
        Intrinsics.checkParameterIsNotNull(url, "url");
        Intrinsics.checkParameterIsNotNull(cover, "cover");
        this.o0.a(url, true, "");
        this.o0.a(cover, R.drawable.icon_img_room2);
        this.o0.L();
        LogUtils.b("videoView.currentState = initVideo");
    }
}
