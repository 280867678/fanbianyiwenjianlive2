package com.one.tomato.dialog;

import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AgentRankDialog.kt */
public final class AgentRankDialog extends CustomAlertDialog {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AgentRankDialog(Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        bottomButtonVisiblity(2);
        setBottomHorizontalLineVisible(false);
        setBottomVerticalLineVisible(false);
        setCanceledOnTouchOutside(true);
        setConfirmButton("我知道了", new View.OnClickListener(this) {
            /* class com.one.tomato.dialog.AgentRankDialog.View$OnClickListenerC23591 */
            final /* synthetic */ AgentRankDialog this$0;

            {
                this.this$0 = r1;
            }

            public final void onClick(View view) {
                this.this$0.dismiss();
            }
        });
        show();
    }
}
