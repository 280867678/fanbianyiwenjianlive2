package com.lody.virtual.remote;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;

/* loaded from: classes2.dex */
public class StubActivityRecord {
    public ComponentName caller;
    public ActivityInfo info;
    public Intent intent;
    public int userId;

    public StubActivityRecord(Intent intent, ActivityInfo activityInfo, ComponentName componentName, int i) {
        this.intent = intent;
        this.info = activityInfo;
        this.caller = componentName;
        this.userId = i;
    }

    public void saveToIntent(Intent intent) {
        intent.putExtra("_VA_|_intent_", this.intent);
        intent.putExtra("_VA_|_info_", this.info);
        intent.putExtra("_VA_|_caller_", this.caller);
        intent.putExtra("_VA_|_user_id_", this.userId);
    }

    public StubActivityRecord(Intent intent) {
        this.intent = (Intent) intent.getParcelableExtra("_VA_|_intent_");
        this.info = (ActivityInfo) intent.getParcelableExtra("_VA_|_info_");
        this.caller = (ComponentName) intent.getParcelableExtra("_VA_|_caller_");
        this.userId = intent.getIntExtra("_VA_|_user_id_", 0);
    }
}
