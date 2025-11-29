package me.imid.swipebacklayout.lib.app;

import android.os.Bundle;
import android.preference.PreferenceActivity;
import android.view.View;
import androidx.annotation.Nullable;
import me.imid.swipebacklayout.lib.SwipeBackLayout;

/* loaded from: classes.dex */
public class SwipeBackPreferenceActivity extends PreferenceActivity implements SwipeBackActivityBase {

    /* renamed from: a */
    public SwipeBackActivityHelper f41036a;

    @Override // android.app.Activity
    @Nullable
    public View findViewById(int i) {
        SwipeBackActivityHelper swipeBackActivityHelper;
        View findViewById = super.findViewById(i);
        return (findViewById != null || (swipeBackActivityHelper = this.f41036a) == null) ? findViewById : swipeBackActivityHelper.m3554a(i);
    }

    public SwipeBackLayout getSwipeBackLayout() {
        return this.f41036a.m3555a();
    }

    @Override // android.preference.PreferenceActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f41036a = new SwipeBackActivityHelper(this);
        this.f41036a.m3553b();
    }

    @Override // android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        this.f41036a.m3552c();
    }

    public void scrollToFinishActivity() {
        getSwipeBackLayout().m3631a();
    }

    public void setSwipeBackEnable(boolean z) {
        getSwipeBackLayout().setEnableGesture(z);
    }
}
