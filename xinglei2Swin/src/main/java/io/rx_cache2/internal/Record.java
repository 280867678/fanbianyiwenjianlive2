package io.rx_cache2.internal;

import io.rx_cache2.Source;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public final class Record<T> {
    private final T data;
    private final String dataClassName;
    private final String dataCollectionClassName;
    private final String dataKeyMapClassName;
    private Boolean expirable;
    private Long lifeTime;
    private transient float sizeOnMb;
    private Source source;
    private final long timeAtWhichWasPersisted;

    Record(T t) {
        this(t, Boolean.valueOf(true), null);
    }

    public Record() {
        this.data = null;
        this.timeAtWhichWasPersisted = 0;
        this.dataClassName = null;
        this.dataCollectionClassName = null;
        this.dataKeyMapClassName = null;
        this.expirable = Boolean.valueOf(true);
    }

    public Record(T t, Boolean bool, Long l) {
        this.data = t;
        this.expirable = bool;
        this.lifeTime = l;
        this.timeAtWhichWasPersisted = System.currentTimeMillis();
        this.source = Source.MEMORY;
        bool = Collection.class.isAssignableFrom(t.getClass());
        l = t.getClass().isArray();
        boolean isAssignableFrom = Map.class.isAssignableFrom(t.getClass());
        String str = null;
        if (bool != null) {
            this.dataKeyMapClassName = null;
            List list = (List) t;
            if (list.size() > null) {
                this.dataCollectionClassName = List.class.getName();
                this.dataClassName = list.get(0).getClass().getName();
                return;
            }
            this.dataClassName = null;
            this.dataCollectionClassName = null;
        } else if (l != null) {
            this.dataKeyMapClassName = null;
            Object[] objArr = (Object[]) t;
            if (objArr.length > null) {
                this.dataClassName = objArr[0].getClass().getName();
                this.dataCollectionClassName = t.getClass().getName();
                return;
            }
            this.dataClassName = null;
            this.dataCollectionClassName = null;
        } else if (isAssignableFrom) {
            Map map = (Map) t;
            if (map.size() > null) {
                this.dataCollectionClassName = Map.class.getName();
                t = map.entrySet().iterator();
                Entry entry = (Entry) t.next();
                l = entry.getValue().getClass();
                bool = entry.getKey().getClass();
                while (true) {
                    if (!t.hasNext()) {
                        if (l == null && bool == null) {
                        }
                    }
                    Entry entry2 = (Entry) t.next();
                    if (!(bool == null || bool == entry2.getKey().getClass())) {
                        bool = null;
                    }
                    if (!(l == null || l == entry2.getValue().getClass())) {
                        l = null;
                    }
                }
                if (l == null) {
                }
                this.dataClassName = l == null ? l.getName() : null;
                if (bool != null) {
                    str = bool.getName();
                }
                this.dataKeyMapClassName = str;
                return;
            }
            this.dataClassName = null;
            this.dataCollectionClassName = null;
            this.dataKeyMapClassName = null;
        } else {
            this.dataKeyMapClassName = null;
            this.dataClassName = t.getClass().getName();
            this.dataCollectionClassName = null;
        }
    }

    public Source getSource() {
        return this.source;
    }

    public void setSource(Source source) {
        this.source = source;
    }

    public T getData() {
        return this.data;
    }

    public long getTimeAtWhichWasPersisted() {
        return this.timeAtWhichWasPersisted;
    }

    public Long getLifeTime() {
        return this.lifeTime;
    }

    public void setLifeTime(Long l) {
        this.lifeTime = l;
    }

    public float getSizeOnMb() {
        return this.sizeOnMb;
    }

    public void setSizeOnMb(float f) {
        this.sizeOnMb = f;
    }

    public String getDataClassName() {
        return this.dataClassName;
    }

    public String getDataCollectionClassName() {
        return this.dataCollectionClassName;
    }

    public String getDataKeyMapClassName() {
        return this.dataKeyMapClassName;
    }

    public Boolean getExpirable() {
        return this.expirable;
    }

    public void setExpirable(Boolean bool) {
        this.expirable = bool;
    }
}
