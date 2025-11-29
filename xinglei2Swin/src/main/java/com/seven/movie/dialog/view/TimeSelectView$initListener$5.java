package com.seven.movie.dialog.view;

import com.seven.movie.commonres.widget.WheelView.OnWheelViewListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010\u0007J\u0017\u0010\b\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"com/seven/movie/dialog/view/TimeSelectView$initListener$5", "Lcom/seven/movie/commonres/widget/WheelView$OnWheelViewListener;", "", "onSelected", "", "selectedIndex", "item", "(ILjava/lang/Integer;)V", "setText", "", "(Ljava/lang/Integer;)Ljava/lang/String;", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class TimeSelectView$initListener$5 implements OnWheelViewListener<Integer> {
    final /* synthetic */ TimeSelectView this$0;

    TimeSelectView$initListener$5(TimeSelectView timeSelectView) {
        this.this$0 = timeSelectView;
    }

    public void onSelected(int i, @Nullable Integer num) {
        i = this.this$0;
        Intrinsics.checkNotNull(num);
        i.setSecond(num.intValue());
    }

    @NotNull
    public String setText(@Nullable Integer num) {
        if (num == null) {
            return "";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(String.valueOf(num.intValue()));
        stringBuilder.append("秒");
        return stringBuilder.toString();
    }
}
