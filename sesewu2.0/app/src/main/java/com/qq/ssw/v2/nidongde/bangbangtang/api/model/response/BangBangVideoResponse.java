package com.qq.ssw.v2.nidongde.bangbangtang.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: BangBangVideoResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.bangbangtang.api.model.response.BangBangVideoResponse */
/* loaded from: classes.dex */
public final class BangBangVideoResponse {
    private final List<BangBangVideo> films;

    public BangBangVideoResponse(List<BangBangVideo> list) {
        C5964j.m2153e(list, "films");
        this.films = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BangBangVideoResponse copy$default(BangBangVideoResponse bangBangVideoResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = bangBangVideoResponse.films;
        }
        return bangBangVideoResponse.copy(list);
    }

    public final List<BangBangVideo> component1() {
        return this.films;
    }

    public final BangBangVideoResponse copy(List<BangBangVideo> list) {
        C5964j.m2153e(list, "films");
        return new BangBangVideoResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BangBangVideoResponse) && C5964j.m2157a(this.films, ((BangBangVideoResponse) obj).films);
    }

    public final List<BangBangVideo> getFilms() {
        return this.films;
    }

    public int hashCode() {
        return this.films.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("BangBangVideoResponse(films="), this.films, ')');
    }
}
