package com.vivo.push.p424g;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;

/* renamed from: com.vivo.push.g.z */
/* loaded from: classes2.dex */
final class SettingsCache implements AbstractC4597i {

    /* renamed from: a */
    private ContentResolver f19271a;

    @Override // com.vivo.push.p424g.AbstractC4597i
    /* renamed from: a */
    public final boolean mo5101a(Context context) {
        if (!Device.m5152b()) {
            return false;
        }
        this.f19271a = context.getContentResolver();
        return true;
    }

    @Override // com.vivo.push.p424g.AbstractC4597i
    /* renamed from: a */
    public final String mo5100a(String str, String str2) {
        try {
            return Settings.System.getString(this.f19271a, str);
        } catch (Exception e) {
            e.printStackTrace();
            C4598s.m5126b("SettingsCache", "getString error by ".concat(String.valueOf(str)));
            return str2;
        }
    }

    @Override // com.vivo.push.p424g.AbstractC4597i
    /* renamed from: b */
    public final void mo5099b(String str, String str2) {
        try {
            Settings.System.putString(this.f19271a, str, str2);
        } catch (Exception e) {
            e.printStackTrace();
            C4598s.m5126b("SettingsCache", "putString error by ".concat(String.valueOf(str)));
        }
    }
}
