package kotlin.reflect.jvm.internal.impl.utils;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import org.jetbrains.annotations.NotNull;

public class SmartList<E> extends AbstractList<E> implements RandomAccess {
    private Object myElem;
    private int mySize;

    private static class EmptyIterator<T> implements Iterator<T> {
        private static final EmptyIterator INSTANCE = new EmptyIterator();

        public boolean hasNext() {
            return false;
        }

        private EmptyIterator() {
        }

        public static <T> EmptyIterator<T> getInstance() {
            return INSTANCE;
        }

        public T next() {
            throw new NoSuchElementException();
        }

        public void remove() {
            throw new IllegalStateException();
        }
    }

    private static abstract class SingletonIteratorBase<T> implements Iterator<T> {
        private boolean myVisited;

        protected abstract void checkCoModification();

        protected abstract T getElement();

        private SingletonIteratorBase() {
        }

        public final boolean hasNext() {
            return this.myVisited ^ 1;
        }

        public final T next() {
            if (this.myVisited) {
                throw new NoSuchElementException();
            }
            this.myVisited = true;
            checkCoModification();
            return getElement();
        }
    }

    private class SingletonIterator extends SingletonIteratorBase<E> {
        private final int myInitialModCount;

        public SingletonIterator() {
            super();
            this.myInitialModCount = SmartList.this.modCount;
        }

        protected E getElement() {
            return SmartList.this.myElem;
        }

        protected void checkCoModification() {
            if (SmartList.this.modCount != this.myInitialModCount) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("ModCount: ");
                stringBuilder.append(SmartList.this.modCount);
                stringBuilder.append("; expected: ");
                stringBuilder.append(this.myInitialModCount);
                throw new ConcurrentModificationException(stringBuilder.toString());
            }
        }

