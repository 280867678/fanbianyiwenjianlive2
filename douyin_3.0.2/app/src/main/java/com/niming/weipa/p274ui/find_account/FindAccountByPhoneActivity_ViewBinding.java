package com.niming.weipa.p274ui.find_account;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.lili.dwalulu.R;
import com.niming.framework.widget.ClearAbleEditText;
import com.niming.framework.widget.TitleView;

/* renamed from: com.niming.weipa.ui.find_account.FindAccountByPhoneActivity_ViewBinding */
/* loaded from: classes2.dex */
public class FindAccountByPhoneActivity_ViewBinding implements Unbinder {

    /* renamed from: b */
    private FindAccountByPhoneActivity f27381b;

    /* renamed from: c */
    private View f27382c;

    /* renamed from: d */
    private View f27383d;

    /* renamed from: e */
    private View f27384e;

    @UiThread
    public FindAccountByPhoneActivity_ViewBinding(FindAccountByPhoneActivity findAccountByPhoneActivity) {
        this(findAccountByPhoneActivity, findAccountByPhoneActivity.getWindow().getDecorView());
    }

    @UiThread
    public FindAccountByPhoneActivity_ViewBinding(final FindAccountByPhoneActivity findAccountByPhoneActivity, View view) {
        this.f27381b = findAccountByPhoneActivity;
        findAccountByPhoneActivity.titleView = (TitleView) Utils.m30443b(view, R.id.title_view, "field 'titleView'", TitleView.class);
        View a = Utils.m30447a(view, (int) R.id.tv_country_code, "field 'tvCountryCode' and method 'onViewClicked'");
        findAccountByPhoneActivity.tvCountryCode = (TextView) Utils.m30441c(a, R.id.tv_country_code, "field 'tvCountryCode'", TextView.class);
        this.f27382c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.ui.find_account.FindAccountByPhoneActivity_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                findAccountByPhoneActivity.onViewClicked(view2);
            }
        });
        findAccountByPhoneActivity.etAccount = (ClearAbleEditText) Utils.m30443b(view, R.id.et_account, "field 'etAccount'", ClearAbleEditText.class);
        findAccountByPhoneActivity.rlAccount = (RelativeLayout) Utils.m30443b(view, R.id.rl_account, "field 'rlAccount'", RelativeLayout.class);
        findAccountByPhoneActivity.etValidate = (ClearAbleEditText) Utils.m30443b(view, R.id.et_validate, "field 'etValidate'", ClearAbleEditText.class);
        View a2 = Utils.m30447a(view, (int) R.id.tv_get_code, "field 'tvGetCode' and method 'onViewClicked'");
        findAccountByPhoneActivity.tvGetCode = (TextView) Utils.m30441c(a2, R.id.tv_get_code, "field 'tvGetCode'", TextView.class);
        this.f27383d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.ui.find_account.FindAccountByPhoneActivity_ViewBinding.2
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                findAccountByPhoneActivity.onViewClicked(view2);
            }
        });
        findAccountByPhoneActivity.rlValidate = (RelativeLayout) Utils.m30443b(view, R.id.rl_validate, "field 'rlValidate'", RelativeLayout.class);
        View a3 = Utils.m30447a(view, (int) R.id.tv_login, "field 'tvLogin' and method 'onViewClicked'");
        findAccountByPhoneActivity.tvLogin = (TextView) Utils.m30441c(a3, R.id.tv_login, "field 'tvLogin'", TextView.class);
        this.f27384e = a3;
        a3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.ui.find_account.FindAccountByPhoneActivity_ViewBinding.3
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                findAccountByPhoneActivity.onViewClicked(view2);
            }
        });
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        FindAccountByPhoneActivity findAccountByPhoneActivity = this.f27381b;
        if (findAccountByPhoneActivity != null) {
            this.f27381b = null;
            findAccountByPhoneActivity.titleView = null;
            findAccountByPhoneActivity.tvCountryCode = null;
            findAccountByPhoneActivity.etAccount = null;
            findAccountByPhoneActivity.rlAccount = null;
            findAccountByPhoneActivity.etValidate = null;
            findAccountByPhoneActivity.tvGetCode = null;
            findAccountByPhoneActivity.rlValidate = null;
            findAccountByPhoneActivity.tvLogin = null;
            this.f27382c.setOnClickListener(null);
            this.f27382c = null;
            this.f27383d.setOnClickListener(null);
            this.f27383d = null;
            this.f27384e.setOnClickListener(null);
            this.f27384e = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
