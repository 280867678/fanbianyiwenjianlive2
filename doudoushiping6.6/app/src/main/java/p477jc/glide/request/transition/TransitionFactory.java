package p477jc.glide.request.transition;

import p477jc.glide.load.DataSource;

/* renamed from: jc.glide.request.transition.TransitionFactory */
/* loaded from: classes.dex */
public interface TransitionFactory<R> {
    Transition<R> build(DataSource dataSource, boolean z);
}
