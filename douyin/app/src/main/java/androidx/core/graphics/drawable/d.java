package androidx.core.graphics.drawable;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.h;
import java.io.InputStream;

/* compiled from: RoundedBitmapDrawableFactory.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private static final String f897a = "RoundedBitmapDrawableFa";

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RoundedBitmapDrawableFactory.java */
    /* loaded from: classes.dex */
    public static class a extends c {
        a(Resources resources, Bitmap bitmap) {
            super(resources, bitmap);
        }

        @Override // androidx.core.graphics.drawable.c
        void a(int i, int i2, int i3, Rect rect, Rect rect2) {
            h.a(i, i2, i3, rect, rect2, 0);
        }

        @Override // androidx.core.graphics.drawable.c
        public void c(boolean z) {
            Bitmap bitmap = this.f893a;
            if (bitmap != null) {
                androidx.core.graphics.a.a(bitmap, z);
                invalidateSelf();
            }
        }

        @Override // androidx.core.graphics.drawable.c
        public boolean f() {
            Bitmap bitmap = this.f893a;
            return bitmap != null && androidx.core.graphics.a.b(bitmap);
        }
    }

    private d() {
    }

    @NonNull
    public static c a(@NonNull Resources resources, @Nullable Bitmap bitmap) {
        if (Build.VERSION.SDK_INT >= 21) {
            return new b(resources, bitmap);
        }
        return new a(resources, bitmap);
    }

    @NonNull
    public static c a(@NonNull Resources resources, @NonNull String str) {
        c a2 = a(resources, BitmapFactory.decodeFile(str));
        if (a2.a() == null) {
            Log.w(f897a, "RoundedBitmapDrawable cannot decode " + str);
        }
        return a2;
    }

    @NonNull
    public static c a(@NonNull Resources resources, @NonNull InputStream inputStream) {
        c a2 = a(resources, BitmapFactory.decodeStream(inputStream));
        if (a2.a() == null) {
            Log.w(f897a, "RoundedBitmapDrawable cannot decode " + inputStream);
        }
        return a2;
    }
}
