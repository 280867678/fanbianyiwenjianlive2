package tencent.p768y0;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p052b1.Lifecycle;
import tencent.p052b1.LifecycleEventObserver;
import tencent.p052b1.LifecycleOwner;
import tencent.p052b1.LifecycleRegistry;
import tencent.p052b1.ViewModelStore;
import tencent.p052b1.ViewModelStoreOwner;
import tencent.p304j1.SavedStateRegistryController;
import tencent.p458o0.ViewCompat;
import tencent.p583s1.outline;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: tencent.y0.h0 */
/* loaded from: classes.dex */
public class FragmentStateManager {

    /* renamed from: a */
    public final FragmentLifecycleCallbacksDispatcher f25930a;

    /* renamed from: b */
    public final FragmentStore f25931b;

    /* renamed from: c */
    public final Fragment f25932c;

    /* renamed from: d */
    public boolean f25933d = false;

    /* renamed from: e */
    public int f25934e = -1;

    /* compiled from: FragmentStateManager.java */
    /* renamed from: tencent.y0.h0$a */
    /* loaded from: classes.dex */
    public class View$OnAttachStateChangeListenerC6881a implements View.OnAttachStateChangeListener {

        /* renamed from: a */
        public final /* synthetic */ View f25935a;

        public View$OnAttachStateChangeListenerC6881a(FragmentStateManager h0Var, View view) {
            this.f25935a = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f25935a.removeOnAttachStateChangeListener(this);
            View view2 = this.f25935a;
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            view2.requestApplyInsets();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    public FragmentStateManager(FragmentLifecycleCallbacksDispatcher a0Var, FragmentStore i0Var, Fragment mVar) {
        this.f25930a = a0Var;
        this.f25931b = i0Var;
        this.f25932c = mVar;
    }

    /* renamed from: a */
    public void m1008a() {
        if (FragmentManager.m1076P(3)) {
            StringBuilder T = outline.m3646T("moveto ACTIVITY_CREATED: ");
            T.append(this.f25932c);
            Log.d("FragmentManager", T.toString());
        }
        Fragment mVar = this.f25932c;
        Bundle bundle = mVar.f26007b;
        mVar.f26027t.m1069W();
        mVar.f26005a = 3;
        mVar.f25992D = false;
        mVar.m922Z();
        if (mVar.f25992D) {
            if (FragmentManager.m1076P(3)) {
                Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + mVar);
            }
            View view = mVar.f25994P;
            if (view != null) {
                Bundle bundle2 = mVar.f26007b;
                SparseArray<Parcelable> sparseArray = mVar.f26009c;
                if (sparseArray != null) {
                    view.restoreHierarchyState(sparseArray);
                    mVar.f26009c = null;
                }
                if (mVar.f25994P != null) {
                    FragmentViewLifecycleOwner v0Var = mVar.f26004Z;
                    v0Var.f26135c.m7953a(mVar.f26011d);
                    mVar.f26011d = null;
                }
                mVar.f25992D = false;
                mVar.mo962E0(bundle2);
                if (!mVar.f25992D) {
                    throw new SuperNotCalledException(outline.m3663C("Fragment ", mVar, " did not call through to super.onViewStateRestored()"));
                } else if (mVar.f25994P != null) {
                    mVar.f26004Z.m841a(Lifecycle.EnumC0983a.ON_CREATE);
                }
            }
            mVar.f26007b = null;
            FragmentManager b0Var = mVar.f26027t;
            b0Var.f25832B = false;
            b0Var.f25833C = false;
            b0Var.f25840J.f25906g = false;
            b0Var.m1031w(4);
            FragmentLifecycleCallbacksDispatcher a0Var = this.f25930a;
            Fragment mVar2 = this.f25932c;
            a0Var.m1105a(mVar2, mVar2.f26007b, false);
            return;
        }
        throw new SuperNotCalledException(outline.m3663C("Fragment ", mVar, " did not call through to super.onActivityCreated()"));
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0031, code lost:
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0039, code lost:
        if (r1 >= r0.f25939a.size()) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
        r4 = r0.f25939a.get(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0045, code lost:
        if (r4.f25993O != r2) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0047, code lost:
        r4 = r4.f25994P;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0049, code lost:
        if (r4 == null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004b, code lost:
        r3 = r2.indexOfChild(r4);
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m1007b() {
        /*
            r7 = this;
            tencent.y0.i0 r0 = r7.f25931b
            tencent.y0.m r1 = r7.f25932c
            java.util.Objects.requireNonNull(r0)
            android.view.ViewGroup r2 = r1.f25993O
            r3 = -1
            if (r2 != 0) goto Ld
            goto L4f
        Ld:
            java.util.ArrayList<tencent.y0.m> r4 = r0.f25939a
            int r1 = r4.indexOf(r1)
            int r4 = r1 + (-1)
        L15:
            if (r4 < 0) goto L31
            java.util.ArrayList<tencent.y0.m> r5 = r0.f25939a
            java.lang.Object r5 = r5.get(r4)
            tencent.y0.m r5 = (tencent.p768y0.Fragment) r5
            android.view.ViewGroup r6 = r5.f25993O
            if (r6 != r2) goto L2e
            android.view.View r5 = r5.f25994P
            if (r5 == 0) goto L2e
            int r0 = r2.indexOfChild(r5)
            int r3 = r0 + 1
            goto L4f
        L2e:
            int r4 = r4 + (-1)
            goto L15
        L31:
            int r1 = r1 + 1
            java.util.ArrayList<tencent.y0.m> r4 = r0.f25939a
            int r4 = r4.size()
            if (r1 >= r4) goto L4f
            java.util.ArrayList<tencent.y0.m> r4 = r0.f25939a
            java.lang.Object r4 = r4.get(r1)
            tencent.y0.m r4 = (tencent.p768y0.Fragment) r4
            android.view.ViewGroup r5 = r4.f25993O
            if (r5 != r2) goto L31
            android.view.View r4 = r4.f25994P
            if (r4 == 0) goto L31
            int r3 = r2.indexOfChild(r4)
        L4f:
            tencent.y0.m r0 = r7.f25932c
            android.view.ViewGroup r1 = r0.f25993O
            android.view.View r0 = r0.f25994P
            r1.addView(r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p768y0.FragmentStateManager.m1007b():void");
    }

    /* renamed from: c */
    public void m1006c() {
        if (FragmentManager.m1076P(3)) {
            StringBuilder T = outline.m3646T("moveto ATTACHED: ");
            T.append(this.f25932c);
            Log.d("FragmentManager", T.toString());
        }
        Fragment mVar = this.f25932c;
        Fragment mVar2 = mVar.f26014g;
        FragmentStateManager h0Var = null;
        if (mVar2 != null) {
            FragmentStateManager h = this.f25931b.m983h(mVar2.f26012e);
            if (h != null) {
                Fragment mVar3 = this.f25932c;
                mVar3.f26015h = mVar3.f26014g.f26012e;
                mVar3.f26014g = null;
                h0Var = h;
            } else {
                StringBuilder T2 = outline.m3646T("Fragment ");
                T2.append(this.f25932c);
                T2.append(" declared target fragment ");
                T2.append(this.f25932c.f26014g);
                T2.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(T2.toString());
            }
        } else {
            String str = mVar.f26015h;
            if (str != null && (h0Var = this.f25931b.m983h(str)) == null) {
                StringBuilder T3 = outline.m3646T("Fragment ");
                T3.append(this.f25932c);
                T3.append(" declared target fragment ");
                throw new IllegalStateException(outline.m3653M(T3, this.f25932c.f26015h, " that does not belong to this FragmentManager!"));
            }
        }
        if (h0Var != null) {
            h0Var.m998k();
        }
        Fragment mVar4 = this.f25932c;
        FragmentManager b0Var = mVar4.f26025r;
        mVar4.f26026s = b0Var.f25858q;
        mVar4.f26028u = b0Var.f25860s;
        this.f25930a.m1099g(mVar4, false);
        Fragment mVar5 = this.f25932c;
        Iterator<Fragment.AbstractC6895d> it = mVar5.f26010c0.iterator();
        while (it.hasNext()) {
            it.next().m895a();
        }
        mVar5.f26010c0.clear();
        mVar5.f26027t.m1063b(mVar5.f26026s, mVar5.mo904v(), mVar5);
        mVar5.f26005a = 0;
        mVar5.f25992D = false;
        mVar5.mo919c0(mVar5.f26026s.f26165b);
        if (mVar5.f25992D) {
            FragmentManager b0Var2 = mVar5.f26025r;
            Iterator<FragmentOnAttachListener> it2 = b0Var2.f25856o.iterator();
            while (it2.hasNext()) {
                it2.next().mo888a(b0Var2, mVar5);
            }
            FragmentManager b0Var3 = mVar5.f26027t;
            b0Var3.f25832B = false;
            b0Var3.f25833C = false;
            b0Var3.f25840J.f25906g = false;
            b0Var3.m1031w(0);
            this.f25930a.m1104b(this.f25932c, false);
            return;
        }
        throw new SuperNotCalledException(outline.m3663C("Fragment ", mVar5, " did not call through to super.onAttach()"));
    }

    /* renamed from: d */
    public int m1005d() {
        Fragment mVar = this.f25932c;
        if (mVar.f26025r == null) {
            return mVar.f26005a;
        }
        int i = this.f25934e;
        int ordinal = mVar.f26002X.ordinal();
        if (ordinal == 1) {
            i = Math.min(i, 0);
        } else if (ordinal == 2) {
            i = Math.min(i, 1);
        } else if (ordinal == 3) {
            i = Math.min(i, 5);
        } else if (ordinal != 4) {
            i = Math.min(i, -1);
        }
        Fragment mVar2 = this.f25932c;
        if (mVar2.f26020m) {
            if (mVar2.f26021n) {
                i = Math.max(this.f25934e, 2);
                View view = this.f25932c.f25994P;
                if (view != null && view.getParent() == null) {
                    i = Math.min(i, 2);
                }
            } else {
                i = this.f25934e < 4 ? Math.min(i, mVar2.f26005a) : Math.min(i, 1);
            }
        }
        if (!this.f25932c.f26018k) {
            i = Math.min(i, 1);
        }
        Fragment mVar3 = this.f25932c;
        ViewGroup viewGroup = mVar3.f25993O;
        SpecialEffectsController.C6925d.EnumC6927b bVar = null;
        SpecialEffectsController.C6925d dVar = null;
        if (viewGroup != null) {
            SpecialEffectsController g = SpecialEffectsController.m825g(viewGroup, mVar3.m949L().m1078N());
            Objects.requireNonNull(g);
            SpecialEffectsController.C6925d d = g.m828d(this.f25932c);
            SpecialEffectsController.C6925d.EnumC6927b bVar2 = d != null ? d.f26149b : null;
            Fragment mVar4 = this.f25932c;
            Iterator<SpecialEffectsController.C6925d> it = g.f26142c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                SpecialEffectsController.C6925d next = it.next();
                if (next.f26150c.equals(mVar4) && !next.f26153f) {
                    dVar = next;
                    break;
                }
            }
            bVar = (dVar == null || !(bVar2 == null || bVar2 == SpecialEffectsController.C6925d.EnumC6927b.NONE)) ? bVar2 : dVar.f26149b;
        }
        if (bVar == SpecialEffectsController.C6925d.EnumC6927b.ADDING) {
            i = Math.min(i, 6);
        } else if (bVar == SpecialEffectsController.C6925d.EnumC6927b.REMOVING) {
            i = Math.max(i, 3);
        } else {
            Fragment mVar5 = this.f25932c;
            if (mVar5.f26019l) {
                if (mVar5.m927W()) {
                    i = Math.min(i, 1);
                } else {
                    i = Math.min(i, -1);
                }
            }
        }
        Fragment mVar6 = this.f25932c;
        if (mVar6.f25995Q && mVar6.f26005a < 5) {
            i = Math.min(i, 4);
        }
        if (FragmentManager.m1076P(2)) {
            StringBuilder U = outline.m3645U("computeExpectedState() of ", i, " for ");
            U.append(this.f25932c);
            Log.v("FragmentManager", U.toString());
        }
        return i;
    }

    /* renamed from: e */
    public void m1004e() {
        Parcelable parcelable;
        if (FragmentManager.m1076P(3)) {
            StringBuilder T = outline.m3646T("moveto CREATED: ");
            T.append(this.f25932c);
            Log.d("FragmentManager", T.toString());
        }
        Fragment mVar = this.f25932c;
        if (!mVar.f26001W) {
            this.f25930a.m1098h(mVar, mVar.f26007b, false);
            final Fragment mVar2 = this.f25932c;
            Bundle bundle = mVar2.f26007b;
            mVar2.f26027t.m1069W();
            mVar2.f26005a = 1;
            mVar2.f25992D = false;
            mVar2.f26003Y.mo9812a(new LifecycleEventObserver() { // from class: androidx.fragment.app.Fragment$5
                @Override // tencent.p052b1.LifecycleEventObserver
                public void onStateChanged(LifecycleOwner gVar, Lifecycle.EnumC0983a aVar) {
                    View view;
                    if (aVar == Lifecycle.EnumC0983a.ON_STOP && (view = Fragment.this.f25994P) != null) {
                        view.cancelPendingInputEvents();
                    }
                }
            });
            mVar2.f26008b0.m7953a(bundle);
            mVar2.mo491f0(bundle);
            mVar2.f26001W = true;
            if (mVar2.f25992D) {
                mVar2.f26003Y.m9808e(Lifecycle.EnumC0983a.ON_CREATE);
                FragmentLifecycleCallbacksDispatcher a0Var = this.f25930a;
                Fragment mVar3 = this.f25932c;
                a0Var.m1103c(mVar3, mVar3.f26007b, false);
                return;
            }
            throw new SuperNotCalledException(outline.m3663C("Fragment ", mVar2, " did not call through to super.onCreate()"));
        }
        Bundle bundle2 = mVar.f26007b;
        if (!(bundle2 == null || (parcelable = bundle2.getParcelable("android:support:fragments")) == null)) {
            mVar.f26027t.m1062b0(parcelable);
            mVar.f26027t.m1041m();
        }
        this.f25932c.f26005a = 1;
    }

    /* renamed from: f */
    public void m1003f() {
        String str;
        if (!this.f25932c.f26020m) {
            if (FragmentManager.m1076P(3)) {
                StringBuilder T = outline.m3646T("moveto CREATE_VIEW: ");
                T.append(this.f25932c);
                Log.d("FragmentManager", T.toString());
            }
            Fragment mVar = this.f25932c;
            LayoutInflater H0 = mVar.m956H0(mVar.f26007b);
            ViewGroup viewGroup = null;
            Fragment mVar2 = this.f25932c;
            ViewGroup viewGroup2 = mVar2.f25993O;
            if (viewGroup2 != null) {
                viewGroup = viewGroup2;
            } else {
                int i = mVar2.f26030w;
                if (i != 0) {
                    if (i != -1) {
                        viewGroup = (ViewGroup) mVar2.f26025r.f25859r.mo843b(i);
                        if (viewGroup == null) {
                            Fragment mVar3 = this.f25932c;
                            if (!mVar3.f26022o) {
                                try {
                                    str = mVar3.m939Q().getResourceName(this.f25932c.f26030w);
                                } catch (Resources.NotFoundException unused) {
                                    str = IjkMediaMeta.IJKM_VAL_TYPE__UNKNOWN;
                                }
                                StringBuilder T2 = outline.m3646T("No view found for id 0x");
                                T2.append(Integer.toHexString(this.f25932c.f26030w));
                                T2.append(" (");
                                T2.append(str);
                                T2.append(") for fragment ");
                                T2.append(this.f25932c);
                                throw new IllegalArgumentException(T2.toString());
                            }
                        }
                    } else {
                        StringBuilder T3 = outline.m3646T("Cannot create fragment ");
                        T3.append(this.f25932c);
                        T3.append(" for a container view with no id");
                        throw new IllegalArgumentException(T3.toString());
                    }
                }
            }
            Fragment mVar4 = this.f25932c;
            mVar4.f25993O = viewGroup;
            mVar4.mo960F0(H0, viewGroup, mVar4.f26007b);
            View view = this.f25932c.f25994P;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                Fragment mVar5 = this.f25932c;
                mVar5.f25994P.setTag(R.id.fragment_container_view_tag, mVar5);
                if (viewGroup != null) {
                    m1007b();
                }
                Fragment mVar6 = this.f25932c;
                if (mVar6.f26032y) {
                    mVar6.f25994P.setVisibility(8);
                }
                View view2 = this.f25932c.f25994P;
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                if (view2.isAttachedToWindow()) {
                    this.f25932c.f25994P.requestApplyInsets();
                } else {
                    View view3 = this.f25932c.f25994P;
                    view3.addOnAttachStateChangeListener(new View$OnAttachStateChangeListenerC6881a(this, view3));
                }
                Fragment mVar7 = this.f25932c;
                mVar7.mo95D0(mVar7.f25994P, mVar7.f26007b);
                mVar7.f26027t.m1031w(2);
                FragmentLifecycleCallbacksDispatcher a0Var = this.f25930a;
                Fragment mVar8 = this.f25932c;
                a0Var.m1093m(mVar8, mVar8.f25994P, mVar8.f26007b, false);
                int visibility = this.f25932c.f25994P.getVisibility();
                this.f25932c.m900x().f26047n = this.f25932c.f25994P.getAlpha();
                Fragment mVar9 = this.f25932c;
                if (mVar9.f25993O != null && visibility == 0) {
                    View findFocus = mVar9.f25994P.findFocus();
                    if (findFocus != null) {
                        this.f25932c.m900x().f26048o = findFocus;
                        if (FragmentManager.m1076P(2)) {
                            Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + this.f25932c);
                        }
                    }
                    this.f25932c.f25994P.setAlpha(0.0f);
                }
            }
            this.f25932c.f26005a = 2;
        }
    }

    /* renamed from: g */
    public void m1002g() {
        Fragment d;
        if (FragmentManager.m1076P(3)) {
            StringBuilder T = outline.m3646T("movefrom CREATED: ");
            T.append(this.f25932c);
            Log.d("FragmentManager", T.toString());
        }
        Fragment mVar = this.f25932c;
        boolean z = true;
        boolean z2 = mVar.f26019l && !mVar.m927W();
        if (z2 || this.f25931b.f25941c.m1010c(this.f25932c)) {
            FragmentHostCallback<?> yVar = this.f25932c.f26026s;
            if (yVar instanceof ViewModelStoreOwner) {
                z = this.f25931b.f25941c.f25905f;
            } else {
                Context context = yVar.f26165b;
                if (context instanceof Activity) {
                    z = true ^ ((Activity) context).isChangingConfigurations();
                }
            }
            if (z2 || z) {
                FragmentManagerViewModel e0Var = this.f25931b.f25941c;
                Fragment mVar2 = this.f25932c;
                Objects.requireNonNull(e0Var);
                if (FragmentManager.m1076P(3)) {
                    Log.d("FragmentManager", "Clearing non-config state for " + mVar2);
                }
                FragmentManagerViewModel e0Var2 = e0Var.f25902c.get(mVar2.f26012e);
                if (e0Var2 != null) {
                    e0Var2.mo1012a();
                    e0Var.f25902c.remove(mVar2.f26012e);
                }
                ViewModelStore tVar = e0Var.f25903d.get(mVar2.f26012e);
                if (tVar != null) {
                    tVar.m9795a();
                    e0Var.f25903d.remove(mVar2.f26012e);
                }
            }
            Fragment mVar3 = this.f25932c;
            mVar3.f26027t.m1039o();
            mVar3.f26003Y.m9808e(Lifecycle.EnumC0983a.ON_DESTROY);
            mVar3.f26005a = 0;
            mVar3.f25992D = false;
            mVar3.f26001W = false;
            mVar3.mo913k0();
            if (mVar3.f25992D) {
                this.f25930a.m1102d(this.f25932c, false);
                Iterator it = ((ArrayList) this.f25931b.m985f()).iterator();
                while (it.hasNext()) {
                    FragmentStateManager h0Var = (FragmentStateManager) it.next();
                    if (h0Var != null) {
                        Fragment mVar4 = h0Var.f25932c;
                        if (this.f25932c.f26012e.equals(mVar4.f26015h)) {
                            mVar4.f26014g = this.f25932c;
                            mVar4.f26015h = null;
                        }
                    }
                }
                Fragment mVar5 = this.f25932c;
                String str = mVar5.f26015h;
                if (str != null) {
                    mVar5.f26014g = this.f25931b.m987d(str);
                }
                this.f25931b.m980k(this);
                return;
            }
            throw new SuperNotCalledException(outline.m3663C("Fragment ", mVar3, " did not call through to super.onDestroy()"));
        }
        String str2 = this.f25932c.f26015h;
        if (!(str2 == null || (d = this.f25931b.m987d(str2)) == null || !d.f25989A)) {
            this.f25932c.f26014g = d;
        }
        this.f25932c.f26005a = 0;
    }

    /* renamed from: h */
    public void m1001h() {
        View view;
        if (FragmentManager.m1076P(3)) {
            StringBuilder T = outline.m3646T("movefrom CREATE_VIEW: ");
            T.append(this.f25932c);
            Log.d("FragmentManager", T.toString());
        }
        Fragment mVar = this.f25932c;
        ViewGroup viewGroup = mVar.f25993O;
        if (!(viewGroup == null || (view = mVar.f25994P) == null)) {
            viewGroup.removeView(view);
        }
        this.f25932c.m958G0();
        this.f25930a.m1092n(this.f25932c, false);
        Fragment mVar2 = this.f25932c;
        mVar2.f25993O = null;
        mVar2.f25994P = null;
        mVar2.f26004Z = null;
        mVar2.f26006a0.mo9555g(null);
        this.f25932c.f26021n = false;
    }

    /* renamed from: i */
    public void m1000i() {
        if (FragmentManager.m1076P(3)) {
            StringBuilder T = outline.m3646T("movefrom ATTACHED: ");
            T.append(this.f25932c);
            Log.d("FragmentManager", T.toString());
        }
        Fragment mVar = this.f25932c;
        mVar.f26005a = -1;
        mVar.f25992D = false;
        mVar.mo912m0();
        mVar.f26000V = null;
        if (mVar.f25992D) {
            FragmentManager b0Var = mVar.f26027t;
            if (!b0Var.f25834D) {
                b0Var.m1039o();
                mVar.f26027t = new FragmentManagerImpl();
            }
            this.f25930a.m1101e(this.f25932c, false);
            Fragment mVar2 = this.f25932c;
            mVar2.f26005a = -1;
            mVar2.f26026s = null;
            mVar2.f26028u = null;
            mVar2.f26025r = null;
            if ((mVar2.f26019l && !mVar2.m927W()) || this.f25931b.f25941c.m1010c(this.f25932c)) {
                if (FragmentManager.m1076P(3)) {
                    StringBuilder T2 = outline.m3646T("initState called for fragment: ");
                    T2.append(this.f25932c);
                    Log.d("FragmentManager", T2.toString());
                }
                Fragment mVar3 = this.f25932c;
                Objects.requireNonNull(mVar3);
                mVar3.f26003Y = new LifecycleRegistry(mVar3);
                mVar3.f26008b0 = new SavedStateRegistryController(mVar3);
                mVar3.f26012e = UUID.randomUUID().toString();
                mVar3.f26018k = false;
                mVar3.f26019l = false;
                mVar3.f26020m = false;
                mVar3.f26021n = false;
                mVar3.f26022o = false;
                mVar3.f26024q = 0;
                mVar3.f26025r = null;
                mVar3.f26027t = new FragmentManagerImpl();
                mVar3.f26026s = null;
                mVar3.f26029v = 0;
                mVar3.f26030w = 0;
                mVar3.f26031x = null;
                mVar3.f26032y = false;
                mVar3.f26033z = false;
                return;
            }
            return;
        }
        throw new SuperNotCalledException(outline.m3663C("Fragment ", mVar, " did not call through to super.onDetach()"));
    }

    /* renamed from: j */
    public void m999j() {
        Fragment mVar = this.f25932c;
        if (mVar.f26020m && mVar.f26021n && !mVar.f26023p) {
            if (FragmentManager.m1076P(3)) {
                StringBuilder T = outline.m3646T("moveto CREATE_VIEW: ");
                T.append(this.f25932c);
                Log.d("FragmentManager", T.toString());
            }
            Fragment mVar2 = this.f25932c;
            mVar2.mo960F0(mVar2.m956H0(mVar2.f26007b), null, this.f25932c.f26007b);
            View view = this.f25932c.f25994P;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                Fragment mVar3 = this.f25932c;
                mVar3.f25994P.setTag(R.id.fragment_container_view_tag, mVar3);
                Fragment mVar4 = this.f25932c;
                if (mVar4.f26032y) {
                    mVar4.f25994P.setVisibility(8);
                }
                Fragment mVar5 = this.f25932c;
                mVar5.mo95D0(mVar5.f25994P, mVar5.f26007b);
                mVar5.f26027t.m1031w(2);
                FragmentLifecycleCallbacksDispatcher a0Var = this.f25930a;
                Fragment mVar6 = this.f25932c;
                a0Var.m1093m(mVar6, mVar6.f25994P, mVar6.f26007b, false);
                this.f25932c.f26005a = 2;
            }
        }
    }

