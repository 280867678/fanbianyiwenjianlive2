package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AbstractC0261t;

/* loaded from: classes.dex */
public class FitWindowsFrameLayout extends FrameLayout implements AbstractC0261t {

    /* renamed from: a */
    private AbstractC0261t.AbstractC0262a f830a;

    public FitWindowsFrameLayout(Context context) {
        super(context);
    }

    public FitWindowsFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        AbstractC0261t.AbstractC0262a abstractC0262a = this.f830a;
        if (abstractC0262a != null) {
            abstractC0262a.mo333a(rect);
        }
        return super.fitSystemWindows(rect);
    }

    @Override // androidx.appcompat.widget.AbstractC0261t
    public void setOnFitSystemWindowsListener(AbstractC0261t.AbstractC0262a abstractC0262a) {
        this.f830a = abstractC0262a;
    }
}
