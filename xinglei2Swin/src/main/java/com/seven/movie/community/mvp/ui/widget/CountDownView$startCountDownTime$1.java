package com.seven.movie.community.mvp.ui.widget;

import android.widget.TextView;
import com.common.use.util.ToastUtils;
import com.seven.movie.commonres.utils.CountDownManager.TimeClickListener;
import com.seven.movie.commonres.utils.TimesUtils;
import com.seven.movie.community.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/seven/movie/community/mvp/ui/widget/CountDownView$startCountDownTime$1", "Lcom/seven/movie/commonres/utils/CountDownManager$TimeClickListener;", "countDownCompelete", "", "getTime", "time", "", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CountDownView$startCountDownTime$1 implements TimeClickListener {
    final /* synthetic */ CountDownView this$0;

    CountDownView$startCountDownTime$1(CountDownView countDownView) {
        this.this$0 = countDownView;
    }

    public void countDownCompelete() {
        ToastUtils.showShort("完成");
        TimeClickListener timeClickListener = this.this$0.getTimeClickListener();
        if (timeClickListener != null) {
            timeClickListener.countDownCompelete();
        }
    }

    public void getTime(long j) {
        TimeClickListener timeClickListener = this.this$0.getTimeClickListener();
        if (timeClickListener != null) {
            timeClickListener.getTime(j);
        }
        j = TimesUtils.getMiniteToTimes(j);
        TextView textView = (TextView) this.this$0._$_findCachedViewById(R.id.tv_day);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_day");
        textView.setText((CharSequence) j.get(0));
        textView = (TextView) this.this$0._$_findCachedViewById(R.id.tv_hour);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_hour");
        textView.setText((CharSequence) j.get(1));
        textView = (TextView) this.this$0._$_findCachedViewById(R.id.tv_minite);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_minite");
        textView.setText((CharSequence) j.get(2));
        textView = (TextView) this.this$0._$_findCachedViewById(R.id.tv_second);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_second");
        textView.setText((CharSequence) j.get(3));
    }
}
