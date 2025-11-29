package skin.support.widget;

import android.content.Context;
import android.support.v7.widget.AppCompatSeekBar;
import android.util.AttributeSet;
import j.a.b;

/* loaded from: classes.dex */
public class SkinCompatSeekBar extends AppCompatSeekBar implements g {

    /* renamed from: b  reason: collision with root package name */
    private f f13287b;

    public SkinCompatSeekBar(Context context) {
        this(context, null);
    }

    @Override // skin.support.widget.g
    public void a() {
        f fVar = this.f13287b;
        if (fVar != null) {
            fVar.a();
        }
    }

    public SkinCompatSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.C0344b.seekBarStyle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SkinCompatSeekBar(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f13287b = new f(this);
        this.f13287b.a(attributeSet, i2);
    }
}
