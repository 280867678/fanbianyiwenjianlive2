package com.monter.scrollpiker;

import android.content.Context;
import android.view.ViewStub;

/* renamed from: com.monter.scrollpiker.e */
/* loaded from: classes2.dex */
public class PickerViewDialog extends BottomFullWidthDialog {
    public PickerViewDialog(Context context) {
        super(context, 0.0f);
        super.setContentView(C5087R.C5090layout.top_defaults_view_pickerview_dialog);
    }

    @Override // com.monter.scrollpiker.BottomFullWidthDialog, android.app.Dialog
    public void setContentView(int i) {
        ViewStub viewStub = (ViewStub) findViewById(C5087R.C5089id.content);
        viewStub.setLayoutResource(i);
        viewStub.inflate();
    }
}
