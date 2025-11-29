package defpackage;

import android.support.annotation.CheckResult;
import android.support.annotation.NonNull;
import android.widget.TextView;
import com.jakewharton.rxbinding2.internal.a;

/* compiled from: RxTextView.java */
/* renamed from: vg  reason: default package */
/* loaded from: classes.dex */
public final class vg {
    @CheckResult
    @NonNull
    public static sg<CharSequence> a(@NonNull TextView textView) {
        a.a(textView, "view == null");
        return new wg(textView);
    }
}
