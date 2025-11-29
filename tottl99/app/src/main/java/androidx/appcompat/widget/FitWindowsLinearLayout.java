package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AbstractC0261t;

/* loaded from: classes.dex */
public class FitWindowsLinearLayout extends LinearLayout implements AbstractC0261t {

    /* renamed from: a */
    private AbstractC0261t.AbstractC0262a f831a;

    public FitWindowsLinearLayout(Context context) {
        super(context);
    }

    public FitWindowsLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        AbstractC0261t.AbstractC0262a abstractC0262a = this.f831a;
        if (abstractC0262a != null) {
            abstractC0262a.mo333a(rect);
        }
        return super.fitSystemWindows(rect);
    }

    @Override // androidx.appcompat.widget.AbstractC0261t
    public void setOnFitSystemWindowsListener(AbstractC0261t.AbstractC0262a abstractC0262a) {
        this.f831a = abstractC0262a;
    }
}
