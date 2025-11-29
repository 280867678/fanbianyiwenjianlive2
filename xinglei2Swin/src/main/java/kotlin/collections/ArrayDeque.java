package kotlin.collections;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.ExperimentalStdlibApi;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.Unit;
import kotlin.WasExperimental;
import kotlin.internal.InlineOnly;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SinceKotlin(version = "1.4")
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u0000 I*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0001IB\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u0007\b\u0016¢\u0006\u0002\u0010\u0006B\u0015\b\u0016\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0002\u0010\tJ\u0015\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0016J\u001d\u0010\u0013\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0019J\u001e\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016J\u0016\u0010\u001a\u001a\u00020\u00142\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016J\u0013\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00028\u0000¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00028\u0000¢\u0006\u0002\u0010\u001cJ\b\u0010\u001e\u001a\u00020\u0017H\u0016J\u0016\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010\u0016J\u001e\u0010 \u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0002J\u0010\u0010\"\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u0004H\u0002J\u0010\u0010$\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004H\u0002J\u0010\u0010%\u001a\u00020\u00172\u0006\u0010&\u001a\u00020\u0004H\u0002J\u001d\u0010'\u001a\u00020\u00142\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00140)H\bJ\u000b\u0010*\u001a\u00028\u0000¢\u0006\u0002\u0010+J\r\u0010,\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010+J\u0016\u0010-\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00020\u0004H\u0002¢\u0006\u0002\u0010.J\u0010\u0010/\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004H\u0002J\u0015\u00100\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00028\u0000H\u0016¢\u0006\u0002\u00101J\u0016\u00102\u001a\u00028\u00002\u0006\u0010!\u001a\u00020\u0004H\b¢\u0006\u0002\u0010.J\u0011\u0010!\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004H\bJM\u00103\u001a\u00020\u00172>\u00104\u001a:\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(\u000e\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u001705H\u0000¢\u0006\u0002\b8J\b\u00109\u001a\u00020\u0014H\u0016J\u000b\u0010:\u001a\u00028\u0000¢\u0006\u0002\u0010+J\u0015\u0010;\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00028\u0000H\u0016¢\u0006\u0002\u00101J\r\u0010<\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010+J\u0010\u0010=\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004H\u0002J\u0010\u0010>\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004H\u0002J\u0015\u0010?\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0016J\u0016\u0010@\u001a\u00020\u00142\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016J\u0015\u0010A\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0002\u0010.J\u000b\u0010B\u001a\u00028\u0000¢\u0006\u0002\u0010+J\r\u0010C\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010+J\u000b\u0010D\u001a\u00028\u0000¢\u0006\u0002\u0010+J\r\u0010E\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010+J\u0016\u0010F\u001a\u00020\u00142\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016J\u001e\u0010G\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010HR\u0018\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bX\u000e¢\u0006\u0004\n\u0002\u0010\rR\u000e\u0010\u000e\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004@RX\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006J"}, d2 = {"Lkotlin/collections/ArrayDeque;", "E", "Lkotlin/collections/AbstractMutableList;", "initialCapacity", "", "(I)V", "()V", "elements", "", "(Ljava/util/Collection;)V", "elementData", "", "", "[Ljava/lang/Object;", "head", "<set-?>", "size", "getSize", "()I", "add", "", "element", "(Ljava/lang/Object;)Z", "", "index", "(ILjava/lang/Object;)V", "addAll", "addFirst", "(Ljava/lang/Object;)V", "addLast", "clear", "contains", "copyCollectionElements", "internalIndex", "copyElements", "newCapacity", "decremented", "ensureCapacity", "minCapacity", "filterInPlace", "predicate", "Lkotlin/Function1;", "first", "()Ljava/lang/Object;", "firstOrNull", "get", "(I)Ljava/lang/Object;", "incremented", "indexOf", "(Ljava/lang/Object;)I", "internalGet", "internalStructure", "structure", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "internalStructure$kotlin_stdlib", "isEmpty", "last", "lastIndexOf", "lastOrNull", "negativeMod", "positiveMod", "remove", "removeAll", "removeAt", "removeFirst", "removeFirstOrNull", "removeLast", "removeLastOrNull", "retainAll", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "Companion", "kotlin-stdlib"}, k = 1, mv = {1, 4, 0})
@WasExperimental(markerClass = {ExperimentalStdlibApi.class})
public final class ArrayDeque<E> extends AbstractMutableList<E> {
    public static final ArrayDeque$Companion Companion = new ArrayDeque$Companion(null);
    private static final int defaultMinCapacity = 10;
    private static final Object[] emptyElementData = new Object[0];
    private static final int maxArraySize = 2147483639;
    private Object[] elementData;
    private int head;
    private int size;

