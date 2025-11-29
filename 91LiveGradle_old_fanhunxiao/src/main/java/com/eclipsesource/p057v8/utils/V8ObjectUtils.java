package com.eclipsesource.p057v8.utils;

import com.eclipsesource.p057v8.C1274V8;
import com.eclipsesource.p057v8.Releasable;
import com.eclipsesource.p057v8.V8Array;
import com.eclipsesource.p057v8.V8ArrayBuffer;
import com.eclipsesource.p057v8.V8Object;
import com.eclipsesource.p057v8.V8TypedArray;
import com.eclipsesource.p057v8.V8Value;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* renamed from: com.eclipsesource.v8.utils.V8ObjectUtils */
public class V8ObjectUtils {
    private static final TypeAdapter DEFAULT_TYPE_ADAPTER = new DefaultTypeAdapter();
    private static final Object IGNORE = new Object();

    public static Object getValue(Object obj) {
        return getValue(obj, DEFAULT_TYPE_ADAPTER);
    }

    public static Object getValue(Object obj, TypeAdapter typeAdapter) {
        V8Map v8Map = new V8Map();
        try {
            if (obj instanceof V8Value) {
                return getValue(obj, ((V8Value) obj).getV8Type(), v8Map, typeAdapter);
            }
            v8Map.close();
            return obj;
        } finally {
            v8Map.close();
        }
    }

    public static Map<String, ? super Object> toMap(V8Object v8Object) {
        return toMap(v8Object, DEFAULT_TYPE_ADAPTER);
    }

    public static Map<String, ? super Object> toMap(V8Object v8Object, TypeAdapter typeAdapter) {
        V8Map v8Map = new V8Map();
        try {
            return toMap(v8Object, v8Map, typeAdapter);
        } finally {
            v8Map.close();
        }
    }

    public static List<? super Object> toList(V8Array v8Array) {
        return toList(v8Array, DEFAULT_TYPE_ADAPTER);
    }

    public static List<? super Object> toList(V8Array v8Array, TypeAdapter typeAdapter) {
        V8Map v8Map = new V8Map();
        try {
            return toList(v8Array, v8Map, typeAdapter);
        } finally {
            v8Map.close();
        }
    }

    public static Object getTypedArray(V8Array v8Array, int i, Object obj) {
        int length = v8Array.length();
        if (i == 1) {
            int[] iArr = (int[]) obj;
            if (iArr == null || iArr.length < length) {
                iArr = new int[length];
            }
            v8Array.getIntegers(0, length, iArr);
            return iArr;
        } else if (i == 2) {
            double[] dArr = (double[]) obj;
            if (dArr == null || dArr.length < length) {
                dArr = new double[length];
            }
            v8Array.getDoubles(0, length, dArr);
            return dArr;
        } else if (i == 3) {
            boolean[] zArr = (boolean[]) obj;
            if (zArr == null || zArr.length < length) {
                zArr = new boolean[length];
            }
            v8Array.getBooleans(0, length, zArr);
            return zArr;
        } else if (i == 4) {
            String[] strArr = (String[]) obj;
            if (strArr == null || strArr.length < length) {
                strArr = new String[length];
            }
            v8Array.getStrings(0, length, strArr);
            return strArr;
        } else if (i == 9) {
            byte[] bArr = (byte[]) obj;
            if (bArr == null || bArr.length < length) {
                bArr = new byte[length];
            }
            v8Array.getBytes(0, length, bArr);
            return bArr;
        } else {
            throw new RuntimeException("Unsupported bulk load type: " + i);
        }
    }

    public static Object getTypedArray(V8Array v8Array, int i) {
        int length = v8Array.length();
        if (i == 1) {
            return v8Array.getIntegers(0, length);
        }
        if (i == 2) {
            return v8Array.getDoubles(0, length);
        }
        if (i == 3) {
            return v8Array.getBooleans(0, length);
        }
        if (i == 4) {
            return v8Array.getStrings(0, length);
        }
        throw new RuntimeException("Unsupported bulk load type: " + i);
    }

