package org.greenrobot.eventbus.meta;

import org.greenrobot.eventbus.EventBusException;
import org.greenrobot.eventbus.SubscriberMethod;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes3.dex */
public abstract class AbstractSubscriberInfo implements SubscriberInfo {

    /* renamed from: a */
    public final Class f44314a;

    /* renamed from: b */
    public final Class<? extends SubscriberInfo> f44315b;

    /* renamed from: a */
    public SubscriberMethod m374a(String str, Class<?> cls, ThreadMode threadMode, int i, boolean z) {
        try {
            return new SubscriberMethod(this.f44314a.getDeclaredMethod(str, cls), cls, threadMode, i, z);
        } catch (NoSuchMethodException e) {
            throw new EventBusException("Could not find subscriber method in " + this.f44314a + ". Maybe a missing ProGuard rule?", e);
        }
    }

    @Override // org.greenrobot.eventbus.meta.SubscriberInfo
    /* renamed from: b */
    public Class mo372b() {
        return this.f44314a;
    }

    @Override // org.greenrobot.eventbus.meta.SubscriberInfo
    /* renamed from: c */
    public SubscriberInfo mo371c() {
        Class<? extends SubscriberInfo> cls = this.f44315b;
        if (cls == null) {
            return null;
        }
        try {
            return cls.newInstance();
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(e2);
        }
    }
}
