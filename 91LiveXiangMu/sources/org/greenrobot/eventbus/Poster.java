package org.greenrobot.eventbus;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public interface Poster {
    void enqueue(Subscription subscription, Object obj);
}
