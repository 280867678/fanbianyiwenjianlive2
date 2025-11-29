package org.greenrobot.eventbus.meta;

import org.greenrobot.eventbus.SubscriberMethod;

/* loaded from: classes3.dex */
public class SimpleSubscriberInfo extends AbstractSubscriberInfo {

    /* renamed from: c */
    public final SubscriberMethodInfo[] f44316c;

    @Override // org.greenrobot.eventbus.meta.SubscriberInfo
    /* renamed from: a */
    public synchronized SubscriberMethod[] mo373a() {
        SubscriberMethod[] subscriberMethodArr;
        int length = this.f44316c.length;
        subscriberMethodArr = new SubscriberMethod[length];
        for (int i = 0; i < length; i++) {
            SubscriberMethodInfo subscriberMethodInfo = this.f44316c[i];
            subscriberMethodArr[i] = m374a(subscriberMethodInfo.f44317a, subscriberMethodInfo.f44319c, subscriberMethodInfo.f44318b, subscriberMethodInfo.f44320d, subscriberMethodInfo.f44321e);
        }
        return subscriberMethodArr;
    }
}
