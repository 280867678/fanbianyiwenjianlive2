package com.niming.weipa.p274ui.focus_on.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.lili.dwalulu.R;
import com.niming.baseadapter.RecyclerSupportAdapter;
import com.niming.framework.base.BaseAdapterView;
import com.niming.weipa.C4800R;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p270b.ImageLoaderUtils;
import com.niming.weipa.p274ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.p274ui.profile.profile_home.PersonalHomePageActivity;
import com.shuyu.gsyvideoplayer.GSYVideoManager;
import com.shuyu.gsyvideoplayer.p293c.GSYSampleCallBack;
import com.shuyu.gsyvideoplayer.p296f.CommonUtil;
import com.xsl.exvideolib.view.XPreviewVideoPlayer;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: RecommendedVideo1ChildView.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0012\u001a\u00020\u0013H\u0014J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u0015H\u0014J\b\u0010\u0017\u001a\u00020\u0015H\u0002J\b\u0010\u0018\u001a\u00020\u0015H\u0014J\b\u0010\u0019\u001a\u00020\u0015H\u0002J\b\u0010\u001a\u001a\u00020\u0015H\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001b"}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/widget/RecommendedVideo1ChildView;", "Lcom/niming/framework/base/BaseAdapterView;", "Lcom/niming/weipa/model/VideoInfo2;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "ivVideoCover", "Landroid/widget/ImageView;", "getIvVideoCover", "()Landroid/widget/ImageView;", "setIvVideoCover", "(Landroid/widget/ImageView;)V", "previewVideoPlayer", "Lcom/xsl/exvideolib/view/XPreviewVideoPlayer;", "getPreviewVideoPlayer", "()Lcom/xsl/exvideolib/view/XPreviewVideoPlayer;", "setPreviewVideoPlayer", "(Lcom/xsl/exvideolib/view/XPreviewVideoPlayer;)V", "getViewRes", "", "initVideo", "", "initView", "loadThumbImageView", "onDetachedFromWindow", "playVideo", "update", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.RecommendedVideo1ChildView */
/* loaded from: classes2.dex */
public final class RecommendedVideo1ChildView extends BaseAdapterView<VideoInfo2> {
    @Nullable

    /* renamed from: a */
    private XPreviewVideoPlayer f27670a;
    @Nullable

    /* renamed from: b */
    private ImageView f27671b;

    /* renamed from: c */
    private HashMap f27672c;

