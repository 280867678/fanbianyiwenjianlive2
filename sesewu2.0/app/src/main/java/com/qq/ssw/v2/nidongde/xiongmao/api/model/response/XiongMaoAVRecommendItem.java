package com.qq.ssw.v2.nidongde.xiongmao.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XiongMaoAVRecommendResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoAVRecommendItem */
/* loaded from: classes.dex */
public final class XiongMaoAVRecommendItem {

    /* renamed from: id */
    private final String f3059id;
    private final String name;
    private final List<XiongMaoVideo> video_list;

    public XiongMaoAVRecommendItem(String str, String str2, List<XiongMaoVideo> list) {
        C5964j.m2153e(str, "id");
        C5964j.m2153e(str2, "name");
        C5964j.m2153e(list, "video_list");
        this.f3059id = str;
        this.name = str2;
        this.video_list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XiongMaoAVRecommendItem copy$default(XiongMaoAVRecommendItem xiongMaoAVRecommendItem, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = xiongMaoAVRecommendItem.f3059id;
        }
        if ((i & 2) != 0) {
            str2 = xiongMaoAVRecommendItem.name;
        }
        if ((i & 4) != 0) {
            list = xiongMaoAVRecommendItem.video_list;
        }
        return xiongMaoAVRecommendItem.copy(str, str2, list);
    }

    public final String component1() {
        return this.f3059id;
    }

    public final String component2() {
        return this.name;
    }

    public final List<XiongMaoVideo> component3() {
        return this.video_list;
    }

    public final XiongMaoAVRecommendItem copy(String str, String str2, List<XiongMaoVideo> list) {
        C5964j.m2153e(str, "id");
        C5964j.m2153e(str2, "name");
        C5964j.m2153e(list, "video_list");
        return new XiongMaoAVRecommendItem(str, str2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XiongMaoAVRecommendItem)) {
            return false;
        }
        XiongMaoAVRecommendItem xiongMaoAVRecommendItem = (XiongMaoAVRecommendItem) obj;
        return C5964j.m2157a(this.f3059id, xiongMaoAVRecommendItem.f3059id) && C5964j.m2157a(this.name, xiongMaoAVRecommendItem.name) && C5964j.m2157a(this.video_list, xiongMaoAVRecommendItem.video_list);
    }

    public final String getId() {
        return this.f3059id;
    }

    public final String getName() {
        return this.name;
    }

    public final List<XiongMaoVideo> getVideo_list() {
        return this.video_list;
    }

    public int hashCode() {
        return this.video_list.hashCode() + outline.m3647S(this.name, this.f3059id.hashCode() * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("XiongMaoAVRecommendItem(id=");
        T.append(this.f3059id);
        T.append(", name=");
        T.append(this.name);
        T.append(", video_list=");
        return outline.m3651O(T, this.video_list, ')');
    }
}
