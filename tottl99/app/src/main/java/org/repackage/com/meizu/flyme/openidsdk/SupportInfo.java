package org.repackage.com.meizu.flyme.openidsdk;

import android.text.TextUtils;

/* loaded from: classes2.dex */
class SupportInfo {

    /* renamed from: a */
    String f27993a;

    /* renamed from: b */
    Boolean f27994b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo26497a(boolean z) {
        this.f27994b = Boolean.valueOf(z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean mo26498a() {
        return this.f27994b != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean mo26499a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return TextUtils.equals(this.f27993a, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void mo26500b(String str) {
        this.f27993a = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean mo26501b() {
        Boolean bool = this.f27994b;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
