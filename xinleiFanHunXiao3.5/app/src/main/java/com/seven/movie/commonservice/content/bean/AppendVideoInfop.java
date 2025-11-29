package com.seven.movie.commonservice.content.bean;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B;\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u0019\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0012HÖ\u0001R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\f¨\u0006\u0018"}, m104d2 = {"Lcom/seven/movie/commonservice/content/bean/AppendVideoInfop;", "Landroid/os/Parcelable;", "imgPathList", "", "", "longList", "Lcom/seven/movie/commonservice/content/bean/VideoListp;", "shortList", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getImgPathList", "()Ljava/util/List;", "setImgPathList", "(Ljava/util/List;)V", "getLongList", "setLongList", "getShortList", "setShortList", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
@SuppressLint({"ParcelCreator"})
/* loaded from: classes10.dex */
public final class AppendVideoInfop implements Parcelable {
    public static final Parcelable.Creator CREATOR = new Creator();
    @Nullable
    private List<String> imgPathList;
    @Nullable
    private List<VideoListp> longList;
    @Nullable
    private List<VideoListp> shortList;

    @Metadata(m106bv = {1, 0, 3}, m103k = 3, m102mv = {1, 4, 0})
    /* loaded from: classes10.dex */
    public static class Creator implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Object createFromParcel(@NotNull Parcel in) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(in, "in");
            ArrayList<String> createStringArrayList = in.createStringArrayList();
            ArrayList arrayList2 = null;
            if (in.readInt() != 0) {
                int readInt = in.readInt();
                arrayList = new ArrayList(readInt);
                while (readInt != 0) {
                    arrayList.add((VideoListp) VideoListp.CREATOR.createFromParcel(in));
                    readInt--;
                }
            } else {
                arrayList = null;
            }
            if (in.readInt() != 0) {
                int readInt2 = in.readInt();
                arrayList2 = new ArrayList(readInt2);
                while (readInt2 != 0) {
                    arrayList2.add((VideoListp) VideoListp.CREATOR.createFromParcel(in));
                    readInt2--;
                }
            }
            return new AppendVideoInfop(createStringArrayList, arrayList, arrayList2);
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Object[] newArray(int i) {
            return new AppendVideoInfop[i];
        }
    }

    public AppendVideoInfop() {
        this(null, null, null, 7, null);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeStringList(this.imgPathList);
        List<VideoListp> list = this.longList;
        if (list != null) {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            for (VideoListp videoListp : list) {
                videoListp.writeToParcel(parcel, 0);
            }
        } else {
            parcel.writeInt(0);
        }
        List<VideoListp> list2 = this.shortList;
        if (list2 != null) {
            parcel.writeInt(1);
            parcel.writeInt(list2.size());
            for (VideoListp videoListp2 : list2) {
                videoListp2.writeToParcel(parcel, 0);
            }
            return;
        }
        parcel.writeInt(0);
    }

    public AppendVideoInfop(@Nullable List<String> list, @Nullable List<VideoListp> list2, @Nullable List<VideoListp> list3) {
        this.imgPathList = list;
        this.longList = list2;
        this.shortList = list3;
    }

    @Nullable
    public final List<String> getImgPathList() {
        return this.imgPathList;
    }

    public final void setImgPathList(@Nullable List<String> list) {
        this.imgPathList = list;
    }

    @Nullable
    public final List<VideoListp> getLongList() {
        return this.longList;
    }

    public final void setLongList(@Nullable List<VideoListp> list) {
        this.longList = list;
    }

    public /* synthetic */ AppendVideoInfop(List list, List list2, List list3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : list2, (i & 4) != 0 ? null : list3);
    }

    @Nullable
    public final List<VideoListp> getShortList() {
        return this.shortList;
    }

    public final void setShortList(@Nullable List<VideoListp> list) {
        this.shortList = list;
    }
}
