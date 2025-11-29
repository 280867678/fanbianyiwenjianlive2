package com.lingrui.app.ui.activity.video;

import android.view.View;
import com.alibaba.android.arouter.launcher.ARouter;
import com.lingrui.app.base.Constant;

/* compiled from: lambda */
/* renamed from: com.lingrui.app.ui.activity.video.-$$Lambda$VideoPlayActivity$iOER0rZlhkyW7R5WwDGsaSGGRk0  reason: invalid class name */
/* loaded from: classes6.dex */
public final /* synthetic */ class $$Lambda$VideoPlayActivity$iOER0rZlhkyW7R5WwDGsaSGGRk0 implements View.OnClickListener {
    public static final /* synthetic */ $$Lambda$VideoPlayActivity$iOER0rZlhkyW7R5WwDGsaSGGRk0 INSTANCE = new $$Lambda$VideoPlayActivity$iOER0rZlhkyW7R5WwDGsaSGGRk0();

    private /* synthetic */ $$Lambda$VideoPlayActivity$iOER0rZlhkyW7R5WwDGsaSGGRk0() {
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ARouter.getInstance().build(Constant.ACTIVITY_URL_DOWNLOAD).navigation();
    }
}
