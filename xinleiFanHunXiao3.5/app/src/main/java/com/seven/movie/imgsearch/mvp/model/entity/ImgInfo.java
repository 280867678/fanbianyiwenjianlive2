package com.seven.movie.imgsearch.mvp.model.entity;

import com.seven.movie.commonsdk.core.EventBusHub;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001e\u001a\u00020\u0004H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R\u001a\u0010\u001b\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\b¨\u0006\u001f"}, m104d2 = {"Lcom/seven/movie/imgsearch/mvp/model/entity/ImgInfo;", "", "()V", EventBusHub.AVATAR_URL, "", "getAvatar_url", "()Ljava/lang/String;", "setAvatar_url", "(Ljava/lang/String;)V", "id", "getId", "setId", "name", "getName", "setName", "other_name", "getOther_name", "setOther_name", "percentage", "", "getPercentage", "()I", "setPercentage", "(I)V", "type", "getType", "setType", "url", "getUrl", "setUrl", "toString", "module_img_search_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes13.dex */
public final class ImgInfo {
    private int percentage;
    private int type;
    @NotNull

    /* renamed from: id */
    private String f2307id = "";
    @NotNull
    private String name = "";
    @NotNull
    private String other_name = "";
    @NotNull
    private String avatar_url = "";
    @NotNull
    private String url = "";

    @NotNull
    public final String getId() {
        return this.f2307id;
    }

    public final void setId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f2307id = str;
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
        return "ImgInfo(id='" + this.f2307id + "', type=" + this.type + ", name='" + this.name + "', other_name='" + this.other_name + "', avatar_url='" + this.avatar_url + "', percentage=" + this.percentage + ", url='" + this.url + "')";
    }
}
