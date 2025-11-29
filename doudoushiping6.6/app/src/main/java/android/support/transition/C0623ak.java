package android.support.transition;

import android.content.Context;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0213ak;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC0213ak(m72229a = 14)
/* renamed from: android.support.transition.ak */
/* loaded from: classes3.dex */
public class C0623ak extends ViewOverlayApi14 implements AbstractC0625am {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C0623ak(Context context, ViewGroup viewGroup, View view) {
        super(context, viewGroup, view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C0623ak m70625a(ViewGroup viewGroup) {
        return (C0623ak) ViewOverlayApi14.m70691d(viewGroup);
    }

    @Override // android.support.transition.AbstractC0625am
    /* renamed from: a */
    public void mo70624a(@AbstractC0208af View view) {
        this.f2559a.m70687a(view);
    }

    @Override // android.support.transition.AbstractC0625am
    /* renamed from: b */
    public void mo70623b(@AbstractC0208af View view) {
        this.f2559a.m70682b(view);
    }
}
