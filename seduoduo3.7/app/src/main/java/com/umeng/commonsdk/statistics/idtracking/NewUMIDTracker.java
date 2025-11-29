package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.h */
/* loaded from: classes2.dex */
public class NewUMIDTracker extends AbstractIdTracker {

    /* renamed from: f */
    public Context f34838f;

    public NewUMIDTracker(Context context) {
        super("newumid");
        this.f34838f = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractIdTracker
    /* renamed from: f */
    public String mo6520f() {
        return UMEnvelopeBuild.m7100a(this.f34838f, "umid", (String) null);
    }
}
