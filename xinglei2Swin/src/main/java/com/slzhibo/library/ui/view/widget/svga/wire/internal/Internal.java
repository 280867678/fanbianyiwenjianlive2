package com.slzhibo.library.ui.view.widget.svga.wire.internal;

import com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public final class Internal {
    public static int countNonNull(Object obj, Object obj2) {
        int i = 1;
        int i2 = obj != null ? 1 : 0;
        if (obj2 == null) {
            i = 0;
        }
        return i2 + i;
    }

    public static int countNonNull(Object obj, Object obj2, Object obj3) {
        int i = 1;
        int i2 = (obj != null ? 1 : 0) + (obj2 != null ? 1 : 0);
        if (obj3 == null) {
            i = 0;
        }
        return i2 + i;
    }

    private Internal() {
    }

    public static <T> List<T> newMutableList() {
        return new MutableOnWriteList(Collections.emptyList());
    }

    public static <K, V> Map<K, V> newMutableMap() {
        return new LinkedHashMap();
    }

    public static <T> List<T> copyOf(String str, List<T> list) {
        if (list != null) {
            if (list != Collections.emptyList()) {
                if ((list instanceof ImmutableList) == null) {
                    return new ArrayList(list);
                }
            }
            return new MutableOnWriteList(list);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(" == null");
        throw new NullPointerException(stringBuilder.toString());
    }

    public static <K, V> Map<K, V> copyOf(String str, Map<K, V> map) {
        if (map != null) {
            return new LinkedHashMap(map);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(" == null");
        throw new NullPointerException(stringBuilder.toString());
    }

    public static <T> List<T> immutableCopyOf(String str, List<T> list) {
        if (list != null) {
            if (list instanceof MutableOnWriteList) {
                list = ((MutableOnWriteList) list).mutableList;
            }
            if (list != Collections.emptyList()) {
                if (!(list instanceof ImmutableList)) {
                    List immutableList = new ImmutableList(list);
                    if (immutableList.contains(null) == null) {
                        return immutableList;
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(str);
                    stringBuilder.append(".contains(null)");
                    throw new IllegalArgumentException(stringBuilder.toString());
                }
            }
            return list;
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(" == null");
        throw new NullPointerException(stringBuilder.toString());
    }

    public static <K, V> Map<K, V> immutableCopyOf(String str, Map<K, V> map) {
        StringBuilder stringBuilder;
        if (map == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(" == null");
            throw new NullPointerException(stringBuilder.toString());
        } else if (map.isEmpty()) {
            return Collections.emptyMap();
        } else {
            Map linkedHashMap = new LinkedHashMap(map);
            if (linkedHashMap.containsKey(null)) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(".containsKey(null)");
                throw new IllegalArgumentException(stringBuilder.toString());
            } else if (linkedHashMap.containsValue(null) == null) {
                return Collections.unmodifiableMap(linkedHashMap);
            } else {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(".containsValue(null)");
                throw new IllegalArgumentException(stringBuilder.toString());
            }
        }
    }

    public static <T> void redactElements(List<T> list, ProtoAdapter<T> protoAdapter) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            list.set(i, protoAdapter.redact(list.get(i)));
        }
    }

    public static <T> void redactElements(Map<?, T> map, ProtoAdapter<T> protoAdapter) {
        map = map.entrySet().iterator();
        while (map.hasNext()) {
            Entry entry = (Entry) map.next();
            entry.setValue(protoAdapter.redact(entry.getValue()));
        }
    }

    public static boolean equals(Object obj, Object obj2) {
        if (obj != obj2) {
            if (obj == null || obj.equals(obj2) == null) {
                return null;
            }
        }
        return true;
    }

    public static IllegalStateException missingRequiredFields(Object... objArr) {
        StringBuilder stringBuilder = new StringBuilder();
        int length = objArr.length;
        String str = "";
        for (int i = 0; i < length; i += 2) {
            if (objArr[i] == null) {
                if (stringBuilder.length() > 0) {
                    str = "s";
                }
                stringBuilder.append("\n  ");
                stringBuilder.append(objArr[i + 1]);
            }
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Required field");
        stringBuilder2.append(str);
        stringBuilder2.append(" not set:");
        stringBuilder2.append(stringBuilder);
        throw new IllegalStateException(stringBuilder2.toString());
    }

    public static void checkElementsNotNull(List<?> list) {
        if (list != null) {
            int i = 0;
            int size = list.size();
            while (i < size) {
                if (list.get(i) != null) {
                    i++;
                } else {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Element at index ");
                    stringBuilder.append(i);
                    stringBuilder.append(" is null");
                    throw new NullPointerException(stringBuilder.toString());
                }
            }
            return;
        }
        throw new NullPointerException("list == null");
    }

    public static void checkElementsNotNull(Map<?, ?> map) {
        if (map != null) {
            map = map.entrySet().iterator();
            while (map.hasNext()) {
                Entry entry = (Entry) map.next();
                if (entry.getKey() == null) {
                    throw new NullPointerException("map.containsKey(null)");
                } else if (entry.getValue() == null) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Value for key ");
                    stringBuilder.append(entry.getKey());
                    stringBuilder.append(" is null");
                    throw new NullPointerException(stringBuilder.toString());
                }
            }
            return;
        }
        throw new NullPointerException("map == null");
    }

    public static int countNonNull(Object obj, Object obj2, Object obj3, Object obj4, Object... objArr) {
        obj = obj != null ? true : null;
        if (obj2 != null) {
            obj++;
        }
        if (obj3 != null) {
            obj++;
        }
        if (obj4 != null) {
            obj++;
        }
        for (Object obj32 : objArr) {
            if (obj32 != null) {
                obj++;
            }
        }
        return obj;
    }
}
