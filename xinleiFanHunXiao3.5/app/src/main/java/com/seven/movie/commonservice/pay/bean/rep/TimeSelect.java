package com.seven.movie.commonservice.pay.bean.rep;

import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m104d2 = {"Lcom/seven/movie/commonservice/pay/bean/rep/TimeSelect;", "", "()V", "hour", "", "getHour", "()I", "setHour", "(I)V", "minutes", "", "Lcom/seven/movie/commonservice/pay/bean/rep/MinuteSelect;", "getMinutes", "()Ljava/util/List;", "setMinutes", "(Ljava/util/List;)V", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class TimeSelect {
    private int hour = -1;
    @Nullable
    private List<MinuteSelect> minutes;

    public final int getHour() {
        return this.hour;
    }

    public final void setHour(int i) {
        this.hour = i;
    }

    @Nullable
    public final List<MinuteSelect> getMinutes() {
        return this.minutes;
    }

    public final void setMinutes(@Nullable List<MinuteSelect> list) {
        this.minutes = list;
    }
}
