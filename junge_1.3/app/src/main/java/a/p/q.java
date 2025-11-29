package a.p;

import a.p.p;
import android.annotation.SuppressLint;
import b.a.a.a.a;
import java.util.HashMap;

@SuppressLint({"TypeParameterUnusedInFormals"})
/* loaded from: classes.dex */
public class q {

    /* renamed from: b  reason: collision with root package name */
    public static final HashMap<Class<?>, String> f1223b = new HashMap<>();

    /* renamed from: a  reason: collision with root package name */
    public final HashMap<String, p<? extends i>> f1224a = new HashMap<>();

    public static String b(Class<? extends p> cls) {
        HashMap<Class<?>, String> hashMap = f1223b;
        String str = hashMap.get(cls);
        if (str == null) {
            p.b bVar = (p.b) cls.getAnnotation(p.b.class);
            str = bVar != null ? bVar.value() : null;
            if (d(str)) {
                hashMap.put(cls, str);
            } else {
                StringBuilder i = a.i("No @Navigator.Name annotation found for ");
                i.append(cls.getSimpleName());
                throw new IllegalArgumentException(i.toString());
            }
        }
        return str;
    }

    public static boolean d(String str) {
        return str != null && !str.isEmpty();
    }

    public final p<? extends i> a(p<? extends i> pVar) {
        String b2 = b(pVar.getClass());
        if (d(b2)) {
            return this.f1224a.put(b2, pVar);
        }
        throw new IllegalArgumentException("navigator name cannot be an empty string");
    }

    public <T extends p<?>> T c(String str) {
        if (d(str)) {
            p<? extends i> pVar = this.f1224a.get(str);
            if (pVar != null) {
                return pVar;
            }
            throw new IllegalStateException(a.f("Could not find Navigator with name \"", str, "\". You must call NavController.addNavigator() for each navigation type."));
        }
        throw new IllegalArgumentException("navigator name cannot be an empty string");
    }
}
