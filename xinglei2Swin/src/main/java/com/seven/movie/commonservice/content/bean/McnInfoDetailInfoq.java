package com.seven.movie.commonservice.content.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\u001a\u0010\u0005\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/seven/movie/commonservice/content/bean/McnInfoDetailInfoq;", "", "objId", "", "queryType", "type", "(III)V", "getObjId", "()I", "setObjId", "(I)V", "getQueryType", "setQueryType", "getType", "setType", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "CommonService_release"}, k = 1, mv = {1, 4, 0})
public final class McnInfoDetailInfoq {
    private int objId;
    private int queryType;
    private int type;

    public McnInfoDetailInfoq() {
        this(0, 0, 0, 7, null);
    }

    public static /* synthetic */ McnInfoDetailInfoq copy$default(McnInfoDetailInfoq mcnInfoDetailInfoq, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = mcnInfoDetailInfoq.objId;
        }
        if ((i4 & 2) != 0) {
            i2 = mcnInfoDetailInfoq.queryType;
        }
        if ((i4 & 4) != 0) {
            i3 = mcnInfoDetailInfoq.type;
        }
        return mcnInfoDetailInfoq.copy(i, i2, i3);
    }

    public final int component1() {
        return this.objId;
    }

    public final int component2() {
        return this.queryType;
    }

    public final int component3() {
        return this.type;
    }

    @NotNull
    public final McnInfoDetailInfoq copy(int i, int i2, int i3) {
        return new McnInfoDetailInfoq(i, i2, i3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof McnInfoDetailInfoq) {
                McnInfoDetailInfoq mcnInfoDetailInfoq = (McnInfoDetailInfoq) obj;
                if (this.objId == mcnInfoDetailInfoq.objId && this.queryType == mcnInfoDetailInfoq.queryType && this.type == mcnInfoDetailInfoq.type) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((this.objId * 31) + this.queryType) * 31) + this.type;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("McnInfoDetailInfoq(objId=");
        stringBuilder.append(this.objId);
        stringBuilder.append(", queryType=");
        stringBuilder.append(this.queryType);
        stringBuilder.append(", type=");
        stringBuilder.append(this.type);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public McnInfoDetailInfoq(int i, int i2, int i3) {
        this.objId = i;
        this.queryType = i2;
        this.type = i3;
    }

    public final int getObjId() {
        return this.objId;
    }

    public final void setObjId(int i) {
        this.objId = i;
    }

    public final int getQueryType() {
        return this.queryType;
    }

    public final void setQueryType(int i) {
        this.queryType = i;
    }

    public /* synthetic */ McnInfoDetailInfoq(int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i4 & 1) != null) {
            i = 0;
        }
        if ((i4 & 2) != null) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = 0;
        }
        this(i, i2, i3);
    }

    public final int getType() {
        return this.type;
    }

    public final void setType(int i) {
        this.type = i;
    }
}
