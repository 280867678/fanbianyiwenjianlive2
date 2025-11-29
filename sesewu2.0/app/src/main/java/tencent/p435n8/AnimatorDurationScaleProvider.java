package tencent.p435n8;

import android.content.ContentResolver;
import android.provider.Settings;

/* renamed from: tencent.n8.a */
/* loaded from: classes.dex */
public class AnimatorDurationScaleProvider {
    /* renamed from: a */
    public float m6821a(ContentResolver contentResolver) {
        return Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f);
    }
}
