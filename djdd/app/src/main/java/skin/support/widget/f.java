package skin.support.widget;

import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.SeekBar;
import j.a.b;
import j.a.e.a.d;

/* compiled from: SkinCompatSeekBarHelper.java */
/* loaded from: classes.dex */
public class f extends e {

    /* renamed from: g  reason: collision with root package name */
    private final SeekBar f13307g;

    /* renamed from: h  reason: collision with root package name */
    private int f13308h = 0;

    public f(SeekBar seekBar) {
        super(seekBar);
        this.f13307g = seekBar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // skin.support.widget.e
    public void a(AttributeSet attributeSet, int i2) {
        super.a(attributeSet, i2);
        TypedArray obtainStyledAttributes = this.f13307g.getContext().obtainStyledAttributes(attributeSet, b.l.AppCompatSeekBar, i2, 0);
        this.f13308h = obtainStyledAttributes.getResourceId(b.l.AppCompatSeekBar_android_thumb, 0);
        obtainStyledAttributes.recycle();
        a();
    }

    @Override // skin.support.widget.e, skin.support.widget.c
    public void a() {
        super.a();
        this.f13308h = c.a(this.f13308h);
        if (this.f13308h != 0) {
            SeekBar seekBar = this.f13307g;
            seekBar.setThumb(d.d(seekBar.getContext(), this.f13308h));
        }
    }
}
