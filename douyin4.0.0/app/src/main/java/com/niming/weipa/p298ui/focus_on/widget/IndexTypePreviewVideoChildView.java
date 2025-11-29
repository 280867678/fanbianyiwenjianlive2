package com.niming.weipa.p298ui.focus_on.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.niming.baseadapter.RecyclerSupportAdapter;
import com.niming.framework.base.BaseAdapterView;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p298ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.p298ui.profile.profile_home.PersonalHomePageActivity;
import com.niming.weipa.utils.NumericFormatUtils;
import com.niming.weipa.widget.DiamondLabelView;
import com.niming.weipa.widget.XPreviewVideoPlayer;
import com.shuyu.gsyvideoplayer.GSYVideoManager;
import com.shuyu.gsyvideoplayer.p322c.GSYSampleCallBack;
import com.shuyu.gsyvideoplayer.p325f.CommonUtil;
import com.wechat.gogogo_0423.R;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: IndexTypePreviewVideoChildView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0014J\b\u0010\b\u001a\u00020\tH\u0002J\b\u0010\n\u001a\u00020\tH\u0014J\b\u0010\u000b\u001a\u00020\tH\u0002J\b\u0010\f\u001a\u00020\tH\u0014J\b\u0010\r\u001a\u00020\tH\u0002J\b\u0010\u000e\u001a\u00020\tH\u0014¨\u0006\u000f"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/widget/IndexTypePreviewVideoChildView;", "Lcom/niming/framework/base/BaseAdapterView;", "Lcom/niming/weipa/model/VideoInfo2;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getViewRes", "", "initVideo", "", "initView", "loadThumbImageView", "onDetachedFromWindow", "playVideo", "update", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.IndexTypePreviewVideoChildView */
/* loaded from: classes2.dex */
public final class IndexTypePreviewVideoChildView extends BaseAdapterView<VideoInfo2> {

    /* renamed from: a */
    private HashMap f30340a;