        public void remove() {
            checkCoModification();
            SmartList.this.clear();
        }
    }

    private static /* synthetic */ void $$$reportNull$$$0(int i) {
        String str = (i == 2 || i == 3 || i == 5 || i == 6 || i == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        int i2 = (i == 2 || i == 3 || i == 5 || i == 6 || i == 7) ? 2 : 3;
        Object[] objArr = new Object[i2];
        String str2 = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
        switch (i) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
                objArr[0] = str2;
                break;
            case 4:
                objArr[0] = "a";
                break;
            default:
                objArr[0] = "elements";
                break;
        }
        String str3 = "toArray";
        if (i == 2 || i == 3) {
            objArr[1] = "iterator";
        } else if (i == 5 || i == 6 || i == 7) {
            objArr[1] = str3;
        } else {
            objArr[1] = str2;
        }
        switch (i) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
                break;
            case 4:
                objArr[2] = str3;
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        str = String.format(str, objArr);
        IllegalArgumentException illegalStateException = (i == 2 || i == 3 || i == 5 || i == 6 || i == 7) ? new IllegalStateException(str) : new IllegalArgumentException(str);
        throw illegalStateException;
    }

    public E get(int i) {
        if (i >= 0) {
            int i2 = this.mySize;
            if (i < i2) {
                if (i2 == 1) {
                    return this.myElem;
                }
                return ((Object[]) this.myElem)[i];
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Index: ");
        stringBuilder.append(i);
        stringBuilder.append(", Size: ");
        stringBuilder.append(this.mySize);
        throw new IndexOutOfBoundsException(stringBuilder.toString());
    }

    public boolean add(E e) {
        int i = this.mySize;
        if (i == 0) {
            this.myElem = e;
        } else if (i == 1) {
            this.myElem = new Object[]{this.myElem, e};
        } else {
            Object obj;
            Object obj2 = (Object[]) this.myElem;
            int length = obj2.length;
            if (i >= length) {
                int i2 = ((length * 3) / 2) + 1;
                i++;
                if (i2 >= i) {
                    i = i2;
                }
                obj = new Object[i];
                this.myElem = obj;
                System.arraycopy(obj2, 0, obj, 0, length);
            } else {
                obj = obj2;
            }
            obj[this.mySize] = e;
        }
        this.mySize += 1;
        this.modCount += 1;
        return true;
    }

    public void add(int i, E e) {
        if (i >= 0) {
            int i2 = this.mySize;
            if (i <= i2) {
                if (i2 == 0) {
                    this.myElem = e;
                } else if (i2 == 1 && i == 0) {
                    this.myElem = new Object[]{e, this.myElem};
                } else {
                    i2 = this.mySize;
                    Object obj = new Object[(i2 + 1)];
                    if (i2 == 1) {
                        obj[0] = this.myElem;
                    } else {
                        Object[] objArr = (Object[]) this.myElem;
                        System.arraycopy(objArr, 0, obj, 0, i);
                        System.arraycopy(objArr, i, obj, i + 1, this.mySize - i);
                    }
                    obj[i] = e;
                    this.myElem = obj;
                }
                this.mySize++;
                this.modCount++;
                return;
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Index: ");
        stringBuilder.append(i);
        stringBuilder.append(", Size: ");
        stringBuilder.append(this.mySize);
        throw new IndexOutOfBoundsException(stringBuilder.toString());
    }

    public int size() {
        return this.mySize;
    }

    public void clear() {
        this.myElem = null;
        this.mySize = 0;
        this.modCount++;
    }

    public E set(int i, E e) {
        if (i >= 0) {
            int i2 = this.mySize;
            if (i < i2) {
                if (i2 == 1) {
                    i = this.myElem;
                    this.myElem = e;
                    return i;
                }
                Object[] objArr = (Object[]) this.myElem;
                Object obj = objArr[i];
                objArr[i] = e;
                return obj;
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Index: ");
        stringBuilder.append(i);
        stringBuilder.append(", Size: ");
        stringBuilder.append(this.mySize);
        throw new IndexOutOfBoundsException(stringBuilder.toString());
    }

    public E remove(int i) {
        if (i >= 0) {
            int i2 = this.mySize;
            if (i < i2) {
                if (i2 == 1) {
                    i = this.myElem;
                    this.myElem = null;
                } else {
                    Object[] objArr = (Object[]) this.myElem;
                    Object obj = objArr[i];
                    if (i2 == 2) {
                        this.myElem = objArr[1 - i];
                    } else {
                        i2 = (i2 - i) - 1;
                        if (i2 > 0) {
                            System.arraycopy(objArr, i + 1, objArr, i, i2);
                        }
                        objArr[this.mySize - 1] = null;
                    }
                    i = obj;
                }
                this.mySize--;
                this.modCount++;
                return i;
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Index: ");
        stringBuilder.append(i);
        stringBuilder.append(", Size: ");
        stringBuilder.append(this.mySize);
        throw new IndexOutOfBoundsException(stringBuilder.toString());
    }

    @NotNull
    public Iterator<E> iterator() {
        int i = this.mySize;
        if (i == 0) {
            Iterator instance = EmptyIterator.getInstance();
            if (instance == null) {
                $$$reportNull$$$0(2);
            }
            return instance;
        } else if (i == 1) {
            return new SingletonIterator();
        } else {
            Iterator<E> it = super.iterator();
            if (it == null) {
                $$$reportNull$$$0(3);
            }
            return it;
        }
    }

    @NotNull
    public <T> T[] toArray(@NotNull T[] tArr) {
        if (tArr == null) {
            $$$reportNull$$$0(4);
        }
        int length = tArr.length;
        int i = this.mySize;
        if (i == 1) {
            if (length != 0) {
                tArr[0] = this.myElem;
            } else {
                Object[] objArr = (Object[]) Array.newInstance(tArr.getClass().getComponentType(), 1);
                objArr[0] = this.myElem;
                if (objArr == null) {
                    $$$reportNull$$$0(5);
                }
                return objArr;
            }
        } else if (length < i) {
            tArr = Arrays.copyOf((Object[]) this.myElem, i, tArr.getClass());
            if (tArr == null) {
                $$$reportNull$$$0(6);
            }
            return tArr;
        } else if (i != 0) {
            System.arraycopy(this.myElem, 0, tArr, 0, i);
        }
        i = this.mySize;
        if (length > i) {
            tArr[i] = null;
        }
        if (tArr == null) {
            $$$reportNull$$$0(7);
        }
        return tArr;
    }
}
