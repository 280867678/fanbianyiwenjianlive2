package com.google.firebase.crashlytics.internal.unity;

import android.content.Context;
import com.google.firebase.crashlytics.internal.common.CommonUtils;

/* loaded from: classes2.dex */
public class ResourceUnityVersionProvider implements UnityVersionProvider {

    /* renamed from: a */
    public final Context f27478a;

    /* renamed from: b */
    public boolean f27479b = false;

    /* renamed from: c */
    public String f27480c;

    public ResourceUnityVersionProvider(Context context) {
        this.f27478a = context;
    }

    @Override // com.google.firebase.crashlytics.internal.unity.UnityVersionProvider
    /* renamed from: a */
    public String mo15652a() {
        if (!this.f27479b) {
            this.f27480c = CommonUtils.m16455k(this.f27478a);
            this.f27479b = true;
        }
        String str = this.f27480c;
        if (str != null) {
            return str;
        }
        return null;
    }
}
