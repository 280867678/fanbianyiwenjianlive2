package com.one.tomato.p083ui.income;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.one.tomato.dialog.CustomAlertDialog;
import com.totfq.liverr.R;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.ui.income.InspectRecordActivity$setListener$2 */
/* compiled from: InspectRecordActivity.kt */
public final class InspectRecordActivity$setListener$2 implements View.OnClickListener {
    final /* synthetic */ InspectRecordActivity this$0;

    InspectRecordActivity$setListener$2(InspectRecordActivity inspectRecordActivity) {
        this.this$0 = inspectRecordActivity;
    }

    public final void onClick(View view) {
        View inflate = LayoutInflater.from(this.this$0.getMContext()).inflate(R.layout.dialog_inspect_rule, (ViewGroup) null);
        CustomAlertDialog customAlertDialog = new CustomAlertDialog(this.this$0.getMContext());
        customAlertDialog.setTitle(R.string.inspect_desc_title);
        customAlertDialog.setContentView(inflate);
        customAlertDialog.bottomButtonVisiblity(2);
        customAlertDialog.setConfirmButtonListener();
    }
}
