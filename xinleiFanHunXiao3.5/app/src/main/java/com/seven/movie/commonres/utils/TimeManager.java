package com.seven.movie.commonres.utils;

import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.slzhibo.library.analytics.AopConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0019\u0010\u0006\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0002\u0010\tJ\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, m104d2 = {"Lcom/seven/movie/commonres/utils/TimeManager;", "", "()V", "getHourTime", "", AopConstants.TIME_KEY, "getServiceTime", "times", "", "([Ljava/lang/String;)Ljava/lang/String;", "isBetweenStartTimeAndEndTime", "", "CommonRes_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class TimeManager {
    public static final TimeManager INSTANCE = new TimeManager();

    private TimeManager() {
    }

    public final boolean isBetweenStartTimeAndEndTime() {
        long currentTimeMillis = System.currentTimeMillis();
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = sessionManager.getSessionUser();
        String str = null;
        String[] startAnaEndBigCustomerTime = sessionUser != null ? sessionUser.getStartAnaEndBigCustomerTime() : null;
        long eastEightTimeZone = TimesUtils.getEastEightTimeZone(startAnaEndBigCustomerTime != null ? startAnaEndBigCustomerTime[0] : null);
        if (startAnaEndBigCustomerTime != null) {
            str = startAnaEndBigCustomerTime[1];
        }
        return currentTimeMillis - eastEightTimeZone >= 0 && TimesUtils.getEastEightTimeZone(str) - currentTimeMillis >= 0;
    }

    @NotNull
    public final String getServiceTime(@NotNull String[] times) {
        Intrinsics.checkNotNullParameter(times, "times");
        return "服务时间（北京）：" + getHourTime(times[0]) + '-' + getHourTime(times[1]);
    }

    private final String getHourTime(String str) {
        int realMoney = MoneyUtils.getRealMoney(str);
        if (realMoney < 10) {
            return '0' + realMoney + ":00";
        }
        return realMoney + ":00";
    }
}
