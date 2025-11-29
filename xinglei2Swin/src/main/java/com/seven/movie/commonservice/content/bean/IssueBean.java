package com.seven.movie.commonservice.content.bean;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SuppressLint({"ParcelCreator"})
@Parcelize
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J5\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020\u0005HÖ\u0001J\u0019\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\fR\u001a\u0010\u0007\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010¨\u0006&"}, d2 = {"Lcom/seven/movie/commonservice/content/bean/IssueBean;", "Landroid/os/Parcelable;", "objId", "", "objName", "", "headImgPath", "workNum", "(ILjava/lang/String;Ljava/lang/String;I)V", "getHeadImgPath", "()Ljava/lang/String;", "setHeadImgPath", "(Ljava/lang/String;)V", "getObjId", "()I", "setObjId", "(I)V", "getObjName", "setObjName", "getWorkNum", "setWorkNum", "component1", "component2", "component3", "component4", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "CommonService_release"}, k = 1, mv = {1, 4, 0})
public final class IssueBean implements Parcelable {
    public static final android.os.Parcelable.Creator CREATOR = new Creator();
    @Nullable
    private String headImgPath;
    private int objId;
    @Nullable
    private String objName;
    private int workNum;

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
    public static class Creator implements android.os.Parcelable.Creator {
        @NotNull
        public final Object createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "in");
            return new IssueBean(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readInt());
        }

        @NotNull
        public final Object[] newArray(int i) {
            return new IssueBean[i];
        }
    }

    public IssueBean() {
        this(0, null, null, 0, 15, null);
    }

    public static /* synthetic */ IssueBean copy$default(IssueBean issueBean, int i, String str, String str2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = issueBean.objId;
        }
        if ((i3 & 2) != 0) {
            str = issueBean.objName;
        }
        if ((i3 & 4) != 0) {
            str2 = issueBean.headImgPath;
        }
        if ((i3 & 8) != 0) {
            i2 = issueBean.workNum;
        }
        return issueBean.copy(i, str, str2, i2);
    }

    public final int component1() {
        return this.objId;
    }

    @Nullable
    public final String component2() {
        return this.objName;
    }

    @Nullable
    public final String component3() {
        return this.headImgPath;
    }

    public final int component4() {
        return this.workNum;
    }

    @NotNull
    public final IssueBean copy(int i, @Nullable String str, @Nullable String str2, int i2) {
        return new IssueBean(i, str, str2, i2);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof IssueBean) {
                IssueBean issueBean = (IssueBean) obj;
                if (this.objId == issueBean.objId && Intrinsics.areEqual(this.objName, issueBean.objName) && Intrinsics.areEqual(this.headImgPath, issueBean.headImgPath) && this.workNum == issueBean.workNum) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = this.objId * 31;
        String str = this.objName;
        int i2 = 0;
        i = (i + (str != null ? str.hashCode() : 0)) * 31;
        str = this.headImgPath;
        if (str != null) {
            i2 = str.hashCode();
        }
        return ((i + i2) * 31) + this.workNum;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("IssueBean(objId=");
        stringBuilder.append(this.objId);
        stringBuilder.append(", objName=");
        stringBuilder.append(this.objName);
        stringBuilder.append(", headImgPath=");
        stringBuilder.append(this.headImgPath);
        stringBuilder.append(", workNum=");
        stringBuilder.append(this.workNum);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.objId);
        parcel.writeString(this.objName);
        parcel.writeString(this.headImgPath);
        parcel.writeInt(this.workNum);
    }

    public IssueBean(int i, @Nullable String str, @Nullable String str2, int i2) {
        this.objId = i;
        this.objName = str;
        this.headImgPath = str2;
        this.workNum = i2;
    }

    public final int getObjId() {
        return this.objId;
    }

    public final void setObjId(int i) {
        this.objId = i;
    }

    @Nullable
    public final String getObjName() {
        return this.objName;
    }

    public final void setObjName(@Nullable String str) {
        this.objName = str;
    }

    @Nullable
    public final String getHeadImgPath() {
        return this.headImgPath;
    }

    public final void setHeadImgPath(@Nullable String str) {
        this.headImgPath = str;
    }

    public /* synthetic */ IssueBean(int i, String str, String str2, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 1) != null) {
            i = 0;
        }
        if ((i3 & 2) != null) {
            str = null;
        }
        if ((i3 & 4) != null) {
            str2 = null;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        this(i, str, str2, i2);
    }

    public final int getWorkNum() {
        return this.workNum;
    }

    public final void setWorkNum(int i) {
        this.workNum = i;
    }
}
