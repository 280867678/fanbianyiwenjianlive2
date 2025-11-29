package kotlin.collections.builders;

import java.util.Map;
import java.util.Map.Entry;
import kotlin.collections.AbstractMutableSet;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapBuilder.kt */
/* loaded from: classes.dex */
public abstract class AbstractMapBuilderEntrySet<E extends Map.Entry<? extends K, ? extends V>, K, V> extends AbstractMutableSet<E> {
    /* renamed from: a */
    public final boolean m4130a(@NotNull E element) {
        Intrinsics.m3923c(element, "element");
        return mo4056b(element);
    }

    /* renamed from: b */
    public abstract boolean mo4056b(@NotNull Map.Entry<? extends K, ? extends V> entry);

    /* renamed from: c */
    public /* bridge */ boolean mo4055c(Map.Entry entry) {
        return super.remove(entry);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            return m4130a((Map.Entry) obj);
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof Map.Entry) {
            return mo4055c((Map.Entry) obj);
        }
        return false;
    }
}
