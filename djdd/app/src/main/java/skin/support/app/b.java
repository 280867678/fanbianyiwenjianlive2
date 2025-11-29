package skin.support.app;

import a.b.a.g0;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.support.v4.view.b0;
import android.support.v4.view.j;
import android.support.v7.widget.f1;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import skin.support.widget.g;

/* compiled from: SkinCompatDelegate.java */
/* loaded from: classes.dex */
public class b implements j {

    /* renamed from: a  reason: collision with root package name */
    private final Context f13241a;

    /* renamed from: b  reason: collision with root package name */
    private c f13242b;

    /* renamed from: c  reason: collision with root package name */
    private List<WeakReference<g>> f13243c = new ArrayList();

    private b(Context context) {
        this.f13241a = context;
    }

    public View a(View view, String str, @g0 Context context, @g0 AttributeSet attributeSet) {
        boolean z = Build.VERSION.SDK_INT < 21;
        if (this.f13242b == null) {
            this.f13242b = new c();
        }
        return this.f13242b.a(view, str, context, attributeSet, z && a((ViewParent) view), z, true, f1.b());
    }

    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View view2;
        try {
            view2 = a(view, str, context, attributeSet);
        } catch (Exception unused) {
            view2 = null;
        }
        if (view2 == null) {
            return null;
        }
        if (view2 instanceof g) {
            this.f13243c.add(new WeakReference<>((g) view2));
        }
        return view2;
    }

    private boolean a(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        Context context = this.f13241a;
        if (context instanceof Activity) {
            View decorView = ((Activity) context).getWindow().getDecorView();
            while (viewParent != null) {
                if (viewParent != decorView && (viewParent instanceof View) && !b0.Z((View) viewParent)) {
                    viewParent = viewParent.getParent();
                }
            }
            return true;
        }
        return false;
    }

    public static b a(Context context) {
        return new b(context);
    }

    public void a() {
        List<WeakReference<g>> list = this.f13243c;
        if (!(list == null || list.isEmpty())) {
            for (WeakReference<g> weakReference : this.f13243c) {
                if (!(weakReference == null || weakReference.get() == null)) {
                    weakReference.get().a();
                }
            }
        }
    }
}
