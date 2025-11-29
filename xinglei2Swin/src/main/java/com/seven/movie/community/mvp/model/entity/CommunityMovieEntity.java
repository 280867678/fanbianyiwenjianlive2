package com.seven.movie.community.mvp.model.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ2\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/seven/movie/community/mvp/model/entity/CommunityMovieEntity;", "", "coverImg", "", "videoPayNum", "", "duration", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getCoverImg", "()Ljava/lang/String;", "setCoverImg", "(Ljava/lang/String;)V", "getDuration", "()Ljava/lang/Integer;", "setDuration", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getVideoPayNum", "setVideoPayNum", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/seven/movie/community/mvp/model/entity/CommunityMovieEntity;", "equals", "", "other", "hashCode", "toString", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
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
        if (this != obj) {
            if (obj instanceof CommunityMovieEntity) {
                CommunityMovieEntity communityMovieEntity = (CommunityMovieEntity) obj;
                if (Intrinsics.areEqual(this.coverImg, communityMovieEntity.coverImg) && Intrinsics.areEqual(this.videoPayNum, communityMovieEntity.videoPayNum) && Intrinsics.areEqual(this.duration, communityMovieEntity.duration)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.coverImg;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        Integer num = this.videoPayNum;
        hashCode = (hashCode + (num != null ? num.hashCode() : 0)) * 31;
        num = this.duration;
        if (num != null) {
            i = num.hashCode();
        }
        return hashCode + i;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CommunityMovieEntity(coverImg=");
        stringBuilder.append(this.coverImg);
        stringBuilder.append(", videoPayNum=");
        stringBuilder.append(this.videoPayNum);
        stringBuilder.append(", duration=");
        stringBuilder.append(this.duration);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public CommunityMovieEntity(@Nullable String str, @Nullable Integer num, @Nullable Integer num2) {
        this.coverImg = str;
        this.videoPayNum = num;
        this.duration = num2;
    }

    public /* synthetic */ CommunityMovieEntity(String str, Integer num, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != null) {
            str = null;
        }
        if ((i & 2) != null) {
            num = null;
        }
        if ((i & 4) != 0) {
            num2 = null;
        }
        this(str, num, num2);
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
