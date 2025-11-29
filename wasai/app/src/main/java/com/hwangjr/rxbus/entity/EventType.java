package com.hwangjr.rxbus.entity;

/* loaded from: classes.dex */
public class EventType {
    private final Class<?> clazz;
    private final int hashCode;
    private final String tag;

    public EventType(String str, Class<?> cls) {
        if (str == null) {
            throw new NullPointerException("EventType Tag cannot be null.");
        } else if (cls != null) {
            this.tag = str;
            this.clazz = cls;
            this.hashCode = ((str.hashCode() + 31) * 31) + cls.hashCode();
        } else {
            throw new NullPointerException("EventType Clazz cannot be null.");
        }
    }

    public String toString() {
        return "[EventType " + this.tag + " && " + this.clazz + "]";
    }

    public int hashCode() {
        return this.hashCode;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        EventType eventType = (EventType) obj;
        return this.tag.equals(eventType.tag) && this.clazz == eventType.clazz;
    }
}
