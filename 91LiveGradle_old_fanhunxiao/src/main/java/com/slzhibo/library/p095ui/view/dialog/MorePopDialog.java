package com.slzhibo.library.p095ui.view.dialog;

import android.support.p002v4.app.Fragment;
import android.view.View;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.p095ui.view.widget.pop.basepopup.BasePopupWindow;

/* renamed from: com.slzhibo.library.ui.view.dialog.MorePopDialog */
public class MorePopDialog extends BasePopupWindow {
    public MorePopDialog(Fragment fragment) {
        super(fragment);
    }

    @Override // com.slzhibo.library.p095ui.view.widget.pop.basepopup.BasePopupWindow
    public View onCreateContentView() {
        return createPopupById(R$layout.fq_dialog_pop_lottery_more);
    }
}
