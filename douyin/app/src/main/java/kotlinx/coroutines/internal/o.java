package kotlinx.coroutines.internal;

import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlinx.coroutines.o2;
import org.jetbrains.annotations.NotNull;

/* compiled from: MainDispatchers.kt */
/* loaded from: classes2.dex */
public final class o {

    /* renamed from: a  reason: collision with root package name */
    private static final boolean f10197a = c0.a("kotlinx.coroutines.fast.service.loader", true);
    @JvmField
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final o2 f10198b;

    /* renamed from: c  reason: collision with root package name */
    public static final o f10199c;

    static {
        o oVar = new o();
        f10199c = oVar;
        f10198b = oVar.a();
    }

    private o() {
    }

    private final o2 a() {
        List list;
        Object obj;
        o2 a2;
        Sequence asSequence;
        try {
            if (f10197a) {
                h hVar = h.f10169b;
                ClassLoader classLoader = MainDispatcherFactory.class.getClassLoader();
                Intrinsics.checkExpressionValueIsNotNull(classLoader, "clz.classLoader");
                list = hVar.a(MainDispatcherFactory.class, classLoader);
            } else {
                Iterator it = ServiceLoader.load(MainDispatcherFactory.class, MainDispatcherFactory.class.getClassLoader()).iterator();
                Intrinsics.checkExpressionValueIsNotNull(it, "ServiceLoader.load(\n    …             ).iterator()");
                asSequence = SequencesKt__SequencesKt.asSequence(it);
                list = SequencesKt___SequencesKt.toList(asSequence);
            }
            Iterator it2 = list.iterator();
            if (!it2.hasNext()) {
                obj = null;
            } else {
                obj = it2.next();
                if (it2.hasNext()) {
                    int loadPriority = ((MainDispatcherFactory) obj).getLoadPriority();
                    do {
                        Object next = it2.next();
                        int loadPriority2 = ((MainDispatcherFactory) next).getLoadPriority();
                        if (loadPriority < loadPriority2) {
                            obj = next;
                            loadPriority = loadPriority2;
                        }
                    } while (it2.hasNext());
                }
            }
            MainDispatcherFactory mainDispatcherFactory = (MainDispatcherFactory) obj;
            return (mainDispatcherFactory == null || (a2 = p.a(mainDispatcherFactory, list)) == null) ? new q(null, null, 2, null) : a2;
        } catch (Throwable th) {
            return new q(th, null, 2, null);
        }
    }
}
