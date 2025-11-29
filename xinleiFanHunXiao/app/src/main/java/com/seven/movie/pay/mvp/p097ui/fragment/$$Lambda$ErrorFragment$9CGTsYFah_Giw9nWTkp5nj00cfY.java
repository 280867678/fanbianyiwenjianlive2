package com.seven.movie.pay.mvp.p097ui.fragment;

import android.view.View;
import com.seven.movie.commonsdk.core.EventBusHub;
import org.simple.eventbus.EventBus;

/* compiled from: lambda */
/* renamed from: com.seven.movie.pay.mvp.ui.fragment.-$$Lambda$ErrorFragment$9CGTsYFah_Giw9nWTkp5nj00cfY  reason: invalid class name */
/* loaded from: classes2.dex */
public final /* synthetic */ class $$Lambda$ErrorFragment$9CGTsYFah_Giw9nWTkp5nj00cfY implements View.OnClickListener {
    public static final /* synthetic */ $$Lambda$ErrorFragment$9CGTsYFah_Giw9nWTkp5nj00cfY INSTANCE = new $$Lambda$ErrorFragment$9CGTsYFah_Giw9nWTkp5nj00cfY();

    private /* synthetic */ $$Lambda$ErrorFragment$9CGTsYFah_Giw9nWTkp5nj00cfY() {
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        EventBus.getDefault().post(true, EventBusHub.REFRESH_WALLET);
    }
}
