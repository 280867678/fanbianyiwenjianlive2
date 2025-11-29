package com.hex.wanshiwu.v2.nidongde.qiyou.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: QiYouSystemConfig.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.qiyou.api.model.response.QiYouSystemConfig */
/* loaded from: classes2.dex */
public final class QiYouSystemConfig {
    @NotNull
    public final List<QiYouNavInfo> nav_list;

    public QiYouSystemConfig(@NotNull List<QiYouNavInfo> nav_list) {
        Intrinsics.m3923c(nav_list, "nav_list");
        this.nav_list = nav_list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QiYouSystemConfig copy$default(QiYouSystemConfig qiYouSystemConfig, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = qiYouSystemConfig.nav_list;
        }
        return qiYouSystemConfig.copy(list);
    }

    @NotNull
    public final List<QiYouNavInfo> component1() {
        return this.nav_list;
    }

    @NotNull
    public final QiYouSystemConfig copy(@NotNull List<QiYouNavInfo> nav_list) {
        Intrinsics.m3923c(nav_list, "nav_list");
        return new QiYouSystemConfig(nav_list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof QiYouSystemConfig) && Intrinsics.m3933a(this.nav_list, ((QiYouSystemConfig) obj).nav_list);
    }

    @NotNull
    public final List<QiYouNavInfo> getNav_list() {
        return this.nav_list;
    }

    public int hashCode() {
        return this.nav_list.hashCode();
    }

    @NotNull
    public String toString() {
        return "QiYouSystemConfig(nav_list=" + this.nav_list + ')';
    }
}
