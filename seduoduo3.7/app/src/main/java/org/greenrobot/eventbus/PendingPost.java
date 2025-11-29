package org.greenrobot.eventbus;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class PendingPost {

    /* renamed from: a */
    public static final List<PendingPost> f44282a = new ArrayList();

    /* renamed from: b */
    public Object f44283b;

    /* renamed from: c */
    public Subscription f44284c;

    /* renamed from: d */
    public PendingPost f44285d;

    public PendingPost(Object obj, Subscription subscription) {
        this.f44283b = obj;
        this.f44284c = subscription;
    }

    /* renamed from: a */
    public static PendingPost m392a(Subscription subscription, Object obj) {
        synchronized (f44282a) {
            int size = f44282a.size();
            if (size <= 0) {
                return new PendingPost(obj, subscription);
            }
            PendingPost remove = f44282a.remove(size - 1);
            remove.f44283b = obj;
            remove.f44284c = subscription;
            remove.f44285d = null;
            return remove;
        }
    }

    /* renamed from: a */
    public static void m393a(PendingPost pendingPost) {
        pendingPost.f44283b = null;
        pendingPost.f44284c = null;
        pendingPost.f44285d = null;
        synchronized (f44282a) {
            if (f44282a.size() < 10000) {
                f44282a.add(pendingPost);
            }
        }
    }
}
