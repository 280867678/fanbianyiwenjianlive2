package com.qq.ssw.v2.nidongde.aiqu.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: AiQuHomeCategoryModel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.aiqu.api.model.AiQuHomeCategoryModel */
/* loaded from: classes.dex */
public final class AiQuHomeCategoryModel {

    /* renamed from: id */
    private final int f2699id;
    private final List<AiQuVideoModel> movies;
    private final String name;

    public AiQuHomeCategoryModel(int i, String str, List<AiQuVideoModel> list) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(list, "movies");
        this.f2699id = i;
        this.name = str;
        this.movies = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AiQuHomeCategoryModel copy$default(AiQuHomeCategoryModel aiQuHomeCategoryModel, int i, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = aiQuHomeCategoryModel.f2699id;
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
        return this.f2699id;
    }

    public final String component2() {
        return this.name;
    }

    public final List<AiQuVideoModel> component3() {
        return this.movies;
    }

    public final AiQuHomeCategoryModel copy(int i, String str, List<AiQuVideoModel> list) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(list, "movies");
        return new AiQuHomeCategoryModel(i, str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AiQuHomeCategoryModel)) {
            return false;
        }
        AiQuHomeCategoryModel aiQuHomeCategoryModel = (AiQuHomeCategoryModel) obj;
        return this.f2699id == aiQuHomeCategoryModel.f2699id && C5964j.m2157a(this.name, aiQuHomeCategoryModel.name) && C5964j.m2157a(this.movies, aiQuHomeCategoryModel.movies);
    }

    public final int getId() {
        return this.f2699id;
    }

    public final List<AiQuVideoModel> getMovies() {
        return this.movies;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.movies.hashCode() + outline.m3647S(this.name, Integer.hashCode(this.f2699id) * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("AiQuHomeCategoryModel(id=");
        T.append(this.f2699id);
        T.append(", name=");
        T.append(this.name);
        T.append(", movies=");
        return outline.m3651O(T, this.movies, ')');
    }
}
