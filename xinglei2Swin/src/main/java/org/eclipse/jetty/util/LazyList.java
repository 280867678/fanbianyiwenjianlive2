package org.eclipse.jetty.util;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import okhttp3.HttpUrl;

public class LazyList implements Cloneable, Serializable {
    private static final String[] __EMTPY_STRING_ARRAY = new String[0];

    private LazyList() {
    }

    public static Object add(Object obj, Object obj2) {
        if (obj == null) {
            if ((obj2 instanceof List) == null) {
                if (obj2 != null) {
                    return obj2;
                }
            }
            obj = new ArrayList();
            obj.add(obj2);
            return obj;
        } else if (obj instanceof List) {
            ((List) obj).add(obj2);
            return obj;
        } else {
            List arrayList = new ArrayList();
            arrayList.add(obj);
            arrayList.add(obj2);
            return arrayList;
        }
    }

    public static Object add(Object obj, int i, Object obj2) {
        if (obj == null) {
            if (i <= 0 && (obj2 instanceof List) == null) {
                if (obj2 != null) {
                    return obj2;
                }
            }
            obj = new ArrayList();
            obj.add(i, obj2);
            return obj;
        } else if (obj instanceof List) {
            ((List) obj).add(i, obj2);
            return obj;
        } else {
            List arrayList = new ArrayList();
            arrayList.add(obj);
            arrayList.add(i, obj2);
            return arrayList;
        }
    }

    public static Object addCollection(Object obj, Collection<?> collection) {
        for (Object add : collection) {
            obj = add(obj, add);
        }
        return obj;
    }

    public static Object addArray(Object obj, Object[] objArr) {
        int i = 0;
        while (objArr != null && i < objArr.length) {
            obj = add(obj, objArr[i]);
            i++;
        }
        return obj;
    }

    public static Object ensureSize(Object obj, int i) {
        if (obj == null) {
            return new ArrayList(i);
        }
        if (obj instanceof ArrayList) {
            ArrayList arrayList = (ArrayList) obj;
            if (arrayList.size() > i) {
                return arrayList;
            }
            ArrayList arrayList2 = new ArrayList(i);
            arrayList2.addAll(arrayList);
            return arrayList2;
        }
        List arrayList3 = new ArrayList(i);
        arrayList3.add(obj);
        return arrayList3;
    }

