package com.seven.movie.imgsearch.mvp.model.entity;

import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m104d2 = {"Lcom/seven/movie/imgsearch/mvp/model/entity/Actors;", "", "()V", "actors", "", "Lcom/seven/movie/imgsearch/mvp/model/entity/ImgInfo;", "getActors", "()Ljava/util/List;", "setActors", "(Ljava/util/List;)V", "official_url", "", "getOfficial_url", "()Ljava/lang/String;", "setOfficial_url", "(Ljava/lang/String;)V", "module_img_search_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes13.dex */
public final class Actors {
    @Nullable
    private List<ImgInfo> actors;
    @Nullable
    private String official_url;

    @Nullable
    public final List<ImgInfo> getActors() {
        return this.actors;
    }

    public final void setActors(@Nullable List<ImgInfo> list) {
        this.actors = list;
    }

    @Nullable
    public final String getOfficial_url() {
        return this.official_url;
    }

    public final void setOfficial_url(@Nullable String str) {
        this.official_url = str;
    }
}
