package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.jess.arms.utils.DeviceUtils;
import com.lxj.xpopup.core.BottomPopupView;
import com.seven.movie.commonres.widget.WheelView;
import com.seven.movie.commonservice.dialog.service.TimeSelectListener;
import com.seven.movie.commonservice.pay.bean.rep.MinuteSelect;
import com.seven.movie.commonservice.pay.bean.rep.TimeSelect;
import com.seven.movie.dialog.C4417R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\b\u0010$\u001a\u00020\nH\u0014J\b\u0010%\u001a\u00020&H\u0014J\b\u0010'\u001a\u00020&H\u0002J\b\u0010(\u001a\u00020&H\u0002J\u0006\u0010)\u001a\u00020&J\b\u0010*\u001a\u00020+H\u0002J\b\u0010,\u001a\u00020+H\u0002J\u000e\u0010-\u001a\u00020&2\u0006\u0010\u0019\u001a\u00020\u001aR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006."}, m104d2 = {"Lcom/seven/movie/dialog/view/TimeSelectView;", "Lcom/lxj/xpopup/core/BottomPopupView;", "context", "Landroid/content/Context;", "timeSelect", "", "Lcom/seven/movie/commonservice/pay/bean/rep/TimeSelect;", "(Landroid/content/Context;Ljava/util/List;)V", "(Landroid/content/Context;)V", "hour", "", "getHour", "()I", "setHour", "(I)V", "minute", "getMinute", "setMinute", "second", "getSecond", "setSecond", "getTimeSelect", "()Lcom/seven/movie/commonservice/pay/bean/rep/TimeSelect;", "setTimeSelect", "(Lcom/seven/movie/commonservice/pay/bean/rep/TimeSelect;)V", "timeSelectListener", "Lcom/seven/movie/commonservice/dialog/service/TimeSelectListener;", "getTimeSelectListener", "()Lcom/seven/movie/commonservice/dialog/service/TimeSelectListener;", "setTimeSelectListener", "(Lcom/seven/movie/commonservice/dialog/service/TimeSelectListener;)V", "timeSelects", "getTimeSelects", "()Ljava/util/List;", "setTimeSelects", "(Ljava/util/List;)V", "getImplLayoutId", "init", "", "initListener", "initMinuteAndSecond", "initView", "isShowHour", "", "isShowMinute", "setListener", "module_dialog_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class TimeSelectView extends BottomPopupView {
    private HashMap _$_findViewCache;
    private int hour;
    private int minute;
    private int second;
    @Nullable
    private TimeSelect timeSelect;
    @Nullable
    private TimeSelectListener timeSelectListener;
    @Nullable
    private List<TimeSelect> timeSelects;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimeSelectView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final int getHour() {
        return this.hour;
    }

    public final void setHour(int i) {
        this.hour = i;
    }

    public final int getMinute() {
        return this.minute;
    }

    public final void setMinute(int i) {
        this.minute = i;
    }

    public final int getSecond() {
        return this.second;
    }

    public final void setSecond(int i) {
        this.second = i;
    }

    @Nullable
    public final TimeSelect getTimeSelect() {
        return this.timeSelect;
    }

    public final void setTimeSelect(@Nullable TimeSelect timeSelect) {
        this.timeSelect = timeSelect;
    }

    @Nullable
    public final List<TimeSelect> getTimeSelects() {
        return this.timeSelects;
    }

    public final void setTimeSelects(@Nullable List<TimeSelect> list) {
        this.timeSelects = list;
    }

    @Nullable
    public final TimeSelectListener getTimeSelectListener() {
        return this.timeSelectListener;
    }

    public final void setTimeSelectListener(@Nullable TimeSelectListener timeSelectListener) {
        this.timeSelectListener = timeSelectListener;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TimeSelectView(@NotNull Context context, @NotNull List<TimeSelect> timeSelect) {
        this(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(timeSelect, "timeSelect");
        this.timeSelects = timeSelect;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        super.init();
        List<TimeSelect> list = this.timeSelects;
        this.timeSelect = list != null ? list.get(0) : null;
        initView();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C4417R.C4424layout.m_time_select;
    }

    public final void initView() {
        int screenWidth = (int) (DeviceUtils.getScreenWidth(getContext()) / 8);
        if (isShowHour()) {
            int i = screenWidth * 2;
            ((WheelView) _$_findCachedViewById(C4417R.C4422id.wv_hour)).setWidth(i);
            ((WheelView) _$_findCachedViewById(C4417R.C4422id.wv_minute)).setWidth(i);
            ((WheelView) _$_findCachedViewById(C4417R.C4422id.wv_second)).setWidth(i);
        } else if (isShowHour() || !isShowMinute()) {
            ((WheelView) _$_findCachedViewById(C4417R.C4422id.wv_second)).setWidth(screenWidth * 6);
        } else {
            int i2 = screenWidth * 3;
            ((WheelView) _$_findCachedViewById(C4417R.C4422id.wv_minute)).setWidth(i2);
            ((WheelView) _$_findCachedViewById(C4417R.C4422id.wv_second)).setWidth(i2);
        }
        ((LinearLayout) _$_findCachedViewById(C4417R.C4422id.ll_layout)).setPadding(screenWidth, (int) DeviceUtils.dpToPixel(getContext(), 18.0f), screenWidth, (int) DeviceUtils.dpToPixel(getContext(), 48.0f));
        WheelView wv_hour = (WheelView) _$_findCachedViewById(C4417R.C4422id.wv_hour);
        Intrinsics.checkNotNullExpressionValue(wv_hour, "wv_hour");
        wv_hour.setOffset(2);
        WheelView wv_minute = (WheelView) _$_findCachedViewById(C4417R.C4422id.wv_minute);
        Intrinsics.checkNotNullExpressionValue(wv_minute, "wv_minute");
        wv_minute.setOffset(2);
        WheelView wv_second = (WheelView) _$_findCachedViewById(C4417R.C4422id.wv_second);
        Intrinsics.checkNotNullExpressionValue(wv_second, "wv_second");
        wv_second.setOffset(2);
        initListener();
        initMinuteAndSecond();
    }

    public final void setListener(@NotNull TimeSelectListener timeSelectListener) {
        Intrinsics.checkNotNullParameter(timeSelectListener, "timeSelectListener");
        this.timeSelectListener = timeSelectListener;
    }

    private final void initMinuteAndSecond() {
        TimeSelect timeSelect;
        List<MinuteSelect> minutes;
        MinuteSelect minuteSelect;
        ArrayList<Integer> seconds;
        TimeSelect timeSelect2;
        List<MinuteSelect> minutes2;
        MinuteSelect minuteSelect2;
        TimeSelect timeSelect3;
        TimeSelect timeSelect4;
        List<MinuteSelect> minutes3;
        MinuteSelect minuteSelect3;
        TimeSelect timeSelect5;
        TimeSelect timeSelect6;
        List<MinuteSelect> minutes4;
        MinuteSelect minuteSelect4;
        TimeSelect timeSelect7;
        List<MinuteSelect> minutes5;
        TimeSelect timeSelect8;
        if (this.timeSelect != null) {
            List<TimeSelect> list = this.timeSelects;
            Integer num = null;
            if ((list != null ? list.get(0) : null) != null) {
                List<TimeSelect> list2 = this.timeSelects;
                if (((list2 == null || (timeSelect8 = list2.get(0)) == null) ? null : timeSelect8.getMinutes()) != null) {
                    List<TimeSelect> list3 = this.timeSelects;
                    if (((list3 == null || (timeSelect7 = list3.get(0)) == null || (minutes5 = timeSelect7.getMinutes()) == null) ? null : minutes5.get(0)) != null) {
                        List<TimeSelect> list4 = this.timeSelects;
                        if (((list4 == null || (timeSelect6 = list4.get(0)) == null || (minutes4 = timeSelect6.getMinutes()) == null || (minuteSelect4 = minutes4.get(0)) == null) ? null : minuteSelect4.getSeconds()) != null) {
                            ((WheelView) _$_findCachedViewById(C4417R.C4422id.wv_hour)).setItems(this.timeSelects);
                            WheelView wheelView = (WheelView) _$_findCachedViewById(C4417R.C4422id.wv_minute);
                            List<TimeSelect> list5 = this.timeSelects;
                            wheelView.setItems((list5 == null || (timeSelect5 = list5.get(0)) == null) ? null : timeSelect5.getMinutes());
                            WheelView wheelView2 = (WheelView) _$_findCachedViewById(C4417R.C4422id.wv_second);
                            List<TimeSelect> list6 = this.timeSelects;
                            ArrayList<Integer> seconds2 = (list6 == null || (timeSelect4 = list6.get(0)) == null || (minutes3 = timeSelect4.getMinutes()) == null || (minuteSelect3 = minutes3.get(0)) == null) ? null : minuteSelect3.getSeconds();
                            Intrinsics.checkNotNull(seconds2);
                            wheelView2.setItems(seconds2);
                            List<TimeSelect> list7 = this.timeSelects;
                            Integer valueOf = (list7 == null || (timeSelect3 = list7.get(0)) == null) ? null : Integer.valueOf(timeSelect3.getHour());
                            Intrinsics.checkNotNull(valueOf);
                            this.hour = valueOf.intValue();
                            List<TimeSelect> list8 = this.timeSelects;
                            Integer minute = (list8 == null || (timeSelect2 = list8.get(0)) == null || (minutes2 = timeSelect2.getMinutes()) == null || (minuteSelect2 = minutes2.get(0)) == null) ? null : minuteSelect2.getMinute();
                            Intrinsics.checkNotNull(minute);
                            this.minute = minute.intValue();
                            List<TimeSelect> list9 = this.timeSelects;
                            if (!(list9 == null || (timeSelect = list9.get(0)) == null || (minutes = timeSelect.getMinutes()) == null || (minuteSelect = minutes.get(0)) == null || (seconds = minuteSelect.getSeconds()) == null)) {
                                num = seconds.get(0);
                            }
                            Intrinsics.checkNotNull(num);
                            this.second = num.intValue();
                        }
                    }
                }
            }
        }
    }

    private final boolean isShowHour() {
        List<TimeSelect> list;
        TimeSelect timeSelect;
        List<TimeSelect> list2 = this.timeSelects;
        return list2 == null || list2 == null || list2.size() != 1 || (list = this.timeSelects) == null || (timeSelect = list.get(0)) == null || timeSelect.getHour() != 0;
    }

    private final boolean isShowMinute() {
        List<TimeSelect> list;
        TimeSelect timeSelect;
        List<MinuteSelect> minutes;
        TimeSelect timeSelect2;
        List<MinuteSelect> minutes2;
        MinuteSelect minuteSelect;
        TimeSelect timeSelect3;
        List<TimeSelect> list2 = this.timeSelects;
        Integer num = null;
        if (!(((list2 == null || (timeSelect3 = list2.get(0)) == null) ? null : timeSelect3.getMinutes()) == null || (list = this.timeSelects) == null || (timeSelect = list.get(0)) == null || (minutes = timeSelect.getMinutes()) == null || minutes.size() != 1)) {
            List<TimeSelect> list3 = this.timeSelects;
            if (!(list3 == null || (timeSelect2 = list3.get(0)) == null || (minutes2 = timeSelect2.getMinutes()) == null || (minuteSelect = minutes2.get(0)) == null)) {
                num = minuteSelect.getMinute();
            }
            if (num != null && num.intValue() == 0) {
                return false;
            }
        }
        return true;
    }

    private final void initListener() {
        ((TextView) _$_findCachedViewById(C4417R.C4422id.tv_left)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.TimeSelectView$initListener$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TimeSelectView.this.dismiss();
                TimeSelectListener timeSelectListener = TimeSelectView.this.getTimeSelectListener();
                if (timeSelectListener != null) {
                    timeSelectListener.cancel();
                }
            }
        });
        ((TextView) _$_findCachedViewById(C4417R.C4422id.tv_right)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.TimeSelectView$initListener$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TimeSelectListener timeSelectListener = TimeSelectView.this.getTimeSelectListener();
                if (timeSelectListener != null) {
                    timeSelectListener.getTimer(TimeSelectView.this.getHour(), TimeSelectView.this.getMinute(), TimeSelectView.this.getSecond());
                }
                TimeSelectView.this.dismiss();
            }
        });
        WheelView wv_hour = (WheelView) _$_findCachedViewById(C4417R.C4422id.wv_hour);
        Intrinsics.checkNotNullExpressionValue(wv_hour, "wv_hour");
        wv_hour.setOnWheelViewListener(new WheelView.OnWheelViewListener<TimeSelect>() { // from class: com.seven.movie.dialog.view.TimeSelectView$initListener$3
            public void onSelected(int i, @Nullable TimeSelect timeSelect) {
                List<MinuteSelect> minutes;
                MinuteSelect minuteSelect;
                ArrayList<Integer> seconds;
                List<MinuteSelect> minutes2;
                MinuteSelect minuteSelect2;
                List<MinuteSelect> minutes3;
                MinuteSelect minuteSelect3;
                TimeSelectView.this.setTimeSelect(timeSelect);
                Integer num = null;
                ((WheelView) TimeSelectView.this._$_findCachedViewById(C4417R.C4422id.wv_minute)).setItems(timeSelect != null ? timeSelect.getMinutes() : null);
                ((WheelView) TimeSelectView.this._$_findCachedViewById(C4417R.C4422id.wv_minute)).setSeletion(0);
                ((WheelView) TimeSelectView.this._$_findCachedViewById(C4417R.C4422id.wv_second)).setItems((timeSelect == null || (minutes3 = timeSelect.getMinutes()) == null || (minuteSelect3 = minutes3.get(0)) == null) ? null : minuteSelect3.getSeconds());
                ((WheelView) TimeSelectView.this._$_findCachedViewById(C4417R.C4422id.wv_second)).setSeletion(0);
                TimeSelectView timeSelectView = TimeSelectView.this;
                Integer valueOf = timeSelect != null ? Integer.valueOf(timeSelect.getHour()) : null;
                Intrinsics.checkNotNull(valueOf);
                timeSelectView.setHour(valueOf.intValue());
                TimeSelectView timeSelectView2 = TimeSelectView.this;
                Integer minute = (timeSelect == null || (minutes2 = timeSelect.getMinutes()) == null || (minuteSelect2 = minutes2.get(0)) == null) ? null : minuteSelect2.getMinute();
                Intrinsics.checkNotNull(minute);
                timeSelectView2.setMinute(minute.intValue());
                TimeSelectView timeSelectView3 = TimeSelectView.this;
                if (!(timeSelect == null || (minutes = timeSelect.getMinutes()) == null || (minuteSelect = minutes.get(0)) == null || (seconds = minuteSelect.getSeconds()) == null)) {
                    num = seconds.get(0);
                }
                Intrinsics.checkNotNull(num);
                timeSelectView3.setSecond(num.intValue());
            }

            @NotNull
            public String setText(@Nullable TimeSelect timeSelect) {
                if ((timeSelect != null ? Integer.valueOf(timeSelect.getHour()) : null) == null) {
                    return "";
                }
                return String.valueOf(timeSelect.getHour()) + "时";
            }
        });
        WheelView wv_minute = (WheelView) _$_findCachedViewById(C4417R.C4422id.wv_minute);
        Intrinsics.checkNotNullExpressionValue(wv_minute, "wv_minute");
        wv_minute.setOnWheelViewListener(new WheelView.OnWheelViewListener<MinuteSelect>() { // from class: com.seven.movie.dialog.view.TimeSelectView$initListener$4
            public void onSelected(int i, @Nullable MinuteSelect minuteSelect) {
                ArrayList<Integer> seconds;
                WheelView wheelView = (WheelView) TimeSelectView.this._$_findCachedViewById(C4417R.C4422id.wv_second);
                Integer num = null;
                ArrayList<Integer> seconds2 = minuteSelect != null ? minuteSelect.getSeconds() : null;
                Intrinsics.checkNotNull(seconds2);
                wheelView.setItems(seconds2);
                ((WheelView) TimeSelectView.this._$_findCachedViewById(C4417R.C4422id.wv_second)).setSeletion(0);
                TimeSelectView timeSelectView = TimeSelectView.this;
                Integer minute = minuteSelect != null ? minuteSelect.getMinute() : null;
                Intrinsics.checkNotNull(minute);
                timeSelectView.setMinute(minute.intValue());
                TimeSelectView timeSelectView2 = TimeSelectView.this;
                if (!(minuteSelect == null || (seconds = minuteSelect.getSeconds()) == null)) {
                    num = seconds.get(0);
                }
                Intrinsics.checkNotNull(num);
                timeSelectView2.setSecond(num.intValue());
            }

            @NotNull
            public String setText(@Nullable MinuteSelect minuteSelect) {
                if (minuteSelect == null) {
                    return "";
                }
                return String.valueOf(minuteSelect.getMinute()) + "分";
            }
        });
        WheelView wv_second = (WheelView) _$_findCachedViewById(C4417R.C4422id.wv_second);
        Intrinsics.checkNotNullExpressionValue(wv_second, "wv_second");
        wv_second.setOnWheelViewListener(new WheelView.OnWheelViewListener<Integer>() { // from class: com.seven.movie.dialog.view.TimeSelectView$initListener$5
            public void onSelected(int i, @Nullable Integer num) {
                TimeSelectView timeSelectView = TimeSelectView.this;
                Intrinsics.checkNotNull(num);
                timeSelectView.setSecond(num.intValue());
            }

            @NotNull
            public String setText(@Nullable Integer num) {
                if (num == null) {
                    return "";
                }
                return String.valueOf(num.intValue()) + "秒";
            }
        });
        getBottomPopupContainer().setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.TimeSelectView$initListener$6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TimeSelectView.this.dismiss();
                TimeSelectListener timeSelectListener = TimeSelectView.this.getTimeSelectListener();
                if (timeSelectListener != null) {
                    timeSelectListener.cancel();
                }
            }
        });
    }
}
