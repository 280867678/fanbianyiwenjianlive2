package com.seven.movie.home.mvp.model.entity.rep;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import com.common.use.util.TimeUtils;
import com.seven.movie.commonservice.api.ApiConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010&\u001a\u0004\u0018\u00010\nHÆ\u0003JT\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010(J\t\u0010)\u001a\u00020\u0003HÖ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-HÖ\u0003J\u0006\u0010\f\u001a\u00020\u0007J\t\u0010.\u001a\u00020\u0003HÖ\u0001J\t\u0010/\u001a\u00020\u0007HÖ\u0001J\u0019\u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u001b\u0010\u0011\"\u0004\b\u001c\u0010\u0013R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u00065"}, d2 = {"Lcom/seven/movie/home/mvp/model/entity/rep/ModuleVod;", "Landroid/os/Parcelable;", "duration", "", "id", "imgLocationType", "name", "", "upTime", "vodImgRs", "Lcom/seven/movie/home/mvp/model/entity/rep/VodImgRs;", "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Lcom/seven/movie/home/mvp/model/entity/rep/VodImgRs;)V", "getDuration", "()I", "setDuration", "(I)V", "getId", "()Ljava/lang/Integer;", "setId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getImgLocationType", "setImgLocationType", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getUpTime", "setUpTime", "getVodImgRs", "()Lcom/seven/movie/home/mvp/model/entity/rep/VodImgRs;", "setVodImgRs", "(Lcom/seven/movie/home/mvp/model/entity/rep/VodImgRs;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Lcom/seven/movie/home/mvp/model/entity/rep/VodImgRs;)Lcom/seven/movie/home/mvp/model/entity/rep/ModuleVod;", "describeContents", "equals", "", ApiConstant.SEARCH_RESULT.OTHER, "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
@SuppressLint({"ParcelCreator"})
/* loaded from: classes11.dex */
public final class ModuleVod implements Parcelable {
    public static final Parcelable.Creator CREATOR = new Creator();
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
    /* loaded from: classes11.dex */
    public static class Creator implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Object createFromParcel(@NotNull Parcel in) {
            Intrinsics.checkNotNullParameter(in, "in");
            return new ModuleVod(in.readInt(), in.readInt() != 0 ? Integer.valueOf(in.readInt()) : null, in.readInt() != 0 ? Integer.valueOf(in.readInt()) : null, in.readString(), in.readInt() != 0 ? Integer.valueOf(in.readInt()) : null, in.readInt() != 0 ? (VodImgRs) VodImgRs.CREATOR.createFromParcel(in) : null);
        }

        @Override // android.os.Parcelable.Creator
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
        if ((i2 & 4) != 0) {
            num2 = moduleVod.imgLocationType;
        }
        if ((i2 & 8) != 0) {
            str = moduleVod.name;
        }
        if ((i2 & 16) != 0) {
            num3 = moduleVod.upTime;
        }
        if ((i2 & 32) != 0) {
            vodImgRs = moduleVod.vodImgRs;
        }
        return moduleVod.copy(i, num, num2, str, num3, vodImgRs);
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

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ModuleVod)) {
            return false;
        }
        ModuleVod moduleVod = (ModuleVod) obj;
        return this.duration == moduleVod.duration && Intrinsics.areEqual(this.id, moduleVod.id) && Intrinsics.areEqual(this.imgLocationType, moduleVod.imgLocationType) && Intrinsics.areEqual(this.name, moduleVod.name) && Intrinsics.areEqual(this.upTime, moduleVod.upTime) && Intrinsics.areEqual(this.vodImgRs, moduleVod.vodImgRs);
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.duration).hashCode();
        int i = hashCode * 31;
        Integer num = this.id;
        int i2 = 0;
        int hashCode2 = (i + (num != null ? num.hashCode() : 0)) * 31;
        Integer num2 = this.imgLocationType;
        int hashCode3 = (hashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31;
        String str = this.name;
        int hashCode4 = (hashCode3 + (str != null ? str.hashCode() : 0)) * 31;
        Integer num3 = this.upTime;
        int hashCode5 = (hashCode4 + (num3 != null ? num3.hashCode() : 0)) * 31;
        VodImgRs vodImgRs = this.vodImgRs;
        if (vodImgRs != null) {
            i2 = vodImgRs.hashCode();
        }
        return hashCode5 + i2;
    }

    @NotNull
    public String toString() {
        return "ModuleVod(duration=" + this.duration + ", id=" + this.id + ", imgLocationType=" + this.imgLocationType + ", name=" + this.name + ", upTime=" + this.upTime + ", vodImgRs=" + this.vodImgRs + ")";
    }

    @Override // android.os.Parcelable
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
        Integer num2 = this.imgLocationType;
        if (num2 != null) {
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        } else {
            parcel.writeInt(0);
        }
        parcel.writeString(this.name);
        Integer num3 = this.upTime;
        if (num3 != null) {
            parcel.writeInt(1);
            parcel.writeInt(num3.intValue());
        } else {
            parcel.writeInt(0);
        }
        VodImgRs vodImgRs = this.vodImgRs;
        if (vodImgRs != null) {
            parcel.writeInt(1);
            vodImgRs.writeToParcel(parcel, 0);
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

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ ModuleVod(int r5, java.lang.Integer r6, java.lang.Integer r7, java.lang.String r8, java.lang.Integer r9, com.seven.movie.home.mvp.model.entity.rep.VodImgRs r10, int r11, kotlin.jvm.internal.DefaultConstructorMarker r12) {
        /*
            r4 = this;
            r12 = r11 & 1
            r0 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            if (r12 == 0) goto L_0x000a
            goto L_0x000b
        L_0x000a:
            r0 = r5
        L_0x000b:
            r5 = r11 & 2
            if (r5 == 0) goto L_0x0011
            r12 = r1
            goto L_0x0012
        L_0x0011:
            r12 = r6
        L_0x0012:
            r5 = r11 & 4
            if (r5 == 0) goto L_0x0018
            r2 = r1
            goto L_0x0019
        L_0x0018:
            r2 = r7
        L_0x0019:
            r5 = r11 & 8
            r6 = 0
            if (r5 == 0) goto L_0x0020
            r3 = r6
            goto L_0x0021
        L_0x0020:
            r3 = r8
        L_0x0021:
            r5 = r11 & 16
            if (r5 == 0) goto L_0x0026
            goto L_0x0027
        L_0x0026:
            r1 = r9
        L_0x0027:
            r5 = r11 & 32
            if (r5 == 0) goto L_0x002d
            r11 = r6
            goto L_0x002e
        L_0x002d:
            r11 = r10
        L_0x002e:
            r5 = r4
            r6 = r0
            r7 = r12
            r8 = r2
            r9 = r3
            r10 = r1
            r5.<init>(r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.home.mvp.model.entity.rep.ModuleVod.<init>(int, java.lang.Integer, java.lang.Integer, java.lang.String, java.lang.Integer, com.seven.movie.home.mvp.model.entity.rep.VodImgRs, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    @Nullable
    public final VodImgRs getVodImgRs() {
        return this.vodImgRs;
    }

    public final void setVodImgRs(@Nullable VodImgRs vodImgRs) {
        this.vodImgRs = vodImgRs;
    }

    @NotNull
    /* renamed from: getDuration  reason: collision with other method in class */
    public final String m0getDuration() {
        String stringForTime = TimeUtils.stringForTime(this.duration * 1000);
        Intrinsics.checkNotNullExpressionValue(stringForTime, "TimeUtils.stringForTime(… ApiConstant.TIME.SECOND)");
        return stringForTime;
    }
}
