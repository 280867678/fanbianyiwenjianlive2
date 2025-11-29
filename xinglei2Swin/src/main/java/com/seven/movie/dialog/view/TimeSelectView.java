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
import com.seven.movie.dialog.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\b\u0010$\u001a\u00020\nH\u0014J\b\u0010%\u001a\u00020&H\u0014J\b\u0010'\u001a\u00020&H\u0002J\b\u0010(\u001a\u00020&H\u0002J\u0006\u0010)\u001a\u00020&J\b\u0010*\u001a\u00020+H\u0002J\b\u0010,\u001a\u00020+H\u0002J\u000e\u0010-\u001a\u00020&2\u0006\u0010\u0019\u001a\u00020\u001aR\u001a\u0010\t\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006."}, d2 = {"Lcom/seven/movie/dialog/view/TimeSelectView;", "Lcom/lxj/xpopup/core/BottomPopupView;", "context", "Landroid/content/Context;", "timeSelect", "", "Lcom/seven/movie/commonservice/pay/bean/rep/TimeSelect;", "(Landroid/content/Context;Ljava/util/List;)V", "(Landroid/content/Context;)V", "hour", "", "getHour", "()I", "setHour", "(I)V", "minute", "getMinute", "setMinute", "second", "getSecond", "setSecond", "getTimeSelect", "()Lcom/seven/movie/commonservice/pay/bean/rep/TimeSelect;", "setTimeSelect", "(Lcom/seven/movie/commonservice/pay/bean/rep/TimeSelect;)V", "timeSelectListener", "Lcom/seven/movie/commonservice/dialog/service/TimeSelectListener;", "getTimeSelectListener", "()Lcom/seven/movie/commonservice/dialog/service/TimeSelectListener;", "setTimeSelectListener", "(Lcom/seven/movie/commonservice/dialog/service/TimeSelectListener;)V", "timeSelects", "getTimeSelects", "()Ljava/util/List;", "setTimeSelects", "(Ljava/util/List;)V", "getImplLayoutId", "init", "", "initListener", "initMinuteAndSecond", "initView", "isShowHour", "", "isShowMinute", "setListener", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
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
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public TimeSelectView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context);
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

    public TimeSelectView(@NotNull Context context, @NotNull List<TimeSelect> list) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "timeSelect");
        this(context);
        this.timeSelects = list;
    }

    protected void init() {
        super.init();
        List list = this.timeSelects;
        this.timeSelect = list != null ? (TimeSelect) list.get(0) : null;
        initView();
    }

    protected int getImplLayoutId() {
        return R.layout.m_time_select;
    }

    public final void initView() {
        int screenWidth = (int) (DeviceUtils.getScreenWidth(getContext()) / ((float) 8));
        int i;
        if (isShowHour()) {
            i = screenWidth * 2;
            ((WheelView) _$_findCachedViewById(R.id.wv_hour)).setWidth(i);
            ((WheelView) _$_findCachedViewById(R.id.wv_minute)).setWidth(i);
            ((WheelView) _$_findCachedViewById(R.id.wv_second)).setWidth(i);
        } else if (isShowHour() || !isShowMinute()) {
            ((WheelView) _$_findCachedViewById(R.id.wv_second)).setWidth(screenWidth * 6);
        } else {
            i = screenWidth * 3;
            ((WheelView) _$_findCachedViewById(R.id.wv_minute)).setWidth(i);
            ((WheelView) _$_findCachedViewById(R.id.wv_second)).setWidth(i);
        }
        ((LinearLayout) _$_findCachedViewById(R.id.ll_layout)).setPadding(screenWidth, (int) DeviceUtils.dpToPixel(getContext(), 18.0f), screenWidth, (int) DeviceUtils.dpToPixel(getContext(), 48.0f));
        WheelView wheelView = (WheelView) _$_findCachedViewById(R.id.wv_hour);
        Intrinsics.checkNotNullExpressionValue(wheelView, "wv_hour");
        wheelView.setOffset(2);
        wheelView = (WheelView) _$_findCachedViewById(R.id.wv_minute);
        Intrinsics.checkNotNullExpressionValue(wheelView, "wv_minute");
        wheelView.setOffset(2);
        wheelView = (WheelView) _$_findCachedViewById(R.id.wv_second);
        Intrinsics.checkNotNullExpressionValue(wheelView, "wv_second");
        wheelView.setOffset(2);
        initListener();
        initMinuteAndSecond();
    }

    public final void setListener(@NotNull TimeSelectListener timeSelectListener) {
        Intrinsics.checkNotNullParameter(timeSelectListener, "timeSelectListener");
        this.timeSelectListener = timeSelectListener;
    }

    private final void initMinuteAndSecond() {
        if (this.timeSelect != null) {
            List list = this.timeSelects;
            Integer num = null;
            if ((list != null ? (TimeSelect) list.get(0) : null) != null) {
                TimeSelect timeSelect;
                MinuteSelect minuteSelect;
                ArrayList seconds;
                WheelView wheelView;
                List list2;
                TimeSelect timeSelect2;
                MinuteSelect minuteSelect2;
                Integer valueOf;
                list = this.timeSelects;
                if (list != null) {
                    timeSelect = (TimeSelect) list.get(0);
                    if (timeSelect != null) {
                        list = timeSelect.getMinutes();
                        if (list != null) {
                            list = this.timeSelects;
                            if (list != null) {
                                timeSelect = (TimeSelect) list.get(0);
                                if (timeSelect != null) {
                                    list = timeSelect.getMinutes();
                                    if (list != null) {
                                        minuteSelect = (MinuteSelect) list.get(0);
                                        if (minuteSelect == null) {
                                            list = this.timeSelects;
                                            if (list != null) {
                                                timeSelect = (TimeSelect) list.get(0);
                                                if (timeSelect != null) {
                                                    list = timeSelect.getMinutes();
                                                    if (list != null) {
                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                        if (minuteSelect != null) {
                                                            seconds = minuteSelect.getSeconds();
                                                            if (seconds == null) {
                                                                ((WheelView) _$_findCachedViewById(R.id.wv_hour)).setItems(this.timeSelects);
                                                                wheelView = (WheelView) _$_findCachedViewById(R.id.wv_minute);
                                                                list2 = this.timeSelects;
                                                                if (list2 != null) {
                                                                    timeSelect2 = (TimeSelect) list2.get(0);
                                                                    if (timeSelect2 != null) {
                                                                        list2 = timeSelect2.getMinutes();
                                                                        wheelView.setItems(list2);
                                                                        wheelView = (WheelView) _$_findCachedViewById(R.id.wv_second);
                                                                        list2 = this.timeSelects;
                                                                        if (list2 != null) {
                                                                            timeSelect2 = (TimeSelect) list2.get(0);
                                                                            if (timeSelect2 != null) {
                                                                                list2 = timeSelect2.getMinutes();
                                                                                if (list2 != null) {
                                                                                    minuteSelect2 = (MinuteSelect) list2.get(0);
                                                                                    if (minuteSelect2 != null) {
                                                                                        list2 = minuteSelect2.getSeconds();
                                                                                        Intrinsics.checkNotNull(list2);
                                                                                        wheelView.setItems(list2);
                                                                                        list = this.timeSelects;
                                                                                        if (list != null) {
                                                                                            timeSelect = (TimeSelect) list.get(0);
                                                                                            if (timeSelect != null) {
                                                                                                valueOf = Integer.valueOf(timeSelect.getHour());
                                                                                                Intrinsics.checkNotNull(valueOf);
                                                                                                this.hour = valueOf.intValue();
                                                                                                list = this.timeSelects;
                                                                                                if (list != null) {
                                                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                                                    if (timeSelect != null) {
                                                                                                        list = timeSelect.getMinutes();
                                                                                                        if (list != null) {
                                                                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                                                                            if (minuteSelect != null) {
                                                                                                                valueOf = minuteSelect.getMinute();
                                                                                                                Intrinsics.checkNotNull(valueOf);
                                                                                                                this.minute = valueOf.intValue();
                                                                                                                list = this.timeSelects;
                                                                                                                if (list != null) {
                                                                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                                                                    if (timeSelect != null) {
                                                                                                                        list = timeSelect.getMinutes();
                                                                                                                        if (list != null) {
                                                                                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                                                                                            if (minuteSelect != null) {
                                                                                                                                seconds = minuteSelect.getSeconds();
                                                                                                                                if (seconds != null) {
                                                                                                                                    num = (Integer) seconds.get(0);
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                                Intrinsics.checkNotNull(num);
                                                                                                                this.second = num.intValue();
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                valueOf = null;
                                                                                                Intrinsics.checkNotNull(valueOf);
                                                                                                this.minute = valueOf.intValue();
                                                                                                list = this.timeSelects;
                                                                                                if (list != null) {
                                                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                                                    if (timeSelect != null) {
                                                                                                        list = timeSelect.getMinutes();
                                                                                                        if (list != null) {
                                                                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                                                                            if (minuteSelect != null) {
                                                                                                                seconds = minuteSelect.getSeconds();
                                                                                                                if (seconds != null) {
                                                                                                                    num = (Integer) seconds.get(0);
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                Intrinsics.checkNotNull(num);
                                                                                                this.second = num.intValue();
                                                                                            }
                                                                                        }
                                                                                        valueOf = null;
                                                                                        Intrinsics.checkNotNull(valueOf);
                                                                                        this.hour = valueOf.intValue();
                                                                                        list = this.timeSelects;
                                                                                        if (list != null) {
                                                                                            timeSelect = (TimeSelect) list.get(0);
                                                                                            if (timeSelect != null) {
                                                                                                list = timeSelect.getMinutes();
                                                                                                if (list != null) {
                                                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                                                    if (minuteSelect != null) {
                                                                                                        valueOf = minuteSelect.getMinute();
                                                                                                        Intrinsics.checkNotNull(valueOf);
                                                                                                        this.minute = valueOf.intValue();
                                                                                                        list = this.timeSelects;
                                                                                                        if (list != null) {
                                                                                                            timeSelect = (TimeSelect) list.get(0);
                                                                                                            if (timeSelect != null) {
                                                                                                                list = timeSelect.getMinutes();
                                                                                                                if (list != null) {
                                                                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                                                                    if (minuteSelect != null) {
                                                                                                                        seconds = minuteSelect.getSeconds();
                                                                                                                        if (seconds != null) {
                                                                                                                            num = (Integer) seconds.get(0);
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                        Intrinsics.checkNotNull(num);
                                                                                                        this.second = num.intValue();
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        valueOf = null;
                                                                                        Intrinsics.checkNotNull(valueOf);
                                                                                        this.minute = valueOf.intValue();
                                                                                        list = this.timeSelects;
                                                                                        if (list != null) {
                                                                                            timeSelect = (TimeSelect) list.get(0);
                                                                                            if (timeSelect != null) {
                                                                                                list = timeSelect.getMinutes();
                                                                                                if (list != null) {
                                                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                                                    if (minuteSelect != null) {
                                                                                                        seconds = minuteSelect.getSeconds();
                                                                                                        if (seconds != null) {
                                                                                                            num = (Integer) seconds.get(0);
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        Intrinsics.checkNotNull(num);
                                                                                        this.second = num.intValue();
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        list2 = null;
                                                                        Intrinsics.checkNotNull(list2);
                                                                        wheelView.setItems(list2);
                                                                        list = this.timeSelects;
                                                                        if (list != null) {
                                                                            timeSelect = (TimeSelect) list.get(0);
                                                                            if (timeSelect != null) {
                                                                                valueOf = Integer.valueOf(timeSelect.getHour());
                                                                                Intrinsics.checkNotNull(valueOf);
                                                                                this.hour = valueOf.intValue();
                                                                                list = this.timeSelects;
                                                                                if (list != null) {
                                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                                    if (timeSelect != null) {
                                                                                        list = timeSelect.getMinutes();
                                                                                        if (list != null) {
                                                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                                                            if (minuteSelect != null) {
                                                                                                valueOf = minuteSelect.getMinute();
                                                                                                Intrinsics.checkNotNull(valueOf);
                                                                                                this.minute = valueOf.intValue();
                                                                                                list = this.timeSelects;
                                                                                                if (list != null) {
                                                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                                                    if (timeSelect != null) {
                                                                                                        list = timeSelect.getMinutes();
                                                                                                        if (list != null) {
                                                                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                                                                            if (minuteSelect != null) {
                                                                                                                seconds = minuteSelect.getSeconds();
                                                                                                                if (seconds != null) {
                                                                                                                    num = (Integer) seconds.get(0);
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                Intrinsics.checkNotNull(num);
                                                                                                this.second = num.intValue();
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                valueOf = null;
                                                                                Intrinsics.checkNotNull(valueOf);
                                                                                this.minute = valueOf.intValue();
                                                                                list = this.timeSelects;
                                                                                if (list != null) {
                                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                                    if (timeSelect != null) {
                                                                                        list = timeSelect.getMinutes();
                                                                                        if (list != null) {
                                                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                                                            if (minuteSelect != null) {
                                                                                                seconds = minuteSelect.getSeconds();
                                                                                                if (seconds != null) {
                                                                                                    num = (Integer) seconds.get(0);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                Intrinsics.checkNotNull(num);
                                                                                this.second = num.intValue();
                                                                            }
                                                                        }
                                                                        valueOf = null;
                                                                        Intrinsics.checkNotNull(valueOf);
                                                                        this.hour = valueOf.intValue();
                                                                        list = this.timeSelects;
                                                                        if (list != null) {
                                                                            timeSelect = (TimeSelect) list.get(0);
                                                                            if (timeSelect != null) {
                                                                                list = timeSelect.getMinutes();
                                                                                if (list != null) {
                                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                                    if (minuteSelect != null) {
                                                                                        valueOf = minuteSelect.getMinute();
                                                                                        Intrinsics.checkNotNull(valueOf);
                                                                                        this.minute = valueOf.intValue();
                                                                                        list = this.timeSelects;
                                                                                        if (list != null) {
                                                                                            timeSelect = (TimeSelect) list.get(0);
                                                                                            if (timeSelect != null) {
                                                                                                list = timeSelect.getMinutes();
                                                                                                if (list != null) {
                                                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                                                    if (minuteSelect != null) {
                                                                                                        seconds = minuteSelect.getSeconds();
                                                                                                        if (seconds != null) {
                                                                                                            num = (Integer) seconds.get(0);
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        Intrinsics.checkNotNull(num);
                                                                                        this.second = num.intValue();
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        valueOf = null;
                                                                        Intrinsics.checkNotNull(valueOf);
                                                                        this.minute = valueOf.intValue();
                                                                        list = this.timeSelects;
                                                                        if (list != null) {
                                                                            timeSelect = (TimeSelect) list.get(0);
                                                                            if (timeSelect != null) {
                                                                                list = timeSelect.getMinutes();
                                                                                if (list != null) {
                                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                                    if (minuteSelect != null) {
                                                                                        seconds = minuteSelect.getSeconds();
                                                                                        if (seconds != null) {
                                                                                            num = (Integer) seconds.get(0);
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        Intrinsics.checkNotNull(num);
                                                                        this.second = num.intValue();
                                                                    }
                                                                }
                                                                list2 = null;
                                                                wheelView.setItems(list2);
                                                                wheelView = (WheelView) _$_findCachedViewById(R.id.wv_second);
                                                                list2 = this.timeSelects;
                                                                if (list2 != null) {
                                                                    timeSelect2 = (TimeSelect) list2.get(0);
                                                                    if (timeSelect2 != null) {
                                                                        list2 = timeSelect2.getMinutes();
                                                                        if (list2 != null) {
                                                                            minuteSelect2 = (MinuteSelect) list2.get(0);
                                                                            if (minuteSelect2 != null) {
                                                                                list2 = minuteSelect2.getSeconds();
                                                                                Intrinsics.checkNotNull(list2);
                                                                                wheelView.setItems(list2);
                                                                                list = this.timeSelects;
                                                                                if (list != null) {
                                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                                    if (timeSelect != null) {
                                                                                        valueOf = Integer.valueOf(timeSelect.getHour());
                                                                                        Intrinsics.checkNotNull(valueOf);
                                                                                        this.hour = valueOf.intValue();
                                                                                        list = this.timeSelects;
                                                                                        if (list != null) {
                                                                                            timeSelect = (TimeSelect) list.get(0);
                                                                                            if (timeSelect != null) {
                                                                                                list = timeSelect.getMinutes();
                                                                                                if (list != null) {
                                                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                                                    if (minuteSelect != null) {
                                                                                                        valueOf = minuteSelect.getMinute();
                                                                                                        Intrinsics.checkNotNull(valueOf);
                                                                                                        this.minute = valueOf.intValue();
                                                                                                        list = this.timeSelects;
                                                                                                        if (list != null) {
                                                                                                            timeSelect = (TimeSelect) list.get(0);
                                                                                                            if (timeSelect != null) {
                                                                                                                list = timeSelect.getMinutes();
                                                                                                                if (list != null) {
                                                                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                                                                    if (minuteSelect != null) {
                                                                                                                        seconds = minuteSelect.getSeconds();
                                                                                                                        if (seconds != null) {
                                                                                                                            num = (Integer) seconds.get(0);
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                        Intrinsics.checkNotNull(num);
                                                                                                        this.second = num.intValue();
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        valueOf = null;
                                                                                        Intrinsics.checkNotNull(valueOf);
                                                                                        this.minute = valueOf.intValue();
                                                                                        list = this.timeSelects;
                                                                                        if (list != null) {
                                                                                            timeSelect = (TimeSelect) list.get(0);
                                                                                            if (timeSelect != null) {
                                                                                                list = timeSelect.getMinutes();
                                                                                                if (list != null) {
                                                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                                                    if (minuteSelect != null) {
                                                                                                        seconds = minuteSelect.getSeconds();
                                                                                                        if (seconds != null) {
                                                                                                            num = (Integer) seconds.get(0);
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        Intrinsics.checkNotNull(num);
                                                                                        this.second = num.intValue();
                                                                                    }
                                                                                }
                                                                                valueOf = null;
                                                                                Intrinsics.checkNotNull(valueOf);
                                                                                this.hour = valueOf.intValue();
                                                                                list = this.timeSelects;
                                                                                if (list != null) {
                                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                                    if (timeSelect != null) {
                                                                                        list = timeSelect.getMinutes();
                                                                                        if (list != null) {
                                                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                                                            if (minuteSelect != null) {
                                                                                                valueOf = minuteSelect.getMinute();
                                                                                                Intrinsics.checkNotNull(valueOf);
                                                                                                this.minute = valueOf.intValue();
                                                                                                list = this.timeSelects;
                                                                                                if (list != null) {
                                                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                                                    if (timeSelect != null) {
                                                                                                        list = timeSelect.getMinutes();
                                                                                                        if (list != null) {
                                                                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                                                                            if (minuteSelect != null) {
                                                                                                                seconds = minuteSelect.getSeconds();
                                                                                                                if (seconds != null) {
                                                                                                                    num = (Integer) seconds.get(0);
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                Intrinsics.checkNotNull(num);
                                                                                                this.second = num.intValue();
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                valueOf = null;
                                                                                Intrinsics.checkNotNull(valueOf);
                                                                                this.minute = valueOf.intValue();
                                                                                list = this.timeSelects;
                                                                                if (list != null) {
                                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                                    if (timeSelect != null) {
                                                                                        list = timeSelect.getMinutes();
                                                                                        if (list != null) {
                                                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                                                            if (minuteSelect != null) {
                                                                                                seconds = minuteSelect.getSeconds();
                                                                                                if (seconds != null) {
                                                                                                    num = (Integer) seconds.get(0);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                Intrinsics.checkNotNull(num);
                                                                                this.second = num.intValue();
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                list2 = null;
                                                                Intrinsics.checkNotNull(list2);
                                                                wheelView.setItems(list2);
                                                                list = this.timeSelects;
                                                                if (list != null) {
                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                    if (timeSelect != null) {
                                                                        valueOf = Integer.valueOf(timeSelect.getHour());
                                                                        Intrinsics.checkNotNull(valueOf);
                                                                        this.hour = valueOf.intValue();
                                                                        list = this.timeSelects;
                                                                        if (list != null) {
                                                                            timeSelect = (TimeSelect) list.get(0);
                                                                            if (timeSelect != null) {
                                                                                list = timeSelect.getMinutes();
                                                                                if (list != null) {
                                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                                    if (minuteSelect != null) {
                                                                                        valueOf = minuteSelect.getMinute();
                                                                                        Intrinsics.checkNotNull(valueOf);
                                                                                        this.minute = valueOf.intValue();
                                                                                        list = this.timeSelects;
                                                                                        if (list != null) {
                                                                                            timeSelect = (TimeSelect) list.get(0);
                                                                                            if (timeSelect != null) {
                                                                                                list = timeSelect.getMinutes();
                                                                                                if (list != null) {
                                                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                                                    if (minuteSelect != null) {
                                                                                                        seconds = minuteSelect.getSeconds();
                                                                                                        if (seconds != null) {
                                                                                                            num = (Integer) seconds.get(0);
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        Intrinsics.checkNotNull(num);
                                                                                        this.second = num.intValue();
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        valueOf = null;
                                                                        Intrinsics.checkNotNull(valueOf);
                                                                        this.minute = valueOf.intValue();
                                                                        list = this.timeSelects;
                                                                        if (list != null) {
                                                                            timeSelect = (TimeSelect) list.get(0);
                                                                            if (timeSelect != null) {
                                                                                list = timeSelect.getMinutes();
                                                                                if (list != null) {
                                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                                    if (minuteSelect != null) {
                                                                                        seconds = minuteSelect.getSeconds();
                                                                                        if (seconds != null) {
                                                                                            num = (Integer) seconds.get(0);
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        Intrinsics.checkNotNull(num);
                                                                        this.second = num.intValue();
                                                                    }
                                                                }
                                                                valueOf = null;
                                                                Intrinsics.checkNotNull(valueOf);
                                                                this.hour = valueOf.intValue();
                                                                list = this.timeSelects;
                                                                if (list != null) {
                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                    if (timeSelect != null) {
                                                                        list = timeSelect.getMinutes();
                                                                        if (list != null) {
                                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                                            if (minuteSelect != null) {
                                                                                valueOf = minuteSelect.getMinute();
                                                                                Intrinsics.checkNotNull(valueOf);
                                                                                this.minute = valueOf.intValue();
                                                                                list = this.timeSelects;
                                                                                if (list != null) {
                                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                                    if (timeSelect != null) {
                                                                                        list = timeSelect.getMinutes();
                                                                                        if (list != null) {
                                                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                                                            if (minuteSelect != null) {
                                                                                                seconds = minuteSelect.getSeconds();
                                                                                                if (seconds != null) {
                                                                                                    num = (Integer) seconds.get(0);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                Intrinsics.checkNotNull(num);
                                                                                this.second = num.intValue();
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                valueOf = null;
                                                                Intrinsics.checkNotNull(valueOf);
                                                                this.minute = valueOf.intValue();
                                                                list = this.timeSelects;
                                                                if (list != null) {
                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                    if (timeSelect != null) {
                                                                        list = timeSelect.getMinutes();
                                                                        if (list != null) {
                                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                                            if (minuteSelect != null) {
                                                                                seconds = minuteSelect.getSeconds();
                                                                                if (seconds != null) {
                                                                                    num = (Integer) seconds.get(0);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                Intrinsics.checkNotNull(num);
                                                                this.second = num.intValue();
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            seconds = null;
                                            if (seconds == null) {
                                                ((WheelView) _$_findCachedViewById(R.id.wv_hour)).setItems(this.timeSelects);
                                                wheelView = (WheelView) _$_findCachedViewById(R.id.wv_minute);
                                                list2 = this.timeSelects;
                                                if (list2 != null) {
                                                    timeSelect2 = (TimeSelect) list2.get(0);
                                                    if (timeSelect2 != null) {
                                                        list2 = timeSelect2.getMinutes();
                                                        wheelView.setItems(list2);
                                                        wheelView = (WheelView) _$_findCachedViewById(R.id.wv_second);
                                                        list2 = this.timeSelects;
                                                        if (list2 != null) {
                                                            timeSelect2 = (TimeSelect) list2.get(0);
                                                            if (timeSelect2 != null) {
                                                                list2 = timeSelect2.getMinutes();
                                                                if (list2 != null) {
                                                                    minuteSelect2 = (MinuteSelect) list2.get(0);
                                                                    if (minuteSelect2 != null) {
                                                                        list2 = minuteSelect2.getSeconds();
                                                                        Intrinsics.checkNotNull(list2);
                                                                        wheelView.setItems(list2);
                                                                        list = this.timeSelects;
                                                                        if (list != null) {
                                                                            timeSelect = (TimeSelect) list.get(0);
                                                                            if (timeSelect != null) {
                                                                                valueOf = Integer.valueOf(timeSelect.getHour());
                                                                                Intrinsics.checkNotNull(valueOf);
                                                                                this.hour = valueOf.intValue();
                                                                                list = this.timeSelects;
                                                                                if (list != null) {
                                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                                    if (timeSelect != null) {
                                                                                        list = timeSelect.getMinutes();
                                                                                        if (list != null) {
                                                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                                                            if (minuteSelect != null) {
                                                                                                valueOf = minuteSelect.getMinute();
                                                                                                Intrinsics.checkNotNull(valueOf);
                                                                                                this.minute = valueOf.intValue();
                                                                                                list = this.timeSelects;
                                                                                                if (list != null) {
                                                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                                                    if (timeSelect != null) {
                                                                                                        list = timeSelect.getMinutes();
                                                                                                        if (list != null) {
                                                                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                                                                            if (minuteSelect != null) {
                                                                                                                seconds = minuteSelect.getSeconds();
                                                                                                                if (seconds != null) {
                                                                                                                    num = (Integer) seconds.get(0);
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                Intrinsics.checkNotNull(num);
                                                                                                this.second = num.intValue();
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                valueOf = null;
                                                                                Intrinsics.checkNotNull(valueOf);
                                                                                this.minute = valueOf.intValue();
                                                                                list = this.timeSelects;
                                                                                if (list != null) {
                                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                                    if (timeSelect != null) {
                                                                                        list = timeSelect.getMinutes();
                                                                                        if (list != null) {
                                                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                                                            if (minuteSelect != null) {
                                                                                                seconds = minuteSelect.getSeconds();
                                                                                                if (seconds != null) {
                                                                                                    num = (Integer) seconds.get(0);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                Intrinsics.checkNotNull(num);
                                                                                this.second = num.intValue();
                                                                            }
                                                                        }
                                                                        valueOf = null;
                                                                        Intrinsics.checkNotNull(valueOf);
                                                                        this.hour = valueOf.intValue();
                                                                        list = this.timeSelects;
                                                                        if (list != null) {
                                                                            timeSelect = (TimeSelect) list.get(0);
                                                                            if (timeSelect != null) {
                                                                                list = timeSelect.getMinutes();
                                                                                if (list != null) {
                                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                                    if (minuteSelect != null) {
                                                                                        valueOf = minuteSelect.getMinute();
                                                                                        Intrinsics.checkNotNull(valueOf);
                                                                                        this.minute = valueOf.intValue();
                                                                                        list = this.timeSelects;
                                                                                        if (list != null) {
                                                                                            timeSelect = (TimeSelect) list.get(0);
                                                                                            if (timeSelect != null) {
                                                                                                list = timeSelect.getMinutes();
                                                                                                if (list != null) {
                                                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                                                    if (minuteSelect != null) {
                                                                                                        seconds = minuteSelect.getSeconds();
                                                                                                        if (seconds != null) {
                                                                                                            num = (Integer) seconds.get(0);
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        Intrinsics.checkNotNull(num);
                                                                                        this.second = num.intValue();
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        valueOf = null;
                                                                        Intrinsics.checkNotNull(valueOf);
                                                                        this.minute = valueOf.intValue();
                                                                        list = this.timeSelects;
                                                                        if (list != null) {
                                                                            timeSelect = (TimeSelect) list.get(0);
                                                                            if (timeSelect != null) {
                                                                                list = timeSelect.getMinutes();
                                                                                if (list != null) {
                                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                                    if (minuteSelect != null) {
                                                                                        seconds = minuteSelect.getSeconds();
                                                                                        if (seconds != null) {
                                                                                            num = (Integer) seconds.get(0);
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        Intrinsics.checkNotNull(num);
                                                                        this.second = num.intValue();
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        list2 = null;
                                                        Intrinsics.checkNotNull(list2);
                                                        wheelView.setItems(list2);
                                                        list = this.timeSelects;
                                                        if (list != null) {
                                                            timeSelect = (TimeSelect) list.get(0);
                                                            if (timeSelect != null) {
                                                                valueOf = Integer.valueOf(timeSelect.getHour());
                                                                Intrinsics.checkNotNull(valueOf);
                                                                this.hour = valueOf.intValue();
                                                                list = this.timeSelects;
                                                                if (list != null) {
                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                    if (timeSelect != null) {
                                                                        list = timeSelect.getMinutes();
                                                                        if (list != null) {
                                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                                            if (minuteSelect != null) {
                                                                                valueOf = minuteSelect.getMinute();
                                                                                Intrinsics.checkNotNull(valueOf);
                                                                                this.minute = valueOf.intValue();
                                                                                list = this.timeSelects;
                                                                                if (list != null) {
                                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                                    if (timeSelect != null) {
                                                                                        list = timeSelect.getMinutes();
                                                                                        if (list != null) {
                                                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                                                            if (minuteSelect != null) {
                                                                                                seconds = minuteSelect.getSeconds();
                                                                                                if (seconds != null) {
                                                                                                    num = (Integer) seconds.get(0);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                Intrinsics.checkNotNull(num);
                                                                                this.second = num.intValue();
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                valueOf = null;
                                                                Intrinsics.checkNotNull(valueOf);
                                                                this.minute = valueOf.intValue();
                                                                list = this.timeSelects;
                                                                if (list != null) {
                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                    if (timeSelect != null) {
                                                                        list = timeSelect.getMinutes();
                                                                        if (list != null) {
                                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                                            if (minuteSelect != null) {
                                                                                seconds = minuteSelect.getSeconds();
                                                                                if (seconds != null) {
                                                                                    num = (Integer) seconds.get(0);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                Intrinsics.checkNotNull(num);
                                                                this.second = num.intValue();
                                                            }
                                                        }
                                                        valueOf = null;
                                                        Intrinsics.checkNotNull(valueOf);
                                                        this.hour = valueOf.intValue();
                                                        list = this.timeSelects;
                                                        if (list != null) {
                                                            timeSelect = (TimeSelect) list.get(0);
                                                            if (timeSelect != null) {
                                                                list = timeSelect.getMinutes();
                                                                if (list != null) {
                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                    if (minuteSelect != null) {
                                                                        valueOf = minuteSelect.getMinute();
                                                                        Intrinsics.checkNotNull(valueOf);
                                                                        this.minute = valueOf.intValue();
                                                                        list = this.timeSelects;
                                                                        if (list != null) {
                                                                            timeSelect = (TimeSelect) list.get(0);
                                                                            if (timeSelect != null) {
                                                                                list = timeSelect.getMinutes();
                                                                                if (list != null) {
                                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                                    if (minuteSelect != null) {
                                                                                        seconds = minuteSelect.getSeconds();
                                                                                        if (seconds != null) {
                                                                                            num = (Integer) seconds.get(0);
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        Intrinsics.checkNotNull(num);
                                                                        this.second = num.intValue();
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        valueOf = null;
                                                        Intrinsics.checkNotNull(valueOf);
                                                        this.minute = valueOf.intValue();
                                                        list = this.timeSelects;
                                                        if (list != null) {
                                                            timeSelect = (TimeSelect) list.get(0);
                                                            if (timeSelect != null) {
                                                                list = timeSelect.getMinutes();
                                                                if (list != null) {
                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                    if (minuteSelect != null) {
                                                                        seconds = minuteSelect.getSeconds();
                                                                        if (seconds != null) {
                                                                            num = (Integer) seconds.get(0);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        Intrinsics.checkNotNull(num);
                                                        this.second = num.intValue();
                                                    }
                                                }
                                                list2 = null;
                                                wheelView.setItems(list2);
                                                wheelView = (WheelView) _$_findCachedViewById(R.id.wv_second);
                                                list2 = this.timeSelects;
                                                if (list2 != null) {
                                                    timeSelect2 = (TimeSelect) list2.get(0);
                                                    if (timeSelect2 != null) {
                                                        list2 = timeSelect2.getMinutes();
                                                        if (list2 != null) {
                                                            minuteSelect2 = (MinuteSelect) list2.get(0);
                                                            if (minuteSelect2 != null) {
                                                                list2 = minuteSelect2.getSeconds();
                                                                Intrinsics.checkNotNull(list2);
                                                                wheelView.setItems(list2);
                                                                list = this.timeSelects;
                                                                if (list != null) {
                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                    if (timeSelect != null) {
                                                                        valueOf = Integer.valueOf(timeSelect.getHour());
                                                                        Intrinsics.checkNotNull(valueOf);
                                                                        this.hour = valueOf.intValue();
                                                                        list = this.timeSelects;
                                                                        if (list != null) {
                                                                            timeSelect = (TimeSelect) list.get(0);
                                                                            if (timeSelect != null) {
                                                                                list = timeSelect.getMinutes();
                                                                                if (list != null) {
                                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                                    if (minuteSelect != null) {
                                                                                        valueOf = minuteSelect.getMinute();
                                                                                        Intrinsics.checkNotNull(valueOf);
                                                                                        this.minute = valueOf.intValue();
                                                                                        list = this.timeSelects;
                                                                                        if (list != null) {
                                                                                            timeSelect = (TimeSelect) list.get(0);
                                                                                            if (timeSelect != null) {
                                                                                                list = timeSelect.getMinutes();
                                                                                                if (list != null) {
                                                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                                                    if (minuteSelect != null) {
                                                                                                        seconds = minuteSelect.getSeconds();
                                                                                                        if (seconds != null) {
                                                                                                            num = (Integer) seconds.get(0);
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        Intrinsics.checkNotNull(num);
                                                                                        this.second = num.intValue();
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        valueOf = null;
                                                                        Intrinsics.checkNotNull(valueOf);
                                                                        this.minute = valueOf.intValue();
                                                                        list = this.timeSelects;
                                                                        if (list != null) {
                                                                            timeSelect = (TimeSelect) list.get(0);
                                                                            if (timeSelect != null) {
                                                                                list = timeSelect.getMinutes();
                                                                                if (list != null) {
                                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                                    if (minuteSelect != null) {
                                                                                        seconds = minuteSelect.getSeconds();
                                                                                        if (seconds != null) {
                                                                                            num = (Integer) seconds.get(0);
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        Intrinsics.checkNotNull(num);
                                                                        this.second = num.intValue();
                                                                    }
                                                                }
                                                                valueOf = null;
                                                                Intrinsics.checkNotNull(valueOf);
                                                                this.hour = valueOf.intValue();
                                                                list = this.timeSelects;
                                                                if (list != null) {
                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                    if (timeSelect != null) {
                                                                        list = timeSelect.getMinutes();
                                                                        if (list != null) {
                                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                                            if (minuteSelect != null) {
                                                                                valueOf = minuteSelect.getMinute();
                                                                                Intrinsics.checkNotNull(valueOf);
                                                                                this.minute = valueOf.intValue();
                                                                                list = this.timeSelects;
                                                                                if (list != null) {
                                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                                    if (timeSelect != null) {
                                                                                        list = timeSelect.getMinutes();
                                                                                        if (list != null) {
                                                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                                                            if (minuteSelect != null) {
                                                                                                seconds = minuteSelect.getSeconds();
                                                                                                if (seconds != null) {
                                                                                                    num = (Integer) seconds.get(0);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                Intrinsics.checkNotNull(num);
                                                                                this.second = num.intValue();
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                valueOf = null;
                                                                Intrinsics.checkNotNull(valueOf);
                                                                this.minute = valueOf.intValue();
                                                                list = this.timeSelects;
                                                                if (list != null) {
                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                    if (timeSelect != null) {
                                                                        list = timeSelect.getMinutes();
                                                                        if (list != null) {
                                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                                            if (minuteSelect != null) {
                                                                                seconds = minuteSelect.getSeconds();
                                                                                if (seconds != null) {
                                                                                    num = (Integer) seconds.get(0);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                Intrinsics.checkNotNull(num);
                                                                this.second = num.intValue();
                                                            }
                                                        }
                                                    }
                                                }
                                                list2 = null;
                                                Intrinsics.checkNotNull(list2);
                                                wheelView.setItems(list2);
                                                list = this.timeSelects;
                                                if (list != null) {
                                                    timeSelect = (TimeSelect) list.get(0);
                                                    if (timeSelect != null) {
                                                        valueOf = Integer.valueOf(timeSelect.getHour());
                                                        Intrinsics.checkNotNull(valueOf);
                                                        this.hour = valueOf.intValue();
                                                        list = this.timeSelects;
                                                        if (list != null) {
                                                            timeSelect = (TimeSelect) list.get(0);
                                                            if (timeSelect != null) {
                                                                list = timeSelect.getMinutes();
                                                                if (list != null) {
                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                    if (minuteSelect != null) {
                                                                        valueOf = minuteSelect.getMinute();
                                                                        Intrinsics.checkNotNull(valueOf);
                                                                        this.minute = valueOf.intValue();
                                                                        list = this.timeSelects;
                                                                        if (list != null) {
                                                                            timeSelect = (TimeSelect) list.get(0);
                                                                            if (timeSelect != null) {
                                                                                list = timeSelect.getMinutes();
                                                                                if (list != null) {
                                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                                    if (minuteSelect != null) {
                                                                                        seconds = minuteSelect.getSeconds();
                                                                                        if (seconds != null) {
                                                                                            num = (Integer) seconds.get(0);
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        Intrinsics.checkNotNull(num);
                                                                        this.second = num.intValue();
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        valueOf = null;
                                                        Intrinsics.checkNotNull(valueOf);
                                                        this.minute = valueOf.intValue();
                                                        list = this.timeSelects;
                                                        if (list != null) {
                                                            timeSelect = (TimeSelect) list.get(0);
                                                            if (timeSelect != null) {
                                                                list = timeSelect.getMinutes();
                                                                if (list != null) {
                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                    if (minuteSelect != null) {
                                                                        seconds = minuteSelect.getSeconds();
                                                                        if (seconds != null) {
                                                                            num = (Integer) seconds.get(0);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        Intrinsics.checkNotNull(num);
                                                        this.second = num.intValue();
                                                    }
                                                }
                                                valueOf = null;
                                                Intrinsics.checkNotNull(valueOf);
                                                this.hour = valueOf.intValue();
                                                list = this.timeSelects;
                                                if (list != null) {
                                                    timeSelect = (TimeSelect) list.get(0);
                                                    if (timeSelect != null) {
                                                        list = timeSelect.getMinutes();
                                                        if (list != null) {
                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                            if (minuteSelect != null) {
                                                                valueOf = minuteSelect.getMinute();
                                                                Intrinsics.checkNotNull(valueOf);
                                                                this.minute = valueOf.intValue();
                                                                list = this.timeSelects;
                                                                if (list != null) {
                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                    if (timeSelect != null) {
                                                                        list = timeSelect.getMinutes();
                                                                        if (list != null) {
                                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                                            if (minuteSelect != null) {
                                                                                seconds = minuteSelect.getSeconds();
                                                                                if (seconds != null) {
                                                                                    num = (Integer) seconds.get(0);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                Intrinsics.checkNotNull(num);
                                                                this.second = num.intValue();
                                                            }
                                                        }
                                                    }
                                                }
                                                valueOf = null;
                                                Intrinsics.checkNotNull(valueOf);
                                                this.minute = valueOf.intValue();
                                                list = this.timeSelects;
                                                if (list != null) {
                                                    timeSelect = (TimeSelect) list.get(0);
                                                    if (timeSelect != null) {
                                                        list = timeSelect.getMinutes();
                                                        if (list != null) {
                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                            if (minuteSelect != null) {
                                                                seconds = minuteSelect.getSeconds();
                                                                if (seconds != null) {
                                                                    num = (Integer) seconds.get(0);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                Intrinsics.checkNotNull(num);
                                                this.second = num.intValue();
                                            }
                                        }
                                    }
                                }
                            }
                            minuteSelect = null;
                            if (minuteSelect == null) {
                                list = this.timeSelects;
                                if (list != null) {
                                    timeSelect = (TimeSelect) list.get(0);
                                    if (timeSelect != null) {
                                        list = timeSelect.getMinutes();
                                        if (list != null) {
                                            minuteSelect = (MinuteSelect) list.get(0);
                                            if (minuteSelect != null) {
                                                seconds = minuteSelect.getSeconds();
                                                if (seconds == null) {
                                                    ((WheelView) _$_findCachedViewById(R.id.wv_hour)).setItems(this.timeSelects);
                                                    wheelView = (WheelView) _$_findCachedViewById(R.id.wv_minute);
                                                    list2 = this.timeSelects;
                                                    if (list2 != null) {
                                                        timeSelect2 = (TimeSelect) list2.get(0);
                                                        if (timeSelect2 != null) {
                                                            list2 = timeSelect2.getMinutes();
                                                            wheelView.setItems(list2);
                                                            wheelView = (WheelView) _$_findCachedViewById(R.id.wv_second);
                                                            list2 = this.timeSelects;
                                                            if (list2 != null) {
                                                                timeSelect2 = (TimeSelect) list2.get(0);
                                                                if (timeSelect2 != null) {
                                                                    list2 = timeSelect2.getMinutes();
                                                                    if (list2 != null) {
                                                                        minuteSelect2 = (MinuteSelect) list2.get(0);
                                                                        if (minuteSelect2 != null) {
                                                                            list2 = minuteSelect2.getSeconds();
                                                                            Intrinsics.checkNotNull(list2);
                                                                            wheelView.setItems(list2);
                                                                            list = this.timeSelects;
                                                                            if (list != null) {
                                                                                timeSelect = (TimeSelect) list.get(0);
                                                                                if (timeSelect != null) {
                                                                                    valueOf = Integer.valueOf(timeSelect.getHour());
                                                                                    Intrinsics.checkNotNull(valueOf);
                                                                                    this.hour = valueOf.intValue();
                                                                                    list = this.timeSelects;
                                                                                    if (list != null) {
                                                                                        timeSelect = (TimeSelect) list.get(0);
                                                                                        if (timeSelect != null) {
                                                                                            list = timeSelect.getMinutes();
                                                                                            if (list != null) {
                                                                                                minuteSelect = (MinuteSelect) list.get(0);
                                                                                                if (minuteSelect != null) {
                                                                                                    valueOf = minuteSelect.getMinute();
                                                                                                    Intrinsics.checkNotNull(valueOf);
                                                                                                    this.minute = valueOf.intValue();
                                                                                                    list = this.timeSelects;
                                                                                                    if (list != null) {
                                                                                                        timeSelect = (TimeSelect) list.get(0);
                                                                                                        if (timeSelect != null) {
                                                                                                            list = timeSelect.getMinutes();
                                                                                                            if (list != null) {
                                                                                                                minuteSelect = (MinuteSelect) list.get(0);
                                                                                                                if (minuteSelect != null) {
                                                                                                                    seconds = minuteSelect.getSeconds();
                                                                                                                    if (seconds != null) {
                                                                                                                        num = (Integer) seconds.get(0);
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                    Intrinsics.checkNotNull(num);
                                                                                                    this.second = num.intValue();
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    valueOf = null;
                                                                                    Intrinsics.checkNotNull(valueOf);
                                                                                    this.minute = valueOf.intValue();
                                                                                    list = this.timeSelects;
                                                                                    if (list != null) {
                                                                                        timeSelect = (TimeSelect) list.get(0);
                                                                                        if (timeSelect != null) {
                                                                                            list = timeSelect.getMinutes();
                                                                                            if (list != null) {
                                                                                                minuteSelect = (MinuteSelect) list.get(0);
                                                                                                if (minuteSelect != null) {
                                                                                                    seconds = minuteSelect.getSeconds();
                                                                                                    if (seconds != null) {
                                                                                                        num = (Integer) seconds.get(0);
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    Intrinsics.checkNotNull(num);
                                                                                    this.second = num.intValue();
                                                                                }
                                                                            }
                                                                            valueOf = null;
                                                                            Intrinsics.checkNotNull(valueOf);
                                                                            this.hour = valueOf.intValue();
                                                                            list = this.timeSelects;
                                                                            if (list != null) {
                                                                                timeSelect = (TimeSelect) list.get(0);
                                                                                if (timeSelect != null) {
                                                                                    list = timeSelect.getMinutes();
                                                                                    if (list != null) {
                                                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                                                        if (minuteSelect != null) {
                                                                                            valueOf = minuteSelect.getMinute();
                                                                                            Intrinsics.checkNotNull(valueOf);
                                                                                            this.minute = valueOf.intValue();
                                                                                            list = this.timeSelects;
                                                                                            if (list != null) {
                                                                                                timeSelect = (TimeSelect) list.get(0);
                                                                                                if (timeSelect != null) {
                                                                                                    list = timeSelect.getMinutes();
                                                                                                    if (list != null) {
                                                                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                                                                        if (minuteSelect != null) {
                                                                                                            seconds = minuteSelect.getSeconds();
                                                                                                            if (seconds != null) {
                                                                                                                num = (Integer) seconds.get(0);
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            Intrinsics.checkNotNull(num);
                                                                                            this.second = num.intValue();
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            valueOf = null;
                                                                            Intrinsics.checkNotNull(valueOf);
                                                                            this.minute = valueOf.intValue();
                                                                            list = this.timeSelects;
                                                                            if (list != null) {
                                                                                timeSelect = (TimeSelect) list.get(0);
                                                                                if (timeSelect != null) {
                                                                                    list = timeSelect.getMinutes();
                                                                                    if (list != null) {
                                                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                                                        if (minuteSelect != null) {
                                                                                            seconds = minuteSelect.getSeconds();
                                                                                            if (seconds != null) {
                                                                                                num = (Integer) seconds.get(0);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            Intrinsics.checkNotNull(num);
                                                                            this.second = num.intValue();
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            list2 = null;
                                                            Intrinsics.checkNotNull(list2);
                                                            wheelView.setItems(list2);
                                                            list = this.timeSelects;
                                                            if (list != null) {
                                                                timeSelect = (TimeSelect) list.get(0);
                                                                if (timeSelect != null) {
                                                                    valueOf = Integer.valueOf(timeSelect.getHour());
                                                                    Intrinsics.checkNotNull(valueOf);
                                                                    this.hour = valueOf.intValue();
                                                                    list = this.timeSelects;
                                                                    if (list != null) {
                                                                        timeSelect = (TimeSelect) list.get(0);
                                                                        if (timeSelect != null) {
                                                                            list = timeSelect.getMinutes();
                                                                            if (list != null) {
                                                                                minuteSelect = (MinuteSelect) list.get(0);
                                                                                if (minuteSelect != null) {
                                                                                    valueOf = minuteSelect.getMinute();
                                                                                    Intrinsics.checkNotNull(valueOf);
                                                                                    this.minute = valueOf.intValue();
                                                                                    list = this.timeSelects;
                                                                                    if (list != null) {
                                                                                        timeSelect = (TimeSelect) list.get(0);
                                                                                        if (timeSelect != null) {
                                                                                            list = timeSelect.getMinutes();
                                                                                            if (list != null) {
                                                                                                minuteSelect = (MinuteSelect) list.get(0);
                                                                                                if (minuteSelect != null) {
                                                                                                    seconds = minuteSelect.getSeconds();
                                                                                                    if (seconds != null) {
                                                                                                        num = (Integer) seconds.get(0);
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    Intrinsics.checkNotNull(num);
                                                                                    this.second = num.intValue();
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    valueOf = null;
                                                                    Intrinsics.checkNotNull(valueOf);
                                                                    this.minute = valueOf.intValue();
                                                                    list = this.timeSelects;
                                                                    if (list != null) {
                                                                        timeSelect = (TimeSelect) list.get(0);
                                                                        if (timeSelect != null) {
                                                                            list = timeSelect.getMinutes();
                                                                            if (list != null) {
                                                                                minuteSelect = (MinuteSelect) list.get(0);
                                                                                if (minuteSelect != null) {
                                                                                    seconds = minuteSelect.getSeconds();
                                                                                    if (seconds != null) {
                                                                                        num = (Integer) seconds.get(0);
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    Intrinsics.checkNotNull(num);
                                                                    this.second = num.intValue();
                                                                }
                                                            }
                                                            valueOf = null;
                                                            Intrinsics.checkNotNull(valueOf);
                                                            this.hour = valueOf.intValue();
                                                            list = this.timeSelects;
                                                            if (list != null) {
                                                                timeSelect = (TimeSelect) list.get(0);
                                                                if (timeSelect != null) {
                                                                    list = timeSelect.getMinutes();
                                                                    if (list != null) {
                                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                                        if (minuteSelect != null) {
                                                                            valueOf = minuteSelect.getMinute();
                                                                            Intrinsics.checkNotNull(valueOf);
                                                                            this.minute = valueOf.intValue();
                                                                            list = this.timeSelects;
                                                                            if (list != null) {
                                                                                timeSelect = (TimeSelect) list.get(0);
                                                                                if (timeSelect != null) {
                                                                                    list = timeSelect.getMinutes();
                                                                                    if (list != null) {
                                                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                                                        if (minuteSelect != null) {
                                                                                            seconds = minuteSelect.getSeconds();
                                                                                            if (seconds != null) {
                                                                                                num = (Integer) seconds.get(0);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            Intrinsics.checkNotNull(num);
                                                                            this.second = num.intValue();
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            valueOf = null;
                                                            Intrinsics.checkNotNull(valueOf);
                                                            this.minute = valueOf.intValue();
                                                            list = this.timeSelects;
                                                            if (list != null) {
                                                                timeSelect = (TimeSelect) list.get(0);
                                                                if (timeSelect != null) {
                                                                    list = timeSelect.getMinutes();
                                                                    if (list != null) {
                                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                                        if (minuteSelect != null) {
                                                                            seconds = minuteSelect.getSeconds();
                                                                            if (seconds != null) {
                                                                                num = (Integer) seconds.get(0);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            Intrinsics.checkNotNull(num);
                                                            this.second = num.intValue();
                                                        }
                                                    }
                                                    list2 = null;
                                                    wheelView.setItems(list2);
                                                    wheelView = (WheelView) _$_findCachedViewById(R.id.wv_second);
                                                    list2 = this.timeSelects;
                                                    if (list2 != null) {
                                                        timeSelect2 = (TimeSelect) list2.get(0);
                                                        if (timeSelect2 != null) {
                                                            list2 = timeSelect2.getMinutes();
                                                            if (list2 != null) {
                                                                minuteSelect2 = (MinuteSelect) list2.get(0);
                                                                if (minuteSelect2 != null) {
                                                                    list2 = minuteSelect2.getSeconds();
                                                                    Intrinsics.checkNotNull(list2);
                                                                    wheelView.setItems(list2);
                                                                    list = this.timeSelects;
                                                                    if (list != null) {
                                                                        timeSelect = (TimeSelect) list.get(0);
                                                                        if (timeSelect != null) {
                                                                            valueOf = Integer.valueOf(timeSelect.getHour());
                                                                            Intrinsics.checkNotNull(valueOf);
                                                                            this.hour = valueOf.intValue();
                                                                            list = this.timeSelects;
                                                                            if (list != null) {
                                                                                timeSelect = (TimeSelect) list.get(0);
                                                                                if (timeSelect != null) {
                                                                                    list = timeSelect.getMinutes();
                                                                                    if (list != null) {
                                                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                                                        if (minuteSelect != null) {
                                                                                            valueOf = minuteSelect.getMinute();
                                                                                            Intrinsics.checkNotNull(valueOf);
                                                                                            this.minute = valueOf.intValue();
                                                                                            list = this.timeSelects;
                                                                                            if (list != null) {
                                                                                                timeSelect = (TimeSelect) list.get(0);
                                                                                                if (timeSelect != null) {
                                                                                                    list = timeSelect.getMinutes();
                                                                                                    if (list != null) {
                                                                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                                                                        if (minuteSelect != null) {
                                                                                                            seconds = minuteSelect.getSeconds();
                                                                                                            if (seconds != null) {
                                                                                                                num = (Integer) seconds.get(0);
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            Intrinsics.checkNotNull(num);
                                                                                            this.second = num.intValue();
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            valueOf = null;
                                                                            Intrinsics.checkNotNull(valueOf);
                                                                            this.minute = valueOf.intValue();
                                                                            list = this.timeSelects;
                                                                            if (list != null) {
                                                                                timeSelect = (TimeSelect) list.get(0);
                                                                                if (timeSelect != null) {
                                                                                    list = timeSelect.getMinutes();
                                                                                    if (list != null) {
                                                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                                                        if (minuteSelect != null) {
                                                                                            seconds = minuteSelect.getSeconds();
                                                                                            if (seconds != null) {
                                                                                                num = (Integer) seconds.get(0);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            Intrinsics.checkNotNull(num);
                                                                            this.second = num.intValue();
                                                                        }
                                                                    }
                                                                    valueOf = null;
                                                                    Intrinsics.checkNotNull(valueOf);
                                                                    this.hour = valueOf.intValue();
                                                                    list = this.timeSelects;
                                                                    if (list != null) {
                                                                        timeSelect = (TimeSelect) list.get(0);
                                                                        if (timeSelect != null) {
                                                                            list = timeSelect.getMinutes();
                                                                            if (list != null) {
                                                                                minuteSelect = (MinuteSelect) list.get(0);
                                                                                if (minuteSelect != null) {
                                                                                    valueOf = minuteSelect.getMinute();
                                                                                    Intrinsics.checkNotNull(valueOf);
                                                                                    this.minute = valueOf.intValue();
                                                                                    list = this.timeSelects;
                                                                                    if (list != null) {
                                                                                        timeSelect = (TimeSelect) list.get(0);
                                                                                        if (timeSelect != null) {
                                                                                            list = timeSelect.getMinutes();
                                                                                            if (list != null) {
                                                                                                minuteSelect = (MinuteSelect) list.get(0);
                                                                                                if (minuteSelect != null) {
                                                                                                    seconds = minuteSelect.getSeconds();
                                                                                                    if (seconds != null) {
                                                                                                        num = (Integer) seconds.get(0);
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    Intrinsics.checkNotNull(num);
                                                                                    this.second = num.intValue();
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    valueOf = null;
                                                                    Intrinsics.checkNotNull(valueOf);
                                                                    this.minute = valueOf.intValue();
                                                                    list = this.timeSelects;
                                                                    if (list != null) {
                                                                        timeSelect = (TimeSelect) list.get(0);
                                                                        if (timeSelect != null) {
                                                                            list = timeSelect.getMinutes();
                                                                            if (list != null) {
                                                                                minuteSelect = (MinuteSelect) list.get(0);
                                                                                if (minuteSelect != null) {
                                                                                    seconds = minuteSelect.getSeconds();
                                                                                    if (seconds != null) {
                                                                                        num = (Integer) seconds.get(0);
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    Intrinsics.checkNotNull(num);
                                                                    this.second = num.intValue();
                                                                }
                                                            }
                                                        }
                                                    }
                                                    list2 = null;
                                                    Intrinsics.checkNotNull(list2);
                                                    wheelView.setItems(list2);
                                                    list = this.timeSelects;
                                                    if (list != null) {
                                                        timeSelect = (TimeSelect) list.get(0);
                                                        if (timeSelect != null) {
                                                            valueOf = Integer.valueOf(timeSelect.getHour());
                                                            Intrinsics.checkNotNull(valueOf);
                                                            this.hour = valueOf.intValue();
                                                            list = this.timeSelects;
                                                            if (list != null) {
                                                                timeSelect = (TimeSelect) list.get(0);
                                                                if (timeSelect != null) {
                                                                    list = timeSelect.getMinutes();
                                                                    if (list != null) {
                                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                                        if (minuteSelect != null) {
                                                                            valueOf = minuteSelect.getMinute();
                                                                            Intrinsics.checkNotNull(valueOf);
                                                                            this.minute = valueOf.intValue();
                                                                            list = this.timeSelects;
                                                                            if (list != null) {
                                                                                timeSelect = (TimeSelect) list.get(0);
                                                                                if (timeSelect != null) {
                                                                                    list = timeSelect.getMinutes();
                                                                                    if (list != null) {
                                                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                                                        if (minuteSelect != null) {
                                                                                            seconds = minuteSelect.getSeconds();
                                                                                            if (seconds != null) {
                                                                                                num = (Integer) seconds.get(0);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            Intrinsics.checkNotNull(num);
                                                                            this.second = num.intValue();
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            valueOf = null;
                                                            Intrinsics.checkNotNull(valueOf);
                                                            this.minute = valueOf.intValue();
                                                            list = this.timeSelects;
                                                            if (list != null) {
                                                                timeSelect = (TimeSelect) list.get(0);
                                                                if (timeSelect != null) {
                                                                    list = timeSelect.getMinutes();
                                                                    if (list != null) {
                                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                                        if (minuteSelect != null) {
                                                                            seconds = minuteSelect.getSeconds();
                                                                            if (seconds != null) {
                                                                                num = (Integer) seconds.get(0);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            Intrinsics.checkNotNull(num);
                                                            this.second = num.intValue();
                                                        }
                                                    }
                                                    valueOf = null;
                                                    Intrinsics.checkNotNull(valueOf);
                                                    this.hour = valueOf.intValue();
                                                    list = this.timeSelects;
                                                    if (list != null) {
                                                        timeSelect = (TimeSelect) list.get(0);
                                                        if (timeSelect != null) {
                                                            list = timeSelect.getMinutes();
                                                            if (list != null) {
                                                                minuteSelect = (MinuteSelect) list.get(0);
                                                                if (minuteSelect != null) {
                                                                    valueOf = minuteSelect.getMinute();
                                                                    Intrinsics.checkNotNull(valueOf);
                                                                    this.minute = valueOf.intValue();
                                                                    list = this.timeSelects;
                                                                    if (list != null) {
                                                                        timeSelect = (TimeSelect) list.get(0);
                                                                        if (timeSelect != null) {
                                                                            list = timeSelect.getMinutes();
                                                                            if (list != null) {
                                                                                minuteSelect = (MinuteSelect) list.get(0);
                                                                                if (minuteSelect != null) {
                                                                                    seconds = minuteSelect.getSeconds();
                                                                                    if (seconds != null) {
                                                                                        num = (Integer) seconds.get(0);
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    Intrinsics.checkNotNull(num);
                                                                    this.second = num.intValue();
                                                                }
                                                            }
                                                        }
                                                    }
                                                    valueOf = null;
                                                    Intrinsics.checkNotNull(valueOf);
                                                    this.minute = valueOf.intValue();
                                                    list = this.timeSelects;
                                                    if (list != null) {
                                                        timeSelect = (TimeSelect) list.get(0);
                                                        if (timeSelect != null) {
                                                            list = timeSelect.getMinutes();
                                                            if (list != null) {
                                                                minuteSelect = (MinuteSelect) list.get(0);
                                                                if (minuteSelect != null) {
                                                                    seconds = minuteSelect.getSeconds();
                                                                    if (seconds != null) {
                                                                        num = (Integer) seconds.get(0);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    Intrinsics.checkNotNull(num);
                                                    this.second = num.intValue();
                                                }
                                            }
                                        }
                                    }
                                }
                                seconds = null;
                                if (seconds == null) {
                                    ((WheelView) _$_findCachedViewById(R.id.wv_hour)).setItems(this.timeSelects);
                                    wheelView = (WheelView) _$_findCachedViewById(R.id.wv_minute);
                                    list2 = this.timeSelects;
                                    if (list2 != null) {
                                        timeSelect2 = (TimeSelect) list2.get(0);
                                        if (timeSelect2 != null) {
                                            list2 = timeSelect2.getMinutes();
                                            wheelView.setItems(list2);
                                            wheelView = (WheelView) _$_findCachedViewById(R.id.wv_second);
                                            list2 = this.timeSelects;
                                            if (list2 != null) {
                                                timeSelect2 = (TimeSelect) list2.get(0);
                                                if (timeSelect2 != null) {
                                                    list2 = timeSelect2.getMinutes();
                                                    if (list2 != null) {
                                                        minuteSelect2 = (MinuteSelect) list2.get(0);
                                                        if (minuteSelect2 != null) {
                                                            list2 = minuteSelect2.getSeconds();
                                                            Intrinsics.checkNotNull(list2);
                                                            wheelView.setItems(list2);
                                                            list = this.timeSelects;
                                                            if (list != null) {
                                                                timeSelect = (TimeSelect) list.get(0);
                                                                if (timeSelect != null) {
                                                                    valueOf = Integer.valueOf(timeSelect.getHour());
                                                                    Intrinsics.checkNotNull(valueOf);
                                                                    this.hour = valueOf.intValue();
                                                                    list = this.timeSelects;
                                                                    if (list != null) {
                                                                        timeSelect = (TimeSelect) list.get(0);
                                                                        if (timeSelect != null) {
                                                                            list = timeSelect.getMinutes();
                                                                            if (list != null) {
                                                                                minuteSelect = (MinuteSelect) list.get(0);
                                                                                if (minuteSelect != null) {
                                                                                    valueOf = minuteSelect.getMinute();
                                                                                    Intrinsics.checkNotNull(valueOf);
                                                                                    this.minute = valueOf.intValue();
                                                                                    list = this.timeSelects;
                                                                                    if (list != null) {
                                                                                        timeSelect = (TimeSelect) list.get(0);
                                                                                        if (timeSelect != null) {
                                                                                            list = timeSelect.getMinutes();
                                                                                            if (list != null) {
                                                                                                minuteSelect = (MinuteSelect) list.get(0);
                                                                                                if (minuteSelect != null) {
                                                                                                    seconds = minuteSelect.getSeconds();
                                                                                                    if (seconds != null) {
                                                                                                        num = (Integer) seconds.get(0);
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    Intrinsics.checkNotNull(num);
                                                                                    this.second = num.intValue();
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    valueOf = null;
                                                                    Intrinsics.checkNotNull(valueOf);
                                                                    this.minute = valueOf.intValue();
                                                                    list = this.timeSelects;
                                                                    if (list != null) {
                                                                        timeSelect = (TimeSelect) list.get(0);
                                                                        if (timeSelect != null) {
                                                                            list = timeSelect.getMinutes();
                                                                            if (list != null) {
                                                                                minuteSelect = (MinuteSelect) list.get(0);
                                                                                if (minuteSelect != null) {
                                                                                    seconds = minuteSelect.getSeconds();
                                                                                    if (seconds != null) {
                                                                                        num = (Integer) seconds.get(0);
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    Intrinsics.checkNotNull(num);
                                                                    this.second = num.intValue();
                                                                }
                                                            }
                                                            valueOf = null;
                                                            Intrinsics.checkNotNull(valueOf);
                                                            this.hour = valueOf.intValue();
                                                            list = this.timeSelects;
                                                            if (list != null) {
                                                                timeSelect = (TimeSelect) list.get(0);
                                                                if (timeSelect != null) {
                                                                    list = timeSelect.getMinutes();
                                                                    if (list != null) {
                                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                                        if (minuteSelect != null) {
                                                                            valueOf = minuteSelect.getMinute();
                                                                            Intrinsics.checkNotNull(valueOf);
                                                                            this.minute = valueOf.intValue();
                                                                            list = this.timeSelects;
                                                                            if (list != null) {
                                                                                timeSelect = (TimeSelect) list.get(0);
                                                                                if (timeSelect != null) {
                                                                                    list = timeSelect.getMinutes();
                                                                                    if (list != null) {
                                                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                                                        if (minuteSelect != null) {
                                                                                            seconds = minuteSelect.getSeconds();
                                                                                            if (seconds != null) {
                                                                                                num = (Integer) seconds.get(0);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            Intrinsics.checkNotNull(num);
                                                                            this.second = num.intValue();
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            valueOf = null;
                                                            Intrinsics.checkNotNull(valueOf);
                                                            this.minute = valueOf.intValue();
                                                            list = this.timeSelects;
                                                            if (list != null) {
                                                                timeSelect = (TimeSelect) list.get(0);
                                                                if (timeSelect != null) {
                                                                    list = timeSelect.getMinutes();
                                                                    if (list != null) {
                                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                                        if (minuteSelect != null) {
                                                                            seconds = minuteSelect.getSeconds();
                                                                            if (seconds != null) {
                                                                                num = (Integer) seconds.get(0);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            Intrinsics.checkNotNull(num);
                                                            this.second = num.intValue();
                                                        }
                                                    }
                                                }
                                            }
                                            list2 = null;
                                            Intrinsics.checkNotNull(list2);
                                            wheelView.setItems(list2);
                                            list = this.timeSelects;
                                            if (list != null) {
                                                timeSelect = (TimeSelect) list.get(0);
                                                if (timeSelect != null) {
                                                    valueOf = Integer.valueOf(timeSelect.getHour());
                                                    Intrinsics.checkNotNull(valueOf);
                                                    this.hour = valueOf.intValue();
                                                    list = this.timeSelects;
                                                    if (list != null) {
                                                        timeSelect = (TimeSelect) list.get(0);
                                                        if (timeSelect != null) {
                                                            list = timeSelect.getMinutes();
                                                            if (list != null) {
                                                                minuteSelect = (MinuteSelect) list.get(0);
                                                                if (minuteSelect != null) {
                                                                    valueOf = minuteSelect.getMinute();
                                                                    Intrinsics.checkNotNull(valueOf);
                                                                    this.minute = valueOf.intValue();
                                                                    list = this.timeSelects;
                                                                    if (list != null) {
                                                                        timeSelect = (TimeSelect) list.get(0);
                                                                        if (timeSelect != null) {
                                                                            list = timeSelect.getMinutes();
                                                                            if (list != null) {
                                                                                minuteSelect = (MinuteSelect) list.get(0);
                                                                                if (minuteSelect != null) {
                                                                                    seconds = minuteSelect.getSeconds();
                                                                                    if (seconds != null) {
                                                                                        num = (Integer) seconds.get(0);
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    Intrinsics.checkNotNull(num);
                                                                    this.second = num.intValue();
                                                                }
                                                            }
                                                        }
                                                    }
                                                    valueOf = null;
                                                    Intrinsics.checkNotNull(valueOf);
                                                    this.minute = valueOf.intValue();
                                                    list = this.timeSelects;
                                                    if (list != null) {
                                                        timeSelect = (TimeSelect) list.get(0);
                                                        if (timeSelect != null) {
                                                            list = timeSelect.getMinutes();
                                                            if (list != null) {
                                                                minuteSelect = (MinuteSelect) list.get(0);
                                                                if (minuteSelect != null) {
                                                                    seconds = minuteSelect.getSeconds();
                                                                    if (seconds != null) {
                                                                        num = (Integer) seconds.get(0);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    Intrinsics.checkNotNull(num);
                                                    this.second = num.intValue();
                                                }
                                            }
                                            valueOf = null;
                                            Intrinsics.checkNotNull(valueOf);
                                            this.hour = valueOf.intValue();
                                            list = this.timeSelects;
                                            if (list != null) {
                                                timeSelect = (TimeSelect) list.get(0);
                                                if (timeSelect != null) {
                                                    list = timeSelect.getMinutes();
                                                    if (list != null) {
                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                        if (minuteSelect != null) {
                                                            valueOf = minuteSelect.getMinute();
                                                            Intrinsics.checkNotNull(valueOf);
                                                            this.minute = valueOf.intValue();
                                                            list = this.timeSelects;
                                                            if (list != null) {
                                                                timeSelect = (TimeSelect) list.get(0);
                                                                if (timeSelect != null) {
                                                                    list = timeSelect.getMinutes();
                                                                    if (list != null) {
                                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                                        if (minuteSelect != null) {
                                                                            seconds = minuteSelect.getSeconds();
                                                                            if (seconds != null) {
                                                                                num = (Integer) seconds.get(0);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            Intrinsics.checkNotNull(num);
                                                            this.second = num.intValue();
                                                        }
                                                    }
                                                }
                                            }
                                            valueOf = null;
                                            Intrinsics.checkNotNull(valueOf);
                                            this.minute = valueOf.intValue();
                                            list = this.timeSelects;
                                            if (list != null) {
                                                timeSelect = (TimeSelect) list.get(0);
                                                if (timeSelect != null) {
                                                    list = timeSelect.getMinutes();
                                                    if (list != null) {
                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                        if (minuteSelect != null) {
                                                            seconds = minuteSelect.getSeconds();
                                                            if (seconds != null) {
                                                                num = (Integer) seconds.get(0);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            Intrinsics.checkNotNull(num);
                                            this.second = num.intValue();
                                        }
                                    }
                                    list2 = null;
                                    wheelView.setItems(list2);
                                    wheelView = (WheelView) _$_findCachedViewById(R.id.wv_second);
                                    list2 = this.timeSelects;
                                    if (list2 != null) {
                                        timeSelect2 = (TimeSelect) list2.get(0);
                                        if (timeSelect2 != null) {
                                            list2 = timeSelect2.getMinutes();
                                            if (list2 != null) {
                                                minuteSelect2 = (MinuteSelect) list2.get(0);
                                                if (minuteSelect2 != null) {
                                                    list2 = minuteSelect2.getSeconds();
                                                    Intrinsics.checkNotNull(list2);
                                                    wheelView.setItems(list2);
                                                    list = this.timeSelects;
                                                    if (list != null) {
                                                        timeSelect = (TimeSelect) list.get(0);
                                                        if (timeSelect != null) {
                                                            valueOf = Integer.valueOf(timeSelect.getHour());
                                                            Intrinsics.checkNotNull(valueOf);
                                                            this.hour = valueOf.intValue();
                                                            list = this.timeSelects;
                                                            if (list != null) {
                                                                timeSelect = (TimeSelect) list.get(0);
                                                                if (timeSelect != null) {
                                                                    list = timeSelect.getMinutes();
                                                                    if (list != null) {
                                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                                        if (minuteSelect != null) {
                                                                            valueOf = minuteSelect.getMinute();
                                                                            Intrinsics.checkNotNull(valueOf);
                                                                            this.minute = valueOf.intValue();
                                                                            list = this.timeSelects;
                                                                            if (list != null) {
                                                                                timeSelect = (TimeSelect) list.get(0);
                                                                                if (timeSelect != null) {
                                                                                    list = timeSelect.getMinutes();
                                                                                    if (list != null) {
                                                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                                                        if (minuteSelect != null) {
                                                                                            seconds = minuteSelect.getSeconds();
                                                                                            if (seconds != null) {
                                                                                                num = (Integer) seconds.get(0);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            Intrinsics.checkNotNull(num);
                                                                            this.second = num.intValue();
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            valueOf = null;
                                                            Intrinsics.checkNotNull(valueOf);
                                                            this.minute = valueOf.intValue();
                                                            list = this.timeSelects;
                                                            if (list != null) {
                                                                timeSelect = (TimeSelect) list.get(0);
                                                                if (timeSelect != null) {
                                                                    list = timeSelect.getMinutes();
                                                                    if (list != null) {
                                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                                        if (minuteSelect != null) {
                                                                            seconds = minuteSelect.getSeconds();
                                                                            if (seconds != null) {
                                                                                num = (Integer) seconds.get(0);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            Intrinsics.checkNotNull(num);
                                                            this.second = num.intValue();
                                                        }
                                                    }
                                                    valueOf = null;
                                                    Intrinsics.checkNotNull(valueOf);
                                                    this.hour = valueOf.intValue();
                                                    list = this.timeSelects;
                                                    if (list != null) {
                                                        timeSelect = (TimeSelect) list.get(0);
                                                        if (timeSelect != null) {
                                                            list = timeSelect.getMinutes();
                                                            if (list != null) {
                                                                minuteSelect = (MinuteSelect) list.get(0);
                                                                if (minuteSelect != null) {
                                                                    valueOf = minuteSelect.getMinute();
                                                                    Intrinsics.checkNotNull(valueOf);
                                                                    this.minute = valueOf.intValue();
                                                                    list = this.timeSelects;
                                                                    if (list != null) {
                                                                        timeSelect = (TimeSelect) list.get(0);
                                                                        if (timeSelect != null) {
                                                                            list = timeSelect.getMinutes();
                                                                            if (list != null) {
                                                                                minuteSelect = (MinuteSelect) list.get(0);
                                                                                if (minuteSelect != null) {
                                                                                    seconds = minuteSelect.getSeconds();
                                                                                    if (seconds != null) {
                                                                                        num = (Integer) seconds.get(0);
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    Intrinsics.checkNotNull(num);
                                                                    this.second = num.intValue();
                                                                }
                                                            }
                                                        }
                                                    }
                                                    valueOf = null;
                                                    Intrinsics.checkNotNull(valueOf);
                                                    this.minute = valueOf.intValue();
                                                    list = this.timeSelects;
                                                    if (list != null) {
                                                        timeSelect = (TimeSelect) list.get(0);
                                                        if (timeSelect != null) {
                                                            list = timeSelect.getMinutes();
                                                            if (list != null) {
                                                                minuteSelect = (MinuteSelect) list.get(0);
                                                                if (minuteSelect != null) {
                                                                    seconds = minuteSelect.getSeconds();
                                                                    if (seconds != null) {
                                                                        num = (Integer) seconds.get(0);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    Intrinsics.checkNotNull(num);
                                                    this.second = num.intValue();
                                                }
                                            }
                                        }
                                    }
                                    list2 = null;
                                    Intrinsics.checkNotNull(list2);
                                    wheelView.setItems(list2);
                                    list = this.timeSelects;
                                    if (list != null) {
                                        timeSelect = (TimeSelect) list.get(0);
                                        if (timeSelect != null) {
                                            valueOf = Integer.valueOf(timeSelect.getHour());
                                            Intrinsics.checkNotNull(valueOf);
                                            this.hour = valueOf.intValue();
                                            list = this.timeSelects;
                                            if (list != null) {
                                                timeSelect = (TimeSelect) list.get(0);
                                                if (timeSelect != null) {
                                                    list = timeSelect.getMinutes();
                                                    if (list != null) {
                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                        if (minuteSelect != null) {
                                                            valueOf = minuteSelect.getMinute();
                                                            Intrinsics.checkNotNull(valueOf);
                                                            this.minute = valueOf.intValue();
                                                            list = this.timeSelects;
                                                            if (list != null) {
                                                                timeSelect = (TimeSelect) list.get(0);
                                                                if (timeSelect != null) {
                                                                    list = timeSelect.getMinutes();
                                                                    if (list != null) {
                                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                                        if (minuteSelect != null) {
                                                                            seconds = minuteSelect.getSeconds();
                                                                            if (seconds != null) {
                                                                                num = (Integer) seconds.get(0);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            Intrinsics.checkNotNull(num);
                                                            this.second = num.intValue();
                                                        }
                                                    }
                                                }
                                            }
                                            valueOf = null;
                                            Intrinsics.checkNotNull(valueOf);
                                            this.minute = valueOf.intValue();
                                            list = this.timeSelects;
                                            if (list != null) {
                                                timeSelect = (TimeSelect) list.get(0);
                                                if (timeSelect != null) {
                                                    list = timeSelect.getMinutes();
                                                    if (list != null) {
                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                        if (minuteSelect != null) {
                                                            seconds = minuteSelect.getSeconds();
                                                            if (seconds != null) {
                                                                num = (Integer) seconds.get(0);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            Intrinsics.checkNotNull(num);
                                            this.second = num.intValue();
                                        }
                                    }
                                    valueOf = null;
                                    Intrinsics.checkNotNull(valueOf);
                                    this.hour = valueOf.intValue();
                                    list = this.timeSelects;
                                    if (list != null) {
                                        timeSelect = (TimeSelect) list.get(0);
                                        if (timeSelect != null) {
                                            list = timeSelect.getMinutes();
                                            if (list != null) {
                                                minuteSelect = (MinuteSelect) list.get(0);
                                                if (minuteSelect != null) {
                                                    valueOf = minuteSelect.getMinute();
                                                    Intrinsics.checkNotNull(valueOf);
                                                    this.minute = valueOf.intValue();
                                                    list = this.timeSelects;
                                                    if (list != null) {
                                                        timeSelect = (TimeSelect) list.get(0);
                                                        if (timeSelect != null) {
                                                            list = timeSelect.getMinutes();
                                                            if (list != null) {
                                                                minuteSelect = (MinuteSelect) list.get(0);
                                                                if (minuteSelect != null) {
                                                                    seconds = minuteSelect.getSeconds();
                                                                    if (seconds != null) {
                                                                        num = (Integer) seconds.get(0);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    Intrinsics.checkNotNull(num);
                                                    this.second = num.intValue();
                                                }
                                            }
                                        }
                                    }
                                    valueOf = null;
                                    Intrinsics.checkNotNull(valueOf);
                                    this.minute = valueOf.intValue();
                                    list = this.timeSelects;
                                    if (list != null) {
                                        timeSelect = (TimeSelect) list.get(0);
                                        if (timeSelect != null) {
                                            list = timeSelect.getMinutes();
                                            if (list != null) {
                                                minuteSelect = (MinuteSelect) list.get(0);
                                                if (minuteSelect != null) {
                                                    seconds = minuteSelect.getSeconds();
                                                    if (seconds != null) {
                                                        num = (Integer) seconds.get(0);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    Intrinsics.checkNotNull(num);
                                    this.second = num.intValue();
                                }
                            }
                        }
                    }
                }
                list = null;
                if (list != null) {
                    list = this.timeSelects;
                    if (list != null) {
                        timeSelect = (TimeSelect) list.get(0);
                        if (timeSelect != null) {
                            list = timeSelect.getMinutes();
                            if (list != null) {
                                minuteSelect = (MinuteSelect) list.get(0);
                                if (minuteSelect == null) {
                                    list = this.timeSelects;
                                    if (list != null) {
                                        timeSelect = (TimeSelect) list.get(0);
                                        if (timeSelect != null) {
                                            list = timeSelect.getMinutes();
                                            if (list != null) {
                                                minuteSelect = (MinuteSelect) list.get(0);
                                                if (minuteSelect != null) {
                                                    seconds = minuteSelect.getSeconds();
                                                    if (seconds == null) {
                                                        ((WheelView) _$_findCachedViewById(R.id.wv_hour)).setItems(this.timeSelects);
                                                        wheelView = (WheelView) _$_findCachedViewById(R.id.wv_minute);
                                                        list2 = this.timeSelects;
                                                        if (list2 != null) {
                                                            timeSelect2 = (TimeSelect) list2.get(0);
                                                            if (timeSelect2 != null) {
                                                                list2 = timeSelect2.getMinutes();
                                                                wheelView.setItems(list2);
                                                                wheelView = (WheelView) _$_findCachedViewById(R.id.wv_second);
                                                                list2 = this.timeSelects;
                                                                if (list2 != null) {
                                                                    timeSelect2 = (TimeSelect) list2.get(0);
                                                                    if (timeSelect2 != null) {
                                                                        list2 = timeSelect2.getMinutes();
                                                                        if (list2 != null) {
                                                                            minuteSelect2 = (MinuteSelect) list2.get(0);
                                                                            if (minuteSelect2 != null) {
                                                                                list2 = minuteSelect2.getSeconds();
                                                                                Intrinsics.checkNotNull(list2);
                                                                                wheelView.setItems(list2);
                                                                                list = this.timeSelects;
                                                                                if (list != null) {
                                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                                    if (timeSelect != null) {
                                                                                        valueOf = Integer.valueOf(timeSelect.getHour());
                                                                                        Intrinsics.checkNotNull(valueOf);
                                                                                        this.hour = valueOf.intValue();
                                                                                        list = this.timeSelects;
                                                                                        if (list != null) {
                                                                                            timeSelect = (TimeSelect) list.get(0);
                                                                                            if (timeSelect != null) {
                                                                                                list = timeSelect.getMinutes();
                                                                                                if (list != null) {
                                                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                                                    if (minuteSelect != null) {
                                                                                                        valueOf = minuteSelect.getMinute();
                                                                                                        Intrinsics.checkNotNull(valueOf);
                                                                                                        this.minute = valueOf.intValue();
                                                                                                        list = this.timeSelects;
                                                                                                        if (list != null) {
                                                                                                            timeSelect = (TimeSelect) list.get(0);
                                                                                                            if (timeSelect != null) {
                                                                                                                list = timeSelect.getMinutes();
                                                                                                                if (list != null) {
                                                                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                                                                    if (minuteSelect != null) {
                                                                                                                        seconds = minuteSelect.getSeconds();
                                                                                                                        if (seconds != null) {
                                                                                                                            num = (Integer) seconds.get(0);
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                        Intrinsics.checkNotNull(num);
                                                                                                        this.second = num.intValue();
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        valueOf = null;
                                                                                        Intrinsics.checkNotNull(valueOf);
                                                                                        this.minute = valueOf.intValue();
                                                                                        list = this.timeSelects;
                                                                                        if (list != null) {
                                                                                            timeSelect = (TimeSelect) list.get(0);
                                                                                            if (timeSelect != null) {
                                                                                                list = timeSelect.getMinutes();
                                                                                                if (list != null) {
                                                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                                                    if (minuteSelect != null) {
                                                                                                        seconds = minuteSelect.getSeconds();
                                                                                                        if (seconds != null) {
                                                                                                            num = (Integer) seconds.get(0);
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        Intrinsics.checkNotNull(num);
                                                                                        this.second = num.intValue();
                                                                                    }
                                                                                }
                                                                                valueOf = null;
                                                                                Intrinsics.checkNotNull(valueOf);
                                                                                this.hour = valueOf.intValue();
                                                                                list = this.timeSelects;
                                                                                if (list != null) {
                                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                                    if (timeSelect != null) {
                                                                                        list = timeSelect.getMinutes();
                                                                                        if (list != null) {
                                                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                                                            if (minuteSelect != null) {
                                                                                                valueOf = minuteSelect.getMinute();
                                                                                                Intrinsics.checkNotNull(valueOf);
                                                                                                this.minute = valueOf.intValue();
                                                                                                list = this.timeSelects;
                                                                                                if (list != null) {
                                                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                                                    if (timeSelect != null) {
                                                                                                        list = timeSelect.getMinutes();
                                                                                                        if (list != null) {
                                                                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                                                                            if (minuteSelect != null) {
                                                                                                                seconds = minuteSelect.getSeconds();
                                                                                                                if (seconds != null) {
                                                                                                                    num = (Integer) seconds.get(0);
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                Intrinsics.checkNotNull(num);
                                                                                                this.second = num.intValue();
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                valueOf = null;
                                                                                Intrinsics.checkNotNull(valueOf);
                                                                                this.minute = valueOf.intValue();
                                                                                list = this.timeSelects;
                                                                                if (list != null) {
                                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                                    if (timeSelect != null) {
                                                                                        list = timeSelect.getMinutes();
                                                                                        if (list != null) {
                                                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                                                            if (minuteSelect != null) {
                                                                                                seconds = minuteSelect.getSeconds();
                                                                                                if (seconds != null) {
                                                                                                    num = (Integer) seconds.get(0);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                Intrinsics.checkNotNull(num);
                                                                                this.second = num.intValue();
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                list2 = null;
                                                                Intrinsics.checkNotNull(list2);
                                                                wheelView.setItems(list2);
                                                                list = this.timeSelects;
                                                                if (list != null) {
                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                    if (timeSelect != null) {
                                                                        valueOf = Integer.valueOf(timeSelect.getHour());
                                                                        Intrinsics.checkNotNull(valueOf);
                                                                        this.hour = valueOf.intValue();
                                                                        list = this.timeSelects;
                                                                        if (list != null) {
                                                                            timeSelect = (TimeSelect) list.get(0);
                                                                            if (timeSelect != null) {
                                                                                list = timeSelect.getMinutes();
                                                                                if (list != null) {
                                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                                    if (minuteSelect != null) {
                                                                                        valueOf = minuteSelect.getMinute();
                                                                                        Intrinsics.checkNotNull(valueOf);
                                                                                        this.minute = valueOf.intValue();
                                                                                        list = this.timeSelects;
                                                                                        if (list != null) {
                                                                                            timeSelect = (TimeSelect) list.get(0);
                                                                                            if (timeSelect != null) {
                                                                                                list = timeSelect.getMinutes();
                                                                                                if (list != null) {
                                                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                                                    if (minuteSelect != null) {
                                                                                                        seconds = minuteSelect.getSeconds();
                                                                                                        if (seconds != null) {
                                                                                                            num = (Integer) seconds.get(0);
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        Intrinsics.checkNotNull(num);
                                                                                        this.second = num.intValue();
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        valueOf = null;
                                                                        Intrinsics.checkNotNull(valueOf);
                                                                        this.minute = valueOf.intValue();
                                                                        list = this.timeSelects;
                                                                        if (list != null) {
                                                                            timeSelect = (TimeSelect) list.get(0);
                                                                            if (timeSelect != null) {
                                                                                list = timeSelect.getMinutes();
                                                                                if (list != null) {
                                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                                    if (minuteSelect != null) {
                                                                                        seconds = minuteSelect.getSeconds();
                                                                                        if (seconds != null) {
                                                                                            num = (Integer) seconds.get(0);
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        Intrinsics.checkNotNull(num);
                                                                        this.second = num.intValue();
                                                                    }
                                                                }
                                                                valueOf = null;
                                                                Intrinsics.checkNotNull(valueOf);
                                                                this.hour = valueOf.intValue();
                                                                list = this.timeSelects;
                                                                if (list != null) {
                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                    if (timeSelect != null) {
                                                                        list = timeSelect.getMinutes();
                                                                        if (list != null) {
                                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                                            if (minuteSelect != null) {
                                                                                valueOf = minuteSelect.getMinute();
                                                                                Intrinsics.checkNotNull(valueOf);
                                                                                this.minute = valueOf.intValue();
                                                                                list = this.timeSelects;
                                                                                if (list != null) {
                                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                                    if (timeSelect != null) {
                                                                                        list = timeSelect.getMinutes();
                                                                                        if (list != null) {
                                                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                                                            if (minuteSelect != null) {
                                                                                                seconds = minuteSelect.getSeconds();
                                                                                                if (seconds != null) {
                                                                                                    num = (Integer) seconds.get(0);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                Intrinsics.checkNotNull(num);
                                                                                this.second = num.intValue();
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                valueOf = null;
                                                                Intrinsics.checkNotNull(valueOf);
                                                                this.minute = valueOf.intValue();
                                                                list = this.timeSelects;
                                                                if (list != null) {
                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                    if (timeSelect != null) {
                                                                        list = timeSelect.getMinutes();
                                                                        if (list != null) {
                                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                                            if (minuteSelect != null) {
                                                                                seconds = minuteSelect.getSeconds();
                                                                                if (seconds != null) {
                                                                                    num = (Integer) seconds.get(0);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                Intrinsics.checkNotNull(num);
                                                                this.second = num.intValue();
                                                            }
                                                        }
                                                        list2 = null;
                                                        wheelView.setItems(list2);
                                                        wheelView = (WheelView) _$_findCachedViewById(R.id.wv_second);
                                                        list2 = this.timeSelects;
                                                        if (list2 != null) {
                                                            timeSelect2 = (TimeSelect) list2.get(0);
                                                            if (timeSelect2 != null) {
                                                                list2 = timeSelect2.getMinutes();
                                                                if (list2 != null) {
                                                                    minuteSelect2 = (MinuteSelect) list2.get(0);
                                                                    if (minuteSelect2 != null) {
                                                                        list2 = minuteSelect2.getSeconds();
                                                                        Intrinsics.checkNotNull(list2);
                                                                        wheelView.setItems(list2);
                                                                        list = this.timeSelects;
                                                                        if (list != null) {
                                                                            timeSelect = (TimeSelect) list.get(0);
                                                                            if (timeSelect != null) {
                                                                                valueOf = Integer.valueOf(timeSelect.getHour());
                                                                                Intrinsics.checkNotNull(valueOf);
                                                                                this.hour = valueOf.intValue();
                                                                                list = this.timeSelects;
                                                                                if (list != null) {
                                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                                    if (timeSelect != null) {
                                                                                        list = timeSelect.getMinutes();
                                                                                        if (list != null) {
                                                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                                                            if (minuteSelect != null) {
                                                                                                valueOf = minuteSelect.getMinute();
                                                                                                Intrinsics.checkNotNull(valueOf);
                                                                                                this.minute = valueOf.intValue();
                                                                                                list = this.timeSelects;
                                                                                                if (list != null) {
                                                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                                                    if (timeSelect != null) {
                                                                                                        list = timeSelect.getMinutes();
                                                                                                        if (list != null) {
                                                                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                                                                            if (minuteSelect != null) {
                                                                                                                seconds = minuteSelect.getSeconds();
                                                                                                                if (seconds != null) {
                                                                                                                    num = (Integer) seconds.get(0);
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                Intrinsics.checkNotNull(num);
                                                                                                this.second = num.intValue();
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                valueOf = null;
                                                                                Intrinsics.checkNotNull(valueOf);
                                                                                this.minute = valueOf.intValue();
                                                                                list = this.timeSelects;
                                                                                if (list != null) {
                                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                                    if (timeSelect != null) {
                                                                                        list = timeSelect.getMinutes();
                                                                                        if (list != null) {
                                                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                                                            if (minuteSelect != null) {
                                                                                                seconds = minuteSelect.getSeconds();
                                                                                                if (seconds != null) {
                                                                                                    num = (Integer) seconds.get(0);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                Intrinsics.checkNotNull(num);
                                                                                this.second = num.intValue();
                                                                            }
                                                                        }
                                                                        valueOf = null;
                                                                        Intrinsics.checkNotNull(valueOf);
                                                                        this.hour = valueOf.intValue();
                                                                        list = this.timeSelects;
                                                                        if (list != null) {
                                                                            timeSelect = (TimeSelect) list.get(0);
                                                                            if (timeSelect != null) {
                                                                                list = timeSelect.getMinutes();
                                                                                if (list != null) {
                                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                                    if (minuteSelect != null) {
                                                                                        valueOf = minuteSelect.getMinute();
                                                                                        Intrinsics.checkNotNull(valueOf);
                                                                                        this.minute = valueOf.intValue();
                                                                                        list = this.timeSelects;
                                                                                        if (list != null) {
                                                                                            timeSelect = (TimeSelect) list.get(0);
                                                                                            if (timeSelect != null) {
                                                                                                list = timeSelect.getMinutes();
                                                                                                if (list != null) {
                                                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                                                    if (minuteSelect != null) {
                                                                                                        seconds = minuteSelect.getSeconds();
                                                                                                        if (seconds != null) {
                                                                                                            num = (Integer) seconds.get(0);
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        Intrinsics.checkNotNull(num);
                                                                                        this.second = num.intValue();
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        valueOf = null;
                                                                        Intrinsics.checkNotNull(valueOf);
                                                                        this.minute = valueOf.intValue();
                                                                        list = this.timeSelects;
                                                                        if (list != null) {
                                                                            timeSelect = (TimeSelect) list.get(0);
                                                                            if (timeSelect != null) {
                                                                                list = timeSelect.getMinutes();
                                                                                if (list != null) {
                                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                                    if (minuteSelect != null) {
                                                                                        seconds = minuteSelect.getSeconds();
                                                                                        if (seconds != null) {
                                                                                            num = (Integer) seconds.get(0);
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        Intrinsics.checkNotNull(num);
                                                                        this.second = num.intValue();
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        list2 = null;
                                                        Intrinsics.checkNotNull(list2);
                                                        wheelView.setItems(list2);
                                                        list = this.timeSelects;
                                                        if (list != null) {
                                                            timeSelect = (TimeSelect) list.get(0);
                                                            if (timeSelect != null) {
                                                                valueOf = Integer.valueOf(timeSelect.getHour());
                                                                Intrinsics.checkNotNull(valueOf);
                                                                this.hour = valueOf.intValue();
                                                                list = this.timeSelects;
                                                                if (list != null) {
                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                    if (timeSelect != null) {
                                                                        list = timeSelect.getMinutes();
                                                                        if (list != null) {
                                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                                            if (minuteSelect != null) {
                                                                                valueOf = minuteSelect.getMinute();
                                                                                Intrinsics.checkNotNull(valueOf);
                                                                                this.minute = valueOf.intValue();
                                                                                list = this.timeSelects;
                                                                                if (list != null) {
                                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                                    if (timeSelect != null) {
                                                                                        list = timeSelect.getMinutes();
                                                                                        if (list != null) {
                                                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                                                            if (minuteSelect != null) {
                                                                                                seconds = minuteSelect.getSeconds();
                                                                                                if (seconds != null) {
                                                                                                    num = (Integer) seconds.get(0);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                Intrinsics.checkNotNull(num);
                                                                                this.second = num.intValue();
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                valueOf = null;
                                                                Intrinsics.checkNotNull(valueOf);
                                                                this.minute = valueOf.intValue();
                                                                list = this.timeSelects;
                                                                if (list != null) {
                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                    if (timeSelect != null) {
                                                                        list = timeSelect.getMinutes();
                                                                        if (list != null) {
                                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                                            if (minuteSelect != null) {
                                                                                seconds = minuteSelect.getSeconds();
                                                                                if (seconds != null) {
                                                                                    num = (Integer) seconds.get(0);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                Intrinsics.checkNotNull(num);
                                                                this.second = num.intValue();
                                                            }
                                                        }
                                                        valueOf = null;
                                                        Intrinsics.checkNotNull(valueOf);
                                                        this.hour = valueOf.intValue();
                                                        list = this.timeSelects;
                                                        if (list != null) {
                                                            timeSelect = (TimeSelect) list.get(0);
                                                            if (timeSelect != null) {
                                                                list = timeSelect.getMinutes();
                                                                if (list != null) {
                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                    if (minuteSelect != null) {
                                                                        valueOf = minuteSelect.getMinute();
                                                                        Intrinsics.checkNotNull(valueOf);
                                                                        this.minute = valueOf.intValue();
                                                                        list = this.timeSelects;
                                                                        if (list != null) {
                                                                            timeSelect = (TimeSelect) list.get(0);
                                                                            if (timeSelect != null) {
                                                                                list = timeSelect.getMinutes();
                                                                                if (list != null) {
                                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                                    if (minuteSelect != null) {
                                                                                        seconds = minuteSelect.getSeconds();
                                                                                        if (seconds != null) {
                                                                                            num = (Integer) seconds.get(0);
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        Intrinsics.checkNotNull(num);
                                                                        this.second = num.intValue();
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        valueOf = null;
                                                        Intrinsics.checkNotNull(valueOf);
                                                        this.minute = valueOf.intValue();
                                                        list = this.timeSelects;
                                                        if (list != null) {
                                                            timeSelect = (TimeSelect) list.get(0);
                                                            if (timeSelect != null) {
                                                                list = timeSelect.getMinutes();
                                                                if (list != null) {
                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                    if (minuteSelect != null) {
                                                                        seconds = minuteSelect.getSeconds();
                                                                        if (seconds != null) {
                                                                            num = (Integer) seconds.get(0);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        Intrinsics.checkNotNull(num);
                                                        this.second = num.intValue();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    seconds = null;
                                    if (seconds == null) {
                                        ((WheelView) _$_findCachedViewById(R.id.wv_hour)).setItems(this.timeSelects);
                                        wheelView = (WheelView) _$_findCachedViewById(R.id.wv_minute);
                                        list2 = this.timeSelects;
                                        if (list2 != null) {
                                            timeSelect2 = (TimeSelect) list2.get(0);
                                            if (timeSelect2 != null) {
                                                list2 = timeSelect2.getMinutes();
                                                wheelView.setItems(list2);
                                                wheelView = (WheelView) _$_findCachedViewById(R.id.wv_second);
                                                list2 = this.timeSelects;
                                                if (list2 != null) {
                                                    timeSelect2 = (TimeSelect) list2.get(0);
                                                    if (timeSelect2 != null) {
                                                        list2 = timeSelect2.getMinutes();
                                                        if (list2 != null) {
                                                            minuteSelect2 = (MinuteSelect) list2.get(0);
                                                            if (minuteSelect2 != null) {
                                                                list2 = minuteSelect2.getSeconds();
                                                                Intrinsics.checkNotNull(list2);
                                                                wheelView.setItems(list2);
                                                                list = this.timeSelects;
                                                                if (list != null) {
                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                    if (timeSelect != null) {
                                                                        valueOf = Integer.valueOf(timeSelect.getHour());
                                                                        Intrinsics.checkNotNull(valueOf);
                                                                        this.hour = valueOf.intValue();
                                                                        list = this.timeSelects;
                                                                        if (list != null) {
                                                                            timeSelect = (TimeSelect) list.get(0);
                                                                            if (timeSelect != null) {
                                                                                list = timeSelect.getMinutes();
                                                                                if (list != null) {
                                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                                    if (minuteSelect != null) {
                                                                                        valueOf = minuteSelect.getMinute();
                                                                                        Intrinsics.checkNotNull(valueOf);
                                                                                        this.minute = valueOf.intValue();
                                                                                        list = this.timeSelects;
                                                                                        if (list != null) {
                                                                                            timeSelect = (TimeSelect) list.get(0);
                                                                                            if (timeSelect != null) {
                                                                                                list = timeSelect.getMinutes();
                                                                                                if (list != null) {
                                                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                                                    if (minuteSelect != null) {
                                                                                                        seconds = minuteSelect.getSeconds();
                                                                                                        if (seconds != null) {
                                                                                                            num = (Integer) seconds.get(0);
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        Intrinsics.checkNotNull(num);
                                                                                        this.second = num.intValue();
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        valueOf = null;
                                                                        Intrinsics.checkNotNull(valueOf);
                                                                        this.minute = valueOf.intValue();
                                                                        list = this.timeSelects;
                                                                        if (list != null) {
                                                                            timeSelect = (TimeSelect) list.get(0);
                                                                            if (timeSelect != null) {
                                                                                list = timeSelect.getMinutes();
                                                                                if (list != null) {
                                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                                    if (minuteSelect != null) {
                                                                                        seconds = minuteSelect.getSeconds();
                                                                                        if (seconds != null) {
                                                                                            num = (Integer) seconds.get(0);
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        Intrinsics.checkNotNull(num);
                                                                        this.second = num.intValue();
                                                                    }
                                                                }
                                                                valueOf = null;
                                                                Intrinsics.checkNotNull(valueOf);
                                                                this.hour = valueOf.intValue();
                                                                list = this.timeSelects;
                                                                if (list != null) {
                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                    if (timeSelect != null) {
                                                                        list = timeSelect.getMinutes();
                                                                        if (list != null) {
                                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                                            if (minuteSelect != null) {
                                                                                valueOf = minuteSelect.getMinute();
                                                                                Intrinsics.checkNotNull(valueOf);
                                                                                this.minute = valueOf.intValue();
                                                                                list = this.timeSelects;
                                                                                if (list != null) {
                                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                                    if (timeSelect != null) {
                                                                                        list = timeSelect.getMinutes();
                                                                                        if (list != null) {
                                                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                                                            if (minuteSelect != null) {
                                                                                                seconds = minuteSelect.getSeconds();
                                                                                                if (seconds != null) {
                                                                                                    num = (Integer) seconds.get(0);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                Intrinsics.checkNotNull(num);
                                                                                this.second = num.intValue();
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                valueOf = null;
                                                                Intrinsics.checkNotNull(valueOf);
                                                                this.minute = valueOf.intValue();
                                                                list = this.timeSelects;
                                                                if (list != null) {
                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                    if (timeSelect != null) {
                                                                        list = timeSelect.getMinutes();
                                                                        if (list != null) {
                                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                                            if (minuteSelect != null) {
                                                                                seconds = minuteSelect.getSeconds();
                                                                                if (seconds != null) {
                                                                                    num = (Integer) seconds.get(0);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                Intrinsics.checkNotNull(num);
                                                                this.second = num.intValue();
                                                            }
                                                        }
                                                    }
                                                }
                                                list2 = null;
                                                Intrinsics.checkNotNull(list2);
                                                wheelView.setItems(list2);
                                                list = this.timeSelects;
                                                if (list != null) {
                                                    timeSelect = (TimeSelect) list.get(0);
                                                    if (timeSelect != null) {
                                                        valueOf = Integer.valueOf(timeSelect.getHour());
                                                        Intrinsics.checkNotNull(valueOf);
                                                        this.hour = valueOf.intValue();
                                                        list = this.timeSelects;
                                                        if (list != null) {
                                                            timeSelect = (TimeSelect) list.get(0);
                                                            if (timeSelect != null) {
                                                                list = timeSelect.getMinutes();
                                                                if (list != null) {
                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                    if (minuteSelect != null) {
                                                                        valueOf = minuteSelect.getMinute();
                                                                        Intrinsics.checkNotNull(valueOf);
                                                                        this.minute = valueOf.intValue();
                                                                        list = this.timeSelects;
                                                                        if (list != null) {
                                                                            timeSelect = (TimeSelect) list.get(0);
                                                                            if (timeSelect != null) {
                                                                                list = timeSelect.getMinutes();
                                                                                if (list != null) {
                                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                                    if (minuteSelect != null) {
                                                                                        seconds = minuteSelect.getSeconds();
                                                                                        if (seconds != null) {
                                                                                            num = (Integer) seconds.get(0);
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        Intrinsics.checkNotNull(num);
                                                                        this.second = num.intValue();
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        valueOf = null;
                                                        Intrinsics.checkNotNull(valueOf);
                                                        this.minute = valueOf.intValue();
                                                        list = this.timeSelects;
                                                        if (list != null) {
                                                            timeSelect = (TimeSelect) list.get(0);
                                                            if (timeSelect != null) {
                                                                list = timeSelect.getMinutes();
                                                                if (list != null) {
                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                    if (minuteSelect != null) {
                                                                        seconds = minuteSelect.getSeconds();
                                                                        if (seconds != null) {
                                                                            num = (Integer) seconds.get(0);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        Intrinsics.checkNotNull(num);
                                                        this.second = num.intValue();
                                                    }
                                                }
                                                valueOf = null;
                                                Intrinsics.checkNotNull(valueOf);
                                                this.hour = valueOf.intValue();
                                                list = this.timeSelects;
                                                if (list != null) {
                                                    timeSelect = (TimeSelect) list.get(0);
                                                    if (timeSelect != null) {
                                                        list = timeSelect.getMinutes();
                                                        if (list != null) {
                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                            if (minuteSelect != null) {
                                                                valueOf = minuteSelect.getMinute();
                                                                Intrinsics.checkNotNull(valueOf);
                                                                this.minute = valueOf.intValue();
                                                                list = this.timeSelects;
                                                                if (list != null) {
                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                    if (timeSelect != null) {
                                                                        list = timeSelect.getMinutes();
                                                                        if (list != null) {
                                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                                            if (minuteSelect != null) {
                                                                                seconds = minuteSelect.getSeconds();
                                                                                if (seconds != null) {
                                                                                    num = (Integer) seconds.get(0);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                Intrinsics.checkNotNull(num);
                                                                this.second = num.intValue();
                                                            }
                                                        }
                                                    }
                                                }
                                                valueOf = null;
                                                Intrinsics.checkNotNull(valueOf);
                                                this.minute = valueOf.intValue();
                                                list = this.timeSelects;
                                                if (list != null) {
                                                    timeSelect = (TimeSelect) list.get(0);
                                                    if (timeSelect != null) {
                                                        list = timeSelect.getMinutes();
                                                        if (list != null) {
                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                            if (minuteSelect != null) {
                                                                seconds = minuteSelect.getSeconds();
                                                                if (seconds != null) {
                                                                    num = (Integer) seconds.get(0);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                Intrinsics.checkNotNull(num);
                                                this.second = num.intValue();
                                            }
                                        }
                                        list2 = null;
                                        wheelView.setItems(list2);
                                        wheelView = (WheelView) _$_findCachedViewById(R.id.wv_second);
                                        list2 = this.timeSelects;
                                        if (list2 != null) {
                                            timeSelect2 = (TimeSelect) list2.get(0);
                                            if (timeSelect2 != null) {
                                                list2 = timeSelect2.getMinutes();
                                                if (list2 != null) {
                                                    minuteSelect2 = (MinuteSelect) list2.get(0);
                                                    if (minuteSelect2 != null) {
                                                        list2 = minuteSelect2.getSeconds();
                                                        Intrinsics.checkNotNull(list2);
                                                        wheelView.setItems(list2);
                                                        list = this.timeSelects;
                                                        if (list != null) {
                                                            timeSelect = (TimeSelect) list.get(0);
                                                            if (timeSelect != null) {
                                                                valueOf = Integer.valueOf(timeSelect.getHour());
                                                                Intrinsics.checkNotNull(valueOf);
                                                                this.hour = valueOf.intValue();
                                                                list = this.timeSelects;
                                                                if (list != null) {
                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                    if (timeSelect != null) {
                                                                        list = timeSelect.getMinutes();
                                                                        if (list != null) {
                                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                                            if (minuteSelect != null) {
                                                                                valueOf = minuteSelect.getMinute();
                                                                                Intrinsics.checkNotNull(valueOf);
                                                                                this.minute = valueOf.intValue();
                                                                                list = this.timeSelects;
                                                                                if (list != null) {
                                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                                    if (timeSelect != null) {
                                                                                        list = timeSelect.getMinutes();
                                                                                        if (list != null) {
                                                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                                                            if (minuteSelect != null) {
                                                                                                seconds = minuteSelect.getSeconds();
                                                                                                if (seconds != null) {
                                                                                                    num = (Integer) seconds.get(0);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                Intrinsics.checkNotNull(num);
                                                                                this.second = num.intValue();
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                valueOf = null;
                                                                Intrinsics.checkNotNull(valueOf);
                                                                this.minute = valueOf.intValue();
                                                                list = this.timeSelects;
                                                                if (list != null) {
                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                    if (timeSelect != null) {
                                                                        list = timeSelect.getMinutes();
                                                                        if (list != null) {
                                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                                            if (minuteSelect != null) {
                                                                                seconds = minuteSelect.getSeconds();
                                                                                if (seconds != null) {
                                                                                    num = (Integer) seconds.get(0);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                Intrinsics.checkNotNull(num);
                                                                this.second = num.intValue();
                                                            }
                                                        }
                                                        valueOf = null;
                                                        Intrinsics.checkNotNull(valueOf);
                                                        this.hour = valueOf.intValue();
                                                        list = this.timeSelects;
                                                        if (list != null) {
                                                            timeSelect = (TimeSelect) list.get(0);
                                                            if (timeSelect != null) {
                                                                list = timeSelect.getMinutes();
                                                                if (list != null) {
                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                    if (minuteSelect != null) {
                                                                        valueOf = minuteSelect.getMinute();
                                                                        Intrinsics.checkNotNull(valueOf);
                                                                        this.minute = valueOf.intValue();
                                                                        list = this.timeSelects;
                                                                        if (list != null) {
                                                                            timeSelect = (TimeSelect) list.get(0);
                                                                            if (timeSelect != null) {
                                                                                list = timeSelect.getMinutes();
                                                                                if (list != null) {
                                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                                    if (minuteSelect != null) {
                                                                                        seconds = minuteSelect.getSeconds();
                                                                                        if (seconds != null) {
                                                                                            num = (Integer) seconds.get(0);
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        Intrinsics.checkNotNull(num);
                                                                        this.second = num.intValue();
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        valueOf = null;
                                                        Intrinsics.checkNotNull(valueOf);
                                                        this.minute = valueOf.intValue();
                                                        list = this.timeSelects;
                                                        if (list != null) {
                                                            timeSelect = (TimeSelect) list.get(0);
                                                            if (timeSelect != null) {
                                                                list = timeSelect.getMinutes();
                                                                if (list != null) {
                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                    if (minuteSelect != null) {
                                                                        seconds = minuteSelect.getSeconds();
                                                                        if (seconds != null) {
                                                                            num = (Integer) seconds.get(0);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        Intrinsics.checkNotNull(num);
                                                        this.second = num.intValue();
                                                    }
                                                }
                                            }
                                        }
                                        list2 = null;
                                        Intrinsics.checkNotNull(list2);
                                        wheelView.setItems(list2);
                                        list = this.timeSelects;
                                        if (list != null) {
                                            timeSelect = (TimeSelect) list.get(0);
                                            if (timeSelect != null) {
                                                valueOf = Integer.valueOf(timeSelect.getHour());
                                                Intrinsics.checkNotNull(valueOf);
                                                this.hour = valueOf.intValue();
                                                list = this.timeSelects;
                                                if (list != null) {
                                                    timeSelect = (TimeSelect) list.get(0);
                                                    if (timeSelect != null) {
                                                        list = timeSelect.getMinutes();
                                                        if (list != null) {
                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                            if (minuteSelect != null) {
                                                                valueOf = minuteSelect.getMinute();
                                                                Intrinsics.checkNotNull(valueOf);
                                                                this.minute = valueOf.intValue();
                                                                list = this.timeSelects;
                                                                if (list != null) {
                                                                    timeSelect = (TimeSelect) list.get(0);
                                                                    if (timeSelect != null) {
                                                                        list = timeSelect.getMinutes();
                                                                        if (list != null) {
                                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                                            if (minuteSelect != null) {
                                                                                seconds = minuteSelect.getSeconds();
                                                                                if (seconds != null) {
                                                                                    num = (Integer) seconds.get(0);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                Intrinsics.checkNotNull(num);
                                                                this.second = num.intValue();
                                                            }
                                                        }
                                                    }
                                                }
                                                valueOf = null;
                                                Intrinsics.checkNotNull(valueOf);
                                                this.minute = valueOf.intValue();
                                                list = this.timeSelects;
                                                if (list != null) {
                                                    timeSelect = (TimeSelect) list.get(0);
                                                    if (timeSelect != null) {
                                                        list = timeSelect.getMinutes();
                                                        if (list != null) {
                                                            minuteSelect = (MinuteSelect) list.get(0);
                                                            if (minuteSelect != null) {
                                                                seconds = minuteSelect.getSeconds();
                                                                if (seconds != null) {
                                                                    num = (Integer) seconds.get(0);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                Intrinsics.checkNotNull(num);
                                                this.second = num.intValue();
                                            }
                                        }
                                        valueOf = null;
                                        Intrinsics.checkNotNull(valueOf);
                                        this.hour = valueOf.intValue();
                                        list = this.timeSelects;
                                        if (list != null) {
                                            timeSelect = (TimeSelect) list.get(0);
                                            if (timeSelect != null) {
                                                list = timeSelect.getMinutes();
                                                if (list != null) {
                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                    if (minuteSelect != null) {
                                                        valueOf = minuteSelect.getMinute();
                                                        Intrinsics.checkNotNull(valueOf);
                                                        this.minute = valueOf.intValue();
                                                        list = this.timeSelects;
                                                        if (list != null) {
                                                            timeSelect = (TimeSelect) list.get(0);
                                                            if (timeSelect != null) {
                                                                list = timeSelect.getMinutes();
                                                                if (list != null) {
                                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                                    if (minuteSelect != null) {
                                                                        seconds = minuteSelect.getSeconds();
                                                                        if (seconds != null) {
                                                                            num = (Integer) seconds.get(0);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        Intrinsics.checkNotNull(num);
                                                        this.second = num.intValue();
                                                    }
                                                }
                                            }
                                        }
                                        valueOf = null;
                                        Intrinsics.checkNotNull(valueOf);
                                        this.minute = valueOf.intValue();
                                        list = this.timeSelects;
                                        if (list != null) {
                                            timeSelect = (TimeSelect) list.get(0);
                                            if (timeSelect != null) {
                                                list = timeSelect.getMinutes();
                                                if (list != null) {
                                                    minuteSelect = (MinuteSelect) list.get(0);
                                                    if (minuteSelect != null) {
                                                        seconds = minuteSelect.getSeconds();
                                                        if (seconds != null) {
                                                            num = (Integer) seconds.get(0);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        Intrinsics.checkNotNull(num);
                                        this.second = num.intValue();
                                    }
                                }
                            }
                        }
                    }
                    minuteSelect = null;
                    if (minuteSelect == null) {
                        list = this.timeSelects;
                        if (list != null) {
                            timeSelect = (TimeSelect) list.get(0);
                            if (timeSelect != null) {
                                list = timeSelect.getMinutes();
                                if (list != null) {
                                    minuteSelect = (MinuteSelect) list.get(0);
                                    if (minuteSelect != null) {
                                        seconds = minuteSelect.getSeconds();
                                        if (seconds == null) {
                                            ((WheelView) _$_findCachedViewById(R.id.wv_hour)).setItems(this.timeSelects);
                                            wheelView = (WheelView) _$_findCachedViewById(R.id.wv_minute);
                                            list2 = this.timeSelects;
                                            if (list2 != null) {
                                                timeSelect2 = (TimeSelect) list2.get(0);
                                                if (timeSelect2 != null) {
                                                    list2 = timeSelect2.getMinutes();
                                                    wheelView.setItems(list2);
                                                    wheelView = (WheelView) _$_findCachedViewById(R.id.wv_second);
                                                    list2 = this.timeSelects;
                                                    if (list2 != null) {
                                                        timeSelect2 = (TimeSelect) list2.get(0);
                                                        if (timeSelect2 != null) {
                                                            list2 = timeSelect2.getMinutes();
                                                            if (list2 != null) {
                                                                minuteSelect2 = (MinuteSelect) list2.get(0);
                                                                if (minuteSelect2 != null) {
                                                                    list2 = minuteSelect2.getSeconds();
                                                                    Intrinsics.checkNotNull(list2);
                                                                    wheelView.setItems(list2);
                                                                    list = this.timeSelects;
                                                                    if (list != null) {
                                                                        timeSelect = (TimeSelect) list.get(0);
                                                                        if (timeSelect != null) {
                                                                            valueOf = Integer.valueOf(timeSelect.getHour());
                                                                            Intrinsics.checkNotNull(valueOf);
                                                                            this.hour = valueOf.intValue();
                                                                            list = this.timeSelects;
                                                                            if (list != null) {
                                                                                timeSelect = (TimeSelect) list.get(0);
                                                                                if (timeSelect != null) {
                                                                                    list = timeSelect.getMinutes();
                                                                                    if (list != null) {
                                                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                                                        if (minuteSelect != null) {
                                                                                            valueOf = minuteSelect.getMinute();
                                                                                            Intrinsics.checkNotNull(valueOf);
                                                                                            this.minute = valueOf.intValue();
                                                                                            list = this.timeSelects;
                                                                                            if (list != null) {
                                                                                                timeSelect = (TimeSelect) list.get(0);
                                                                                                if (timeSelect != null) {
                                                                                                    list = timeSelect.getMinutes();
                                                                                                    if (list != null) {
                                                                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                                                                        if (minuteSelect != null) {
                                                                                                            seconds = minuteSelect.getSeconds();
                                                                                                            if (seconds != null) {
                                                                                                                num = (Integer) seconds.get(0);
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            Intrinsics.checkNotNull(num);
                                                                                            this.second = num.intValue();
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            valueOf = null;
                                                                            Intrinsics.checkNotNull(valueOf);
                                                                            this.minute = valueOf.intValue();
                                                                            list = this.timeSelects;
                                                                            if (list != null) {
                                                                                timeSelect = (TimeSelect) list.get(0);
                                                                                if (timeSelect != null) {
                                                                                    list = timeSelect.getMinutes();
                                                                                    if (list != null) {
                                                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                                                        if (minuteSelect != null) {
                                                                                            seconds = minuteSelect.getSeconds();
                                                                                            if (seconds != null) {
                                                                                                num = (Integer) seconds.get(0);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            Intrinsics.checkNotNull(num);
                                                                            this.second = num.intValue();
                                                                        }
                                                                    }
                                                                    valueOf = null;
                                                                    Intrinsics.checkNotNull(valueOf);
                                                                    this.hour = valueOf.intValue();
                                                                    list = this.timeSelects;
                                                                    if (list != null) {
                                                                        timeSelect = (TimeSelect) list.get(0);
                                                                        if (timeSelect != null) {
                                                                            list = timeSelect.getMinutes();
                                                                            if (list != null) {
                                                                                minuteSelect = (MinuteSelect) list.get(0);
                                                                                if (minuteSelect != null) {
                                                                                    valueOf = minuteSelect.getMinute();
                                                                                    Intrinsics.checkNotNull(valueOf);
                                                                                    this.minute = valueOf.intValue();
                                                                                    list = this.timeSelects;
                                                                                    if (list != null) {
                                                                                        timeSelect = (TimeSelect) list.get(0);
                                                                                        if (timeSelect != null) {
                                                                                            list = timeSelect.getMinutes();
                                                                                            if (list != null) {
                                                                                                minuteSelect = (MinuteSelect) list.get(0);
                                                                                                if (minuteSelect != null) {
                                                                                                    seconds = minuteSelect.getSeconds();
                                                                                                    if (seconds != null) {
                                                                                                        num = (Integer) seconds.get(0);
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    Intrinsics.checkNotNull(num);
                                                                                    this.second = num.intValue();
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    valueOf = null;
                                                                    Intrinsics.checkNotNull(valueOf);
                                                                    this.minute = valueOf.intValue();
                                                                    list = this.timeSelects;
                                                                    if (list != null) {
                                                                        timeSelect = (TimeSelect) list.get(0);
                                                                        if (timeSelect != null) {
                                                                            list = timeSelect.getMinutes();
                                                                            if (list != null) {
                                                                                minuteSelect = (MinuteSelect) list.get(0);
                                                                                if (minuteSelect != null) {
                                                                                    seconds = minuteSelect.getSeconds();
                                                                                    if (seconds != null) {
                                                                                        num = (Integer) seconds.get(0);
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    Intrinsics.checkNotNull(num);
                                                                    this.second = num.intValue();
                                                                }
                                                            }
                                                        }
                                                    }
                                                    list2 = null;
                                                    Intrinsics.checkNotNull(list2);
                                                    wheelView.setItems(list2);
                                                    list = this.timeSelects;
                                                    if (list != null) {
                                                        timeSelect = (TimeSelect) list.get(0);
                                                        if (timeSelect != null) {
                                                            valueOf = Integer.valueOf(timeSelect.getHour());
                                                            Intrinsics.checkNotNull(valueOf);
                                                            this.hour = valueOf.intValue();
                                                            list = this.timeSelects;
                                                            if (list != null) {
                                                                timeSelect = (TimeSelect) list.get(0);
                                                                if (timeSelect != null) {
                                                                    list = timeSelect.getMinutes();
                                                                    if (list != null) {
                                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                                        if (minuteSelect != null) {
                                                                            valueOf = minuteSelect.getMinute();
                                                                            Intrinsics.checkNotNull(valueOf);
                                                                            this.minute = valueOf.intValue();
                                                                            list = this.timeSelects;
                                                                            if (list != null) {
                                                                                timeSelect = (TimeSelect) list.get(0);
                                                                                if (timeSelect != null) {
                                                                                    list = timeSelect.getMinutes();
                                                                                    if (list != null) {
                                                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                                                        if (minuteSelect != null) {
                                                                                            seconds = minuteSelect.getSeconds();
                                                                                            if (seconds != null) {
                                                                                                num = (Integer) seconds.get(0);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            Intrinsics.checkNotNull(num);
                                                                            this.second = num.intValue();
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            valueOf = null;
                                                            Intrinsics.checkNotNull(valueOf);
                                                            this.minute = valueOf.intValue();
                                                            list = this.timeSelects;
                                                            if (list != null) {
                                                                timeSelect = (TimeSelect) list.get(0);
                                                                if (timeSelect != null) {
                                                                    list = timeSelect.getMinutes();
                                                                    if (list != null) {
                                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                                        if (minuteSelect != null) {
                                                                            seconds = minuteSelect.getSeconds();
                                                                            if (seconds != null) {
                                                                                num = (Integer) seconds.get(0);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            Intrinsics.checkNotNull(num);
                                                            this.second = num.intValue();
                                                        }
                                                    }
                                                    valueOf = null;
                                                    Intrinsics.checkNotNull(valueOf);
                                                    this.hour = valueOf.intValue();
                                                    list = this.timeSelects;
                                                    if (list != null) {
                                                        timeSelect = (TimeSelect) list.get(0);
                                                        if (timeSelect != null) {
                                                            list = timeSelect.getMinutes();
                                                            if (list != null) {
                                                                minuteSelect = (MinuteSelect) list.get(0);
                                                                if (minuteSelect != null) {
                                                                    valueOf = minuteSelect.getMinute();
                                                                    Intrinsics.checkNotNull(valueOf);
                                                                    this.minute = valueOf.intValue();
                                                                    list = this.timeSelects;
                                                                    if (list != null) {
                                                                        timeSelect = (TimeSelect) list.get(0);
                                                                        if (timeSelect != null) {
                                                                            list = timeSelect.getMinutes();
                                                                            if (list != null) {
                                                                                minuteSelect = (MinuteSelect) list.get(0);
                                                                                if (minuteSelect != null) {
                                                                                    seconds = minuteSelect.getSeconds();
                                                                                    if (seconds != null) {
                                                                                        num = (Integer) seconds.get(0);
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    Intrinsics.checkNotNull(num);
                                                                    this.second = num.intValue();
                                                                }
                                                            }
                                                        }
                                                    }
                                                    valueOf = null;
                                                    Intrinsics.checkNotNull(valueOf);
                                                    this.minute = valueOf.intValue();
                                                    list = this.timeSelects;
                                                    if (list != null) {
                                                        timeSelect = (TimeSelect) list.get(0);
                                                        if (timeSelect != null) {
                                                            list = timeSelect.getMinutes();
                                                            if (list != null) {
                                                                minuteSelect = (MinuteSelect) list.get(0);
                                                                if (minuteSelect != null) {
                                                                    seconds = minuteSelect.getSeconds();
                                                                    if (seconds != null) {
                                                                        num = (Integer) seconds.get(0);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    Intrinsics.checkNotNull(num);
                                                    this.second = num.intValue();
                                                }
                                            }
                                            list2 = null;
                                            wheelView.setItems(list2);
                                            wheelView = (WheelView) _$_findCachedViewById(R.id.wv_second);
                                            list2 = this.timeSelects;
                                            if (list2 != null) {
                                                timeSelect2 = (TimeSelect) list2.get(0);
                                                if (timeSelect2 != null) {
                                                    list2 = timeSelect2.getMinutes();
                                                    if (list2 != null) {
                                                        minuteSelect2 = (MinuteSelect) list2.get(0);
                                                        if (minuteSelect2 != null) {
                                                            list2 = minuteSelect2.getSeconds();
                                                            Intrinsics.checkNotNull(list2);
                                                            wheelView.setItems(list2);
                                                            list = this.timeSelects;
                                                            if (list != null) {
                                                                timeSelect = (TimeSelect) list.get(0);
                                                                if (timeSelect != null) {
                                                                    valueOf = Integer.valueOf(timeSelect.getHour());
                                                                    Intrinsics.checkNotNull(valueOf);
                                                                    this.hour = valueOf.intValue();
                                                                    list = this.timeSelects;
                                                                    if (list != null) {
                                                                        timeSelect = (TimeSelect) list.get(0);
                                                                        if (timeSelect != null) {
                                                                            list = timeSelect.getMinutes();
                                                                            if (list != null) {
                                                                                minuteSelect = (MinuteSelect) list.get(0);
                                                                                if (minuteSelect != null) {
                                                                                    valueOf = minuteSelect.getMinute();
                                                                                    Intrinsics.checkNotNull(valueOf);
                                                                                    this.minute = valueOf.intValue();
                                                                                    list = this.timeSelects;
                                                                                    if (list != null) {
                                                                                        timeSelect = (TimeSelect) list.get(0);
                                                                                        if (timeSelect != null) {
                                                                                            list = timeSelect.getMinutes();
                                                                                            if (list != null) {
                                                                                                minuteSelect = (MinuteSelect) list.get(0);
                                                                                                if (minuteSelect != null) {
                                                                                                    seconds = minuteSelect.getSeconds();
                                                                                                    if (seconds != null) {
                                                                                                        num = (Integer) seconds.get(0);
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    Intrinsics.checkNotNull(num);
                                                                                    this.second = num.intValue();
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    valueOf = null;
                                                                    Intrinsics.checkNotNull(valueOf);
                                                                    this.minute = valueOf.intValue();
                                                                    list = this.timeSelects;
                                                                    if (list != null) {
                                                                        timeSelect = (TimeSelect) list.get(0);
                                                                        if (timeSelect != null) {
                                                                            list = timeSelect.getMinutes();
                                                                            if (list != null) {
                                                                                minuteSelect = (MinuteSelect) list.get(0);
                                                                                if (minuteSelect != null) {
                                                                                    seconds = minuteSelect.getSeconds();
                                                                                    if (seconds != null) {
                                                                                        num = (Integer) seconds.get(0);
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    Intrinsics.checkNotNull(num);
                                                                    this.second = num.intValue();
                                                                }
                                                            }
                                                            valueOf = null;
                                                            Intrinsics.checkNotNull(valueOf);
                                                            this.hour = valueOf.intValue();
                                                            list = this.timeSelects;
                                                            if (list != null) {
                                                                timeSelect = (TimeSelect) list.get(0);
                                                                if (timeSelect != null) {
                                                                    list = timeSelect.getMinutes();
                                                                    if (list != null) {
                                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                                        if (minuteSelect != null) {
                                                                            valueOf = minuteSelect.getMinute();
                                                                            Intrinsics.checkNotNull(valueOf);
                                                                            this.minute = valueOf.intValue();
                                                                            list = this.timeSelects;
                                                                            if (list != null) {
                                                                                timeSelect = (TimeSelect) list.get(0);
                                                                                if (timeSelect != null) {
                                                                                    list = timeSelect.getMinutes();
                                                                                    if (list != null) {
                                                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                                                        if (minuteSelect != null) {
                                                                                            seconds = minuteSelect.getSeconds();
                                                                                            if (seconds != null) {
                                                                                                num = (Integer) seconds.get(0);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            Intrinsics.checkNotNull(num);
                                                                            this.second = num.intValue();
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            valueOf = null;
                                                            Intrinsics.checkNotNull(valueOf);
                                                            this.minute = valueOf.intValue();
                                                            list = this.timeSelects;
                                                            if (list != null) {
                                                                timeSelect = (TimeSelect) list.get(0);
                                                                if (timeSelect != null) {
                                                                    list = timeSelect.getMinutes();
                                                                    if (list != null) {
                                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                                        if (minuteSelect != null) {
                                                                            seconds = minuteSelect.getSeconds();
                                                                            if (seconds != null) {
                                                                                num = (Integer) seconds.get(0);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            Intrinsics.checkNotNull(num);
                                                            this.second = num.intValue();
                                                        }
                                                    }
                                                }
                                            }
                                            list2 = null;
                                            Intrinsics.checkNotNull(list2);
                                            wheelView.setItems(list2);
                                            list = this.timeSelects;
                                            if (list != null) {
                                                timeSelect = (TimeSelect) list.get(0);
                                                if (timeSelect != null) {
                                                    valueOf = Integer.valueOf(timeSelect.getHour());
                                                    Intrinsics.checkNotNull(valueOf);
                                                    this.hour = valueOf.intValue();
                                                    list = this.timeSelects;
                                                    if (list != null) {
                                                        timeSelect = (TimeSelect) list.get(0);
                                                        if (timeSelect != null) {
                                                            list = timeSelect.getMinutes();
                                                            if (list != null) {
                                                                minuteSelect = (MinuteSelect) list.get(0);
                                                                if (minuteSelect != null) {
                                                                    valueOf = minuteSelect.getMinute();
                                                                    Intrinsics.checkNotNull(valueOf);
                                                                    this.minute = valueOf.intValue();
                                                                    list = this.timeSelects;
                                                                    if (list != null) {
                                                                        timeSelect = (TimeSelect) list.get(0);
                                                                        if (timeSelect != null) {
                                                                            list = timeSelect.getMinutes();
                                                                            if (list != null) {
                                                                                minuteSelect = (MinuteSelect) list.get(0);
                                                                                if (minuteSelect != null) {
                                                                                    seconds = minuteSelect.getSeconds();
                                                                                    if (seconds != null) {
                                                                                        num = (Integer) seconds.get(0);
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    Intrinsics.checkNotNull(num);
                                                                    this.second = num.intValue();
                                                                }
                                                            }
                                                        }
                                                    }
                                                    valueOf = null;
                                                    Intrinsics.checkNotNull(valueOf);
                                                    this.minute = valueOf.intValue();
                                                    list = this.timeSelects;
                                                    if (list != null) {
                                                        timeSelect = (TimeSelect) list.get(0);
                                                        if (timeSelect != null) {
                                                            list = timeSelect.getMinutes();
                                                            if (list != null) {
                                                                minuteSelect = (MinuteSelect) list.get(0);
                                                                if (minuteSelect != null) {
                                                                    seconds = minuteSelect.getSeconds();
                                                                    if (seconds != null) {
                                                                        num = (Integer) seconds.get(0);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    Intrinsics.checkNotNull(num);
                                                    this.second = num.intValue();
                                                }
                                            }
                                            valueOf = null;
                                            Intrinsics.checkNotNull(valueOf);
                                            this.hour = valueOf.intValue();
                                            list = this.timeSelects;
                                            if (list != null) {
                                                timeSelect = (TimeSelect) list.get(0);
                                                if (timeSelect != null) {
                                                    list = timeSelect.getMinutes();
                                                    if (list != null) {
                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                        if (minuteSelect != null) {
                                                            valueOf = minuteSelect.getMinute();
                                                            Intrinsics.checkNotNull(valueOf);
                                                            this.minute = valueOf.intValue();
                                                            list = this.timeSelects;
                                                            if (list != null) {
                                                                timeSelect = (TimeSelect) list.get(0);
                                                                if (timeSelect != null) {
                                                                    list = timeSelect.getMinutes();
                                                                    if (list != null) {
                                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                                        if (minuteSelect != null) {
                                                                            seconds = minuteSelect.getSeconds();
                                                                            if (seconds != null) {
                                                                                num = (Integer) seconds.get(0);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            Intrinsics.checkNotNull(num);
                                                            this.second = num.intValue();
                                                        }
                                                    }
                                                }
                                            }
                                            valueOf = null;
                                            Intrinsics.checkNotNull(valueOf);
                                            this.minute = valueOf.intValue();
                                            list = this.timeSelects;
                                            if (list != null) {
                                                timeSelect = (TimeSelect) list.get(0);
                                                if (timeSelect != null) {
                                                    list = timeSelect.getMinutes();
                                                    if (list != null) {
                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                        if (minuteSelect != null) {
                                                            seconds = minuteSelect.getSeconds();
                                                            if (seconds != null) {
                                                                num = (Integer) seconds.get(0);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            Intrinsics.checkNotNull(num);
                                            this.second = num.intValue();
                                        }
                                    }
                                }
                            }
                        }
                        seconds = null;
                        if (seconds == null) {
                            ((WheelView) _$_findCachedViewById(R.id.wv_hour)).setItems(this.timeSelects);
                            wheelView = (WheelView) _$_findCachedViewById(R.id.wv_minute);
                            list2 = this.timeSelects;
                            if (list2 != null) {
                                timeSelect2 = (TimeSelect) list2.get(0);
                                if (timeSelect2 != null) {
                                    list2 = timeSelect2.getMinutes();
                                    wheelView.setItems(list2);
                                    wheelView = (WheelView) _$_findCachedViewById(R.id.wv_second);
                                    list2 = this.timeSelects;
                                    if (list2 != null) {
                                        timeSelect2 = (TimeSelect) list2.get(0);
                                        if (timeSelect2 != null) {
                                            list2 = timeSelect2.getMinutes();
                                            if (list2 != null) {
                                                minuteSelect2 = (MinuteSelect) list2.get(0);
                                                if (minuteSelect2 != null) {
                                                    list2 = minuteSelect2.getSeconds();
                                                    Intrinsics.checkNotNull(list2);
                                                    wheelView.setItems(list2);
                                                    list = this.timeSelects;
                                                    if (list != null) {
                                                        timeSelect = (TimeSelect) list.get(0);
                                                        if (timeSelect != null) {
                                                            valueOf = Integer.valueOf(timeSelect.getHour());
                                                            Intrinsics.checkNotNull(valueOf);
                                                            this.hour = valueOf.intValue();
                                                            list = this.timeSelects;
                                                            if (list != null) {
                                                                timeSelect = (TimeSelect) list.get(0);
                                                                if (timeSelect != null) {
                                                                    list = timeSelect.getMinutes();
                                                                    if (list != null) {
                                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                                        if (minuteSelect != null) {
                                                                            valueOf = minuteSelect.getMinute();
                                                                            Intrinsics.checkNotNull(valueOf);
                                                                            this.minute = valueOf.intValue();
                                                                            list = this.timeSelects;
                                                                            if (list != null) {
                                                                                timeSelect = (TimeSelect) list.get(0);
                                                                                if (timeSelect != null) {
                                                                                    list = timeSelect.getMinutes();
                                                                                    if (list != null) {
                                                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                                                        if (minuteSelect != null) {
                                                                                            seconds = minuteSelect.getSeconds();
                                                                                            if (seconds != null) {
                                                                                                num = (Integer) seconds.get(0);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            Intrinsics.checkNotNull(num);
                                                                            this.second = num.intValue();
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            valueOf = null;
                                                            Intrinsics.checkNotNull(valueOf);
                                                            this.minute = valueOf.intValue();
                                                            list = this.timeSelects;
                                                            if (list != null) {
                                                                timeSelect = (TimeSelect) list.get(0);
                                                                if (timeSelect != null) {
                                                                    list = timeSelect.getMinutes();
                                                                    if (list != null) {
                                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                                        if (minuteSelect != null) {
                                                                            seconds = minuteSelect.getSeconds();
                                                                            if (seconds != null) {
                                                                                num = (Integer) seconds.get(0);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            Intrinsics.checkNotNull(num);
                                                            this.second = num.intValue();
                                                        }
                                                    }
                                                    valueOf = null;
                                                    Intrinsics.checkNotNull(valueOf);
                                                    this.hour = valueOf.intValue();
                                                    list = this.timeSelects;
                                                    if (list != null) {
                                                        timeSelect = (TimeSelect) list.get(0);
                                                        if (timeSelect != null) {
                                                            list = timeSelect.getMinutes();
                                                            if (list != null) {
                                                                minuteSelect = (MinuteSelect) list.get(0);
                                                                if (minuteSelect != null) {
                                                                    valueOf = minuteSelect.getMinute();
                                                                    Intrinsics.checkNotNull(valueOf);
                                                                    this.minute = valueOf.intValue();
                                                                    list = this.timeSelects;
                                                                    if (list != null) {
                                                                        timeSelect = (TimeSelect) list.get(0);
                                                                        if (timeSelect != null) {
                                                                            list = timeSelect.getMinutes();
                                                                            if (list != null) {
                                                                                minuteSelect = (MinuteSelect) list.get(0);
                                                                                if (minuteSelect != null) {
                                                                                    seconds = minuteSelect.getSeconds();
                                                                                    if (seconds != null) {
                                                                                        num = (Integer) seconds.get(0);
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    Intrinsics.checkNotNull(num);
                                                                    this.second = num.intValue();
                                                                }
                                                            }
                                                        }
                                                    }
                                                    valueOf = null;
                                                    Intrinsics.checkNotNull(valueOf);
                                                    this.minute = valueOf.intValue();
                                                    list = this.timeSelects;
                                                    if (list != null) {
                                                        timeSelect = (TimeSelect) list.get(0);
                                                        if (timeSelect != null) {
                                                            list = timeSelect.getMinutes();
                                                            if (list != null) {
                                                                minuteSelect = (MinuteSelect) list.get(0);
                                                                if (minuteSelect != null) {
                                                                    seconds = minuteSelect.getSeconds();
                                                                    if (seconds != null) {
                                                                        num = (Integer) seconds.get(0);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    Intrinsics.checkNotNull(num);
                                                    this.second = num.intValue();
                                                }
                                            }
                                        }
                                    }
                                    list2 = null;
                                    Intrinsics.checkNotNull(list2);
                                    wheelView.setItems(list2);
                                    list = this.timeSelects;
                                    if (list != null) {
                                        timeSelect = (TimeSelect) list.get(0);
                                        if (timeSelect != null) {
                                            valueOf = Integer.valueOf(timeSelect.getHour());
                                            Intrinsics.checkNotNull(valueOf);
                                            this.hour = valueOf.intValue();
                                            list = this.timeSelects;
                                            if (list != null) {
                                                timeSelect = (TimeSelect) list.get(0);
                                                if (timeSelect != null) {
                                                    list = timeSelect.getMinutes();
                                                    if (list != null) {
                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                        if (minuteSelect != null) {
                                                            valueOf = minuteSelect.getMinute();
                                                            Intrinsics.checkNotNull(valueOf);
                                                            this.minute = valueOf.intValue();
                                                            list = this.timeSelects;
                                                            if (list != null) {
                                                                timeSelect = (TimeSelect) list.get(0);
                                                                if (timeSelect != null) {
                                                                    list = timeSelect.getMinutes();
                                                                    if (list != null) {
                                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                                        if (minuteSelect != null) {
                                                                            seconds = minuteSelect.getSeconds();
                                                                            if (seconds != null) {
                                                                                num = (Integer) seconds.get(0);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            Intrinsics.checkNotNull(num);
                                                            this.second = num.intValue();
                                                        }
                                                    }
                                                }
                                            }
                                            valueOf = null;
                                            Intrinsics.checkNotNull(valueOf);
                                            this.minute = valueOf.intValue();
                                            list = this.timeSelects;
                                            if (list != null) {
                                                timeSelect = (TimeSelect) list.get(0);
                                                if (timeSelect != null) {
                                                    list = timeSelect.getMinutes();
                                                    if (list != null) {
                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                        if (minuteSelect != null) {
                                                            seconds = minuteSelect.getSeconds();
                                                            if (seconds != null) {
                                                                num = (Integer) seconds.get(0);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            Intrinsics.checkNotNull(num);
                                            this.second = num.intValue();
                                        }
                                    }
                                    valueOf = null;
                                    Intrinsics.checkNotNull(valueOf);
                                    this.hour = valueOf.intValue();
                                    list = this.timeSelects;
                                    if (list != null) {
                                        timeSelect = (TimeSelect) list.get(0);
                                        if (timeSelect != null) {
                                            list = timeSelect.getMinutes();
                                            if (list != null) {
                                                minuteSelect = (MinuteSelect) list.get(0);
                                                if (minuteSelect != null) {
                                                    valueOf = minuteSelect.getMinute();
                                                    Intrinsics.checkNotNull(valueOf);
                                                    this.minute = valueOf.intValue();
                                                    list = this.timeSelects;
                                                    if (list != null) {
                                                        timeSelect = (TimeSelect) list.get(0);
                                                        if (timeSelect != null) {
                                                            list = timeSelect.getMinutes();
                                                            if (list != null) {
                                                                minuteSelect = (MinuteSelect) list.get(0);
                                                                if (minuteSelect != null) {
                                                                    seconds = minuteSelect.getSeconds();
                                                                    if (seconds != null) {
                                                                        num = (Integer) seconds.get(0);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    Intrinsics.checkNotNull(num);
                                                    this.second = num.intValue();
                                                }
                                            }
                                        }
                                    }
                                    valueOf = null;
                                    Intrinsics.checkNotNull(valueOf);
                                    this.minute = valueOf.intValue();
                                    list = this.timeSelects;
                                    if (list != null) {
                                        timeSelect = (TimeSelect) list.get(0);
                                        if (timeSelect != null) {
                                            list = timeSelect.getMinutes();
                                            if (list != null) {
                                                minuteSelect = (MinuteSelect) list.get(0);
                                                if (minuteSelect != null) {
                                                    seconds = minuteSelect.getSeconds();
                                                    if (seconds != null) {
                                                        num = (Integer) seconds.get(0);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    Intrinsics.checkNotNull(num);
                                    this.second = num.intValue();
                                }
                            }
                            list2 = null;
                            wheelView.setItems(list2);
                            wheelView = (WheelView) _$_findCachedViewById(R.id.wv_second);
                            list2 = this.timeSelects;
                            if (list2 != null) {
                                timeSelect2 = (TimeSelect) list2.get(0);
                                if (timeSelect2 != null) {
                                    list2 = timeSelect2.getMinutes();
                                    if (list2 != null) {
                                        minuteSelect2 = (MinuteSelect) list2.get(0);
                                        if (minuteSelect2 != null) {
                                            list2 = minuteSelect2.getSeconds();
                                            Intrinsics.checkNotNull(list2);
                                            wheelView.setItems(list2);
                                            list = this.timeSelects;
                                            if (list != null) {
                                                timeSelect = (TimeSelect) list.get(0);
                                                if (timeSelect != null) {
                                                    valueOf = Integer.valueOf(timeSelect.getHour());
                                                    Intrinsics.checkNotNull(valueOf);
                                                    this.hour = valueOf.intValue();
                                                    list = this.timeSelects;
                                                    if (list != null) {
                                                        timeSelect = (TimeSelect) list.get(0);
                                                        if (timeSelect != null) {
                                                            list = timeSelect.getMinutes();
                                                            if (list != null) {
                                                                minuteSelect = (MinuteSelect) list.get(0);
                                                                if (minuteSelect != null) {
                                                                    valueOf = minuteSelect.getMinute();
                                                                    Intrinsics.checkNotNull(valueOf);
                                                                    this.minute = valueOf.intValue();
                                                                    list = this.timeSelects;
                                                                    if (list != null) {
                                                                        timeSelect = (TimeSelect) list.get(0);
                                                                        if (timeSelect != null) {
                                                                            list = timeSelect.getMinutes();
                                                                            if (list != null) {
                                                                                minuteSelect = (MinuteSelect) list.get(0);
                                                                                if (minuteSelect != null) {
                                                                                    seconds = minuteSelect.getSeconds();
                                                                                    if (seconds != null) {
                                                                                        num = (Integer) seconds.get(0);
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    Intrinsics.checkNotNull(num);
                                                                    this.second = num.intValue();
                                                                }
                                                            }
                                                        }
                                                    }
                                                    valueOf = null;
                                                    Intrinsics.checkNotNull(valueOf);
                                                    this.minute = valueOf.intValue();
                                                    list = this.timeSelects;
                                                    if (list != null) {
                                                        timeSelect = (TimeSelect) list.get(0);
                                                        if (timeSelect != null) {
                                                            list = timeSelect.getMinutes();
                                                            if (list != null) {
                                                                minuteSelect = (MinuteSelect) list.get(0);
                                                                if (minuteSelect != null) {
                                                                    seconds = minuteSelect.getSeconds();
                                                                    if (seconds != null) {
                                                                        num = (Integer) seconds.get(0);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    Intrinsics.checkNotNull(num);
                                                    this.second = num.intValue();
                                                }
                                            }
                                            valueOf = null;
                                            Intrinsics.checkNotNull(valueOf);
                                            this.hour = valueOf.intValue();
                                            list = this.timeSelects;
                                            if (list != null) {
                                                timeSelect = (TimeSelect) list.get(0);
                                                if (timeSelect != null) {
                                                    list = timeSelect.getMinutes();
                                                    if (list != null) {
                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                        if (minuteSelect != null) {
                                                            valueOf = minuteSelect.getMinute();
                                                            Intrinsics.checkNotNull(valueOf);
                                                            this.minute = valueOf.intValue();
                                                            list = this.timeSelects;
                                                            if (list != null) {
                                                                timeSelect = (TimeSelect) list.get(0);
                                                                if (timeSelect != null) {
                                                                    list = timeSelect.getMinutes();
                                                                    if (list != null) {
                                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                                        if (minuteSelect != null) {
                                                                            seconds = minuteSelect.getSeconds();
                                                                            if (seconds != null) {
                                                                                num = (Integer) seconds.get(0);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            Intrinsics.checkNotNull(num);
                                                            this.second = num.intValue();
                                                        }
                                                    }
                                                }
                                            }
                                            valueOf = null;
                                            Intrinsics.checkNotNull(valueOf);
                                            this.minute = valueOf.intValue();
                                            list = this.timeSelects;
                                            if (list != null) {
                                                timeSelect = (TimeSelect) list.get(0);
                                                if (timeSelect != null) {
                                                    list = timeSelect.getMinutes();
                                                    if (list != null) {
                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                        if (minuteSelect != null) {
                                                            seconds = minuteSelect.getSeconds();
                                                            if (seconds != null) {
                                                                num = (Integer) seconds.get(0);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            Intrinsics.checkNotNull(num);
                                            this.second = num.intValue();
                                        }
                                    }
                                }
                            }
                            list2 = null;
                            Intrinsics.checkNotNull(list2);
                            wheelView.setItems(list2);
                            list = this.timeSelects;
                            if (list != null) {
                                timeSelect = (TimeSelect) list.get(0);
                                if (timeSelect != null) {
                                    valueOf = Integer.valueOf(timeSelect.getHour());
                                    Intrinsics.checkNotNull(valueOf);
                                    this.hour = valueOf.intValue();
                                    list = this.timeSelects;
                                    if (list != null) {
                                        timeSelect = (TimeSelect) list.get(0);
                                        if (timeSelect != null) {
                                            list = timeSelect.getMinutes();
                                            if (list != null) {
                                                minuteSelect = (MinuteSelect) list.get(0);
                                                if (minuteSelect != null) {
                                                    valueOf = minuteSelect.getMinute();
                                                    Intrinsics.checkNotNull(valueOf);
                                                    this.minute = valueOf.intValue();
                                                    list = this.timeSelects;
                                                    if (list != null) {
                                                        timeSelect = (TimeSelect) list.get(0);
                                                        if (timeSelect != null) {
                                                            list = timeSelect.getMinutes();
                                                            if (list != null) {
                                                                minuteSelect = (MinuteSelect) list.get(0);
                                                                if (minuteSelect != null) {
                                                                    seconds = minuteSelect.getSeconds();
                                                                    if (seconds != null) {
                                                                        num = (Integer) seconds.get(0);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    Intrinsics.checkNotNull(num);
                                                    this.second = num.intValue();
                                                }
                                            }
                                        }
                                    }
                                    valueOf = null;
                                    Intrinsics.checkNotNull(valueOf);
                                    this.minute = valueOf.intValue();
                                    list = this.timeSelects;
                                    if (list != null) {
                                        timeSelect = (TimeSelect) list.get(0);
                                        if (timeSelect != null) {
                                            list = timeSelect.getMinutes();
                                            if (list != null) {
                                                minuteSelect = (MinuteSelect) list.get(0);
                                                if (minuteSelect != null) {
                                                    seconds = minuteSelect.getSeconds();
                                                    if (seconds != null) {
                                                        num = (Integer) seconds.get(0);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    Intrinsics.checkNotNull(num);
                                    this.second = num.intValue();
                                }
                            }
                            valueOf = null;
                            Intrinsics.checkNotNull(valueOf);
                            this.hour = valueOf.intValue();
                            list = this.timeSelects;
                            if (list != null) {
                                timeSelect = (TimeSelect) list.get(0);
                                if (timeSelect != null) {
                                    list = timeSelect.getMinutes();
                                    if (list != null) {
                                        minuteSelect = (MinuteSelect) list.get(0);
                                        if (minuteSelect != null) {
                                            valueOf = minuteSelect.getMinute();
                                            Intrinsics.checkNotNull(valueOf);
                                            this.minute = valueOf.intValue();
                                            list = this.timeSelects;
                                            if (list != null) {
                                                timeSelect = (TimeSelect) list.get(0);
                                                if (timeSelect != null) {
                                                    list = timeSelect.getMinutes();
                                                    if (list != null) {
                                                        minuteSelect = (MinuteSelect) list.get(0);
                                                        if (minuteSelect != null) {
                                                            seconds = minuteSelect.getSeconds();
                                                            if (seconds != null) {
                                                                num = (Integer) seconds.get(0);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            Intrinsics.checkNotNull(num);
                                            this.second = num.intValue();
                                        }
                                    }
                                }
                            }
                            valueOf = null;
                            Intrinsics.checkNotNull(valueOf);
                            this.minute = valueOf.intValue();
                            list = this.timeSelects;
                            if (list != null) {
                                timeSelect = (TimeSelect) list.get(0);
                                if (timeSelect != null) {
                                    list = timeSelect.getMinutes();
                                    if (list != null) {
                                        minuteSelect = (MinuteSelect) list.get(0);
                                        if (minuteSelect != null) {
                                            seconds = minuteSelect.getSeconds();
                                            if (seconds != null) {
                                                num = (Integer) seconds.get(0);
                                            }
                                        }
                                    }
                                }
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
        List list = this.timeSelects;
        if (!(list == null || list == null || list.size() != 1)) {
            list = this.timeSelects;
            if (list != null) {
                TimeSelect timeSelect = (TimeSelect) list.get(0);
                return timeSelect == null || timeSelect.getHour() != 0;
            }
        }
    }

    private final boolean isShowMinute() {
        TimeSelect timeSelect;
        MinuteSelect minuteSelect;
        List list = this.timeSelects;
        Integer num = null;
        if (list != null) {
            timeSelect = (TimeSelect) list.get(0);
            if (timeSelect != null) {
                list = timeSelect.getMinutes();
                if (list != null) {
                    list = this.timeSelects;
                    if (list != null) {
                        timeSelect = (TimeSelect) list.get(0);
                        if (timeSelect != null) {
                            list = timeSelect.getMinutes();
                            if (list != null && list.size() == 1) {
                                list = this.timeSelects;
                                if (list != null) {
                                    timeSelect = (TimeSelect) list.get(0);
                                    if (timeSelect != null) {
                                        list = timeSelect.getMinutes();
                                        if (list != null) {
                                            minuteSelect = (MinuteSelect) list.get(0);
                                            if (minuteSelect != null) {
                                                num = minuteSelect.getMinute();
                                            }
                                        }
                                    }
                                }
                                if (num == null) {
                                    if (num.intValue() != 0) {
                                        return false;
                                    }
                                }
                            }
                        }
                    }
                }
                return true;
            }
        }
        list = null;
        if (list != null) {
            list = this.timeSelects;
            if (list != null) {
                timeSelect = (TimeSelect) list.get(0);
                if (timeSelect != null) {
                    list = timeSelect.getMinutes();
                    list = this.timeSelects;
                    if (list != null) {
                        timeSelect = (TimeSelect) list.get(0);
                        if (timeSelect != null) {
                            list = timeSelect.getMinutes();
                            if (list != null) {
                                minuteSelect = (MinuteSelect) list.get(0);
                                if (minuteSelect != null) {
                                    num = minuteSelect.getMinute();
                                }
                            }
                        }
                    }
                    if (num == null) {
                        if (num.intValue() != 0) {
                            return true;
                        }
                        return false;
                    }
                }
            }
        }
        return true;
    }

    private final void initListener() {
        ((TextView) _$_findCachedViewById(R.id.tv_left)).setOnClickListener(new TimeSelectView$initListener$1(this));
        ((TextView) _$_findCachedViewById(R.id.tv_right)).setOnClickListener(new TimeSelectView$initListener$2(this));
        WheelView wheelView = (WheelView) _$_findCachedViewById(R.id.wv_hour);
        Intrinsics.checkNotNullExpressionValue(wheelView, "wv_hour");
        wheelView.setOnWheelViewListener(new TimeSelectView$initListener$3(this));
        wheelView = (WheelView) _$_findCachedViewById(R.id.wv_minute);
        Intrinsics.checkNotNullExpressionValue(wheelView, "wv_minute");
        wheelView.setOnWheelViewListener(new TimeSelectView$initListener$4(this));
        wheelView = (WheelView) _$_findCachedViewById(R.id.wv_second);
        Intrinsics.checkNotNullExpressionValue(wheelView, "wv_second");
        wheelView.setOnWheelViewListener(new TimeSelectView$initListener$5(this));
        getBottomPopupContainer().setOnClickListener(new TimeSelectView$initListener$6(this));
    }
}
