package androidx.fragment.app;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.fragment.C0351R;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.SpecialEffectsController;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelStoreOwner;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes.dex */
public class FragmentStateManager {

    /* renamed from: a */
    public final FragmentLifecycleCallbacksDispatcher f4403a;

    /* renamed from: b */
    public final FragmentStore f4404b;
    @NonNull

    /* renamed from: c */
    public final Fragment f4405c;

    /* renamed from: d */
    public boolean f4406d = false;

    /* renamed from: e */
    public int f4407e = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.fragment.app.FragmentStateManager$2 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C04082 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f4409a = new int[Lifecycle.State.values().length];

        static {
            try {
                f4409a[Lifecycle.State.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4409a[Lifecycle.State.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4409a[Lifecycle.State.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4409a[Lifecycle.State.INITIALIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public FragmentStateManager(@NonNull FragmentLifecycleCallbacksDispatcher fragmentLifecycleCallbacksDispatcher, @NonNull FragmentStore fragmentStore, @NonNull Fragment fragment) {
        this.f4403a = fragmentLifecycleCallbacksDispatcher;
        this.f4404b = fragmentStore;
        this.f4405c = fragment;
    }

    /* renamed from: a */
    public void m38434a(int i) {
        this.f4407e = i;
    }

    /* renamed from: b */
    public void m38431b() {
        int b = this.f4404b.m38402b(this.f4405c);
        Fragment fragment = this.f4405c;
        fragment.f4194H.addView(fragment.f4195I, b);
    }

    /* renamed from: c */
    public void m38430c() {
        if (FragmentManager.m38535c(3)) {
            Log.d("FragmentManager", "moveto ATTACHED: " + this.f4405c);
        }
        Fragment fragment = this.f4405c;
        Fragment fragment2 = fragment.f4221i;
        FragmentStateManager fragmentStateManager = null;
        if (fragment2 != null) {
            FragmentStateManager e = this.f4404b.m38393e(fragment2.f4219g);
            if (e != null) {
                Fragment fragment3 = this.f4405c;
                fragment3.f4222j = fragment3.f4221i.f4219g;
                fragment3.f4221i = null;
                fragmentStateManager = e;
            } else {
                throw new IllegalStateException("Fragment " + this.f4405c + " declared target fragment " + this.f4405c.f4221i + " that does not belong to this FragmentManager!");
            }
        } else {
            String str = fragment.f4222j;
            if (str != null && (fragmentStateManager = this.f4404b.m38393e(str)) == null) {
                throw new IllegalStateException("Fragment " + this.f4405c + " declared target fragment " + this.f4405c.f4222j + " that does not belong to this FragmentManager!");
            }
        }
        if (fragmentStateManager != null && (FragmentManager.f4312b || fragmentStateManager.m38422k().f4214b < 1)) {
            fragmentStateManager.m38421l();
        }
        Fragment fragment4 = this.f4405c;
        fragment4.f4233u = fragment4.f4232t.m38606B();
        Fragment fragment5 = this.f4405c;
        fragment5.f4235w = fragment5.f4232t.m38603E();
        this.f4403a.m38612e(this.f4405c, false);
        this.f4405c.m38697ra();
        this.f4403a.m38621a(this.f4405c, false);
    }

    /* renamed from: d */
    public int m38429d() {
        Fragment fragment;
        ViewGroup viewGroup;
        Fragment fragment2 = this.f4405c;
        if (fragment2.f4232t == null) {
            return fragment2.f4214b;
        }
        int i = this.f4407e;
        int i2 = C04082.f4409a[fragment2.f4205S.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                i = Math.min(i, 5);
            } else if (i2 == 3) {
                i = Math.min(i, 1);
            } else if (i2 != 4) {
                i = Math.min(i, -1);
            } else {
                i = Math.min(i, 0);
            }
        }
        Fragment fragment3 = this.f4405c;
        if (fragment3.f4227o) {
            if (fragment3.f4228p) {
                i = Math.max(this.f4407e, 2);
                View view = this.f4405c.f4195I;
                if (view != null && view.getParent() == null) {
                    i = Math.min(i, 2);
                }
            } else {
                i = this.f4407e < 4 ? Math.min(i, fragment3.f4214b) : Math.min(i, 1);
            }
        }
        if (!this.f4405c.f4225m) {
            i = Math.min(i, 1);
        }
        SpecialEffectsController.Operation.LifecycleImpact lifecycleImpact = null;
        if (FragmentManager.f4312b && (viewGroup = (fragment = this.f4405c).f4194H) != null) {
            lifecycleImpact = SpecialEffectsController.m38309a(viewGroup, fragment.m38819A()).m38295d(this);
        }
        if (lifecycleImpact == SpecialEffectsController.Operation.LifecycleImpact.ADDING) {
            i = Math.min(i, 6);
        } else if (lifecycleImpact == SpecialEffectsController.Operation.LifecycleImpact.REMOVING) {
            i = Math.max(i, 3);
        } else {
            Fragment fragment4 = this.f4405c;
            if (fragment4.f4226n) {
                if (fragment4.m38786Z()) {
                    i = Math.min(i, 1);
                } else {
                    i = Math.min(i, -1);
                }
            }
        }
        Fragment fragment5 = this.f4405c;
        if (fragment5.f4196J && fragment5.f4214b < 5) {
            i = Math.min(i, 4);
        }
        if (FragmentManager.m38535c(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i + " for " + this.f4405c);
        }
        return i;
    }

    /* renamed from: e */
    public void m38428e() {
        if (FragmentManager.m38535c(3)) {
            Log.d("FragmentManager", "moveto CREATED: " + this.f4405c);
        }
        Fragment fragment = this.f4405c;
        if (!fragment.f4204R) {
            this.f4403a.m38616c(fragment, fragment.f4215c, false);
            Fragment fragment2 = this.f4405c;
            fragment2.m38721h(fragment2.f4215c);
            FragmentLifecycleCallbacksDispatcher fragmentLifecycleCallbacksDispatcher = this.f4403a;
            Fragment fragment3 = this.f4405c;
            fragmentLifecycleCallbacksDispatcher.m38618b(fragment3, fragment3.f4215c, false);
            return;
        }
        fragment.m38710k(fragment.f4215c);
        this.f4405c.f4214b = 1;
    }

    /* renamed from: f */
    public void m38427f() {
        String str;
        if (!this.f4405c.f4227o) {
            if (FragmentManager.m38535c(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f4405c);
            }
            Fragment fragment = this.f4405c;
            LayoutInflater i = fragment.m38717i(fragment.f4215c);
            ViewGroup viewGroup = null;
            Fragment fragment2 = this.f4405c;
            ViewGroup viewGroup2 = fragment2.f4194H;
            if (viewGroup2 != null) {
                viewGroup = viewGroup2;
            } else {
                int i2 = fragment2.f4237y;
                if (i2 != 0) {
                    if (i2 != -1) {
                        viewGroup = (ViewGroup) fragment2.f4232t.m38485x().mo38634a(this.f4405c.f4237y);
                        if (viewGroup == null) {
                            Fragment fragment3 = this.f4405c;
                            if (!fragment3.f4229q) {
                                try {
                                    str = fragment3.m38807G().getResourceName(this.f4405c.f4237y);
                                } catch (Resources.NotFoundException unused) {
                                    str = IjkMediaMeta.IJKM_VAL_TYPE__UNKNOWN;
                                }
                                throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.f4405c.f4237y) + " (" + str + ") for fragment " + this.f4405c);
                            }
                        }
                    } else {
                        throw new IllegalArgumentException("Cannot create fragment " + this.f4405c + " for a container view with no id");
                    }
                }
            }
            Fragment fragment4 = this.f4405c;
            fragment4.f4194H = viewGroup;
            fragment4.mo38755b(i, viewGroup, fragment4.f4215c);
            View view = this.f4405c.f4195I;
            if (view != null) {
                boolean z = false;
                view.setSaveFromParentEnabled(false);
                Fragment fragment5 = this.f4405c;
                fragment5.f4195I.setTag(C0351R.C0355id.fragment_container_view_tag, fragment5);
                if (viewGroup != null) {
                    m38431b();
                }
                Fragment fragment6 = this.f4405c;
                if (fragment6.f4187A) {
                    fragment6.f4195I.setVisibility(8);
                }
                if (ViewCompat.m39667J(this.f4405c.f4195I)) {
                    ViewCompat.m39661P(this.f4405c.f4195I);
                } else {
                    final View view2 = this.f4405c.f4195I;
                    view2.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: androidx.fragment.app.FragmentStateManager.1
                        @Override // android.view.View.OnAttachStateChangeListener
                        public void onViewAttachedToWindow(View view3) {
                            view2.removeOnAttachStateChangeListener(this);
                            ViewCompat.m39661P(view2);
                        }

                        @Override // android.view.View.OnAttachStateChangeListener
                        public void onViewDetachedFromWindow(View view3) {
                        }
                    });
                }
                this.f4405c.m38816Ba();
                FragmentLifecycleCallbacksDispatcher fragmentLifecycleCallbacksDispatcher = this.f4403a;
                Fragment fragment7 = this.f4405c;
                fragmentLifecycleCallbacksDispatcher.m38622a(fragment7, fragment7.f4195I, fragment7.f4215c, false);
                int visibility = this.f4405c.f4195I.getVisibility();
                float alpha = this.f4405c.f4195I.getAlpha();
                if (FragmentManager.f4312b) {
                    this.f4405c.m38785a(alpha);
                    Fragment fragment8 = this.f4405c;
                    if (fragment8.f4194H != null && visibility == 0) {
                        View findFocus = fragment8.f4195I.findFocus();
                        if (findFocus != null) {
                            this.f4405c.m38743c(findFocus);
                            if (FragmentManager.m38535c(2)) {
                                Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + this.f4405c);
                            }
                        }
                        this.f4405c.f4195I.setAlpha(0.0f);
                    }
                } else {
                    Fragment fragment9 = this.f4405c;
                    if (visibility == 0 && fragment9.f4194H != null) {
                        z = true;
                    }
                    fragment9.f4200N = z;
                }
            }
            this.f4405c.f4214b = 2;
        }
    }

