package com.seven.movie.community.mvp.model.entity.rep;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\tJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003JJ\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\t\u0010$\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\rR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012¨\u0006%"}, d2 = {"Lcom/seven/movie/community/mvp/model/entity/rep/TagDetailRep;", "", "clientFlag", "", "insidePath", "", "tagContent", "tagId", "tagName", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "getClientFlag", "()Ljava/lang/Integer;", "setClientFlag", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getInsidePath", "()Ljava/lang/String;", "setInsidePath", "(Ljava/lang/String;)V", "getTagContent", "setTagContent", "getTagId", "setTagId", "getTagName", "setTagName", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lcom/seven/movie/community/mvp/model/entity/rep/TagDetailRep;", "equals", "", "other", "hashCode", "toString", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class TagDetailRep {
    @Nullable
    private Integer clientFlag;
    @Nullable
    private String insidePath;
    @Nullable
    private String tagContent;
    @Nullable
    private Integer tagId;
    @Nullable
    private String tagName;

    public TagDetailRep() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ TagDetailRep copy$default(TagDetailRep tagDetailRep, Integer num, String str, String str2, Integer num2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            num = tagDetailRep.clientFlag;
        }
        if ((i & 2) != 0) {
            str = tagDetailRep.insidePath;
        }
        String str4 = str;
        if ((i & 4) != 0) {
            str2 = tagDetailRep.tagContent;
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            num2 = tagDetailRep.tagId;
        }
        Integer num3 = num2;
        if ((i & 16) != 0) {
            str3 = tagDetailRep.tagName;
        }
        return tagDetailRep.copy(num, str4, str5, num3, str3);
    }

    @Nullable
    public final Integer component1() {
        return this.clientFlag;
    }

    @Nullable
    public final String component2() {
        return this.insidePath;
    }

    @Nullable
    public final String component3() {
        return this.tagContent;
    }

    @Nullable
    public final Integer component4() {
        return this.tagId;
    }

    @Nullable
    public final String component5() {
        return this.tagName;
    }

    @NotNull
    public final TagDetailRep copy(@Nullable Integer num, @Nullable String str, @Nullable String str2, @Nullable Integer num2, @Nullable String str3) {
        return new TagDetailRep(num, str, str2, num2, str3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof TagDetailRep) {
                TagDetailRep tagDetailRep = (TagDetailRep) obj;
                if (Intrinsics.areEqual(this.clientFlag, tagDetailRep.clientFlag) && Intrinsics.areEqual(this.insidePath, tagDetailRep.insidePath) && Intrinsics.areEqual(this.tagContent, tagDetailRep.tagContent) && Intrinsics.areEqual(this.tagId, tagDetailRep.tagId) && Intrinsics.areEqual(this.tagName, tagDetailRep.tagName)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.clientFlag;
        int i = 0;
        int hashCode = (num != null ? num.hashCode() : 0) * 31;
        String str = this.insidePath;
        hashCode = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        str = this.tagContent;
        hashCode = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        Integer num2 = this.tagId;
        hashCode = (hashCode + (num2 != null ? num2.hashCode() : 0)) * 31;
        str = this.tagName;
        if (str != null) {
            i = str.hashCode();
        }
        return hashCode + i;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TagDetailRep(clientFlag=");
        stringBuilder.append(this.clientFlag);
        stringBuilder.append(", insidePath=");
        stringBuilder.append(this.insidePath);
        stringBuilder.append(", tagContent=");
        stringBuilder.append(this.tagContent);
        stringBuilder.append(", tagId=");
        stringBuilder.append(this.tagId);
        stringBuilder.append(", tagName=");
        stringBuilder.append(this.tagName);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public TagDetailRep(@Nullable Integer num, @Nullable String str, @Nullable String str2, @Nullable Integer num2, @Nullable String str3) {
        this.clientFlag = num;
        this.insidePath = str;
        this.tagContent = str2;
        this.tagId = num2;
        this.tagName = str3;
    }

    public /* synthetic */ TagDetailRep(Integer num, String str, String str2, Integer num2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != null ? null : num, (i & 2) != null ? null : str, (i & 4) != null ? null : str2, (i & 8) != null ? null : num2, (i & 16) != null ? 0 : str3);
    }

    @Nullable
    public final Integer getClientFlag() {
        return this.clientFlag;
    }

    @Nullable
    public final String getInsidePath() {
        return this.insidePath;
    }

    @Nullable
    public final String getTagContent() {
        return this.tagContent;
    }

    @Nullable
    public final Integer getTagId() {
        return this.tagId;
    }

    @Nullable
    public final String getTagName() {
        return this.tagName;
    }

    public final void setClientFlag(@Nullable Integer num) {
        this.clientFlag = num;
    }

    public final void setInsidePath(@Nullable String str) {
        this.insidePath = str;
    }

    public final void setTagContent(@Nullable String str) {
        this.tagContent = str;
    }

    public final void setTagId(@Nullable Integer num) {
        this.tagId = num;
    }

    public final void setTagName(@Nullable String str) {
        this.tagName = str;
    }
}
