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
    private static final String f3431a = "RoundedBitmapDrawableFa";

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RoundedBitmapDrawableFactory.java */
    /* renamed from: androidx.core.graphics.drawable.d$a */
    /* loaded from: classes.dex */
    public static class C0410a extends RoundedBitmapDrawable {
        C0410a(Resources resources, Bitmap bitmap) {
            super(resources, bitmap);
        }

        @Override // androidx.core.graphics.drawable.RoundedBitmapDrawable
        /* renamed from: a */
        public void mo35653a(boolean z) {
            if (this.f3418a != null) {
                BitmapCompat.m35771a(this.f3418a, z);
                invalidateSelf();
            }
        }

        @Override // androidx.core.graphics.drawable.RoundedBitmapDrawable
        /* renamed from: d */
        public boolean mo35652d() {
            return this.f3418a != null && BitmapCompat.m35772a(this.f3418a);
        }

        @Override // androidx.core.graphics.drawable.RoundedBitmapDrawable
        /* renamed from: a */
        void mo35654a(int i, int i2, int i3, Rect rect, Rect rect2) {
            GravityCompat.m34700a(i, i2, i3, rect, rect2, 0);
        }
    }

    @NonNull
    /* renamed from: a */
    public static RoundedBitmapDrawable m35657a(@NonNull Resources resources, @Nullable Bitmap bitmap) {
        if (Build.VERSION.SDK_INT >= 21) {
            return new RoundedBitmapDrawable21(resources, bitmap);
        }
        return new C0410a(resources, bitmap);
    }

    @NonNull
    /* renamed from: a */
    public static RoundedBitmapDrawable m35655a(@NonNull Resources resources, @NonNull String str) {
        RoundedBitmapDrawable a = m35657a(resources, BitmapFactory.decodeFile(str));
        if (a.m35669b() == null) {
            Log.w(f3431a, "RoundedBitmapDrawable cannot decode " + str);
        }
        return a;
    }

    @NonNull
    /* renamed from: a */
    public static RoundedBitmapDrawable m35656a(@NonNull Resources resources, @NonNull InputStream inputStream) {
        RoundedBitmapDrawable a = m35657a(resources, BitmapFactory.decodeStream(inputStream));
        if (a.m35669b() == null) {
            Log.w(f3431a, "RoundedBitmapDrawable cannot decode " + inputStream);
        }
        return a;
    }

    private RoundedBitmapDrawableFactory() {
    }
}
