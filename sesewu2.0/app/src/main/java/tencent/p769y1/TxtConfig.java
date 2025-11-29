package tencent.p769y1;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import com.umeng.commonsdk.proguard.TBinaryProtocol;

/* renamed from: tencent.y1.p */
/* loaded from: classes.dex */
public class TxtConfig {

    /* renamed from: l */
    public static int f26215l = Color.parseColor("#44f6950b");

    /* renamed from: m */
    public static int f26216m = Color.parseColor("#1f4cf5");

    /* renamed from: n */
    public static boolean f26217n = true;

    /* renamed from: h */
    public Boolean f26225h;

    /* renamed from: i */
    public Boolean f26226i;

    /* renamed from: j */
    public Boolean f26227j;

    /* renamed from: a */
    public int f26218a = 1;

    /* renamed from: b */
    public int f26219b = 50;

    /* renamed from: c */
    public int f26220c = -16777216;

    /* renamed from: d */
    public int f26221d = Color.parseColor("#2d333b");

    /* renamed from: e */
    public int f26222e = TBinaryProtocol.f4197a;

    /* renamed from: f */
    public int f26223f = f26215l;

    /* renamed from: g */
    public int f26224g = f26216m;

    /* renamed from: k */
    public float f26228k = 0.35f;

    public TxtConfig() {
        Boolean bool = Boolean.TRUE;
        Boolean bool2 = Boolean.FALSE;
        this.f26225h = bool2;
        this.f26226i = bool2;
        this.f26227j = bool;
    }

    /* renamed from: a */
    public static void m769a(Context context, int i) {
        int max = Math.max(i, 100);
        SharedPreferences.Editor edit = context.getSharedPreferences("TxtConfig", 0).edit();
        edit.putInt("PAGE_SWITCH_DURATION", max);
        edit.apply();
    }

    /* renamed from: b */
    public static void m768b(Context context, int i) {
        SharedPreferences.Editor edit = context.getSharedPreferences("TxtConfig", 0).edit();
        edit.putInt("PAGE_SWITCH_SYPE_MODE ", i);
        edit.apply();
    }
}
