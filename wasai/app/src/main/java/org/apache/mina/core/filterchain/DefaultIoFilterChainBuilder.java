package org.apache.mina.core.filterchain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import org.apache.mina.core.filterchain.IoFilter;
import org.apache.mina.core.filterchain.IoFilterChain;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: classes2.dex */
public class DefaultIoFilterChainBuilder implements IoFilterChainBuilder {
    private static final Logger LOGGER = LoggerFactory.getLogger(DefaultIoFilterChainBuilder.class);
    private final List<IoFilterChain.Entry> entries;

    public DefaultIoFilterChainBuilder() {
        this.entries = new CopyOnWriteArrayList();
    }

    public DefaultIoFilterChainBuilder(DefaultIoFilterChainBuilder defaultIoFilterChainBuilder) {
        if (defaultIoFilterChainBuilder != null) {
            this.entries = new CopyOnWriteArrayList(defaultIoFilterChainBuilder.entries);
            return;
        }
        throw new IllegalArgumentException("filterChain");
    }

    public IoFilterChain.Entry getEntry(String str) {
        for (IoFilterChain.Entry entry : this.entries) {
            if (entry.getName().equals(str)) {
                return entry;
            }
        }
        return null;
    }

    public IoFilterChain.Entry getEntry(IoFilter ioFilter) {
        for (IoFilterChain.Entry entry : this.entries) {
            if (entry.getFilter() == ioFilter) {
                return entry;
            }
        }
        return null;
    }

    public IoFilterChain.Entry getEntry(Class<? extends IoFilter> cls) {
        for (IoFilterChain.Entry entry : this.entries) {
            if (cls.isAssignableFrom(entry.getFilter().getClass())) {
                return entry;
            }
        }
        return null;
    }

    public IoFilter get(String str) {
        IoFilterChain.Entry entry = getEntry(str);
        if (entry == null) {
            return null;
        }
        return entry.getFilter();
    }

    public IoFilter get(Class<? extends IoFilter> cls) {
        IoFilterChain.Entry entry = getEntry(cls);
        if (entry == null) {
            return null;
        }
        return entry.getFilter();
    }

    public List<IoFilterChain.Entry> getAll() {
        return new ArrayList(this.entries);
    }

    public List<IoFilterChain.Entry> getAllReversed() {
        List<IoFilterChain.Entry> all = getAll();
        Collections.reverse(all);
        return all;
    }

    public boolean contains(String str) {
        return getEntry(str) != null;
    }

    public boolean contains(IoFilter ioFilter) {
        return getEntry(ioFilter) != null;
    }

    public boolean contains(Class<? extends IoFilter> cls) {
        return getEntry(cls) != null;
    }

    public synchronized void addFirst(String str, IoFilter ioFilter) {
        register(0, new EntryImpl(str, ioFilter));
    }