    /* renamed from: a */
    public View m8075a(int i) {
        if (this.f27672c == null) {
            this.f27672c = new HashMap();
        }
        View view = (View) this.f27672c.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f27672c.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m8076a() {
        HashMap hashMap = this.f27672c;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.layout_recommended_item_view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendedVideo1ChildView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* renamed from: b */
    public static final /* synthetic */ VideoInfo2 m8070b(RecommendedVideo1ChildView recommendedVideo1ChildView) {
        return (VideoInfo2) recommendedVideo1ChildView.data;
    }

    @Nullable
    public final XPreviewVideoPlayer getPreviewVideoPlayer() {
        return this.f27670a;
    }

    public final void setPreviewVideoPlayer(@Nullable XPreviewVideoPlayer xPreviewVideoPlayer) {
        this.f27670a = xPreviewVideoPlayer;
    }

    @Nullable
    public final ImageView getIvVideoCover() {
        return this.f27671b;
    }

    public final void setIvVideoCover(@Nullable ImageView imageView) {
        this.f27671b = imageView;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f27670a = (XPreviewVideoPlayer) findViewById(R.id.previewVideoPlayer);
        this.f27671b = (ImageView) findViewById(R.id.ivVideoCover);
        ((ImageView) m8075a(C4800R.C4802id.ivAvatar)).setOnClickListener(new View$OnClickListenerC5077c());
        m8071b();
    }

    /* compiled from: RecommendedVideo1ChildView.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3936d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.RecommendedVideo1ChildView$c */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC5077c implements View.OnClickListener {
        View$OnClickListenerC5077c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PersonalHomePageActivity.m7324a(RecommendedVideo1ChildView.this.context, RecommendedVideo1ChildView.m8070b(RecommendedVideo1ChildView.this));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        XPreviewVideoPlayer xPreviewVideoPlayer = this.f27670a;
        if (xPreviewVideoPlayer != null) {
            xPreviewVideoPlayer.mo4451a();
        }
    }

    /* renamed from: b */
    private final void m8071b() {
        ImageView fullscreenButton;
        ImageView backButton;
        XPreviewVideoPlayer xPreviewVideoPlayer = this.f27670a;
        if (!(xPreviewVideoPlayer == null || (backButton = xPreviewVideoPlayer.getBackButton()) == null)) {
            backButton.setVisibility(8);
        }
        XPreviewVideoPlayer xPreviewVideoPlayer2 = this.f27670a;
        if (!(xPreviewVideoPlayer2 == null || (fullscreenButton = xPreviewVideoPlayer2.getFullscreenButton()) == null)) {
            fullscreenButton.setVisibility(8);
        }
        XPreviewVideoPlayer xPreviewVideoPlayer3 = this.f27670a;
        if (xPreviewVideoPlayer3 != null) {
            xPreviewVideoPlayer3.setReleaseWhenLossAudio(true);
        }
        XPreviewVideoPlayer xPreviewVideoPlayer4 = this.f27670a;
        if (xPreviewVideoPlayer4 != null) {
            xPreviewVideoPlayer4.setIsTouchWiget(false);
        }
        XPreviewVideoPlayer xPreviewVideoPlayer5 = this.f27670a;
        if (xPreviewVideoPlayer5 != null) {
            xPreviewVideoPlayer5.setNeedShowWifiTip(false);
        }
        XPreviewVideoPlayer xPreviewVideoPlayer6 = this.f27670a;
        if (xPreviewVideoPlayer6 != null) {
            xPreviewVideoPlayer6.setKeepScreenOn(true);
        }
        XPreviewVideoPlayer xPreviewVideoPlayer7 = this.f27670a;
        if (xPreviewVideoPlayer7 != null) {
            xPreviewVideoPlayer7.setLooping(true);
        }
        XPreviewVideoPlayer xPreviewVideoPlayer8 = this.f27670a;
        if (xPreviewVideoPlayer8 != null) {
            xPreviewVideoPlayer8.setFitsSystemWindows(true);
        }
        XPreviewVideoPlayer xPreviewVideoPlayer9 = this.f27670a;
        if (xPreviewVideoPlayer9 != null) {
            xPreviewVideoPlayer9.setVideoAllCallBack(new C5075a());
        }
        XPreviewVideoPlayer xPreviewVideoPlayer10 = this.f27670a;
        if (xPreviewVideoPlayer10 != null) {
            xPreviewVideoPlayer10.setOnVideoClickListener(new C5076b());
        }
    }

    /* compiled from: RecommendedVideo1ChildView.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J/\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0016\u0010\u0006\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\b0\u0007\"\u0004\u0018\u00010\bH\u0016¢\u0006\u0002\u0010\tJ/\u0010\n\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0016\u0010\u0006\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\b0\u0007\"\u0004\u0018\u00010\bH\u0016¢\u0006\u0002\u0010\t¨\u0006\u000b"}, m3936d2 = {"com/niming/weipa/ui/focus_on/widget/RecommendedVideo1ChildView$initVideo$1", "Lcom/shuyu/gsyvideoplayer/listener/GSYSampleCallBack;", "onPrepared", "", "url", "", "objects", "", "", "(Ljava/lang/String;[Ljava/lang/Object;)V", "onStartPrepared", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.RecommendedVideo1ChildView$a */
    /* loaded from: classes2.dex */
    public static final class C5075a extends GSYSampleCallBack {
        C5075a() {
        }

        @Override // com.shuyu.gsyvideoplayer.p293c.GSYSampleCallBack, com.shuyu.gsyvideoplayer.p293c.VideoAllCallBack
        /* renamed from: a */
        public void mo5688a(@Nullable String str, @NotNull Object... objects) {
            Intrinsics.checkParameterIsNotNull(objects, "objects");
            super.mo5688a(str, Arrays.copyOf(objects, objects.length));
            GSYVideoManager a = GSYVideoManager.m5666a();
            Intrinsics.checkExpressionValueIsNotNull(a, "GSYVideoManager.instance()");
            a.m5699b(true);
        }

        @Override // com.shuyu.gsyvideoplayer.p293c.GSYSampleCallBack, com.shuyu.gsyvideoplayer.p293c.VideoAllCallBack
        /* renamed from: f */
        public void mo5683f(@Nullable String str, @NotNull Object... objects) {
            Intrinsics.checkParameterIsNotNull(objects, "objects");
            super.mo5688a(str, Arrays.copyOf(objects, objects.length));
            RecommendedVideo1ChildView.this.m8067d();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendedVideo1ChildView.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3936d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.RecommendedVideo1ChildView$b */
    /* loaded from: classes2.dex */
    public static final class C5076b implements XPreviewVideoPlayer.AbstractC5847a {
        C5076b() {
        }

        @Override // com.xsl.exvideolib.view.XPreviewVideoPlayer.AbstractC5847a
        /* renamed from: a */
        public final void mo4449a(View view) {
            VideoDetailActivity.C5001a aVar = VideoDetailActivity.f27502c;
            Context context = RecommendedVideo1ChildView.this.context;
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            VideoInfo2 data = RecommendedVideo1ChildView.m8070b(RecommendedVideo1ChildView.this);
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            aVar.m8349a(context, data);
        }
    }

    /* renamed from: c */
    private final void m8069c() {
        RecyclerSupportAdapter adapter = this.adapter;
        Intrinsics.checkExpressionValueIsNotNull(adapter, "adapter");
        Object obj = adapter.getData().get(0);
        Intrinsics.checkExpressionValueIsNotNull(obj, "adapter.data[0]");
        int id = ((VideoInfo2) obj).getId();
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        if (id == ((VideoInfo2) data).getId()) {
            XPreviewVideoPlayer xPreviewVideoPlayer = this.f27670a;
            if (xPreviewVideoPlayer != null) {
                xPreviewVideoPlayer.setPlayTag("RecommendedVideoTAG");
            }
            XPreviewVideoPlayer xPreviewVideoPlayer2 = this.f27670a;
            if (xPreviewVideoPlayer2 != null) {
                T data2 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data2, "data");
                xPreviewVideoPlayer2.setPlayPosition(((VideoInfo2) data2).getId());
            }
            XPreviewVideoPlayer xPreviewVideoPlayer3 = this.f27670a;
            if (xPreviewVideoPlayer3 != null) {
                T data3 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data3, "data");
                xPreviewVideoPlayer3.mo5114a(((VideoInfo2) data3).getSmu(), false, "");
            }
            XPreviewVideoPlayer xPreviewVideoPlayer4 = this.f27670a;
            if (xPreviewVideoPlayer4 != null) {
                xPreviewVideoPlayer4.mo4441A();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public final void m8067d() {
        Context context = this.context;
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        String cover = ((VideoInfo2) data).getCover();
        XPreviewVideoPlayer xPreviewVideoPlayer = this.f27670a;
        ImageLoaderUtils.m9148c(context, cover, xPreviewVideoPlayer != null ? xPreviewVideoPlayer.getThumbImage() : null);
        ImageView imageView = this.f27671b;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        Context context = this.context;
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        VideoInfo2.UserBean user = ((VideoInfo2) data).getUser();
        Intrinsics.checkExpressionValueIsNotNull(user, "data.user");
        ImageLoaderUtils.m9144e(context, user.getAvatar(), (ImageView) m8075a(C4800R.C4802id.ivAvatar));
        TextView tvUserName = (TextView) m8075a(C4800R.C4802id.tvUserName);
        Intrinsics.checkExpressionValueIsNotNull(tvUserName, "tvUserName");
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        tvUserName.setText(((VideoInfo2) data2).getTitle());
        TextView tvLikeNum = (TextView) m8075a(C4800R.C4802id.tvLikeNum);
        Intrinsics.checkExpressionValueIsNotNull(tvLikeNum, "tvLikeNum");
        T data3 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data3, "data");
        tvLikeNum.setText(String.valueOf(((VideoInfo2) data3).getLike()));
        TextView tvVideoTime = (TextView) m8075a(C4800R.C4802id.tvVideoTime);
        Intrinsics.checkExpressionValueIsNotNull(tvVideoTime, "tvVideoTime");
        T data4 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data4, "data");
        tvVideoTime.setText(CommonUtil.m5598a(((VideoInfo2) data4).getDuration()));
        Context context2 = this.context;
        T data5 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data5, "data");
        ImageLoaderUtils.m9148c(context2, ((VideoInfo2) data5).getCover(), this.f27671b);
        m8069c();
    }
}
