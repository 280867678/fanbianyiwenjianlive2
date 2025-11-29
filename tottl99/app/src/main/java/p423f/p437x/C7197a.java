package p423f.p437x;

import p423f.p424a0.AbstractC7058b;
import p423f.p437x.p439c.AbstractC7225d;
import p423f.p437x.p439c.C7234l;

/* renamed from: f.x.a */
/* loaded from: classes2.dex */
public final class C7197a {
    /* renamed from: a */
    public static final <T> Class<T> m30592a(AbstractC7058b<T> abstractC7058b) {
        C7234l.m30617e(abstractC7058b, "$this$javaObjectType");
        Class<T> cls = (Class<T>) ((AbstractC7225d) abstractC7058b).mo25020a();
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
