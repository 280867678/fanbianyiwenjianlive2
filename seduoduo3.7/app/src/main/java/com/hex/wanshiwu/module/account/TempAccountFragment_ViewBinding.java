package com.hex.wanshiwu.module.account;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.aiyouni.sdd67.R;

/* loaded from: classes2.dex */
public class TempAccountFragment_ViewBinding implements Unbinder {

    /* renamed from: a */
    public TempAccountFragment f28664a;

    @UiThread
    public TempAccountFragment_ViewBinding(TempAccountFragment tempAccountFragment, View view) {
        this.f28664a = tempAccountFragment;
        tempAccountFragment.accountUI = (TextView) Utils.m36106b(view, R.id.temp_account, "field 'accountUI'", TextView.class);
        tempAccountFragment.pwUI = (TextView) Utils.m36106b(view, R.id.temp_pw, "field 'pwUI'", TextView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    /* renamed from: a */
    public void mo8934a() {
        TempAccountFragment tempAccountFragment = this.f28664a;
        if (tempAccountFragment != null) {
            this.f28664a = null;
            tempAccountFragment.accountUI = null;
            tempAccountFragment.pwUI = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
