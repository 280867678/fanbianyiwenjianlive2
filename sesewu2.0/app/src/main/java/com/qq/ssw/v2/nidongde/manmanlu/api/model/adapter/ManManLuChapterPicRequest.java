package com.qq.ssw.v2.nidongde.manmanlu.api.model.adapter;

import com.umeng.analytics.pro.UContent;
import java.util.List;
import tencent.p049at.C0969e;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: ManManLuChapterPicRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.manmanlu.api.model.adapter.ManManLuChapterPicRequest */
/* loaded from: classes.dex */
public final class ManManLuChapterPicRequest {
    public static final Companion Companion = new Companion(null);
    private final String chapter;
    private final String comicId;
    private final String pages;

    /* compiled from: ManManLuChapterPicRequest.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.manmanlu.api.model.adapter.ManManLuChapterPicRequest$Companion */
    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker fVar) {
            this();
        }

        public final ManManLuChapterPicRequest unpackParams(String str) {
            C5964j.m2153e(str, "params");
            List p = C0969e.m9836p(str, new String[]{","}, false, 0, 6);
            return new ManManLuChapterPicRequest((String) p.get(0), (String) p.get(1), (String) p.get(2));
        }
    }

    public ManManLuChapterPicRequest(String str, String str2, String str3) {
        outline.m3612n0(str, "comicId", str2, UContent.f3543s, str3, "chapter");
        this.comicId = str;
        this.pages = str2;
        this.chapter = str3;
    }

    public static /* synthetic */ ManManLuChapterPicRequest copy$default(ManManLuChapterPicRequest manManLuChapterPicRequest, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = manManLuChapterPicRequest.comicId;
        }
        if ((i & 2) != 0) {
            str2 = manManLuChapterPicRequest.pages;
        }
        if ((i & 4) != 0) {
            str3 = manManLuChapterPicRequest.chapter;
        }
        return manManLuChapterPicRequest.copy(str, str2, str3);
    }

    public final String component1() {
        return this.comicId;
    }

    public final String component2() {
        return this.pages;
    }

    public final String component3() {
        return this.chapter;
    }

    public final ManManLuChapterPicRequest copy(String str, String str2, String str3) {
        C5964j.m2153e(str, "comicId");
        C5964j.m2153e(str2, UContent.f3543s);
        C5964j.m2153e(str3, "chapter");
        return new ManManLuChapterPicRequest(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ManManLuChapterPicRequest)) {
            return false;
        }
        ManManLuChapterPicRequest manManLuChapterPicRequest = (ManManLuChapterPicRequest) obj;
        return C5964j.m2157a(this.comicId, manManLuChapterPicRequest.comicId) && C5964j.m2157a(this.pages, manManLuChapterPicRequest.pages) && C5964j.m2157a(this.chapter, manManLuChapterPicRequest.chapter);
    }

    public final String getChapter() {
        return this.chapter;
    }

    public final String getComicId() {
        return this.comicId;
    }

    public final String getPages() {
        return this.pages;
    }

    public int hashCode() {
        return this.chapter.hashCode() + outline.m3647S(this.pages, this.comicId.hashCode() * 31, 31);
    }

    public final String packParams() {
        return this.comicId + ',' + this.pages + ',' + this.chapter;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("ManManLuChapterPicRequest(comicId=");
        T.append(this.comicId);
        T.append(", pages=");
        T.append(this.pages);
        T.append(", chapter=");
        return outline.m3654L(T, this.chapter, ')');
    }
}
