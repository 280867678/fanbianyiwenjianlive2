package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.proguard.UMCommonContent;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.h */
/* loaded from: classes.dex */
public class NewUMIDTracker extends AbstractIdTracker {

    /* renamed from: a */
    private static final String f4661a = "newumid";

    /* renamed from: b */
    private Context f4662b;

    public NewUMIDTracker(Context context) {
        super(f4661a);
        this.f4662b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractIdTracker
    /* renamed from: f */
    public String mo10218f() {
        return UMEnvelopeBuild.imprintProperty(this.f4662b, UMCommonContent.f4368f, null);
    }
}