    /* renamed from: g */
    public void m38426g() {
        Fragment b;
        if (FragmentManager.m38535c(3)) {
            Log.d("FragmentManager", "movefrom CREATED: " + this.f4405c);
        }
        Fragment fragment = this.f4405c;
        boolean z = true;
        boolean z2 = fragment.f4226n && !fragment.m38786Z();
        if (z2 || this.f4404b.m38394e().m38441f(this.f4405c)) {
            FragmentHostCallback<?> fragmentHostCallback = this.f4405c.f4233u;
            if (fragmentHostCallback instanceof ViewModelStoreOwner) {
                z = this.f4404b.m38394e().m38444d();
            } else if (fragmentHostCallback.m38628c() instanceof Activity) {
                z = true ^ ((Activity) fragmentHostCallback.m38628c()).isChangingConfigurations();
            }
            if (z2 || z) {
                this.f4404b.m38394e().m38448b(this.f4405c);
            }
            this.f4405c.m38695sa();
            this.f4403a.m38617b(this.f4405c, false);
            for (FragmentStateManager fragmentStateManager : this.f4404b.m38404b()) {
                if (fragmentStateManager != null) {
                    Fragment k = fragmentStateManager.m38422k();
                    if (this.f4405c.f4219g.equals(k.f4222j)) {
                        k.f4221i = this.f4405c;
                        k.f4222j = null;
                    }
                }
            }
            Fragment fragment2 = this.f4405c;
            String str = fragment2.f4222j;
            if (str != null) {
                fragment2.f4221i = this.f4404b.m38400b(str);
            }
            this.f4404b.m38401b(this);
            return;
        }
        String str2 = this.f4405c.f4222j;
        if (!(str2 == null || (b = this.f4404b.m38400b(str2)) == null || !b.f4189C)) {
            this.f4405c.f4221i = b;
        }
        this.f4405c.f4214b = 0;
    }

