package com.qq.ssw.v2.nidongde.papa51.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: PaPaVideoDetail.kt */
/* renamed from: com.qq.ssw.v2.nidongde.papa51.api.model.PaPaPlayUrl */
/* loaded from: classes.dex */
public final class PaPaPlayUrl {
    private final String fm_path;

    public PaPaPlayUrl(String str) {
        C5964j.m2153e(str, "fm_path");
        this.fm_path = str;
    }

    public static /* synthetic */ PaPaPlayUrl copy$default(PaPaPlayUrl paPaPlayUrl, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = paPaPlayUrl.fm_path;
        }
        return paPaPlayUrl.copy(str);
    }

    public final String component1() {
        return this.fm_path;
    }

    public final PaPaPlayUrl copy(String str) {
        C5964j.m2153e(str, "fm_path");
        return new PaPaPlayUrl(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PaPaPlayUrl) && C5964j.m2157a(this.fm_path, ((PaPaPlayUrl) obj).fm_path);
    }

    public final String getFm_path() {
        return this.fm_path;
    }

    public int hashCode() {
        return this.fm_path.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("PaPaPlayUrl(fm_path="), this.fm_path, ')');
    }
}
