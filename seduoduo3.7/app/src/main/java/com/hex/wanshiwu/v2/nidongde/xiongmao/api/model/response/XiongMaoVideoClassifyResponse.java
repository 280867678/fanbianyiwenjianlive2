package com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XiongMaoVideoClassifyResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoVideoClassifyResponse */
/* loaded from: classes2.dex */
public final class XiongMaoVideoClassifyResponse {
    @NotNull
    public final List<XiongMaoVideoClassify> list;

    public XiongMaoVideoClassifyResponse(@NotNull List<XiongMaoVideoClassify> list) {
        Intrinsics.m3923c(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XiongMaoVideoClassifyResponse copy$default(XiongMaoVideoClassifyResponse xiongMaoVideoClassifyResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = xiongMaoVideoClassifyResponse.list;
        }
        return xiongMaoVideoClassifyResponse.copy(list);
    }

    @NotNull
    public final List<XiongMaoVideoClassify> component1() {
        return this.list;
    }

    @NotNull
    public final XiongMaoVideoClassifyResponse copy(@NotNull List<XiongMaoVideoClassify> list) {
        Intrinsics.m3923c(list, "list");
        return new XiongMaoVideoClassifyResponse(list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XiongMaoVideoClassifyResponse) && Intrinsics.m3933a(this.list, ((XiongMaoVideoClassifyResponse) obj).list);
    }

    @NotNull
    public final List<XiongMaoVideoClassify> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    @NotNull
    public String toString() {
        return "XiongMaoVideoClassifyResponse(list=" + this.list + ')';
    }
}
