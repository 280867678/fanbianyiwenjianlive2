package com.seven.movie.pay.mvp.ui.fragment;

import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.commonsdk.core.EventBusHub;
import org.simple.eventbus.EventBus;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$ErrorFragment$9CGTsYFah_Giw9nWTkp5nj00cfY implements OnClickListener {
    public static final /* synthetic */ -$$Lambda$ErrorFragment$9CGTsYFah_Giw9nWTkp5nj00cfY INSTANCE = new -$$Lambda$ErrorFragment$9CGTsYFah_Giw9nWTkp5nj00cfY();

    private /* synthetic */ -$$Lambda$ErrorFragment$9CGTsYFah_Giw9nWTkp5nj00cfY() {
    }

    public final void onClick(View view) {
        EventBus.getDefault().post(Boolean.valueOf(true), EventBusHub.REFRESH_WALLET);
    }
}
