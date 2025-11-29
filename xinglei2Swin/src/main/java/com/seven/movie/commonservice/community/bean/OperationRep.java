package com.seven.movie.commonservice.community.bean;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\u001a\u0010\u0005\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/seven/movie/commonservice/community/bean/OperationRep;", "", "opeId", "", "opeType", "saveType", "(III)V", "getOpeId", "()I", "setOpeId", "(I)V", "getOpeType", "setOpeType", "getSaveType", "setSaveType", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "CommonService_release"}, k = 1, mv = {1, 4, 0})
public final class OperationRep {
    private int opeId;
    private int opeType;
    private int saveType;

    public static /* synthetic */ OperationRep copy$default(OperationRep operationRep, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = operationRep.opeId;
        }
        if ((i4 & 2) != 0) {
            i2 = operationRep.opeType;
        }
        if ((i4 & 4) != 0) {
            i3 = operationRep.saveType;
        }
        return operationRep.copy(i, i2, i3);
    }

    public final int component1() {
        return this.opeId;
    }

    public final int component2() {
        return this.opeType;
    }

    public final int component3() {
        return this.saveType;
    }

    @NotNull
    public final OperationRep copy(int i, int i2, int i3) {
        return new OperationRep(i, i2, i3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof OperationRep) {
                OperationRep operationRep = (OperationRep) obj;
                if (this.opeId == operationRep.opeId && this.opeType == operationRep.opeType && this.saveType == operationRep.saveType) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((this.opeId * 31) + this.opeType) * 31) + this.saveType;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("OperationRep(opeId=");
        stringBuilder.append(this.opeId);
        stringBuilder.append(", opeType=");
        stringBuilder.append(this.opeType);
        stringBuilder.append(", saveType=");
        stringBuilder.append(this.saveType);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public OperationRep(int i, int i2, int i3) {
        this.opeId = i;
        this.opeType = i2;
        this.saveType = i3;
    }

    public final int getOpeId() {
        return this.opeId;
    }

    public final int getOpeType() {
        return this.opeType;
    }

    public final void setOpeId(int i) {
        this.opeId = i;
    }

    public final void setOpeType(int i) {
        this.opeType = i;
    }

    public final int getSaveType() {
        return this.saveType;
    }

    public final void setSaveType(int i) {
        this.saveType = i;
    }
}
