package p477jc.glide.util;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import p477jc.glide.ListPreloader;

/* renamed from: jc.glide.util.FixedPreloadSizeProvider */
/* loaded from: classes.dex */
public class FixedPreloadSizeProvider<T> implements ListPreloader.PreloadSizeProvider<T> {
    private final int[] size;

    public FixedPreloadSizeProvider(int i, int i2) {
        this.size = new int[]{i, i2};
    }

    @Override // p477jc.glide.ListPreloader.PreloadSizeProvider
    @AbstractC0209ag
    public int[] getPreloadSize(@AbstractC0208af T t, int i, int i2) {
        return this.size;
    }
}
