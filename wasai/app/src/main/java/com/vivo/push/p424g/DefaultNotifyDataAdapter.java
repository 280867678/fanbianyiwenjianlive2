package com.vivo.push.p424g;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import com.vivo.push.p423f.InsideNotificationItem;

/* renamed from: com.vivo.push.g.m */
/* loaded from: classes2.dex */
public final class DefaultNotifyDataAdapter implements BaseNotifyDataAdapter {

    /* renamed from: e */
    private static int f19233e;

    /* renamed from: f */
    private static int f19234f;

    /* renamed from: a */
    private Resources f19235a;

    /* renamed from: b */
    private String f19236b;

    /* renamed from: c */
    private String f19237c;

    /* renamed from: d */
    private String f19238d;

    /* renamed from: a */
    private static boolean m5165a(int i) {
        return (i == -1 || i == 0) ? false : true;
    }

    @Override // com.vivo.push.p424g.BaseNotifyDataAdapter
    /* renamed from: a */
    public final void mo5164a(Context context) {
        this.f19236b = context.getPackageName();
        this.f19235a = context.getResources();
        this.f19237c = Device.m5155a();
        this.f19238d = Build.VERSION.RELEASE;
    }

    @Override // com.vivo.push.p424g.BaseNotifyDataAdapter
    /* renamed from: a */
    public final int mo5166a() {
        if (m5165a(f19233e)) {
            return f19233e;
        }
        String str = this.f19238d;
        int a = !m5162a(str) ? -1 : m5161a(str, "_notifyicon");
        f19233e = a;
        if (m5165a(a)) {
            return f19233e;
        }
        for (String str2 = this.f19237c; !TextUtils.isEmpty(str2); str2 = str2.substring(0, str2.length() - 1)) {
            Resources resources = this.f19235a;
            int identifier = resources.getIdentifier("vivo_push_rom" + str2 + "_notifyicon", "drawable", this.f19236b);
            if (identifier > 0) {
                return identifier;
            }
        }
        return this.f19235a.getIdentifier("vivo_push_notifyicon", "drawable", this.f19236b);
    }

    @Override // com.vivo.push.p424g.BaseNotifyDataAdapter
    /* renamed from: b */
    public final int mo5160b() {
        if (m5165a(f19234f)) {
            return f19234f;
        }
        String str = this.f19238d;
        int a = !m5162a(str) ? -1 : m5161a(str, "_icon");
        f19234f = a;
        if (m5165a(a)) {
            return f19234f;
        }
        for (String str2 = this.f19237c; !TextUtils.isEmpty(str2); str2 = str2.substring(0, str2.length() - 1)) {
            Resources resources = this.f19235a;
            int identifier = resources.getIdentifier("vivo_push_rom" + str2 + "_icon", "drawable", this.f19236b);
            if (identifier > 0) {
                return identifier;
            }
        }
        return this.f19235a.getIdentifier("vivo_push_icon", "drawable", this.f19236b);
    }

    /* renamed from: a */
    private static boolean m5162a(String str) {
        if (Build.VERSION.SDK_INT < 26) {
            return false;
        }
        if (!TextUtils.isEmpty(str)) {
            return true;
        }
        C4598s.m5122d("DefaultNotifyDataAdapter", "systemVersion is not suit ");
        return false;
    }

    /* renamed from: a */
    private int m5161a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return -1;
        }
        String[] split = str.split("\\.");
        if (split != null && split.length > 0) {
            str = split[0];
        }
        try {
            for (int parseInt = Integer.parseInt(str); parseInt > 0; parseInt--) {
                String str3 = "vivo_push_ard" + parseInt + str2;
                C4598s.m5123c("DefaultNotifyDataAdapter", "get notify icon : ".concat(String.valueOf(str3)));
                int identifier = this.f19235a.getIdentifier(str3, "drawable", this.f19236b);
                if (identifier > 0) {
                    C4598s.m5123c("DefaultNotifyDataAdapter", "find notify icon : ".concat(String.valueOf(str3)));
                    return identifier;
                }
            }
        } catch (Exception e) {
            C4598s.m5131a("DefaultNotifyDataAdapter", e);
        }
        return -1;
    }

    @Override // com.vivo.push.p424g.BaseNotifyDataAdapter
    /* renamed from: a */
    public final int mo5163a(InsideNotificationItem aVar) {
        return Build.VERSION.SDK_INT >= 21 ? 2 : 1;
    }
}
