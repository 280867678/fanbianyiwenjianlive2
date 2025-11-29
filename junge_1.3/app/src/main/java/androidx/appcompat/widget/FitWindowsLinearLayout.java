package androidx.appcompat.widget;

import a.b.c.o;
import a.b.i.g0;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.LinearLayout;

/* loaded from: classes.dex */
public class FitWindowsLinearLayout extends LinearLayout implements g0 {

    /* renamed from: b  reason: collision with root package name */
    public g0.a f1630b;

    public FitWindowsLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View
    public boolean fitSystemWindows(Rect rect) {
        g0.a aVar = this.f1630b;
        if (aVar != null) {
            rect.top = ((o) aVar).f72a.Y(rect.top);
        }
        return super.fitSystemWindows(rect);
    }

    @Override // a.b.i.g0
    public void setOnFitSystemWindowsListener(g0.a aVar) {
        this.f1630b = aVar;
    }
}
