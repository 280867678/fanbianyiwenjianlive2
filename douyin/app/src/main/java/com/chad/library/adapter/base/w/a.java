package com.chad.library.adapter.base.w;

import android.util.SparseIntArray;
import androidx.annotation.LayoutRes;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BaseMultiTypeDelegate.kt */
/* loaded from: classes.dex */
public abstract class a<T> {

    /* renamed from: a  reason: collision with root package name */
    private boolean f4301a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f4302b;

    /* renamed from: c  reason: collision with root package name */
    private SparseIntArray f4303c;

    public a() {
        this(null, 1, null);
    }

    public a(@NotNull SparseIntArray layouts) {
        Intrinsics.checkParameterIsNotNull(layouts, "layouts");
        this.f4303c = layouts;
    }

    private final void b(int i, @LayoutRes int i2) {
        this.f4303c.put(i, i2);
    }

    public final int a(int i) {
        int i2 = this.f4303c.get(i);
        if (i2 != 0) {
            return i2;
        }
        throw new IllegalArgumentException(("ViewType: " + i + " found layoutResId，please use registerItemType() first!").toString());
    }

    public abstract int a(@NotNull List<? extends T> list, int i);

    public /* synthetic */ a(SparseIntArray sparseIntArray, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new SparseIntArray() : sparseIntArray);
    }

    @NotNull
    public final a<T> a(@LayoutRes @NotNull int... layoutResIds) {
        Intrinsics.checkParameterIsNotNull(layoutResIds, "layoutResIds");
        this.f4301a = true;
        a(this.f4302b);
        int length = layoutResIds.length;
        for (int i = 0; i < length; i++) {
            b(i, layoutResIds[i]);
        }
        return this;
    }

    @NotNull
    public final a<T> a(int i, @LayoutRes int i2) {
        this.f4302b = true;
        a(this.f4301a);
        b(i, i2);
        return this;
    }

    private final void a(boolean z) {
        if (!(!z)) {
            throw new IllegalArgumentException("Don't mess two register mode".toString());
        }
    }
}