    public int getSize() {
        return this.size;
    }

    public ArrayDeque(int i) {
        if (i == 0) {
            i = emptyElementData;
        } else if (i > 0) {
            i = new Object[i];
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Illegal Capacity: ");
            stringBuilder.append(i);
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        this.elementData = i;
    }

    public ArrayDeque() {
        this.elementData = emptyElementData;
    }

    public ArrayDeque(@NotNull Collection<? extends E> collection) {
        Intrinsics.checkNotNullParameter(collection, "elements");
        int i = 0;
        collection = collection.toArray(new Object[0]);
        if (collection != null) {
            this.elementData = collection;
            collection = this.elementData;
            this.size = collection.length;
            if (collection.length == null) {
                i = 1;
            }
            if (i != 0) {
                this.elementData = emptyElementData;
                return;
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    private final void ensureCapacity(int i) {
        if (i >= 0) {
            Object[] objArr = this.elementData;
            if (i > objArr.length) {
                if (objArr == emptyElementData) {
                    this.elementData = new Object[RangesKt.coerceAtLeast(i, 10)];
                    return;
                } else {
                    copyElements(Companion.newCapacity$kotlin_stdlib(objArr.length, i));
                    return;
                }
            }
            return;
        }
        throw new IllegalStateException("Deque is too big.");
    }

    private final void copyElements(int i) {
        i = new Object[i];
        Object[] objArr = this.elementData;
        ArraysKt.copyInto(objArr, i, 0, this.head, objArr.length);
        objArr = this.elementData;
        int length = objArr.length;
        int i2 = this.head;
        ArraysKt.copyInto(objArr, i, length - i2, 0, i2);
        this.head = 0;
        this.elementData = i;
    }

    @InlineOnly
    private final E internalGet(int i) {
        return this.elementData[i];
    }

    private final int positiveMod(int i) {
        Object[] objArr = this.elementData;
        return i >= objArr.length ? i - objArr.length : i;
    }

    private final int negativeMod(int i) {
        return i < 0 ? i + this.elementData.length : i;
    }

    @InlineOnly
    private final int internalIndex(int i) {
        return positiveMod(this.head + i);
    }

    private final int incremented(int i) {
        return i == ArraysKt.getLastIndex(this.elementData) ? 0 : i + 1;
    }

    private final int decremented(int i) {
        return i == 0 ? ArraysKt.getLastIndex(this.elementData) : i - 1;
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    public final E first() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.elementData[this.head];
    }

    @Nullable
    public final E firstOrNull() {
        if (isEmpty()) {
            return null;
        }
        return this.elementData[this.head];
    }

    public final E last() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.elementData[positiveMod(this.head + CollectionsKt.getLastIndex(this))];
    }

    @Nullable
    public final E lastOrNull() {
        if (isEmpty()) {
            return null;
        }
        return this.elementData[positiveMod(this.head + CollectionsKt.getLastIndex(this))];
    }

    public final void addFirst(E e) {
        ensureCapacity(size() + 1);
        this.head = decremented(this.head);
        this.elementData[this.head] = e;
        this.size = size() + 1;
    }

    public final void addLast(E e) {
        ensureCapacity(size() + 1);
        this.elementData[positiveMod(this.head + size())] = e;
        this.size = size() + 1;
    }

    public final E removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        E e = this.elementData[this.head];
        Object[] objArr = this.elementData;
        int i = this.head;
        objArr[i] = null;
        this.head = incremented(i);
        this.size = size() - 1;
        return e;
    }

    @Nullable
    public final E removeFirstOrNull() {
        return isEmpty() ? null : removeFirst();
    }

    public final E removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        int access$positiveMod = positiveMod(this.head + CollectionsKt.getLastIndex(this));
        E e = this.elementData[access$positiveMod];
        this.elementData[access$positiveMod] = null;
        this.size = size() - 1;
        return e;
    }

    @Nullable
    public final E removeLastOrNull() {
        return isEmpty() ? null : removeLast();
    }

    public boolean add(E e) {
        addLast(e);
        return true;
    }

    public void add(int i, E e) {
        AbstractList.Companion.checkPositionIndex$kotlin_stdlib(i, size());
        if (i == size()) {
            addLast(e);
        } else if (i == 0) {
            addFirst(e);
        } else {
            ensureCapacity(size() + 1);
            int access$positiveMod = positiveMod(this.head + i);
            Object[] objArr;
            if (i < ((size() + 1) >> 1)) {
                i = decremented(access$positiveMod);
                access$positiveMod = decremented(this.head);
                int i2 = this.head;
                if (i >= i2) {
                    Object[] objArr2 = this.elementData;
                    objArr2[access$positiveMod] = objArr2[i2];
                    ArraysKt.copyInto(objArr2, objArr2, i2, i2 + 1, i + 1);
                } else {
                    Object[] objArr3 = this.elementData;
                    ArraysKt.copyInto(objArr3, objArr3, i2 - 1, i2, objArr3.length);
                    objArr = this.elementData;
                    objArr[objArr.length - 1] = objArr[0];
                    ArraysKt.copyInto(objArr, objArr, 0, 1, i + 1);
                }
                this.elementData[i] = e;
                this.head = access$positiveMod;
            } else {
                i = positiveMod(this.head + size());
                if (access$positiveMod < i) {
                    objArr = this.elementData;
                    ArraysKt.copyInto(objArr, objArr, access$positiveMod + 1, access$positiveMod, i);
                } else {
                    objArr = this.elementData;
                    ArraysKt.copyInto(objArr, objArr, 1, 0, i);
                    i = this.elementData;
                    i[0] = i[i.length - 1];
                    ArraysKt.copyInto(i, i, access$positiveMod + 1, access$positiveMod, i.length - 1);
                }
                this.elementData[access$positiveMod] = e;
            }
            this.size = size() + 1;
        }
    }

    private final void copyCollectionElements(int i, Collection<? extends E> collection) {
        Iterator it = collection.iterator();
        int length = this.elementData.length;
        while (i < length) {
            if (!it.hasNext()) {
                break;
            }
            this.elementData[i] = it.next();
            i++;
        }
        length = this.head;
        for (i = 0; i < length; i++) {
            if (!it.hasNext()) {
                break;
            }
            this.elementData[i] = it.next();
        }
        this.size = size() + collection.size();
    }

    public boolean addAll(@NotNull Collection<? extends E> collection) {
        Intrinsics.checkNotNullParameter(collection, "elements");
        if (collection.isEmpty()) {
            return null;
        }
        ensureCapacity(size() + collection.size());
        copyCollectionElements(positiveMod(this.head + size()), collection);
        return true;
    }

    public boolean addAll(int i, @NotNull Collection<? extends E> collection) {
        Intrinsics.checkNotNullParameter(collection, "elements");
        AbstractList.Companion.checkPositionIndex$kotlin_stdlib(i, size());
        if (collection.isEmpty()) {
            return false;
        }
        if (i == size()) {
            return addAll(collection);
        }
        ensureCapacity(size() + collection.size());
        int access$positiveMod = positiveMod(this.head + size());
        int access$positiveMod2 = positiveMod(this.head + i);
        int size = collection.size();
        Object[] objArr;
        if (i < ((size() + 1) >> 1)) {
            i = this.head;
            access$positiveMod = i - size;
            if (access$positiveMod2 < i) {
                objArr = this.elementData;
                ArraysKt.copyInto(objArr, objArr, access$positiveMod, i, objArr.length);
                if (size >= access$positiveMod2) {
                    i = this.elementData;
                    ArraysKt.copyInto(i, i, i.length - size, 0, access$positiveMod2);
                } else {
                    i = this.elementData;
                    ArraysKt.copyInto(i, i, i.length - size, 0, size);
                    i = this.elementData;
                    ArraysKt.copyInto(i, i, 0, size, access$positiveMod2);
                }
            } else if (access$positiveMod >= 0) {
                Object[] objArr2 = this.elementData;
                ArraysKt.copyInto(objArr2, objArr2, access$positiveMod, i, access$positiveMod2);
            } else {
                objArr = this.elementData;
                access$positiveMod += objArr.length;
                int length = objArr.length - access$positiveMod;
                if (length >= access$positiveMod2 - i) {
                    ArraysKt.copyInto(objArr, objArr, access$positiveMod, i, access$positiveMod2);
                } else {
                    ArraysKt.copyInto(objArr, objArr, access$positiveMod, i, i + length);
                    i = this.elementData;
                    ArraysKt.copyInto(i, i, 0, this.head + length, access$positiveMod2);
                }
            }
            this.head = access$positiveMod;
            copyCollectionElements(negativeMod(access$positiveMod2 - size), collection);
        } else {
            i = access$positiveMod2 + size;
            Object[] objArr3;
            if (access$positiveMod2 < access$positiveMod) {
                size += access$positiveMod;
                objArr = this.elementData;
                if (size <= objArr.length) {
                    ArraysKt.copyInto(objArr, objArr, i, access$positiveMod2, access$positiveMod);
                } else if (i >= objArr.length) {
                    ArraysKt.copyInto(objArr, objArr, i - objArr.length, access$positiveMod2, access$positiveMod);
                } else {
                    size = access$positiveMod - (size - objArr.length);
                    ArraysKt.copyInto(objArr, objArr, 0, size, access$positiveMod);
                    objArr3 = this.elementData;
                    ArraysKt.copyInto(objArr3, objArr3, i, access$positiveMod2, size);
                }
            } else {
                objArr = this.elementData;
                ArraysKt.copyInto(objArr, objArr, size, 0, access$positiveMod);
                objArr3 = this.elementData;
                if (i >= objArr3.length) {
                    ArraysKt.copyInto(objArr3, objArr3, i - objArr3.length, access$positiveMod2, objArr3.length);
                } else {
                    ArraysKt.copyInto(objArr3, objArr3, 0, objArr3.length - size, objArr3.length);
                    objArr3 = this.elementData;
                    ArraysKt.copyInto(objArr3, objArr3, i, access$positiveMod2, objArr3.length - size);
                }
            }
            copyCollectionElements(access$positiveMod2, collection);
        }
        return true;
    }

    public E get(int i) {
        AbstractList.Companion.checkElementIndex$kotlin_stdlib(i, size());
        return this.elementData[positiveMod(this.head + i)];
    }

    public E set(int i, E e) {
        AbstractList.Companion.checkElementIndex$kotlin_stdlib(i, size());
        i = positiveMod(this.head + i);
        E e2 = this.elementData[i];
        this.elementData[i] = e;
        return e2;
    }

    public boolean contains(Object obj) {
        return indexOf(obj) != -1 ? true : null;
    }

    public int indexOf(Object obj) {
        int access$positiveMod = positiveMod(this.head + size());
        int i = this.head;
        if (i < access$positiveMod) {
            while (i < access$positiveMod) {
                if (Intrinsics.areEqual(obj, this.elementData[i])) {
                    obj = this.head;
                } else {
                    i++;
                }
            }
            return -1;
        }
        if (i >= access$positiveMod) {
            int length = this.elementData.length;
            while (i < length) {
                if (Intrinsics.areEqual(obj, this.elementData[i])) {
                    obj = this.head;
                    break;
                }
                i++;
            }
            i = 0;
            while (i < access$positiveMod) {
                if (Intrinsics.areEqual(obj, this.elementData[i])) {
                    i += this.elementData.length;
                    obj = this.head;
                } else {
                    i++;
                }
            }
        }
        return -1;
        return i - obj;
    }

    public int lastIndexOf(Object obj) {
        int access$positiveMod = positiveMod(this.head + size());
        int i = this.head;
        if (i < access$positiveMod) {
            access$positiveMod--;
            if (access$positiveMod >= i) {
                while (!Intrinsics.areEqual(obj, this.elementData[access$positiveMod])) {
                    if (access$positiveMod != i) {
                        access$positiveMod--;
                    }
                }
                obj = this.head;
            }
            return -1;
        }
        if (i > access$positiveMod) {
            for (access$positiveMod--; access$positiveMod >= 0; access$positiveMod--) {
                if (Intrinsics.areEqual(obj, this.elementData[access$positiveMod])) {
                    access$positiveMod += this.elementData.length;
                    obj = this.head;
                    break;
                }
            }
            access$positiveMod = ArraysKt.getLastIndex(this.elementData);
            i = this.head;
            if (access$positiveMod >= i) {
                while (!Intrinsics.areEqual(obj, this.elementData[access$positiveMod])) {
                    if (access$positiveMod != i) {
                        access$positiveMod--;
                    }
                }
                obj = this.head;
            }
        }
        return -1;
        return access$positiveMod - obj;
    }

    public boolean remove(Object obj) {
        obj = indexOf(obj);
        if (obj == -1) {
            return null;
        }
        remove(obj);
        return true;
    }

    public E removeAt(int i) {
        AbstractList.Companion.checkElementIndex$kotlin_stdlib(i, size());
        if (i == CollectionsKt.getLastIndex(this)) {
            return removeLast();
        }
        if (i == 0) {
            return removeFirst();
        }
        int access$positiveMod = positiveMod(this.head + i);
        E e = this.elementData[access$positiveMod];
        Object[] objArr;
        if (i < (size() >> 1)) {
            i = this.head;
            if (access$positiveMod >= i) {
                objArr = this.elementData;
                ArraysKt.copyInto(objArr, objArr, i + 1, i, access$positiveMod);
            } else {
                i = this.elementData;
                ArraysKt.copyInto(i, i, 1, 0, access$positiveMod);
                i = this.elementData;
                i[0] = i[i.length - 1];
                access$positiveMod = this.head;
                ArraysKt.copyInto(i, i, access$positiveMod + 1, access$positiveMod, i.length - 1);
            }
            i = this.elementData;
            access$positiveMod = this.head;
            i[access$positiveMod] = null;
            this.head = incremented(access$positiveMod);
        } else {
            i = positiveMod(this.head + CollectionsKt.getLastIndex(this));
            if (access$positiveMod <= i) {
                objArr = this.elementData;
                ArraysKt.copyInto(objArr, objArr, access$positiveMod, access$positiveMod + 1, i + 1);
            } else {
                objArr = this.elementData;
                ArraysKt.copyInto(objArr, objArr, access$positiveMod, access$positiveMod + 1, objArr.length);
                Object[] objArr2 = this.elementData;
                objArr2[objArr2.length - 1] = objArr2[0];
                ArraysKt.copyInto(objArr2, objArr2, 0, 1, i + 1);
            }
            this.elementData[i] = null;
        }
        this.size = size() - 1;
        return e;
    }

    private final boolean filterInPlace(Function1<? super E, Boolean> function1) {
        boolean z = false;
        if (!isEmpty()) {
            if ((this.elementData.length == 0 ? 1 : null) == null) {
                int access$positiveMod = positiveMod(this.head + size());
                int access$getHead$p = this.head;
                int access$getHead$p2;
                if (this.head < access$positiveMod) {
                    for (access$getHead$p2 = this.head; access$getHead$p2 < access$positiveMod; access$getHead$p2++) {
                        Object obj = this.elementData[access$getHead$p2];
                        if (((Boolean) function1.invoke(obj)).booleanValue()) {
                            int i = access$getHead$p + 1;
                            this.elementData[access$getHead$p] = obj;
                            access$getHead$p = i;
                        } else {
                            z = true;
                        }
                    }
                    ArraysKt.fill(this.elementData, null, access$getHead$p, access$positiveMod);
                } else {
                    int length = this.elementData.length;
                    boolean z2 = false;
                    for (access$getHead$p2 = this.head; access$getHead$p2 < length; access$getHead$p2++) {
                        Object obj2 = this.elementData[access$getHead$p2];
                        this.elementData[access$getHead$p2] = null;
                        if (((Boolean) function1.invoke(obj2)).booleanValue()) {
                            int i2 = access$getHead$p + 1;
                            this.elementData[access$getHead$p] = obj2;
                            access$getHead$p = i2;
                        } else {
                            z2 = true;
                        }
                    }
                    access$getHead$p = positiveMod(access$getHead$p);
                    int i3;
                    while (i3 < access$positiveMod) {
                        Object obj3 = this.elementData[i3];
                        this.elementData[i3] = null;
                        if (((Boolean) function1.invoke(obj3)).booleanValue()) {
                            this.elementData[access$getHead$p] = obj3;
                            access$getHead$p = incremented(access$getHead$p);
                        } else {
                            z2 = true;
                        }
                        i3++;
                    }
                    z = z2;
                }
                if (z) {
                    this.size = negativeMod(access$getHead$p - this.head);
                }
            }
        }
        return z;
    }

    public void clear() {
        int access$positiveMod = positiveMod(this.head + size());
        int i = this.head;
        if (i < access$positiveMod) {
            ArraysKt.fill(this.elementData, null, i, access$positiveMod);
        } else if ((isEmpty() ^ 1) != 0) {
            Object[] objArr = this.elementData;
            ArraysKt.fill(objArr, null, this.head, objArr.length);
            ArraysKt.fill(this.elementData, null, 0, access$positiveMod);
        }
        this.head = 0;
        this.size = 0;
    }

    public final void internalStructure$kotlin_stdlib(@NotNull Function2<? super Integer, ? super Object[], Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "structure");
        int access$positiveMod = positiveMod(this.head + size());
        if (isEmpty()) {
            function2.invoke(Integer.valueOf(this.head), new Object[0]);
            return;
        }
        Object obj = new Object[size()];
        int i = this.head;
        if (i < access$positiveMod) {
            ArraysKt.copyInto$default(this.elementData, obj, 0, i, access$positiveMod, 2, null);
            function2.invoke(Integer.valueOf(this.head), obj);
        } else {
            ArraysKt.copyInto$default(this.elementData, obj, 0, i, 0, 10, null);
            Object[] objArr = this.elementData;
            ArraysKt.copyInto(objArr, obj, objArr.length - this.head, 0, access$positiveMod);
            function2.invoke(Integer.valueOf(this.head - this.elementData.length), obj);
        }
    }

