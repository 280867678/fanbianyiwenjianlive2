package com.seven.movie.community.mvp.ui.activity;

import android.widget.TextView;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout.OnTabClickListener;
import com.seven.movie.community.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "mPosition", "", "onTabClicked"}, k = 3, mv = {1, 4, 0})
final class MyApplyMovieMainActivity$setViewPager$1 implements OnTabClickListener {
    final /* synthetic */ MyApplyMovieMainActivity this$0;

    MyApplyMovieMainActivity$setViewPager$1(MyApplyMovieMainActivity myApplyMovieMainActivity) {
        this.this$0 = myApplyMovieMainActivity;
    }

    public final void onTabClicked(int i) {
        MyApplyMovieMainActivity.access$setPosition$p(this.this$0, i);
        String str = "tv_edit";
        TextView textView;
        if (MyApplyMovieMainActivity.access$getPosition$p(this.this$0) == 1) {
            textView = (TextView) this.this$0._$_findCachedViewById(R.id.tv_edit);
            Intrinsics.checkNotNullExpressionValue(textView, str);
            textView.setVisibility(4);
        } else {
            textView = (TextView) this.this$0._$_findCachedViewById(R.id.tv_edit);
            Intrinsics.checkNotNullExpressionValue(textView, str);
            if (textView.getVisibility() == 4) {
                textView = (TextView) this.this$0._$_findCachedViewById(R.id.tv_edit);
                Intrinsics.checkNotNullExpressionValue(textView, str);
                textView.setVisibility(0);
            }
        }
        this.this$0.setStatus(false);
    }
}
