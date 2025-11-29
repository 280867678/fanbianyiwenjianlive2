package com.chad.library.adapter.base.loadmore;

import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BaseLoadMoreView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0012H&J\u0014\u0010\u0013\u001a\u00020\u0004*\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002¨\u0006\u0016"}, m3940d2 = {"Lcom/chad/library/adapter/base/loadmore/BaseLoadMoreView;", "", "()V", "convert", "", "holder", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "position", "", "loadMoreStatus", "Lcom/chad/library/adapter/base/loadmore/LoadMoreStatus;", "getLoadComplete", "Landroid/view/View;", "getLoadEndView", "getLoadFailView", "getLoadingView", "getRootView", "parent", "Landroid/view/ViewGroup;", "isVisible", "visible", "", "com.github.CymChad.brvah"}, m3939k = 1, m3938mv = {1, 1, 16})
/* renamed from: com.chad.library.adapter.base.loadmore.a  reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class BaseLoadMoreView {
    @NotNull
    /* renamed from: a */
    public abstract View mo26850a(@NotNull ViewGroup viewGroup);

    @NotNull
    /* renamed from: a */
    public abstract View mo26849a(@NotNull BaseViewHolder baseViewHolder);

    @NotNull
    /* renamed from: b */
    public abstract View mo26848b(@NotNull BaseViewHolder baseViewHolder);

    @NotNull
    /* renamed from: c */
    public abstract View mo26847c(@NotNull BaseViewHolder baseViewHolder);

    @NotNull
    /* renamed from: d */
    public abstract View mo26846d(@NotNull BaseViewHolder baseViewHolder);

    /* renamed from: a */
    public void m26851a(@NotNull BaseViewHolder holder, int i, @NotNull com.chad.library.adapter.base.loadmore.BaseLoadMoreView loadMoreStatus) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(loadMoreStatus, "loadMoreStatus");
        switch (loadMoreStatus) {
            case Complete:
                m26852a(mo26849a(holder), false);
                m26852a(mo26848b(holder), true);
                m26852a(mo26846d(holder), false);
                m26852a(mo26847c(holder), false);
                return;
            case Loading:
                m26852a(mo26849a(holder), true);
                m26852a(mo26848b(holder), false);
                m26852a(mo26846d(holder), false);
                m26852a(mo26847c(holder), false);
                return;
            case Fail:
                m26852a(mo26849a(holder), false);
                m26852a(mo26848b(holder), false);
                m26852a(mo26846d(holder), true);
                m26852a(mo26847c(holder), false);
                return;
            case End:
                m26852a(mo26849a(holder), false);
                m26852a(mo26848b(holder), false);
                m26852a(mo26846d(holder), false);
                m26852a(mo26847c(holder), true);
                return;
            default:
                return;
        }
    }

    /* renamed from: a */
    private final void m26852a(@NotNull View view, boolean z) {
        view.setVisibility(z ? 0 : 8);
    }
}
