package com.seven.movie.commonservice.pay.bean.rep;

import java.util.ArrayList;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR.\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000bj\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m104d2 = {"Lcom/seven/movie/commonservice/pay/bean/rep/MinuteSelect;", "", "()V", "minute", "", "getMinute", "()Ljava/lang/Integer;", "setMinute", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "seconds", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getSeconds", "()Ljava/util/ArrayList;", "setSeconds", "(Ljava/util/ArrayList;)V", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class MinuteSelect {
    @Nullable
    private Integer minute;
    @Nullable
    private ArrayList<Integer> seconds;

    @Nullable
    public final Integer getMinute() {
        return this.minute;
    }

    public final void setMinute(@Nullable Integer num) {
        this.minute = num;
    }

    @Nullable
    public final ArrayList<Integer> getSeconds() {
        return this.seconds;
    }

    public final void setSeconds(@Nullable ArrayList<Integer> arrayList) {
        this.seconds = arrayList;
    }
}
