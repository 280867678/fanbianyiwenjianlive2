package android.support.p036v7.widget;

import android.content.Context;
import android.graphics.Rect;
import android.support.p036v7.widget.FitWindowsViewGroup;
import android.util.AttributeSet;
import android.widget.FrameLayout;

/* renamed from: android.support.v7.widget.FitWindowsFrameLayout */
/* loaded from: classes.dex */
public class FitWindowsFrameLayout extends FrameLayout implements FitWindowsViewGroup {

    /* renamed from: a */
    private FitWindowsViewGroup.AbstractC0739a f3459a;

    public FitWindowsFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.support.p036v7.widget.FitWindowsViewGroup
    public void setOnFitSystemWindowsListener(FitWindowsViewGroup.AbstractC0739a aVar) {
        this.f3459a = aVar;
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        FitWindowsViewGroup.AbstractC0739a aVar = this.f3459a;
        if (aVar != null) {
            aVar.mo22268a(rect);
        }
        return super.fitSystemWindows(rect);
    }
}
