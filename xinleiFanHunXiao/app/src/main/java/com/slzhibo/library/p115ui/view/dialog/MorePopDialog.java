package com.slzhibo.library.p115ui.view.dialog;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.slzhibo.library.C6128R;
import com.slzhibo.library.p115ui.view.widget.pop.basepopup.BasePopupWindow;

/* renamed from: com.slzhibo.library.ui.view.dialog.MorePopDialog */
/* loaded from: classes11.dex */
public class MorePopDialog extends BasePopupWindow {
    public MorePopDialog(Context context) {
        super(context);
    }

    public MorePopDialog(Fragment fragment) {
        super(fragment);
    }

    public MorePopDialog(Dialog dialog) {
        super(dialog);
    }

    @Override // com.slzhibo.library.p115ui.view.widget.pop.basepopup.BasePopupWindow
    public View onCreateContentView() {
        return createPopupById(C6128R.C6135layout.fq_dialog_pop_lottery_more);
    }
}
