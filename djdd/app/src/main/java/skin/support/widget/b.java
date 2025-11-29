package skin.support.widget;

import android.content.res.TypedArray;
import android.support.v4.widget.e;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import j.a.b;
import j.a.e.a.d;

/* compiled from: SkinCompatCompoundButtonHelper.java */
/* loaded from: classes.dex */
public class b extends c {

    /* renamed from: b  reason: collision with root package name */
    private final CompoundButton f13294b;

    /* renamed from: c  reason: collision with root package name */
    private int f13295c = 0;

    /* renamed from: d  reason: collision with root package name */
    private int f13296d = 0;

    public b(CompoundButton compoundButton) {
        this.f13294b = compoundButton;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Finally extract failed */
    public void a(AttributeSet attributeSet, int i2) {
        TypedArray obtainStyledAttributes = this.f13294b.getContext().obtainStyledAttributes(attributeSet, b.l.CompoundButton, i2, 0);
        try {
            if (obtainStyledAttributes.hasValue(b.l.CompoundButton_android_button)) {
                this.f13295c = obtainStyledAttributes.getResourceId(b.l.CompoundButton_android_button, 0);
            }
            if (obtainStyledAttributes.hasValue(b.l.CompoundButton_buttonTint)) {
                this.f13296d = obtainStyledAttributes.getResourceId(b.l.CompoundButton_buttonTint, 0);
            }
            obtainStyledAttributes.recycle();
            a();
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public void b(int i2) {
        this.f13295c = i2;
        a();
    }

    @Override // skin.support.widget.c
    public void a() {
        this.f13295c = c.a(this.f13295c);
        if (this.f13295c != 0) {
            CompoundButton compoundButton = this.f13294b;
            compoundButton.setButtonDrawable(d.d(compoundButton.getContext(), this.f13295c));
        }
        this.f13296d = c.a(this.f13296d);
        if (this.f13296d != 0) {
            CompoundButton compoundButton2 = this.f13294b;
            e.a(compoundButton2, d.b(compoundButton2.getContext(), this.f13296d));
        }
    }
}
