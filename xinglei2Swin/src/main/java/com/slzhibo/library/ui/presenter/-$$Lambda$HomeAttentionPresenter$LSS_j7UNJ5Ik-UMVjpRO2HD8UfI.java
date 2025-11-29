package com.slzhibo.library.ui.presenter;

import com.slzhibo.library.http.bean.HttpResultPageModel;
import io.reactivex.functions.BiFunction;
import java.util.List;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$HomeAttentionPresenter$LSS_j7UNJ5Ik-UMVjpRO2HD8UfI implements BiFunction {
    private final /* synthetic */ HomeAttentionPresenter f$0;
    private final /* synthetic */ boolean f$1;

    public /* synthetic */ -$$Lambda$HomeAttentionPresenter$LSS_j7UNJ5Ik-UMVjpRO2HD8UfI(HomeAttentionPresenter homeAttentionPresenter, boolean z) {
        this.f$0 = homeAttentionPresenter;
        this.f$1 = z;
    }

    public final Object apply(Object obj, Object obj2) {
        return this.f$0.lambda$initObservableZip$0$HomeAttentionPresenter(this.f$1, (HttpResultPageModel) obj, (List) obj2);
    }
}
