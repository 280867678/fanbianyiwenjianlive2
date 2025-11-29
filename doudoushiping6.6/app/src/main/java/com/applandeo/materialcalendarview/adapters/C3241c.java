package com.applandeo.materialcalendarview.adapters;

import android.widget.TextView;
import com.applandeo.materialcalendarview.p097c.C3263g;
import com.p042a.p043a.p044a.AbstractC2111d;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.applandeo.materialcalendarview.adapters.c */
/* loaded from: classes2.dex */
public final /* synthetic */ class C3241c implements AbstractC2111d {

    /* renamed from: a */
    private final TextView f9718a;

    private C3241c(TextView textView) {
        this.f9718a = textView;
    }

    /* renamed from: a */
    public static AbstractC2111d m61240a(TextView textView) {
        return new C3241c(textView);
    }

    @Override // com.p042a.p043a.p044a.AbstractC2111d
    /* renamed from: a */
    public void mo61113a(Object obj) {
        ((C3263g) obj).m61135a(this.f9718a);
    }
}
