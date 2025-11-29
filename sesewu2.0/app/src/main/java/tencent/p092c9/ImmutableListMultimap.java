package tencent.p092c9;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import tencent.p092c9.AbstractC1330v;
import tencent.p092c9.ImmutableCollection;
import tencent.p583s1.outline;
import tencent.p682v7.AnimatorSetCompat;

/* renamed from: tencent.c9.s */
/* loaded from: classes.dex */
public class ImmutableListMultimap<K, V> extends AbstractC1330v<K, V> implements Object<K, V> {
    private static final long serialVersionUID = 0;

    /* compiled from: ImmutableListMultimap.java */
    /* renamed from: tencent.c9.s$a */
    /* loaded from: classes.dex */
    public static final class C1325a<K, V> extends AbstractC1330v.C1331a<K, V> {
        /* renamed from: a */
        public ImmutableListMultimap<K, V> m9413a() {
            Set<Map.Entry<K, Collection<V>>> entrySet = this.f6761a.entrySet();
            if (entrySet.isEmpty()) {
                return EmptyImmutableListMultimap.f6737f;
            }
            Object[] objArr = new Object[entrySet.size() * 2];
            int i = 0;
            int i2 = 0;
            for (Map.Entry<K, Collection<V>> entry : entrySet) {
                K key = entry.getKey();
                ImmutableList r = ImmutableList.m9427r(entry.getValue());
                if (!r.isEmpty()) {
                    int i3 = i + 1;
                    int i4 = i3 * 2;
                    if (i4 > objArr.length) {
                        objArr = Arrays.copyOf(objArr, ImmutableCollection.AbstractC1319b.m9432a(objArr.length, i4));
                    }
                    AnimatorSetCompat.m2336j(key, r);
                    int i5 = i * 2;
                    objArr[i5] = key;
                    objArr[i5 + 1] = r;
                    i2 += r.size();
                    i = i3;
                }
            }
            return new ImmutableListMultimap<>(RegularImmutableMap.m9439h(i, objArr), i2);
        }

        @CanIgnoreReturnValue
        /* renamed from: b */
        public C1325a<K, V> m9412b(K k, V... vArr) {
            List<V> asList = Arrays.asList(vArr);
            Collection<V> collection = this.f6761a.get(k);
            if (collection != null) {
                for (V v : asList) {
                    AnimatorSetCompat.m2336j(k, v);
                    collection.add(v);
                }
            } else {
                Iterator it = asList.iterator();
                if (it.hasNext()) {
                    ArrayList arrayList = new ArrayList();
                    while (it.hasNext()) {
                        Object next = it.next();
                        AnimatorSetCompat.m2336j(k, next);
                        arrayList.add(next);
                    }
                    this.f6761a.put(k, arrayList);
                }
            }
            return this;
        }
    }

    public ImmutableListMultimap(ImmutableMap<K, ImmutableList<V>> tVar, int i) {
        super(tVar, i);
    }

    /* renamed from: f */
    public static <K, V> C1325a<K, V> m9415f() {
        return new C1325a<>();
    }

    private void readObject(ObjectInputStream objectInputStream) {
        objectInputStream.defaultReadObject();
        int readInt = objectInputStream.readInt();
        if (readInt >= 0) {
            Object[] objArr = new Object[8];
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (i < readInt) {
                Object readObject = objectInputStream.readObject();
                int readInt2 = objectInputStream.readInt();
                if (readInt2 > 0) {
                    AbstractIndexedListIterator<Object> aVar = ImmutableList.f6743b;
                    AnimatorSetCompat.m2334k(4, "initialCapacity");
                    Object[] objArr2 = new Object[4];
                    int i4 = 0;
                    int i5 = 0;
                    while (i4 < readInt2) {
                        Object readObject2 = objectInputStream.readObject();
                        Objects.requireNonNull(readObject2);
                        int i6 = i5 + 1;
                        if (objArr2.length < i6) {
                            objArr2 = Arrays.copyOf(objArr2, ImmutableCollection.AbstractC1319b.m9432a(objArr2.length, i6));
                        }
                        objArr2[i5] = readObject2;
                        i4++;
                        i5 = i6;
                    }
                    ImmutableList p = ImmutableList.m9429p(objArr2, i5);
                    int i7 = i2 + 1;
                    int i8 = i7 * 2;
                    if (i8 > objArr.length) {
                        objArr = Arrays.copyOf(objArr, ImmutableCollection.AbstractC1319b.m9432a(objArr.length, i8));
                    }
                    AnimatorSetCompat.m2336j(readObject, p);
                    int i9 = i2 * 2;
                    objArr[i9] = readObject;
                    objArr[i9 + 1] = p;
                    i3 += readInt2;
                    i++;
                    i2 = i7;
                } else {
                    throw new InvalidObjectException(outline.m3595w("Invalid value count ", readInt2));
                }
            }
            try {
                RegularImmutableMap h = RegularImmutableMap.m9439h(i2, objArr);
                C1324r0<AbstractC1330v> r0Var = AbstractC1330v.C1332b.f6762a;
                Objects.requireNonNull(r0Var);
                try {
                    r0Var.f6747a.set(this, h);
                    C1324r0<AbstractC1330v> r0Var2 = AbstractC1330v.C1332b.f6763b;
                    Objects.requireNonNull(r0Var2);
                    try {
                        r0Var2.f6747a.set(this, Integer.valueOf(i3));
                    } catch (IllegalAccessException e) {
                        throw new AssertionError(e);
                    }
                } catch (IllegalAccessException e2) {
                    throw new AssertionError(e2);
                }
            } catch (IllegalArgumentException e3) {
                throw ((InvalidObjectException) new InvalidObjectException(e3.getMessage()).initCause(e3));
            }
        } else {
            throw new InvalidObjectException(outline.m3595w("Invalid key count ", readInt));
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(mo9401a().size());
        for (Map.Entry<K, V> entry : mo9401a().entrySet()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeInt(((Collection) entry.getValue()).size());
            for (Object obj : (Collection) entry.getValue()) {
                objectOutputStream.writeObject(obj);
            }
        }
    }

    /* renamed from: g */
    public ImmutableList<V> m9414g(@NullableDecl K k) {
        ImmutableList<V> rVar = (ImmutableList) this.f6759d.get(k);
        if (rVar != null) {
            return rVar;
        }
        AbstractIndexedListIterator<Object> aVar = ImmutableList.f6743b;
        return (ImmutableList<V>) RegularImmutableList.f6711e;
    }
}
