package com.hex.wanshiwu.v2.nidongde.xiangjiao.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XJFenLeiListModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJFenLeiModel */
/* loaded from: classes2.dex */
public final class XJFenLeiModel {
    @NotNull
    public final String itemcount;
    @NotNull
    public final String spid;
    @NotNull
    public final String spname;
    @NotNull
    public final List<XJVideoModel> vodrows;

    public XJFenLeiModel(@NotNull String spid, @NotNull String spname, @NotNull String itemcount, @NotNull List<XJVideoModel> vodrows) {
        Intrinsics.m3923c(spid, "spid");
        Intrinsics.m3923c(spname, "spname");
        Intrinsics.m3923c(itemcount, "itemcount");
        Intrinsics.m3923c(vodrows, "vodrows");
        this.spid = spid;
        this.spname = spname;
        this.itemcount = itemcount;
        this.vodrows = vodrows;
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

    @NotNull
    public final String component1() {
        return this.spid;
    }

    @NotNull
    public final String component2() {
        return this.spname;
    }

    @NotNull
    public final String component3() {
        return this.itemcount;
    }

    @NotNull
    public final List<XJVideoModel> component4() {
        return this.vodrows;
    }

    @NotNull
    public final XJFenLeiModel copy(@NotNull String spid, @NotNull String spname, @NotNull String itemcount, @NotNull List<XJVideoModel> vodrows) {
        Intrinsics.m3923c(spid, "spid");
        Intrinsics.m3923c(spname, "spname");
        Intrinsics.m3923c(itemcount, "itemcount");
        Intrinsics.m3923c(vodrows, "vodrows");
        return new XJFenLeiModel(spid, spname, itemcount, vodrows);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XJFenLeiModel)) {
            return false;
        }
        XJFenLeiModel xJFenLeiModel = (XJFenLeiModel) obj;
        return Intrinsics.m3933a((Object) this.spid, (Object) xJFenLeiModel.spid) && Intrinsics.m3933a((Object) this.spname, (Object) xJFenLeiModel.spname) && Intrinsics.m3933a((Object) this.itemcount, (Object) xJFenLeiModel.itemcount) && Intrinsics.m3933a(this.vodrows, xJFenLeiModel.vodrows);
    }

    @NotNull
    public final String getItemcount() {
        return this.itemcount;
    }

    @NotNull
    public final String getSpid() {
        return this.spid;
    }

    @NotNull
    public final String getSpname() {
        return this.spname;
    }

    @NotNull
    public final List<XJVideoModel> getVodrows() {
        return this.vodrows;
    }

    public int hashCode() {
        return (((((this.spid.hashCode() * 31) + this.spname.hashCode()) * 31) + this.itemcount.hashCode()) * 31) + this.vodrows.hashCode();
    }

    @NotNull
    public String toString() {
        return "XJFenLeiModel(spid=" + this.spid + ", spname=" + this.spname + ", itemcount=" + this.itemcount + ", vodrows=" + this.vodrows + ')';
    }
}
