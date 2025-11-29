package androidx.appcompat.app;

import android.app.ActionBar;
import android.app.Activity;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.lang.reflect.Method;

/* renamed from: androidx.appcompat.app.b */
/* loaded from: classes.dex */
class ActionBarDrawerToggleHoneycomb {

    /* renamed from: a */
    private static final String f335a = "ActionBarDrawerToggleHC";

    /* renamed from: b */
    private static final int[] f336b = {16843531};

    /* renamed from: a */
    public static C0108a m38717a(Activity activity, Drawable drawable, int i) {
        C0108a aVar = new C0108a(activity);
        if (aVar.f337a != null) {
            try {
                ActionBar actionBar = activity.getActionBar();
                aVar.f337a.invoke(actionBar, drawable);
                aVar.f338b.invoke(actionBar, Integer.valueOf(i));
            } catch (Exception e) {
                Log.w(f335a, "Couldn't set home-as-up indicator via JB-MR2 API", e);
            }
        } else if (aVar.f339c != null) {
            aVar.f339c.setImageDrawable(drawable);
        } else {
            Log.w(f335a, "Couldn't set home-as-up indicator");
        }
        return aVar;
    }

    /* renamed from: a */
    public static C0108a m38716a(C0108a aVar, Activity activity, int i) {
        if (aVar == null) {
            aVar = new C0108a(activity);
        }
        if (aVar.f337a != null) {
            try {
                ActionBar actionBar = activity.getActionBar();
                aVar.f338b.invoke(actionBar, Integer.valueOf(i));
                if (Build.VERSION.SDK_INT <= 19) {
                    actionBar.setSubtitle(actionBar.getSubtitle());
                }
            } catch (Exception e) {
                Log.w(f335a, "Couldn't set content description via JB-MR2 API", e);
            }
        }
        return aVar;
    }

    /* renamed from: a */
    public static Drawable m38718a(Activity activity) {
        TypedArray obtainStyledAttributes = activity.obtainStyledAttributes(f336b);
        Drawable drawable = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
        return drawable;
    }

    /* compiled from: ActionBarDrawerToggleHoneycomb.java */
    /* renamed from: androidx.appcompat.app.b$a */
    /* loaded from: classes.dex */
    static class C0108a {

        /* renamed from: a */
        public Method f337a;

        /* renamed from: b */
        public Method f338b;

        /* renamed from: c */
        public ImageView f339c;

        C0108a(Activity activity) {
            try {
                this.f337a = ActionBar.class.getDeclaredMethod("setHomeAsUpIndicator", Drawable.class);
                this.f338b = ActionBar.class.getDeclaredMethod("setHomeActionContentDescription", Integer.TYPE);
            } catch (NoSuchMethodException unused) {
                View findViewById = activity.findViewById(16908332);
                if (findViewById != null) {
                    ViewGroup viewGroup = (ViewGroup) findViewById.getParent();
                    if (viewGroup.getChildCount() == 2) {
                        View childAt = viewGroup.getChildAt(0);
                        View childAt2 = childAt.getId() != 16908332 ? childAt : viewGroup.getChildAt(1);
                        if (childAt2 instanceof ImageView) {
                            this.f339c = (ImageView) childAt2;
                        }
                    }
                }
            }
        }
    }

    private ActionBarDrawerToggleHoneycomb() {
    }
}
