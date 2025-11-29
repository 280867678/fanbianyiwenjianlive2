package com.one.tomato.mvp.ui.cinema.controll;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.one.tomato.R$id;
import com.one.tomato.entity.PostList;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.ui.recharge.RechargeActivity;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.PostRewardPayUtils;
import com.one.tomato.utils.PostUtils;
import com.one.tomato.utils.ToastUtil;
import com.one.tomato.utils.post.VideoPlayCountUtils;
import com.totfq.liverr.R;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PostVideoLookPayItem.kt */
/* loaded from: classes3.dex */
public final class PostVideoLookPayItem$onClick$3 implements View.OnClickListener {
    final /* synthetic */ PostVideoLookPayItem this$0;

    /* compiled from: PostVideoLookPayItem.kt */
    /* renamed from: com.one.tomato.mvp.ui.cinema.controll.PostVideoLookPayItem$onClick$3$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    static final class AnonymousClass2 extends Lambda implements Function0<Unit> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        AnonymousClass2() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PostVideoLookPayItem$onClick$3(PostVideoLookPayItem postVideoLookPayItem) {
        this.this$0 = postVideoLookPayItem;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PostVideoLookPayItem.kt */
    /* renamed from: com.one.tomato.mvp.ui.cinema.controll.PostVideoLookPayItem$onClick$3$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public static final class AnonymousClass1 extends Lambda implements Function1<String, Unit> {
        AnonymousClass1() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: PostVideoLookPayItem.kt */
        /* renamed from: com.one.tomato.mvp.ui.cinema.controll.PostVideoLookPayItem$onClick$3$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: classes3.dex */
        public static final class C00441 extends Lambda implements Function1<String, Unit> {
            C00441() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                LottieAnimationView lottieAnimationView = (LottieAnimationView) PostVideoLookPayItem$onClick$3.this.this$0._$_findCachedViewById(R$id.image);
                if (lottieAnimationView != null) {
                    lottieAnimationView.setVisibility(8);
                }
                PostVideoLookPayItem postVideoLookPayItem = PostVideoLookPayItem$onClick$3.this.this$0;
                LottieAnimationView image = (LottieAnimationView) postVideoLookPayItem._$_findCachedViewById(R$id.image);
                Intrinsics.checkExpressionValueIsNotNull(image, "image");
                postVideoLookPayItem.cancelAnimation(image);
                PostRewardPayUtils postRewardPayUtils = PostRewardPayUtils.INSTANCE;
                PostList postList = PostVideoLookPayItem$onClick$3.this.this$0.getPostList();
                if (postList != null) {
                    postRewardPayUtils.setPayPost(postList.getId());
                    TextView textView = (TextView) PostVideoLookPayItem$onClick$3.this.this$0._$_findCachedViewById(R$id.tv_post_currency_play);
                    if (textView != null) {
                        textView.setText(AppUtil.getString(R.string.post_pay_sucess));
                    }
                    ToastUtil.showCenterToast(AppUtil.getString(R.string.post_pay_sucess));
                    Function0<Unit> paySucess = PostVideoLookPayItem$onClick$3.this.this$0.getPaySucess();
                    if (paySucess != null) {
                        paySucess.invoke();
                        return;
                    }
                    return;
                }
                Intrinsics.throwNpe();
                throw null;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: PostVideoLookPayItem.kt */
        /* renamed from: com.one.tomato.mvp.ui.cinema.controll.PostVideoLookPayItem$onClick$3$1$2  reason: invalid class name */
        /* loaded from: classes3.dex */
        public static final class AnonymousClass2 extends Lambda implements Function1<ResponseThrowable, Unit> {
            AnonymousClass2() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ResponseThrowable responseThrowable) {
                invoke2(responseThrowable);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(ResponseThrowable responseThrowable) {
                LottieAnimationView lottieAnimationView = (LottieAnimationView) PostVideoLookPayItem$onClick$3.this.this$0._$_findCachedViewById(R$id.image);
                if (lottieAnimationView != null) {
                    lottieAnimationView.setVisibility(8);
                }
                PostVideoLookPayItem postVideoLookPayItem = PostVideoLookPayItem$onClick$3.this.this$0;
                LottieAnimationView image = (LottieAnimationView) postVideoLookPayItem._$_findCachedViewById(R$id.image);
                Intrinsics.checkExpressionValueIsNotNull(image, "image");
                postVideoLookPayItem.cancelAnimation(image);
                TextView textView = (TextView) PostVideoLookPayItem$onClick$3.this.this$0._$_findCachedViewById(R$id.tv_post_currency_play);
                if (textView != null) {
                    textView.setText(AppUtil.getString(R.string.post_pay_error));
                }
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final void invoke2(String it2) {
            String str;
            String str2;
            Intrinsics.checkParameterIsNotNull(it2, "it");
            double parseDouble = Double.parseDouble(it2);
            str = PostVideoLookPayItem$onClick$3.this.this$0.needPay;
            if (parseDouble < (str != null ? Long.parseLong(str) : 0L)) {
                RechargeActivity.Companion companion = RechargeActivity.Companion;
                Context context = PostVideoLookPayItem$onClick$3.this.this$0.getContext();
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                companion.startActivity(context);
                return;
            }
            LottieAnimationView lottieAnimationView = (LottieAnimationView) PostVideoLookPayItem$onClick$3.this.this$0._$_findCachedViewById(R$id.image);
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(0);
            }
            PostVideoLookPayItem postVideoLookPayItem = PostVideoLookPayItem$onClick$3.this.this$0;
            LottieAnimationView image = (LottieAnimationView) postVideoLookPayItem._$_findCachedViewById(R$id.image);
            Intrinsics.checkExpressionValueIsNotNull(image, "image");
            postVideoLookPayItem.showAnimation(image);
            TextView textView = (TextView) PostVideoLookPayItem$onClick$3.this.this$0._$_findCachedViewById(R$id.tv_post_currency_play);
            if (textView != null) {
                textView.setText(AppUtil.getString(R.string.post_dialog_paying));
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("memberId", Integer.valueOf(DBUtil.getMemberId()));
            PostList postList = PostVideoLookPayItem$onClick$3.this.this$0.getPostList();
            linkedHashMap.put("articleId", postList != null ? Integer.valueOf(postList.getId()) : null);
            str2 = PostVideoLookPayItem$onClick$3.this.this$0.needPay;
            linkedHashMap.put("money", str2);
            VideoPlayCountUtils.getInstance().postRewardPay(PostVideoLookPayItem$onClick$3.this.this$0.getContext(), linkedHashMap, new C00441(), new AnonymousClass2());
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PostUtils.INSTANCE.requestBalance(this.this$0.getContext(), new AnonymousClass1(), AnonymousClass2.INSTANCE);
    }
}
