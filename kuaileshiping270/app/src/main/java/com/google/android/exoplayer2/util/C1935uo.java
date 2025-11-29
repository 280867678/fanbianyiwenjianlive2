package com.google.android.exoplayer2.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* renamed from: com.google.android.exoplayer2.util.uo */
/* loaded from: classes6.dex */
public class C1935uo extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if ("intent.action.ACTION_LEB_IPC".equals(intent.getAction())) {
            try {
                String stringExtra = intent.getStringExtra("leb_ipc_key");
                Object OooO00o = C1827ro.OooO0O0().OooO00o(intent);
                if (stringExtra != null && OooO00o != null) {
                    C1401fo.OooO00o(stringExtra).OooO00o(OooO00o);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
