package kotlin.text;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsJVM;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges._Ranges;
import org.jetbrains.annotations.NotNull;

/* compiled from: CharDirectionality.kt */
/* loaded from: classes.dex */
final class CharDirectionality$Companion$directionalityMap$2 extends Lambda implements Functions<Map<Integer, ? extends CharDirectionality>> {

    /* renamed from: b */
    public static final CharDirectionality$Companion$directionalityMap$2 f40905b = new CharDirectionality$Companion$directionalityMap$2();

    public CharDirectionality$Companion$directionalityMap$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Functions
    @NotNull
    /* renamed from: c  reason: avoid collision after fix types in other method */
    public final Map<Integer, ? extends CharDirectionality> mo3658c() {
        CharDirectionality[] values = CharDirectionality.values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m3845a(MapsJVM.m4160a(values.length), 16));
        for (CharDirectionality charDirectionality : values) {
            linkedHashMap.put(Integer.valueOf(charDirectionality.m3741c()), charDirectionality);
        }
        return linkedHashMap;
    }
}
