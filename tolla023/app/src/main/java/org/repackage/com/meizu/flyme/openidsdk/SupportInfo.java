package org.repackage.com.meizu.flyme.openidsdk;

import android.text.TextUtils;

/* loaded from: classes2.dex */
class SupportInfo {

    /* renamed from: a */
    String f31740a;

    /* renamed from: b */
    Boolean f31741b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m81a(boolean z) {
        this.f31741b = Boolean.valueOf(z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m83a() {
        return this.f31741b != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m82a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return TextUtils.equals(this.f31740a, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m79b(String str) {
        this.f31740a = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m80b() {
        Boolean bool = this.f31741b;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
