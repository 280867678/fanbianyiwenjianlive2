package org.apache.mina.filter.executor;

import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.core.session.IoEvent;
import org.apache.mina.core.write.WriteRequest;

/* loaded from: classes2.dex */
public class DefaultIoEventSizeEstimator implements IoEventSizeEstimator {
    private final ConcurrentMap<Class<?>, Integer> class2size = new ConcurrentHashMap();

    public DefaultIoEventSizeEstimator() {
        this.class2size.put(Boolean.TYPE, 4);
        this.class2size.put(Byte.TYPE, 1);
        this.class2size.put(Character.TYPE, 2);
        this.class2size.put(Integer.TYPE, 4);
        this.class2size.put(Short.TYPE, 2);
        this.class2size.put(Long.TYPE, 8);
        this.class2size.put(Float.TYPE, 4);
        this.class2size.put(Double.TYPE, 8);
        this.class2size.put(Void.TYPE, 0);
    }

    @Override // org.apache.mina.filter.executor.IoEventSizeEstimator
    public int estimateSize(IoEvent ioEvent) {
        return estimateSize((Object) ioEvent) + estimateSize(ioEvent.getParameter());
    }

    public int estimateSize(Object obj) {
        if (obj == null) {
            return 8;
        }
        int estimateSize = estimateSize(obj.getClass(), null) + 8;
        if (obj instanceof IoBuffer) {
            estimateSize += ((IoBuffer) obj).remaining();
        } else if (obj instanceof WriteRequest) {
            estimateSize += estimateSize(((WriteRequest) obj).getMessage());
        } else if (obj instanceof CharSequence) {
            estimateSize += ((CharSequence) obj).length() << 1;
        } else if (obj instanceof Iterable) {
            for (Object obj2 : (Iterable) obj) {
                estimateSize += estimateSize(obj2);
            }
        }
        return align(estimateSize);
    }

    private int estimateSize(Class<?> cls, Set<Class<?>> set) {
        Field[] declaredFields;
        Integer num = this.class2size.get(cls);
        if (num != null) {
            return num.intValue();
        }
        if (set == null) {
            set = new HashSet<>();
        } else if (set.contains(cls)) {
            return 0;
        }
        set.add(cls);
        Class<?> cls2 = cls;
        int i = 8;
        while (cls2 != null) {
            int i2 = i;
            for (Field field : cls2.getDeclaredFields()) {
                if ((field.getModifiers() & 8) == 0) {
                    i2 += estimateSize(field.getType(), set);
                }
            }
            cls2 = cls2.getSuperclass();
            i = i2;
        }
        set.remove(cls);
        int align = align(i);
        Integer putIfAbsent = this.class2size.putIfAbsent(cls, Integer.valueOf(align));
        return putIfAbsent != null ? putIfAbsent.intValue() : align;
    }

    private static int align(int i) {
        return i % 8 != 0 ? ((i / 8) + 1) * 8 : i;
    }
}
