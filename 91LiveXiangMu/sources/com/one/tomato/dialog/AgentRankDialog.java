package com.one.tomato.dialog;

import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AgentRankDialog.kt */
/* loaded from: classes3.dex */
public final class AgentRankDialog extends CustomAlertDialog {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AgentRankDialog(Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        bottomButtonVisiblity(2);
        setBottomHorizontalLineVisible(false);
        setBottomVerticalLineVisible(false);
        setCanceledOnTouchOutside(true);
        setConfirmButton("我知道了", new View.OnClickListener() { // from class: com.one.tomato.dialog.AgentRankDialog.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AgentRankDialog.this.dismiss();
            }
        });
        show();
    }
}
