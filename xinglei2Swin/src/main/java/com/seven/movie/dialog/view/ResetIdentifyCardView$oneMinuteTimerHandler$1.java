package com.seven.movie.dialog.view;

import android.widget.TextView;
import com.common.use.util.TimerHandler.ExecTimerListener;
import com.seven.movie.dialog.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/seven/movie/dialog/view/ResetIdentifyCardView$oneMinuteTimerHandler$1", "Lcom/common/use/util/TimerHandler$ExecTimerListener;", "autoFinish", "", "execInterval", "intervalTime", "", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ResetIdentifyCardView$oneMinuteTimerHandler$1 implements ExecTimerListener {
    final /* synthetic */ ResetIdentifyCardView this$0;

    ResetIdentifyCardView$oneMinuteTimerHandler$1(ResetIdentifyCardView resetIdentifyCardView) {
        this.this$0 = resetIdentifyCardView;
    }

    public void execInterval(int i) {
        TextView textView = (TextView) this.this$0._$_findCachedViewById(R.id.tv_verification_code);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_verification_code");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(60 - i);
        stringBuilder.append(31186);
        textView.setText(stringBuilder.toString());
        this.this$0.setRightTextEnable(false);
    }

    public void autoFinish() {
        TextView textView = (TextView) this.this$0._$_findCachedViewById(R.id.tv_verification_code);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_verification_code");
        textView.setText("重新发送");
        this.this$0.setRightTextEnable(true);
    }
}
