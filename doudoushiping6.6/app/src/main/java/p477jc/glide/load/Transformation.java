package p477jc.glide.load;

import android.content.Context;
import android.support.annotation.AbstractC0208af;
import p477jc.glide.load.engine.Resource;

/* renamed from: jc.glide.load.Transformation */
/* loaded from: classes.dex */
public interface Transformation<T> extends Key {
    @AbstractC0208af
    Resource<T> transform(@AbstractC0208af Context context, @AbstractC0208af Resource<T> resource, int i, int i2);
}
