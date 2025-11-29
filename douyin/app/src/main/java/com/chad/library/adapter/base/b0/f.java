package com.chad.library.adapter.base.b0;

import com.chad.library.adapter.base.loadmore.b;
import com.chad.library.adapter.base.loadmore.c;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoadMoreModule.kt */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: b  reason: collision with root package name */
    public static final f f4281b = new f();
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private static b f4280a = new c();

    private f() {
    }

    @JvmStatic
    public static /* synthetic */ void a() {
    }

    public static final void a(@NotNull b bVar) {
        Intrinsics.checkParameterIsNotNull(bVar, "<set-?>");
        f4280a = bVar;
    }

    @NotNull
    public static final b b() {
        return f4280a;
    }
}
