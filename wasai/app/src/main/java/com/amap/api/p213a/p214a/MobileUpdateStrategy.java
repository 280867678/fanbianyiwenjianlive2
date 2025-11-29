package com.amap.api.p213a.p214a;

import android.content.Context;
import android.text.TextUtils;
import com.zhihu.matisse.filter.Filter;

/* renamed from: com.amap.api.a.a.jx */
/* loaded from: classes.dex */
public class MobileUpdateStrategy extends UpdateStrategy {

    /* renamed from: b */
    private Context f10381b;

    /* renamed from: c */
    private boolean f10382c;

    /* renamed from: d */
    private int f10383d;

    /* renamed from: e */
    private int f10384e;

    public MobileUpdateStrategy(Context context, boolean z, int i, int i2) {
        this.f10381b = context;
        this.f10382c = z;
        this.f10383d = i;
        this.f10384e = i2;
    }

    @Override // com.amap.api.p213a.p214a.UpdateStrategy
    /* renamed from: a */
    protected boolean mo14320a() {
        if (DeviceInfo.m14985r(this.f10381b) == 1) {
            return true;
        }
        if (!this.f10382c) {
            return false;
        }
        String a = Log.m14829a(this.f10381b, "iKey");
        if (TextUtils.isEmpty(a)) {
            return true;
        }
        String[] split = a.split("\\|");
        if (split == null || split.length < 2) {
            Log.m14825b(this.f10381b, "iKey");
            return true;
        }
        return !C2109gm.m14889a(System.currentTimeMillis(), "yyyyMMdd").equals(split[0]) || Integer.parseInt(split[1]) < this.f10384e;
    }

    @Override // com.amap.api.p213a.p214a.UpdateStrategy
    /* renamed from: b */
    public int mo14323b() {
        int i;
        if (DeviceInfo.m14985r(this.f10381b) == 1 || (i = this.f10383d) <= 0) {
            i = Filter.MAX;
        }
        return this.f10390a != null ? Math.max(i, this.f10390a.mo14323b()) : i;
    }

    @Override // com.amap.api.p213a.p214a.UpdateStrategy
    /* renamed from: a */
    public void mo14325a(int i) {
        if (DeviceInfo.m14985r(this.f10381b) != 1) {
            String a = C2109gm.m14889a(System.currentTimeMillis(), "yyyyMMdd");
            String a2 = Log.m14829a(this.f10381b, "iKey");
            if (!TextUtils.isEmpty(a2)) {
                String[] split = a2.split("\\|");
                if (split == null || split.length < 2) {
                    Log.m14825b(this.f10381b, "iKey");
                } else if (a.equals(split[0])) {
                    i += Integer.parseInt(split[1]);
                }
            }
            Context context = this.f10381b;
            Log.m14828a(context, "iKey", a + "|" + i);
        }
    }
}
