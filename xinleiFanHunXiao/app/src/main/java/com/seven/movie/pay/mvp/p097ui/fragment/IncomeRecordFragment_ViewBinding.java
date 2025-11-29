package com.seven.movie.pay.mvp.p097ui.fragment;

import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.pay.C5080R;

/* renamed from: com.seven.movie.pay.mvp.ui.fragment.IncomeRecordFragment_ViewBinding */
/* loaded from: classes2.dex */
public class IncomeRecordFragment_ViewBinding implements Unbinder {
    private IncomeRecordFragment target;

    @UiThread
    public IncomeRecordFragment_ViewBinding(IncomeRecordFragment incomeRecordFragment, View view) {
        this.target = incomeRecordFragment;
        incomeRecordFragment.mLlHead = (LinearLayout) Utils.findRequiredViewAsType(view, C5080R.C5085id.ll_head, "field 'mLlHead'", LinearLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        IncomeRecordFragment incomeRecordFragment = this.target;
        if (incomeRecordFragment != null) {
            this.target = null;
            incomeRecordFragment.mLlHead = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
