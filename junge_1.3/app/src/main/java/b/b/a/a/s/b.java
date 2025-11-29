package b.b.a.a.s;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Color;
import android.os.Build;
import android.view.ViewTreeObserver;
import b.b.a.a.r.h;
import com.google.android.material.navigation.NavigationView;

/* loaded from: classes.dex */
public class b implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ NavigationView f2303b;

    public b(NavigationView navigationView) {
        this.f2303b = navigationView;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        Activity activity;
        NavigationView navigationView = this.f2303b;
        navigationView.getLocationOnScreen(navigationView.k);
        NavigationView navigationView2 = this.f2303b;
        boolean z = true;
        boolean z2 = navigationView2.k[1] == 0;
        h hVar = navigationView2.h;
        if (hVar.q != z2) {
            hVar.q = z2;
            hVar.o();
        }
        this.f2303b.setDrawTopInsetForeground(z2);
        Context context = this.f2303b.getContext();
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
        if (activity != null && Build.VERSION.SDK_INT >= 21) {
            boolean z3 = activity.findViewById(16908290).getHeight() == this.f2303b.getHeight();
            boolean z4 = Color.alpha(activity.getWindow().getNavigationBarColor()) != 0;
            NavigationView navigationView3 = this.f2303b;
            if (!z3 || !z4) {
                z = false;
            }
            navigationView3.setDrawBottomInsetForeground(z);
        }
    }
}
