package com.lxj.easyadapter;

import androidx.exifinterface.media.ExifInterface;
import androidx.p013b.SparseArrayCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItemDelegateManager.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006J\"\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\r\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006J#\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\b¢\u0006\u0002\u0010\u0014J\u000e\u0010\u0015\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bJ\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\r\u001a\u00020\bJ\u001b\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\b¢\u0006\u0002\u0010\u0018J\u0014\u0010\u0017\u001a\u00020\b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006J\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006J\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u001b\u001a\u00020\bR\u001a\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u001c"}, m3936d2 = {"Lcom/lxj/easyadapter/ItemDelegateManager;", ExifInterface.f4753er, "", "()V", "delegates", "Landroidx/collection/SparseArrayCompat;", "Lcom/lxj/easyadapter/ItemDelegate;", "itemViewDelegateCount", "", "getItemViewDelegateCount", "()I", "addDelegate", "delegate", "viewType", "convert", "", "holder", "Lcom/lxj/easyadapter/ViewHolder;", "item", "position", "(Lcom/lxj/easyadapter/ViewHolder;Ljava/lang/Object;I)V", "getItemLayoutId", "getItemViewDelegate", "getItemViewType", "(Ljava/lang/Object;I)I", "itemViewDelegate", "removeDelegate", "itemType", "easy-adapter_release"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.lxj.easyadapter.d  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class ItemDelegateManager<T> {

    /* renamed from: a */
    private SparseArrayCompat<ItemDelegate<T>> f25494a = new SparseArrayCompat<>();

    /* renamed from: a */
    public final int m10894a() {
        return this.f25494a.m37268b();
    }

    @NotNull
    /* renamed from: a */
    public final ItemDelegateManager<T> m10891a(@NotNull ItemDelegate<T> delegate) {
        Intrinsics.checkParameterIsNotNull(delegate, "delegate");
        this.f25494a.m37259d(this.f25494a.m37268b(), delegate);
        return this;
    }

    @NotNull
    /* renamed from: a */
    public final ItemDelegateManager<T> m10892a(int i, @NotNull ItemDelegate<T> delegate) {
        Intrinsics.checkParameterIsNotNull(delegate, "delegate");
        if (this.f25494a.m37274a(i) == null) {
            this.f25494a.m37259d(i, delegate);
            return this;
        }
        throw new IllegalArgumentException("An ItemDelegate is already registered for the viewType = " + i + ". Already registered ItemDelegate is " + this.f25494a.m37274a(i));
    }

    @NotNull
    /* renamed from: b */
    public final ItemDelegateManager<T> m10887b(@NotNull ItemDelegate<T> delegate) {
        Intrinsics.checkParameterIsNotNull(delegate, "delegate");
        int a = this.f25494a.m37269a((SparseArrayCompat<ItemDelegate<T>>) delegate);
        if (a >= 0) {
            this.f25494a.m37260d(a);
        }
        return this;
    }

    @NotNull
    /* renamed from: a */
    public final ItemDelegateManager<T> m10893a(int i) {
        int g = this.f25494a.m37253g(i);
        if (g >= 0) {
            this.f25494a.m37260d(g);
        }
        return this;
    }

    /* renamed from: a */
    public final int m10889a(T t, int i) {
        for (int b = this.f25494a.m37268b() - 1; b >= 0; b--) {
            if (this.f25494a.m37255f(b).mo10895a(t, i)) {
                return this.f25494a.m37257e(b);
            }
        }
        throw new IllegalArgumentException("No ItemDelegate added that matches position=" + i + " in data source");
    }

    /* renamed from: a */
    public final void m10890a(@NotNull ViewHolder holder, T t, int i) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        int b = this.f25494a.m37268b();
        for (int i2 = 0; i2 < b; i2++) {
            ItemDelegate<T> f = this.f25494a.m37255f(i2);
            if (f.mo10895a(t, i)) {
                f.mo10896a(holder, t, i);
                return;
            }
        }
        throw new IllegalArgumentException("No ItemDelegateManager added that matches position=" + i + " in data source");
    }

    @NotNull
    /* renamed from: b */
    public final ItemDelegate<T> m10888b(int i) {
        ItemDelegate<T> a = this.f25494a.m37274a(i);
        if (a == null) {
            Intrinsics.throwNpe();
        }
        return a;
    }

    /* renamed from: c */
    public final int m10886c(int i) {
        return m10888b(i).mo10897a();
    }

    /* renamed from: c */
    public final int m10885c(@NotNull ItemDelegate<T> itemViewDelegate) {
        Intrinsics.checkParameterIsNotNull(itemViewDelegate, "itemViewDelegate");
        return this.f25494a.m37269a((SparseArrayCompat<ItemDelegate<T>>) itemViewDelegate);
    }
}
