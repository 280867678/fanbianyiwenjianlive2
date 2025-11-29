package com.seven.movie.pay.mvp.ui.fragment;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.core.widget.NestedScrollView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.pay.R;
import com.seven.movie.pay.mvp.ui.widget.BindBankView;
import com.seven.movie.pay.mvp.ui.widget.UnBindAlipayView;

/* loaded from: classes2.dex */
public class BindAlipayNewFragment_ViewBinding implements Unbinder {
    private BindAlipayNewFragment target;

    @UiThread
    public BindAlipayNewFragment_ViewBinding(BindAlipayNewFragment bindAlipayNewFragment, View view) {
        this.target = bindAlipayNewFragment;
        bindAlipayNewFragment.ubkBank = (UnBindAlipayView) Utils.findRequiredViewAsType(view, R.id.ubk_bank, "field 'ubkBank'", UnBindAlipayView.class);
        bindAlipayNewFragment.bbkBank = (BindBankView) Utils.findRequiredViewAsType(view, R.id.bbk_bank, "field 'bbkBank'", BindBankView.class);
        bindAlipayNewFragment.nsvBank = (NestedScrollView) Utils.findRequiredViewAsType(view, R.id.nsv_bank, "field 'nsvBank'", NestedScrollView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        BindAlipayNewFragment bindAlipayNewFragment = this.target;
        if (bindAlipayNewFragment != null) {
            this.target = null;
            bindAlipayNewFragment.ubkBank = null;
            bindAlipayNewFragment.bbkBank = null;
            bindAlipayNewFragment.nsvBank = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
