package p421f.p435x;

import p421f.p422a0.AbstractC7085b;
import p421f.p435x.p437c.AbstractC7252d;
import p421f.p435x.p437c.C7261l;

/* renamed from: f.x.a */
/* loaded from: classes2.dex */
public final class C7224a {
    /* renamed from: a */
    public static final <T> Class<T> m1883a(AbstractC7085b<T> abstractC7085b) {
        C7261l.m1863e(abstractC7085b, "$this$javaObjectType");
        Class<T> cls = (Class<T>) ((AbstractC7252d) abstractC7085b).mo1850a();
        if (!cls.isPrimitive()) {
            return cls;
        }
        String name = cls.getName();
        switch (name.hashCode()) {
            case -1325958191:
                return name.equals("double") ? Double.class : cls;
            case 104431:
                return name.equals("int") ? Integer.class : cls;
            case 3039496:
                return name.equals("byte") ? Byte.class : cls;
            case 3052374:
                return name.equals("char") ? Character.class : cls;
            case 3327612:
                return name.equals("long") ? Long.class : cls;
            case 3625364:
                return name.equals("void") ? Void.class : cls;
            case 64711720:
                return name.equals("boolean") ? Boolean.class : cls;
            case 97526364:
                return name.equals("float") ? Float.class : cls;
            case 109413500:
                return name.equals("short") ? Short.class : cls;
            default:
                return cls;
        }
    }
}
