package com.seven.movie.commonservice.pay.bean.rep;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m104d2 = {"Lcom/seven/movie/commonservice/pay/bean/rep/FunctionLevelData;", "", "()V", "dayNum", "", "getDayNum", "()I", "setDayNum", "(I)V", "functionName", "", "getFunctionName", "()Ljava/lang/String;", "setFunctionName", "(Ljava/lang/String;)V", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class FunctionLevelData {
    private int dayNum;
    @Nullable
    private String functionName;

    @Nullable
    public final String getFunctionName() {
        return this.functionName;
    }

    public final void setFunctionName(@Nullable String str) {
        this.functionName = str;
    }

    public final int getDayNum() {
        return this.dayNum;
    }

    public final void setDayNum(int i) {
        this.dayNum = i;
    }
}