    public boolean removeAll(@NotNull Collection<? extends Object> collection) {
        Intrinsics.checkNotNullParameter(collection, "elements");
        boolean z = false;
        if (!isEmpty()) {
            if ((this.elementData.length == 0 ? 1 : null) == null) {
                int access$positiveMod = positiveMod(this.head + size());
                int access$getHead$p = this.head;
                int access$getHead$p2;
                if (this.head < access$positiveMod) {
                    for (access$getHead$p2 = this.head; access$getHead$p2 < access$positiveMod; access$getHead$p2++) {
                        Object obj = this.elementData[access$getHead$p2];
                        if ((collection.contains(obj) ^ 1) != 0) {
                            int i = access$getHead$p + 1;
                            this.elementData[access$getHead$p] = obj;
                            access$getHead$p = i;
                        } else {
                            z = true;
                        }
                    }
                    ArraysKt.fill(this.elementData, null, access$getHead$p, access$positiveMod);
                } else {
                    int length = this.elementData.length;
                    boolean z2 = false;
                    for (access$getHead$p2 = this.head; access$getHead$p2 < length; access$getHead$p2++) {
                        Object obj2 = this.elementData[access$getHead$p2];
                        this.elementData[access$getHead$p2] = null;
                        if ((collection.contains(obj2) ^ 1) != 0) {
                            int i2 = access$getHead$p + 1;
                            this.elementData[access$getHead$p] = obj2;
                            access$getHead$p = i2;
                        } else {
                            z2 = true;
                        }
                    }
                    access$getHead$p = positiveMod(access$getHead$p);
                    int i3;
                    while (i3 < access$positiveMod) {
                        Object obj3 = this.elementData[i3];
                        this.elementData[i3] = null;
                        if ((collection.contains(obj3) ^ 1) != 0) {
                            this.elementData[access$getHead$p] = obj3;
                            access$getHead$p = incremented(access$getHead$p);
                        } else {
                            z2 = true;
                        }
                        i3++;
                    }
                    z = z2;
                }
                if (z) {
                    this.size = negativeMod(access$getHead$p - this.head);
                }
            }
        }
        return z;
    }

