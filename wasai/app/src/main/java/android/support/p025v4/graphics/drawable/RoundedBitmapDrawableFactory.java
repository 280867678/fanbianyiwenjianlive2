package android.support.p025v4.graphics.drawable;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.support.p025v4.view.GravityCompat;

/* renamed from: android.support.v4.graphics.drawable.d */
/* loaded from: classes.dex */
public final class RoundedBitmapDrawableFactory {

    /* compiled from: RoundedBitmapDrawableFactory.java */
    /* renamed from: android.support.v4.graphics.drawable.d$a */
    /* loaded from: classes.dex */
    private static class C0363a extends RoundedBitmapDrawable {
        C0363a(Resources resources, Bitmap bitmap) {
            super(resources, bitmap);
        }

        @Override // android.support.p025v4.graphics.drawable.RoundedBitmapDrawable
        /* renamed from: a */
        void mo24178a(int i, int i2, int i3, Rect rect, Rect rect2) {
            GravityCompat.m23752a(i, i2, i3, rect, rect2, 0);
        }
    }

    /* renamed from: a */
    public static RoundedBitmapDrawable m24179a(Resources resources, Bitmap bitmap) {
        if (Build.VERSION.SDK_INT >= 21) {
            return new RoundedBitmapDrawable21(resources, bitmap);
        }
        return new C0363a(resources, bitmap);
    }
}
