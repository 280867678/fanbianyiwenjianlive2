package tencent.p373l8;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Color;
import android.view.ViewTreeObserver;
import tencent.p342k8.NavigationMenuPresenter;

/* renamed from: tencent.l8.d */
/* loaded from: classes.dex */
public class NavigationView implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ com.google.android.material.navigation.NavigationView this$0;

    public NavigationView(com.google.android.material.navigation.NavigationView navigationView) {
        this.this$0 = navigationView;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        Activity activity;
        com.google.android.material.navigation.NavigationView navigationView = this.this$0;
        navigationView.getLocationOnScreen(navigationView.f2336j);
        com.google.android.material.navigation.NavigationView navigationView2 = this.this$0;
        boolean z = true;
        boolean z2 = navigationView2.f2336j[1] == 0;
        NavigationMenuPresenter dVar = navigationView2.f2333g;
        if (dVar.f12695p != z2) {
            dVar.f12695p = z2;
            dVar.m7411n();
        }
        this.this$0.setDrawTopInsetForeground(z2);
        Context context = this.this$0.getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                activity = null;
                break;
            } else if (context instanceof Activity) {
                activity = (Activity) context;
                break;
            } else {
                context = ((ContextWrapper) context).getBaseContext();
            }
        }
        if (activity != null) {
            boolean z3 = activity.findViewById(16908290).getHeight() == this.this$0.getHeight();
            boolean z4 = Color.alpha(activity.getWindow().getNavigationBarColor()) != 0;
            com.google.android.material.navigation.NavigationView navigationView3 = this.this$0;
            if (!z3 || !z4) {
                z = false;
            }
            navigationView3.setDrawBottomInsetForeground(z);
        }
    }
}
