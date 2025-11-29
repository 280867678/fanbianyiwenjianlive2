package android.support.p036v7.widget;

import android.content.Context;
import android.graphics.Rect;
import android.support.p036v7.widget.FitWindowsViewGroup;
import android.util.AttributeSet;
import android.widget.LinearLayout;

/* renamed from: android.support.v7.widget.FitWindowsLinearLayout */
/* loaded from: classes.dex */
public class FitWindowsLinearLayout extends LinearLayout implements FitWindowsViewGroup {

    /* renamed from: a */
    private FitWindowsViewGroup.AbstractC0739a f3460a;

    public FitWindowsLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.support.p036v7.widget.FitWindowsViewGroup
    public void setOnFitSystemWindowsListener(FitWindowsViewGroup.AbstractC0739a aVar) {
        this.f3460a = aVar;
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        FitWindowsViewGroup.AbstractC0739a aVar = this.f3460a;
        if (aVar != null) {
            aVar.mo22268a(rect);
        }
        return super.fitSystemWindows(rect);
    }
}
