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
import androidx.core.p032h.Pair;

/* renamed from: androidx.core.app.c */
/* loaded from: classes.dex */
public class ActivityOptionsCompat {

    /* renamed from: a */
    public static final String f4460a = "android.activity.usage_time";

    /* renamed from: b */
    public static final String f4461b = "android.usage_time_packages";

    @NonNull
    /* renamed from: a */
    public ActivityOptionsCompat mo39968a(@Nullable Rect rect) {
        return this;
    }

    /* renamed from: a */
    public void mo39969a(@NonNull PendingIntent pendingIntent) {
    }

    /* renamed from: a */
    public void mo39967a(@NonNull ActivityOptionsCompat cVar) {
    }

    @Nullable
    /* renamed from: c */
    public Rect mo39966c() {
        return null;
    }

    @Nullable
    /* renamed from: d */
    public Bundle mo39965d() {
        return null;
    }

    @NonNull
    /* renamed from: a */
    public static ActivityOptionsCompat m39974a(@NonNull Context context, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 16) {
            return new C0485a(ActivityOptions.makeCustomAnimation(context, i, i2));
        }
        return new ActivityOptionsCompat();
    }

    @NonNull
    /* renamed from: a */
    public static ActivityOptionsCompat m39973a(@NonNull View view, int i, int i2, int i3, int i4) {
        if (Build.VERSION.SDK_INT >= 16) {
            return new C0485a(ActivityOptions.makeScaleUpAnimation(view, i, i2, i3, i4));
        }
        return new ActivityOptionsCompat();
    }

    @NonNull
    /* renamed from: b */
    public static ActivityOptionsCompat m39970b(@NonNull View view, int i, int i2, int i3, int i4) {
        if (Build.VERSION.SDK_INT >= 23) {
            return new C0485a(ActivityOptions.makeClipRevealAnimation(view, i, i2, i3, i4));
        }
        return new ActivityOptionsCompat();
    }

    @NonNull
    /* renamed from: a */
    public static ActivityOptionsCompat m39972a(@NonNull View view, @NonNull Bitmap bitmap, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 16) {
            return new C0485a(ActivityOptions.makeThumbnailScaleUpAnimation(view, bitmap, i, i2));
        }
        return new ActivityOptionsCompat();
    }

    @NonNull
    /* renamed from: a */
    public static ActivityOptionsCompat m39976a(@NonNull Activity activity, @NonNull View view, @NonNull String str) {
        if (Build.VERSION.SDK_INT >= 21) {
            return new C0485a(ActivityOptions.makeSceneTransitionAnimation(activity, view, str));
        }
        return new ActivityOptionsCompat();
    }

    @NonNull
    /* renamed from: a */
    public static ActivityOptionsCompat m39975a(@NonNull Activity activity, Pair<View, String>... fVarArr) {
        if (Build.VERSION.SDK_INT < 21) {
            return new ActivityOptionsCompat();
        }
        android.util.Pair[] pairArr = null;
        if (fVarArr != null) {
            pairArr = new android.util.Pair[fVarArr.length];
            for (int i = 0; i < fVarArr.length; i++) {
                pairArr[i] = android.util.Pair.create(fVarArr[i].f4871a, fVarArr[i].f4872b);
            }
        }
        return new C0485a(ActivityOptions.makeSceneTransitionAnimation(activity, pairArr));
    }

    @NonNull
    /* renamed from: a */
    public static ActivityOptionsCompat m39977a() {
        if (Build.VERSION.SDK_INT >= 21) {
            return new C0485a(ActivityOptions.makeTaskLaunchBehind());
        }
        return new ActivityOptionsCompat();
    }

    @NonNull
    /* renamed from: b */
    public static ActivityOptionsCompat m39971b() {
        if (Build.VERSION.SDK_INT >= 23) {
            return new C0485a(ActivityOptions.makeBasic());
        }
        return new ActivityOptionsCompat();
    }

    /* compiled from: ActivityOptionsCompat.java */
    @RequiresApi(16)
    /* renamed from: androidx.core.app.c$a */
    /* loaded from: classes.dex */
    private static class C0485a extends ActivityOptionsCompat {

        /* renamed from: c */
        private final ActivityOptions f4462c;

        C0485a(ActivityOptions activityOptions) {
            this.f4462c = activityOptions;
        }

        @Override // androidx.core.app.ActivityOptionsCompat
        /* renamed from: d */
        public Bundle mo39965d() {
            return this.f4462c.toBundle();
        }

        @Override // androidx.core.app.ActivityOptionsCompat
        /* renamed from: a */
        public void mo39967a(@NonNull ActivityOptionsCompat cVar) {
            if (cVar instanceof C0485a) {
                this.f4462c.update(((C0485a) cVar).f4462c);
            }
        }

        @Override // androidx.core.app.ActivityOptionsCompat
        /* renamed from: a */
        public void mo39969a(@NonNull PendingIntent pendingIntent) {
            if (Build.VERSION.SDK_INT >= 23) {
                this.f4462c.requestUsageTimeReport(pendingIntent);
            }
        }

        @Override // androidx.core.app.ActivityOptionsCompat
        @NonNull
        /* renamed from: a */
        public ActivityOptionsCompat mo39968a(@Nullable Rect rect) {
            return Build.VERSION.SDK_INT < 24 ? this : new C0485a(this.f4462c.setLaunchBounds(rect));
        }

        @Override // androidx.core.app.ActivityOptionsCompat
        /* renamed from: c */
        public Rect mo39966c() {
            if (Build.VERSION.SDK_INT < 24) {
                return null;
            }
            return this.f4462c.getLaunchBounds();
        }
    }

    protected ActivityOptionsCompat() {
    }
}