    /*  JADX ERROR: StackOverflowError in pass: MarkFinallyVisitor
        java.lang.StackOverflowError
        	at jadx.core.dex.instructions.IfNode.isSame(IfNode.java:122)
        	at jadx.core.dex.visitors.MarkFinallyVisitor.sameInsns(MarkFinallyVisitor.java:451)
        	at jadx.core.dex.visitors.MarkFinallyVisitor.compareBlocks(MarkFinallyVisitor.java:436)
        	at jadx.core.dex.visitors.MarkFinallyVisitor.checkBlocksTree(MarkFinallyVisitor.java:408)
        	at jadx.core.dex.visitors.MarkFinallyVisitor.checkBlocksTree(MarkFinallyVisitor.java:411)
        */
    public static com.eclipsesource.p057v8.V8Object toV8Object(com.eclipsesource.p057v8.C1274V8 r1, java.util.Map<java.lang.String, ? extends java.lang.Object> r2) {
        /*
            java.util.Hashtable r0 = new java.util.Hashtable
            r0.<init>()
            com.eclipsesource.v8.V8Object r1 = toV8Object(r1, r2, r0)     // Catch:{ all -> 0x0026 }
            com.eclipsesource.v8.V8Object r1 = r1.twin()     // Catch:{ all -> 0x0026 }
            java.util.Collection r2 = r0.values()
            java.util.Iterator r2 = r2.iterator()
        L_0x0015:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L_0x0025
            java.lang.Object r0 = r2.next()
            com.eclipsesource.v8.V8Value r0 = (com.eclipsesource.p057v8.V8Value) r0
            r0.close()
            goto L_0x0015
        L_0x0025:
            return r1
        L_0x0026:
            r1 = move-exception
            java.util.Collection r2 = r0.values()
            java.util.Iterator r2 = r2.iterator()
        L_0x002f:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L_0x003f
            java.lang.Object r0 = r2.next()
            com.eclipsesource.v8.V8Value r0 = (com.eclipsesource.p057v8.V8Value) r0
            r0.close()
            goto L_0x002f
        L_0x003f:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.eclipsesource.p057v8.utils.V8ObjectUtils.toV8Object(com.eclipsesource.v8.V8, java.util.Map):com.eclipsesource.v8.V8Object");
    }

    /*  JADX ERROR: StackOverflowError in pass: MarkFinallyVisitor
        java.lang.StackOverflowError
        	at jadx.core.dex.nodes.InsnNode.isSame(InsnNode.java:311)
        	at jadx.core.dex.instructions.InvokeNode.isSame(InvokeNode.java:77)
        	at jadx.core.dex.visitors.MarkFinallyVisitor.sameInsns(MarkFinallyVisitor.java:451)
        	at jadx.core.dex.visitors.MarkFinallyVisitor.compareBlocks(MarkFinallyVisitor.java:436)
        	at jadx.core.dex.visitors.MarkFinallyVisitor.checkBlocksTree(MarkFinallyVisitor.java:408)
        	at jadx.core.dex.visitors.MarkFinallyVisitor.checkBlocksTree(MarkFinallyVisitor.java:411)
        */
    public static com.eclipsesource.p057v8.V8Array toV8Array(com.eclipsesource.p057v8.C1274V8 r1, java.util.List<? extends java.lang.Object> r2) {
        /*
            java.util.Hashtable r0 = new java.util.Hashtable
            r0.<init>()
            com.eclipsesource.v8.V8Array r1 = toV8Array(r1, r2, r0)     // Catch:{ all -> 0x0026 }
            com.eclipsesource.v8.V8Array r1 = r1.twin()     // Catch:{ all -> 0x0026 }
            java.util.Collection r2 = r0.values()
            java.util.Iterator r2 = r2.iterator()
        L_0x0015:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L_0x0025
            java.lang.Object r0 = r2.next()
            com.eclipsesource.v8.V8Value r0 = (com.eclipsesource.p057v8.V8Value) r0
            r0.close()
            goto L_0x0015
        L_0x0025:
            return r1
        L_0x0026:
            r1 = move-exception
            java.util.Collection r2 = r0.values()
            java.util.Iterator r2 = r2.iterator()
        L_0x002f:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L_0x003f
            java.lang.Object r0 = r2.next()
            com.eclipsesource.v8.V8Value r0 = (com.eclipsesource.p057v8.V8Value) r0
            r0.close()
            goto L_0x002f
        L_0x003f:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.eclipsesource.p057v8.utils.V8ObjectUtils.toV8Array(com.eclipsesource.v8.V8, java.util.List):com.eclipsesource.v8.V8Array");
    }

    /*  JADX ERROR: StackOverflowError in pass: MarkFinallyVisitor
        java.lang.StackOverflowError
        	at jadx.core.dex.nodes.InsnNode.isSame(InsnNode.java:311)
        	at jadx.core.dex.instructions.InvokeNode.isSame(InvokeNode.java:77)
        	at jadx.core.dex.visitors.MarkFinallyVisitor.sameInsns(MarkFinallyVisitor.java:451)
        	at jadx.core.dex.visitors.MarkFinallyVisitor.compareBlocks(MarkFinallyVisitor.java:436)
        	at jadx.core.dex.visitors.MarkFinallyVisitor.checkBlocksTree(MarkFinallyVisitor.java:408)
        	at jadx.core.dex.visitors.MarkFinallyVisitor.checkBlocksTree(MarkFinallyVisitor.java:411)
        */
    public static java.lang.Object getV8Result(com.eclipsesource.p057v8.C1274V8 r1, java.lang.Object r2) {
        /*
            if (r2 != 0) goto L_0x0004
            r1 = 0
            return r1
        L_0x0004:
            java.util.Hashtable r0 = new java.util.Hashtable
            r0.<init>()
            java.lang.Object r1 = getV8Result(r1, r2, r0)     // Catch:{ all -> 0x0049 }
            boolean r2 = r1 instanceof com.eclipsesource.p057v8.V8Value     // Catch:{ all -> 0x0049 }
            if (r2 == 0) goto L_0x0030
            com.eclipsesource.v8.V8Value r1 = (com.eclipsesource.p057v8.V8Value) r1     // Catch:{ all -> 0x0049 }
            com.eclipsesource.v8.V8Value r1 = r1.twin()     // Catch:{ all -> 0x0049 }
            java.util.Collection r2 = r0.values()
            java.util.Iterator r2 = r2.iterator()
        L_0x001f:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L_0x002f
            java.lang.Object r0 = r2.next()
            com.eclipsesource.v8.V8Value r0 = (com.eclipsesource.p057v8.V8Value) r0
            r0.close()
            goto L_0x001f
        L_0x002f:
            return r1
        L_0x0030:
            java.util.Collection r2 = r0.values()
            java.util.Iterator r2 = r2.iterator()
        L_0x0038:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L_0x0048
            java.lang.Object r0 = r2.next()
            com.eclipsesource.v8.V8Value r0 = (com.eclipsesource.p057v8.V8Value) r0
            r0.close()
            goto L_0x0038
        L_0x0048:
            return r1
        L_0x0049:
            r1 = move-exception
            java.util.Collection r2 = r0.values()
            java.util.Iterator r2 = r2.iterator()
        L_0x0052:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L_0x0062
            java.lang.Object r0 = r2.next()
            com.eclipsesource.v8.V8Value r0 = (com.eclipsesource.p057v8.V8Value) r0
            r0.close()
            goto L_0x0052
        L_0x0062:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.eclipsesource.p057v8.utils.V8ObjectUtils.getV8Result(com.eclipsesource.v8.V8, java.lang.Object):java.lang.Object");
    }

    /*  JADX ERROR: StackOverflowError in pass: MarkFinallyVisitor
        java.lang.StackOverflowError
        	at jadx.core.dex.nodes.InsnNode.isSame(InsnNode.java:311)
        	at jadx.core.dex.instructions.InvokeNode.isSame(InvokeNode.java:77)
        	at jadx.core.dex.visitors.MarkFinallyVisitor.sameInsns(MarkFinallyVisitor.java:451)
        	at jadx.core.dex.visitors.MarkFinallyVisitor.compareBlocks(MarkFinallyVisitor.java:436)
        	at jadx.core.dex.visitors.MarkFinallyVisitor.checkBlocksTree(MarkFinallyVisitor.java:408)
        	at jadx.core.dex.visitors.MarkFinallyVisitor.checkBlocksTree(MarkFinallyVisitor.java:411)
        */
    public static void pushValue(com.eclipsesource.p057v8.C1274V8 r1, com.eclipsesource.p057v8.V8Array r2, java.lang.Object r3) {
        /*
            java.util.Hashtable r0 = new java.util.Hashtable
            r0.<init>()
            pushValue(r1, r2, r3, r0)     // Catch:{ all -> 0x0021 }
            java.util.Collection r1 = r0.values()
            java.util.Iterator r1 = r1.iterator()
        L_0x0010:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0020
            java.lang.Object r2 = r1.next()
            com.eclipsesource.v8.V8Value r2 = (com.eclipsesource.p057v8.V8Value) r2
            r2.close()
            goto L_0x0010
        L_0x0020:
            return
        L_0x0021:
            r1 = move-exception
            java.util.Collection r2 = r0.values()
            java.util.Iterator r2 = r2.iterator()
        L_0x002a:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x003a
            java.lang.Object r3 = r2.next()
            com.eclipsesource.v8.V8Value r3 = (com.eclipsesource.p057v8.V8Value) r3
            r3.close()
            goto L_0x002a
        L_0x003a:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.eclipsesource.p057v8.utils.V8ObjectUtils.pushValue(com.eclipsesource.v8.V8, com.eclipsesource.v8.V8Array, java.lang.Object):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0041  */
    public static Object getValue(V8Array v8Array, int i) {
        Throwable th;
        Object obj;
        V8Map v8Map = new V8Map();
        try {
            obj = v8Array.get(i);
            try {
                Object value = getValue(obj, v8Array.getType(i), v8Map, DEFAULT_TYPE_ADAPTER);
                if (value != obj || !(value instanceof V8Value)) {
                    if (obj instanceof Releasable) {
                        ((Releasable) obj).release();
                    }
                    v8Map.close();
                    return value;
                }
                V8Value twin = ((V8Value) value).twin();
                if (obj instanceof Releasable) {
                    ((Releasable) obj).release();
                }
                v8Map.close();
                return twin;
            } catch (Throwable th2) {
                th = th2;
                if (obj instanceof Releasable) {
                    ((Releasable) obj).release();
                }
                v8Map.close();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            obj = null;
            if (obj instanceof Releasable) {
            }
            v8Map.close();
            throw th;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x003f  */
    public static Object getValue(V8Array v8Array, int i, TypeAdapter typeAdapter) {
        Throwable th;
        Object obj;
        V8Map v8Map = new V8Map();
        try {
            obj = v8Array.get(i);
            try {
                Object value = getValue(obj, v8Array.getType(i), v8Map, typeAdapter);
                if (value != obj || !(value instanceof V8Value)) {
                    if (obj instanceof Releasable) {
                        ((Releasable) obj).release();
                    }
                    v8Map.close();
                    return value;
                }
                V8Value twin = ((V8Value) value).twin();
                if (obj instanceof Releasable) {
                    ((Releasable) obj).release();
                }
                v8Map.close();
                return twin;
            } catch (Throwable th2) {
                th = th2;
                if (obj instanceof Releasable) {
                    ((Releasable) obj).release();
                }
                v8Map.close();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            obj = null;
            if (obj instanceof Releasable) {
            }
            v8Map.close();
            throw th;
        }
    }

    public static Object getValue(V8Object v8Object, String str) {
        return getValue(v8Object, str, DEFAULT_TYPE_ADAPTER);
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x003f  */
    public static Object getValue(V8Object v8Object, String str, TypeAdapter typeAdapter) {
        Throwable th;
        Object obj;
        V8Map v8Map = new V8Map();
        try {
            obj = v8Object.get(str);
            try {
                Object value = getValue(obj, v8Object.getType(str), v8Map, typeAdapter);
                if (value != obj || !(value instanceof V8Value)) {
                    if (obj instanceof Releasable) {
                        ((Releasable) obj).release();
                    }
                    v8Map.close();
                    return value;
                }
                V8Value twin = ((V8Value) value).twin();
                if (obj instanceof Releasable) {
                    ((Releasable) obj).release();
                }
                v8Map.close();
                return twin;
            } catch (Throwable th2) {
                th = th2;
                if (obj instanceof Releasable) {
                    ((Releasable) obj).release();
                }
                v8Map.close();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            obj = null;
            if (obj instanceof Releasable) {
            }
            v8Map.close();
            throw th;
        }
    }

    private static Map<String, ? super Object> toMap(V8Object v8Object, V8Map<Object> v8Map, TypeAdapter typeAdapter) {
        if (v8Object == null) {
            return Collections.emptyMap();
        }
        if (v8Map.containsKey(v8Object)) {
            return (Map) v8Map.get(v8Object);
        }
        V8PropertyMap v8PropertyMap = new V8PropertyMap();
        v8Map.put((V8Value) v8Object, (Object) v8PropertyMap);
        String[] keys = v8Object.getKeys();
        for (String str : keys) {
            Releasable releasable = null;
            try {
                releasable = v8Object.get(str);
                Object value = getValue(releasable, v8Object.getType(str), v8Map, typeAdapter);
                if (value != IGNORE) {
                    v8PropertyMap.put((Object) str, value);
                }
            } finally {
                if (releasable instanceof Releasable) {
                    releasable.release();
                }
            }
        }
        return v8PropertyMap;
    }

    private static List<? super Object> toList(V8Array v8Array, V8Map<Object> v8Map, TypeAdapter typeAdapter) {
        if (v8Array == null) {
            return Collections.emptyList();
        }
        if (v8Map.containsKey(v8Array)) {
            return (List) v8Map.get(v8Array);
        }
        ArrayList arrayList = new ArrayList();
        v8Map.put((V8Value) v8Array, (Object) arrayList);
        for (int i = 0; i < v8Array.length(); i++) {
            Releasable releasable = null;
            try {
                releasable = v8Array.get(i);
                Object value = getValue(releasable, v8Array.getType(i), v8Map, typeAdapter);
                if (value != IGNORE) {
                    arrayList.add(value);
                }
            } finally {
                if (releasable instanceof Releasable) {
                    releasable.release();
                }
            }
        }
        return arrayList;
    }

    private static V8TypedArray toV8TypedArray(C1274V8 v8, TypedArray typedArray, Map<Object, V8Value> map) {
        if (map.containsKey(typedArray)) {
            return (V8TypedArray) map.get(typedArray);
        }
        V8TypedArray v8TypedArray = typedArray.getV8TypedArray();
        map.put(typedArray, v8TypedArray);
        return v8TypedArray;
    }

    private static V8ArrayBuffer toV8ArrayBuffer(C1274V8 v8, ArrayBuffer arrayBuffer, Map<Object, V8Value> map) {
        if (map.containsKey(arrayBuffer)) {
            return (V8ArrayBuffer) map.get(arrayBuffer);
        }
        V8ArrayBuffer v8ArrayBuffer = arrayBuffer.getV8ArrayBuffer();
        map.put(arrayBuffer, v8ArrayBuffer);
        return v8ArrayBuffer;
    }

    private static V8Object toV8Object(C1274V8 v8, Map<String, ? extends Object> map, Map<Object, V8Value> map2) {
        if (map2.containsKey(map)) {
            return (V8Object) map2.get(map);
        }
        V8Object v8Object = new V8Object(v8);
        map2.put(map, v8Object);
        try {
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                setValue(v8, v8Object, entry.getKey(), entry.getValue(), map2);
            }
            return v8Object;
        } catch (IllegalStateException e) {
            v8Object.close();
            throw e;
        }
    }

    private static V8Array toV8Array(C1274V8 v8, List<? extends Object> list, Map<Object, V8Value> map) {
        if (map.containsKey(new ListWrapper(list))) {
            return (V8Array) map.get(new ListWrapper(list));
        }
        V8Array v8Array = new V8Array(v8);
        map.put(new ListWrapper(list), v8Array);
        for (int i = 0; i < list.size(); i++) {
            try {
                pushValue(v8, v8Array, list.get(i), map);
            } catch (IllegalStateException e) {
                v8Array.close();
                throw e;
            }
        }
        return v8Array;
    }

    private static Object getV8Result(C1274V8 v8, Object obj, Map<Object, V8Value> map) {
        if (map.containsKey(obj)) {
            return map.get(obj);
        }
        if (obj instanceof Map) {
            return toV8Object(v8, (Map) obj, map);
        }
        if (obj instanceof List) {
            return toV8Array(v8, (List) obj, map);
        }
        if (obj instanceof TypedArray) {
            return toV8TypedArray(v8, (TypedArray) obj, map);
        }
        return obj instanceof ArrayBuffer ? toV8ArrayBuffer(v8, (ArrayBuffer) obj, map) : obj;
    }

    private static void pushValue(C1274V8 v8, V8Array v8Array, Object obj, Map<Object, V8Value> map) {
        if (obj == null) {
            v8Array.pushUndefined();
        } else if (obj instanceof Integer) {
            v8Array.push(obj);
        } else if (obj instanceof Long) {
            v8Array.push(new Double((double) ((Long) obj).longValue()));
        } else if (obj instanceof Double) {
            v8Array.push(obj);
        } else if (obj instanceof Float) {
            v8Array.push(obj);
        } else if (obj instanceof String) {
            v8Array.push((String) obj);
        } else if (obj instanceof Boolean) {
            v8Array.push(obj);
        } else if (obj instanceof TypedArray) {
            v8Array.push((V8Value) toV8TypedArray(v8, (TypedArray) obj, map));
        } else if (obj instanceof ArrayBuffer) {
            v8Array.push((V8Value) toV8ArrayBuffer(v8, (ArrayBuffer) obj, map));
        } else if (obj instanceof V8Value) {
            v8Array.push((V8Value) obj);
        } else if (obj instanceof Map) {
            v8Array.push((V8Value) toV8Object(v8, (Map) obj, map));
        } else if (obj instanceof List) {
            v8Array.push((V8Value) toV8Array(v8, (List) obj, map));
        } else {
            throw new IllegalStateException("Unsupported Object of type: " + obj.getClass());
        }
    }

    private static void setValue(C1274V8 v8, V8Object v8Object, String str, Object obj, Map<Object, V8Value> map) {
        if (obj == null) {
            v8Object.addUndefined(str);
        } else if (obj instanceof Integer) {
            v8Object.add(str, ((Integer) obj).intValue());
        } else if (obj instanceof Long) {
            v8Object.add(str, (double) ((Long) obj).longValue());
        } else if (obj instanceof Double) {
            v8Object.add(str, ((Double) obj).doubleValue());
        } else if (obj instanceof Float) {
            v8Object.add(str, (double) ((Float) obj).floatValue());
        } else if (obj instanceof String) {
            v8Object.add(str, (String) obj);
        } else if (obj instanceof Boolean) {
            v8Object.add(str, ((Boolean) obj).booleanValue());
        } else if (obj instanceof TypedArray) {
            v8Object.add(str, toV8TypedArray(v8, (TypedArray) obj, map));
        } else if (obj instanceof ArrayBuffer) {
            v8Object.add(str, toV8ArrayBuffer(v8, (ArrayBuffer) obj, map));
        } else if (obj instanceof V8Value) {
            v8Object.add(str, (V8Value) obj);
        } else if (obj instanceof Map) {
            v8Object.add(str, toV8Object(v8, (Map) obj, map));
        } else if (obj instanceof List) {
            v8Object.add(str, toV8Array(v8, (List) obj, map));
        } else {
            throw new IllegalStateException("Unsupported Object of type: " + obj.getClass());
        }
    }

    private static Object getValue(Object obj, int i, V8Map<Object> v8Map, TypeAdapter typeAdapter) {
        Object adapt = typeAdapter.adapt(i, obj);
        if (TypeAdapter.DEFAULT != adapt) {
            return adapt;
        }
        if (i == 10) {
            return new ArrayBuffer((V8ArrayBuffer) obj);
        }
        if (i == 99) {
            return C1274V8.getUndefined();
        }
        switch (i) {
            case 0:
                return null;
            case 1:
            case 2:
            case 3:
            case 4:
                return obj;
            case 5:
                return toList((V8Array) obj, v8Map, typeAdapter);
            case 6:
                return toMap((V8Object) obj, v8Map, typeAdapter);
            case 7:
                return IGNORE;
            case 8:
                return new TypedArray((V8TypedArray) obj);
            default:
                throw new IllegalStateException("Cannot convert type " + V8Value.getStringRepresentation(i));
        }
    }

    private V8ObjectUtils() {
    }

    /* renamed from: com.eclipsesource.v8.utils.V8ObjectUtils$DefaultTypeAdapter */
    static class DefaultTypeAdapter implements TypeAdapter {
        DefaultTypeAdapter() {
        }

        @Override // com.eclipsesource.p057v8.utils.TypeAdapter
        public Object adapt(int i, Object obj) {
            return TypeAdapter.DEFAULT;
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: com.eclipsesource.v8.utils.V8ObjectUtils$ListWrapper */
    public static class ListWrapper {
        private List<? extends Object> list;

        public ListWrapper(List<? extends Object> list2) {
            this.list = list2;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof ListWrapper) || ((ListWrapper) obj).list != this.list) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return System.identityHashCode(this.list);
        }
    }
}
