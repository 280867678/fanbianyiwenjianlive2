package com.seven.movie.community.mvp.model.entity;

import com.seven.movie.commonservice.api.ApiConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ2\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000f¨\u0006\u001d"}, m104d2 = {"Lcom/seven/movie/community/mvp/model/entity/CommunityMovieEntity;", "", "coverImg", "", "videoPayNum", "", "duration", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getCoverImg", "()Ljava/lang/String;", "setCoverImg", "(Ljava/lang/String;)V", "getDuration", "()Ljava/lang/Integer;", "setDuration", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getVideoPayNum", "setVideoPayNum", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/seven/movie/community/mvp/model/entity/CommunityMovieEntity;", "equals", "", ApiConstant.SEARCH_RESULT.OTHER, "hashCode", "toString", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class CommunityMovieEntity {
    @Nullable
    private String coverImg;
    @Nullable
    private Integer duration;
    @Nullable
    private Integer videoPayNum;

    public CommunityMovieEntity() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ CommunityMovieEntity copy$default(CommunityMovieEntity communityMovieEntity, String str, Integer num, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = communityMovieEntity.coverImg;
        }
        if ((i & 2) != 0) {
            num = communityMovieEntity.videoPayNum;
        }
        if ((i & 4) != 0) {
            num2 = communityMovieEntity.duration;
        }
        return communityMovieEntity.copy(str, num, num2);
    }

    @Nullable
    public final String component1() {
        return this.coverImg;
    }

    @Nullable
    public final Integer component2() {
        return this.videoPayNum;
    }

    @Nullable
    public final Integer component3() {
        return this.duration;
    }

    @NotNull
    public final CommunityMovieEntity copy(@Nullable String str, @Nullable Integer num, @Nullable Integer num2) {
        return new CommunityMovieEntity(str, num, num2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommunityMovieEntity)) {
            return false;
        }
        CommunityMovieEntity communityMovieEntity = (CommunityMovieEntity) obj;
        return Intrinsics.areEqual(this.coverImg, communityMovieEntity.coverImg) && Intrinsics.areEqual(this.videoPayNum, communityMovieEntity.videoPayNum) && Intrinsics.areEqual(this.duration, communityMovieEntity.duration);
    }

    public int hashCode() {
        String str = this.coverImg;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        Integer num = this.videoPayNum;
        int hashCode2 = (hashCode + (num != null ? num.hashCode() : 0)) * 31;
        Integer num2 = this.duration;
        if (num2 != null) {
            i = num2.hashCode();
        }
        return hashCode2 + i;
    }

    @NotNull
    public String toString() {
        return "CommunityMovieEntity(coverImg=" + this.coverImg + ", videoPayNum=" + this.videoPayNum + ", duration=" + this.duration + ")";
    }

    public CommunityMovieEntity(@Nullable String str, @Nullable Integer num, @Nullable Integer num2) {
        this.coverImg = str;
        this.videoPayNum = num;
        this.duration = num2;
    }

    public /* synthetic */ CommunityMovieEntity(String str, Integer num, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : num2);
    }

    @Nullable
    public final String getCoverImg() {
        return this.coverImg;
    }

    @Nullable
    public final Integer getDuration() {
        return this.duration;
    }

    @Nullable
    public final Integer getVideoPayNum() {
        return this.videoPayNum;
    }

    public final void setCoverImg(@Nullable String str) {
        this.coverImg = str;
    }

    public final void setDuration(@Nullable Integer num) {
        this.duration = num;
    }

    public final void setVideoPayNum(@Nullable Integer num) {
        this.videoPayNum = num;
    }
}
