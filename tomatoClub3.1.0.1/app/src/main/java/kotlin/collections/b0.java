package kotlin.collections;

import java.util.Collections;
import java.util.Set;
import kotlin.jvm.internal.h;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SetsJVM.kt */
/* loaded from: classes2.dex */
public class b0 {
    public static final <T> Set<T> a(T t) {
        Set<T> singleton = Collections.singleton(t);
        h.a((Object) singleton, "java.util.Collections.singleton(element)");
        return singleton;
    }
}