    public boolean retainAll(@NotNull Collection<? extends Object> collection) {
        Intrinsics.checkNotNullParameter(collection, "elements");
        boolean z = false;
        if (!isEmpty()) {
            if ((this.elementData.length == 0 ? 1 : null) == null) {
                int access$positiveMod = positiveMod(this.head + size());
                int access$getHead$p = this.head;
                int access$getHead$p2;
                if (this.head < access$positiveMod) {
                    for (access$getHead$p2 = this.head; access$getHead$p2 < access$positiveMod; access$getHead$p2++) {
                        Object obj = this.elementData[access$getHead$p2];
                        if (collection.contains(obj)) {
                            int i = access$getHead$p + 1;
                            this.elementData[access$getHead$p] = obj;
                            access$getHead$p = i;
                        } else {
                            z = true;
                        }
                    }
                    ArraysKt.fill(this.elementData, null, access$getHead$p, access$positiveMod);
                } else {
                    int length = this.elementData.length;
                    boolean z2 = false;
                    for (access$getHead$p2 = this.head; access$getHead$p2 < length; access$getHead$p2++) {
                        Object obj2 = this.elementData[access$getHead$p2];
                        this.elementData[access$getHead$p2] = null;
                        if (collection.contains(obj2)) {
                            int i2 = access$getHead$p + 1;
                            this.elementData[access$getHead$p] = obj2;
                            access$getHead$p = i2;
                        } else {
                            z2 = true;
                        }
                    }
                    access$getHead$p = positiveMod(access$getHead$p);
                    int i3;
                    while (i3 < access$positiveMod) {
                        Object obj3 = this.elementData[i3];
                        this.elementData[i3] = null;
                        if (collection.contains(obj3)) {
                            this.elementData[access$getHead$p] = obj3;
                            access$getHead$p = incremented(access$getHead$p);
                        } else {
                            z2 = true;
                        }
                        i3++;
                    }
                    z = z2;
                }
                if (z) {
                    this.size = negativeMod(access$getHead$p - this.head);
                }
            }
        }
        return z;
    }
}
