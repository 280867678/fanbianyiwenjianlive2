package com.limit.cache.p341h;

import android.text.Editable;
import android.text.TextWatcher;
import com.umeng.analytics.pro.C6448am;
import p423f.C7118r;
import p423f.p437x.p438b.AbstractC7209l;
import p423f.p437x.p438b.AbstractC7215r;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.h.z */
/* loaded from: classes.dex */
public class C5528z implements TextWatcher {

    /* renamed from: a */
    private AbstractC7215r<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, C7118r> f21070a;

    /* renamed from: b */
    private AbstractC7215r<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, C7118r> f21071b;

    /* renamed from: c */
    private AbstractC7209l<? super Editable, C7118r> f21072c;

    /* renamed from: a */
    public final void mo21180a(AbstractC7209l<? super Editable, C7118r> abstractC7209l) {
        C7234l.m30617e(abstractC7209l, "function");
        this.f21072c = abstractC7209l;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        C7234l.m30617e(editable, C6448am.f23973aB);
        AbstractC7209l<? super Editable, C7118r> abstractC7209l = this.f21072c;
        if (abstractC7209l == null) {
            return;
        }
        abstractC7209l.mo21298a(editable);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        C7234l.m30617e(charSequence, C6448am.f23973aB);
        AbstractC7215r<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, C7118r> abstractC7215r = this.f21070a;
        if (abstractC7215r == null) {
            return;
        }
        abstractC7215r.mo25010a(charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        C7234l.m30617e(charSequence, C6448am.f23973aB);
        AbstractC7215r<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, C7118r> abstractC7215r = this.f21071b;
        if (abstractC7215r == null) {
            return;
        }
        abstractC7215r.mo25010a(charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
    }
}
