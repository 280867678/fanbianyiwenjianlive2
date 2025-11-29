package com.qq.ssw.v2.nidongde.manmanlu.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: ManManLuHanManComicsResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuHanManComicsResponse */
/* loaded from: classes.dex */
public final class ManManLuHanManComicsResponse {
    private final List<ManManLuShouYeCategoryResponse> category;
    private final ManManLuComicsResponse korea_end;
    private final ManManLuComicsResponse korea_serial;

    /* renamed from: new  reason: not valid java name */
    private final ManManLuComicsResponse f27671new;
    private final ManManLuComicsResponse ranking;
    private final ManManLuComicsResponse recommend;

    public ManManLuHanManComicsResponse(ManManLuComicsResponse manManLuComicsResponse, ManManLuComicsResponse manManLuComicsResponse2, ManManLuComicsResponse manManLuComicsResponse3, ManManLuComicsResponse manManLuComicsResponse4, ManManLuComicsResponse manManLuComicsResponse5, List<ManManLuShouYeCategoryResponse> list) {
        C5964j.m2153e(manManLuComicsResponse, "new");
        C5964j.m2153e(manManLuComicsResponse2, "korea_serial");
        C5964j.m2153e(manManLuComicsResponse3, "korea_end");
        C5964j.m2153e(manManLuComicsResponse4, "ranking");
        C5964j.m2153e(manManLuComicsResponse5, "recommend");
        C5964j.m2153e(list, "category");
        this.f27671new = manManLuComicsResponse;
        this.korea_serial = manManLuComicsResponse2;
        this.korea_end = manManLuComicsResponse3;
        this.ranking = manManLuComicsResponse4;
        this.recommend = manManLuComicsResponse5;
        this.category = list;
    }

    public static /* synthetic */ ManManLuHanManComicsResponse copy$default(ManManLuHanManComicsResponse manManLuHanManComicsResponse, ManManLuComicsResponse manManLuComicsResponse, ManManLuComicsResponse manManLuComicsResponse2, ManManLuComicsResponse manManLuComicsResponse3, ManManLuComicsResponse manManLuComicsResponse4, ManManLuComicsResponse manManLuComicsResponse5, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            manManLuComicsResponse = manManLuHanManComicsResponse.f27671new;
        }
        if ((i & 2) != 0) {
            manManLuComicsResponse2 = manManLuHanManComicsResponse.korea_serial;
        }
        ManManLuComicsResponse manManLuComicsResponse6 = manManLuComicsResponse2;
        if ((i & 4) != 0) {
            manManLuComicsResponse3 = manManLuHanManComicsResponse.korea_end;
        }
        ManManLuComicsResponse manManLuComicsResponse7 = manManLuComicsResponse3;
        if ((i & 8) != 0) {
            manManLuComicsResponse4 = manManLuHanManComicsResponse.ranking;
        }
        ManManLuComicsResponse manManLuComicsResponse8 = manManLuComicsResponse4;
        if ((i & 16) != 0) {
            manManLuComicsResponse5 = manManLuHanManComicsResponse.recommend;
        }
        ManManLuComicsResponse manManLuComicsResponse9 = manManLuComicsResponse5;
        List<ManManLuShouYeCategoryResponse> list2 = list;
        if ((i & 32) != 0) {
            list2 = manManLuHanManComicsResponse.category;
        }
        return manManLuHanManComicsResponse.copy(manManLuComicsResponse, manManLuComicsResponse6, manManLuComicsResponse7, manManLuComicsResponse8, manManLuComicsResponse9, list2);
    }

    public final ManManLuComicsResponse component1() {
        return this.f27671new;
    }

    public final ManManLuComicsResponse component2() {
        return this.korea_serial;
    }

    public final ManManLuComicsResponse component3() {
        return this.korea_end;
    }

    public final ManManLuComicsResponse component4() {
        return this.ranking;
    }

    public final ManManLuComicsResponse component5() {
        return this.recommend;
    }

    public final List<ManManLuShouYeCategoryResponse> component6() {
        return this.category;
    }

    public final ManManLuHanManComicsResponse copy(ManManLuComicsResponse manManLuComicsResponse, ManManLuComicsResponse manManLuComicsResponse2, ManManLuComicsResponse manManLuComicsResponse3, ManManLuComicsResponse manManLuComicsResponse4, ManManLuComicsResponse manManLuComicsResponse5, List<ManManLuShouYeCategoryResponse> list) {
        C5964j.m2153e(manManLuComicsResponse, "new");
        C5964j.m2153e(manManLuComicsResponse2, "korea_serial");
        C5964j.m2153e(manManLuComicsResponse3, "korea_end");
        C5964j.m2153e(manManLuComicsResponse4, "ranking");
        C5964j.m2153e(manManLuComicsResponse5, "recommend");
        C5964j.m2153e(list, "category");
        return new ManManLuHanManComicsResponse(manManLuComicsResponse, manManLuComicsResponse2, manManLuComicsResponse3, manManLuComicsResponse4, manManLuComicsResponse5, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ManManLuHanManComicsResponse)) {
            return false;
        }
        ManManLuHanManComicsResponse manManLuHanManComicsResponse = (ManManLuHanManComicsResponse) obj;
        return C5964j.m2157a(this.f27671new, manManLuHanManComicsResponse.f27671new) && C5964j.m2157a(this.korea_serial, manManLuHanManComicsResponse.korea_serial) && C5964j.m2157a(this.korea_end, manManLuHanManComicsResponse.korea_end) && C5964j.m2157a(this.ranking, manManLuHanManComicsResponse.ranking) && C5964j.m2157a(this.recommend, manManLuHanManComicsResponse.recommend) && C5964j.m2157a(this.category, manManLuHanManComicsResponse.category);
    }

    public final List<ManManLuShouYeCategoryResponse> getCategory() {
        return this.category;
    }

    public final ManManLuComicsResponse getKorea_end() {
        return this.korea_end;
    }

    public final ManManLuComicsResponse getKorea_serial() {
        return this.korea_serial;
    }

    public final ManManLuComicsResponse getNew() {
        return this.f27671new;
    }

    public final ManManLuComicsResponse getRanking() {
        return this.ranking;
    }

    public final ManManLuComicsResponse getRecommend() {
        return this.recommend;
    }

    public int hashCode() {
        int hashCode = this.korea_serial.hashCode();
        int hashCode2 = this.korea_end.hashCode();
        int hashCode3 = this.ranking.hashCode();
        int hashCode4 = this.recommend.hashCode();
        return this.category.hashCode() + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + (this.f27671new.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("ManManLuHanManComicsResponse(new=");
        T.append(this.f27671new);
        T.append(", korea_serial=");
        T.append(this.korea_serial);
        T.append(", korea_end=");
        T.append(this.korea_end);
        T.append(", ranking=");
        T.append(this.ranking);
        T.append(", recommend=");
        T.append(this.recommend);
        T.append(", category=");
        return outline.m3651O(T, this.category, ')');
    }
}
