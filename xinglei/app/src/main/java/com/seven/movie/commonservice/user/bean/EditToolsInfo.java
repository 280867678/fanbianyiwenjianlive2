package com.seven.movie.commonservice.user.bean;

import com.alipay.sdk.widget.j;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b \u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0015\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000eR\u001a\u0010\u001b\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\f\"\u0004\b \u0010\u000eR\u001a\u0010!\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0006\"\u0004\b#\u0010\bR\u001c\u0010$\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\f\"\u0004\b&\u0010\u000eR\u001a\u0010'\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0006\"\u0004\b)\u0010\b¨\u0006*"}, d2 = {"Lcom/seven/movie/commonservice/user/bean/EditToolsInfo;", "", "()V", "difficulty", "", "getDifficulty", "()I", "setDifficulty", "(I)V", "gmtCreate", "", "getGmtCreate", "()Ljava/lang/String;", "setGmtCreate", "(Ljava/lang/String;)V", "gmtModified", "getGmtModified", "setGmtModified", "iconUrl", "getIconUrl", "setIconUrl", "id", "getId", "setId", "linkUrl", "getLinkUrl", "setLinkUrl", "orderNum", "getOrderNum", "setOrderNum", "remark", "getRemark", "setRemark", TransferTable.COLUMN_STATE, "getState", "setState", "title", "getTitle", j.d, "type", "getType", "setType", "CommonService_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class EditToolsInfo {
    private int difficulty;
    @Nullable
    private String gmtCreate;
    @Nullable
    private String gmtModified;
    @Nullable
    private String iconUrl;
    private int id;
    @Nullable
    private String linkUrl;
    private int orderNum;
    @Nullable
    private String remark;
    private int state;
    @Nullable
    private String title;
    private int type;

    public final int getDifficulty() {
        return this.difficulty;
    }

    public final void setDifficulty(int i) {
        this.difficulty = i;
    }

    @Nullable
    public final String getGmtCreate() {
        return this.gmtCreate;
    }

    public final void setGmtCreate(@Nullable String str) {
        this.gmtCreate = str;
    }

    @Nullable
    public final String getGmtModified() {
        return this.gmtModified;
    }

    public final void setGmtModified(@Nullable String str) {
        this.gmtModified = str;
    }

    @Nullable
    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final void setIconUrl(@Nullable String str) {
        this.iconUrl = str;
    }

    public final int getId() {
        return this.id;
    }

    public final void setId(int i) {
        this.id = i;
    }

    @Nullable
    public final String getLinkUrl() {
        return this.linkUrl;
    }

    public final void setLinkUrl(@Nullable String str) {
        this.linkUrl = str;
    }

    public final int getOrderNum() {
        return this.orderNum;
    }

    public final void setOrderNum(int i) {
        this.orderNum = i;
    }

    @Nullable
    public final String getRemark() {
        return this.remark;
    }

    public final void setRemark(@Nullable String str) {
        this.remark = str;
    }

    public final int getState() {
        return this.state;
    }

    public final void setState(int i) {
        this.state = i;
    }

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
}
