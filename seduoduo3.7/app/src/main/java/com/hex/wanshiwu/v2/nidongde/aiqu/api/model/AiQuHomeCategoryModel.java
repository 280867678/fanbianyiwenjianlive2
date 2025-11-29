package com.hex.wanshiwu.v2.nidongde.aiqu.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AiQuHomeCategoryModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.aiqu.api.model.AiQuHomeCategoryModel */
/* loaded from: classes2.dex */
public final class AiQuHomeCategoryModel {

    /* renamed from: id */
    public final int f29277id;
    @NotNull
    public final List<AiQuVideoModel> movies;
    @NotNull
    public final String name;

    public AiQuHomeCategoryModel(int i, @NotNull String name, @NotNull List<AiQuVideoModel> movies) {
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(movies, "movies");
        this.f29277id = i;
        this.name = name;
        this.movies = movies;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AiQuHomeCategoryModel copy$default(AiQuHomeCategoryModel aiQuHomeCategoryModel, int i, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = aiQuHomeCategoryModel.f29277id;
        }
        if ((i2 & 2) != 0) {
            str = aiQuHomeCategoryModel.name;
        }
        if ((i2 & 4) != 0) {
            list = aiQuHomeCategoryModel.movies;
        }
        return aiQuHomeCategoryModel.copy(i, str, list);
    }

    public final int component1() {
        return this.f29277id;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final List<AiQuVideoModel> component3() {
        return this.movies;
    }

    @NotNull
    public final AiQuHomeCategoryModel copy(int i, @NotNull String name, @NotNull List<AiQuVideoModel> movies) {
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(movies, "movies");
        return new AiQuHomeCategoryModel(i, name, movies);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AiQuHomeCategoryModel)) {
            return false;
        }
        AiQuHomeCategoryModel aiQuHomeCategoryModel = (AiQuHomeCategoryModel) obj;
        return this.f29277id == aiQuHomeCategoryModel.f29277id && Intrinsics.m3933a((Object) this.name, (Object) aiQuHomeCategoryModel.name) && Intrinsics.m3933a(this.movies, aiQuHomeCategoryModel.movies);
    }

    public final int getId() {
        return this.f29277id;
    }

    @NotNull
    public final List<AiQuVideoModel> getMovies() {
        return this.movies;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f29277id).hashCode();
        return (((hashCode * 31) + this.name.hashCode()) * 31) + this.movies.hashCode();
    }

    @NotNull
    public String toString() {
        return "AiQuHomeCategoryModel(id=" + this.f29277id + ", name=" + this.name + ", movies=" + this.movies + ')';
    }
}
