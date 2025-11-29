package com.google.firebase.components;

import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.Arrays;
import java.util.List;

/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
@KeepForSdk
/* loaded from: classes2.dex */
public class DependencyCycleException extends DependencyException {
    private final List<C4405b<?>> componentsInCycle;

    @KeepForSdk
    public DependencyCycleException(List<C4405b<?>> list) {
        super("Dependency cycle detected: " + Arrays.toString(list.toArray()));
        this.componentsInCycle = list;
    }

    @KeepForSdk
    public List<C4405b<?>> getComponentsInCycle() {
        return this.componentsInCycle;
    }
}
