package com.seven.movie.commonres.widget;

import android.view.View;
import com.seven.movie.commonres.listener.OnItemClickListener;
import com.seven.movie.commonservice.lvideo.bean.SearchTypep;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$FilterClassificationView$-qCBsTGZ5OLEqXo_5uhB9LKB61E implements OnItemClickListener {
    private final /* synthetic */ FilterClassificationView f$0;

    public /* synthetic */ -$$Lambda$FilterClassificationView$-qCBsTGZ5OLEqXo_5uhB9LKB61E(FilterClassificationView filterClassificationView) {
        this.f$0 = filterClassificationView;
    }

    public final void onItemClick(View view, int i, Object obj) {
        this.f$0.lambda$setDatas$0$FilterClassificationView(view, i, (SearchTypep) obj);
    }
}
