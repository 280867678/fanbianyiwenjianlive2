package com.niming.weipa.p298ui.focus_on.adapter;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.core.app.NotificationCompat;
import com.blankj.utilcode.util.LogUtils;
import com.niming.framework.p291a.EventUtils;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.p298ui.hot_video.SampleCoverVideo;
import com.shuyu.gsyvideoplayer.p322c.GSYSampleCallBack;
import com.wechat.gogogo_0423.R;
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
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 '2\u00020\u0001:\u0001'B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014J\b\u0010\u0016\u001a\u00020\u0012H\u0014J\u0010\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0019H\u0007J\u0018\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0007H\u0014J\u0010\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0010\u0010!\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u0007H\u0016J\u0010\u0010#\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u0007H\u0014J\u0006\u0010$\u001a\u00020\u0012J\u0006\u0010%\u001a\u00020\u0012J\u0006\u0010&\u001a\u00020\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006("}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/adapter/LouFengVideoView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", NotificationCompat.f4168al, "Landroid/widget/ProgressBar;", "getProgress", "()Landroid/widget/ProgressBar;", "videoView", "Lcom/niming/weipa/ui/hot_video/SampleCoverVideo;", "getVideoView", "()Lcom/niming/weipa/ui/hot_video/SampleCoverVideo;", "initVideo", "", "url", "", "cover", "onDetachedFromWindow", "onEventRefresh", "refreshEvent", "Lcom/niming/weipa/model/RefreshEvent;", "onVisibilityChanged", "changedView", "Landroid/view/View;", "visibility", "onWindowFocusChanged", "hasWindowFocus", "", "onWindowSystemUiVisibilityChanged", "visible", "onWindowVisibilityChanged", "pauseVideo", "resumeVideo", "stopVideo", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.adapter.LouFengVideoView */
/* loaded from: classes2.dex */
public final class LouFengVideoView extends FrameLayout {

    /* renamed from: d */
    private static int f30033d;
    @NotNull

    /* renamed from: b */
    private final SampleCoverVideo f30036b;
    @NotNull

    /* renamed from: c */
    private final ProgressBar f30037c;

    /* renamed from: g */
    private HashMap f30038g;

    /* renamed from: a */
    public static final C5559a f30032a = new C5559a(null);

    /* renamed from: e */
    private static int f30034e = 1;

    /* renamed from: f */
    private static int f30035f = 2;

    @JvmOverloads
    public LouFengVideoView(@NotNull Context context) {
        this(context, null, 0, 6, null);
    }

