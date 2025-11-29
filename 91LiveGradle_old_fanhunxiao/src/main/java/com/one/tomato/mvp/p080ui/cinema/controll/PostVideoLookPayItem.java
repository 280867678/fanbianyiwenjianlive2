package com.one.tomato.mvp.p080ui.cinema.controll;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.one.tomato.R$id;
import com.one.tomato.entity.PostList;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.FormatUtil;
import com.one.tomato.utils.ViewUtil;
import com.totfq.liverr.R;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.cinema.controll.PostVideoLookPayItem */
/* compiled from: PostVideoLookPayItem.kt */
public final class PostVideoLookPayItem extends RelativeLayout {
    private HashMap _$_findViewCache;
    private String needPay;
    private Functions<Unit> payComplete;
    private Functions<Unit> paySucess;
    private PostList postList;

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public PostVideoLookPayItem(Context context, PostList postList2) {
        super(context);
        LayoutInflater.from(context).inflate(R.layout.include_wifi_and_virtual, this);
        onClick();
        this.postList = postList2;
    }

    public final PostList getPostList() {
        return this.postList;
    }

    public final void setPostList(PostList postList2) {
        this.postList = postList2;
    }

    public final Functions<Unit> getPayComplete() {
        return this.payComplete;
    }

    public final void setPayComplete(Functions<Unit> function0) {
        this.payComplete = function0;
    }

    public final Functions<Unit> getPaySucess() {
        return this.paySucess;
    }

    public final void setPaySucess(Functions<Unit> function0) {
        this.paySucess = function0;
    }

    public final void onClick() {
        TextView textView = (TextView) _$_findCachedViewById(R$id.tv_virtual_play);
        if (textView != null) {
            textView.setOnClickListener(new PostVideoLookPayItem$onClick$1(this));
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R$id.tv_currency_play);
        if (textView2 != null) {
            textView2.setOnClickListener(new PostVideoLookPayItem$onClick$2(this));
        }
        TextView textView3 = (TextView) _$_findCachedViewById(R$id.tv_post_currency_play);
        if (textView3 != null) {
            textView3.setOnClickListener(new PostVideoLookPayItem$onClick$3(this));
        }
    }

    public final void cancelAnimation(LottieAnimationView lottieAnimationView) {
        Intrinsics.checkParameterIsNotNull(lottieAnimationView, "iv_loading");
        if (lottieAnimationView.getAnimation() != null && lottieAnimationView.isAnimating()) {
            lottieAnimationView.cancelAnimation();
        }
    }

    public final void showAnimation(LottieAnimationView lottieAnimationView) {
        Intrinsics.checkParameterIsNotNull(lottieAnimationView, "iv_loading");
        if (lottieAnimationView.getAnimation() != null && lottieAnimationView.isAnimating()) {
            lottieAnimationView.cancelAnimation();
        }
        lottieAnimationView.setAnimation("loading_more.json");
    }

    public final void setCallBackComplete(Functions<Unit> function0) {
        this.payComplete = function0;
    }

    public final void setPayCallBackComplete(Functions<Unit> function0) {
        this.paySucess = function0;
    }

    public final void setPostListData(PostList postList2) {
        this.postList = postList2;
    }

