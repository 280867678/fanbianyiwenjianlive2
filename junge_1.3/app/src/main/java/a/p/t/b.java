package a.p.t;

import a.l.a.k;
import a.n.p;
import a.n.q;
import a.n.r;
import a.n.s;
import a.p.e;
import a.p.g;
import a.p.i;
import a.p.l;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.DialogFragmentNavigator;
import b.a.a.a.a;
import com.junge.algorithmAide.R;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes.dex */
public class b extends Fragment {
    public static final /* synthetic */ int Z = 0;
    public l V;
    public Boolean W = null;
    public int X;
    public boolean Y;

    @Override // androidx.fragment.app.Fragment
    public void A(Bundle bundle) {
        Bundle bundle2;
        super.A(bundle);
        l lVar = new l(Q());
        this.V = lVar;
        lVar.k = this;
        OnBackPressedDispatcher onBackPressedDispatcher = P().f1543f;
        if (lVar.k != null) {
            lVar.o.b();
            onBackPressedDispatcher.a(lVar.k, lVar.o);
            l lVar2 = this.V;
            Boolean bool = this.W;
            int i = 0;
            lVar2.p = bool != null && bool.booleanValue();
            lVar2.g();
            Bundle bundle3 = null;
            this.W = null;
            l lVar3 = this.V;
            s h = h();
            lVar3.getClass();
            q qVar = g.f1187c;
            String canonicalName = g.class.getCanonicalName();
            if (canonicalName != null) {
                String e2 = a.e("androidx.lifecycle.ViewModelProvider.DefaultKey:", canonicalName);
                p pVar = h.f1164a.get(e2);
                if (!g.class.isInstance(pVar)) {
                    pVar = qVar instanceof r ? ((r) qVar).a(e2, g.class) : new g();
                    p put = h.f1164a.put(e2, pVar);
                    if (put != null) {
                        put.a();
                    }
                }
                lVar3.l = (g) pVar;
                for (e eVar : lVar3.j) {
                    eVar.f1178e = lVar3.l;
                }
                l lVar4 = this.V;
                lVar4.m.a(new DialogFragmentNavigator(Q(), i()));
                lVar4.m.a(new a(Q(), i(), this.w));
                if (bundle != null) {
                    bundle2 = bundle.getBundle("android-support-nav:fragment:navControllerState");
                    if (bundle.getBoolean("android-support-nav:fragment:defaultHost", false)) {
                        this.Y = true;
                        a.l.a.a aVar = new a.l.a.a((k) R());
                        aVar.n(this);
                        aVar.c();
                    }
                } else {
                    bundle2 = null;
                }
                if (bundle2 != null) {
                    l lVar5 = this.V;
                    lVar5.getClass();
                    bundle2.setClassLoader(lVar5.f1179a.getClassLoader());
                    lVar5.f1183e = bundle2.getBundle("android-support-nav:controller:navigatorState");
                    lVar5.f1184f = bundle2.getStringArray("android-support-nav:controller:backStackUUIDs");
                    lVar5.f1185g = bundle2.getIntArray("android-support-nav:controller:backStackIds");
                    lVar5.h = bundle2.getParcelableArray("android-support-nav:controller:backStackArgs");
                    lVar5.i = bundle2.getBoolean("android-support-nav:controller:deepLinkHandled");
                }
                int i2 = this.X;
                if (i2 != 0) {
                    this.V.f(i2, null);
                    return;
                }
                Bundle bundle4 = this.f1758g;
                if (bundle4 != null) {
                    i = bundle4.getInt("android-support-nav:fragment:graphId");
                }
                if (bundle4 != null) {
                    bundle3 = bundle4.getBundle("android-support-nav:fragment:startDestinationArgs");
                }
                if (i != 0) {
                    this.V.f(i, bundle3);
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        throw new IllegalStateException("You must call setLifecycleOwner() before calling setOnBackPressedDispatcher()");
    }

    @Override // androidx.fragment.app.Fragment
    public View B(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FrameLayout frameLayout = new FrameLayout(layoutInflater.getContext());
        frameLayout.setId(this.w);
        return frameLayout;
    }

    @Override // androidx.fragment.app.Fragment
    public void F(Context context, AttributeSet attributeSet, Bundle bundle) {
        super.F(context, attributeSet, bundle);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.f1238c);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            this.X = resourceId;
        }
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, c.f1239d);
        if (obtainStyledAttributes2.getBoolean(0, false)) {
            this.Y = true;
        }
        obtainStyledAttributes2.recycle();
    }

    @Override // androidx.fragment.app.Fragment
    public void G(boolean z) {
        l lVar = this.V;
        if (lVar != null) {
            lVar.p = z;
            lVar.g();
            return;
        }
        this.W = Boolean.valueOf(z);
    }

    @Override // androidx.fragment.app.Fragment
    public void I(Bundle bundle) {
        Bundle bundle2;
        l lVar = this.V;
        lVar.getClass();
        ArrayList<String> arrayList = new ArrayList<>();
        Bundle bundle3 = new Bundle();
        for (Map.Entry<String, a.p.p<? extends i>> entry : lVar.m.f1224a.entrySet()) {
            String key = entry.getKey();
            Bundle d2 = entry.getValue().d();
            if (d2 != null) {
                arrayList.add(key);
                bundle3.putBundle(key, d2);
            }
        }
        if (!arrayList.isEmpty()) {
            bundle2 = new Bundle();
            bundle3.putStringArrayList("android-support-nav:controller:navigatorState:names", arrayList);
            bundle2.putBundle("android-support-nav:controller:navigatorState", bundle3);
        } else {
            bundle2 = null;
        }
        if (!lVar.j.isEmpty()) {
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            String[] strArr = new String[lVar.j.size()];
            int[] iArr = new int[lVar.j.size()];
            Parcelable[] parcelableArr = new Parcelable[lVar.j.size()];
            int i = 0;
            for (e eVar : lVar.j) {
                strArr[i] = eVar.f1177d.toString();
                iArr[i] = eVar.f1175b.f1195d;
                i++;
                parcelableArr[i] = eVar.f1176c;
            }
            bundle2.putStringArray("android-support-nav:controller:backStackUUIDs", strArr);
            bundle2.putIntArray("android-support-nav:controller:backStackIds", iArr);
            bundle2.putParcelableArray("android-support-nav:controller:backStackArgs", parcelableArr);
        }
        if (lVar.i) {
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            bundle2.putBoolean("android-support-nav:controller:deepLinkHandled", lVar.i);
        }
        if (bundle2 != null) {
            bundle.putBundle("android-support-nav:fragment:navControllerState", bundle2);
        }
        if (this.Y) {
            bundle.putBoolean("android-support-nav:fragment:defaultHost", true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void L(View view, Bundle bundle) {
        if (view instanceof ViewGroup) {
            view.setTag(R.id.nav_controller_view_tag, this.V);
            if (view.getParent() != null) {
                View view2 = (View) view.getParent();
                if (view2.getId() == this.w) {
                    view2.setTag(R.id.nav_controller_view_tag, this.V);
                    return;
                }
                return;
            }
            return;
        }
        throw new IllegalStateException("created host view " + view + " is not a ViewGroup");
    }

    @Override // androidx.fragment.app.Fragment
    public void z(Context context) {
        super.z(context);
        if (this.Y) {
            a.l.a.a aVar = new a.l.a.a((k) R());
            aVar.n(this);
            aVar.c();
        }
    }
}
