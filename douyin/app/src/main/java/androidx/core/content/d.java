package androidx.core.content;

import android.content.Intent;
import android.os.Build;
import androidx.annotation.NonNull;

/* compiled from: IntentCompat.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public static final String f833a = "android.intent.extra.HTML_TEXT";

    /* renamed from: b  reason: collision with root package name */
    public static final String f834b = "android.intent.extra.START_PLAYBACK";

    /* renamed from: c  reason: collision with root package name */
    public static final String f835c = "android.intent.category.LEANBACK_LAUNCHER";

    private d() {
    }

    @NonNull
    public static Intent a(@NonNull String str, @NonNull String str2) {
        if (Build.VERSION.SDK_INT >= 15) {
            return Intent.makeMainSelectorActivity(str, str2);
        }
        Intent intent = new Intent(str);
        intent.addCategory(str2);
        return intent;
    }
}
