package p477jc.glide.util;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.view.View;
import java.util.Arrays;
import p477jc.glide.ListPreloader;
import p477jc.glide.request.target.SizeReadyCallback;
import p477jc.glide.request.target.ViewTarget;
import p477jc.glide.request.transition.Transition;

/* renamed from: jc.glide.util.ViewPreloadSizeProvider */
/* loaded from: classes.dex */
public class ViewPreloadSizeProvider<T> implements ListPreloader.PreloadSizeProvider<T>, SizeReadyCallback {
    private int[] size;
    private SizeViewTarget viewTarget;

    public ViewPreloadSizeProvider() {
    }

    public ViewPreloadSizeProvider(@AbstractC0208af View view) {
        this.viewTarget = new SizeViewTarget(view, this);
    }

    @Override // p477jc.glide.ListPreloader.PreloadSizeProvider
    @AbstractC0209ag
    public int[] getPreloadSize(@AbstractC0208af T t, int i, int i2) {
        int[] iArr = this.size;
        if (iArr == null) {
            return null;
        }
        return Arrays.copyOf(iArr, iArr.length);
    }

    @Override // p477jc.glide.request.target.SizeReadyCallback
    public void onSizeReady(int i, int i2) {
        this.size = new int[]{i, i2};
        this.viewTarget = null;
    }

    public void setView(@AbstractC0208af View view) {
        if (this.size == null && this.viewTarget == null) {
            this.viewTarget = new SizeViewTarget(view, this);
        }
    }

    /* renamed from: jc.glide.util.ViewPreloadSizeProvider$SizeViewTarget */
    /* loaded from: classes.dex */
    private static final class SizeViewTarget extends ViewTarget<View, Object> {
        @Override // p477jc.glide.request.target.Target
        public void onResourceReady(@AbstractC0208af Object obj, @AbstractC0209ag Transition<? super Object> transition) {
        }

        SizeViewTarget(@AbstractC0208af View view, @AbstractC0208af SizeReadyCallback sizeReadyCallback) {
            super(view);
            getSize(sizeReadyCallback);
        }
    }
}
