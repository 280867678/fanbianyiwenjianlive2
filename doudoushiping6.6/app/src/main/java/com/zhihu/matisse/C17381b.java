package com.zhihu.matisse;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.Fragment;
import com.zhihu.matisse.p457ui.MatisseActivity;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Set;

/* renamed from: com.zhihu.matisse.b */
/* loaded from: classes3.dex */
public final class C17381b {

    /* renamed from: a */
    private final WeakReference<Activity> f55209a;

    /* renamed from: b */
    private final WeakReference<Fragment> f55210b;

    private C17381b(Activity activity) {
        this(activity, null);
    }

    private C17381b(Fragment fragment) {
        this(fragment.getActivity(), fragment);
    }

    private C17381b(Activity activity, Fragment fragment) {
        this.f55209a = new WeakReference<>(activity);
        this.f55210b = new WeakReference<>(fragment);
    }

    /* renamed from: a */
    public static C17381b m18542a(Activity activity) {
        return new C17381b(activity);
    }

    /* renamed from: a */
    public static C17381b m18540a(Fragment fragment) {
        return new C17381b(fragment);
    }

    /* renamed from: a */
    public static List<Uri> m18541a(Intent intent) {
        return intent.getParcelableArrayListExtra("extra_result_selection");
    }

    /* renamed from: b */
    public static List<String> m18536b(Intent intent) {
        return intent.getStringArrayListExtra("extra_result_selection_path");
    }

    /* renamed from: c */
    public static Bundle m18535c(Intent intent) {
        return intent.getBundleExtra(MatisseActivity.f55464c);
    }

    /* renamed from: a */
    public C17384c m18539a(Set<MimeType> set) {
        return m18538a(set, true);
    }

    /* renamed from: a */
    public C17384c m18538a(Set<MimeType> set, boolean z) {
        return new C17384c(this, set, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @AbstractC0209ag
    /* renamed from: a */
    public Activity m18543a() {
        return this.f55209a.get();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @AbstractC0209ag
    /* renamed from: b */
    public Fragment m18537b() {
        WeakReference<Fragment> weakReference = this.f55210b;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }
}