    public static Object remove(Object obj, Object obj2) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            list.remove(obj2);
            if (list.size() == null) {
                return null;
            }
            return obj;
        } else if (obj.equals(obj2) != null) {
            return null;
        } else {
            return obj;
        }
    }

    public static Object remove(Object obj, int i) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            list.remove(i);
            if (list.size() == 0) {
                return null;
            }
            return obj;
        } else if (i == 0) {
            return null;
        } else {
            return obj;
        }
    }

    public static <E> List<E> getList(Object obj) {
        return getList(obj, false);
    }

    public static <E> List<E> getList(Object obj, boolean z) {
        if (obj == null) {
            return z ? null : Collections.emptyList();
        } else {
            if (obj instanceof List) {
                return (List) obj;
            }
            return Collections.singletonList(obj);
        }
    }

    public static String[] toStringArray(Object obj) {
        if (obj == null) {
            return __EMTPY_STRING_ARRAY;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            String[] strArr = new String[list.size()];
            int size = list.size();
            while (true) {
                int i = size - 1;
                if (size <= 0) {
                    return strArr;
                }
                Object obj2 = list.get(i);
                if (obj2 != null) {
                    strArr[i] = obj2.toString();
                }
                size = i;
            }
        } else {
            return new String[]{obj.toString()};
        }
    }

    public static Object toArray(Object obj, Class<?> cls) {
        int i = 0;
        if (obj == null) {
            return Array.newInstance(cls, 0);
        }
        if (obj instanceof List) {
            List list = (List) obj;
            if (!cls.isPrimitive()) {
                return list.toArray((Object[]) Array.newInstance(cls, list.size()));
            }
            cls = Array.newInstance(cls, list.size());
            while (i < list.size()) {
                Array.set(cls, i, list.get(i));
                i++;
            }
            return cls;
        }
        cls = Array.newInstance(cls, 1);
        Array.set(cls, 0, obj);
        return cls;
    }

    public static int size(Object obj) {
        if (obj == null) {
            return null;
        }
        return obj instanceof List ? ((List) obj).size() : 1;
    }

    public static <E> E get(Object obj, int i) {
        if (obj == null) {
            throw new IndexOutOfBoundsException();
        } else if (obj instanceof List) {
            return ((List) obj).get(i);
        } else {
            if (i == 0) {
                return obj;
            }
            throw new IndexOutOfBoundsException();
        }
    }

    public static boolean contains(Object obj, Object obj2) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof List) {
            return ((List) obj).contains(obj2);
        }
        return obj.equals(obj2);
    }

    public static Object clone(Object obj) {
        if (obj == null) {
            return null;
        }
        return obj instanceof List ? new ArrayList((List) obj) : obj;
    }

    public static String toString(Object obj) {
        if (obj == null) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        if (obj instanceof List) {
            return obj.toString();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[");
        stringBuilder.append(obj);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    public static <E> Iterator<E> iterator(Object obj) {
        if (obj == null) {
            return Collections.emptyList().iterator();
        }
        if (obj instanceof List) {
            return ((List) obj).iterator();
        }
        return getList(obj).iterator();
    }

    public static <E> ListIterator<E> listIterator(Object obj) {
        if (obj == null) {
            return Collections.emptyList().listIterator();
        }
        if (obj instanceof List) {
            return ((List) obj).listIterator();
        }
        return getList(obj).listIterator();
    }

    public static <E> List<E> array2List(E[] eArr) {
        if (eArr != null) {
            if (eArr.length != 0) {
                return new ArrayList(Arrays.asList(eArr));
            }
        }
        return new ArrayList();
    }

    public static <T> T[] addToArray(T[] tArr, T t, Class<?> cls) {
        if (tArr == null) {
            if (cls == null && t != null) {
                cls = t.getClass();
            }
            Object[] objArr = (Object[]) Array.newInstance(cls, 1);
            objArr[0] = t;
            return objArr;
        }
        Object[] objArr2 = (Object[]) Array.newInstance(tArr.getClass().getComponentType(), Array.getLength(tArr) + 1);
        System.arraycopy(tArr, 0, objArr2, 0, tArr.length);
        objArr2[tArr.length] = t;
        return objArr2;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static <T> T[] removeFromArray(T[] r3, java.lang.Object r4) {
        /*
        if (r4 == 0) goto L_0x0040;
    L_0x0002:
        if (r3 != 0) goto L_0x0005;
    L_0x0004:
        goto L_0x0040;
    L_0x0005:
        r0 = r3.length;
    L_0x0006:
        r1 = r0 + -1;
        if (r0 <= 0) goto L_0x0040;
    L_0x000a:
        r0 = r3[r1];
        r0 = r4.equals(r0);
        if (r0 == 0) goto L_0x003e;
    L_0x0012:
        if (r3 != 0) goto L_0x0019;
    L_0x0014:
        r4 = r4.getClass();
        goto L_0x0021;
    L_0x0019:
        r4 = r3.getClass();
        r4 = r4.getComponentType();
    L_0x0021:
        r0 = java.lang.reflect.Array.getLength(r3);
        r0 = r0 + -1;
        r4 = java.lang.reflect.Array.newInstance(r4, r0);
        r4 = (java.lang.Object[]) r4;
        if (r1 <= 0) goto L_0x0033;
    L_0x002f:
        r0 = 0;
        java.lang.System.arraycopy(r3, r0, r4, r0, r1);
    L_0x0033:
        r0 = r1 + 1;
        r2 = r3.length;
        if (r0 >= r2) goto L_0x003d;
    L_0x0038:
        r2 = r3.length;
        r2 = r2 - r0;
        java.lang.System.arraycopy(r3, r0, r4, r1, r2);
    L_0x003d:
        return r4;
    L_0x003e:
        r0 = r1;
        goto L_0x0006;
    L_0x0040:
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.LazyList.removeFromArray(java.lang.Object[], java.lang.Object):T[]");
    }
}
