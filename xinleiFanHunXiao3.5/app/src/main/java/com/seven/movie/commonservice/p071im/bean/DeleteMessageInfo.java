package com.seven.movie.commonservice.p071im.bean;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import com.seven.movie.commonservice.api.ApiConstant;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\t\u0010\u0013\u001a\u00020\u0006HÖ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÖ\u0001J\b\u0010\u0019\u001a\u00020\u0003H\u0016J\u0019\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0006HÖ\u0001R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001f"}, m104d2 = {"Lcom/seven/movie/commonservice/im/bean/DeleteMessageInfo;", "Landroid/os/Parcelable;", "workCode", "", "msgIdList", "", "", "(Ljava/lang/String;Ljava/util/List;)V", "getMsgIdList", "()Ljava/util/List;", "setMsgIdList", "(Ljava/util/List;)V", "getWorkCode", "()Ljava/lang/String;", "setWorkCode", "(Ljava/lang/String;)V", "component1", "component2", "copy", "describeContents", "equals", "", ApiConstant.SEARCH_RESULT.OTHER, "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
@SuppressLint({"ParcelCreator"})
/* renamed from: com.seven.movie.commonservice.im.bean.DeleteMessageInfo */
/* loaded from: classes10.dex */
public final class DeleteMessageInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = new Creator();
    @Nullable
    private List<Integer> msgIdList;
    @Nullable
    private String workCode;

    @Metadata(m106bv = {1, 0, 3}, m103k = 3, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.commonservice.im.bean.DeleteMessageInfo$Creator */
    /* loaded from: classes10.dex */
    public static class Creator implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Object createFromParcel(@NotNull Parcel in) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(in, "in");
            String readString = in.readString();
            if (in.readInt() != 0) {
                int readInt = in.readInt();
                arrayList = new ArrayList(readInt);
                while (readInt != 0) {
                    arrayList.add(Integer.valueOf(in.readInt()));
                    readInt--;
                }
            } else {
                arrayList = null;
            }
            return new DeleteMessageInfo(readString, arrayList);
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Object[] newArray(int i) {
            return new DeleteMessageInfo[i];
        }
    }

    public DeleteMessageInfo() {
        this(null, null, 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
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

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeleteMessageInfo)) {
            return false;
        }
        DeleteMessageInfo deleteMessageInfo = (DeleteMessageInfo) obj;
        return Intrinsics.areEqual(this.workCode, deleteMessageInfo.workCode) && Intrinsics.areEqual(this.msgIdList, deleteMessageInfo.msgIdList);
    }

    public int hashCode() {
        String str = this.workCode;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        List<Integer> list = this.msgIdList;
        if (list != null) {
            i = list.hashCode();
        }
        return hashCode + i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.workCode);
        List<Integer> list = this.msgIdList;
        if (list != null) {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            for (Integer num : list) {
                parcel.writeInt(num.intValue());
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
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : list);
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
        return "DeleteMessageInfo(workCode=" + this.workCode + ", msgIdList=" + this.msgIdList + ')';
    }
}
