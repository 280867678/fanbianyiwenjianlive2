package com.seven.movie.commonservice.p071im.bean;

import com.facebook.common.util.UriUtil;
import com.seven.movie.hotfix.pack.axmleditor.utils.NodeValue;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m233bv = {1, 0, 3}, m232d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001a\u0010\u0018\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\b¨\u0006\u001e"}, m231d2 = {"Lcom/seven/movie/commonservice/im/bean/NoticeInfo;", "", "()V", UriUtil.LOCAL_CONTENT_SCHEME, "", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "fromId", "", "getFromId", "()J", "setFromId", "(J)V", NodeValue.Application.icon, "", "getIcon", "()I", "setIcon", "(I)V", "name", "getName", "setName", "status", "getStatus", "setStatus", "workCode", "getWorkCode", "setWorkCode", "CommonService_release"}, m230k = 1, m229mv = {1, 4, 0})
/* renamed from: com.seven.movie.commonservice.im.bean.NoticeInfo */
/* loaded from: classes10.dex */
public final class NoticeInfo {
    @Nullable
    private String content;
    private long fromId;
    private int icon;
    @Nullable
    private String name;
    private int status;
    @Nullable
    private String workCode;

    public final int getIcon() {
        return this.icon;
    }

    public final void setIcon(int i) {
        this.icon = i;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    public final void setName(@Nullable String str) {
        this.name = str;
    }

    @Nullable
    public final String getContent() {
        return this.content;
    }

    public final void setContent(@Nullable String str) {
        this.content = str;
    }

    public final int getStatus() {
        return this.status;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    @Nullable
    public final String getWorkCode() {
        return this.workCode;
    }

    public final void setWorkCode(@Nullable String str) {
        this.workCode = str;
    }

    public final long getFromId() {
        return this.fromId;
    }

    public final void setFromId(long j) {
        this.fromId = j;
    }
}
