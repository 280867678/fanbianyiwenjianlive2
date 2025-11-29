package com.chad.library.adapter.base.b0;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.a0.l;
import com.chad.library.adapter.base.a0.m;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: UpFetchModule.kt */
/* loaded from: classes.dex */
public class c implements m {

    /* renamed from: a  reason: collision with root package name */
    private l f4276a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f4277b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f4278c;

    /* renamed from: d  reason: collision with root package name */
    private int f4279d = 1;
    private final BaseQuickAdapter<?, ?> e;

    public c(@NotNull BaseQuickAdapter<?, ?> baseQuickAdapter) {
        Intrinsics.checkParameterIsNotNull(baseQuickAdapter, "baseQuickAdapter");
        this.e = baseQuickAdapter;
    }

    public final void a(boolean z) {
        this.f4277b = z;
    }

    public final boolean b() {
        return this.f4277b;
    }

    public final boolean c() {
        return this.f4278c;
    }

    public final int a() {
        return this.f4279d;
    }

    public final void b(boolean z) {
        this.f4278c = z;
    }

    public final void a(int i) {
        l lVar;
        if (this.f4277b && !this.f4278c && i <= this.f4279d && (lVar = this.f4276a) != null) {
            lVar.a();
        }
    }

    public final void b(int i) {
        this.f4279d = i;
    }

    @Override // com.chad.library.adapter.base.a0.m
    public void a(@Nullable l lVar) {
        this.f4276a = lVar;
    }
}
