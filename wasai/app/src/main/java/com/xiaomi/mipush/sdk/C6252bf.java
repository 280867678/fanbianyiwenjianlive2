package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import com.xiaomi.p449b.p450a.C6190a;
import com.xiaomi.push.AbstractC6582iq;

/* renamed from: com.xiaomi.mipush.sdk.bf */
/* loaded from: classes2.dex */
public class C6252bf {
    /* renamed from: a */
    public static <T extends AbstractC6582iq<T, ?>> void m2891a(Context context, C6190a aVar) {
        if (aVar != null) {
            Intent intent = new Intent();
            intent.setAction("action_cr_config");
            intent.putExtra("action_cr_event_switch", aVar.m3156c());
            intent.putExtra("action_cr_event_frequency", aVar.m3153f());
            intent.putExtra("action_cr_perf_switch", aVar.m3155d());
            intent.putExtra("action_cr_perf_frequency", aVar.m3152g());
            intent.putExtra("action_cr_event_en", aVar.m3157b());
            intent.putExtra("action_cr_max_file_size", aVar.m3154e());
            C6222af.m3023a(context).m3022a(intent);
        }
    }
}
