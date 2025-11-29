package com.seven.movie.commonservice.content.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/seven/movie/commonservice/content/bean/McnInfoq;", "", "moduleId", "", "queryType", "(II)V", "getModuleId", "()I", "setModuleId", "(I)V", "getQueryType", "setQueryType", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "CommonService_release"}, k = 1, mv = {1, 4, 0})
public final class McnInfoq {
    private int moduleId;
    private int queryType;

    public McnInfoq() {
        this(0, 0, 3, null);
    }

    public static /* synthetic */ McnInfoq copy$default(McnInfoq mcnInfoq, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = mcnInfoq.moduleId;
        }
        if ((i3 & 2) != 0) {
            i2 = mcnInfoq.queryType;
        }
        return mcnInfoq.copy(i, i2);
    }

    public final int component1() {
        return this.moduleId;
    }

    public final int component2() {
        return this.queryType;
    }

    @NotNull
    public final McnInfoq copy(int i, int i2) {
        return new McnInfoq(i, i2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof McnInfoq) {
                McnInfoq mcnInfoq = (McnInfoq) obj;
                if (this.moduleId == mcnInfoq.moduleId && this.queryType == mcnInfoq.queryType) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.moduleId * 31) + this.queryType;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("McnInfoq(moduleId=");
        stringBuilder.append(this.moduleId);
        stringBuilder.append(", queryType=");
        stringBuilder.append(this.queryType);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public McnInfoq(int i, int i2) {
        this.moduleId = i;
        this.queryType = i2;
    }

    public final int getModuleId() {
        return this.moduleId;
    }

    public final void setModuleId(int i) {
        this.moduleId = i;
    }

    public /* synthetic */ McnInfoq(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 1) != null) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        this(i, i2);
    }

    public final int getQueryType() {
        return this.queryType;
    }

    public final void setQueryType(int i) {
        this.queryType = i;
    }
}