    /* renamed from: a */
    public View m9648a(int i) {
        if (this.f30340a == null) {
            this.f30340a = new HashMap();
        }
        View view = (View) this.f30340a.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f30340a.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m9649a() {
        HashMap hashMap = this.f30340a;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.layout_recommended_item_view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IndexTypePreviewVideoChildView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* renamed from: b */
    public static final /* synthetic */ VideoInfo2 m9643b(IndexTypePreviewVideoChildView indexTypePreviewVideoChildView) {
        return (VideoInfo2) indexTypePreviewVideoChildView.data;
    }

    /* compiled from: IndexTypePreviewVideoChildView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.IndexTypePreviewVideoChildView$c */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC5685c implements View.OnClickListener {
        View$OnClickListenerC5685c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PersonalHomePageActivity.C6097a aVar = PersonalHomePageActivity.f31430a;
            Context context = IndexTypePreviewVideoChildView.this.context;
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            aVar.m8153a(context, IndexTypePreviewVideoChildView.m9643b(IndexTypePreviewVideoChildView.this));
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        ((ImageView) m9648a(C5205R.C5207id.ivAvatar)).setOnClickListener(new View$OnClickListenerC5685c());
        m9644b();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        XPreviewVideoPlayer xPreviewVideoPlayer = (XPreviewVideoPlayer) m9648a(C5205R.C5207id.previewVideoPlayer);
        if (xPreviewVideoPlayer != null) {
            xPreviewVideoPlayer.mo5033a();
        }
    }

    /* renamed from: b */
    private final void m9644b() {
        ImageView fullscreenButton;
        ImageView backButton;
        XPreviewVideoPlayer xPreviewVideoPlayer = (XPreviewVideoPlayer) m9648a(C5205R.C5207id.previewVideoPlayer);
        if (!(xPreviewVideoPlayer == null || (backButton = xPreviewVideoPlayer.getBackButton()) == null)) {
            backButton.setVisibility(8);
        }
        XPreviewVideoPlayer xPreviewVideoPlayer2 = (XPreviewVideoPlayer) m9648a(C5205R.C5207id.previewVideoPlayer);
        if (!(xPreviewVideoPlayer2 == null || (fullscreenButton = xPreviewVideoPlayer2.getFullscreenButton()) == null)) {
            fullscreenButton.setVisibility(8);
        }
        XPreviewVideoPlayer xPreviewVideoPlayer3 = (XPreviewVideoPlayer) m9648a(C5205R.C5207id.previewVideoPlayer);
        if (xPreviewVideoPlayer3 != null) {
            xPreviewVideoPlayer3.setReleaseWhenLossAudio(true);
        }
        XPreviewVideoPlayer xPreviewVideoPlayer4 = (XPreviewVideoPlayer) m9648a(C5205R.C5207id.previewVideoPlayer);
        if (xPreviewVideoPlayer4 != null) {
            xPreviewVideoPlayer4.setIsTouchWiget(false);
        }
        XPreviewVideoPlayer xPreviewVideoPlayer5 = (XPreviewVideoPlayer) m9648a(C5205R.C5207id.previewVideoPlayer);
        if (xPreviewVideoPlayer5 != null) {
            xPreviewVideoPlayer5.setNeedShowWifiTip(false);
        }
        XPreviewVideoPlayer xPreviewVideoPlayer6 = (XPreviewVideoPlayer) m9648a(C5205R.C5207id.previewVideoPlayer);
        if (xPreviewVideoPlayer6 != null) {
            xPreviewVideoPlayer6.setKeepScreenOn(true);
        }
        XPreviewVideoPlayer xPreviewVideoPlayer7 = (XPreviewVideoPlayer) m9648a(C5205R.C5207id.previewVideoPlayer);
        if (xPreviewVideoPlayer7 != null) {
            xPreviewVideoPlayer7.setLooping(true);
        }
        XPreviewVideoPlayer xPreviewVideoPlayer8 = (XPreviewVideoPlayer) m9648a(C5205R.C5207id.previewVideoPlayer);
        if (xPreviewVideoPlayer8 != null) {
            xPreviewVideoPlayer8.setFitsSystemWindows(true);
        }
        XPreviewVideoPlayer xPreviewVideoPlayer9 = (XPreviewVideoPlayer) m9648a(C5205R.C5207id.previewVideoPlayer);
        if (xPreviewVideoPlayer9 != null) {
            xPreviewVideoPlayer9.setVideoAllCallBack(new C5683a());
        }
        XPreviewVideoPlayer xPreviewVideoPlayer10 = (XPreviewVideoPlayer) m9648a(C5205R.C5207id.previewVideoPlayer);
        if (xPreviewVideoPlayer10 != null) {
            xPreviewVideoPlayer10.setOnVideoClickListener(new C5684b());
        }
    }

    /* compiled from: IndexTypePreviewVideoChildView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J/\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0016\u0010\u0006\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\b0\u0007\"\u0004\u0018\u00010\bH\u0016¢\u0006\u0002\u0010\tJ/\u0010\n\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0016\u0010\u0006\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\b0\u0007\"\u0004\u0018\u00010\bH\u0016¢\u0006\u0002\u0010\t¨\u0006\u000b"}, m3940d2 = {"com/niming/weipa/ui/focus_on/widget/IndexTypePreviewVideoChildView$initVideo$1", "Lcom/shuyu/gsyvideoplayer/listener/GSYSampleCallBack;", "onPrepared", "", "url", "", "objects", "", "", "(Ljava/lang/String;[Ljava/lang/Object;)V", "onStartPrepared", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.IndexTypePreviewVideoChildView$a */
    /* loaded from: classes2.dex */
    public static final class C5683a extends GSYSampleCallBack {
        C5683a() {
        }

        @Override // com.shuyu.gsyvideoplayer.p322c.GSYSampleCallBack, com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
        /* renamed from: a */
        public void mo5609a(@Nullable String str, @NotNull Object... objects) {
            Intrinsics.checkParameterIsNotNull(objects, "objects");
            super.mo5609a(str, Arrays.copyOf(objects, objects.length));
            GSYVideoManager a = GSYVideoManager.m5587a();
            Intrinsics.checkExpressionValueIsNotNull(a, "GSYVideoManager.instance()");
            a.m5620b(true);
        }

        @Override // com.shuyu.gsyvideoplayer.p322c.GSYSampleCallBack, com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
        /* renamed from: f */
        public void mo5604f(@Nullable String str, @NotNull Object... objects) {
            Intrinsics.checkParameterIsNotNull(objects, "objects");
            super.mo5609a(str, Arrays.copyOf(objects, objects.length));
            IndexTypePreviewVideoChildView.this.m9640d();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexTypePreviewVideoChildView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.IndexTypePreviewVideoChildView$b */
    /* loaded from: classes2.dex */
    public static final class C5684b implements XPreviewVideoPlayer.AbstractC6619a {
        C5684b() {
        }

        @Override // com.niming.weipa.widget.XPreviewVideoPlayer.AbstractC6619a
        /* renamed from: a */
        public final void mo6149a(View view) {
            VideoDetailActivity.C5539a aVar = VideoDetailActivity.f29995c;
            Context context = IndexTypePreviewVideoChildView.this.context;
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            VideoInfo2 data = IndexTypePreviewVideoChildView.m9643b(IndexTypePreviewVideoChildView.this);
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            VideoDetailActivity.C5539a.m10228a(aVar, context, data, 0, 4, null);
        }
    }

    /* renamed from: c */
    private final void m9642c() {
        RecyclerSupportAdapter adapter = this.adapter;
        Intrinsics.checkExpressionValueIsNotNull(adapter, "adapter");
        Object obj = adapter.getData().get(0);
        Intrinsics.checkExpressionValueIsNotNull(obj, "adapter.data[0]");
        int id = ((VideoInfo2) obj).getId();
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        if (id == ((VideoInfo2) data).getId()) {
            XPreviewVideoPlayer xPreviewVideoPlayer = (XPreviewVideoPlayer) m9648a(C5205R.C5207id.previewVideoPlayer);
            if (xPreviewVideoPlayer != null) {
                xPreviewVideoPlayer.setPlayTag("RecommendedVideoTAG");
            }
            XPreviewVideoPlayer xPreviewVideoPlayer2 = (XPreviewVideoPlayer) m9648a(C5205R.C5207id.previewVideoPlayer);
            if (xPreviewVideoPlayer2 != null) {
                T data2 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data2, "data");
                xPreviewVideoPlayer2.setPlayPosition(((VideoInfo2) data2).getId());
            }
            XPreviewVideoPlayer xPreviewVideoPlayer3 = (XPreviewVideoPlayer) m9648a(C5205R.C5207id.previewVideoPlayer);
            if (xPreviewVideoPlayer3 != null) {
                T data3 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data3, "data");
                xPreviewVideoPlayer3.mo5029a(((VideoInfo2) data3).getSmu(), false, "");
            }
            XPreviewVideoPlayer xPreviewVideoPlayer4 = (XPreviewVideoPlayer) m9648a(C5205R.C5207id.previewVideoPlayer);
            if (xPreviewVideoPlayer4 != null) {
                xPreviewVideoPlayer4.mo4357U_();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public final void m9640d() {
        Context context = this.context;
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        String cover = ((VideoInfo2) data).getCover();
        XPreviewVideoPlayer xPreviewVideoPlayer = (XPreviewVideoPlayer) m9648a(C5205R.C5207id.previewVideoPlayer);
        ImageLoaderUtils.m11504c(context, cover, xPreviewVideoPlayer != null ? xPreviewVideoPlayer.getThumbImage() : null);
        ImageView imageView = (ImageView) m9648a(C5205R.C5207id.ivVideoCover);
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
        ImageLoaderUtils.m11498f(context, user.getAvatar(), (ImageView) m9648a(C5205R.C5207id.ivAvatar));
        TextView tvUserName = (TextView) m9648a(C5205R.C5207id.tvUserName);
        Intrinsics.checkExpressionValueIsNotNull(tvUserName, "tvUserName");
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        tvUserName.setText(((VideoInfo2) data2).getTitle());
        TextView tv_like_num = (TextView) m9648a(C5205R.C5207id.tv_like_num);
        Intrinsics.checkExpressionValueIsNotNull(tv_like_num, "tv_like_num");
        T data3 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data3, "data");
        tv_like_num.setText(NumericFormatUtils.m6673a(String.valueOf(((VideoInfo2) data3).getHot())));
        TextView tv_play_num = (TextView) m9648a(C5205R.C5207id.tv_play_num);
        Intrinsics.checkExpressionValueIsNotNull(tv_play_num, "tv_play_num");
        T data4 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data4, "data");
        tv_play_num.setText(NumericFormatUtils.m6673a(String.valueOf(((VideoInfo2) data4).getPlay())));
        TextView tvVideoTime = (TextView) m9648a(C5205R.C5207id.tvVideoTime);
        Intrinsics.checkExpressionValueIsNotNull(tvVideoTime, "tvVideoTime");
        T data5 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data5, "data");
        tvVideoTime.setText(CommonUtil.m5519a(((VideoInfo2) data5).getDuration()));
        Context context2 = this.context;
        T data6 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data6, "data");
        ImageLoaderUtils.m11504c(context2, ((VideoInfo2) data6).getCover(), (ImageView) m9648a(C5205R.C5207id.ivVideoCover));
        m9642c();
        DiamondLabelView diamondLabelView = (DiamondLabelView) m9648a(C5205R.C5207id.llDiamondContainer);
        if (diamondLabelView != null) {
            T data7 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data7, "data");
            int coins = ((VideoInfo2) data7).getCoins();
            T data8 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data8, "data");
            boolean z = true;
            if (((VideoInfo2) data8).getIs_free() != 1) {
                z = false;
            }
            diamondLabelView.m6321a(coins, z);
        }
        TextView tvNickname = (TextView) m9648a(C5205R.C5207id.tvNickname);
        Intrinsics.checkExpressionValueIsNotNull(tvNickname, "tvNickname");
        T data9 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data9, "data");
        VideoInfo2.UserBean user2 = ((VideoInfo2) data9).getUser();
        Intrinsics.checkExpressionValueIsNotNull(user2, "data.user");
        tvNickname.setText(user2.getNick());
    }
}
