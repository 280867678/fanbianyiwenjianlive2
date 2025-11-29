package com.niming.weipa.p298ui.search.view;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p298ui.profile.profile_home.PersonalHomePageActivity;
import com.niming.weipa.utils.NumericFormatUtils;
import com.niming.weipa.widget.DiamondLabelView;
import com.shuyu.gsyvideoplayer.p325f.CommonUtil;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CommonLongVideoItemView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u000f\u001a\u00020\u0010H\u0014J\b\u0010\u0011\u001a\u00020\u0012H\u0014J\b\u0010\u0013\u001a\u00020\u0012H\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000b¨\u0006\u0014"}, m3940d2 = {"Lcom/niming/weipa/ui/search/view/CommonLongVideoItemView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/VideoInfo2;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "ivAvatar", "Landroid/widget/ImageView;", "getIvAvatar", "()Landroid/widget/ImageView;", "setIvAvatar", "(Landroid/widget/ImageView;)V", "ivCover", "getIvCover", "setIvCover", "getViewRes", "", "initView", "", "update", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.search.view.CommonLongVideoItemView */
/* loaded from: classes2.dex */
public final class CommonLongVideoItemView extends BaseView<VideoInfo2> {
    @Nullable

    /* renamed from: a */
    private ImageView f32033a;
    @Nullable

    /* renamed from: b */
    private ImageView f32034b;

    /* renamed from: c */
    private HashMap f32035c;

    /* renamed from: a */
    public View m7222a(int i) {
        if (this.f32035c == null) {
            this.f32035c = new HashMap();
        }
        View view = (View) this.f32035c.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f32035c.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m7223a() {
        HashMap hashMap = this.f32035c;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.layout_search_long_video;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonLongVideoItemView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* renamed from: b */
    public static final /* synthetic */ VideoInfo2 m7218b(CommonLongVideoItemView commonLongVideoItemView) {
        return (VideoInfo2) commonLongVideoItemView.data;
    }

    @Nullable
    public final ImageView getIvCover() {
        return this.f32033a;
    }

    public final void setIvCover(@Nullable ImageView imageView) {
        this.f32033a = imageView;
    }

    @Nullable
    public final ImageView getIvAvatar() {
        return this.f32034b;
    }

    public final void setIvAvatar(@Nullable ImageView imageView) {
        this.f32034b = imageView;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f32034b = (ImageView) findViewById(R.id.ivAvatar);
        this.f32033a = (ImageView) findViewById(R.id.ivCover);
        ImageView imageView = this.f32034b;
        if (imageView != null) {
            imageView.setOnClickListener(new View$OnClickListenerC6344a());
        }
    }

    /* compiled from: CommonLongVideoItemView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.view.CommonLongVideoItemView$a */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC6344a implements View.OnClickListener {
        View$OnClickListenerC6344a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PersonalHomePageActivity.C6097a aVar = PersonalHomePageActivity.f31430a;
            Context context = CommonLongVideoItemView.this.context;
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            aVar.m8153a(context, CommonLongVideoItemView.m7218b(CommonLongVideoItemView.this));
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        Context context = this.context;
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        ImageLoaderUtils.m11497g(context, ((VideoInfo2) data).getCover(), this.f32033a);
        Context context2 = this.context;
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        VideoInfo2.UserBean user = ((VideoInfo2) data2).getUser();
        Intrinsics.checkExpressionValueIsNotNull(user, "data.user");
        ImageLoaderUtils.m11498f(context2, user.getAvatar(), this.f32034b);
        TextView tvVideoTitle = (TextView) m7222a(C5205R.C5207id.tvVideoTitle);
        Intrinsics.checkExpressionValueIsNotNull(tvVideoTitle, "tvVideoTitle");
        T data3 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data3, "data");
        tvVideoTitle.setText(((VideoInfo2) data3).getTitle());
        TextView tvUserName = (TextView) m7222a(C5205R.C5207id.tvUserName);
        Intrinsics.checkExpressionValueIsNotNull(tvUserName, "tvUserName");
        T data4 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data4, "data");
        VideoInfo2.UserBean user2 = ((VideoInfo2) data4).getUser();
        Intrinsics.checkExpressionValueIsNotNull(user2, "data.user");
        tvUserName.setText(user2.getNick());
        TextView tvLikeNum = (TextView) m7222a(C5205R.C5207id.tvLikeNum);
        Intrinsics.checkExpressionValueIsNotNull(tvLikeNum, "tvLikeNum");
        T data5 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data5, "data");
        tvLikeNum.setText(NumericFormatUtils.m6673a(String.valueOf(((VideoInfo2) data5).getLike())));
        TextView tvVideoTime = (TextView) m7222a(C5205R.C5207id.tvVideoTime);
        Intrinsics.checkExpressionValueIsNotNull(tvVideoTime, "tvVideoTime");
        T data6 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data6, "data");
        tvVideoTime.setText(CommonUtil.m5519a(((VideoInfo2) data6).getDuration()));
        DiamondLabelView diamondLabelView = (DiamondLabelView) m7222a(C5205R.C5207id.llDiamondContainer);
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
}
