package com;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.app.FragmentManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.fragment.app.FragmentActivity;
import arm.de;
import arm.he;
import arm.y0;
import java.util.HashMap;
import java.util.Map;

/* compiled from: ۢۢۖۢۢۢۖۢۖۢۖۖۖۖۖۢۢۢۖۖۢۢۢۢۖۖۖۢۖۢ */
/* renamed from: com.dI */
/* loaded from: classes6.dex */
public class C4369dI implements Handler.Callback {

    /* renamed from: f */
    public static final AbstractC4367dG f12812f = new C4368dH();

    /* renamed from: a */
    public volatile ComponentCallbacks2C11272po f12813a;

    /* renamed from: b */
    public final Map<FragmentManager, de> f12814b = new HashMap();

    /* renamed from: c */
    public final Map<y0, he> f12815c = new HashMap();

    /* renamed from: d */
    public final Handler f12816d;

    /* renamed from: e */
    public final AbstractC4367dG f12817e;

    public C4369dI(AbstractC4367dG dGVar) {
        new C4569eW();
        new C4569eW();
        new Bundle();
        this.f12817e = dGVar == null ? f12812f : dGVar;
        this.f12816d = new Handler(Looper.getMainLooper(), this);
    }

    /* renamed from: c */
    public static Activity m55996c(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return m55996c(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    /* renamed from: d */
    public static boolean m55995d(Context context) {
        Activity c = m55996c(context);
        return c == null || !c.isFinishing();
    }

    /* renamed from: a */
    public ComponentCallbacks2C11272po m56001a(Activity activity) {
        if (C12065tH.m31482b()) {
            return m55999a(activity.getApplicationContext());
        }
        if (!activity.isDestroyed()) {
            FragmentC3950cQ a = m56000a(activity.getFragmentManager(), (Fragment) null, m55995d(activity));
            ComponentCallbacks2C11272po poVar = a.f11628d;
            if (poVar != null) {
                return poVar;
            }
            ComponentCallbacks2C7966jp a2 = ComponentCallbacks2C7966jp.m43692a((Context) activity);
            AbstractC4367dG dGVar = this.f12817e;
            C8578oL oLVar = a.f11625a;
            AbstractC3948cO cOVar = a.f11626b;
            if (((C4368dH) dGVar) != null) {
                ComponentCallbacks2C11272po poVar2 = new ComponentCallbacks2C11272po(a2, oLVar, cOVar, activity);
                a.f11628d = poVar2;
                return poVar2;
            }
            throw null;
        }
        throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
    }

    /* renamed from: b */
    public final ComponentCallbacks2C11272po m55997b(Context context) {
        if (this.f12813a == null) {
            synchronized (this) {
                if (this.f12813a == null) {
                    ComponentCallbacks2C7966jp a = ComponentCallbacks2C7966jp.m43692a(context.getApplicationContext());
                    AbstractC4367dG dGVar = this.f12817e;
                    C11211pH pHVar = new C11211pH();
                    C12062tE tEVar = new C12062tE();
                    Context applicationContext = context.getApplicationContext();
                    if (((C4368dH) dGVar) != null) {
                        this.f12813a = new ComponentCallbacks2C11272po(a, pHVar, tEVar, applicationContext);
                    } else {
                        throw null;
                    }
                }
            }
        }
        return this.f12813a;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        Object obj;
        Map<y0, he> map;
        Object obj2;
        int i = message.what;
        he heVar = null;
        boolean z = true;
        if (i == 1) {
            obj2 = (FragmentManager) message.obj;
            map = this.f12814b;
        } else if (i != 2) {
            z = false;
            obj = null;
            if (z && heVar == null && Log.isLoggable("RMRetriever", 5)) {
                String str = "Failed to remove expected request manager fragment, manager: " + obj;
            }
            return z;
        } else {
            obj2 = (AbstractC11483sJ) message.obj;
            map = this.f12815c;
        }
        heVar = map.remove(obj2);
        obj = obj2;
        if (z) {
            String str2 = "Failed to remove expected request manager fragment, manager: " + obj;
        }
        return z;
    }

    /* renamed from: a */
    public ComponentCallbacks2C11272po m55999a(Context context) {
        if (context != null) {
            if (C12065tH.m31480c() && !(context instanceof Application)) {
                if (context instanceof FragmentActivity) {
                    FragmentActivity fragmentActivity = (FragmentActivity) context;
                    if (C12065tH.m31482b()) {
                        return m55999a(fragmentActivity.getApplicationContext());
                    }
                    if (!fragmentActivity.isDestroyed()) {
                        C4669fK a = m55998a(fragmentActivity.c.f38992a.f39230d, (ComponentCallbacksC4668fJ) null, m55995d(fragmentActivity));
                        ComponentCallbacks2C11272po poVar = a.f13623c0;
                        if (poVar != null) {
                            return poVar;
                        }
                        ComponentCallbacks2C7966jp a2 = ComponentCallbacks2C7966jp.m43692a((Context) fragmentActivity);
                        AbstractC4367dG dGVar = this.f12817e;
                        C8578oL oLVar = a.f13619Y;
                        AbstractC3948cO cOVar = a.f13620Z;
                        if (((C4368dH) dGVar) != null) {
                            ComponentCallbacks2C11272po poVar2 = new ComponentCallbacks2C11272po(a2, oLVar, cOVar, fragmentActivity);
                            a.f13623c0 = poVar2;
                            return poVar2;
                        }
                        throw null;
                    }
                    throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
                } else if (context instanceof Activity) {
                    return m56001a((Activity) context);
                } else {
                    if (context instanceof ContextWrapper) {
                        ContextWrapper contextWrapper = (ContextWrapper) context;
                        if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                            return m55999a(contextWrapper.getBaseContext());
                        }
                    }
                }
            }
            return m55997b(context);
        }
        throw new IllegalArgumentException("You cannot start a load on a null Context");
    }

    /* renamed from: a */
    public final FragmentC3950cQ m56000a(FragmentManager fragmentManager, Fragment fragment, boolean z) {
        de deVar = (FragmentC3950cQ) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (deVar == null && (deVar = (FragmentC3950cQ) this.f12814b.get(fragmentManager)) == null) {
            deVar = new FragmentC3950cQ();
            deVar.f11630f = fragment;
            if (!(fragment == null || fragment.getActivity() == null)) {
                deVar.m57218a(fragment.getActivity());
            }
            if (z) {
                deVar.f11625a.m42109b();
            }
            this.f12814b.put(fragmentManager, deVar);
            fragmentManager.beginTransaction().add((Fragment) deVar, "com.bumptech.glide.manager").commitAllowingStateLoss();
            this.f12816d.obtainMessage(1, fragmentManager).sendToTarget();
        }
        return deVar;
    }

    /* renamed from: a */
    public final C4669fK m55998a(AbstractC11483sJ sJVar, ComponentCallbacksC4668fJ fJVar, boolean z) {
        he heVar = (C4669fK) sJVar.mo25226a("com.bumptech.glide.manager");
        if (heVar == null && (heVar = (C4669fK) this.f12815c.get(sJVar)) == null) {
            heVar = new C4669fK();
            heVar.f13624d0 = fJVar;
            if (!(fJVar == null || fJVar.m55148g() == null)) {
                ComponentCallbacksC4668fJ fJVar2 = fJVar;
                while (true) {
                    ComponentCallbacksC4668fJ fJVar3 = fJVar2.f13615w;
                    if (fJVar3 == null) {
                        break;
                    }
                    fJVar2 = fJVar3;
                }
                LayoutInflater$Factory2C15815tp tpVar = fJVar2.f13610r;
                if (tpVar != null) {
                    heVar.m55136a(fJVar.m55148g(), tpVar);
                }
            }
            if (z) {
                heVar.f13619Y.m42109b();
            }
            this.f12815c.put(sJVar, heVar);
            C8094mK mKVar = new C8094mK((LayoutInflater$Factory2C15815tp) sJVar);
            mKVar.m43461a(0, heVar, "com.bumptech.glide.manager", 1);
            mKVar.m43456a(true);
            this.f12816d.obtainMessage(2, sJVar).sendToTarget();
        }
        return heVar;
    }
}
