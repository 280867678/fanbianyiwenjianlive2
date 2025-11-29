package com.google.android.gms.internal;

import com.google.android.gms.internal.zzfek;
import com.google.android.gms.internal.zzfel;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public abstract class zzfel<MessageType extends zzfek<MessageType, BuilderType>, BuilderType extends zzfel<MessageType, BuilderType>> implements zzfhf {
    protected static <T> void zza(Iterable<T> iterable, List<? super T> list) {
        zzffz.checkNotNull(iterable);
        if (iterable instanceof zzfgl) {
            List<?> zzcyl = ((zzfgl) iterable).zzcyl();
            zzfgl zzfgl = (zzfgl) list;
            int size = list.size();
            for (Object obj : zzcyl) {
                if (obj == null) {
                    StringBuilder sb = new StringBuilder(37);
                    sb.append("Element at index ");
                    sb.append(zzfgl.size() - size);
                    sb.append(" is null.");
                    String sb2 = sb.toString();
                    for (int size2 = zzfgl.size() - 1; size2 >= size; size2--) {
                        zzfgl.remove(size2);
                    }
                    throw new NullPointerException(sb2);
                } else if (!(obj instanceof zzfes)) {
                    zzfgl.add((String) obj);
                }
            }
        } else if (iterable instanceof zzfhl) {
            list.addAll((Collection) iterable);
        } else {
            zzb(iterable, list);
        }
    }

    private static <T> void zzb(Iterable<T> iterable, List<? super T> list) {
        if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
        }
        int size = list.size();
        for (T t : iterable) {
            if (t == null) {
                StringBuilder sb = new StringBuilder(37);
                sb.append("Element at index ");
                sb.append(list.size() - size);
                sb.append(" is null.");
                String sb2 = sb.toString();
                for (int size2 = list.size() - 1; size2 >= size; size2--) {
                    list.remove(size2);
                }
                throw new NullPointerException(sb2);
            }
            list.add(t);
        }
    }

    /* access modifiers changed from: protected */
    public abstract BuilderType zza(MessageType messagetype);

    /* renamed from: zza */
    public abstract BuilderType zzb(zzffb zzffb, zzffm zzffm) throws IOException;

    /* renamed from: zzcvh */
    public abstract BuilderType clone();

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: com.google.android.gms.internal.zzfel<MessageType extends com.google.android.gms.internal.zzfek<MessageType, BuilderType>, BuilderType extends com.google.android.gms.internal.zzfel<MessageType, BuilderType>> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.zzfhf
    public final /* synthetic */ zzfhf zzd(zzfhe zzfhe) {
        if (zzcxq().getClass().isInstance(zzfhe)) {
            return zza((zzfek) zzfhe);
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }
}
