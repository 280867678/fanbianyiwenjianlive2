package com.qq.ssw.v2.nidongde.xiongmao.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XiongMaoHotWordsResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoHotWordsResponse */
/* loaded from: classes.dex */
public final class XiongMaoHotWordsResponse {
    private final List<XiongMaoVideo> video;
    private final List<XiongMaoHotWord> words;

    public XiongMaoHotWordsResponse(List<XiongMaoHotWord> list, List<XiongMaoVideo> list2) {
        C5964j.m2153e(list, "words");
        C5964j.m2153e(list2, "video");
        this.words = list;
        this.video = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XiongMaoHotWordsResponse copy$default(XiongMaoHotWordsResponse xiongMaoHotWordsResponse, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = xiongMaoHotWordsResponse.words;
        }
        if ((i & 2) != 0) {
            list2 = xiongMaoHotWordsResponse.video;
        }
        return xiongMaoHotWordsResponse.copy(list, list2);
    }

    public final List<XiongMaoHotWord> component1() {
        return this.words;
    }

    public final List<XiongMaoVideo> component2() {
        return this.video;
    }

    public final XiongMaoHotWordsResponse copy(List<XiongMaoHotWord> list, List<XiongMaoVideo> list2) {
        C5964j.m2153e(list, "words");
        C5964j.m2153e(list2, "video");
        return new XiongMaoHotWordsResponse(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XiongMaoHotWordsResponse)) {
            return false;
        }
        XiongMaoHotWordsResponse xiongMaoHotWordsResponse = (XiongMaoHotWordsResponse) obj;
        return C5964j.m2157a(this.words, xiongMaoHotWordsResponse.words) && C5964j.m2157a(this.video, xiongMaoHotWordsResponse.video);
    }

    public final List<XiongMaoVideo> getVideo() {
        return this.video;
    }

    public final List<XiongMaoHotWord> getWords() {
        return this.words;
    }

    public int hashCode() {
        return this.video.hashCode() + (this.words.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("XiongMaoHotWordsResponse(words=");
        T.append(this.words);
        T.append(", video=");
        return outline.m3651O(T, this.video, ')');
    }
}
