package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AbstractC0272t;

/* loaded from: classes.dex */
public class FitWindowsFrameLayout extends FrameLayout implements AbstractC0272t {

    /* renamed from: a */
    private AbstractC0272t.AbstractC0273a f830a;

    public FitWindowsFrameLayout(Context context) {
        super(context);
    }

    public FitWindowsFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        AbstractC0272t.AbstractC0273a abstractC0273a = this.f830a;
        if (abstractC0273a != null) {
            abstractC0273a.mo25527a(rect);
        }
        return super.fitSystemWindows(rect);
    }

    @Override // androidx.appcompat.widget.AbstractC0272t
    public void setOnFitSystemWindowsListener(AbstractC0272t.AbstractC0273a abstractC0273a) {
        this.f830a = abstractC0273a;
    }
}
