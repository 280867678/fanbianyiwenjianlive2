package e.t.a.h.f.k.w;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import com.slzhibo.library.ui.view.widget.matisse.MimeType;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Set;

/* compiled from: Matisse.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference<Activity> f13628a;

    /* renamed from: b  reason: collision with root package name */
    public final WeakReference<Fragment> f13629b;

    public a(Activity activity) {
        this(activity, null);
    }

    public static a a(Activity activity) {
        return new a(activity);
    }

    public static List<Uri> b(Intent intent) {
        return intent.getParcelableArrayListExtra("extra_result_selection");
    }

    public a(Activity activity, Fragment fragment) {
        this.f13628a = new WeakReference<>(activity);
        this.f13629b = new WeakReference<>(fragment);
    }

    public static List<String> a(Intent intent) {
        return intent.getStringArrayListExtra("extra_result_selection_path");
    }

    @Nullable
    public Fragment b() {
        WeakReference<Fragment> weakReference = this.f13629b;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public b a(Set<MimeType> set) {
        return a(set, true);
    }

    public b a(Set<MimeType> set, boolean z) {
        return new b(this, set, z);
    }

    @Nullable
    public Activity a() {
        return this.f13628a.get();
    }
}
