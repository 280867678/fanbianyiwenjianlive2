package me.imid.swipebacklayout.lib.app;

import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import me.imid.swipebacklayout.lib.C5189R;
import me.imid.swipebacklayout.lib.SwipeBackLayout;

/* loaded from: classes.dex */
public class SwipeBackActivityHelper {

    /* renamed from: a */
    public Activity f41033a;

    /* renamed from: b */
    public SwipeBackLayout f41034b;

    public SwipeBackActivityHelper(Activity activity) {
        this.f41033a = activity;
    }

    @Nullable
    /* renamed from: a */
    public View m3554a(int i) {
        SwipeBackLayout swipeBackLayout = this.f41034b;
        if (swipeBackLayout != null) {
            return swipeBackLayout.findViewById(i);
        }
        return null;
    }

    /* renamed from: b */
    public void m3553b() {
        this.f41033a.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        this.f41033a.getWindow().getDecorView().setBackgroundDrawable(null);
        this.f41034b = (SwipeBackLayout) LayoutInflater.from(this.f41033a).inflate(C5189R.C5195layout.swipeback_layout, (ViewGroup) null);
    }

    /* renamed from: c */
    public void m3552c() {
        this.f41034b.m3629a(this.f41033a);
    }

    /* renamed from: a */
    public SwipeBackLayout m3555a() {
        return this.f41034b;
    }
}
