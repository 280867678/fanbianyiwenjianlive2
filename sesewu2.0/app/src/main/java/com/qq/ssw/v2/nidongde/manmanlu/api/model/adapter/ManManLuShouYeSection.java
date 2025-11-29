package com.qq.ssw.v2.nidongde.manmanlu.api.model.adapter;

import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuComic;
import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: ManManLuShouYeSection.kt */
/* renamed from: com.qq.ssw.v2.nidongde.manmanlu.api.model.adapter.ManManLuShouYeSection */
/* loaded from: classes.dex */
public final class ManManLuShouYeSection {
    private final String actionFrom;
    private final List<ManManLuComic> comics;
    private final String requestMoreParam;
    private final String title;

    public ManManLuShouYeSection(String str, String str2, String str3, List<ManManLuComic> list) {
        C5964j.m2153e(str, "actionFrom");
        C5964j.m2153e(str2, "title");
        C5964j.m2153e(str3, "requestMoreParam");
        C5964j.m2153e(list, "comics");
        this.actionFrom = str;
        this.title = str2;
        this.requestMoreParam = str3;
        this.comics = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ManManLuShouYeSection copy$default(ManManLuShouYeSection manManLuShouYeSection, String str, String str2, String str3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = manManLuShouYeSection.actionFrom;
        }
        if ((i & 2) != 0) {
            str2 = manManLuShouYeSection.title;
        }
        if ((i & 4) != 0) {
            str3 = manManLuShouYeSection.requestMoreParam;
        }
        if ((i & 8) != 0) {
            list = manManLuShouYeSection.comics;
        }
        return manManLuShouYeSection.copy(str, str2, str3, list);
    }

    public final String component1() {
        return this.actionFrom;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.requestMoreParam;
    }

    public final List<ManManLuComic> component4() {
        return this.comics;
    }

    public final ManManLuShouYeSection copy(String str, String str2, String str3, List<ManManLuComic> list) {
        C5964j.m2153e(str, "actionFrom");
        C5964j.m2153e(str2, "title");
        C5964j.m2153e(str3, "requestMoreParam");
        C5964j.m2153e(list, "comics");
        return new ManManLuShouYeSection(str, str2, str3, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ManManLuShouYeSection)) {
            return false;
        }
        ManManLuShouYeSection manManLuShouYeSection = (ManManLuShouYeSection) obj;
        return C5964j.m2157a(this.actionFrom, manManLuShouYeSection.actionFrom) && C5964j.m2157a(this.title, manManLuShouYeSection.title) && C5964j.m2157a(this.requestMoreParam, manManLuShouYeSection.requestMoreParam) && C5964j.m2157a(this.comics, manManLuShouYeSection.comics);
    }

    public final String getActionFrom() {
        return this.actionFrom;
    }

    public final List<ManManLuComic> getComics() {
        return this.comics;
    }

    public final String getRequestMoreParam() {
        return this.requestMoreParam;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.comics.hashCode() + outline.m3647S(this.requestMoreParam, outline.m3647S(this.title, this.actionFrom.hashCode() * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("ManManLuShouYeSection(actionFrom=");
        T.append(this.actionFrom);
        T.append(", title=");
        T.append(this.title);
        T.append(", requestMoreParam=");
        T.append(this.requestMoreParam);
        T.append(", comics=");
        return outline.m3651O(T, this.comics, ')');
    }
}
