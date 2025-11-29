package com.seven.movie.commonservice.im.bean;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SuppressLint({"ParcelCreator"})
@Parcelize
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B#\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\t\u0010\u0013\u001a\u00020\u0006HÖ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÖ\u0001J\b\u0010\u0019\u001a\u00020\u0003H\u0016J\u0019\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0006HÖ\u0001R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001f"}, d2 = {"Lcom/seven/movie/commonservice/im/bean/DeleteMessageInfo;", "Landroid/os/Parcelable;", "workCode", "", "msgIdList", "", "", "(Ljava/lang/String;Ljava/util/List;)V", "getMsgIdList", "()Ljava/util/List;", "setMsgIdList", "(Ljava/util/List;)V", "getWorkCode", "()Ljava/lang/String;", "setWorkCode", "(Ljava/lang/String;)V", "component1", "component2", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "CommonService_release"}, k = 1, mv = {1, 4, 0})
public final class DeleteMessageInfo implements Parcelable {
    public static final android.os.Parcelable.Creator CREATOR = new Creator();
    @Nullable
    private List<Integer> msgIdList;
    @Nullable
    private String workCode;

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
    public static class Creator implements android.os.Parcelable.Creator {
        @NotNull
        public final Object createFromParcel(@NotNull Parcel parcel) {
            List arrayList;
            Intrinsics.checkNotNullParameter(parcel, "in");
            String readString = parcel.readString();
            if (parcel.readInt() != 0) {
                int readInt = parcel.readInt();
                arrayList = new ArrayList(readInt);
                while (readInt != 0) {
                    arrayList.add(Integer.valueOf(parcel.readInt()));
                    readInt--;
                }
            } else {
                arrayList = null;
            }
            return new DeleteMessageInfo(readString, arrayList);
        }

        @NotNull
        public final Object[] newArray(int i) {
            return new DeleteMessageInfo[i];
        }
    }

    public DeleteMessageInfo() {
        this(null, null, 3, null);
    }

    public static /* synthetic */ DeleteMessageInfo copy$default(DeleteMessageInfo deleteMessageInfo, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = deleteMessageInfo.workCode;
        }
        if ((i & 2) != 0) {
            list = deleteMessageInfo.msgIdList;
        }
        return deleteMessageInfo.copy(str, list);
    }

    @Nullable
    public final String component1() {
        return this.workCode;
    }

    @Nullable
    public final List<Integer> component2() {
        return this.msgIdList;
    }

    @NotNull
    public final DeleteMessageInfo copy(@Nullable String str, @Nullable List<Integer> list) {
        return new DeleteMessageInfo(str, list);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof DeleteMessageInfo) {
                DeleteMessageInfo deleteMessageInfo = (DeleteMessageInfo) obj;
                if (Intrinsics.areEqual(this.workCode, deleteMessageInfo.workCode) && Intrinsics.areEqual(this.msgIdList, deleteMessageInfo.msgIdList)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.workCode;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        List list = this.msgIdList;
        if (list != null) {
            i = list.hashCode();
        }
        return hashCode + i;
    }

    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.workCode);
        Collection<Integer> collection = this.msgIdList;
        if (collection != null) {
            parcel.writeInt(1);
            parcel.writeInt(collection.size());
            for (Integer intValue : collection) {
                parcel.writeInt(intValue.intValue());
            }
            return;
        }
        parcel.writeInt(0);
    }

    public DeleteMessageInfo(@Nullable String str, @Nullable List<Integer> list) {
        this.workCode = str;
        this.msgIdList = list;
    }

    @Nullable
    public final String getWorkCode() {
        return this.workCode;
    }

    public final void setWorkCode(@Nullable String str) {
        this.workCode = str;
    }

    public /* synthetic */ DeleteMessageInfo(String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != null) {
            str = null;
        }
        if ((i & 2) != 0) {
            list = null;
        }
        this(str, list);
    }

    @Nullable
    public final List<Integer> getMsgIdList() {
        return this.msgIdList;
    }

    public final void setMsgIdList(@Nullable List<Integer> list) {
        this.msgIdList = list;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DeleteMessageInfo(workCode=");
        stringBuilder.append(this.workCode);
        stringBuilder.append(", msgIdList=");
        stringBuilder.append(this.msgIdList);
        stringBuilder.append(')');
        return stringBuilder.toString();
    }
}