    /* renamed from: k */
    public void m998k() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        SpecialEffectsController.C6925d.EnumC6927b bVar = SpecialEffectsController.C6925d.EnumC6927b.NONE;
        if (!this.f25933d) {
            try {
                this.f25933d = true;
                while (true) {
                    int d = m1005d();
                    Fragment mVar = this.f25932c;
                    int i = mVar.f26005a;
                    if (d == i) {
                        if (mVar.f25998T) {
                            if (!(mVar.f25994P == null || (viewGroup = mVar.f25993O) == null)) {
                                SpecialEffectsController g = SpecialEffectsController.m825g(viewGroup, mVar.m949L().m1078N());
                                if (this.f25932c.f26032y) {
                                    Objects.requireNonNull(g);
                                    if (FragmentManager.m1076P(2)) {
                                        Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + this.f25932c);
                                    }
                                    g.m831a(SpecialEffectsController.C6925d.EnumC6928c.GONE, bVar, this);
                                } else {
                                    Objects.requireNonNull(g);
                                    if (FragmentManager.m1076P(2)) {
                                        Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + this.f25932c);
                                    }
                                    g.m831a(SpecialEffectsController.C6925d.EnumC6928c.VISIBLE, bVar, this);
                                }
                            }
                            Fragment mVar2 = this.f25932c;
                            FragmentManager b0Var = mVar2.f26025r;
                            if (b0Var != null && mVar2.f26018k && b0Var.m1075Q(mVar2)) {
                                b0Var.f25831A = true;
                            }
                            Fragment mVar3 = this.f25932c;
                            mVar3.f25998T = false;
                            mVar3.m910o0();
                        }
                        return;
                    } else if (d > i) {
                        switch (i + 1) {
                            case 0:
                                m1006c();
                                continue;
                            case 1:
                                m1004e();
                                continue;
                            case 2:
                                m999j();
                                m1003f();
                                continue;
                            case 3:
                                m1008a();
                                continue;
                            case 4:
                                if (!(mVar.f25994P == null || (viewGroup2 = mVar.f25993O) == null)) {
                                    SpecialEffectsController g2 = SpecialEffectsController.m825g(viewGroup2, mVar.m949L().m1078N());
                                    SpecialEffectsController.C6925d.EnumC6928c b = SpecialEffectsController.C6925d.EnumC6928c.m816b(this.f25932c.f25994P.getVisibility());
                                    Objects.requireNonNull(g2);
                                    if (FragmentManager.m1076P(2)) {
                                        Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + this.f25932c);
                                    }
                                    g2.m831a(b, SpecialEffectsController.C6925d.EnumC6927b.ADDING, this);
                                }
                                this.f25932c.f26005a = 4;
                                continue;
                            case 5:
                                m992q();
                                continue;
                            case 6:
                                mVar.f26005a = 6;
                                continue;
                            case 7:
                                m995n();
                                continue;
                            default:
                                continue;
                        }
                    } else {
                        switch (i - 1) {
                            case -1:
                                m1000i();
                                continue;
                            case 0:
                                m1002g();
                                continue;
                            case 1:
                                m1001h();
                                this.f25932c.f26005a = 1;
                                continue;
                            case 2:
                                mVar.f26021n = false;
                                mVar.f26005a = 2;
                                continue;
                            case 3:
                                if (FragmentManager.m1076P(3)) {
                                    Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + this.f25932c);
                                }
                                Fragment mVar4 = this.f25932c;
                                if (mVar4.f25994P != null && mVar4.f26009c == null) {
                                    m993p();
                                }
                                Fragment mVar5 = this.f25932c;
                                if (!(mVar5.f25994P == null || (viewGroup3 = mVar5.f25993O) == null)) {
                                    SpecialEffectsController g3 = SpecialEffectsController.m825g(viewGroup3, mVar5.m949L().m1078N());
                                    Objects.requireNonNull(g3);
                                    if (FragmentManager.m1076P(2)) {
                                        Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + this.f25932c);
                                    }
                                    g3.m831a(SpecialEffectsController.C6925d.EnumC6928c.REMOVED, SpecialEffectsController.C6925d.EnumC6927b.REMOVING, this);
                                }
                                this.f25932c.f26005a = 3;
                                continue;
                            case 4:
                                m991r();
                                continue;
                            case 5:
                                mVar.f26005a = 5;
                                continue;
                            case 6:
                                m997l();
                                continue;
                            default:
                                continue;
                        }
                    }
                }
            } finally {
                this.f25933d = false;
            }
        } else if (FragmentManager.m1076P(2)) {
            StringBuilder T = outline.m3646T("Ignoring re-entrant call to moveToExpectedState() for ");
            T.append(this.f25932c);
            Log.v("FragmentManager", T.toString());
        }
    }

    /* renamed from: l */
    public void m997l() {
        if (FragmentManager.m1076P(3)) {
            StringBuilder T = outline.m3646T("movefrom RESUMED: ");
            T.append(this.f25932c);
            Log.d("FragmentManager", T.toString());
        }
        Fragment mVar = this.f25932c;
        mVar.f26027t.m1031w(5);
        if (mVar.f25994P != null) {
            mVar.f26004Z.m841a(Lifecycle.EnumC0983a.ON_PAUSE);
        }
        mVar.f26003Y.m9808e(Lifecycle.EnumC0983a.ON_PAUSE);
        mVar.f26005a = 6;
        mVar.f25992D = false;
        mVar.mo38u0();
        if (mVar.f25992D) {
            this.f25930a.m1100f(this.f25932c, false);
            return;
        }
        throw new SuperNotCalledException(outline.m3663C("Fragment ", mVar, " did not call through to super.onPause()"));
    }

    /* renamed from: m */
    public void m996m(ClassLoader classLoader) {
        Bundle bundle = this.f25932c.f26007b;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            Fragment mVar = this.f25932c;
            mVar.f26009c = mVar.f26007b.getSparseParcelableArray("android:view_state");
            Fragment mVar2 = this.f25932c;
            mVar2.f26011d = mVar2.f26007b.getBundle("android:view_registry_state");
            Fragment mVar3 = this.f25932c;
            mVar3.f26015h = mVar3.f26007b.getString("android:target_state");
            Fragment mVar4 = this.f25932c;
            if (mVar4.f26015h != null) {
                mVar4.f26016i = mVar4.f26007b.getInt("android:target_req_state", 0);
            }
            Fragment mVar5 = this.f25932c;
            Objects.requireNonNull(mVar5);
            mVar5.f25996R = mVar5.f26007b.getBoolean("android:user_visible_hint", true);
            Fragment mVar6 = this.f25932c;
            if (!mVar6.f25996R) {
                mVar6.f25995Q = true;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0045  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m995n() {
        /*
            Method dump skipped, instructions count: 229
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p768y0.FragmentStateManager.m995n():void");
    }

    /* renamed from: o */
    public final Bundle m994o() {
        Bundle bundle = new Bundle();
        Fragment mVar = this.f25932c;
        mVar.mo969A0(bundle);
        mVar.f26008b0.m7952b(bundle);
        Parcelable c0 = mVar.f26027t.m1060c0();
        if (c0 != null) {
            bundle.putParcelable("android:support:fragments", c0);
        }
        this.f25930a.m1096j(this.f25932c, bundle, false);
        if (bundle.isEmpty()) {
            bundle = null;
        }
        if (this.f25932c.f25994P != null) {
            m993p();
        }
        if (this.f25932c.f26009c != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putSparseParcelableArray("android:view_state", this.f25932c.f26009c);
        }
        if (this.f25932c.f26011d != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBundle("android:view_registry_state", this.f25932c.f26011d);
        }
        if (!this.f25932c.f25996R) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android:user_visible_hint", this.f25932c.f25996R);
        }
        return bundle;
    }

    /* renamed from: p */
    public void m993p() {
        if (this.f25932c.f25994P != null) {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.f25932c.f25994P.saveHierarchyState(sparseArray);
            if (sparseArray.size() > 0) {
                this.f25932c.f26009c = sparseArray;
            }
            Bundle bundle = new Bundle();
            this.f25932c.f26004Z.f26135c.m7952b(bundle);
            if (!bundle.isEmpty()) {
                this.f25932c.f26011d = bundle;
            }
        }
    }

    /* renamed from: q */
    public void m992q() {
        if (FragmentManager.m1076P(3)) {
            StringBuilder T = outline.m3646T("moveto STARTED: ");
            T.append(this.f25932c);
            Log.d("FragmentManager", T.toString());
        }
        Fragment mVar = this.f25932c;
        mVar.f26027t.m1069W();
        mVar.f26027t.m1089C(true);
        mVar.f26005a = 5;
        mVar.f25992D = false;
        mVar.mo967B0();
        if (mVar.f25992D) {
            LifecycleRegistry hVar = mVar.f26003Y;
            Lifecycle.EnumC0983a aVar = Lifecycle.EnumC0983a.ON_START;
            hVar.m9808e(aVar);
            if (mVar.f25994P != null) {
                mVar.f26004Z.m841a(aVar);
            }
            FragmentManager b0Var = mVar.f26027t;
            b0Var.f25832B = false;
            b0Var.f25833C = false;
            b0Var.f25840J.f25906g = false;
            b0Var.m1031w(5);
            this.f25930a.m1095k(this.f25932c, false);
            return;
        }
        throw new SuperNotCalledException(outline.m3663C("Fragment ", mVar, " did not call through to super.onStart()"));
    }

    /* renamed from: r */
    public void m991r() {
        if (FragmentManager.m1076P(3)) {
            StringBuilder T = outline.m3646T("movefrom STARTED: ");
            T.append(this.f25932c);
            Log.d("FragmentManager", T.toString());
        }
        Fragment mVar = this.f25932c;
        FragmentManager b0Var = mVar.f26027t;
        b0Var.f25833C = true;
        b0Var.f25840J.f25906g = true;
        b0Var.m1031w(4);
        if (mVar.f25994P != null) {
            mVar.f26004Z.m841a(Lifecycle.EnumC0983a.ON_STOP);
        }
        mVar.f26003Y.m9808e(Lifecycle.EnumC0983a.ON_STOP);
        mVar.f26005a = 4;
        mVar.f25992D = false;
        mVar.mo965C0();
        if (mVar.f25992D) {
            this.f25930a.m1094l(this.f25932c, false);
            return;
        }
        throw new SuperNotCalledException(outline.m3663C("Fragment ", mVar, " did not call through to super.onStop()"));
    }

    public FragmentStateManager(FragmentLifecycleCallbacksDispatcher a0Var, FragmentStore i0Var, ClassLoader classLoader, FragmentFactory xVar, FragmentState g0Var) {
        this.f25930a = a0Var;
        this.f25931b = i0Var;
        Fragment a = xVar.mo834a(classLoader, g0Var.f25913a);
        this.f25932c = a;
        Bundle bundle = g0Var.f25922j;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        a.m936R0(g0Var.f25922j);
        a.f26012e = g0Var.f25914b;
        a.f26020m = g0Var.f25915c;
        a.f26022o = true;
        a.f26029v = g0Var.f25916d;
        a.f26030w = g0Var.f25917e;
        a.f26031x = g0Var.f25918f;
        a.f25989A = g0Var.f25919g;
        a.f26019l = g0Var.f25920h;
        a.f26033z = g0Var.f25921i;
        a.f26032y = g0Var.f25923k;
        a.f26002X = Lifecycle.EnumC0984b.values()[g0Var.f25924l];
        Bundle bundle2 = g0Var.f25925m;
        if (bundle2 != null) {
            a.f26007b = bundle2;
        } else {
            a.f26007b = new Bundle();
        }
        if (FragmentManager.m1076P(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + a);
        }
    }

    public FragmentStateManager(FragmentLifecycleCallbacksDispatcher a0Var, FragmentStore i0Var, Fragment mVar, FragmentState g0Var) {
        this.f25930a = a0Var;
        this.f25931b = i0Var;
        this.f25932c = mVar;
        mVar.f26009c = null;
        mVar.f26011d = null;
        mVar.f26024q = 0;
        mVar.f26021n = false;
        mVar.f26018k = false;
        Fragment mVar2 = mVar.f26014g;
        mVar.f26015h = mVar2 != null ? mVar2.f26012e : null;
        mVar.f26014g = null;
        Bundle bundle = g0Var.f25925m;
        if (bundle != null) {
            mVar.f26007b = bundle;
        } else {
            mVar.f26007b = new Bundle();
        }
    }
}
