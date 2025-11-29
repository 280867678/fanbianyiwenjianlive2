package org.greenrobot.eventbus.util;

import android.annotation.TargetApi;
import android.app.Fragment;

/* loaded from: classes3.dex */
public abstract class ErrorDialogFragmentFactory<T> {

    /* renamed from: a */
    public final ErrorDialogConfig f44327a;

    @TargetApi(11)
    /* loaded from: classes3.dex */
    public static class Honeycomb extends ErrorDialogFragmentFactory<Fragment> {
    }

    /* loaded from: classes3.dex */
    public static class Support extends ErrorDialogFragmentFactory<androidx.fragment.app.Fragment> {
    }
}
