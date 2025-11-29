package com.seven.movie.commonres.adapter;

import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.content.bean.TypeBean;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$MovieTypeTagAdapter$_b7hYjsZ6xOocCKB3fu7UCcITho implements OnClickListener {
    private final /* synthetic */ MovieTypeTagAdapter f$0;
    private final /* synthetic */ TypeBean f$1;
    private final /* synthetic */ HLWBaseViewHolder f$2;

    public /* synthetic */ -$$Lambda$MovieTypeTagAdapter$_b7hYjsZ6xOocCKB3fu7UCcITho(MovieTypeTagAdapter movieTypeTagAdapter, TypeBean typeBean, HLWBaseViewHolder hLWBaseViewHolder) {
        this.f$0 = movieTypeTagAdapter;
        this.f$1 = typeBean;
        this.f$2 = hLWBaseViewHolder;
    }

    public final void onClick(View view) {
        this.f$0.lambda$convert$0$MovieTypeTagAdapter(this.f$1, this.f$2, view);
    }
}
