package com.one.tomato.mvp.p080ui.cinema.controll;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.one.tomato.R$id;
import com.one.tomato.entity.PostList;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.p083ui.recharge.RechargeActivity;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.PostRewardPayUtils;
import com.one.tomato.utils.PostUtils;
import com.one.tomato.utils.ToastUtil;
import com.one.tomato.utils.post.VideoPlayCountUtils;
import com.totfq.liverr.R;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Intrinsics;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.cinema.controll.PostVideoLookPayItem$onClick$3 */
/* compiled from: PostVideoLookPayItem.kt */
public final class PostVideoLookPayItem$onClick$3 implements View.OnClickListener {
    final /* synthetic */ PostVideoLookPayItem this$0;

    PostVideoLookPayItem$onClick$3(PostVideoLookPayItem postVideoLookPayItem) {
        this.this$0 = postVideoLookPayItem;
    }

    public final void onClick(View view) {
        PostUtils.INSTANCE.requestBalance(this.this$0.getContext(), new Function1<String, Unit>(this) {
            /* class com.one.tomato.mvp.p080ui.cinema.controll.PostVideoLookPayItem$onClick$3.C24201 */
            final /* synthetic */ PostVideoLookPayItem$onClick$3 this$0;

            {
                this.this$0 = r1;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke(str);
                return Unit.INSTANCE;
            }

            public final void invoke(String str) {
                Intrinsics.checkParameterIsNotNull(str, "it");
                double parseDouble = Double.parseDouble(str);
                String str2 = this.this$0.this$0.needPay;
                if (parseDouble < ((double) (str2 != null ? Long.parseLong(str2) : 0))) {
                    RechargeActivity.Companion companion = RechargeActivity.Companion;
                    Context context = this.this$0.this$0.getContext();
                    Intrinsics.checkExpressionValueIsNotNull(context, "context");
                    companion.startActivity(context);
                    return;
                }
                LottieAnimationView lottieAnimationView = (LottieAnimationView) this.this$0.this$0._$_findCachedViewById(R$id.image);
                if (lottieAnimationView != null) {
                    lottieAnimationView.setVisibility(0);
                }
                PostVideoLookPayItem postVideoLookPayItem = this.this$0.this$0;
                LottieAnimationView lottieAnimationView2 = (LottieAnimationView) postVideoLookPayItem._$_findCachedViewById(R$id.image);
                Intrinsics.checkExpressionValueIsNotNull(lottieAnimationView2, "image");
                postVideoLookPayItem.showAnimation(lottieAnimationView2);
                TextView textView = (TextView) this.this$0.this$0._$_findCachedViewById(R$id.tv_post_currency_play);
                if (textView != null) {
                    textView.setText(AppUtil.getString(R.string.post_dialog_paying));
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("memberId", Integer.valueOf(DBUtil.getMemberId()));
                PostList postList = this.this$0.this$0.getPostList();
                linkedHashMap.put("articleId", postList != null ? Integer.valueOf(postList.getId()) : null);
                linkedHashMap.put("money", this.this$0.this$0.needPay);
                VideoPlayCountUtils.getInstance().postRewardPay(this.this$0.this$0.getContext(), linkedHashMap, new Function1<String, Unit>(this) {
                    /* class com.one.tomato.mvp.p080ui.cinema.controll.PostVideoLookPayItem$onClick$3.C24201.C24211 */
                    final /* synthetic */ C24201 this$0;

                    {
                        this.this$0 = r1;
                    }

                    /* Return type fixed from 'java.lang.Object' to match base method */
                    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(String str) {
                        invoke(str);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(String str) {
                        LottieAnimationView lottieAnimationView = (LottieAnimationView) this.this$0.this$0.this$0._$_findCachedViewById(R$id.image);
                        if (lottieAnimationView != null) {
                            lottieAnimationView.setVisibility(8);
                        }
                        PostVideoLookPayItem postVideoLookPayItem = this.this$0.this$0.this$0;
                        LottieAnimationView lottieAnimationView2 = (LottieAnimationView) postVideoLookPayItem._$_findCachedViewById(R$id.image);
                        Intrinsics.checkExpressionValueIsNotNull(lottieAnimationView2, "image");
                        postVideoLookPayItem.cancelAnimation(lottieAnimationView2);
                        PostRewardPayUtils postRewardPayUtils = PostRewardPayUtils.INSTANCE;
                        PostList postList = this.this$0.this$0.this$0.getPostList();
                        if (postList != null) {
                            postRewardPayUtils.setPayPost(postList.getId());
                            TextView textView = (TextView) this.this$0.this$0.this$0._$_findCachedViewById(R$id.tv_post_currency_play);
                            if (textView != null) {
                                textView.setText(AppUtil.getString(R.string.post_pay_sucess));
                            }
                            ToastUtil.showCenterToast(AppUtil.getString(R.string.post_pay_sucess));
                            Functions<Unit> paySucess = this.this$0.this$0.this$0.getPaySucess();
                            if (paySucess != null) {
                                paySucess.invoke();
                                return;
                            }
                            return;
                        }
                        Intrinsics.throwNpe();
                        throw null;
                    }
                }, new Function1<ResponseThrowable, Unit>(this) {
                    /* class com.one.tomato.mvp.p080ui.cinema.controll.PostVideoLookPayItem$onClick$3.C24201.C24222 */
                    final /* synthetic */ C24201 this$0;

                    {
                        this.this$0 = r1;
                    }

                    /* Return type fixed from 'java.lang.Object' to match base method */
                    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ResponseThrowable responseThrowable) {
                        invoke(responseThrowable);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ResponseThrowable responseThrowable) {
                        LottieAnimationView lottieAnimationView = (LottieAnimationView) this.this$0.this$0.this$0._$_findCachedViewById(R$id.image);
                        if (lottieAnimationView != null) {
                            lottieAnimationView.setVisibility(8);
                        }
                        PostVideoLookPayItem postVideoLookPayItem = this.this$0.this$0.this$0;
                        LottieAnimationView lottieAnimationView2 = (LottieAnimationView) postVideoLookPayItem._$_findCachedViewById(R$id.image);
                        Intrinsics.checkExpressionValueIsNotNull(lottieAnimationView2, "image");
                        postVideoLookPayItem.cancelAnimation(lottieAnimationView2);
                        TextView textView = (TextView) this.this$0.this$0.this$0._$_findCachedViewById(R$id.tv_post_currency_play);
                        if (textView != null) {
                            textView.setText(AppUtil.getString(R.string.post_pay_error));
                        }
                    }
                });
            }
        }, C24232.INSTANCE);
    }
}
