package com.seven.movie.pay.mvp.p097ui.fragment;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.core.widget.NestedScrollView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.p097ui.widget.BindBankView;
import com.seven.movie.pay.mvp.p097ui.widget.UnBindAlipayView;

/* renamed from: com.seven.movie.pay.mvp.ui.fragment.BindAlipayNewFragment_ViewBinding */
/* loaded from: classes2.dex */
public class BindAlipayNewFragment_ViewBinding implements Unbinder {
    private BindAlipayNewFragment target;

    @UiThread
    public BindAlipayNewFragment_ViewBinding(BindAlipayNewFragment bindAlipayNewFragment, View view) {
        this.target = bindAlipayNewFragment;
        bindAlipayNewFragment.ubkBank = (UnBindAlipayView) Utils.findRequiredViewAsType(view, C5080R.C5085id.ubk_bank, "field 'ubkBank'", UnBindAlipayView.class);
        bindAlipayNewFragment.bbkBank = (BindBankView) Utils.findRequiredViewAsType(view, C5080R.C5085id.bbk_bank, "field 'bbkBank'", BindBankView.class);
        bindAlipayNewFragment.nsvBank = (NestedScrollView) Utils.findRequiredViewAsType(view, C5080R.C5085id.nsv_bank, "field 'nsvBank'", NestedScrollView.class);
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