    public final void setLookTimes() {
        RelativeLayout relativeLayout = (RelativeLayout) _$_findCachedViewById(R$id.rl_wifi_tip);
        Intrinsics.checkExpressionValueIsNotNull(relativeLayout, "rl_wifi_tip");
        relativeLayout.setVisibility(8);
        RelativeLayout relativeLayout2 = (RelativeLayout) _$_findCachedViewById(R$id.rl_virtual_currency_tip);
        Intrinsics.checkExpressionValueIsNotNull(relativeLayout2, "rl_virtual_currency_tip");
        relativeLayout2.setVisibility(0);
        TextView textView = (TextView) _$_findCachedViewById(R$id.tv_virtual_play);
        if (textView != null) {
            textView.setVisibility(0);
        }
        RelativeLayout relativeLayout3 = (RelativeLayout) _$_findCachedViewById(R$id.relate_post_need_pay);
        if (relativeLayout3 != null) {
            relativeLayout3.setVisibility(8);
        }
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R$id.liner_pay);
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R$id.tv_virtual_currency);
        if (textView2 != null) {
            textView2.setText(AppUtil.getString(R.string.post_open_vip_tip));
        }
        TextView textView3 = (TextView) _$_findCachedViewById(R$id.tv_virtual_play);
        if (textView3 != null) {
            textView3.setText(AppUtil.getString(R.string.post_goto_promote));
        }
        TextView textView4 = (TextView) _$_findCachedViewById(R$id.tv_currency_play);
        if (textView4 != null) {
            textView4.setText(AppUtil.getString(R.string.post_goto_open_vip));
        }
    }

    public final void setNeedPostPay(String str, String str2, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(str, "balance");
        this.needPay = str2;
        RelativeLayout relativeLayout = (RelativeLayout) _$_findCachedViewById(R$id.rl_wifi_tip);
        Intrinsics.checkExpressionValueIsNotNull(relativeLayout, "rl_wifi_tip");
        relativeLayout.setVisibility(8);
        RelativeLayout relativeLayout2 = (RelativeLayout) _$_findCachedViewById(R$id.rl_virtual_currency_tip);
        Intrinsics.checkExpressionValueIsNotNull(relativeLayout2, "rl_virtual_currency_tip");
        relativeLayout2.setVisibility(0);
        TextView textView = (TextView) _$_findCachedViewById(R$id.tv_virtual_play);
        if (textView != null) {
            textView.setVisibility(8);
        }
        RelativeLayout relativeLayout3 = (RelativeLayout) _$_findCachedViewById(R$id.relate_post_need_pay);
        if (relativeLayout3 != null) {
            relativeLayout3.setVisibility(0);
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R$id.tv_virtual_currency);
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R$id.liner_pay);
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        TextView textView3 = (TextView) _$_findCachedViewById(R$id.tv_post_currency_subscribe);
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        TextView textView4 = (TextView) _$_findCachedViewById(R$id.tv_virtual_currency_tip);
        if (textView4 != null) {
            textView4.setText(AppUtil.getString(R.string.post_need_pay_num, FormatUtil.formatTomato2RMB(str2)));
        }
        String[] strArr = {String.valueOf(AppUtil.getString(R.string.income_current_coin_lable)), String.valueOf(FormatUtil.formatTomato2RMB(str))};
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        Context context2 = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context2, "context");
        ViewUtil.initTextViewWithSpannableString((TextView) _$_findCachedViewById(R$id.tv_virtual_currency), strArr, new String[]{String.valueOf(context.getResources().getColor(R.color.text_969696)), String.valueOf(context2.getResources().getColor(R.color.white))}, new String[]{"14", "14"});
        try {
            if (Double.parseDouble(str) < ((double) (str2 != null ? Long.parseLong(str2) : 0))) {
                TextView textView5 = (TextView) _$_findCachedViewById(R$id.tv_post_currency_play);
                if (textView5 != null) {
                    textView5.setText(AppUtil.getString(R.string.post_video_consume_tip7));
                }
            } else {
                TextView textView6 = (TextView) _$_findCachedViewById(R$id.tv_post_currency_play);
                if (textView6 != null) {
                    textView6.setText(AppUtil.getString(R.string.post_tot_pay_post));
                }
            }
        } catch (Exception unused) {
            TextView textView7 = (TextView) _$_findCachedViewById(R$id.tv_post_currency_play);
            if (textView7 != null) {
                textView7.setText(AppUtil.getString(R.string.post_tot_pay_post));
            }
        }
        LottieAnimationView lottieAnimationView = (LottieAnimationView) _$_findCachedViewById(R$id.image);
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
        }
    }
}
