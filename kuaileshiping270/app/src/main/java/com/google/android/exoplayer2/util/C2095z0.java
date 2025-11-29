package com.google.android.exoplayer2.util;

import androidx.fragment.app.Fragment;
import java.util.HashMap;

/* renamed from: com.google.android.exoplayer2.util.z0 */
/* loaded from: classes3.dex */
public final class C2095z0 {
    public Fragment OooO00o;
    public final HashMap<String, Fragment> OooO0O0 = new HashMap<>();
    public static final OooO0O0 OooO0Oo = new OooO0O0(null);
    public static final AbstractC1615ls OooO0OO = C1687ns.OooO00o(EnumC1724os.SYNCHRONIZED, OooO00o.OooO0Oo);

    /* renamed from: com.google.android.exoplayer2.util.z0$OooO00o */
    /* loaded from: classes3.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC1618lv<C2095z0> {
        public static final OooO00o OooO0Oo = new OooO00o();

        public OooO00o() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final C2095z0 invoke() {
            return new C2095z0();
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.z0$OooO0O0 */
    /* loaded from: classes3.dex */
    public static final class OooO0O0 {
        public OooO0O0() {
        }

        public final C2095z0 OooO00o() {
            AbstractC1615ls lsVar = C2095z0.OooO0OO;
            OooO0O0 oooO0O0 = C2095z0.OooO0Oo;
            return (C2095z0) lsVar.getValue();
        }

        public /* synthetic */ OooO0O0(C1728ow owVar) {
            this();
        }
    }

    public final Fragment OooO0O0(Class<?> cls) {
        C1907tw.OooO0o0(cls, "clazz");
        String name = cls.getName();
        C1907tw.OooO0Oo(name, "clazz.name");
        if (this.OooO0O0.containsKey(name)) {
            Fragment fragment = this.OooO0O0.get(name);
            C1907tw.OooO0OO(fragment);
            this.OooO00o = fragment;
        } else {
            try {
                Object newInstance = Class.forName(name).newInstance();
                if (newInstance != null) {
                    this.OooO00o = (Fragment) newInstance;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.fragment.app.Fragment");
                }
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            } catch (IllegalAccessException e2) {
                e2.printStackTrace();
            } catch (InstantiationException e3) {
                e3.printStackTrace();
            }
        }
        HashMap<String, Fragment> hashMap = this.OooO0O0;
        Fragment fragment2 = this.OooO00o;
        if (fragment2 != null) {
            hashMap.put(name, fragment2);
            Fragment fragment3 = this.OooO00o;
            if (fragment3 != null) {
                return fragment3;
            }
            C1907tw.OooOo00("fragment");
            throw null;
        }
        C1907tw.OooOo00("fragment");
        throw null;
    }

    public final HashMap<String, Fragment> OooO0OO() {
        return this.OooO0O0;
    }
}
