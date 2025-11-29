package com.lxj.xpopup.impl;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.lxj.xpopup.C4885R;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.p276b.OnCancelListener;
import com.lxj.xpopup.p276b.OnConfirmListener;

/* loaded from: classes2.dex */
public class ConfirmPopupView extends CenterPopupView implements View.OnClickListener {

    /* renamed from: d */
    OnCancelListener f28029d;

    /* renamed from: e */
    OnConfirmListener f28030e;

    /* renamed from: f */
    TextView f28031f;

    /* renamed from: g */
    TextView f28032g;

    /* renamed from: h */
    TextView f28033h;

    /* renamed from: i */
    TextView f28034i;

    /* renamed from: j */
    String f28035j;

    /* renamed from: p */
    String f28036p;

    /* renamed from: q */
    String f28037q;

    /* renamed from: r */
    String f28038r;

    /* renamed from: s */
    String f28039s;

    /* renamed from: t */
    boolean f28040t = false;

    public ConfirmPopupView(@NonNull Context context) {
        super(context);
    }

    /* renamed from: a */
    public ConfirmPopupView mo12959a(int i) {
        this.f27871b = i;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return this.f27871b != 0 ? this.f27871b : C4885R.C4888layout._xpopup_center_impl_confirm;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    /* renamed from: a */
    public void mo6314a() {
        super.mo6314a();
        this.f28031f = (TextView) findViewById(C4885R.C4887id.tv_title);
        this.f28032g = (TextView) findViewById(C4885R.C4887id.tv_content);
        this.f28033h = (TextView) findViewById(C4885R.C4887id.tv_cancel);
        this.f28034i = (TextView) findViewById(C4885R.C4887id.tv_confirm);
        if (this.f27871b == 0) {
            m12963b();
        }
        this.f28033h.setOnClickListener(this);
        this.f28034i.setOnClickListener(this);
        if (!TextUtils.isEmpty(this.f28035j)) {
            this.f28031f.setText(this.f28035j);
        } else {
            this.f28031f.setVisibility(8);
        }
        if (!TextUtils.isEmpty(this.f28036p)) {
            this.f28032g.setText(this.f28036p);
        } else {
            this.f28032g.setVisibility(8);
        }
        if (!TextUtils.isEmpty(this.f28038r)) {
            this.f28033h.setText(this.f28038r);
        }
        if (!TextUtils.isEmpty(this.f28039s)) {
            this.f28034i.setText(this.f28039s);
        }
        if (this.f28040t) {
            this.f28033h.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void m12963b() {
        this.f28033h.setTextColor(XPopup.m13186b());
        this.f28034i.setTextColor(XPopup.m13186b());
    }

    /* renamed from: a */
    public ConfirmPopupView m12966a(OnConfirmListener cVar, OnCancelListener aVar) {
        this.f28029d = aVar;
        this.f28030e = cVar;
        return this;
    }

    /* renamed from: a */
    public ConfirmPopupView m12964a(String str, String str2, String str3) {
        this.f28035j = str;
        this.f28036p = str2;
        this.f28037q = str3;
        return this;
    }

    /* renamed from: a */
    public ConfirmPopupView m12965a(String str) {
        this.f28038r = str;
        return this;
    }

    /* renamed from: b */
    public ConfirmPopupView m12962b(String str) {
        this.f28039s = str;
        return this;
    }

    /* renamed from: c */
    public ConfirmPopupView m12961c() {
        this.f28040t = true;
        return this;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.f28033h) {
            OnCancelListener aVar = this.f28029d;
            if (aVar != null) {
                aVar.m13181a();
            }
            mo6285n();
        } else if (view == this.f28034i) {
            OnConfirmListener cVar = this.f28030e;
            if (cVar != null) {
                cVar.m13132a();
            }
            if (this.f27851k.f27970d.booleanValue()) {
                mo6285n();
            }
        }
    }
}
