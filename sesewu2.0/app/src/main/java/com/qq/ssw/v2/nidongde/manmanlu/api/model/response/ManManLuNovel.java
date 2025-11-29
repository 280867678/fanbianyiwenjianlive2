package com.qq.ssw.v2.nidongde.manmanlu.api.model.response;

import tencent.p127dc.C1557u;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: ManManLuNovelListResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuNovel */
/* loaded from: classes.dex */
public final class ManManLuNovel {
    private final String desc;
    private final String filepath;
    private final String title;

    public ManManLuNovel(String str, String str2, String str3) {
        outline.m3612n0(str, "title", str2, "desc", str3, "filepath");
        this.title = str;
        this.desc = str2;
        this.filepath = str3;
    }

    public static /* synthetic */ ManManLuNovel copy$default(ManManLuNovel manManLuNovel, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = manManLuNovel.title;
        }
        if ((i & 2) != 0) {
            str2 = manManLuNovel.desc;
        }
        if ((i & 4) != 0) {
            str3 = manManLuNovel.filepath;
        }
        return manManLuNovel.copy(str, str2, str3);
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.desc;
    }

    public final String component3() {
        return this.filepath;
    }

    public final ManManLuNovel copy(String str, String str2, String str3) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, "desc");
        C5964j.m2153e(str3, "filepath");
        return new ManManLuNovel(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ManManLuNovel)) {
            return false;
        }
        ManManLuNovel manManLuNovel = (ManManLuNovel) obj;
        return C5964j.m2157a(this.title, manManLuNovel.title) && C5964j.m2157a(this.desc, manManLuNovel.desc) && C5964j.m2157a(this.filepath, manManLuNovel.filepath);
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getFilepath() {
        return this.filepath;
    }

    public final String getNovelUrl() {
        return C5964j.m2149i(C1557u.f7730e, this.filepath);
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.filepath.hashCode() + outline.m3647S(this.desc, this.title.hashCode() * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("ManManLuNovel(title=");
        T.append(this.title);
        T.append(", desc=");
        T.append(this.desc);
        T.append(", filepath=");
        return outline.m3654L(T, this.filepath, ')');
    }
}
