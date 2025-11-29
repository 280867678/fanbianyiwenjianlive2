package com.niming.weipa.ui.focus_on.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.niming.baseadapter.m;
import com.niming.framework.base.BaseAdapterView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.R;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.ui.profile.profile_home.PersonalHomePageActivity;
import com.niming.weipa.utils.NumericFormatUtils;
import com.niming.weipa.widget.DiamondLabelView;
import com.niming.weipa.widget.XPreviewVideoPlayer;
import com.shuyu.gsyvideoplayer.d;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: IndexTypePreviewVideoChildView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0014J\b\u0010\b\u001a\u00020\tH\u0002J\b\u0010\n\u001a\u00020\tH\u0014J\b\u0010\u000b\u001a\u00020\tH\u0002J\b\u0010\f\u001a\u00020\tH\u0014J\b\u0010\r\u001a\u00020\tH\u0002J\b\u0010\u000e\u001a\u00020\tH\u0014¨\u0006\u000f"}, d2 = {"Lcom/niming/weipa/ui/focus_on/widget/IndexTypePreviewVideoChildView;", "Lcom/niming/framework/base/BaseAdapterView;", "Lcom/niming/weipa/model/VideoInfo2;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getViewRes", "", "initVideo", "", "initView", "loadThumbImageView", "onDetachedFromWindow", "playVideo", "update", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class IndexTypePreviewVideoChildView extends BaseAdapterView<VideoInfo2> {
    private HashMap o0;

    /* compiled from: IndexTypePreviewVideoChildView.kt */
    /* loaded from: classes2.dex */
    public static final class a extends com.shuyu.gsyvideoplayer.g.b {
        a() {
        }

        @Override // com.shuyu.gsyvideoplayer.g.b, com.shuyu.gsyvideoplayer.g.h
        public void f(@Nullable String str, @NotNull Object... objects) {
            Intrinsics.checkParameterIsNotNull(objects, "objects");
            super.l(str, Arrays.copyOf(objects, objects.length));
            IndexTypePreviewVideoChildView.this.c();
        }

        @Override // com.shuyu.gsyvideoplayer.g.b, com.shuyu.gsyvideoplayer.g.h
        public void l(@Nullable String str, @NotNull Object... objects) {
            Intrinsics.checkParameterIsNotNull(objects, "objects");
            super.l(str, Arrays.copyOf(objects, objects.length));
            d z = d.z();
            Intrinsics.checkExpressionValueIsNotNull(z, "GSYVideoManager.instance()");
            z.a(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexTypePreviewVideoChildView.kt */
    /* loaded from: classes2.dex */
    public static final class b implements XPreviewVideoPlayer.a {
        b() {
        }

        @Override // com.niming.weipa.widget.XPreviewVideoPlayer.a
        public final void onClick(View view) {
            VideoDetailActivity.a aVar = VideoDetailActivity.C0;
            Context context = ((BaseView) IndexTypePreviewVideoChildView.this).context;
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            VideoInfo2 data = IndexTypePreviewVideoChildView.b(IndexTypePreviewVideoChildView.this);
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            VideoDetailActivity.a.a(aVar, context, data, 0, 4, null);
        }
    }

    /* compiled from: IndexTypePreviewVideoChildView.kt */
    /* loaded from: classes2.dex */
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PersonalHomePageActivity.a aVar = PersonalHomePageActivity.s0;
            Context context = ((BaseView) IndexTypePreviewVideoChildView.this).context;
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            aVar.a(context, IndexTypePreviewVideoChildView.b(IndexTypePreviewVideoChildView.this));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IndexTypePreviewVideoChildView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    public static final /* synthetic */ VideoInfo2 b(IndexTypePreviewVideoChildView indexTypePreviewVideoChildView) {
        return (VideoInfo2) indexTypePreviewVideoChildView.data;
    }

    private final void d() {
        m adapter = this.adapter;
        Intrinsics.checkExpressionValueIsNotNull(adapter, "adapter");
        Object obj = adapter.getData().get(0);
        Intrinsics.checkExpressionValueIsNotNull(obj, "adapter.data[0]");
        int id = ((VideoInfo2) obj).getId();
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        if (id == ((VideoInfo2) data).getId()) {
            XPreviewVideoPlayer xPreviewVideoPlayer = (XPreviewVideoPlayer) a(R.id.previewVideoPlayer);
            if (xPreviewVideoPlayer != null) {
                xPreviewVideoPlayer.setPlayTag("RecommendedVideoTAG");
            }
            XPreviewVideoPlayer xPreviewVideoPlayer2 = (XPreviewVideoPlayer) a(R.id.previewVideoPlayer);
            if (xPreviewVideoPlayer2 != null) {
                T data2 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data2, "data");
                xPreviewVideoPlayer2.setPlayPosition(((VideoInfo2) data2).getId());
            }
            XPreviewVideoPlayer xPreviewVideoPlayer3 = (XPreviewVideoPlayer) a(R.id.previewVideoPlayer);
            if (xPreviewVideoPlayer3 != null) {
                T data3 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data3, "data");
                xPreviewVideoPlayer3.a(((VideoInfo2) data3).getSmu(), false, "");
            }
            XPreviewVideoPlayer xPreviewVideoPlayer4 = (XPreviewVideoPlayer) a(R.id.previewVideoPlayer);
            if (xPreviewVideoPlayer4 != null) {
                xPreviewVideoPlayer4.L();
            }
        }
    }

    public View a(int i) {
        if (this.o0 == null) {
            this.o0 = new HashMap();
        }
        View view = (View) this.o0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.o0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void a() {
        HashMap hashMap = this.o0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.layout_recommended_item_view;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        ((ImageView) a(R.id.ivAvatar)).setOnClickListener(new c());
        b();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        XPreviewVideoPlayer xPreviewVideoPlayer = (XPreviewVideoPlayer) a(R.id.previewVideoPlayer);
        if (xPreviewVideoPlayer != null) {
            xPreviewVideoPlayer.I();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        Context context = this.context;
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        VideoInfo2.UserBean user = ((VideoInfo2) data).getUser();
        Intrinsics.checkExpressionValueIsNotNull(user, "data.user");
        com.niming.weipa.c.a.a(context, user.getAvatar(), (ImageView) a(R.id.ivAvatar));
        TextView tvUserName = (TextView) a(R.id.tvUserName);
        Intrinsics.checkExpressionValueIsNotNull(tvUserName, "tvUserName");
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        tvUserName.setText(((VideoInfo2) data2).getTitle());
        TextView tv_like_num = (TextView) a(R.id.tv_like_num);
        Intrinsics.checkExpressionValueIsNotNull(tv_like_num, "tv_like_num");
        T data3 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data3, "data");
        tv_like_num.setText(NumericFormatUtils.a(String.valueOf(((VideoInfo2) data3).getHot())));
        TextView tv_play_num = (TextView) a(R.id.tv_play_num);
        Intrinsics.checkExpressionValueIsNotNull(tv_play_num, "tv_play_num");
        T data4 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data4, "data");
        tv_play_num.setText(NumericFormatUtils.a(String.valueOf(((VideoInfo2) data4).getPlay())));
        TextView tvVideoTime = (TextView) a(R.id.tvVideoTime);
        Intrinsics.checkExpressionValueIsNotNull(tvVideoTime, "tvVideoTime");
        T data5 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data5, "data");
        tvVideoTime.setText(com.shuyu.gsyvideoplayer.k.b.a(((VideoInfo2) data5).getDuration()));
        Context context2 = this.context;
        T data6 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data6, "data");
        com.niming.weipa.c.a.b(context2, ((VideoInfo2) data6).getCover(), (ImageView) a(R.id.ivVideoCover));
        d();
        DiamondLabelView diamondLabelView = (DiamondLabelView) a(R.id.llDiamondContainer);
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
            diamondLabelView.a(coins, z);
        }
        TextView tvNickname = (TextView) a(R.id.tvNickname);
        Intrinsics.checkExpressionValueIsNotNull(tvNickname, "tvNickname");
        T data9 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data9, "data");
        VideoInfo2.UserBean user2 = ((VideoInfo2) data9).getUser();
        Intrinsics.checkExpressionValueIsNotNull(user2, "data.user");
        tvNickname.setText(user2.getNick());
    }

    private final void b() {
        ImageView fullscreenButton;
        ImageView backButton;
        XPreviewVideoPlayer xPreviewVideoPlayer = (XPreviewVideoPlayer) a(R.id.previewVideoPlayer);
        if (!(xPreviewVideoPlayer == null || (backButton = xPreviewVideoPlayer.getBackButton()) == null)) {
            backButton.setVisibility(8);
        }
        XPreviewVideoPlayer xPreviewVideoPlayer2 = (XPreviewVideoPlayer) a(R.id.previewVideoPlayer);
        if (!(xPreviewVideoPlayer2 == null || (fullscreenButton = xPreviewVideoPlayer2.getFullscreenButton()) == null)) {
            fullscreenButton.setVisibility(8);
        }
        XPreviewVideoPlayer xPreviewVideoPlayer3 = (XPreviewVideoPlayer) a(R.id.previewVideoPlayer);
        if (xPreviewVideoPlayer3 != null) {
            xPreviewVideoPlayer3.setReleaseWhenLossAudio(true);
        }
        XPreviewVideoPlayer xPreviewVideoPlayer4 = (XPreviewVideoPlayer) a(R.id.previewVideoPlayer);
        if (xPreviewVideoPlayer4 != null) {
            xPreviewVideoPlayer4.setIsTouchWiget(false);
        }
        XPreviewVideoPlayer xPreviewVideoPlayer5 = (XPreviewVideoPlayer) a(R.id.previewVideoPlayer);
        if (xPreviewVideoPlayer5 != null) {
            xPreviewVideoPlayer5.setNeedShowWifiTip(false);
        }
        XPreviewVideoPlayer xPreviewVideoPlayer6 = (XPreviewVideoPlayer) a(R.id.previewVideoPlayer);
        if (xPreviewVideoPlayer6 != null) {
            xPreviewVideoPlayer6.setKeepScreenOn(true);
        }
        XPreviewVideoPlayer xPreviewVideoPlayer7 = (XPreviewVideoPlayer) a(R.id.previewVideoPlayer);
        if (xPreviewVideoPlayer7 != null) {
            xPreviewVideoPlayer7.setLooping(true);
        }
        XPreviewVideoPlayer xPreviewVideoPlayer8 = (XPreviewVideoPlayer) a(R.id.previewVideoPlayer);
        if (xPreviewVideoPlayer8 != null) {
            xPreviewVideoPlayer8.setFitsSystemWindows(true);
        }
        XPreviewVideoPlayer xPreviewVideoPlayer9 = (XPreviewVideoPlayer) a(R.id.previewVideoPlayer);
        if (xPreviewVideoPlayer9 != null) {
            xPreviewVideoPlayer9.setVideoAllCallBack(new a());
        }
        XPreviewVideoPlayer xPreviewVideoPlayer10 = (XPreviewVideoPlayer) a(R.id.previewVideoPlayer);
        if (xPreviewVideoPlayer10 != null) {
            xPreviewVideoPlayer10.setOnVideoClickListener(new b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        Context context = this.context;
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        String cover = ((VideoInfo2) data).getCover();
        XPreviewVideoPlayer xPreviewVideoPlayer = (XPreviewVideoPlayer) a(R.id.previewVideoPlayer);
        com.niming.weipa.c.a.b(context, cover, xPreviewVideoPlayer != null ? xPreviewVideoPlayer.getThumbImage() : null);
        ImageView imageView = (ImageView) a(R.id.ivVideoCover);
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }
}
