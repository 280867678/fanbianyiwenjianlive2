package com.hex.wanshiwu.v2.nidongde.manmanlu.api.model.adapter;

import com.hex.wanshiwu.v2.nidongde.manmanlu.api.model.response.ManManLuComic;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ManManLuShouYeSection.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.manmanlu.api.model.adapter.ManManLuShouYeSection */
/* loaded from: classes2.dex */
public final class ManManLuShouYeSection {
    @NotNull

    /* renamed from: a */
    public final String f30918a;
    @NotNull

    /* renamed from: b */
    public final String f30919b;
    @NotNull

    /* renamed from: c */
    public final String f30920c;
    @NotNull

    /* renamed from: d */
    public final List<ManManLuComic> f30921d;

    public ManManLuShouYeSection(@NotNull String type, @NotNull String title, @NotNull String requestMoreParam, @NotNull List<ManManLuComic> comics) {
        Intrinsics.m3923c(type, "type");
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(requestMoreParam, "requestMoreParam");
        Intrinsics.m3923c(comics, "comics");
        this.f30918a = type;
        this.f30919b = title;
        this.f30920c = requestMoreParam;
        this.f30921d = comics;
    }

    @NotNull
    /* renamed from: a */
    public final List<ManManLuComic> m12051a() {
        return this.f30921d;
    }

    @NotNull
    /* renamed from: b */
    public final String m12050b() {
        return this.f30919b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ManManLuShouYeSection)) {
            return false;
        }
        ManManLuShouYeSection manManLuShouYeSection = (ManManLuShouYeSection) obj;
        return Intrinsics.m3933a((Object) this.f30918a, (Object) manManLuShouYeSection.f30918a) && Intrinsics.m3933a((Object) this.f30919b, (Object) manManLuShouYeSection.f30919b) && Intrinsics.m3933a((Object) this.f30920c, (Object) manManLuShouYeSection.f30920c) && Intrinsics.m3933a(this.f30921d, manManLuShouYeSection.f30921d);
    }

    public int hashCode() {
        return (((((this.f30918a.hashCode() * 31) + this.f30919b.hashCode()) * 31) + this.f30920c.hashCode()) * 31) + this.f30921d.hashCode();
    }

    @NotNull
    public String toString() {
        return "ManManLuShouYeSection(type=" + this.f30918a + ", title=" + this.f30919b + ", requestMoreParam=" + this.f30920c + ", comics=" + this.f30921d + ')';
    }
}
