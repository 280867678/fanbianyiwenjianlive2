package com.seven.movie.commonservice.community.bean;

import com.seven.movie.commonservice.api.ApiConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0017"}, m104d2 = {"Lcom/seven/movie/commonservice/community/bean/TagRep;", "", "id", "", "tagName", "", "(ILjava/lang/String;)V", "getId", "()I", "setId", "(I)V", "getTagName", "()Ljava/lang/String;", "setTagName", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", ApiConstant.SEARCH_RESULT.OTHER, "hashCode", "toString", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class TagRep {

    /* renamed from: id */
    private int f1919id;
    @NotNull
    private String tagName;

    public static /* synthetic */ TagRep copy$default(TagRep tagRep, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = tagRep.f1919id;
        }
        if ((i2 & 2) != 0) {
            str = tagRep.tagName;
        }
        return tagRep.copy(i, str);
    }

    public final int component1() {
        return this.f1919id;
    }

    @NotNull
    public final String component2() {
        return this.tagName;
    }

    @NotNull
    public final TagRep copy(int i, @NotNull String tagName) {
        Intrinsics.checkNotNullParameter(tagName, "tagName");
        return new TagRep(i, tagName);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TagRep)) {
            return false;
        }
        TagRep tagRep = (TagRep) obj;
        return this.f1919id == tagRep.f1919id && Intrinsics.areEqual(this.tagName, tagRep.tagName);
    }

    public int hashCode() {
        int i = this.f1919id * 31;
        String str = this.tagName;
        return i + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TagRep(id=" + this.f1919id + ", tagName=" + this.tagName + ")";
    }

    public TagRep(int i, @NotNull String tagName) {
        Intrinsics.checkNotNullParameter(tagName, "tagName");
        this.f1919id = i;
        this.tagName = tagName;
    }

    public final int getId() {
        return this.f1919id;
    }

    @NotNull
    public final String getTagName() {
        return this.tagName;
    }

    public final void setId(int i) {
        this.f1919id = i;
    }

    public final void setTagName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tagName = str;
    }
}
