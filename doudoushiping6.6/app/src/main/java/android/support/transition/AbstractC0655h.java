package android.support.transition;

import android.graphics.Matrix;
import android.support.annotation.AbstractC0213ak;
import android.view.View;
import android.view.ViewGroup;

@AbstractC0213ak(m72229a = 14)
/* renamed from: android.support.transition.h */
/* loaded from: classes3.dex */
interface AbstractC0655h {

    /* renamed from: android.support.transition.h$a */
    /* loaded from: classes3.dex */
    public interface AbstractC0656a {
        /* renamed from: a */
        AbstractC0655h mo70559a(View view, ViewGroup viewGroup, Matrix matrix);

        /* renamed from: a */
        void mo70560a(View view);
    }

    /* renamed from: a */
    void mo70561a(ViewGroup viewGroup, View view);

    void setVisibility(int i);
}
