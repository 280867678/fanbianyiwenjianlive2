package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.jv */
/* loaded from: classes5.dex */
public final class C1548jv {
    public static final <T> Class<T> OooO00o(AbstractC1656mx<T> mxVar) {
        C1907tw.OooO0o0(mxVar, "$this$java");
        Class<T> cls = (Class<T>) ((AbstractC1619lw) mxVar).OooO00o();
        if (cls != null) {
            return cls;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<T>");
    }

    public static final <T> Class<T> OooO0O0(AbstractC1656mx<T> mxVar) {
        C1907tw.OooO0o0(mxVar, "$this$javaObjectType");
        Class<T> cls = (Class<T>) ((AbstractC1619lw) mxVar).OooO00o();
        if (cls.isPrimitive()) {
            String name = cls.getName();
            if (name != null) {
                switch (name.hashCode()) {
                    case -1325958191:
                        if (name.equals("double")) {
                            cls = (Class<T>) Double.class;
                            break;
                        }
                        break;
                    case 104431:
                        if (name.equals("int")) {
                            cls = (Class<T>) Integer.class;
                            break;
                        }
                        break;
                    case 3039496:
                        if (name.equals("byte")) {
                            cls = (Class<T>) Byte.class;
                            break;
                        }
                        break;
                    case 3052374:
                        if (name.equals("char")) {
                            cls = (Class<T>) Character.class;
                            break;
                        }
                        break;
                    case 3327612:
                        if (name.equals("long")) {
                            cls = (Class<T>) Long.class;
                            break;
                        }
                        break;
                    case 3625364:
                        if (name.equals("void")) {
                            cls = (Class<T>) Void.class;
                            break;
                        }
                        break;
                    case 64711720:
                        if (name.equals("boolean")) {
                            cls = (Class<T>) Boolean.class;
                            break;
                        }
                        break;
                    case 97526364:
                        if (name.equals("float")) {
                            cls = (Class<T>) Float.class;
                            break;
                        }
                        break;
                    case 109413500:
                        if (name.equals("short")) {
                            cls = (Class<T>) Short.class;
                            break;
                        }
                        break;
                }
            }
            if (cls != null) {
                return cls;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<T>");
        } else if (cls != null) {
            return cls;
        } else {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<T>");
        }
    }

    public static final <T> AbstractC1656mx<T> OooO0OO(Class<T> cls) {
        C1907tw.OooO0o0(cls, "$this$kotlin");
        return C2016ww.OooO0O0(cls);
    }
}
