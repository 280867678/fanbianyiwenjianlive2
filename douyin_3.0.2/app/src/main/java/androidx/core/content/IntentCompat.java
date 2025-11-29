package androidx.core.content;

import android.content.Intent;
import android.os.Build;
import androidx.annotation.NonNull;

/* renamed from: androidx.core.content.c */
/* loaded from: classes.dex */
public final class IntentCompat {

    /* renamed from: a */
    public static final String f3301a = "android.intent.extra.HTML_TEXT";

    /* renamed from: b */
    public static final String f3302b = "android.intent.extra.START_PLAYBACK";

    /* renamed from: c */
    public static final String f3303c = "android.intent.category.LEANBACK_LAUNCHER";

    private IntentCompat() {
    }

    @NonNull
    /* renamed from: a */
    public static Intent m35922a(@NonNull String str, @NonNull String str2) {
        if (Build.VERSION.SDK_INT >= 15) {
            return Intent.makeMainSelectorActivity(str, str2);
        }
        Intent intent = new Intent(str);
        intent.addCategory(str2);
        return intent;
    }
}
