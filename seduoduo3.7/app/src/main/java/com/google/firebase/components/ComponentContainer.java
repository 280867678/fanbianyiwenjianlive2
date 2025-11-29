package com.google.firebase.components;

import com.google.firebase.inject.Provider;
import java.util.Set;

/* compiled from: com.google.firebase:firebase-components@@16.0.0 */
/* loaded from: classes2.dex */
public interface ComponentContainer {
    /* renamed from: a */
    <T> T mo16564a(Class<T> cls);

    /* renamed from: b */
    <T> Provider<Set<T>> mo16563b(Class<T> cls);

    /* renamed from: c */
    <T> Set<T> mo16562c(Class<T> cls);

    /* renamed from: d */
    <T> Provider<T> mo16561d(Class<T> cls);
}
