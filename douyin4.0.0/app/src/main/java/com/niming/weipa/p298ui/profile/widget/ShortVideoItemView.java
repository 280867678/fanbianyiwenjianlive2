package com.niming.weipa.p298ui.profile.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.niming.framework.base.BaseAdapterView;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p298ui.profile.profile_home.PersonalHomePageActivity;
import com.niming.weipa.utils.FireBaseUtil;
import com.niming.weipa.utils.NumericFormatUtils;
import com.niming.weipa.widget.DiamondLabelView;
import com.shuyu.gsyvideoplayer.p325f.CommonUtil;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ShortVideoItemView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0014J\b\u0010\b\u001a\u00020\tH\u0014J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\tH\u0014¨\u0006\u000e"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/widget/ShortVideoItemView;", "Lcom/niming/framework/base/BaseAdapterView;", "Lcom/niming/weipa/model/VideoInfo2;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getViewRes", "", "initView", "", "onClick", "v", "Landroid/view/View;", "update", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.widget.ShortVideoItemView */
/* loaded from: classes2.dex */
public class ShortVideoItemView extends BaseAdapterView<VideoInfo2> {

    /* renamed from: a */
    private HashMap f31588a;

    /* renamed from: a */
    public View mo7929a(int i) {
        if (this.f31588a == null) {
            this.f31588a = new HashMap();
        }
        View view = (View) this.f31588a.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f31588a.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void mo7930a() {
        HashMap hashMap = this.f31588a;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.view_item_short_video;
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
    }

    public ShortVideoItemView(@Nullable Context context) {
        super(context);
    }

    /* renamed from: b */
    public static final /* synthetic */ VideoInfo2 m7925b(ShortVideoItemView shortVideoItemView) {
        return (VideoInfo2) shortVideoItemView.data;
    }

    /* compiled from: ShortVideoItemView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.widget.ShortVideoItemView$a */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC6148a implements View.OnClickListener {
        View$OnClickListenerC6148a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FireBaseUtil.m6459a().m6456a("点击 短视频头像 进入个人界面");
            PersonalHomePageActivity.C6097a aVar = PersonalHomePageActivity.f31430a;
            Context context = ShortVideoItemView.this.context;
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            aVar.m8153a(context, ShortVideoItemView.m7925b(ShortVideoItemView.this));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseView
    public void initView() {
        ((ImageView) mo7929a(C5205R.C5207id.ivAvatar)).setOnClickListener(new View$OnClickListenerC6148a());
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
        ImageLoaderUtils.m11497g(applicationContext, videoInfo2 != null ? videoInfo2.getCover() : null, (ImageView) mo7929a(C5205R.C5207id.iv_cover));
        TextView tv_like_num = (TextView) mo7929a(C5205R.C5207id.tv_like_num);
        Intrinsics.checkExpressionValueIsNotNull(tv_like_num, "tv_like_num");
        StringBuilder sb = new StringBuilder();
        T t = this.data;
        if (t == 0) {
            Intrinsics.throwNpe();
        }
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
        tv_like_num.setText(NumericFormatUtils.m6673a(sb.toString()));
        TextView tv_play_num = (TextView) mo7929a(C5205R.C5207id.tv_play_num);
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
        tv_play_num.setText(NumericFormatUtils.m6673a(sb2.toString()));
        TextView tvVideoTitle = (TextView) mo7929a(C5205R.C5207id.tvVideoTitle);
        Intrinsics.checkExpressionValueIsNotNull(tvVideoTitle, "tvVideoTitle");
        T t5 = this.data;
        if (t5 == 0) {
            Intrinsics.throwNpe();
        }
        tvVideoTitle.setText(((VideoInfo2) t5).getTitle());
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        if (((VideoInfo2) data).isHiddenAvatar()) {
            ImageView ivAvatar = (ImageView) mo7929a(C5205R.C5207id.ivAvatar);
            Intrinsics.checkExpressionValueIsNotNull(ivAvatar, "ivAvatar");
            ivAvatar.setVisibility(8);
        } else {
            Context context2 = this.context;
            Intrinsics.checkExpressionValueIsNotNull(context2, "context");
            Context applicationContext2 = context2.getApplicationContext();
            VideoInfo2 videoInfo22 = (VideoInfo2) this.data;
            if (!(videoInfo22 == null || (user = videoInfo22.getUser()) == null)) {
                str = user.getAvatar();
            }
            ImageLoaderUtils.m11498f(applicationContext2, str, (ImageView) mo7929a(C5205R.C5207id.ivAvatar));
            ImageView ivAvatar2 = (ImageView) mo7929a(C5205R.C5207id.ivAvatar);
            Intrinsics.checkExpressionValueIsNotNull(ivAvatar2, "ivAvatar");
            ivAvatar2.setVisibility(0);
        }
        DiamondLabelView diamondLabelView = (DiamondLabelView) mo7929a(C5205R.C5207id.llDiamondContainer);
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        int coins = ((VideoInfo2) data2).getCoins();
        T data3 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data3, "data");
        boolean z = true;
        if (((VideoInfo2) data3).getIs_free() != 1) {
            z = false;
        }
        diamondLabelView.m6321a(coins, z);
        T data4 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data4, "data");
        if (((VideoInfo2) data4).getUser() != null) {
            T data5 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data5, "data");
            VideoInfo2.UserBean user2 = ((VideoInfo2) data5).getUser();
            Intrinsics.checkExpressionValueIsNotNull(user2, "data.user");
            if (user2.getNick() != null) {
                TextView tvNickname = (TextView) mo7929a(C5205R.C5207id.tvNickname);
                Intrinsics.checkExpressionValueIsNotNull(tvNickname, "tvNickname");
                T data6 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data6, "data");
                VideoInfo2.UserBean user3 = ((VideoInfo2) data6).getUser();
                Intrinsics.checkExpressionValueIsNotNull(user3, "data.user");
                tvNickname.setText(user3.getNick());
                TextView tvDuration = (TextView) mo7929a(C5205R.C5207id.tvDuration);
                Intrinsics.checkExpressionValueIsNotNull(tvDuration, "tvDuration");
                T data7 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data7, "data");
                tvDuration.setText(CommonUtil.m5519a(((VideoInfo2) data7).getDuration()));
            }
        }
        TextView tvNickname2 = (TextView) mo7929a(C5205R.C5207id.tvNickname);
        Intrinsics.checkExpressionValueIsNotNull(tvNickname2, "tvNickname");
        tvNickname2.setText("");
        TextView tvDuration2 = (TextView) mo7929a(C5205R.C5207id.tvDuration);
        Intrinsics.checkExpressionValueIsNotNull(tvDuration2, "tvDuration");
        T data72 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data72, "data");
        tvDuration2.setText(CommonUtil.m5519a(((VideoInfo2) data72).getDuration()));
    }
}
