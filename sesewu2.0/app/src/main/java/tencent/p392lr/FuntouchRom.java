package tencent.p392lr;

import android.content.Context;
import android.provider.Settings;
import com.umeng.analytics.pro.UContent;
import tencent.p703vs.C5964j;

/* renamed from: tencent.lr.c */
/* loaded from: classes.dex */
public final class FuntouchRom extends BaseRom {
    @Override // tencent.p392lr.BaseRom
    /* renamed from: b */
    public boolean mo7118b(Context context) {
        C5964j.m2152f(context, UContent.f3484Q);
        return Settings.Secure.getInt(context.getContentResolver(), "navigation_gesture_on", -1) > 0;
    }
}
