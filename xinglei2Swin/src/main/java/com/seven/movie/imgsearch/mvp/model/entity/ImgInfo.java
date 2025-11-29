package com.seven.movie.imgsearch.mvp.model.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001e\u001a\u00020\u0004H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001a\u0010\u0012\u001a\u00020\u0013X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0013X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R\u001a\u0010\u001b\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\b¨\u0006\u001f"}, d2 = {"Lcom/seven/movie/imgsearch/mvp/model/entity/ImgInfo;", "", "()V", "avatar_url", "", "getAvatar_url", "()Ljava/lang/String;", "setAvatar_url", "(Ljava/lang/String;)V", "id", "getId", "setId", "name", "getName", "setName", "other_name", "getOther_name", "setOther_name", "percentage", "", "getPercentage", "()I", "setPercentage", "(I)V", "type", "getType", "setType", "url", "getUrl", "setUrl", "toString", "module_img_search_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ImgInfo {
    @NotNull
    private String avatar_url;
    @NotNull
    private String id;
    @NotNull
    private String name;
    @NotNull
    private String other_name;
    private int percentage;
    private int type;
    @NotNull
    private String url;

    public ImgInfo() {
        String str = "";
        this.id = str;
        this.name = str;
        this.other_name = str;
        this.avatar_url = str;
        this.url = str;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final void setId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final int getType() {
        return this.type;
    }

    public final void setType(int i) {
        this.type = i;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final void setName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    @NotNull
    public final String getOther_name() {
        return this.other_name;
    }

    public final void setOther_name(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.other_name = str;
    }

    @NotNull
    public final String getAvatar_url() {
        return this.avatar_url;
    }

    public final void setAvatar_url(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.avatar_url = str;
    }

    public final int getPercentage() {
        return this.percentage;
    }

    public final void setPercentage(int i) {
        this.percentage = i;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public final void setUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.url = str;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ImgInfo(id='");
        stringBuilder.append(this.id);
        stringBuilder.append("', type=");
        stringBuilder.append(this.type);
        stringBuilder.append(", name='");
        stringBuilder.append(this.name);
        stringBuilder.append("', other_name='");
        stringBuilder.append(this.other_name);
        stringBuilder.append("', avatar_url='");
        stringBuilder.append(this.avatar_url);
        stringBuilder.append("', percentage=");
        stringBuilder.append(this.percentage);
        stringBuilder.append(", url='");
        stringBuilder.append(this.url);
        stringBuilder.append("')");
        return stringBuilder.toString();
    }
}
