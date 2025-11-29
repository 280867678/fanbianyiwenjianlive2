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
    private static final String f332a = "ActionBarDrawerToggleHC";

    /* renamed from: b */
    private static final int[] f333b = {16843531};

    /* renamed from: a */
    public static C0111a m43642a(Activity activity, Drawable drawable, int i) {
        C0111a aVar = new C0111a(activity);
        if (aVar.f334a != null) {
            try {
                ActionBar actionBar = activity.getActionBar();
                aVar.f334a.invoke(actionBar, drawable);
                aVar.f335b.invoke(actionBar, Integer.valueOf(i));
            } catch (Exception e) {
                Log.w(f332a, "Couldn't set home-as-up indicator via JB-MR2 API", e);
            }
        } else if (aVar.f336c != null) {
            aVar.f336c.setImageDrawable(drawable);
        } else {
            Log.w(f332a, "Couldn't set home-as-up indicator");
        }
        return aVar;
    }

    /* renamed from: a */
    public static C0111a m43641a(C0111a aVar, Activity activity, int i) {
        if (aVar == null) {
            aVar = new C0111a(activity);
        }
        if (aVar.f334a != null) {
            try {
                ActionBar actionBar = activity.getActionBar();
                aVar.f335b.invoke(actionBar, Integer.valueOf(i));
                if (Build.VERSION.SDK_INT <= 19) {
                    actionBar.setSubtitle(actionBar.getSubtitle());
                }
            } catch (Exception e) {
                Log.w(f332a, "Couldn't set content description via JB-MR2 API", e);
            }
        }
        return aVar;
    }

    /* renamed from: a */
    public static Drawable m43643a(Activity activity) {
        TypedArray obtainStyledAttributes = activity.obtainStyledAttributes(f333b);
        Drawable drawable = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
        return drawable;
    }

    /* compiled from: ActionBarDrawerToggleHoneycomb.java */
    /* renamed from: androidx.appcompat.app.b$a */
    /* loaded from: classes.dex */
    static class C0111a {

        /* renamed from: a */
        public Method f334a;

        /* renamed from: b */
        public Method f335b;

        /* renamed from: c */
        public ImageView f336c;

        C0111a(Activity activity) {
            try {
                this.f334a = ActionBar.class.getDeclaredMethod("setHomeAsUpIndicator", Drawable.class);
                this.f335b = ActionBar.class.getDeclaredMethod("setHomeActionContentDescription", Integer.TYPE);
            } catch (NoSuchMethodException unused) {
                View findViewById = activity.findViewById(16908332);
                if (findViewById != null) {
                    ViewGroup viewGroup = (ViewGroup) findViewById.getParent();
                    if (viewGroup.getChildCount() == 2) {
                        View childAt = viewGroup.getChildAt(0);
                        View childAt2 = childAt.getId() != 16908332 ? childAt : viewGroup.getChildAt(1);
                        if (childAt2 instanceof ImageView) {
                            this.f336c = (ImageView) childAt2;
                        }
                    }
                }
            }
        }
    }

    private ActionBarDrawerToggleHoneycomb() {
    }
}
