package com.seven.movie.lvideo.mvp.model.data;

import com.seven.movie.commonservice.pay.bean.rep.MinuteSelect;
import com.seven.movie.commonservice.pay.bean.rep.TimeSelect;
import com.slzhibo.library.analytics.AopConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J.\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004J8\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000f2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0002J(\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00040\rj\b\u0012\u0004\u0012\u00020\u0004`\u000f2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0002J&\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004J \u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m104d2 = {"Lcom/seven/movie/lvideo/mvp/model/data/TimeSelectDatahelper;", "", "()V", "MINUTE", "", "getEndTime", "", "Lcom/seven/movie/commonservice/pay/bean/rep/TimeSelect;", AopConstants.TIME_KEY, "endTime", "minTime", "maxTime", "getMinuteTime", "Ljava/util/ArrayList;", "Lcom/seven/movie/commonservice/pay/bean/rep/MinuteSelect;", "Lkotlin/collections/ArrayList;", "startMinute", "startSecond", "endMinute", "endSecond", "getSecondTime", "getStartTime", "getTime", "startTime", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes14.dex */
public final class TimeSelectDatahelper {
    public static final TimeSelectDatahelper INSTANCE = new TimeSelectDatahelper();
    public static final int MINUTE = 60;

    private TimeSelectDatahelper() {
    }

    @Nullable
    public final List<TimeSelect> getStartTime(int i, int i2, int i3) {
        return getTime(i, i2 - i3);
    }

    @Nullable
    public final List<TimeSelect> getEndTime(int i, int i2, int i3, int i4) {
        int i5 = i3 + i;
        int i6 = i + i4;
        if (i6 > i2) {
            i6 = i2;
        }
        return getTime(i5, i6);
    }

    private final List<TimeSelect> getTime(int i, int i2) {
        int i3 = i / 3600;
        int i4 = (i / 60) % 60;
        int i5 = i % 60;
        int i6 = i2 / 3600;
        int i7 = (i2 / 60) % 60;
        int i8 = i2 % 60;
        ArrayList arrayList = new ArrayList();
        if (i3 <= i6) {
            int i9 = i3;
            while (true) {
                TimeSelect timeSelect = new TimeSelect();
                timeSelect.setHour(i9);
                if (i9 == i6 && i9 == i3) {
                    timeSelect.setMinutes(getMinuteTime(i4, i5, i7 + 1, i8 + 1));
                } else if (i9 == i6) {
                    timeSelect.setMinutes(getMinuteTime(0, 0, i7 + 1, i8 + 1));
                } else if (i9 == i3) {
                    timeSelect.setMinutes(getMinuteTime(i4, i5, 60, 60));
                } else {
                    timeSelect.setMinutes(getMinuteTime(0, 0, 60, 60));
                }
                arrayList.add(timeSelect);
                if (i9 == i6) {
                    break;
                }
                i9++;
            }
        }
        return arrayList;
    }

    private final ArrayList<MinuteSelect> getMinuteTime(int i, int i2, int i3, int i4) {
        ArrayList<MinuteSelect> arrayList = new ArrayList<>();
        for (int i5 = i; i5 < i3; i5++) {
            MinuteSelect minuteSelect = new MinuteSelect();
            int i6 = i3 - 1;
            if (i5 == i6 && i5 == i) {
                minuteSelect.setSeconds(getSecondTime(i2, i4));
            } else if (i5 == i6) {
                minuteSelect.setSeconds(getSecondTime(0, i4));
            } else if (i5 == i) {
                minuteSelect.setSeconds(getSecondTime(i2, 60));
            } else {
                minuteSelect.setSeconds(getSecondTime(0, 60));
            }
            minuteSelect.setMinute(Integer.valueOf(i5));
            arrayList.add(minuteSelect);
        }
        return arrayList;
    }

    private final ArrayList<Integer> getSecondTime(int i, int i2) {
        ArrayList<Integer> arrayList = new ArrayList<>();
        while (i < i2) {
            arrayList.add(Integer.valueOf(i));
            i++;
        }
        return arrayList;
    }
}
