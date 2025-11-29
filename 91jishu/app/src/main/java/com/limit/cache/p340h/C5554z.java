package com.limit.cache.p340h;

import android.text.Editable;
import android.text.TextWatcher;
import com.umeng.analytics.pro.C6475am;
import p421f.C7145r;
import p421f.p435x.p436b.AbstractC7236l;
import p421f.p435x.p436b.AbstractC7242r;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.h.z */
/* loaded from: classes.dex */
public class C5554z implements TextWatcher {

    /* renamed from: a */
    private AbstractC7242r<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, C7145r> f23222a;

    /* renamed from: b */
    private AbstractC7242r<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, C7145r> f23223b;

    /* renamed from: c */
    private AbstractC7236l<? super Editable, C7145r> f23224c;

    /* renamed from: a */
    public final void m6922a(AbstractC7236l<? super Editable, C7145r> abstractC7236l) {
        C7261l.m1863e(abstractC7236l, "function");
        this.f23224c = abstractC7236l;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        C7261l.m1863e(editable, C6475am.f26134aB);
        AbstractC7236l<? super Editable, C7145r> abstractC7236l = this.f23224c;
        if (abstractC7236l == null) {
            return;
        }
        abstractC7236l.mo336a(editable);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        C7261l.m1863e(charSequence, C6475am.f26134aB);
        AbstractC7242r<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, C7145r> abstractC7242r = this.f23222a;
        if (abstractC7242r == null) {
            return;
        }
        abstractC7242r.m1880a(charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        C7261l.m1863e(charSequence, C6475am.f26134aB);
        AbstractC7242r<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, C7145r> abstractC7242r = this.f23223b;
        if (abstractC7242r == null) {
            return;
        }
        abstractC7242r.m1880a(charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
    }
}
