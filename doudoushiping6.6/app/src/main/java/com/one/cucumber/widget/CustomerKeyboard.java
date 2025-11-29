package com.one.cucumber.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.one.cucumber.C8607R;

/* loaded from: classes4.dex */
public class CustomerKeyboard extends LinearLayout implements View.OnClickListener {

    /* renamed from: a */
    private AbstractC10913a f37162a;

    /* renamed from: com.one.cucumber.widget.CustomerKeyboard$a */
    /* loaded from: classes4.dex */
    public interface AbstractC10913a {
        /* renamed from: a */
        void mo35456a();

        /* renamed from: a */
        void mo35455a(String str);
    }

    public CustomerKeyboard(Context context) {
        this(context, null);
    }

    public CustomerKeyboard(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CustomerKeyboard(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        inflate(context, C8607R.C8611layout.ui_customer_keyboard, this);
        setChildViewOnclick(this);
    }

    private void setChildViewOnclick(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof ViewGroup) {
                setChildViewOnclick((ViewGroup) childAt);
            } else {
                childAt.setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC10913a aVar;
        AbstractC10913a aVar2;
        if (view instanceof TextView) {
            String charSequence = ((TextView) view).getText().toString();
            if (!TextUtils.isEmpty(charSequence) && (aVar2 = this.f37162a) != null) {
                aVar2.mo35455a(charSequence);
            }
        } else if ((view instanceof ImageView) && (aVar = this.f37162a) != null) {
            aVar.mo35456a();
        }
    }

    public void setOnCustomerKeyboardClickListener(AbstractC10913a aVar) {
        this.f37162a = aVar;
    }
}
