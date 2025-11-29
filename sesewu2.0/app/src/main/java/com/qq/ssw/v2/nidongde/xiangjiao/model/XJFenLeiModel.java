package com.qq.ssw.v2.nidongde.xiangjiao.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XJFenLeiListModel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiangjiao.model.XJFenLeiModel */
/* loaded from: classes.dex */
public final class XJFenLeiModel {
    private final String itemcount;
    private final String spid;
    private final String spname;
    private final List<XJVideoModel> vodrows;

    public XJFenLeiModel(String str, String str2, String str3, List<XJVideoModel> list) {
        C5964j.m2153e(str, "spid");
        C5964j.m2153e(str2, "spname");
        C5964j.m2153e(str3, "itemcount");
        C5964j.m2153e(list, "vodrows");
        this.spid = str;
        this.spname = str2;
        this.itemcount = str3;
        this.vodrows = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XJFenLeiModel copy$default(XJFenLeiModel xJFenLeiModel, String str, String str2, String str3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = xJFenLeiModel.spid;
        }
        if ((i & 2) != 0) {
            str2 = xJFenLeiModel.spname;
        }
        if ((i & 4) != 0) {
            str3 = xJFenLeiModel.itemcount;
        }
        if ((i & 8) != 0) {
            list = xJFenLeiModel.vodrows;
        }
        return xJFenLeiModel.copy(str, str2, str3, list);
    }

    public final String component1() {
        return this.spid;
    }

    public final String component2() {
        return this.spname;
    }

    public final String component3() {
        return this.itemcount;
    }

    public final List<XJVideoModel> component4() {
        return this.vodrows;
    }

    public final XJFenLeiModel copy(String str, String str2, String str3, List<XJVideoModel> list) {
        C5964j.m2153e(str, "spid");
        C5964j.m2153e(str2, "spname");
        C5964j.m2153e(str3, "itemcount");
        C5964j.m2153e(list, "vodrows");
        return new XJFenLeiModel(str, str2, str3, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XJFenLeiModel)) {
            return false;
        }
        XJFenLeiModel xJFenLeiModel = (XJFenLeiModel) obj;
        return C5964j.m2157a(this.spid, xJFenLeiModel.spid) && C5964j.m2157a(this.spname, xJFenLeiModel.spname) && C5964j.m2157a(this.itemcount, xJFenLeiModel.itemcount) && C5964j.m2157a(this.vodrows, xJFenLeiModel.vodrows);
    }

    public final String getItemcount() {
        return this.itemcount;
    }

    public final String getSpid() {
        return this.spid;
    }

    public final String getSpname() {
        return this.spname;
    }

    public final List<XJVideoModel> getVodrows() {
        return this.vodrows;
    }

    public int hashCode() {
        return this.vodrows.hashCode() + outline.m3647S(this.itemcount, outline.m3647S(this.spname, this.spid.hashCode() * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("XJFenLeiModel(spid=");
        T.append(this.spid);
        T.append(", spname=");
        T.append(this.spname);
        T.append(", itemcount=");
        T.append(this.itemcount);
        T.append(", vodrows=");
        return outline.m3651O(T, this.vodrows, ')');
    }
}
