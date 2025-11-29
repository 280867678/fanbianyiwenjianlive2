package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import com.xiaomi.p445b.p446a.C16664a;
import com.xiaomi.push.AbstractC17060iq;

/* renamed from: com.xiaomi.mipush.sdk.bk */
/* loaded from: classes3.dex */
public class C16731bk {
    /* renamed from: a */
    public static <T extends AbstractC17060iq<T, ?>> void m21689a(Context context, C16664a aVar) {
        if (aVar != null) {
            Intent intent = new Intent();
            intent.setAction("action_cr_config");
            intent.putExtra("action_cr_event_switch", aVar.m22006c());
            intent.putExtra("action_cr_event_frequency", aVar.m22003f());
            intent.putExtra("action_cr_perf_switch", aVar.m22005d());
            intent.putExtra("action_cr_perf_frequency", aVar.m22002g());
            intent.putExtra("action_cr_event_en", aVar.m22007b());
            intent.putExtra("action_cr_max_file_size", aVar.m22004e());
            C16702al.m21843a(context).m21842a(intent);
        }
    }
}
