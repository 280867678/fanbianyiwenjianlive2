package com.zzhoujay.richtext.spans;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;
import android.view.View;
import com.zzhoujay.richtext.callback.OnImageClickListener;
import com.zzhoujay.richtext.callback.OnImageLongClickListener;
import java.util.List;

public class ClickableImageSpan extends ImageSpan implements LongClickableSpan {
    private final List<String> imageUrls;
    private final OnImageClickListener onImageClickListener;
    private final OnImageLongClickListener onImageLongClickListener;
    private final int position;

    /* renamed from: x */
    private float f2959x;

    public ClickableImageSpan(Drawable drawable, ClickableImageSpan clickableImageSpan, OnImageClickListener onImageClickListener2, OnImageLongClickListener onImageLongClickListener2) {
        super(drawable, clickableImageSpan.getSource());
        this.imageUrls = clickableImageSpan.imageUrls;
        this.position = clickableImageSpan.position;
        this.onImageClickListener = onImageClickListener2;
        this.onImageLongClickListener = onImageLongClickListener2;
    }

    public ClickableImageSpan(Drawable drawable, List<String> list, int i, OnImageClickListener onImageClickListener2, OnImageLongClickListener onImageLongClickListener2) {
        super(drawable, list.get(i));
        this.imageUrls = list;
        this.position = i;
        this.onImageClickListener = onImageClickListener2;
        this.onImageLongClickListener = onImageLongClickListener2;
    }

    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        super.draw(canvas, charSequence, i, i2, f, i3, i4, i5, paint);
        this.f2959x = f;
    }

    public boolean clicked(int i) {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return false;
        }
        Rect bounds = drawable.getBounds();
        float f = (float) i;
        float f2 = this.f2959x;
        return f <= ((float) bounds.right) + f2 && f >= ((float) bounds.left) + f2;
    }

    @Override // com.zzhoujay.richtext.spans.Clickable
    public void onClick(View view) {
        OnImageClickListener onImageClickListener2 = this.onImageClickListener;
        if (onImageClickListener2 != null) {
            onImageClickListener2.imageClicked(this.imageUrls, this.position);
        }
    }

    @Override // com.zzhoujay.richtext.spans.LongClickable
    public boolean onLongClick(View view) {
        OnImageLongClickListener onImageLongClickListener2 = this.onImageLongClickListener;
        return onImageLongClickListener2 != null && onImageLongClickListener2.imageLongClicked(this.imageUrls, this.position);
    }

    public ClickableImageSpan copy() {
        return new ClickableImageSpan(null, this.imageUrls, this.position, null, null);
    }
}
