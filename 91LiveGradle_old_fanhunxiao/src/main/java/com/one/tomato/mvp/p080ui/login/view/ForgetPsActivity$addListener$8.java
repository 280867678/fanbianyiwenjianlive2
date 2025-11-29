package com.one.tomato.mvp.p080ui.login.view;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.entity.p079db.CountryDB;
import com.one.tomato.utils.DBUtil;

/* renamed from: com.one.tomato.mvp.ui.login.view.ForgetPsActivity$addListener$8 */
/* compiled from: ForgetPsActivity.kt */
public final class ForgetPsActivity$addListener$8 implements TextWatcher {
    final /* synthetic */ ForgetPsActivity this$0;

    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    /* JADX WARN: Incorrect args count in method signature: ()V */
    ForgetPsActivity$addListener$8(ForgetPsActivity forgetPsActivity) {
        this.this$0 = forgetPsActivity;
    }

    public void afterTextChanged(Editable editable) {
        CountryDB queryCountry;
        String valueOf = String.valueOf(editable);
        if ((valueOf.length() > 0) && (queryCountry = DBUtil.queryCountry(valueOf)) != null) {
            ((TextView) this.this$0._$_findCachedViewById(R$id.tv_country_name)).setText(queryCountry.getCountryName());
        }
    }
}
