package com.seven.movie.dialog.view;

import com.seven.movie.commonres.utils.TimesUtils;
import com.seven.movie.commonres.widget.WheelView;
import com.seven.movie.commonres.widget.WheelView.OnWheelViewListener;
import com.seven.movie.dialog.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"com/seven/movie/dialog/view/WalletPrivateView$initView$1", "Lcom/seven/movie/commonres/widget/WheelView$OnWheelViewListener;", "", "onSelected", "", "selectedIndex", "item", "setText", "", "(Ljava/lang/Integer;)Ljava/lang/String;", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class WalletPrivateView$initView$1 implements OnWheelViewListener<Integer> {
    final /* synthetic */ WalletPrivateView this$0;

    WalletPrivateView$initView$1(WalletPrivateView walletPrivateView) {
        this.this$0 = walletPrivateView;
    }

    public void onSelected(int i, int i2) {
        this.this$0.currentYear = i2;
        i = TimesUtils.getMonths(this.this$0.currentYear);
        if (i.size() > 0) {
            i2 = this.this$0;
            Object obj = i.get(0);
            Intrinsics.checkNotNullExpressionValue(obj, "cMonth[0]");
            i2.currentMonth = ((Number) obj).intValue();
        }
        ((WheelView) this.this$0._$_findCachedViewById(R.id.month)).setItems(i);
        ((WheelView) this.this$0._$_findCachedViewById(R.id.month)).setSeletion(0);
        i = TimesUtils.getDays(this.this$0.currentYear, this.this$0.currentMonth);
        ((WheelView) this.this$0._$_findCachedViewById(R.id.day)).setItems(i);
        if (i.size() > 0) {
            i2 = this.this$0;
            i = i.get(0);
            Intrinsics.checkNotNullExpressionValue(i, "cDays[0]");
            i2.currentDay = ((Number) i).intValue();
        }
        ((WheelView) this.this$0._$_findCachedViewById(R.id.day)).setSeletion(0);
    }

    @Nullable
    public String setText(@Nullable Integer num) {
        if (num == null) {
            return "";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(String.valueOf(num.intValue()));
        stringBuilder.append("年");
        return stringBuilder.toString();
    }
}
