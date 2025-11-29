package com.seven.movie.pay.mvp.p097ui.fragment;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.core.widget.NestedScrollView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.p097ui.widget.BindBankView;
import com.seven.movie.pay.mvp.p097ui.widget.UnbindBankView;

/* renamed from: com.seven.movie.pay.mvp.ui.fragment.BindBankNewFragment_ViewBinding */
/* loaded from: classes2.dex */
public class BindBankNewFragment_ViewBinding implements Unbinder {
    private BindBankNewFragment target;

    @UiThread
    public BindBankNewFragment_ViewBinding(BindBankNewFragment bindBankNewFragment, View view) {
        this.target = bindBankNewFragment;
        bindBankNewFragment.ubkBank = (UnbindBankView) Utils.findRequiredViewAsType(view, C5080R.C5085id.ubk_bank, "field 'ubkBank'", UnbindBankView.class);
        bindBankNewFragment.nsvBank = (NestedScrollView) Utils.findRequiredViewAsType(view, C5080R.C5085id.nsv_bank, "field 'nsvBank'", NestedScrollView.class);
        bindBankNewFragment.bbkBank = (BindBankView) Utils.findRequiredViewAsType(view, C5080R.C5085id.bbk_bank, "field 'bbkBank'", BindBankView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        BindBankNewFragment bindBankNewFragment = this.target;
        if (bindBankNewFragment != null) {
            this.target = null;
            bindBankNewFragment.ubkBank = null;
            bindBankNewFragment.nsvBank = null;
            bindBankNewFragment.bbkBank = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
