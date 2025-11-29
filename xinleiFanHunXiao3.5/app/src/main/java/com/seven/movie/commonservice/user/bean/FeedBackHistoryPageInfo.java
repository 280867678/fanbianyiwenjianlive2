package com.seven.movie.commonservice.user.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u001a\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010#\u001a\u0004\u0018\u00010\u0004R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0006\"\u0004\b\u0013\u0010\bR\u001a\u0010\u0014\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\rR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0006\"\u0004\b\u0019\u0010\bR\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0006\"\u0004\b\u001c\u0010\bR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0006\"\u0004\b\u001f\u0010\bR\u001a\u0010 \u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u000b\"\u0004\b\"\u0010\r¨\u0006$"}, m104d2 = {"Lcom/seven/movie/commonservice/user/bean/FeedBackHistoryPageInfo;", "", "()V", "gmtCreate", "", "getGmtCreate", "()Ljava/lang/String;", "setGmtCreate", "(Ljava/lang/String;)V", "isNewMes", "", "()I", "setNewMes", "(I)V", "qaCfId", "getQaCfId", "setQaCfId", "qaCfName", "getQaCfName", "setQaCfName", "qaId", "getQaId", "setQaId", "qaName", "getQaName", "setQaName", "questionDesc", "getQuestionDesc", "setQuestionDesc", "workCode", "getWorkCode", "setWorkCode", "workStatus", "getWorkStatus", "setWorkStatus", "getQuestionDescData", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class FeedBackHistoryPageInfo {
    @Nullable
    private String gmtCreate;
    private int isNewMes;
    private int qaCfId;
    @Nullable
    private String qaCfName;
    private int qaId;
    @Nullable
    private String qaName;
    @Nullable
    private String questionDesc;
    @Nullable
    private String workCode;
    private int workStatus;

    @Nullable
    public final String getGmtCreate() {
        return this.gmtCreate;
    }

    public final void setGmtCreate(@Nullable String str) {
        this.gmtCreate = str;
    }

    public final int getQaCfId() {
        return this.qaCfId;
    }

    public final void setQaCfId(int i) {
        this.qaCfId = i;
    }

    @Nullable
    public final String getQaCfName() {
        return this.qaCfName;
    }

    public final void setQaCfName(@Nullable String str) {
        this.qaCfName = str;
    }

    public final int getQaId() {
        return this.qaId;
    }

    public final void setQaId(int i) {
        this.qaId = i;
    }

    @Nullable
    public final String getQaName() {
        return this.qaName;
    }

    public final void setQaName(@Nullable String str) {
        this.qaName = str;
    }

    @Nullable
    public final String getQuestionDesc() {
        return this.questionDesc;
    }

    public final void setQuestionDesc(@Nullable String str) {
        this.questionDesc = str;
    }

    @Nullable
    public final String getWorkCode() {
        return this.workCode;
    }

    public final void setWorkCode(@Nullable String str) {
        this.workCode = str;
    }

    public final int getWorkStatus() {
        return this.workStatus;
    }

    public final void setWorkStatus(int i) {
        this.workStatus = i;
    }

    public final int isNewMes() {
        return this.isNewMes;
    }

    public final void setNewMes(int i) {
        this.isNewMes = i;
    }

    @Nullable
    public final String getQuestionDescData() {
        String str;
        String str2 = this.questionDesc;
        if ((str2 != null ? str2.length() : 0) <= 50) {
            return this.questionDesc;
        }
        String str3 = this.questionDesc;
        if (str3 == null) {
            str = null;
        } else if (str3 != null) {
            str = str3.substring(0, 50);
            Intrinsics.checkNotNullExpressionValue(str, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        } else {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        return Intrinsics.stringPlus(str, "...");
    }
}
