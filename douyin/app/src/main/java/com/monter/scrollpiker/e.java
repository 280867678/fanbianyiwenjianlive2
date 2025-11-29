package com.monter.scrollpiker;

import android.content.Context;
import android.view.ViewStub;

/* compiled from: PickerViewDialog.java */
/* loaded from: classes2.dex */
public class e extends a {
    public e(Context context) {
        super(context, 0.0f);
        super.setContentView(R.layout.top_defaults_view_pickerview_dialog);
    }

    @Override // com.monter.scrollpiker.a, android.app.Dialog
    public void setContentView(int i) {
        ViewStub viewStub = (ViewStub) findViewById(R.id.content);
        viewStub.setLayoutResource(i);
        viewStub.inflate();
    }
}
