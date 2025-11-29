package com.niming.weipa.utils;

import android.view.View;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ClickUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/niming/weipa/utils/OnLazyClickListener;", "Landroid/view/View$OnClickListener;", "onClick", "", "v", "Landroid/view/View;", "onLazyClick", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public interface x extends View.OnClickListener {

    /* compiled from: ClickUtils.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        public static void a(x xVar, @Nullable View view) {
            if (view != null && i.b(view)) {
                xVar.onLazyClick(view);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    void onClick(@Nullable View view);

    void onLazyClick(@NotNull View view);
}
