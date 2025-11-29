package androidx.core.content;

import android.content.Intent;
import android.os.Build;
import androidx.annotation.NonNull;

/* renamed from: androidx.core.content.d */
/* loaded from: classes.dex */
public final class IntentCompat {

    /* renamed from: a */
    public static final String f4658a = "android.intent.extra.HTML_TEXT";

    /* renamed from: b */
    public static final String f4659b = "android.intent.extra.START_PLAYBACK";

    /* renamed from: c */
    public static final String f4660c = "android.intent.category.LEANBACK_LAUNCHER";

    private IntentCompat() {
    }

    @NonNull
    /* renamed from: a */
    public static Intent m39718a(@NonNull String str, @NonNull String str2) {
        if (Build.VERSION.SDK_INT >= 15) {
            return Intent.makeMainSelectorActivity(str, str2);
        }
        Intent intent = new Intent(str);
        intent.addCategory(str2);
        return intent;
    }
}
