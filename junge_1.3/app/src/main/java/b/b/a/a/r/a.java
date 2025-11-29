package b.b.a.a.r;

import a.h.j.w.b;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import com.google.android.material.internal.CheckableImageButton;

/* loaded from: classes.dex */
public class a extends a.h.j.a {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ CheckableImageButton f2235d;

    public a(CheckableImageButton checkableImageButton) {
        this.f2235d = checkableImageButton;
    }

    @Override // a.h.j.a
    public void c(View view, AccessibilityEvent accessibilityEvent) {
        this.f892a.onInitializeAccessibilityEvent(view, accessibilityEvent);
        accessibilityEvent.setChecked(this.f2235d.isChecked());
    }

    @Override // a.h.j.a
    public void d(View view, b bVar) {
        this.f892a.onInitializeAccessibilityNodeInfo(view, bVar.f935a);
        bVar.f935a.setCheckable(this.f2235d.f2776e);
        bVar.f935a.setChecked(this.f2235d.isChecked());
    }
}
