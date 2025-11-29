package com.niming.weipa.ui.search.view;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.profile.profile_home.PersonalHomePageActivity;
import com.niming.weipa.utils.NumericFormatUtils;
import com.niming.weipa.widget.DiamondLabelView;
import com.shuyu.gsyvideoplayer.k.b;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CommonLongVideoItemView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u000f\u001a\u00020\u0010H\u0014J\b\u0010\u0011\u001a\u00020\u0012H\u0014J\b\u0010\u0013\u001a\u00020\u0012H\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/niming/weipa/ui/search/view/CommonLongVideoItemView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/VideoInfo2;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "ivAvatar", "Landroid/widget/ImageView;", "getIvAvatar", "()Landroid/widget/ImageView;", "setIvAvatar", "(Landroid/widget/ImageView;)V", "ivCover", "getIvCover", "setIvCover", "getViewRes", "", "initView", "", "update", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class CommonLongVideoItemView extends BaseView<VideoInfo2> {
    @Nullable
    private ImageView o0;
    @Nullable
    private ImageView p0;
    private HashMap q0;

    /* compiled from: CommonLongVideoItemView.kt */
    /* loaded from: classes2.dex */
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PersonalHomePageActivity.a aVar = PersonalHomePageActivity.s0;
            Context context = ((BaseView) CommonLongVideoItemView.this).context;
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            aVar.a(context, CommonLongVideoItemView.b(CommonLongVideoItemView.this));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonLongVideoItemView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    public static final /* synthetic */ VideoInfo2 b(CommonLongVideoItemView commonLongVideoItemView) {
        return (VideoInfo2) commonLongVideoItemView.data;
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

    @Nullable
    public final ImageView getIvAvatar() {
        return this.p0;
    }

    @Nullable
    public final ImageView getIvCover() {
        return this.o0;
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.layout_search_long_video;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.p0 = (ImageView) findViewById(R.id.ivAvatar);
        this.o0 = (ImageView) findViewById(R.id.ivCover);
        ImageView imageView = this.p0;
        if (imageView != null) {
            imageView.setOnClickListener(new a());
        }
    }

    public final void setIvAvatar(@Nullable ImageView imageView) {
        this.p0 = imageView;
    }

    public final void setIvCover(@Nullable ImageView imageView) {
        this.o0 = imageView;
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        Context context = this.context;
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        com.niming.weipa.c.a.e(context, ((VideoInfo2) data).getCover(), this.o0);
        Context context2 = this.context;
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        VideoInfo2.UserBean user = ((VideoInfo2) data2).getUser();
        Intrinsics.checkExpressionValueIsNotNull(user, "data.user");
        com.niming.weipa.c.a.a(context2, user.getAvatar(), this.p0);
        TextView tvVideoTitle = (TextView) a(com.niming.weipa.R.id.tvVideoTitle);
        Intrinsics.checkExpressionValueIsNotNull(tvVideoTitle, "tvVideoTitle");
        T data3 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data3, "data");
        tvVideoTitle.setText(((VideoInfo2) data3).getTitle());
        TextView tvUserName = (TextView) a(com.niming.weipa.R.id.tvUserName);
        Intrinsics.checkExpressionValueIsNotNull(tvUserName, "tvUserName");
        T data4 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data4, "data");
        VideoInfo2.UserBean user2 = ((VideoInfo2) data4).getUser();
        Intrinsics.checkExpressionValueIsNotNull(user2, "data.user");
        tvUserName.setText(user2.getNick());
        TextView tvLikeNum = (TextView) a(com.niming.weipa.R.id.tvLikeNum);
        Intrinsics.checkExpressionValueIsNotNull(tvLikeNum, "tvLikeNum");
        T data5 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data5, "data");
        tvLikeNum.setText(NumericFormatUtils.a(String.valueOf(((VideoInfo2) data5).getLike())));
        TextView tvVideoTime = (TextView) a(com.niming.weipa.R.id.tvVideoTime);
        Intrinsics.checkExpressionValueIsNotNull(tvVideoTime, "tvVideoTime");
        T data6 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data6, "data");
        tvVideoTime.setText(b.a(((VideoInfo2) data6).getDuration()));
        DiamondLabelView diamondLabelView = (DiamondLabelView) a(com.niming.weipa.R.id.llDiamondContainer);
        T data7 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data7, "data");
        int coins = ((VideoInfo2) data7).getCoins();
        T data8 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data8, "data");
        int is_free = ((VideoInfo2) data8).getIs_free();
        boolean z = true;
        if (is_free != 1) {
            z = false;
        }
        diamondLabelView.a(coins, z);
    }
}
