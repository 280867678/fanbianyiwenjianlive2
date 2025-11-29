package com.niming.weipa.p298ui.profile.widget;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.blankj.utilcode.util.SpanUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.binder.QuickItemBinder;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.niming.weipa.model.FloorOrderListModel;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p298ui.feedback.ChatMessageActivity;
import com.niming.weipa.p298ui.focus_on.activity.LouFengDetailActivity2;
import com.niming.weipa.p298ui.profile.activity.PublishExperienceActivity;
import com.niming.weipa.p298ui.profile.profile_home.PersonalHomePageActivity;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.utils.MyAppUtil;
import com.wechat.gogogo_0423.R;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DateOrderListItemBinder.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0002H\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J(\u0010\u000f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u000eH\u0016J\u0018\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0006\"\u0004\b\u0007\u0010\u0005¨\u0006\u0018"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/widget/DateOrderListItemBinder;", "Lcom/chad/library/adapter/base/binder/QuickItemBinder;", "Lcom/niming/weipa/model/FloorOrderListModel;", "isBuyOrder", "", "(Z)V", "()Z", "setBuyOrder", "convert", "", "holder", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "data", "getLayoutId", "", "onChildClick", "view", "Landroid/view/View;", "position", "toCopyShareUrl", "context", "Landroid/content/Context;", FirebaseAnalytics.C4375b.f24926N, "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.widget.b  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class DateOrderListItemBinder extends QuickItemBinder<FloorOrderListModel> {

    /* renamed from: a */
    private boolean f31625a;

    @Override // com.chad.library.adapter.base.binder.QuickItemBinder
    /* renamed from: h */
    public int mo6120h() {
        return R.layout.item_view_date_order_list_item;
    }

    public DateOrderListItemBinder(boolean z) {
        this.f31625a = z;
        m27150a(R.id.ivCopy);
        m27150a(R.id.btnSendTa);
        m27150a(R.id.tvRewardDiamond);
        m27150a(R.id.viewBg);
        m27150a(R.id.btnPublishExperience);
        m27150a(R.id.ivAvatar);
        m27150a(R.id.tvNickname);
    }

    /* renamed from: a */
    public final void m7892a(boolean z) {
        this.f31625a = z;
    }

    /* renamed from: i */
    public final boolean m7891i() {
        return this.f31625a;
    }

    /* renamed from: a */
    public void mo6125a(@NotNull BaseViewHolder holder, @NotNull FloorOrderListModel data) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(data, "data");
        TextView textView = (TextView) holder.getView(R.id.tvOrderState);
        ImageView imageView = (ImageView) holder.getView(R.id.ivFloorAvatar);
        TextView textView2 = (TextView) holder.getView(R.id.tvContent);
        TextView textView3 = (TextView) holder.getView(R.id.tvAddress);
        TextView textView4 = (TextView) holder.getView(R.id.tvAddress);
        TextView textView5 = (TextView) holder.getView(R.id.tvDiamondNum);
        TextView textView6 = (TextView) holder.getView(R.id.tvTime);
        ImageView imageView2 = (ImageView) holder.getView(R.id.ivAvatar);
        TextView textView7 = (TextView) holder.getView(R.id.tvNickname);
        Button button = (Button) holder.getView(R.id.btnPublishExperience);
        Button button2 = (Button) holder.getView(R.id.btnSendTa);
        TextView textView8 = (TextView) holder.getView(R.id.tvRewardDiamond);
        ((TextView) holder.getView(R.id.tvOrderId)).setText(data.getOrder_sn());
        if (this.f31625a) {
            button.setVisibility(0);
        } else {
            button.setVisibility(8);
        }
        if (data.getStatus() != 1) {
            textView.setTextColor(m27143d().getResources().getColor(R.color.color_red));
            button.setVisibility(8);
            textView8.setVisibility(8);
        } else {
            textView.setTextColor(m27143d().getResources().getColor(R.color.clearBlue));
            textView8.setVisibility(0);
        }
        textView.setText(data.getOrder_status_text());
        Context d = m27143d();
        FloorOrderListModel.FloorPostInfoBean floor_post_info = data.getFloor_post_info();
        Intrinsics.checkExpressionValueIsNotNull(floor_post_info, "data.floor_post_info");
        ImageLoaderUtils.m11504c(d, floor_post_info.getCover(), imageView);
        FloorOrderListModel.FloorPostInfoBean floor_post_info2 = data.getFloor_post_info();
        Intrinsics.checkExpressionValueIsNotNull(floor_post_info2, "data.floor_post_info");
        textView2.setText(floor_post_info2.getTitle());
        FloorOrderListModel.FloorPostInfoBean floor_post_info3 = data.getFloor_post_info();
        Intrinsics.checkExpressionValueIsNotNull(floor_post_info3, "data.floor_post_info");
        textView4.setText(floor_post_info3.getPlace());
        FloorOrderListModel.FloorPostInfoBean floor_post_info4 = data.getFloor_post_info();
        Intrinsics.checkExpressionValueIsNotNull(floor_post_info4, "data.floor_post_info");
        textView3.setText(floor_post_info4.getServing_money());
        textView6.setText(data.getCreated_at());
        Context d2 = m27143d();
        FloorOrderListModel.UserInfoBean user_info = data.getUser_info();
        Intrinsics.checkExpressionValueIsNotNull(user_info, "data.user_info");
        ImageLoaderUtils.m11498f(d2, user_info.getAvatar(), imageView2);
        FloorOrderListModel.UserInfoBean user_info2 = data.getUser_info();
        Intrinsics.checkExpressionValueIsNotNull(user_info2, "data.user_info");
        textView7.setText(user_info2.getNick());
        textView8.setText(data.getCan_get_coins_text());
        SpanUtils spanUtils = new SpanUtils();
        SpanUtils a = spanUtils.m31160a((CharSequence) ("服务定金:" + data.getCoins() + "钻石")).m31158a(new ForegroundColorSpan(m27143d().getResources().getColor(R.color.color_text_white)));
        textView5.setText(a.m31160a((CharSequence) ("(可在服务时抵扣" + data.getSub_money() + "元)")).m31158a(new ForegroundColorSpan(m27143d().getResources().getColor(R.color.clearBlue))).m31134j());
        if (data.getIs_finish() == 1) {
            button.setText("已发布");
        } else {
            button.setText("发布体验");
        }
    }

    /* renamed from: a */
    public void mo6121c(@NotNull BaseViewHolder holder, @NotNull View view, @NotNull FloorOrderListModel data, int i) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(view, "view");
        Intrinsics.checkParameterIsNotNull(data, "data");
        super.mo6121c(holder, view, data, i);
        switch (view.getId()) {
            case R.id.btnPublishExperience /* 2131296407 */:
                if (data.getIs_finish() == 0) {
                    PublishExperienceActivity.f31279a.m8392a(m27143d(), data);
                    return;
                } else {
                    ToastUtils.m30052a("已发布过体验", new Object[0]);
                    return;
                }
            case R.id.btnSendTa /* 2131296410 */:
                String code = CommonExt.m6550a().getCode();
                FloorOrderListModel.UserInfoBean user_info = data.getUser_info();
                Intrinsics.checkExpressionValueIsNotNull(user_info, "data.user_info");
                if (Intrinsics.areEqual(code, user_info.getCode())) {
                    ToastUtils.m30052a("不能私信自己呢", new Object[0]);
                    return;
                } else if (Intrinsics.areEqual(CommonExt.m6550a().getIs_vip(), "y")) {
                    ChatMessageActivity.C5392a aVar = ChatMessageActivity.f29636a;
                    Context d = m27143d();
                    FloorOrderListModel.UserInfoBean user_info2 = data.getUser_info();
                    Intrinsics.checkExpressionValueIsNotNull(user_info2, "data.user_info");
                    String code2 = user_info2.getCode();
                    FloorOrderListModel.UserInfoBean user_info3 = data.getUser_info();
                    Intrinsics.checkExpressionValueIsNotNull(user_info3, "data.user_info");
                    String nick = user_info3.getNick();
                    FloorOrderListModel.UserInfoBean user_info4 = data.getUser_info();
                    Intrinsics.checkExpressionValueIsNotNull(user_info4, "data.user_info");
                    aVar.m10757a(d, code2, nick, user_info4.getAvatar());
                    return;
                } else {
                    MyAppUtil vVar = MyAppUtil.f32702a;
                    Context d2 = m27143d();
                    Context d3 = m27143d();
                    if (d3 != null) {
                        FragmentManager supportFragmentManager = ((FragmentActivity) d3).getSupportFragmentManager();
                        Intrinsics.checkExpressionValueIsNotNull(supportFragmentManager, "(context as FragmentActi…y).supportFragmentManager");
                        vVar.m6434a("会员用户才能发私信呢", d2, supportFragmentManager);
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                }
            case R.id.ivAvatar /* 2131296699 */:
            case R.id.tvNickname /* 2131297318 */:
                VideoInfo2 videoInfo2 = new VideoInfo2();
                VideoInfo2.UserBean userBean = new VideoInfo2.UserBean();
                FloorOrderListModel.UserInfoBean user_info5 = data.getUser_info();
                Intrinsics.checkExpressionValueIsNotNull(user_info5, "data.user_info");
                userBean.setAvatar(user_info5.getAvatar());
                FloorOrderListModel.UserInfoBean user_info6 = data.getUser_info();
                Intrinsics.checkExpressionValueIsNotNull(user_info6, "data.user_info");
                userBean.setCode(user_info6.getCode());
                FloorOrderListModel.UserInfoBean user_info7 = data.getUser_info();
                Intrinsics.checkExpressionValueIsNotNull(user_info7, "data.user_info");
                userBean.setNick(user_info7.getNick());
                videoInfo2.setUser(userBean);
                PersonalHomePageActivity.f31430a.m8153a(m27143d(), videoInfo2);
                return;
            case R.id.ivCopy /* 2131296710 */:
                m7895a(m27143d(), ((TextView) holder.getView(R.id.tvOrderId)).getText().toString());
                ToastUtils.m30052a("复制成功", new Object[0]);
                return;
            case R.id.tvRewardDiamond /* 2131297352 */:
            default:
                return;
            case R.id.viewBg /* 2131297536 */:
                LouFengDetailActivity2.C5527a aVar2 = LouFengDetailActivity2.f29968a;
                Context d4 = m27143d();
                String from_code = data.getFrom_code();
                Intrinsics.checkExpressionValueIsNotNull(from_code, "data.from_code");
                aVar2.m10290a(d4, from_code);
                return;
        }
    }

    /* renamed from: a */
    private final void m7895a(Context context, String str) {
        Object systemService = context.getSystemService("clipboard");
        if (systemService != null) {
            ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(null, str));
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.content.ClipboardManager");
    }
}
