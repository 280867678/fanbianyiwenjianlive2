package org.simple.eventbus;

import java.lang.reflect.Method;

/* loaded from: classes14.dex */
class TargetMethod {
    public EventType eventType;
    public Method method;
    public ThreadMode threadMode;

    public TargetMethod(Method method, EventType eventType, ThreadMode threadMode) {
        this.method = method;
        this.method.setAccessible(true);
        this.eventType = eventType;
        this.threadMode = threadMode;
    }

    public int hashCode() {
        EventType eventType = this.eventType;
        int i = 0;
        int hashCode = ((eventType == null ? 0 : eventType.hashCode()) + 31) * 31;
        Method method = this.method;
        if (method != null) {
            i = method.getName().hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TargetMethod.class != obj.getClass()) {
            return false;
        }
        TargetMethod targetMethod = (TargetMethod) obj;
        EventType eventType = this.eventType;
        if (eventType == null) {
            if (targetMethod.eventType != null) {
                return false;
            }
        } else if (!eventType.equals(targetMethod.eventType)) {
            return false;
        }
        Method method = this.method;
        if (method == null) {
            if (targetMethod.method != null) {
                return false;
            }
        } else if (!method.getName().equals(targetMethod.method.getName())) {
            return false;
        }
        return true;
    }
}
