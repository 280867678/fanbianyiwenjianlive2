package com.qq.ssw.v2.nidongde.maomi.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: MMVideoDetailResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.maomi.model.MMVideoUrl */
/* loaded from: classes.dex */
public final class MMVideoUrl {
    private final String file;

    public MMVideoUrl(String str) {
        C5964j.m2153e(str, "file");
        this.file = str;
    }

    public static /* synthetic */ MMVideoUrl copy$default(MMVideoUrl mMVideoUrl, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mMVideoUrl.file;
        }
        return mMVideoUrl.copy(str);
    }

    public final String component1() {
        return this.file;
    }

    public final MMVideoUrl copy(String str) {
        C5964j.m2153e(str, "file");
        return new MMVideoUrl(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MMVideoUrl) && C5964j.m2157a(this.file, ((MMVideoUrl) obj).file);
    }

    public final String getFile() {
        return this.file;
    }

    public int hashCode() {
        return this.file.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("MMVideoUrl(file="), this.file, ')');
    }
}
