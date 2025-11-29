package com.tomatolive.library.p400ui.view.dialog;

import android.content.Context;
import android.view.View;
import com.tomatolive.library.C14375R;
import razerdp.basepopup.BasePopupWindow;

/* renamed from: com.tomatolive.library.ui.view.dialog.MorePopDialog */
/* loaded from: classes5.dex */
public class MorePopDialog extends BasePopupWindow {
    public MorePopDialog(Context context) {
        super(context);
    }

    @Override // razerdp.basepopup.AbstractC21646a
    public View onCreateContentView() {
        return createPopupById(C14375R.C14379layout.fq_dialog_pop_lottery_more);
    }
}
