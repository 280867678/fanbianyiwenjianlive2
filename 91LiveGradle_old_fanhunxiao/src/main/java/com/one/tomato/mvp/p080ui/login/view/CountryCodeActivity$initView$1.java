package com.one.tomato.mvp.p080ui.login.view;

import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.entity.p079db.CountryDB;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.widget.ClearEditText;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.login.view.CountryCodeActivity$initView$1 */
/* compiled from: CountryCodeActivity.kt */
final class CountryCodeActivity$initView$1 implements TextView.OnEditorActionListener {
    final /* synthetic */ CountryCodeActivity this$0;

    CountryCodeActivity$initView$1(CountryCodeActivity countryCodeActivity) {
        this.this$0 = countryCodeActivity;
    }

    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 3) {
            return false;
        }
        ClearEditText clearEditText = (ClearEditText) this.this$0._$_findCachedViewById(R$id.et_input);
        Intrinsics.checkExpressionValueIsNotNull(clearEditText, "et_input");
        String obj = clearEditText.getText().toString();
        int length = obj.length() - 1;
        int i2 = 0;
        boolean z = false;
        while (i2 <= length) {
            boolean z2 = obj.charAt(!z ? i2 : length) <= ' ';
            if (!z) {
                if (!z2) {
                    z = true;
                } else {
                    i2++;
                }
            } else if (!z2) {
                break;
            } else {
                length--;
            }
        }
        String obj2 = obj.subSequence(i2, length + 1).toString();
        if (TextUtils.isEmpty(obj2)) {
            return true;
        }
        ArrayList<CountryDB> countryList = DBUtil.getCountryList(obj2);
        Intrinsics.checkExpressionValueIsNotNull(countryList, "DBUtil.getCountryList(content)");
        if (countryList == null || countryList.isEmpty()) {
            this.this$0.onEmpty("");
        } else {
            this.this$0.updateData(countryList);
        }
        ((ClearEditText) this.this$0._$_findCachedViewById(R$id.et_input)).setSelection(obj2.length());
        return true;
    }
}
