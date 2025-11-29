package com.one.tomato.mvp.p080ui.login.view;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.entity.p079db.CountryDB;
import com.one.tomato.utils.DBUtil;

/* renamed from: com.one.tomato.mvp.ui.login.view.LoginActivity$addListener$13 */
/* compiled from: LoginActivity.kt */
public final class LoginActivity$addListener$13 implements TextWatcher {
    final /* synthetic */ LoginActivity this$0;

    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    /* JADX WARN: Incorrect args count in method signature: ()V */
    LoginActivity$addListener$13(LoginActivity loginActivity) {
        this.this$0 = loginActivity;
    }

    public void afterTextChanged(Editable editable) {
        String valueOf = String.valueOf(editable);
        if (valueOf.length() > 0) {
            CountryDB queryCountry = DBUtil.queryCountry(valueOf);
            if (queryCountry != null) {
                ((TextView) this.this$0._$_findCachedViewById(R$id.tv_country_name)).setText(queryCountry.getCountryName());
            } else {
                ((TextView) this.this$0._$_findCachedViewById(R$id.tv_country_name)).setText("");
            }
        }
    }
}
