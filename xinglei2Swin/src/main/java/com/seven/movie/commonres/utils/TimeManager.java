package com.seven.movie.commonres.utils;

import com.seven.movie.commonservice.cache.entity.ISessionUser;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.utils.MoneyUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0019\u0010\u0006\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0002\u0010\tJ\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/seven/movie/commonres/utils/TimeManager;", "", "()V", "getHourTime", "", "time", "getServiceTime", "times", "", "([Ljava/lang/String;)Ljava/lang/String;", "isBetweenStartTimeAndEndTime", "", "CommonRes_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class TimeManager {
    public static final TimeManager INSTANCE = new TimeManager();

    private TimeManager() {
    }

    public final boolean isBetweenStartTimeAndEndTime() {
        long currentTimeMillis = System.currentTimeMillis();
        ISessionUser iSessionUser = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionUser, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = iSessionUser.getSessionUser();
        String str = null;
        String[] startAnaEndBigCustomerTime = sessionUser != null ? sessionUser.getStartAnaEndBigCustomerTime() : null;
        long eastEightTimeZone = TimesUtils.getEastEightTimeZone(startAnaEndBigCustomerTime != null ? startAnaEndBigCustomerTime[0] : null);
        if (startAnaEndBigCustomerTime != null) {
            str = startAnaEndBigCustomerTime[1];
        }
        long eastEightTimeZone2 = TimesUtils.getEastEightTimeZone(str);
        if (currentTimeMillis - eastEightTimeZone < 0 || eastEightTimeZone2 - currentTimeMillis < 0) {
            return false;
        }
        return true;
    }

    @NotNull
    public final String getServiceTime(@NotNull String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "times");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("服务时间（北京）：");
        stringBuilder.append(getHourTime(strArr[0]));
        stringBuilder.append('-');
        stringBuilder.append(getHourTime(strArr[1]));
        return stringBuilder.toString();
    }

    private final String getHourTime(String str) {
        str = MoneyUtils.getRealMoney(str);
        String str2 = ":00";
        if (str < 10) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append('0');
            stringBuilder.append(str);
            stringBuilder.append(str2);
            return stringBuilder.toString();
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(str2);
        return stringBuilder.toString();
    }
}
