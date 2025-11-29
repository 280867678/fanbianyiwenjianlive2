package a.b.i;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import com.junge.algorithmAide.R;

/* loaded from: classes.dex */
public class t extends SeekBar {

    /* renamed from: b  reason: collision with root package name */
    public final u f456b;

    public t(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.seekBarStyle);
        u uVar = new u(this);
        this.f456b = uVar;
        uVar.a(attributeSet, R.attr.seekBarStyle);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        u uVar = this.f456b;
        Drawable drawable = uVar.f458e;
        if (drawable != null && drawable.isStateful() && drawable.setState(uVar.f457d.getDrawableState())) {
            uVar.f457d.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f456b.f458e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f456b.d(canvas);
    }
}
