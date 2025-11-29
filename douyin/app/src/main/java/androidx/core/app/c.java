package androidx.core.app;

import android.app.Activity;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.i.f;

/* compiled from: ActivityOptionsCompat.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static final String f742a = "android.activity.usage_time";

    /* renamed from: b  reason: collision with root package name */
    public static final String f743b = "android.usage_time_packages";

    protected c() {
    }

    @NonNull
    public static c a(@NonNull Context context, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 16) {
            return new a(ActivityOptions.makeCustomAnimation(context, i, i2));
        }
        return new c();
    }

    @NonNull
    public static c b(@NonNull View view, int i, int i2, int i3, int i4) {
        if (Build.VERSION.SDK_INT >= 16) {
            return new a(ActivityOptions.makeScaleUpAnimation(view, i, i2, i3, i4));
        }
        return new c();
    }

    @NonNull
    public static c c() {
        if (Build.VERSION.SDK_INT >= 23) {
            return new a(ActivityOptions.makeBasic());
        }
        return new c();
    }

    @NonNull
    public static c d() {
        if (Build.VERSION.SDK_INT >= 21) {
            return new a(ActivityOptions.makeTaskLaunchBehind());
        }
        return new c();
    }

    @Nullable
    public Rect a() {
        return null;
    }

    @NonNull
    public c a(@Nullable Rect rect) {
        return this;
    }

    public void a(@NonNull PendingIntent pendingIntent) {
    }

    public void a(@NonNull c cVar) {
    }

    @Nullable
    public Bundle b() {
        return null;
    }

    /* compiled from: ActivityOptionsCompat.java */
    @RequiresApi(16)
    /* loaded from: classes.dex */
    private static class a extends c {

        /* renamed from: c  reason: collision with root package name */
        private final ActivityOptions f744c;

        a(ActivityOptions activityOptions) {
            this.f744c = activityOptions;
        }

        @Override // androidx.core.app.c
        public void a(@NonNull c cVar) {
            if (cVar instanceof a) {
                this.f744c.update(((a) cVar).f744c);
            }
        }

        @Override // androidx.core.app.c
        public Bundle b() {
            return this.f744c.toBundle();
        }

        @Override // androidx.core.app.c
        public void a(@NonNull PendingIntent pendingIntent) {
            if (Build.VERSION.SDK_INT >= 23) {
                this.f744c.requestUsageTimeReport(pendingIntent);
            }
        }

        @Override // androidx.core.app.c
        @NonNull
        public c a(@Nullable Rect rect) {
            return Build.VERSION.SDK_INT < 24 ? this : new a(this.f744c.setLaunchBounds(rect));
        }

        @Override // androidx.core.app.c
        public Rect a() {
            if (Build.VERSION.SDK_INT < 24) {
                return null;
            }
            return this.f744c.getLaunchBounds();
        }
    }

    @NonNull
    public static c a(@NonNull View view, int i, int i2, int i3, int i4) {
        if (Build.VERSION.SDK_INT >= 23) {
            return new a(ActivityOptions.makeClipRevealAnimation(view, i, i2, i3, i4));
        }
        return new c();
    }

    @NonNull
    public static c a(@NonNull View view, @NonNull Bitmap bitmap, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 16) {
            return new a(ActivityOptions.makeThumbnailScaleUpAnimation(view, bitmap, i, i2));
        }
        return new c();
    }

    @NonNull
    public static c a(@NonNull Activity activity, @NonNull View view, @NonNull String str) {
        if (Build.VERSION.SDK_INT >= 21) {
            return new a(ActivityOptions.makeSceneTransitionAnimation(activity, view, str));
        }
        return new c();
    }

    @NonNull
    public static c a(@NonNull Activity activity, f<View, String>... fVarArr) {
        if (Build.VERSION.SDK_INT < 21) {
            return new c();
        }
        Pair[] pairArr = null;
        if (fVarArr != null) {
            pairArr = new Pair[fVarArr.length];
            for (int i = 0; i < fVarArr.length; i++) {
                pairArr[i] = Pair.create(fVarArr[i].f972a, fVarArr[i].f973b);
            }
        }
        return new a(ActivityOptions.makeSceneTransitionAnimation(activity, pairArr));
    }
}
