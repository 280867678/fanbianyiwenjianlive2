package d.l.c;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class z2 extends b3 {
    public z2(Context context, int i2) {
        super(context, i2);
    }

    private String b() {
        Bundle extras;
        StringBuilder sb = new StringBuilder();
        try {
            Intent registerReceiver = this.f10079d.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (!(registerReceiver == null || (extras = registerReceiver.getExtras()) == null)) {
                Set<String> keySet = extras.keySet();
                JSONObject jSONObject = new JSONObject();
                if (keySet != null && keySet.size() > 0) {
                    for (String str : keySet) {
                        if (!TextUtils.isEmpty(str)) {
                            try {
                                jSONObject.put(str, String.valueOf(extras.get(str)));
                            } catch (Exception unused) {
                            }
                        }
                    }
                    sb.append(jSONObject);
                }
            }
        } catch (Exception unused2) {
        }
        return sb.toString();
    }

    @Override // d.l.c.b3, d.l.c.j.a
    /* renamed from: a */
    public int mo6002a() {
        return 20;
    }

    @Override // d.l.c.b3, d.l.c.j.a
    /* renamed from: a  reason: collision with other method in class */
    public q6 mo6002a() {
        return q6.Battery;
    }

    @Override // d.l.c.b3, d.l.c.j.a
    /* renamed from: a */
    public String mo6002a() {
        return b();
    }
}
