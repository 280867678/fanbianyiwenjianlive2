package com.mhlw.library.slide;

import android.view.View;
import com.seven.movie.commonres.widget.floatView.refresh.RefreshViewLayout;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, m104d2 = {"<anonymous>", "Lcom/seven/movie/commonres/widget/floatView/refresh/RefreshViewLayout;", "invoke"}, m103k = 3, m102mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class SlideLayout$refreshPresenter$1 extends Lambda implements Function0<RefreshViewLayout> {
    final /* synthetic */ SlideLayout this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlideLayout$refreshPresenter$1(SlideLayout slideLayout) {
        super(0);
        this.this$0 = slideLayout;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @Nullable
    public final RefreshViewLayout invoke() {
        View refreshView;
        refreshView = this.this$0.refreshView();
        if (!(refreshView instanceof RefreshViewLayout)) {
            refreshView = null;
        }
        return (RefreshViewLayout) refreshView;
    }
}
