package pl.droidsonroids.gif;

import a.b.a.l0;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.widget.ImageButton;
import android.widget.ImageView;
import pl.droidsonroids.gif.k;

/* loaded from: classes.dex */
public class GifImageButton extends ImageButton {

    /* renamed from: a  reason: collision with root package name */
    private boolean f13148a;

    public GifImageButton(Context context) {
        super(context);
    }

    private void a(k.a aVar) {
        this.f13148a = aVar.f13202c;
        int i2 = aVar.f13200a;
        if (i2 > 0) {
            super.setImageResource(i2);
        }
        int i3 = aVar.f13201b;
        if (i3 > 0) {
            super.setBackgroundResource(i3);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof GifViewSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        GifViewSavedState gifViewSavedState = (GifViewSavedState) parcelable;
        super.onRestoreInstanceState(gifViewSavedState.getSuperState());
        gifViewSavedState.a(getDrawable(), 0);
        gifViewSavedState.a(getBackground(), 1);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Drawable drawable = null;
        Drawable drawable2 = this.f13148a ? getDrawable() : null;
        if (this.f13148a) {
            drawable = getBackground();
        }
        return new GifViewSavedState(super.onSaveInstanceState(), drawable2, drawable);
    }

    @Override // android.view.View
    public void setBackgroundResource(int i2) {
        if (!k.a((ImageView) this, false, i2)) {
            super.setBackgroundResource(i2);
        }
    }

    public void setFreezesAnimation(boolean z) {
        this.f13148a = z;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i2) {
        if (!k.a((ImageView) this, true, i2)) {
            super.setImageResource(i2);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        if (!k.a(this, uri)) {
            super.setImageURI(uri);
        }
    }

    public GifImageButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(k.a((ImageView) this, attributeSet, 0, 0));
    }

    public GifImageButton(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a(k.a((ImageView) this, attributeSet, i2, 0));
    }

    @l0(21)
    public GifImageButton(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        a(k.a((ImageView) this, attributeSet, i2, i3));
    }
}
