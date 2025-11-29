package com.seven.movie.lvideo.mvp.ui.widget;

import android.widget.TextView;
import com.seven.movie.commonres.widget.tag.TagView.OnLabelClickListener;
import java.util.List;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$LVideoPageView$UZj7rqdMGwnj7TuAId0aE6LBbvM implements OnLabelClickListener {
    private final /* synthetic */ LVideoPageView f$0;
    private final /* synthetic */ boolean f$1;
    private final /* synthetic */ List f$2;

    public /* synthetic */ -$$Lambda$LVideoPageView$UZj7rqdMGwnj7TuAId0aE6LBbvM(LVideoPageView lVideoPageView, boolean z, List list) {
        this.f$0 = lVideoPageView;
        this.f$1 = z;
        this.f$2 = list;
    }

    public final void onLabelClick(TextView textView, Object obj, int i) {
        this.f$0.lambda$setTagList$0$LVideoPageView(this.f$1, this.f$2, textView, (String) obj, i);
    }
}
