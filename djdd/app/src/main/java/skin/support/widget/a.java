package skin.support.widget;

import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.support.v4.view.b0;
import android.util.AttributeSet;
import android.view.View;
import j.a.b;
import j.a.e.a.d;

/* compiled from: SkinCompatBackgroundHelper.java */
/* loaded from: classes.dex */
public class a extends c {

    /* renamed from: b  reason: collision with root package name */
    private final View f13292b;

    /* renamed from: c  reason: collision with root package name */
    private int f13293c = 0;

    public a(View view) {
        this.f13292b = view;
    }

    /* JADX WARN: Finally extract failed */
    public void a(AttributeSet attributeSet, int i2) {
        TypedArray obtainStyledAttributes = this.f13292b.getContext().obtainStyledAttributes(attributeSet, b.l.SkinBackgroundHelper, i2, 0);
        try {
            if (obtainStyledAttributes.hasValue(b.l.SkinBackgroundHelper_android_background)) {
                this.f13293c = obtainStyledAttributes.getResourceId(b.l.SkinBackgroundHelper_android_background, 0);
            }
            obtainStyledAttributes.recycle();
            a();
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public void b(int i2) {
        this.f13293c = i2;
        a();
    }

    @Override // skin.support.widget.c
    public void a() {
        Drawable d2;
        this.f13293c = c.a(this.f13293c);
        if (this.f13293c != 0 && (d2 = d.d(this.f13292b.getContext(), this.f13293c)) != null) {
            int paddingLeft = this.f13292b.getPaddingLeft();
            int paddingTop = this.f13292b.getPaddingTop();
            int paddingRight = this.f13292b.getPaddingRight();
            int paddingBottom = this.f13292b.getPaddingBottom();
            b0.a(this.f13292b, d2);
            this.f13292b.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
        }
    }
}
