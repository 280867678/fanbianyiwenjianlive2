package com.seven.movie.community.mvp.model.entity;

import com.seven.movie.commonservice.api.ApiConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u001b"}, m104d2 = {"Lcom/seven/movie/community/mvp/model/entity/CommunityTagPageEntity;", "", "id", "", "tagType", "tagName", "", "(IILjava/lang/String;)V", "getId", "()I", "setId", "(I)V", "getTagName", "()Ljava/lang/String;", "setTagName", "(Ljava/lang/String;)V", "getTagType", "setTagType", "component1", "component2", "component3", "copy", "equals", "", ApiConstant.SEARCH_RESULT.OTHER, "hashCode", "toString", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class CommunityTagPageEntity {

    /* renamed from: id */
    private int f2012id;
    @NotNull
    private String tagName;
    private int tagType;

    public static /* synthetic */ CommunityTagPageEntity copy$default(CommunityTagPageEntity communityTagPageEntity, int i, int i2, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = communityTagPageEntity.f2012id;
        }
        if ((i3 & 2) != 0) {
            i2 = communityTagPageEntity.tagType;
        }
        if ((i3 & 4) != 0) {
            str = communityTagPageEntity.tagName;
        }
        return communityTagPageEntity.copy(i, i2, str);
    }

    public final int component1() {
        return this.f2012id;
    }

    public final int component2() {
        return this.tagType;
    }

    @NotNull
    public final String component3() {
        return this.tagName;
    }

    @NotNull
    public final CommunityTagPageEntity copy(int i, int i2, @NotNull String tagName) {
        Intrinsics.checkNotNullParameter(tagName, "tagName");
        return new CommunityTagPageEntity(i, i2, tagName);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommunityTagPageEntity)) {
            return false;
        }
        CommunityTagPageEntity communityTagPageEntity = (CommunityTagPageEntity) obj;
        return this.f2012id == communityTagPageEntity.f2012id && this.tagType == communityTagPageEntity.tagType && Intrinsics.areEqual(this.tagName, communityTagPageEntity.tagName);
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        hashCode = Integer.valueOf(this.f2012id).hashCode();
        hashCode2 = Integer.valueOf(this.tagType).hashCode();
        int i = ((hashCode * 31) + hashCode2) * 31;
        String str = this.tagName;
        return i + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CommunityTagPageEntity(id=" + this.f2012id + ", tagType=" + this.tagType + ", tagName=" + this.tagName + ")";
    }

    public CommunityTagPageEntity(int i, int i2, @NotNull String tagName) {
        Intrinsics.checkNotNullParameter(tagName, "tagName");
        this.f2012id = i;
        this.tagType = i2;
        this.tagName = tagName;
    }

    public final int getId() {
        return this.f2012id;
    }

    @NotNull
    public final String getTagName() {
        return this.tagName;
    }

    public final int getTagType() {
        return this.tagType;
    }

    public final void setId(int i) {
        this.f2012id = i;
    }

    public final void setTagName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tagName = str;
    }

    public final void setTagType(int i) {
        this.tagType = i;
    }
}
