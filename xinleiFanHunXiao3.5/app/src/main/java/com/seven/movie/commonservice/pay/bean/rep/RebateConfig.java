package com.seven.movie.commonservice.pay.bean.rep;

import com.facebook.common.util.UriUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m104d2 = {"Lcom/seven/movie/commonservice/pay/bean/rep/RebateConfig;", "", "()V", UriUtil.LOCAL_CONTENT_SCHEME, "", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "countdownTime", "", "getCountdownTime", "()I", "setCountdownTime", "(I)V", "limitTime", "", "getLimitTime", "()[Ljava/lang/String;", "setLimitTime", "([Ljava/lang/String;)V", "[Ljava/lang/String;", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class RebateConfig {
    @NotNull
    private String content = "";
    private int countdownTime;
    @Nullable
    private String[] limitTime;

    @NotNull
    public final String getContent() {
        return this.content;
    }

    public final void setContent(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.content = str;
    }

    public final int getCountdownTime() {
        return this.countdownTime;
    }

    public final void setCountdownTime(int i) {
        this.countdownTime = i;
    }

    @Nullable
    public final String[] getLimitTime() {
        return this.limitTime;
    }

    public final void setLimitTime(@Nullable String[] strArr) {
        this.limitTime = strArr;
    }
}
