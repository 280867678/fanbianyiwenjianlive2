package com.google.firebase.crashlytics.internal.breadcrumbs;

import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.Logger;

/* loaded from: classes2.dex */
public class DisabledBreadcrumbSource implements BreadcrumbSource {
    @Override // com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbSource
    /* renamed from: a */
    public void mo16507a(@Nullable BreadcrumbHandler breadcrumbHandler) {
        Logger.m16548a().m16546a("Could not register handler for breadcrumbs events.");
    }
}
