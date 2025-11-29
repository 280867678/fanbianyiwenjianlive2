package android.support.p019v4.content;

import android.content.Intent;
import android.os.Build;
import android.support.annotation.AbstractC0208af;

/* renamed from: android.support.v4.content.IntentCompat */
/* loaded from: classes3.dex */
public final class IntentCompat {
    public static final String CATEGORY_LEANBACK_LAUNCHER = "android.intent.category.LEANBACK_LAUNCHER";
    public static final String EXTRA_HTML_TEXT = "android.intent.extra.HTML_TEXT";
    public static final String EXTRA_START_PLAYBACK = "android.intent.extra.START_PLAYBACK";

    private IntentCompat() {
    }

    @AbstractC0208af
    public static Intent makeMainSelectorActivity(@AbstractC0208af String str, @AbstractC0208af String str2) {
        if (Build.VERSION.SDK_INT >= 15) {
            return Intent.makeMainSelectorActivity(str, str2);
        }
        Intent intent = new Intent(str);
        intent.addCategory(str2);
        return intent;
    }
}
