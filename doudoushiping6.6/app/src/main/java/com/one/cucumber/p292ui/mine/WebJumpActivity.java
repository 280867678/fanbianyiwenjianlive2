package com.one.cucumber.p292ui.mine;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.p022v7.app.AppCompatActivity;
import com.one.cucumber.p292ui.StartActivity;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.List;

/* renamed from: com.one.cucumber.ui.mine.WebJumpActivity */
/* loaded from: classes4.dex */
public class WebJumpActivity extends AppCompatActivity {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!m38532a(getApplicationContext())) {
            startActivity(new Intent(this, StartActivity.class));
        }
        finish();
    }

    /* renamed from: a */
    private boolean m38532a(Context context) {
        try {
            String name = getClass().getName();
            String packageName = getPackageName();
            List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningTasks(10);
            runningTasks.size();
            for (ActivityManager.RunningTaskInfo runningTaskInfo : runningTasks) {
                if (!runningTaskInfo.baseActivity.getClassName().equals(name) && runningTaskInfo.baseActivity.getPackageName().equals(packageName)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
