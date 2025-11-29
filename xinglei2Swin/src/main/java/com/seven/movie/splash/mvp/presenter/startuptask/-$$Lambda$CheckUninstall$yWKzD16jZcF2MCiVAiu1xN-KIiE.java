package com.seven.movie.splash.mvp.presenter.startuptask;

import android.view.View;
import android.view.View.OnClickListener;
import java.util.List;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$CheckUninstall$yWKzD16jZcF2MCiVAiu1xN-KIiE implements OnClickListener {
    private final /* synthetic */ CheckUninstall f$0;
    private final /* synthetic */ List f$1;
    private final /* synthetic */ int f$2;

    public /* synthetic */ -$$Lambda$CheckUninstall$yWKzD16jZcF2MCiVAiu1xN-KIiE(CheckUninstall checkUninstall, List list, int i) {
        this.f$0 = checkUninstall;
        this.f$1 = list;
        this.f$2 = i;
    }

    public final void onClick(View view) {
        this.f$0.lambda$showDialog$0$CheckUninstall(this.f$1, this.f$2, view);
    }
}
