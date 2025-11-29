package androidx.core.graphics.drawable;

import android.graphics.Rect;
import androidx.core.view.GravityCompat;

/* loaded from: classes.dex */
public final class RoundedBitmapDrawableFactory {

    /* loaded from: classes.dex */
    private static class DefaultRoundedBitmapDrawable extends RoundedBitmapDrawable {
        @Override // androidx.core.graphics.drawable.RoundedBitmapDrawable
        /* renamed from: a */
        public void mo39925a(int i, int i2, int i3, Rect rect, Rect rect2) {
            GravityCompat.m39733a(i, i2, i3, rect, rect2, 0);
        }
    }
}