    /* renamed from: h */
    public void m38425h() {
        View view;
        if (FragmentManager.m38535c(3)) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + this.f4405c);
        }
        Fragment fragment = this.f4405c;
        ViewGroup viewGroup = fragment.f4194H;
        if (!(viewGroup == null || (view = fragment.f4195I) == null)) {
            viewGroup.removeView(view);
        }
        this.f4405c.m38693ta();
        this.f4403a.m38608i(this.f4405c, false);
        Fragment fragment2 = this.f4405c;
        fragment2.f4194H = null;
        fragment2.f4195I = null;
        fragment2.f4207U = null;
        fragment2.f4208V.mo38162b((MutableLiveData<LifecycleOwner>) null);
        this.f4405c.f4228p = false;
    }

    /* renamed from: i */
    public void m38424i() {
        if (FragmentManager.m38535c(3)) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + this.f4405c);
        }
        this.f4405c.m38691ua();
        boolean z = false;
        this.f4403a.m38615c(this.f4405c, false);
        Fragment fragment = this.f4405c;
        fragment.f4214b = -1;
        fragment.f4233u = null;
        fragment.f4235w = null;
        fragment.f4232t = null;
        if (fragment.f4226n && !fragment.m38786Z()) {
            z = true;
        }
        if (z || this.f4404b.m38394e().m38441f(this.f4405c)) {
            if (FragmentManager.m38535c(3)) {
                Log.d("FragmentManager", "initState called for fragment: " + this.f4405c);
            }
            this.f4405c.m38791U();
        }
    }

    /* renamed from: j */
    public void m38423j() {
        Fragment fragment = this.f4405c;
        if (fragment.f4227o && fragment.f4228p && !fragment.f4230r) {
            if (FragmentManager.m38535c(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f4405c);
            }
            Fragment fragment2 = this.f4405c;
            fragment2.mo38755b(fragment2.m38717i(fragment2.f4215c), (ViewGroup) null, this.f4405c.f4215c);
            View view = this.f4405c.f4195I;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                Fragment fragment3 = this.f4405c;
                fragment3.f4195I.setTag(C0351R.C0355id.fragment_container_view_tag, fragment3);
                Fragment fragment4 = this.f4405c;
                if (fragment4.f4187A) {
                    fragment4.f4195I.setVisibility(8);
                }
                this.f4405c.m38816Ba();
                FragmentLifecycleCallbacksDispatcher fragmentLifecycleCallbacksDispatcher = this.f4403a;
                Fragment fragment5 = this.f4405c;
                fragmentLifecycleCallbacksDispatcher.m38622a(fragment5, fragment5.f4195I, fragment5.f4215c, false);
                this.f4405c.f4214b = 2;
            }
        }
    }

    @NonNull
    /* renamed from: k */
    public Fragment m38422k() {
        return this.f4405c;
    }

    /* renamed from: l */
    public void m38421l() {
        if (!this.f4406d) {
            try {
                this.f4406d = true;
                while (true) {
                    int d = m38429d();
                    if (d == this.f4405c.f4214b) {
                        if (FragmentManager.f4312b && this.f4405c.f4201O) {
                            if (!(this.f4405c.f4195I == null || this.f4405c.f4194H == null)) {
                                SpecialEffectsController a = SpecialEffectsController.m38309a(this.f4405c.f4194H, this.f4405c.m38819A());
                                if (this.f4405c.f4187A) {
                                    a.m38306a(this);
                                } else {
                                    a.m38297c(this);
                                }
                            }
                            if (this.f4405c.f4232t != null) {
                                this.f4405c.f4232t.m38502o(this.f4405c);
                            }
                            this.f4405c.f4201O = false;
                            this.f4405c.m38749b(this.f4405c.f4187A);
                        }
                        return;
                    } else if (d > this.f4405c.f4214b) {
                        switch (this.f4405c.f4214b + 1) {
                            case 0:
                                m38430c();
                                continue;
                            case 1:
                                m38428e();
                                continue;
                            case 2:
                                m38423j();
                                m38427f();
                                continue;
                            case 3:
                                m38435a();
                                continue;
                            case 4:
                                if (!(this.f4405c.f4195I == null || this.f4405c.f4194H == null)) {
                                    SpecialEffectsController.m38309a(this.f4405c.f4194H, this.f4405c.m38819A()).m38305a(SpecialEffectsController.Operation.State.m38280a(this.f4405c.f4195I.getVisibility()), this);
                                }
                                this.f4405c.f4214b = 4;
                                continue;
                            case 5:
                                m38414s();
                                continue;
                            case 6:
                                this.f4405c.f4214b = 6;
                                continue;
                            case 7:
                                m38419n();
                                continue;
                            default:
                                continue;
                        }
                    } else {
                        switch (this.f4405c.f4214b - 1) {
                            case -1:
                                m38424i();
                                continue;
                            case 0:
                                m38426g();
                                continue;
                            case 1:
                                m38425h();
                                this.f4405c.f4214b = 1;
                                continue;
                            case 2:
                                this.f4405c.f4228p = false;
                                this.f4405c.f4214b = 2;
                                continue;
                            case 3:
                                if (FragmentManager.m38535c(3)) {
                                    Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + this.f4405c);
                                }
                                if (this.f4405c.f4195I != null && this.f4405c.f4216d == null) {
                                    m38415r();
                                }
                                if (!(this.f4405c.f4195I == null || this.f4405c.f4194H == null)) {
                                    SpecialEffectsController.m38309a(this.f4405c.f4194H, this.f4405c.m38819A()).m38299b(this);
                                }
                                this.f4405c.f4214b = 3;
                                continue;
                            case 4:
                                m38413t();
                                continue;
                            case 5:
                                this.f4405c.f4214b = 5;
                                continue;
                            case 6:
                                m38420m();
                                continue;
                            default:
                                continue;
                        }
                    }
                }
            } finally {
                this.f4406d = false;
            }
        } else if (FragmentManager.m38535c(2)) {
            Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + m38422k());
        }
    }

    /* renamed from: m */
    public void m38420m() {
        if (FragmentManager.m38535c(3)) {
            Log.d("FragmentManager", "movefrom RESUMED: " + this.f4405c);
        }
        this.f4405c.m38687wa();
        this.f4403a.m38613d(this.f4405c, false);
    }

    /* renamed from: n */
    public void m38419n() {
        if (FragmentManager.m38535c(3)) {
            Log.d("FragmentManager", "moveto RESUMED: " + this.f4405c);
        }
        View s = this.f4405c.m38696s();
        if (s != null && m38433a(s)) {
            boolean requestFocus = s.requestFocus();
            if (FragmentManager.m38535c(2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("requestFocus: Restoring focused view ");
                sb.append(s);
                sb.append(" ");
                sb.append(requestFocus ? "succeeded" : "failed");
                sb.append(" on Fragment ");
                sb.append(this.f4405c);
                sb.append(" resulting in focused view ");
                sb.append(this.f4405c.f4195I.findFocus());
                Log.v("FragmentManager", sb.toString());
            }
        }
        this.f4405c.m38743c((View) null);
        this.f4405c.m38683ya();
        this.f4403a.m38611f(this.f4405c, false);
        Fragment fragment = this.f4405c;
        fragment.f4215c = null;
        fragment.f4216d = null;
        fragment.f4217e = null;
    }

    /* renamed from: o */
    public final Bundle m38418o() {
        Bundle bundle = new Bundle();
        this.f4405c.m38713j(bundle);
        this.f4403a.m38614d(this.f4405c, bundle, false);
        if (bundle.isEmpty()) {
            bundle = null;
        }
        if (this.f4405c.f4195I != null) {
            m38415r();
        }
        if (this.f4405c.f4216d != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putSparseParcelableArray("android:view_state", this.f4405c.f4216d);
        }
        if (this.f4405c.f4217e != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBundle("android:view_registry_state", this.f4405c.f4217e);
        }
        if (!this.f4405c.f4197K) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android:user_visible_hint", this.f4405c.f4197K);
        }
        return bundle;
    }

    @Nullable
    /* renamed from: p */
    public Fragment.SavedState m38417p() {
        Bundle o;
        if (this.f4405c.f4214b <= -1 || (o = m38418o()) == null) {
            return null;
        }
        return new Fragment.SavedState(o);
    }

    @NonNull
    /* renamed from: q */
    public FragmentState m38416q() {
        FragmentState fragmentState = new FragmentState(this.f4405c);
        if (this.f4405c.f4214b <= -1 || fragmentState.f4402m != null) {
            fragmentState.f4402m = this.f4405c.f4215c;
        } else {
            fragmentState.f4402m = m38418o();
            if (this.f4405c.f4222j != null) {
                if (fragmentState.f4402m == null) {
                    fragmentState.f4402m = new Bundle();
                }
                fragmentState.f4402m.putString("android:target_state", this.f4405c.f4222j);
                int i = this.f4405c.f4223k;
                if (i != 0) {
                    fragmentState.f4402m.putInt("android:target_req_state", i);
                }
            }
        }
        return fragmentState;
    }

    /* renamed from: r */
    public void m38415r() {
        if (this.f4405c.f4195I != null) {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.f4405c.f4195I.saveHierarchyState(sparseArray);
            if (sparseArray.size() > 0) {
                this.f4405c.f4216d = sparseArray;
            }
            Bundle bundle = new Bundle();
            this.f4405c.f4207U.m38316b(bundle);
            if (!bundle.isEmpty()) {
                this.f4405c.f4217e = bundle;
            }
        }
    }

    /* renamed from: s */
    public void m38414s() {
        if (FragmentManager.m38535c(3)) {
            Log.d("FragmentManager", "moveto STARTED: " + this.f4405c);
        }
        this.f4405c.m38681za();
        this.f4403a.m38610g(this.f4405c, false);
    }

    /* renamed from: t */
    public void m38413t() {
        if (FragmentManager.m38535c(3)) {
            Log.d("FragmentManager", "movefrom STARTED: " + this.f4405c);
        }
        this.f4405c.m38818Aa();
        this.f4403a.m38609h(this.f4405c, false);
    }

    /* renamed from: a */
    public void m38432a(@NonNull ClassLoader classLoader) {
        Bundle bundle = this.f4405c.f4215c;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            Fragment fragment = this.f4405c;
            fragment.f4216d = fragment.f4215c.getSparseParcelableArray("android:view_state");
            Fragment fragment2 = this.f4405c;
            fragment2.f4217e = fragment2.f4215c.getBundle("android:view_registry_state");
            Fragment fragment3 = this.f4405c;
            fragment3.f4222j = fragment3.f4215c.getString("android:target_state");
            Fragment fragment4 = this.f4405c;
            if (fragment4.f4222j != null) {
                fragment4.f4223k = fragment4.f4215c.getInt("android:target_req_state", 0);
            }
            Fragment fragment5 = this.f4405c;
            Boolean bool = fragment5.f4218f;
            if (bool != null) {
                fragment5.f4197K = bool.booleanValue();
                this.f4405c.f4218f = null;
            } else {
                fragment5.f4197K = fragment5.f4215c.getBoolean("android:user_visible_hint", true);
            }
            Fragment fragment6 = this.f4405c;
            if (!fragment6.f4197K) {
                fragment6.f4196J = true;
            }
        }
    }

    public FragmentStateManager(@NonNull FragmentLifecycleCallbacksDispatcher fragmentLifecycleCallbacksDispatcher, @NonNull FragmentStore fragmentStore, @NonNull ClassLoader classLoader, @NonNull FragmentFactory fragmentFactory, @NonNull FragmentState fragmentState) {
        this.f4403a = fragmentLifecycleCallbacksDispatcher;
        this.f4404b = fragmentStore;
        this.f4405c = fragmentFactory.mo38476a(classLoader, fragmentState.f4390a);
        Bundle bundle = fragmentState.f4399j;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        this.f4405c.m38703m(fragmentState.f4399j);
        Fragment fragment = this.f4405c;
        fragment.f4219g = fragmentState.f4391b;
        fragment.f4227o = fragmentState.f4392c;
        fragment.f4229q = true;
        fragment.f4236x = fragmentState.f4393d;
        fragment.f4237y = fragmentState.f4394e;
        fragment.f4238z = fragmentState.f4395f;
        fragment.f4189C = fragmentState.f4396g;
        fragment.f4226n = fragmentState.f4397h;
        fragment.f4188B = fragmentState.f4398i;
        fragment.f4187A = fragmentState.f4400k;
        fragment.f4205S = Lifecycle.State.values()[fragmentState.f4401l];
        Bundle bundle2 = fragmentState.f4402m;
        if (bundle2 != null) {
            this.f4405c.f4215c = bundle2;
        } else {
            this.f4405c.f4215c = new Bundle();
        }
        if (FragmentManager.m38535c(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + this.f4405c);
        }
    }

    /* renamed from: a */
    public void m38435a() {
        if (FragmentManager.m38535c(3)) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + this.f4405c);
        }
        Fragment fragment = this.f4405c;
        fragment.m38725g(fragment.f4215c);
        FragmentLifecycleCallbacksDispatcher fragmentLifecycleCallbacksDispatcher = this.f4403a;
        Fragment fragment2 = this.f4405c;
        fragmentLifecycleCallbacksDispatcher.m38623a(fragment2, fragment2.f4215c, false);
    }

    /* renamed from: a */
    public final boolean m38433a(@NonNull View view) {
        if (view == this.f4405c.f4195I) {
            return true;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == this.f4405c.f4195I) {
                return true;
            }
        }
        return false;
    }

    public FragmentStateManager(@NonNull FragmentLifecycleCallbacksDispatcher fragmentLifecycleCallbacksDispatcher, @NonNull FragmentStore fragmentStore, @NonNull Fragment fragment, @NonNull FragmentState fragmentState) {
        this.f4403a = fragmentLifecycleCallbacksDispatcher;
        this.f4404b = fragmentStore;
        this.f4405c = fragment;
        Fragment fragment2 = this.f4405c;
        fragment2.f4216d = null;
        fragment2.f4217e = null;
        fragment2.f4231s = 0;
        fragment2.f4228p = false;
        fragment2.f4225m = false;
        Fragment fragment3 = fragment2.f4221i;
        fragment2.f4222j = fragment3 != null ? fragment3.f4219g : null;
        Fragment fragment4 = this.f4405c;
        fragment4.f4221i = null;
        Bundle bundle = fragmentState.f4402m;
        if (bundle != null) {
            fragment4.f4215c = bundle;
        } else {
            fragment4.f4215c = new Bundle();
        }
    }
}