    public synchronized void addLast(String str, IoFilter ioFilter) {
        register(this.entries.size(), new EntryImpl(str, ioFilter));
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0020, code lost:
        register(r0.previousIndex(), new org.apache.mina.core.filterchain.DefaultIoFilterChainBuilder.EntryImpl(r2, r4, r5, null));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void addBefore(java.lang.String r3, java.lang.String r4, org.apache.mina.core.filterchain.IoFilter r5) {
        /*
            r2 = this;
            monitor-enter(r2)
            r2.checkBaseName(r3)     // Catch: all -> 0x002f
            java.util.List<org.apache.mina.core.filterchain.IoFilterChain$Entry> r0 = r2.entries     // Catch: all -> 0x002f
            java.util.ListIterator r0 = r0.listIterator()     // Catch: all -> 0x002f
        L_0x000a:
            boolean r1 = r0.hasNext()     // Catch: all -> 0x002f
            if (r1 == 0) goto L_0x002d
            java.lang.Object r1 = r0.next()     // Catch: all -> 0x002f
            org.apache.mina.core.filterchain.IoFilterChain$Entry r1 = (org.apache.mina.core.filterchain.IoFilterChain.Entry) r1     // Catch: all -> 0x002f
            java.lang.String r1 = r1.getName()     // Catch: all -> 0x002f
            boolean r1 = r1.equals(r3)     // Catch: all -> 0x002f
            if (r1 == 0) goto L_0x000a
            int r3 = r0.previousIndex()     // Catch: all -> 0x002f
            org.apache.mina.core.filterchain.DefaultIoFilterChainBuilder$EntryImpl r0 = new org.apache.mina.core.filterchain.DefaultIoFilterChainBuilder$EntryImpl     // Catch: all -> 0x002f
            r1 = 0
            r0.<init>(r4, r5)     // Catch: all -> 0x002f
            r2.register(r3, r0)     // Catch: all -> 0x002f
        L_0x002d:
            monitor-exit(r2)
            return
        L_0x002f:
            r3 = move-exception
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.mina.core.filterchain.DefaultIoFilterChainBuilder.addBefore(java.lang.String, java.lang.String, org.apache.mina.core.filterchain.IoFilter):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0020, code lost:
        register(r0.nextIndex(), new org.apache.mina.core.filterchain.DefaultIoFilterChainBuilder.EntryImpl(r2, r4, r5, null));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void addAfter(java.lang.String r3, java.lang.String r4, org.apache.mina.core.filterchain.IoFilter r5) {
        /*
            r2 = this;
            monitor-enter(r2)
            r2.checkBaseName(r3)     // Catch: all -> 0x002f
            java.util.List<org.apache.mina.core.filterchain.IoFilterChain$Entry> r0 = r2.entries     // Catch: all -> 0x002f
            java.util.ListIterator r0 = r0.listIterator()     // Catch: all -> 0x002f
        L_0x000a:
            boolean r1 = r0.hasNext()     // Catch: all -> 0x002f
            if (r1 == 0) goto L_0x002d
            java.lang.Object r1 = r0.next()     // Catch: all -> 0x002f
            org.apache.mina.core.filterchain.IoFilterChain$Entry r1 = (org.apache.mina.core.filterchain.IoFilterChain.Entry) r1     // Catch: all -> 0x002f
            java.lang.String r1 = r1.getName()     // Catch: all -> 0x002f
            boolean r1 = r1.equals(r3)     // Catch: all -> 0x002f
            if (r1 == 0) goto L_0x000a
            int r3 = r0.nextIndex()     // Catch: all -> 0x002f
            org.apache.mina.core.filterchain.DefaultIoFilterChainBuilder$EntryImpl r0 = new org.apache.mina.core.filterchain.DefaultIoFilterChainBuilder$EntryImpl     // Catch: all -> 0x002f
            r1 = 0
            r0.<init>(r4, r5)     // Catch: all -> 0x002f
            r2.register(r3, r0)     // Catch: all -> 0x002f
        L_0x002d:
            monitor-exit(r2)
            return
        L_0x002f:
            r3 = move-exception
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.mina.core.filterchain.DefaultIoFilterChainBuilder.addAfter(java.lang.String, java.lang.String, org.apache.mina.core.filterchain.IoFilter):void");
    }

    public synchronized IoFilter remove(String str) {
        IoFilterChain.Entry next;
        try {
            if (str != null) {
                ListIterator<IoFilterChain.Entry> listIterator = this.entries.listIterator();
                while (listIterator.hasNext()) {
                    next = listIterator.next();
                    if (next.getName().equals(str)) {
                        this.entries.remove(listIterator.previousIndex());
                    }
                }
                throw new IllegalArgumentException("Unknown filter name: " + str);
            }
            throw new IllegalArgumentException("name");
        } catch (Throwable th) {
            throw th;
        }
        return next.getFilter();
    }

    public synchronized IoFilter remove(IoFilter ioFilter) {
        IoFilterChain.Entry next;
        try {
            if (ioFilter != null) {
                ListIterator<IoFilterChain.Entry> listIterator = this.entries.listIterator();
                while (listIterator.hasNext()) {
                    next = listIterator.next();
                    if (next.getFilter() == ioFilter) {
                        this.entries.remove(listIterator.previousIndex());
                    }
                }
                throw new IllegalArgumentException("Filter not found: " + ioFilter.getClass().getName());
            }
            throw new IllegalArgumentException("filter");
        } catch (Throwable th) {
            throw th;
        }
        return next.getFilter();
    }

    public synchronized IoFilter remove(Class<? extends IoFilter> cls) {
        IoFilterChain.Entry next;
        try {
            if (cls != null) {
                ListIterator<IoFilterChain.Entry> listIterator = this.entries.listIterator();
                while (listIterator.hasNext()) {
                    next = listIterator.next();
                    if (cls.isAssignableFrom(next.getFilter().getClass())) {
                        this.entries.remove(listIterator.previousIndex());
                    }
                }
                throw new IllegalArgumentException("Filter not found: " + cls.getName());
            }
            throw new IllegalArgumentException("filterType");
        } catch (Throwable th) {
            throw th;
        }
        return next.getFilter();
    }

    public synchronized IoFilter replace(String str, IoFilter ioFilter) {
        IoFilter filter;
        checkBaseName(str);
        EntryImpl entryImpl = (EntryImpl) getEntry(str);
        filter = entryImpl.getFilter();
        entryImpl.setFilter(ioFilter);
        return filter;
    }

    public synchronized void replace(IoFilter ioFilter, IoFilter ioFilter2) {
        for (IoFilterChain.Entry entry : this.entries) {
            if (entry.getFilter() == ioFilter) {
                ((EntryImpl) entry).setFilter(ioFilter2);
            }
        }
        throw new IllegalArgumentException("Filter not found: " + ioFilter.getClass().getName());
    }

    public synchronized void replace(Class<? extends IoFilter> cls, IoFilter ioFilter) {
        for (IoFilterChain.Entry entry : this.entries) {
            if (cls.isAssignableFrom(entry.getFilter().getClass())) {
                ((EntryImpl) entry).setFilter(ioFilter);
            }
        }
        throw new IllegalArgumentException("Filter not found: " + cls.getName());
    }

    public synchronized void clear() {
        this.entries.clear();
    }

    public void setFilters(Map<String, ? extends IoFilter> map) {
        if (map == null) {
            throw new IllegalArgumentException("filters");
        } else if (isOrderedMap(map)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                if (entry.getKey() == null) {
                    throw new IllegalArgumentException("filters contains a null key.");
                } else if (entry.getValue() == null) {
                    throw new IllegalArgumentException("filters contains a null value.");
                }
            }
            synchronized (this) {
                clear();
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    addLast((String) entry2.getKey(), (IoFilter) entry2.getValue());
                }
            }
        } else {
            throw new IllegalArgumentException("filters is not an ordered map. Please try " + LinkedHashMap.class.getName() + ".");
        }
    }

    private boolean isOrderedMap(Map<String, ? extends IoFilter> map) {
        String valueOf;
        Class<?> cls = map.getClass();
        if (LinkedHashMap.class.isAssignableFrom(cls)) {
            if (LOGGER.isDebugEnabled()) {
                LOGGER.debug("{} is an ordered map.", cls.getSimpleName());
            }
            return true;
        }
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("{} is not a {}", cls.getName(), LinkedHashMap.class.getSimpleName());
        }
        Class<?> cls2 = cls;
        while (true) {
            if (cls2 != null) {
                for (Class<?> cls3 : cls2.getInterfaces()) {
                    if (cls3.getName().endsWith("OrderedMap")) {
                        if (LOGGER.isDebugEnabled()) {
                            LOGGER.debug("{} is an ordered map (guessed from that it implements OrderedMap interface.)", cls.getSimpleName());
                        }
                        return true;
                    }
                }
                cls2 = cls2.getSuperclass();
            } else {
                if (LOGGER.isDebugEnabled()) {
                    LOGGER.debug("{} doesn't implement OrderedMap interface.", cls.getName());
                }
                LOGGER.debug("Last resort; trying to create a new map instance with a default constructor and test if insertion order is maintained.");
                try {
                    Map map2 = (Map) cls.newInstance();
                    Random random = new Random();
                    ArrayList arrayList = new ArrayList();
                    IoFilterAdapter ioFilterAdapter = new IoFilterAdapter();
                    for (int i = 0; i < 65536; i++) {
                        do {
                            valueOf = String.valueOf(random.nextInt());
                        } while (map2.containsKey(valueOf));
                        map2.put(valueOf, ioFilterAdapter);
                        arrayList.add(valueOf);
                        Iterator it2 = arrayList.iterator();
                        for (Object obj : map2.keySet()) {
                            if (!((String) it2.next()).equals(obj)) {
                                if (LOGGER.isDebugEnabled()) {
                                    LOGGER.debug("The specified map didn't pass the insertion order test after {} tries.", Integer.valueOf(i + 1));
                                }
                                return false;
                            }
                        }
                    }
                    LOGGER.debug("The specified map passed the insertion order test.");
                    return true;
                } catch (Exception e) {
                    if (LOGGER.isDebugEnabled()) {
                        LOGGER.debug("Failed to create a new map instance of '{}'.", cls.getName(), e);
                    }
                    return false;
                }
            }
        }
    }

    @Override // org.apache.mina.core.filterchain.IoFilterChainBuilder
    public void buildFilterChain(IoFilterChain ioFilterChain) throws Exception {
        for (IoFilterChain.Entry entry : this.entries) {
            ioFilterChain.addLast(entry.getName(), entry.getFilter());
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{ ");
        boolean z = true;
        for (IoFilterChain.Entry entry : this.entries) {
            if (!z) {
                sb.append(", ");
            } else {
                z = false;
            }
            sb.append('(');
            sb.append(entry.getName());
            sb.append(':');
            sb.append(entry.getFilter());
            sb.append(')');
        }
        if (z) {
            sb.append("empty");
        }
        sb.append(" }");
        return sb.toString();
    }

    private void checkBaseName(String str) {
        if (str == null) {
            throw new IllegalArgumentException("baseName");
        } else if (!contains(str)) {
            throw new IllegalArgumentException("Unknown filter name: " + str);
        }
    }

    private void register(int i, IoFilterChain.Entry entry) {
        if (!contains(entry.getName())) {
            this.entries.add(i, entry);
            return;
        }
        throw new IllegalArgumentException("Other filter is using the same name: " + entry.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public final class EntryImpl implements IoFilterChain.Entry {
        private volatile IoFilter filter;
        private final String name;

        private EntryImpl(String str, IoFilter ioFilter) {
            if (str == null) {
                throw new IllegalArgumentException("name");
            } else if (ioFilter != null) {
                this.name = str;
                this.filter = ioFilter;
            } else {
                throw new IllegalArgumentException("filter");
            }
        }

        @Override // org.apache.mina.core.filterchain.IoFilterChain.Entry
        public String getName() {
            return this.name;
        }

        @Override // org.apache.mina.core.filterchain.IoFilterChain.Entry
        public IoFilter getFilter() {
            return this.filter;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFilter(IoFilter ioFilter) {
            this.filter = ioFilter;
        }

        @Override // org.apache.mina.core.filterchain.IoFilterChain.Entry
        public IoFilter.NextFilter getNextFilter() {
            throw new IllegalStateException();
        }

        public String toString() {
            return "(" + getName() + ':' + this.filter + ')';
        }

        @Override // org.apache.mina.core.filterchain.IoFilterChain.Entry
        public void addAfter(String str, IoFilter ioFilter) {
            DefaultIoFilterChainBuilder.this.addAfter(getName(), str, ioFilter);
        }

        @Override // org.apache.mina.core.filterchain.IoFilterChain.Entry
        public void addBefore(String str, IoFilter ioFilter) {
            DefaultIoFilterChainBuilder.this.addBefore(getName(), str, ioFilter);
        }

        @Override // org.apache.mina.core.filterchain.IoFilterChain.Entry
        public void remove() {
            DefaultIoFilterChainBuilder.this.remove(getName());
        }

        @Override // org.apache.mina.core.filterchain.IoFilterChain.Entry
        public void replace(IoFilter ioFilter) {
            DefaultIoFilterChainBuilder.this.replace(getName(), ioFilter);
        }
    }
}
