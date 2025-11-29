package com.seven.movie.community.mvp.model.entity;

import defpackage.C$r8$java8methods$utility$Integer$hashCode$II;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/seven/movie/community/mvp/model/entity/CommunityTagPageEntity;", "", "id", "", "tagType", "tagName", "", "(IILjava/lang/String;)V", "getId", "()I", "setId", "(I)V", "getTagName", "()Ljava/lang/String;", "setTagName", "(Ljava/lang/String;)V", "getTagType", "setTagType", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityTagPageEntity {
    private int id;
    @NotNull
    private String tagName;
    private int tagType;

    public static /* synthetic */ CommunityTagPageEntity copy$default(CommunityTagPageEntity communityTagPageEntity, int i, int i2, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = communityTagPageEntity.id;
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
        return this.id;
    }

    public final int component2() {
        return this.tagType;
    }

    @NotNull
    public final String component3() {
        return this.tagName;
    }

    @NotNull
    public final CommunityTagPageEntity copy(int i, int i2, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "tagName");
        return new CommunityTagPageEntity(i, i2, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof CommunityTagPageEntity) {
                CommunityTagPageEntity communityTagPageEntity = (CommunityTagPageEntity) obj;
                if (this.id == communityTagPageEntity.id && this.tagType == communityTagPageEntity.tagType && Intrinsics.areEqual(this.tagName, communityTagPageEntity.tagName)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int hashCode = ((C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.id) * 31) + C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.tagType)) * 31;
        String str = this.tagName;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CommunityTagPageEntity(id=");
        stringBuilder.append(this.id);
        stringBuilder.append(", tagType=");
        stringBuilder.append(this.tagType);
        stringBuilder.append(", tagName=");
        stringBuilder.append(this.tagName);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public CommunityTagPageEntity(int i, int i2, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "tagName");
        this.id = i;
        this.tagType = i2;
        this.tagName = str;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final String getTagName() {
        return this.tagName;
    }

    public final int getTagType() {
        return this.tagType;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final void setTagName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tagName = str;
    }

    public final void setTagType(int i) {
        this.tagType = i;
    }
}
