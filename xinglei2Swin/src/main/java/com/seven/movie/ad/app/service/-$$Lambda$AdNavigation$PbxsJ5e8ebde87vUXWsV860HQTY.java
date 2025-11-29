package com.seven.movie.ad.app.service;

import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonservice.ad.bean.PBootADs;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$AdNavigation$PbxsJ5e8ebde87vUXWsV860HQTY implements OnClickListener {
    private final /* synthetic */ AdNavigation f$0;
    private final /* synthetic */ PBootADs f$1;
    private final /* synthetic */ JumpDialog f$2;

    public /* synthetic */ -$$Lambda$AdNavigation$PbxsJ5e8ebde87vUXWsV860HQTY(AdNavigation adNavigation, PBootADs pBootADs, JumpDialog jumpDialog) {
        this.f$0 = adNavigation;
        this.f$1 = pBootADs;
        this.f$2 = jumpDialog;
    }

    public final void onClick(View view) {
        this.f$0.lambda$setNewSmallWeb$2$AdNavigation(this.f$1, this.f$2, view);
    }
}
