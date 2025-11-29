package com.niming.weipa.p274ui.find_account;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.lili.dwalulu.R;
import com.niming.framework.widget.TitleView;

/* renamed from: com.niming.weipa.ui.find_account.FindAccountByZiLiaoActivity_ViewBinding */
/* loaded from: classes2.dex */
public class FindAccountByZiLiaoActivity_ViewBinding implements Unbinder {

    /* renamed from: b */
    private FindAccountByZiLiaoActivity f27395b;

    /* renamed from: c */
    private View f27396c;

    @UiThread
    public FindAccountByZiLiaoActivity_ViewBinding(FindAccountByZiLiaoActivity findAccountByZiLiaoActivity) {
        this(findAccountByZiLiaoActivity, findAccountByZiLiaoActivity.getWindow().getDecorView());
    }

    @UiThread
    public FindAccountByZiLiaoActivity_ViewBinding(final FindAccountByZiLiaoActivity findAccountByZiLiaoActivity, View view) {
        this.f27395b = findAccountByZiLiaoActivity;
        findAccountByZiLiaoActivity.titleView = (TitleView) Utils.m30443b(view, R.id.title_view, "field 'titleView'", TitleView.class);
        findAccountByZiLiaoActivity.etOrderId = (EditText) Utils.m30443b(view, R.id.et_order_id, "field 'etOrderId'", EditText.class);
        findAccountByZiLiaoActivity.etNickName = (EditText) Utils.m30443b(view, R.id.et_nick_name, "field 'etNickName'", EditText.class);
        findAccountByZiLiaoActivity.etLoginTime = (EditText) Utils.m30443b(view, R.id.et_login_time, "field 'etLoginTime'", EditText.class);
        findAccountByZiLiaoActivity.etNote = (EditText) Utils.m30443b(view, R.id.et_note, "field 'etNote'", EditText.class);
        View a = Utils.m30447a(view, (int) R.id.tv_login, "field 'tvLogin' and method 'onViewClicked'");
        findAccountByZiLiaoActivity.tvLogin = (TextView) Utils.m30441c(a, R.id.tv_login, "field 'tvLogin'", TextView.class);
        this.f27396c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.ui.find_account.FindAccountByZiLiaoActivity_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                findAccountByZiLiaoActivity.onViewClicked();
            }
        });
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        FindAccountByZiLiaoActivity findAccountByZiLiaoActivity = this.f27395b;
        if (findAccountByZiLiaoActivity != null) {
            this.f27395b = null;
            findAccountByZiLiaoActivity.titleView = null;
            findAccountByZiLiaoActivity.etOrderId = null;
            findAccountByZiLiaoActivity.etNickName = null;
            findAccountByZiLiaoActivity.etLoginTime = null;
            findAccountByZiLiaoActivity.etNote = null;
            findAccountByZiLiaoActivity.tvLogin = null;
            this.f27396c.setOnClickListener(null);
            this.f27396c = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
