package kotlin.jvm.internal;

import com.swift.sandhook.annotation.MethodReflectParams;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.Tuples;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsJVM;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmClassMapping;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function10;
import kotlin.jvm.functions.Function11;
import kotlin.jvm.functions.Function12;
import kotlin.jvm.functions.Function13;
import kotlin.jvm.functions.Function14;
import kotlin.jvm.functions.Function15;
import kotlin.jvm.functions.Function16;
import kotlin.jvm.functions.Function17;
import kotlin.jvm.functions.Function18;
import kotlin.jvm.functions.Function19;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function20;
import kotlin.jvm.functions.Function21;
import kotlin.jvm.functions.Function22;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.functions.Function9;
import kotlin.jvm.functions.Functions;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ClassReference.kt */
/* loaded from: classes.dex */
public final class ClassReference implements KClass<Object>, ClassBasedDeclarationContainer {

    /* renamed from: a */
    public static final Map<Class<? extends Function<?>>, Integer> f40556a;

    /* renamed from: b */
    public static final HashMap<String, String> f40557b;

    /* renamed from: c */
    public static final HashMap<String, String> f40558c;

    /* renamed from: d */
    public static final HashMap<String, String> f40559d;

    /* renamed from: e */
    public static final Map<String, String> f40560e;
    @NotNull

    /* renamed from: f */
    public static final Companion f40561f = new Companion(null);
    @NotNull

    /* renamed from: g */
    public final Class<?> f40562g;

    /* compiled from: ClassReference.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        int i = 0;
        List b = CollectionsKt__CollectionsKt.m4207b(Functions.class, Function1.class, Function2.class, Function3.class, Function4.class, Function5.class, Function6.class, Function7.class, Function8.class, Function9.class, Function10.class, Function11.class, Function12.class, Function13.class, Function14.class, Function15.class, Function16.class, Function17.class, Function18.class, Function19.class, Function20.class, Function21.class, Function22.class);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.m4204a(b, 10));
        for (Object obj : b) {
            i++;
            if (i >= 0) {
                arrayList.add(TuplesKt.m4405a((Class) obj, Integer.valueOf(i)));
            } else {
                CollectionsKt__CollectionsKt.m4206c();
                throw null;
            }
        }
        f40556a = MapsKt__MapsKt.m4156a(arrayList);
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put(MethodReflectParams.BOOLEAN, "kotlin.Boolean");
        hashMap.put(MethodReflectParams.CHAR, "kotlin.Char");
        hashMap.put(MethodReflectParams.BYTE, "kotlin.Byte");
        hashMap.put(MethodReflectParams.SHORT, "kotlin.Short");
        hashMap.put(MethodReflectParams.INT, "kotlin.Int");
        hashMap.put(MethodReflectParams.FLOAT, "kotlin.Float");
        hashMap.put(MethodReflectParams.LONG, "kotlin.Long");
        hashMap.put(MethodReflectParams.DOUBLE, "kotlin.Double");
        f40557b = hashMap;
        HashMap<String, String> hashMap2 = new HashMap<>();
        hashMap2.put("java.lang.Boolean", "kotlin.Boolean");
        hashMap2.put("java.lang.Character", "kotlin.Char");
        hashMap2.put("java.lang.Byte", "kotlin.Byte");
        hashMap2.put("java.lang.Short", "kotlin.Short");
        hashMap2.put("java.lang.Integer", "kotlin.Int");
        hashMap2.put("java.lang.Float", "kotlin.Float");
        hashMap2.put("java.lang.Long", "kotlin.Long");
        hashMap2.put("java.lang.Double", "kotlin.Double");
        f40558c = hashMap2;
        HashMap<String, String> hashMap3 = new HashMap<>();
        hashMap3.put("java.lang.Object", "kotlin.Any");
        hashMap3.put("java.lang.String", "kotlin.String");
        hashMap3.put("java.lang.CharSequence", "kotlin.CharSequence");
        hashMap3.put("java.lang.Throwable", "kotlin.Throwable");
        hashMap3.put("java.lang.Cloneable", "kotlin.Cloneable");
        hashMap3.put("java.lang.Number", "kotlin.Number");
        hashMap3.put("java.lang.Comparable", "kotlin.Comparable");
        hashMap3.put("java.lang.Enum", "kotlin.Enum");
        hashMap3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        hashMap3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        hashMap3.put("java.util.Iterator", "kotlin.collections.Iterator");
        hashMap3.put("java.util.Collection", "kotlin.collections.Collection");
        hashMap3.put("java.util.List", "kotlin.collections.List");
        hashMap3.put("java.util.Set", "kotlin.collections.Set");
        hashMap3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        hashMap3.put("java.util.Map", "kotlin.collections.Map");
        hashMap3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        hashMap3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        hashMap3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        hashMap3.putAll(f40557b);
        hashMap3.putAll(f40558c);
        Collection<String> values = f40557b.values();
        Intrinsics.m3926b(values, "primitiveFqNames.values");
        for (String kotlinName : values) {
            StringBuilder sb = new StringBuilder();
            sb.append("kotlin.jvm.internal.");
            Intrinsics.m3926b(kotlinName, "kotlinName");
            sb.append(StringsKt__StringsKt.m3684a(kotlinName, '.', (String) null, 2, (Object) null));
            sb.append("CompanionObject");
            Tuples a = TuplesKt.m4405a(sb.toString(), kotlinName + ".Companion");
            hashMap3.put(a.m4420d(), a.m4419e());
        }
        for (Map.Entry<Class<? extends Function<?>>, Integer> entry : f40556a.entrySet()) {
            int intValue = entry.getValue().intValue();
            hashMap3.put(entry.getKey().getName(), "kotlin.Function" + intValue);
        }
        f40559d = hashMap3;
        HashMap<String, String> hashMap4 = f40559d;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsJVM.m4160a(hashMap4.size()));
        Iterator<T> it = hashMap4.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it.next();
            linkedHashMap.put(entry2.getKey(), StringsKt__StringsKt.m3684a((String) entry2.getValue(), '.', (String) null, 2, (Object) null));
        }
        f40560e = linkedHashMap;
    }

    public ClassReference(@NotNull Class<?> jClass) {
        Intrinsics.m3923c(jClass, "jClass");
        this.f40562g = jClass;
    }

    @Override // kotlin.jvm.internal.ClassBasedDeclarationContainer
    @NotNull
    /* renamed from: a */
    public Class<?> mo3913a() {
        return this.f40562g;
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof ClassReference) && Intrinsics.m3933a(JvmClassMapping.m3962b(this), JvmClassMapping.m3962b((KClass) obj));
    }

    public int hashCode() {
        return JvmClassMapping.m3962b(this).hashCode();
    }

    @NotNull
    public String toString() {
        return mo3913a().toString() + " (Kotlin reflection is not available)";
    }
}
