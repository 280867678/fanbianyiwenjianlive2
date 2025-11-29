package com.hex.wanshiwu.v2.nidongde.manmanlu.api.model.response;

import com.hex.wanshiwu.v2.config.AppConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ManManLuComic.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.manmanlu.api.model.response.ManManLuComic */
/* loaded from: classes2.dex */
public final class ManManLuComic {

    /* renamed from: a */
    public final int f30927a;
    @NotNull

    /* renamed from: b */
    public final String f30928b;
    @NotNull

    /* renamed from: c */
    public final String f30929c;

    @NotNull
    /* renamed from: a */
    public final String m12049a() {
        return Intrinsics.m3930a(AppConst.ManManLuConfig.f28853c, (Object) this.f30929c);
    }

    @NotNull
    /* renamed from: b */
    public final String m12048b() {
        return this.f30928b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ManManLuComic)) {
            return false;
        }
        ManManLuComic manManLuComic = (ManManLuComic) obj;
        return this.f30927a == manManLuComic.f30927a && Intrinsics.m3933a((Object) this.f30928b, (Object) manManLuComic.f30928b) && Intrinsics.m3933a((Object) this.f30929c, (Object) manManLuComic.f30929c);
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f30927a).hashCode();
        return (((hashCode * 31) + this.f30928b.hashCode()) * 31) + this.f30929c.hashCode();
    }

    @NotNull
    public String toString() {
        return "ManManLuComic(id=" + this.f30927a + ", name=" + this.f30928b + ", cover_path=" + this.f30929c + ')';
    }
}
