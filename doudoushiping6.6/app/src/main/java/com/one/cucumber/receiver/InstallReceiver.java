package com.one.cucumber.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Environment;
import com.blankj.utilcode.util.C3669c;
import com.blankj.utilcode.util.C3706w;

/* loaded from: classes4.dex */
public class InstallReceiver extends BroadcastReceiver {

    /* renamed from: a */
    public static String f30771a;

    /* renamed from: b */
    public static long f30772b;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent.getAction().equals("android.intent.action.DOWNLOAD_COMPLETE") && intent.getLongExtra("extra_download_id", -1L) == f30772b) {
            m40632a();
        }
    }

    /* renamed from: a */
    private void m40632a() {
        String path = Environment.getExternalStoragePublicDirectory("/download/").getPath();
        f30771a = path + "/" + f30771a;
        if (C3706w.m58067b(f30771a)) {
            C3669c.m58779a(f30771a);
        }
    }
}
