package androidx.core.app;

import android.app.Activity;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.p029h.Pair;

/* renamed from: androidx.core.app.c */
/* loaded from: classes.dex */
public class ActivityOptionsCompat {

    /* renamed from: a */
    public static final String f3103a = "android.activity.usage_time";

    /* renamed from: b */
    public static final String f3104b = "android.usage_time_packages";

    @NonNull
    /* renamed from: a */
    public ActivityOptionsCompat mo36167a(@Nullable Rect rect) {
        return this;
    }

    /* renamed from: a */
    public void mo36168a(@NonNull PendingIntent pendingIntent) {
    }

    /* renamed from: a */
    public void mo36166a(@NonNull ActivityOptionsCompat cVar) {
    }

    @Nullable
    /* renamed from: c */
    public Rect mo36165c() {
        return null;
    }

    @Nullable
    /* renamed from: d */
    public Bundle mo36164d() {
        return null;
    }

    @NonNull
    /* renamed from: a */
    public static ActivityOptionsCompat m36173a(@NonNull Context context, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 16) {
            return new C0369a(ActivityOptions.makeCustomAnimation(context, i, i2));
        }
        return new ActivityOptionsCompat();
    }

    @NonNull
    /* renamed from: a */
    public static ActivityOptionsCompat m36172a(@NonNull View view, int i, int i2, int i3, int i4) {
        if (Build.VERSION.SDK_INT >= 16) {
            return new C0369a(ActivityOptions.makeScaleUpAnimation(view, i, i2, i3, i4));
        }
        return new ActivityOptionsCompat();
    }

    @NonNull
    /* renamed from: b */
    public static ActivityOptionsCompat m36169b(@NonNull View view, int i, int i2, int i3, int i4) {
        if (Build.VERSION.SDK_INT >= 23) {
            return new C0369a(ActivityOptions.makeClipRevealAnimation(view, i, i2, i3, i4));
        }
        return new ActivityOptionsCompat();
    }

    @NonNull
    /* renamed from: a */
    public static ActivityOptionsCompat m36171a(@NonNull View view, @NonNull Bitmap bitmap, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 16) {
            return new C0369a(ActivityOptions.makeThumbnailScaleUpAnimation(view, bitmap, i, i2));
        }
        return new ActivityOptionsCompat();
    }

    @NonNull
    /* renamed from: a */
    public static ActivityOptionsCompat m36175a(@NonNull Activity activity, @NonNull View view, @NonNull String str) {
        if (Build.VERSION.SDK_INT >= 21) {
            return new C0369a(ActivityOptions.makeSceneTransitionAnimation(activity, view, str));
        }
        return new ActivityOptionsCompat();
    }

    @NonNull
    /* renamed from: a */
    public static ActivityOptionsCompat m36174a(@NonNull Activity activity, Pair<View, String>... fVarArr) {
        if (Build.VERSION.SDK_INT < 21) {
            return new ActivityOptionsCompat();
        }
        android.util.Pair[] pairArr = null;
        if (fVarArr != null) {
            pairArr = new android.util.Pair[fVarArr.length];
            for (int i = 0; i < fVarArr.length; i++) {
                pairArr[i] = android.util.Pair.create(fVarArr[i].f3497a, fVarArr[i].f3498b);
            }
        }
        return new C0369a(ActivityOptions.makeSceneTransitionAnimation(activity, pairArr));
    }

    @NonNull
    /* renamed from: a */
    public static ActivityOptionsCompat m36176a() {
        if (Build.VERSION.SDK_INT >= 21) {
            return new C0369a(ActivityOptions.makeTaskLaunchBehind());
        }
        return new ActivityOptionsCompat();
    }

    @NonNull
    /* renamed from: b */
    public static ActivityOptionsCompat m36170b() {
        if (Build.VERSION.SDK_INT >= 23) {
            return new C0369a(ActivityOptions.makeBasic());
        }
        return new ActivityOptionsCompat();
    }

    /* compiled from: ActivityOptionsCompat.java */
    @RequiresApi(16)
    /* renamed from: androidx.core.app.c$a */
    /* loaded from: classes.dex */
    private static class C0369a extends ActivityOptionsCompat {

        /* renamed from: c */
        private final ActivityOptions f3105c;

        C0369a(ActivityOptions activityOptions) {
            this.f3105c = activityOptions;
        }

        @Override // androidx.core.app.ActivityOptionsCompat
        /* renamed from: d */
        public Bundle mo36164d() {
            return this.f3105c.toBundle();
        }

        @Override // androidx.core.app.ActivityOptionsCompat
        /* renamed from: a */
        public void mo36166a(ActivityOptionsCompat cVar) {
            if (cVar instanceof C0369a) {
                this.f3105c.update(((C0369a) cVar).f3105c);
            }
        }

        @Override // androidx.core.app.ActivityOptionsCompat
        /* renamed from: a */
        public void mo36168a(PendingIntent pendingIntent) {
            if (Build.VERSION.SDK_INT >= 23) {
                this.f3105c.requestUsageTimeReport(pendingIntent);
            }
        }

        @Override // androidx.core.app.ActivityOptionsCompat
        /* renamed from: a */
        public ActivityOptionsCompat mo36167a(@Nullable Rect rect) {
            return Build.VERSION.SDK_INT < 24 ? this : new C0369a(this.f3105c.setLaunchBounds(rect));
        }

        @Override // androidx.core.app.ActivityOptionsCompat
        /* renamed from: c */
        public Rect mo36165c() {
            if (Build.VERSION.SDK_INT < 24) {
                return null;
            }
            return this.f3105c.getLaunchBounds();
        }
    }

    protected ActivityOptionsCompat() {
    }
}
