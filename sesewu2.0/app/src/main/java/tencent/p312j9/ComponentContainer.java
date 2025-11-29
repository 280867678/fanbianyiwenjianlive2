package tencent.p312j9;

import java.util.Set;
import tencent.p220ga.Deferred;
import tencent.p220ga.Provider;

/* renamed from: tencent.j9.o */
/* loaded from: classes.dex */
public interface ComponentContainer {
    /* renamed from: a */
    <T> T mo7753a(Class<T> cls);

    /* renamed from: b */
    <T> Set<T> mo7752b(Class<T> cls);

    /* renamed from: c */
    <T> Provider<T> mo7751c(Class<T> cls);

    /* renamed from: d */
    <T> Provider<Set<T>> mo7750d(Class<T> cls);

    /* renamed from: e */
    <T> Deferred<T> mo7749e(Class<T> cls);
}
