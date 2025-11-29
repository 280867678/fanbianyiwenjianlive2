package skin.support.widget;

import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import j.a.b;

/* compiled from: SkinCompatImageHelper.java */
/* loaded from: classes.dex */
public class d extends c {

    /* renamed from: e  reason: collision with root package name */
    private static final String f13298e = "d";

    /* renamed from: b  reason: collision with root package name */
    private final ImageView f13299b;

    /* renamed from: c  reason: collision with root package name */
    private int f13300c = 0;

    /* renamed from: d  reason: collision with root package name */
    private int f13301d = 0;

    public d(ImageView imageView) {
        this.f13299b = imageView;
    }

    public void a(AttributeSet attributeSet, int i2) {
        TypedArray typedArray = null;
        try {
            typedArray = this.f13299b.getContext().obtainStyledAttributes(attributeSet, b.l.SkinCompatImageView, i2, 0);
            this.f13300c = typedArray.getResourceId(b.l.SkinCompatImageView_android_src, 0);
            this.f13301d = typedArray.getResourceId(b.l.SkinCompatImageView_srcCompat, 0);
            a();
        } finally {
            if (typedArray != null) {
                typedArray.recycle();
            }
        }
    }

    public void b(int i2) {
        this.f13300c = i2;
        a();
    }

    @Override // skin.support.widget.c
    public void a() {
        Drawable d2;
        this.f13301d = c.a(this.f13301d);
        if (this.f13301d != 0) {
            Drawable d3 = j.a.e.a.d.d(this.f13299b.getContext(), this.f13301d);
            if (d3 != null) {
                this.f13299b.setImageDrawable(d3);
                return;
            }
            return;
        }
        this.f13300c = c.a(this.f13300c);
        if (this.f13300c != 0 && (d2 = j.a.e.a.d.d(this.f13299b.getContext(), this.f13300c)) != null) {
            this.f13299b.setImageDrawable(d2);
        }
    }
}
