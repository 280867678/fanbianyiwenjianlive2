package com.zackratos.ultimatebarx.ultimatebarx.view;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BaseCreator.kt */
/* loaded from: classes2.dex */
public abstract class BaseCreator implements Creator {
    @NotNull

    /* renamed from: a */
    public final Tag f35085a;

    /* renamed from: b */
    public final boolean f35086b;

    public BaseCreator(@NotNull Tag tag, boolean z) {
        Intrinsics.m3921d(tag, "tag");
        this.f35085a = tag;
        this.f35086b = z;
    }

    /* renamed from: a */
    public final boolean m6146a() {
        return this.f35086b;
    }

    @NotNull
    /* renamed from: b */
    public final Tag m6145b() {
        return this.f35085a;
    }
}
