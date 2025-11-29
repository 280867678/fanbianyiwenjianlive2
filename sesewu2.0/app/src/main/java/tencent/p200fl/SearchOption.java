package tencent.p200fl;

import tencent.p583s1.outline;

/* renamed from: tencent.fl.a */
/* loaded from: classes.dex */
public class SearchOption {

    /* renamed from: a */
    public String f9342a = "";

    /* renamed from: b */
    public String f9343b = "";

    public String toString() {
        StringBuilder T = outline.m3646T("SearchOption{keyWord='");
        outline.m3604r0(T, this.f9342a, '\'', ", searchEngine='");
        T.append(this.f9343b);
        T.append('\'');
        T.append('}');
        return T.toString();
    }
}
