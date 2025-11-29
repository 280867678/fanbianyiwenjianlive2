package android.support.design.widget;

import android.content.Context;
import android.support.p025v4.view.AccessibilityDelegateCompat;
import android.support.p025v4.view.ViewCompat;
import android.support.p025v4.view.p034a.AccessibilityNodeInfoCompat;
import android.support.p036v7.p037a.C0512a;
import android.support.p036v7.widget.AppCompatImageButton;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Checkable;

/* loaded from: classes.dex */
public class CheckableImageButton extends AppCompatImageButton implements Checkable {

    /* renamed from: a */
    private static final int[] f1133a = {16842912};

    /* renamed from: b */
    private boolean f1134b;

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0512a.C0513a.imageButtonStyle);
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ViewCompat.m23690a(this, new AccessibilityDelegateCompat() { // from class: android.support.design.widget.CheckableImageButton.1
            @Override // android.support.p025v4.view.AccessibilityDelegateCompat
            /* renamed from: a */
            public void mo3356a(View view, AccessibilityEvent accessibilityEvent) {
                super.mo3356a(view, accessibilityEvent);
                accessibilityEvent.setChecked(CheckableImageButton.this.isChecked());
            }

            @Override // android.support.p025v4.view.AccessibilityDelegateCompat
            /* renamed from: a */
            public void mo3357a(View view, AccessibilityNodeInfoCompat cVar) {
                super.mo3357a(view, cVar);
                cVar.m23808a(true);
                cVar.m23803b(CheckableImageButton.this.isChecked());
            }
        });
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (this.f1134b != z) {
            this.f1134b = z;
            refreshDrawableState();
            sendAccessibilityEvent(2048);
        }
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f1134b;
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f1134b);
    }

    @Override // android.widget.ImageView, android.view.View
    public int[] onCreateDrawableState(int i) {
        if (this.f1134b) {
            return mergeDrawableStates(super.onCreateDrawableState(i + f1133a.length), f1133a);
        }
        return super.onCreateDrawableState(i);
    }
}
