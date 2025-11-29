package com.niming.weipa.ui.profile.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.niming.framework.base.BaseAdapterView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.profile.profile_home.PersonalHomePageActivity;
import com.niming.weipa.utils.NumericFormatUtils;
import com.niming.weipa.utils.j;
import com.niming.weipa.utils.q;
import com.niming.weipa.widget.DiamondLabelView;
import com.shuyu.gsyvideoplayer.k.b;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LongVideoItemView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\t\u001a\u00020\nH\u0014J\b\u0010\u000b\u001a\u00020\fH\u0014J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\fH\u0014R\u0014\u0010\u0006\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/niming/weipa/ui/profile/widget/LongVideoItemView;", "Lcom/niming/framework/base/BaseAdapterView;", "Lcom/niming/weipa/model/VideoInfo2;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "isMyself", "", "()Z", "getViewRes", "", "initView", "", "onClick", "v", "Landroid/view/View;", "update", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class LongVideoItemView extends BaseAdapterView<VideoInfo2> {
    private HashMap o0;

    /* compiled from: LongVideoItemView.kt */
    /* loaded from: classes2.dex */
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            q.b().c("点击 长视频头像 进入个人界面");
            PersonalHomePageActivity.a aVar = PersonalHomePageActivity.s0;
            Context context = ((BaseView) LongVideoItemView.this).context;
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            aVar.a(context, LongVideoItemView.b(LongVideoItemView.this));
        }
    }

    public LongVideoItemView(@Nullable Context context) {
        super(context);
    }

    public static final /* synthetic */ VideoInfo2 b(LongVideoItemView longVideoItemView) {
        return (VideoInfo2) longVideoItemView.data;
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
        return R.layout.view_item_long_video;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        ((ImageView) a(com.niming.weipa.R.id.ivAvatar)).setOnClickListener(new a());
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        int i;
        int i2;
        VideoInfo2.UserBean user;
        Context context = this.context;
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        Context applicationContext = context.getApplicationContext();
        VideoInfo2 videoInfo2 = (VideoInfo2) this.data;
        String str = null;
        com.niming.weipa.c.a.e(applicationContext, videoInfo2 != null ? videoInfo2.getCover() : null, (ImageView) a(com.niming.weipa.R.id.iv_cover));
        TextView tv_like_num = (TextView) a(com.niming.weipa.R.id.tv_like_num);
        Intrinsics.checkExpressionValueIsNotNull(tv_like_num, "tv_like_num");
        StringBuilder sb = new StringBuilder();
        T t = this.data;
        if (t == 0) {
            Intrinsics.throwNpe();
        }
        boolean z = false;
        if (((VideoInfo2) t).getHot() < 0) {
            i = 0;
        } else {
            T t2 = this.data;
            if (t2 == 0) {
                Intrinsics.throwNpe();
            }
            i = ((VideoInfo2) t2).getHot();
        }
        sb.append(String.valueOf(i));
        sb.append("");
        tv_like_num.setText(NumericFormatUtils.a(sb.toString()));
        TextView tv_play_num = (TextView) a(com.niming.weipa.R.id.tv_play_num);
        Intrinsics.checkExpressionValueIsNotNull(tv_play_num, "tv_play_num");
        StringBuilder sb2 = new StringBuilder();
        T t3 = this.data;
        if (t3 == 0) {
            Intrinsics.throwNpe();
        }
        if (((VideoInfo2) t3).getPlay() < 0) {
            i2 = 0;
        } else {
            T t4 = this.data;
            if (t4 == 0) {
                Intrinsics.throwNpe();
            }
            i2 = ((VideoInfo2) t4).getPlay();
        }
        sb2.append(String.valueOf(i2));
        sb2.append("");
        tv_play_num.setText(NumericFormatUtils.a(sb2.toString()));
        TextView tvVideoTitle = (TextView) a(com.niming.weipa.R.id.tvVideoTitle);
        Intrinsics.checkExpressionValueIsNotNull(tvVideoTitle, "tvVideoTitle");
        T t5 = this.data;
        if (t5 == 0) {
            Intrinsics.throwNpe();
        }
        tvVideoTitle.setText(((VideoInfo2) t5).getTitle());
        TextView tvVideoTime = (TextView) a(com.niming.weipa.R.id.tvVideoTime);
        Intrinsics.checkExpressionValueIsNotNull(tvVideoTime, "tvVideoTime");
        T t6 = this.data;
        if (t6 == 0) {
            Intrinsics.throwNpe();
        }
        tvVideoTime.setText(b.a(((VideoInfo2) t6).getDuration()));
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        if (((VideoInfo2) data).isHiddenAvatar()) {
            ImageView ivAvatar = (ImageView) a(com.niming.weipa.R.id.ivAvatar);
            Intrinsics.checkExpressionValueIsNotNull(ivAvatar, "ivAvatar");
            ivAvatar.setVisibility(8);
            View viewInterval = a(com.niming.weipa.R.id.viewInterval);
            Intrinsics.checkExpressionValueIsNotNull(viewInterval, "viewInterval");
            viewInterval.setVisibility(8);
        } else {
            Context context2 = this.context;
            Intrinsics.checkExpressionValueIsNotNull(context2, "context");
            Context applicationContext2 = context2.getApplicationContext();
            VideoInfo2 videoInfo22 = (VideoInfo2) this.data;
            if (!(videoInfo22 == null || (user = videoInfo22.getUser()) == null)) {
                str = user.getAvatar();
            }
            com.niming.weipa.c.a.a(applicationContext2, str, (ImageView) a(com.niming.weipa.R.id.ivAvatar));
            ImageView ivAvatar2 = (ImageView) a(com.niming.weipa.R.id.ivAvatar);
            Intrinsics.checkExpressionValueIsNotNull(ivAvatar2, "ivAvatar");
            ivAvatar2.setVisibility(0);
            View viewInterval2 = a(com.niming.weipa.R.id.viewInterval);
            Intrinsics.checkExpressionValueIsNotNull(viewInterval2, "viewInterval");
            viewInterval2.setVisibility(0);
        }
        DiamondLabelView diamondLabelView = (DiamondLabelView) a(com.niming.weipa.R.id.llDiamondContainer);
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        int coins = ((VideoInfo2) data2).getCoins();
        T data3 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data3, "data");
        if (((VideoInfo2) data3).getIs_free() == 1) {
            z = true;
        }
        diamondLabelView.a(coins, z);
        T data4 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data4, "data");
        if (((VideoInfo2) data4).getUser() != null) {
            T data5 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data5, "data");
            VideoInfo2.UserBean user2 = ((VideoInfo2) data5).getUser();
            Intrinsics.checkExpressionValueIsNotNull(user2, "data.user");
            if (!TextUtils.isEmpty(user2.getNick())) {
                TextView tvNickname = (TextView) a(com.niming.weipa.R.id.tvNickname);
                Intrinsics.checkExpressionValueIsNotNull(tvNickname, "tvNickname");
                T data6 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data6, "data");
                VideoInfo2.UserBean user3 = ((VideoInfo2) data6).getUser();
                Intrinsics.checkExpressionValueIsNotNull(user3, "data.user");
                tvNickname.setText(user3.getNick());
                return;
            }
        }
        TextView tvNickname2 = (TextView) a(com.niming.weipa.R.id.tvNickname);
        Intrinsics.checkExpressionValueIsNotNull(tvNickname2, "tvNickname");
        tvNickname2.setText("");
    }

    private final boolean b() {
        T t = this.data;
        if (t == 0) {
            Intrinsics.throwNpe();
        }
        VideoInfo2.UserBean user = ((VideoInfo2) t).getUser();
        Intrinsics.checkExpressionValueIsNotNull(user, "data!!.user");
        return Intrinsics.areEqual(user.getCode(), j.b().getCode());
    }
}
