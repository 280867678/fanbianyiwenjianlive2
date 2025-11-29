package com.one.tomato.mvp.p080ui.cinema.view;

import android.content.Context;
import android.support.p002v4.content.ContextCompat;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.entity.BaseResponse;
import com.one.tomato.entity.PostList;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.ToastUtil;
import com.one.tomato.utils.UserInfoManager;
import com.totfq.liverr.R;
import kotlin.jvm.internal.Intrinsics;
import p114io.reactivex.functions.Consumer;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.cinema.view.CinemaDetailActivity$collect$$inlined$also$lambda$2 */
/* compiled from: CinemaDetailActivity.kt */
public final class CinemaDetailActivity$collect$$inlined$also$lambda$2<T> implements Consumer<BaseResponse<Object>> {
    final /* synthetic */ PostList $postList$inlined;
    final /* synthetic */ CinemaDetailActivity this$0;

    CinemaDetailActivity$collect$$inlined$also$lambda$2(CinemaDetailActivity cinemaDetailActivity, PostList postList) {
        this.this$0 = cinemaDetailActivity;
        this.$postList$inlined = postList;
    }

    public final void accept(BaseResponse<Object> baseResponse) {
        this.this$0.hideWaitingDialog();
        if (baseResponse instanceof BaseResponse) {
            if (this.$postList$inlined.getIsFavor() == 1) {
                this.$postList$inlined.setIsFavor(0);
                UserInfoManager.setFavorCount(false);
                ToastUtil.showCenterToast((int) R.string.post_collect_cancel);
            } else {
                this.$postList$inlined.setIsFavor(1);
                UserInfoManager.setFavorCount(true);
                ToastUtil.showCenterToast((int) R.string.post_collect_success);
            }
            if (this.$postList$inlined.getIsFavor() == 1) {
                ImageView imageView = (ImageView) this.this$0._$_findCachedViewById(R$id.image_video_collect);
                if (imageView != null) {
                    imageView.setImageResource(R.drawable.icon_post_collected);
                }
                TextView textView = (TextView) this.this$0._$_findCachedViewById(R$id.text_video_collect);
                if (textView != null) {
                    textView.setText(AppUtil.getString(R.string.post_collect_s));
                }
            } else {
                TextView textView2 = (TextView) this.this$0._$_findCachedViewById(R$id.text_video_collect);
                if (textView2 != null) {
                    textView2.setText(AppUtil.getString(R.string.post_collect));
                }
                ImageView imageView2 = (ImageView) this.this$0._$_findCachedViewById(R$id.image_video_collect);
                if (imageView2 != null) {
                    Context context = this.this$0.getMContext();
                    if (context != null) {
                        imageView2.setImageDrawable(ContextCompat.getDrawable(context, R.drawable.icon_new_post_video_collect));
                    } else {
                        Intrinsics.throwNpe();
                        throw null;
                    }
                }
            }
        }
        if (baseResponse instanceof Throwable) {
            ToastUtil.showCenterToast(((Throwable) baseResponse).getMessage());
        }
    }
}
