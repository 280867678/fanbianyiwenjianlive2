package com.lody.virtual.client.stub;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.lody.virtual.client.ipc.VActivityManager;
import com.lody.virtual.remote.StubActivityRecord;

/* loaded from: classes2.dex */
public class StubPendingActivity extends Activity {
    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        finish();
        StubActivityRecord stubActivityRecord = new StubActivityRecord(getIntent());
        Intent intent = stubActivityRecord.intent;
        if (intent != null) {
            intent.addFlags(33554432);
            VActivityManager.get().startActivity(stubActivityRecord.intent, stubActivityRecord.userId);
        }
    }
}
