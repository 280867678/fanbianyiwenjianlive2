package p067e.p304t.p305a.p316h.p328f.p352k.p402w;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.support.annotation.Nullable;
import android.support.p001v4.app.Fragment;
import com.slzhibo.library.p018ui.view.widget.matisse.MimeType;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Set;

/* renamed from: e.t.a.h.f.k.w.a */
/* loaded from: classes2.dex */
public final class Matisse {

    /* renamed from: a */
    public final WeakReference<Activity> f19696a;

    /* renamed from: b */
    public final WeakReference<Fragment> f19697b;

    public Matisse(Activity activity) {
        this(activity, null);
    }

    /* renamed from: a */
    public static Matisse m2047a(Activity activity) {
        return new Matisse(activity);
    }

    /* renamed from: b */
    public static List<Uri> m2042b(Intent intent) {
        return intent.getParcelableArrayListExtra("extra_result_selection");
    }

    public Matisse(Activity activity, Fragment fragment) {
        this.f19696a = new WeakReference<>(activity);
        this.f19697b = new WeakReference<>(fragment);
    }

    /* renamed from: a */
    public static List<String> m2046a(Intent intent) {
        return intent.getStringArrayListExtra("extra_result_selection_path");
    }

    @Nullable
    /* renamed from: b */
    public Fragment m2043b() {
        WeakReference<Fragment> weakReference = this.f19697b;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* renamed from: a */
    public SelectionCreator m2045a(Set<MimeType> set) {
        return m2044a(set, true);
    }

    /* renamed from: a */
    public SelectionCreator m2044a(Set<MimeType> set, boolean z) {
        return new SelectionCreator(this, set, z);
    }

    @Nullable
    /* renamed from: a */
    public Activity m2048a() {
        return this.f19696a.get();
    }
}