    @JvmOverloads
    public LouFengVideoView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    /* renamed from: d */
    public View m10204d(int i) {
        if (this.f30038g == null) {
            this.f30038g = new HashMap();
        }
        View view = (View) this.f30038g.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f30038g.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: g */
    public void m10201g() {
        HashMap hashMap = this.f30038g;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @JvmOverloads
    public /* synthetic */ LouFengVideoView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LouFengVideoView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkParameterIsNotNull(context, "context");
        View inflate = LayoutInflater.from(context).inflate(R.layout.view_lou_feng_video, (ViewGroup) this, true);
        View findViewById = inflate.findViewById(R.id.sampleCoverVideo);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "inflate.findViewById(R.id.sampleCoverVideo)");
        this.f30036b = (SampleCoverVideo) findViewById;
        View findViewById2 = inflate.findViewById(R.id.progressBar);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "inflate.findViewById(R.id.progressBar)");
        this.f30037c = (ProgressBar) findViewById2;
        this.f30036b.setLooping(true);
        this.f30036b.setNeedShowWifiTip(false);
        this.f30036b.setKeepScreenOn(true);
        this.f30036b.setIsTouchWiget(false);
        EventUtils.m12182a(this);
        this.f30036b.setVideoAllCallBack(new GSYSampleCallBack() { // from class: com.niming.weipa.ui.focus_on.adapter.LouFengVideoView.1
            @Override // com.shuyu.gsyvideoplayer.p322c.GSYSampleCallBack, com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
            /* renamed from: f */
            public void mo5604f(@Nullable String str, @NotNull Object... objects) {
                Intrinsics.checkParameterIsNotNull(objects, "objects");
                super.mo5604f(str, Arrays.copyOf(objects, objects.length));
                LogUtils.m31413b("video onStartPrepared");
            }

            @Override // com.shuyu.gsyvideoplayer.p322c.GSYSampleCallBack, com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
            /* renamed from: a */
            public void mo5609a(@Nullable String str, @NotNull Object... objects) {
                Intrinsics.checkParameterIsNotNull(objects, "objects");
                super.mo5609a(str, Arrays.copyOf(objects, objects.length));
                LogUtils.m31413b("video onPrepared");
                LouFengVideoView.this.getProgress().setVisibility(8);
            }
        });
    }

    @NotNull
    public final SampleCoverVideo getVideoView() {
        return this.f30036b;
    }

    @NotNull
    public final ProgressBar getProgress() {
        return this.f30037c;
    }

    /* compiled from: LouFengVideoView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\b¨\u0006\u000f"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/adapter/LouFengVideoView$Companion;", "", "()V", "LOUFENG_VIDEO_STATE_PAUSE", "", "getLOUFENG_VIDEO_STATE_PAUSE", "()I", "setLOUFENG_VIDEO_STATE_PAUSE", "(I)V", "LOUFENG_VIDEO_STATE_PLAY", "getLOUFENG_VIDEO_STATE_PLAY", "setLOUFENG_VIDEO_STATE_PLAY", "LOUFENG_VIDEO_STATE_RELEASE", "getLOUFENG_VIDEO_STATE_RELEASE", "setLOUFENG_VIDEO_STATE_RELEASE", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.adapter.LouFengVideoView$a */
    /* loaded from: classes2.dex */
    public static final class C5559a {
        private C5559a() {
        }

        public /* synthetic */ C5559a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final int m10200a() {
            return LouFengVideoView.f30033d;
        }

        /* renamed from: a */
        public final void m10199a(int i) {
            LouFengVideoView.f30033d = i;
        }

        /* renamed from: b */
        public final int m10198b() {
            return LouFengVideoView.f30034e;
        }

        /* renamed from: b */
        public final void m10197b(int i) {
            LouFengVideoView.f30034e = i;
        }

        /* renamed from: c */
        public final int m10196c() {
            return LouFengVideoView.f30035f;
        }

        /* renamed from: c */
        public final void m10195c(int i) {
            LouFengVideoView.f30035f = i;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public final void m10211a(@NotNull RefreshEvent refreshEvent) {
        Intrinsics.checkParameterIsNotNull(refreshEvent, "refreshEvent");
        if (refreshEvent.getCode() == 29) {
            Object data = refreshEvent.getData();
            if (data != null) {
                int intValue = ((Integer) data).intValue();
                if (intValue == f30033d) {
                    m10207c();
                } else if (intValue == f30034e) {
                    m10209b();
                } else if (intValue == f30035f) {
                    m10213a();
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LogUtils.m31413b("LouFengVideoView onDetachedFromWindow");
        EventUtils.m12181b(this);
    }

    /* renamed from: a */
    public final void m10210a(@NotNull String url, @NotNull String cover) {
        Intrinsics.checkParameterIsNotNull(url, "url");
        Intrinsics.checkParameterIsNotNull(cover, "cover");
        this.f30036b.mo5029a(url, true, "");
        this.f30036b.m9180a(cover, R.drawable.icon_img_room2);
        this.f30036b.mo4357U_();
        LogUtils.m31413b("videoView.currentState = initVideo");
    }

    /* renamed from: a */
    public final void m10213a() {
        this.f30036b.mo5033a();
    }

    /* renamed from: b */
    public final void m10209b() {
        LogUtils.m31413b("videoView.currentState = " + this.f30036b.getCurrentState());
        if (this.f30036b.getCurrentState() == 2) {
            this.f30036b.mo4314q();
        }
    }

    /* renamed from: c */
    public final void m10207c() {
        LogUtils.m31413b("videoView.currentState = " + this.f30036b.getCurrentState());
        if (this.f30036b.getCurrentState() == 5 || this.f30036b.getCurrentState() == 0) {
            this.f30036b.mo4314q();
        }
    }

    @Override // android.view.View
    protected void onVisibilityChanged(@NotNull View changedView, int i) {
        Intrinsics.checkParameterIsNotNull(changedView, "changedView");
        super.onVisibilityChanged(changedView, i);
        LogUtils.m31413b("onVisibilityChanged visibility = " + i);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        LogUtils.m31413b("onWindowFocusChanged hasWindowFocus =" + z + ' ');
    }

    @Override // android.view.View
    public void onWindowSystemUiVisibilityChanged(int i) {
        super.onWindowSystemUiVisibilityChanged(i);
        LogUtils.m31413b("onWindowSystemUiVisibilityChanged visible = " + i);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        LogUtils.m31413b("onWindowVisibilityChanged visibility = " + i);
    }
}
