package org.greenrobot.eventbus.p581a;

import org.greenrobot.eventbus.C21113n;
import org.greenrobot.eventbus.EventBusException;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: org.greenrobot.eventbus.a.a */
/* loaded from: classes.dex */
public abstract class AbstractC21088a implements AbstractC21090c {

    /* renamed from: a */
    private final Class f65473a;

    /* renamed from: b */
    private final Class<? extends AbstractC21090c> f65474b;

    /* renamed from: c */
    private final boolean f65475c;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC21088a(Class cls, Class<? extends AbstractC21090c> cls2, boolean z) {
        this.f65473a = cls;
        this.f65474b = cls2;
        this.f65475c = z;
    }

    @Override // org.greenrobot.eventbus.p581a.AbstractC21090c
    /* renamed from: a */
    public Class mo2912a() {
        return this.f65473a;
    }

    @Override // org.greenrobot.eventbus.p581a.AbstractC21090c
    /* renamed from: b */
    public AbstractC21090c mo2911b() {
        Class<? extends AbstractC21090c> cls = this.f65474b;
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

    @Override // org.greenrobot.eventbus.p581a.AbstractC21090c
    /* renamed from: c */
    public boolean mo2910c() {
        return this.f65475c;
    }

    /* renamed from: a */
    protected C21113n m2915a(String str, Class<?> cls) {
        return m2913a(str, cls, ThreadMode.POSTING, 0, false);
    }

    /* renamed from: a */
    protected C21113n m2914a(String str, Class<?> cls, ThreadMode threadMode) {
        return m2913a(str, cls, threadMode, 0, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public C21113n m2913a(String str, Class<?> cls, ThreadMode threadMode, int i, boolean z) {
        try {
            return new C21113n(this.f65473a.getDeclaredMethod(str, cls), cls, threadMode, i, z);
        } catch (NoSuchMethodException e) {
            throw new EventBusException("Could not find subscriber method in " + this.f65473a + ". Maybe a missing ProGuard rule?", e);
        }
    }
}
