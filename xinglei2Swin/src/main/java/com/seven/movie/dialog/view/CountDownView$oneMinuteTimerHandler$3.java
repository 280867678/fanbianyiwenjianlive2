package com.seven.movie.dialog.view;

import android.widget.ImageView;
import android.widget.TextView;
import com.common.use.util.TimerHandler.ExecTimerListener;
import com.seven.movie.dialog.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/seven/movie/dialog/view/CountDownView$oneMinuteTimerHandler$3", "Lcom/common/use/util/TimerHandler$ExecTimerListener;", "autoFinish", "", "execInterval", "intervalTime", "", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CountDownView$oneMinuteTimerHandler$3 implements ExecTimerListener {
    final /* synthetic */ int[] $v;
    final /* synthetic */ CountDownView this$0;

    CountDownView$oneMinuteTimerHandler$3(CountDownView countDownView, int[] iArr) {
        this.this$0 = countDownView;
        this.$v = iArr;
    }

    public void execInterval(int i) {
        if (i == this.this$0.getCancelDepositOrderSeconds() + 1) {
            ImageView imageView = (ImageView) this.this$0._$_findCachedViewById(R.id.iv_cancel);
            Intrinsics.checkNotNullExpressionValue(imageView, "iv_cancel");
            imageView.setVisibility(this.this$0.getVisibility());
        }
        int access$getMAX$p = ((this.this$0.MAX - i) % 10) + 1;
        if (access$getMAX$p == 10) {
            i = this.$v;
            i[0] = i[0] + 1;
        }
        TextView textView = (TextView) this.this$0._$_findCachedViewById(R.id.tv_info);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_info");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("通道");
        stringBuilder.append(this.$v[0]);
        stringBuilder.append("请求中，请稍后…\n倒计时：");
        stringBuilder.append(access$getMAX$p);
        stringBuilder.append("s)");
        textView.setText(stringBuilder.toString());
    }

    public void autoFinish() {
        this.this$0.dismiss();
    }
}
