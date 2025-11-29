package com.lxj.xpopup.impl;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.lxj.xpopup.C4496R;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.p252b.OnCancelListener;
import com.lxj.xpopup.p252b.OnConfirmListener;

/* loaded from: classes2.dex */
public class ConfirmPopupView extends CenterPopupView implements View.OnClickListener {

    /* renamed from: d */
    OnCancelListener f25845d;

    /* renamed from: e */
    OnConfirmListener f25846e;

    /* renamed from: f */
    TextView f25847f;

    /* renamed from: g */
    TextView f25848g;

    /* renamed from: h */
    TextView f25849h;

    /* renamed from: i */
    TextView f25850i;

    /* renamed from: j */
    String f25851j;

    /* renamed from: p */
    String f25852p;

    /* renamed from: q */
    String f25853q;

    /* renamed from: r */
    String f25854r;

    /* renamed from: s */
    String f25855s;

    /* renamed from: t */
    boolean f25856t = false;

    public ConfirmPopupView(@NonNull Context context) {
        super(context);
    }

    /* renamed from: a */
    public ConfirmPopupView mo10547a(int i) {
        this.f25687b = i;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return this.f25687b != 0 ? this.f25687b : C4496R.C4499layout._xpopup_center_impl_confirm;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    /* renamed from: a */
    public void mo10540a() {
        super.mo10540a();
        this.f25847f = (TextView) findViewById(C4496R.C4498id.tv_title);
        this.f25848g = (TextView) findViewById(C4496R.C4498id.tv_content);
        this.f25849h = (TextView) findViewById(C4496R.C4498id.tv_cancel);
        this.f25850i = (TextView) findViewById(C4496R.C4498id.tv_confirm);
        if (this.f25687b == 0) {
            m10551b();
        }
        this.f25849h.setOnClickListener(this);
        this.f25850i.setOnClickListener(this);
        if (!TextUtils.isEmpty(this.f25851j)) {
            this.f25847f.setText(this.f25851j);
        } else {
            this.f25847f.setVisibility(8);
        }
        if (!TextUtils.isEmpty(this.f25852p)) {
            this.f25848g.setText(this.f25852p);
        } else {
            this.f25848g.setVisibility(8);
        }
        if (!TextUtils.isEmpty(this.f25854r)) {
            this.f25849h.setText(this.f25854r);
        }
        if (!TextUtils.isEmpty(this.f25855s)) {
            this.f25850i.setText(this.f25855s);
        }
        if (this.f25856t) {
            this.f25849h.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void m10551b() {
        this.f25849h.setTextColor(XPopup.m10784b());
        this.f25850i.setTextColor(XPopup.m10784b());
    }

    /* renamed from: a */
    public ConfirmPopupView m10554a(OnConfirmListener cVar, OnCancelListener aVar) {
        this.f25845d = aVar;
        this.f25846e = cVar;
        return this;
    }

    /* renamed from: a */
    public ConfirmPopupView m10552a(String str, String str2, String str3) {
        this.f25851j = str;
        this.f25852p = str2;
        this.f25853q = str3;
        return this;
    }

    /* renamed from: a */
    public ConfirmPopupView m10553a(String str) {
        this.f25854r = str;
        return this;
    }

    /* renamed from: b */
    public ConfirmPopupView m10550b(String str) {
        this.f25855s = str;
        return this;
    }

    /* renamed from: c */
    public ConfirmPopupView m10549c() {
        this.f25856t = true;
        return this;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.f25849h) {
            OnCancelListener aVar = this.f25845d;
            if (aVar != null) {
                aVar.m10779a();
            }
            mo10588n();
        } else if (view == this.f25850i) {
            OnConfirmListener cVar = this.f25846e;
            if (cVar != null) {
                cVar.m10730a();
            }
            if (this.f25667k.f25786d.booleanValue()) {
                mo10588n();
            }
        }
    }
}
