package com.hex.wanshiwu.v2.nidongde.qiukui.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: QiuKuiHotWordResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.qiukui.api.model.QiuKuiHotWordResponse */
/* loaded from: classes2.dex */
public final class QiuKuiHotWordResponse {
    @NotNull
    public final List<String> lists;
    @NotNull
    public final String title;

    public QiuKuiHotWordResponse(@NotNull String title, @NotNull List<String> lists) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(lists, "lists");
        this.title = title;
        this.lists = lists;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QiuKuiHotWordResponse copy$default(QiuKuiHotWordResponse qiuKuiHotWordResponse, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = qiuKuiHotWordResponse.title;
        }
        if ((i & 2) != 0) {
            list = qiuKuiHotWordResponse.lists;
        }
        return qiuKuiHotWordResponse.copy(str, list);
    }

    @NotNull
    public final String component1() {
        return this.title;
    }

    @NotNull
    public final List<String> component2() {
        return this.lists;
    }

    @NotNull
    public final QiuKuiHotWordResponse copy(@NotNull String title, @NotNull List<String> lists) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(lists, "lists");
        return new QiuKuiHotWordResponse(title, lists);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QiuKuiHotWordResponse)) {
            return false;
        }
        QiuKuiHotWordResponse qiuKuiHotWordResponse = (QiuKuiHotWordResponse) obj;
        return Intrinsics.m3933a((Object) this.title, (Object) qiuKuiHotWordResponse.title) && Intrinsics.m3933a(this.lists, qiuKuiHotWordResponse.lists);
    }

    @NotNull
    public final List<String> getLists() {
        return this.lists;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (this.title.hashCode() * 31) + this.lists.hashCode();
    }

    @NotNull
    public String toString() {
        return "QiuKuiHotWordResponse(title=" + this.title + ", lists=" + this.lists + ')';
    }
}
