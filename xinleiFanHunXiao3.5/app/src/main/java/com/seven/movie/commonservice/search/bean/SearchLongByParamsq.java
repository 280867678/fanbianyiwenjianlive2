package com.seven.movie.commonservice.search.bean;

import com.alipay.sdk.widget.C1065j;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m104d2 = {"Lcom/seven/movie/commonservice/search/bean/SearchLongByParamsq;", "", "()V", "title", "", "getTitle", "()Ljava/lang/String;", C1065j.f695d, "(Ljava/lang/String;)V", "type", "", "getType", "()I", "setType", "(I)V", "typeId", "getTypeId", "()Ljava/lang/Integer;", "setTypeId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class SearchLongByParamsq {
    @Nullable
    private String title;
    private int type;
    @Nullable
    private Integer typeId;

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public final void setTitle(@Nullable String str) {
        this.title = str;
    }

    public final int getType() {
        return this.type;
    }

    public final void setType(int i) {
        this.type = i;
    }

    @Nullable
    public final Integer getTypeId() {
        return this.typeId;
    }

    public final void setTypeId(@Nullable Integer num) {
        this.typeId = num;
    }
}
