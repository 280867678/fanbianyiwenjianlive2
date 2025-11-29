package com.seven.movie.home.mvp.model.entity.rep;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import com.common.use.util.TimeUtils;
import defpackage.C$r8$java8methods$utility$Integer$hashCode$II;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SuppressLint({"ParcelCreator"})
@Parcelize
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010&\u001a\u0004\u0018\u00010\nHÆ\u0003JT\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010(J\t\u0010)\u001a\u00020\u0003HÖ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-HÖ\u0003J\u0006\u0010\f\u001a\u00020\u0007J\t\u0010.\u001a\u00020\u0003HÖ\u0001J\t\u0010/\u001a\u00020\u0007HÖ\u0001J\u0019\u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u001b\u0010\u0011\"\u0004\b\u001c\u0010\u0013R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u00065"}, d2 = {"Lcom/seven/movie/home/mvp/model/entity/rep/ModuleVod;", "Landroid/os/Parcelable;", "duration", "", "id", "imgLocationType", "name", "", "upTime", "vodImgRs", "Lcom/seven/movie/home/mvp/model/entity/rep/VodImgRs;", "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Lcom/seven/movie/home/mvp/model/entity/rep/VodImgRs;)V", "getDuration", "()I", "setDuration", "(I)V", "getId", "()Ljava/lang/Integer;", "setId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getImgLocationType", "setImgLocationType", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getUpTime", "setUpTime", "getVodImgRs", "()Lcom/seven/movie/home/mvp/model/entity/rep/VodImgRs;", "setVodImgRs", "(Lcom/seven/movie/home/mvp/model/entity/rep/VodImgRs;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Lcom/seven/movie/home/mvp/model/entity/rep/VodImgRs;)Lcom/seven/movie/home/mvp/model/entity/rep/ModuleVod;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ModuleVod implements Parcelable {
    public static final android.os.Parcelable.Creator CREATOR = new Creator();
    private int duration;
    @Nullable
    private Integer id;
    @Nullable
    private Integer imgLocationType;
    @Nullable
    private String name;
    @Nullable
    private Integer upTime;
    @Nullable
    private VodImgRs vodImgRs;

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
    public static class Creator implements android.os.Parcelable.Creator {
        @NotNull
        public final Object createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "in");
            return new ModuleVod(parcel.readInt(), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readString(), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readInt() != 0 ? (VodImgRs) VodImgRs.CREATOR.createFromParcel(parcel) : null);
        }

        @NotNull
        public final Object[] newArray(int i) {
            return new ModuleVod[i];
        }
    }

    public ModuleVod() {
        this(0, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ ModuleVod copy$default(ModuleVod moduleVod, int i, Integer num, Integer num2, String str, Integer num3, VodImgRs vodImgRs, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = moduleVod.duration;
        }
        if ((i2 & 2) != 0) {
            num = moduleVod.id;
        }
        Integer num4 = num;
        if ((i2 & 4) != 0) {
            num2 = moduleVod.imgLocationType;
        }
        Integer num5 = num2;
        if ((i2 & 8) != 0) {
            str = moduleVod.name;
        }
        String str2 = str;
        if ((i2 & 16) != 0) {
            num3 = moduleVod.upTime;
        }
        Integer num6 = num3;
        if ((i2 & 32) != 0) {
            vodImgRs = moduleVod.vodImgRs;
        }
        return moduleVod.copy(i, num4, num5, str2, num6, vodImgRs);
    }

    public final int component1() {
        return this.duration;
    }

    @Nullable
    public final Integer component2() {
        return this.id;
    }

    @Nullable
    public final Integer component3() {
        return this.imgLocationType;
    }

    @Nullable
    public final String component4() {
        return this.name;
    }

    @Nullable
    public final Integer component5() {
        return this.upTime;
    }

    @Nullable
    public final VodImgRs component6() {
        return this.vodImgRs;
    }

    @NotNull
    public final ModuleVod copy(int i, @Nullable Integer num, @Nullable Integer num2, @Nullable String str, @Nullable Integer num3, @Nullable VodImgRs vodImgRs) {
        return new ModuleVod(i, num, num2, str, num3, vodImgRs);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof ModuleVod) {
                ModuleVod moduleVod = (ModuleVod) obj;
                if (this.duration == moduleVod.duration && Intrinsics.areEqual(this.id, moduleVod.id) && Intrinsics.areEqual(this.imgLocationType, moduleVod.imgLocationType) && Intrinsics.areEqual(this.name, moduleVod.name) && Intrinsics.areEqual(this.upTime, moduleVod.upTime) && Intrinsics.areEqual(this.vodImgRs, moduleVod.vodImgRs)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int hashCode = C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.duration) * 31;
        Integer num = this.id;
        int i = 0;
        hashCode = (hashCode + (num != null ? num.hashCode() : 0)) * 31;
        num = this.imgLocationType;
        hashCode = (hashCode + (num != null ? num.hashCode() : 0)) * 31;
        String str = this.name;
        hashCode = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        num = this.upTime;
        hashCode = (hashCode + (num != null ? num.hashCode() : 0)) * 31;
        VodImgRs vodImgRs = this.vodImgRs;
        if (vodImgRs != null) {
            i = vodImgRs.hashCode();
        }
        return hashCode + i;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ModuleVod(duration=");
        stringBuilder.append(this.duration);
        stringBuilder.append(", id=");
        stringBuilder.append(this.id);
        stringBuilder.append(", imgLocationType=");
        stringBuilder.append(this.imgLocationType);
        stringBuilder.append(", name=");
        stringBuilder.append(this.name);
        stringBuilder.append(", upTime=");
        stringBuilder.append(this.upTime);
        stringBuilder.append(", vodImgRs=");
        stringBuilder.append(this.vodImgRs);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.duration);
        Integer num = this.id;
        if (num != null) {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        } else {
            parcel.writeInt(0);
        }
        num = this.imgLocationType;
        if (num != null) {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        } else {
            parcel.writeInt(0);
        }
        parcel.writeString(this.name);
        num = this.upTime;
        if (num != null) {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        } else {
            parcel.writeInt(0);
        }
        Parcelable parcelable = this.vodImgRs;
        if (parcelable != null) {
            parcel.writeInt(1);
            parcelable.writeToParcel(parcel, 0);
            return;
        }
        parcel.writeInt(0);
    }

    public ModuleVod(int i, @Nullable Integer num, @Nullable Integer num2, @Nullable String str, @Nullable Integer num3, @Nullable VodImgRs vodImgRs) {
        this.duration = i;
        this.id = num;
        this.imgLocationType = num2;
        this.name = str;
        this.upTime = num3;
        this.vodImgRs = vodImgRs;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final void setDuration(int i) {
        this.duration = i;
    }

    @Nullable
    public final Integer getId() {
        return this.id;
    }

    public final void setId(@Nullable Integer num) {
        this.id = num;
    }

    @Nullable
    public final Integer getImgLocationType() {
        return this.imgLocationType;
    }

    public final void setImgLocationType(@Nullable Integer num) {
        this.imgLocationType = num;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    public final void setName(@Nullable String str) {
        this.name = str;
    }

    @Nullable
    public final Integer getUpTime() {
        return this.upTime;
    }

    public final void setUpTime(@Nullable Integer num) {
        this.upTime = num;
    }

    public /* synthetic */ ModuleVod(int i, Integer num, Integer num2, String str, Integer num3, VodImgRs vodImgRs, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        defaultConstructorMarker = i2 & 1;
        int i3 = 0;
        Integer valueOf = Integer.valueOf(0);
        if (defaultConstructorMarker == null) {
            i3 = i;
        }
        defaultConstructorMarker = (i2 & 2) != 0 ? valueOf : num;
        Integer num4 = (i2 & 4) != 0 ? valueOf : num2;
        Integer num5 = (i2 & 8) != 0 ? null : str;
        if ((i2 & 16) == 0) {
            valueOf = num3;
        }
        this(i3, defaultConstructorMarker, num4, num5, valueOf, (i2 & 32) != 0 ? 0 : vodImgRs);
    }

    @Nullable
    public final VodImgRs getVodImgRs() {
        return this.vodImgRs;
    }

    public final void setVodImgRs(@Nullable VodImgRs vodImgRs) {
        this.vodImgRs = vodImgRs;
    }

    @NotNull
    public final String getDuration() {
        String stringForTime = TimeUtils.stringForTime(this.duration * 1000);
        Intrinsics.checkNotNullExpressionValue(stringForTime, "TimeUtils.stringForTime(… ApiConstant.TIME.SECOND)");
        return stringForTime;
    }
}
