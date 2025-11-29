package com.seven.movie.commonres.utils;

import com.seven.movie.commonservice.cache.session.SessionManager;
import com.slzhibo.library.analytics.AopConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006J\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m104d2 = {"Lcom/seven/movie/commonres/utils/DelayDataHelper;", "", "()V", "KEY", "", "clearAgentPayTime", "", "getAgentPayTime", "", "isCanAgentPay", "", AopConstants.TIME_KEY, "", "saveAgentPayTime", "CommonRes_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class DelayDataHelper {
    public static final DelayDataHelper INSTANCE = new DelayDataHelper();
    @NotNull
    public static final String KEY = "agent_pay_time";

    private DelayDataHelper() {
    }

    public final void saveAgentPayTime(long j) {
        SessionManager.getDefault().putCommonCache(KEY, j);
    }

    public final long getAgentPayTime() {
        return SessionManager.getDefault().getCommonLongCache(KEY);
    }

    public final boolean isCanAgentPay(int i) {
        return System.currentTimeMillis() - getAgentPayTime() > ((long) (i * 1000));
    }

    public final void clearAgentPayTime() {
        SessionManager.getDefault().clearCommonKey(KEY);
    }
}
