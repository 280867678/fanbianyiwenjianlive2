package com.seven.movie.commonservice.comment.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\u0013\u0010\u000b\"\u0004\b\u0014\u0010\r¨\u0006\u0016"}, m104d2 = {"Lcom/seven/movie/commonservice/comment/bean/QQueryComment;", "", "()V", "businessType", "", "getBusinessType", "()I", "setBusinessType", "(I)V", "id", "getId", "()Ljava/lang/Integer;", "setId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "lastId", "getLastId", "setLastId", "vodId", "getVodId", "setVodId", "Companion", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class QQueryComment {
    public static final Companion Companion = new Companion(null);
    public static final int VIDEO_TYPE_COMMUNITY = 3;
    public static final int VIDEO_TYPE_LITTLE = 1;
    public static final int VIDEO_TYPE_LONG = 2;
    private int businessType;
    @Nullable

    /* renamed from: id */
    private Integer f1915id;
    @Nullable
    private Integer lastId;
    @Nullable
    private Integer vodId;

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m104d2 = {"Lcom/seven/movie/commonservice/comment/bean/QQueryComment$Companion;", "", "()V", "VIDEO_TYPE_COMMUNITY", "", "VIDEO_TYPE_LITTLE", "VIDEO_TYPE_LONG", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes10.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final int getBusinessType() {
        return this.businessType;
    }

    public final void setBusinessType(int i) {
        this.businessType = i;
    }

    @Nullable
    public final Integer getLastId() {
        return this.lastId;
    }

    public final void setLastId(@Nullable Integer num) {
        this.lastId = num;
    }

    @Nullable
    public final Integer getVodId() {
        return this.vodId;
    }

    public final void setVodId(@Nullable Integer num) {
        this.vodId = num;
    }

    @Nullable
    public final Integer getId() {
        return this.f1915id;
    }

    public final void setId(@Nullable Integer num) {
        this.f1915id = num;
    }
}
