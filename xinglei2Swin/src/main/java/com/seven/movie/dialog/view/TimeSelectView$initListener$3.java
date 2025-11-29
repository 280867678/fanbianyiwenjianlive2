package com.seven.movie.dialog.view;

import com.seven.movie.commonres.widget.WheelView;
import com.seven.movie.commonres.widget.WheelView.OnWheelViewListener;
import com.seven.movie.commonservice.pay.bean.rep.MinuteSelect;
import com.seven.movie.commonservice.pay.bean.rep.TimeSelect;
import com.seven.movie.dialog.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\b\u001a\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\n"}, d2 = {"com/seven/movie/dialog/view/TimeSelectView$initListener$3", "Lcom/seven/movie/commonres/widget/WheelView$OnWheelViewListener;", "Lcom/seven/movie/commonservice/pay/bean/rep/TimeSelect;", "onSelected", "", "selectedIndex", "", "item", "setText", "", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class TimeSelectView$initListener$3 implements OnWheelViewListener<TimeSelect> {
    final /* synthetic */ TimeSelectView this$0;

    TimeSelectView$initListener$3(TimeSelectView timeSelectView) {
        this.this$0 = timeSelectView;
    }

    public void onSelected(int i, @Nullable TimeSelect timeSelect) {
        List minutes;
        MinuteSelect minuteSelect;
        Integer valueOf;
        MinuteSelect minuteSelect2;
        this.this$0.setTimeSelect(timeSelect);
        Integer num = null;
        ((WheelView) this.this$0._$_findCachedViewById(R.id.wv_minute)).setItems(timeSelect != null ? timeSelect.getMinutes() : null);
        ((WheelView) this.this$0._$_findCachedViewById(R.id.wv_minute)).setSeletion(0);
        WheelView wheelView = (WheelView) this.this$0._$_findCachedViewById(R.id.wv_second);
        if (timeSelect != null) {
            minutes = timeSelect.getMinutes();
            if (minutes != null) {
                minuteSelect = (MinuteSelect) minutes.get(0);
                if (minuteSelect != null) {
                    minutes = minuteSelect.getSeconds();
                    wheelView.setItems(minutes);
                    ((WheelView) this.this$0._$_findCachedViewById(R.id.wv_second)).setSeletion(0);
                    i = this.this$0;
                    valueOf = timeSelect == null ? Integer.valueOf(timeSelect.getHour()) : null;
                    Intrinsics.checkNotNull(valueOf);
                    i.setHour(valueOf.intValue());
                    i = this.this$0;
                    if (timeSelect != null) {
                        minutes = timeSelect.getMinutes();
                        if (minutes != null) {
                            minuteSelect = (MinuteSelect) minutes.get(0);
                            if (minuteSelect != null) {
                                valueOf = minuteSelect.getMinute();
                                Intrinsics.checkNotNull(valueOf);
                                i.setMinute(valueOf.intValue());
                                i = this.this$0;
                                if (timeSelect != null) {
                                    timeSelect = timeSelect.getMinutes();
                                    if (timeSelect != null) {
                                        minuteSelect2 = (MinuteSelect) timeSelect.get(0);
                                        if (minuteSelect2 != null) {
                                            timeSelect = minuteSelect2.getSeconds();
                                            if (timeSelect != null) {
                                                num = (Integer) timeSelect.get(0);
                                            }
                                        }
                                    }
                                }
                                Intrinsics.checkNotNull(num);
                                i.setSecond(num.intValue());
                            }
                        }
                    }
                    valueOf = null;
                    Intrinsics.checkNotNull(valueOf);
                    i.setMinute(valueOf.intValue());
                    i = this.this$0;
                    if (timeSelect != null) {
                        timeSelect = timeSelect.getMinutes();
                        if (timeSelect != null) {
                            minuteSelect2 = (MinuteSelect) timeSelect.get(0);
                            if (minuteSelect2 != null) {
                                timeSelect = minuteSelect2.getSeconds();
                                if (timeSelect != null) {
                                    num = (Integer) timeSelect.get(0);
                                }
                            }
                        }
                    }
                    Intrinsics.checkNotNull(num);
                    i.setSecond(num.intValue());
                }
            }
        }
        minutes = null;
        wheelView.setItems(minutes);
        ((WheelView) this.this$0._$_findCachedViewById(R.id.wv_second)).setSeletion(0);
        i = this.this$0;
        if (timeSelect == null) {
        }
        Intrinsics.checkNotNull(valueOf);
        i.setHour(valueOf.intValue());
        i = this.this$0;
        if (timeSelect != null) {
            minutes = timeSelect.getMinutes();
            if (minutes != null) {
                minuteSelect = (MinuteSelect) minutes.get(0);
                if (minuteSelect != null) {
                    valueOf = minuteSelect.getMinute();
                    Intrinsics.checkNotNull(valueOf);
                    i.setMinute(valueOf.intValue());
                    i = this.this$0;
                    if (timeSelect != null) {
                        timeSelect = timeSelect.getMinutes();
                        if (timeSelect != null) {
                            minuteSelect2 = (MinuteSelect) timeSelect.get(0);
                            if (minuteSelect2 != null) {
                                timeSelect = minuteSelect2.getSeconds();
                                if (timeSelect != null) {
                                    num = (Integer) timeSelect.get(0);
                                }
                            }
                        }
                    }
                    Intrinsics.checkNotNull(num);
                    i.setSecond(num.intValue());
                }
            }
        }
        valueOf = null;
        Intrinsics.checkNotNull(valueOf);
        i.setMinute(valueOf.intValue());
        i = this.this$0;
        if (timeSelect != null) {
            timeSelect = timeSelect.getMinutes();
            if (timeSelect != null) {
                minuteSelect2 = (MinuteSelect) timeSelect.get(0);
                if (minuteSelect2 != null) {
                    timeSelect = minuteSelect2.getSeconds();
                    if (timeSelect != null) {
                        num = (Integer) timeSelect.get(0);
                    }
                }
            }
        }
        Intrinsics.checkNotNull(num);
        i.setSecond(num.intValue());
    }

    @NotNull
    public String setText(@Nullable TimeSelect timeSelect) {
        if ((timeSelect != null ? Integer.valueOf(timeSelect.getHour()) : null) == null) {
            return "";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(String.valueOf(timeSelect.getHour()));
        stringBuilder.append("时");
        return stringBuilder.toString();
    }
}
