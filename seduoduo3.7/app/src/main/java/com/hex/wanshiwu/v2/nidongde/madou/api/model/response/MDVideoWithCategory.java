package com.hex.wanshiwu.v2.nidongde.madou.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MDVideoWithCategoryResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDVideoWithCategory */
/* loaded from: classes2.dex */
public final class MDVideoWithCategory {
    @NotNull
    public final List<MDVideo> fvod;
    public final int nav_amount;
    public final int nav_cid;
    @NotNull
    public final String nav_title;

    public MDVideoWithCategory(int i, @NotNull String nav_title, int i2, @NotNull List<MDVideo> fvod) {
        Intrinsics.m3923c(nav_title, "nav_title");
        Intrinsics.m3923c(fvod, "fvod");
        this.nav_cid = i;
        this.nav_title = nav_title;
        this.nav_amount = i2;
        this.fvod = fvod;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MDVideoWithCategory copy$default(MDVideoWithCategory mDVideoWithCategory, int i, String str, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = mDVideoWithCategory.nav_cid;
        }
        if ((i3 & 2) != 0) {
            str = mDVideoWithCategory.nav_title;
        }
        if ((i3 & 4) != 0) {
            i2 = mDVideoWithCategory.nav_amount;
        }
        if ((i3 & 8) != 0) {
            list = mDVideoWithCategory.fvod;
        }
        return mDVideoWithCategory.copy(i, str, i2, list);
    }

    public final int component1() {
        return this.nav_cid;
    }

    @NotNull
    public final String component2() {
        return this.nav_title;
    }

    public final int component3() {
        return this.nav_amount;
    }

    @NotNull
    public final List<MDVideo> component4() {
        return this.fvod;
    }

    @NotNull
    public final MDVideoWithCategory copy(int i, @NotNull String nav_title, int i2, @NotNull List<MDVideo> fvod) {
        Intrinsics.m3923c(nav_title, "nav_title");
        Intrinsics.m3923c(fvod, "fvod");
        return new MDVideoWithCategory(i, nav_title, i2, fvod);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MDVideoWithCategory)) {
            return false;
        }
        MDVideoWithCategory mDVideoWithCategory = (MDVideoWithCategory) obj;
        return this.nav_cid == mDVideoWithCategory.nav_cid && Intrinsics.m3933a((Object) this.nav_title, (Object) mDVideoWithCategory.nav_title) && this.nav_amount == mDVideoWithCategory.nav_amount && Intrinsics.m3933a(this.fvod, mDVideoWithCategory.fvod);
    }

    @NotNull
    public final List<MDVideo> getFvod() {
        return this.fvod;
    }

    public final int getNav_amount() {
        return this.nav_amount;
    }

    public final int getNav_cid() {
        return this.nav_cid;
    }

    @NotNull
    public final String getNav_title() {
        return this.nav_title;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        hashCode = Integer.valueOf(this.nav_cid).hashCode();
        hashCode2 = Integer.valueOf(this.nav_amount).hashCode();
        return (((((hashCode * 31) + this.nav_title.hashCode()) * 31) + hashCode2) * 31) + this.fvod.hashCode();
    }

    @NotNull
    public String toString() {
        return "MDVideoWithCategory(nav_cid=" + this.nav_cid + ", nav_title=" + this.nav_title + ", nav_amount=" + this.nav_amount + ", fvod=" + this.fvod + ')';
    }
}
