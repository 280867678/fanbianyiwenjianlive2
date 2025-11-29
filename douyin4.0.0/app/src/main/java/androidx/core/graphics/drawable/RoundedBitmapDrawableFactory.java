package androidx.core.graphics.drawable;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.BitmapCompat;
import androidx.core.view.GravityCompat;
import java.io.InputStream;

/* renamed from: androidx.core.graphics.drawable.d */
/* loaded from: classes.dex */
public final class RoundedBitmapDrawableFactory {

    /* renamed from: a */
    private static final String f4792a = "RoundedBitmapDrawableFa";

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RoundedBitmapDrawableFactory.java */
    /* renamed from: androidx.core.graphics.drawable.d$a */
    /* loaded from: classes.dex */
    public static class C0528a extends RoundedBitmapDrawable {
        C0528a(Resources resources, Bitmap bitmap) {
            super(resources, bitmap);
        }

        @Override // androidx.core.graphics.drawable.RoundedBitmapDrawable
        /* renamed from: a */
        public void mo39452a(boolean z) {
            if (this.f4779a != null) {
                BitmapCompat.m39560a(this.f4779a, z);
                invalidateSelf();
            }
        }

        @Override // androidx.core.graphics.drawable.RoundedBitmapDrawable
        /* renamed from: d */
        public boolean mo39451d() {
            return this.f4779a != null && BitmapCompat.m39561a(this.f4779a);
        }

        @Override // androidx.core.graphics.drawable.RoundedBitmapDrawable
        /* renamed from: a */
        void mo39453a(int i, int i2, int i3, Rect rect, Rect rect2) {
            GravityCompat.m38404a(i, i2, i3, rect, rect2, 0);
        }
    }

    @NonNull
    /* renamed from: a */
    public static RoundedBitmapDrawable m39456a(@NonNull Resources resources, @Nullable Bitmap bitmap) {
        if (Build.VERSION.SDK_INT >= 21) {
            return new RoundedBitmapDrawable21(resources, bitmap);
        }
        return new C0528a(resources, bitmap);
    }

    @NonNull
    /* renamed from: a */
    public static RoundedBitmapDrawable m39454a(@NonNull Resources resources, @NonNull String str) {
        RoundedBitmapDrawable a = m39456a(resources, BitmapFactory.decodeFile(str));
        if (a.m39468b() == null) {
            Log.w(f4792a, "RoundedBitmapDrawable cannot decode " + str);
        }
        return a;
    }

    @NonNull
    /* renamed from: a */
    public static RoundedBitmapDrawable m39455a(@NonNull Resources resources, @NonNull InputStream inputStream) {
        RoundedBitmapDrawable a = m39456a(resources, BitmapFactory.decodeStream(inputStream));
        if (a.m39468b() == null) {
            Log.w(f4792a, "RoundedBitmapDrawable cannot decode " + inputStream);
        }
        return a;
    }

    private RoundedBitmapDrawableFactory() {
    }
}
