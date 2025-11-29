package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.xiaomi.push.C16821bm;
import com.xiaomi.push.C17088m;
import com.xiaomi.push.service.C17138ao;
import com.xiaomi.push.service.C17219s;

/* renamed from: com.xiaomi.push.ba */
/* loaded from: classes3.dex */
public class C16809ba {

    /* renamed from: e */
    private static volatile C16809ba f52774e;

    /* renamed from: f */
    private Context f52779f;

    /* renamed from: g */
    private String f52780g;

    /* renamed from: h */
    private String f52781h;

    /* renamed from: i */
    private AbstractC16829bp f52782i;

    /* renamed from: j */
    private AbstractC16830bq f52783j;

    /* renamed from: a */
    private final String f52775a = "push_stat_sp";

    /* renamed from: b */
    private final String f52776b = "upload_time";

    /* renamed from: c */
    private final String f52777c = "delete_time";

    /* renamed from: d */
    private final String f52778d = "check_time";

    /* renamed from: k */
    private C17088m.AbstractRunnableC17089a f52784k = new C16810bb(this);

    /* renamed from: l */
    private C17088m.AbstractRunnableC17089a f52785l = new C16811bc(this);

    /* renamed from: m */
    private C17088m.AbstractRunnableC17089a f52786m = new C16812bd(this);

    private C16809ba(Context context) {
        this.f52779f = context;
    }

    /* renamed from: a */
    public static C16809ba m21318a(Context context) {
        if (f52774e == null) {
            synchronized (C16809ba.class) {
                if (f52774e == null) {
                    f52774e = new C16809ba(context);
                }
            }
        }
        return f52774e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m21309b(String str) {
        SharedPreferences.Editor edit = this.f52779f.getSharedPreferences("push_stat_sp", 0).edit();
        edit.putLong(str, System.currentTimeMillis());
        C17072ja.m19651a(edit);
    }

    /* renamed from: c */
    private boolean m21308c() {
        return C17219s.m19098a(this.f52779f).m19099a(EnumC17027hk.StatDataSwitch.m20262a(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public String m21306d() {
        return this.f52779f.getDatabasePath(C16813be.f52790a).getAbsolutePath();
    }

    /* renamed from: a */
    public String m21319a() {
        return this.f52780g;
    }

    /* renamed from: a */
    public void m21315a(C16821bm.AbstractRunnableC16822a aVar) {
        C16821bm.m21296a(this.f52779f).m21295a(aVar);
    }

    /* renamed from: a */
    public void m21314a(C17026hj hjVar) {
        if (m21308c() && C17138ao.m19421a(hjVar.m20273e())) {
            m21315a(C16818bj.m21300a(this.f52779f, m21306d(), hjVar));
        }
    }

    /* renamed from: a */
    public void m21313a(String str) {
        if (m21308c() && !TextUtils.isEmpty(str)) {
            m21314a(C16831br.m21272a(this.f52779f, str));
        }
    }

    /* renamed from: a */
    public void m21312a(String str, String str2, Boolean bool) {
        if (this.f52782i == null) {
            return;
        }
        if (bool.booleanValue()) {
            this.f52782i.m21276a(this.f52779f, str2, str);
        } else {
            this.f52782i.m21275b(this.f52779f, str2, str);
        }
    }

    /* renamed from: b */
    public String m21311b() {
        return this.f52781h;
    }
}
