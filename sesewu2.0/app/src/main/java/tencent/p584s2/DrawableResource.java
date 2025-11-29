package tencent.p584s2;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import java.util.Objects;
import tencent.p305j2.Initializable;
import tencent.p305j2.Resource;
import tencent.p646u2.GifDrawable;

/* renamed from: tencent.s2.b */
/* loaded from: classes.dex */
public abstract class DrawableResource<T extends Drawable> implements Resource<T>, Initializable {

    /* renamed from: a */
    public final T f20106a;

    public DrawableResource(T t) {
        Objects.requireNonNull(t, "Argument must not be null");
        this.f20106a = t;
    }

    @Override // tencent.p305j2.Initializable
    /* renamed from: a */
    public void mo3145a() {
        T t = this.f20106a;
        if (t instanceof BitmapDrawable) {
            ((BitmapDrawable) t).getBitmap().prepareToDraw();
        } else if (t instanceof GifDrawable) {
            ((GifDrawable) t).m3151b().prepareToDraw();
        }
    }

    @Override // tencent.p305j2.Resource
    public Object get() {
        Drawable.ConstantState constantState = this.f20106a.getConstantState();
        if (constantState == null) {
            return this.f20106a;
        }
        return constantState.newDrawable();
    }
}
