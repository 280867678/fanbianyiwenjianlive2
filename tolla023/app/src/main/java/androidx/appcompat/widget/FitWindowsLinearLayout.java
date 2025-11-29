package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AbstractC0272t;

/* loaded from: classes.dex */
public class FitWindowsLinearLayout extends LinearLayout implements AbstractC0272t {

    /* renamed from: a */
    private AbstractC0272t.AbstractC0273a f831a;

    public FitWindowsLinearLayout(Context context) {
        super(context);
    }

    public FitWindowsLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        AbstractC0272t.AbstractC0273a abstractC0273a = this.f831a;
        if (abstractC0273a != null) {
            abstractC0273a.mo26562a(rect);
        }
        return super.fitSystemWindows(rect);
    }

    @Override // androidx.appcompat.widget.AbstractC0272t
    public void setOnFitSystemWindowsListener(AbstractC0272t.AbstractC0273a abstractC0273a) {
        this.f831a = abstractC0273a;
    }
}
