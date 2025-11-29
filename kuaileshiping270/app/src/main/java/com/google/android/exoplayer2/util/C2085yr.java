package com.google.android.exoplayer2.util;

import android.content.Intent;
import android.os.BaseBundle;
import android.os.Build;
import android.os.Bundle;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.util.yr */
/* loaded from: classes5.dex */
public final class C2085yr {
    public static final Class<? extends BaseBundle> OooO00o;
    public static final AbstractC1615ls OooO0O0;
    public static final AbstractC1615ls OooO0OO;
    public static final AbstractC1615ls OooO0Oo;
    public static final C2085yr OooO0o0 = new C2085yr();

    /* renamed from: com.google.android.exoplayer2.util.yr$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC1618lv<Field> {
        public static final OooO00o OooO0Oo = new OooO00o();

        public OooO00o() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final Field invoke() {
            Field declaredField = Intent.class.getDeclaredField("mExtras");
            C1907tw.OooO0O0(declaredField, "it");
            declaredField.setAccessible(true);
            return declaredField;
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.yr$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC1618lv<Field> {
        public static final OooO0O0 OooO0Oo = new OooO0O0();

        public OooO0O0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final Field invoke() {
            C2085yr yrVar = C2085yr.OooO0o0;
            try {
                Field declaredField = C2085yr.OooO00o.getDeclaredField("mMap");
                C1907tw.OooO0O0(declaredField, "it");
                declaredField.setAccessible(true);
                return declaredField;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.yr$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC1618lv<Method> {
        public static final OooO0OO OooO0Oo = new OooO0OO();

        public OooO0OO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final Method invoke() {
            C2085yr yrVar = C2085yr.OooO0o0;
            try {
                Method declaredMethod = C2085yr.OooO00o.getDeclaredMethod("unparcel", new Class[0]);
                C1907tw.OooO0O0(declaredMethod, "it");
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
    }

    static {
        OooO00o = Build.VERSION.SDK_INT >= 21 ? BaseBundle.class : Bundle.class;
        OooO0O0 = C1687ns.OooO0O0(OooO00o.OooO0Oo);
        OooO0OO = C1687ns.OooO0O0(OooO0O0.OooO0Oo);
        OooO0Oo = C1687ns.OooO0O0(OooO0OO.OooO0Oo);
    }

    public final Field OooO0O0() {
        return (Field) OooO0O0.getValue();
    }

    public final Field OooO0OO() {
        return (Field) OooO0OO.getValue();
    }

    public final Method OooO0Oo() {
        return (Method) OooO0Oo.getValue();
    }

    public final Map<String, Object> OooO0o0(Intent intent) {
        Object obj;
        Method OooO0Oo2;
        C1907tw.OooO0o(intent, "$this$internalMap");
        try {
            Field OooO0OO2 = OooO0o0.OooO0OO();
            if (OooO0OO2 != null) {
                Field OooO0O02 = OooO0o0.OooO0O0();
                Object obj2 = OooO0O02 != null ? OooO0O02.get(intent) : null;
                if (!(obj2 instanceof Bundle)) {
                    obj2 = null;
                }
                Bundle bundle = (Bundle) obj2;
                if (!(bundle == null || (OooO0Oo2 = OooO0o0.OooO0Oo()) == null)) {
                    OooO0Oo2.invoke(bundle, new Object[0]);
                }
                obj = OooO0OO2.get(bundle);
            } else {
                obj = null;
            }
            if (!(obj instanceof Map)) {
                obj = null;
            }
            return (Map) obj;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
