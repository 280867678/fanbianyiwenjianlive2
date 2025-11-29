package com.seven.movie.home.mvp.ui.adapter;

import android.widget.ImageView;
import com.seven.movie.commondata.entity.model.NewerHome.PlateItem;
import com.seven.movie.commonres.image.HImageConfig;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$RecommendItemProvider$Sc1y7pENHzR4w0E9wjkZbR1qP-U implements Runnable {
    private final /* synthetic */ HImageConfig f$0;
    private final /* synthetic */ ImageView f$1;
    private final /* synthetic */ PlateItem f$2;

    public /* synthetic */ -$$Lambda$RecommendItemProvider$Sc1y7pENHzR4w0E9wjkZbR1qP-U(HImageConfig hImageConfig, ImageView imageView, PlateItem plateItem) {
        this.f$0 = hImageConfig;
        this.f$1 = imageView;
        this.f$2 = plateItem;
    }

    public final void run() {
        RecommendItemProvider.lambda$convert$0(this.f$0, this.f$1, this.f$2);
    }
}
