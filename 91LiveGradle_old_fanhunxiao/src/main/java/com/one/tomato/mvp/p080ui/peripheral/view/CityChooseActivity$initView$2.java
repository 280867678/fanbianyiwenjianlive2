package com.one.tomato.mvp.p080ui.peripheral.view;

import android.text.Editable;
import android.text.TextWatcher;
import com.one.tomato.R$id;
import com.one.tomato.entity.p079db.CityDBean;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.widget.ClearEditText;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.peripheral.view.CityChooseActivity$initView$2 */
/* compiled from: CityChooseActivity.kt */
public final class CityChooseActivity$initView$2 implements TextWatcher {
    final /* synthetic */ CityChooseActivity this$0;

    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        Intrinsics.checkParameterIsNotNull(charSequence, "s");
    }

    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        Intrinsics.checkParameterIsNotNull(charSequence, "s");
    }

    /* JADX WARN: Incorrect args count in method signature: ()V */
    CityChooseActivity$initView$2(CityChooseActivity cityChooseActivity) {
        this.this$0 = cityChooseActivity;
    }

    public void afterTextChanged(Editable editable) {
        Intrinsics.checkParameterIsNotNull(editable, "s");
        if (editable.toString().length() != 0) {
            ClearEditText clearEditText = (ClearEditText) this.this$0._$_findCachedViewById(R$id.et_input);
            Intrinsics.checkExpressionValueIsNotNull(clearEditText, "et_input");
            String obj = clearEditText.getText().toString();
            int length = obj.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = obj.charAt(!z ? i : length) <= ' ';
                if (!z) {
                    if (!z2) {
                        z = true;
                    } else {
                        i++;
                    }
                } else if (!z2) {
                    break;
                } else {
                    length--;
                }
            }
            ArrayList<CityDBean> cityList = DBUtil.getCityList(obj.subSequence(i, length + 1).toString());
            Intrinsics.checkExpressionValueIsNotNull(cityList, "DBUtil.getCityList(content)");
            if (cityList == null || cityList.isEmpty()) {
                this.this$0.onEmpty("");
            } else {
                this.this$0.updateData(cityList);
            }
        } else if (!this.this$0.countryDBList.isEmpty()) {
            CityChooseActivity cityChooseActivity = this.this$0;
            cityChooseActivity.updateData(cityChooseActivity.countryDBList);
        }
    }
}
