package com.one.cucumber.p278c.p279a;

import android.content.ClipboardManager;
import android.content.Context;
import android.text.TextUtils;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p290i.C8985a;
import com.one.cucumber.utils.C10620ad;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10680c;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import p026c.p027a.C1002b;

/* renamed from: com.one.cucumber.c.a.a */
/* loaded from: classes4.dex */
public class RunnableC8870a implements Runnable {

    /* renamed from: a */
    private static final String f28822a = "StartActivityInfo";

    /* renamed from: b */
    private Context f28823b;

    /* renamed from: c */
    private boolean f28824c;

    /* renamed from: d */
    private AbstractC8873a f28825d;

    /* renamed from: e */
    private String f28826e;

    /* renamed from: f */
    private boolean f28827f;

    /* renamed from: g */
    private boolean f28828g;

    /* renamed from: com.one.cucumber.c.a.a$a */
    /* loaded from: classes4.dex */
    public interface AbstractC8873a {
        /* renamed from: a */
        void mo40293a();

        /* renamed from: a */
        void mo40292a(long j);

        /* renamed from: b */
        void mo40291b(long j);
    }

    public RunnableC8870a(Context context, AbstractC8873a aVar) {
        this.f28823b = context;
        m41467a();
        if (aVar == null) {
            this.f28825d = new AbstractC8873a() { // from class: com.one.cucumber.c.a.a.1
                @Override // com.one.cucumber.p278c.p279a.RunnableC8870a.AbstractC8873a
                /* renamed from: a */
                public void mo40293a() {
                }

                @Override // com.one.cucumber.p278c.p279a.RunnableC8870a.AbstractC8873a
                /* renamed from: a */
                public void mo40292a(long j) {
                }

                @Override // com.one.cucumber.p278c.p279a.RunnableC8870a.AbstractC8873a
                /* renamed from: b */
                public void mo40291b(long j) {
                }
            };
        } else {
            this.f28825d = aVar;
        }
        boolean z = false;
        this.f28828g = (TextUtils.isEmpty(C10633an.m36595a().m36566f(C8911g.f29067c)) || !C10633an.m36595a().m36574b(C8911g.f29006P, false)) ? true : z;
    }

    /* renamed from: a */
    private void m41467a() {
        int i;
        int i2;
        ClipboardManager clipboardManager = (ClipboardManager) this.f28823b.getSystemService("clipboard");
        String clipData = (clipboardManager == null || clipboardManager.getPrimaryClip() == null) ? "" : clipboardManager.getPrimaryClip().toString();
        boolean z = false;
        if (!TextUtils.isEmpty(clipData)) {
            i2 = clipData.indexOf("inviteCode=");
            i = clipData.indexOf("=inviteCode");
            if (!(i2 == -1 || i == -1)) {
                clipData = clipData.substring(i2, i).replace("inviteCode=", "");
            }
        } else {
            i2 = 0;
            i = 0;
        }
        if (!(TextUtils.isEmpty(clipData) || i2 == -1 || i == -1)) {
            z = true;
        }
        this.f28827f = z;
        this.f28826e = clipData;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i = 1;
        final int[] iArr = {0};
        final ArrayList<String> a = C8915i.m41418a();
        final int i2 = 0;
        while (i2 < a.size() && !this.f28824c) {
            final byte[] bArr = new byte[i];
            bArr[0] = -1;
            C1002b.AbstractC1005b a2 = C1002b.m70391a(f28822a);
            StringBuilder sb = new StringBuilder();
            sb.append("initAppLog: 开始请求第");
            int i3 = i2 + 1;
            sb.append(i3);
            sb.append("条数据");
            a2.mo70352c(sb.toString(), new Object[0]);
            C8940b.m41303c(C8915i.f29362h).m41252a(a.get(i2)).m41250a("equiCompany", C10680c.m36285j()).m41250a("equiModel", C10680c.m36287i()).m41250a("os", C10680c.m36283k()).m41250a("netInfo", C10680c.m36336a(this.f28823b)).m41249a("inviteCode", this.f28826e, this.f28827f).m41250a("equiId", C10620ad.m36684a()).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.c.a.a.2

                /* renamed from: f */
                private long f28835f;

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void before() {
                    super.before();
                    this.f28835f = System.currentTimeMillis();
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onSuccess(BaseModel2<String> baseModel2, boolean z) {
                    RunnableC8870a.this.f28825d.mo40292a(System.currentTimeMillis() - this.f28835f);
                    if (RunnableC8870a.this.f28824c) {
                        C1002b.AbstractC1005b a3 = C1002b.m70391a(RunnableC8870a.f28822a);
                        a3.mo70352c("onSuccess: 忽略第" + (i2 + 1) + "次请求", new Object[0]);
                        return;
                    }
                    C1002b.AbstractC1005b a4 = C1002b.m70391a(RunnableC8870a.f28822a);
                    a4.mo70352c("onSuccess: 第" + (i2 + 1) + "条active/log请求成功", new Object[0]);
                    RunnableC8870a.this.f28824c = true;
                    C10633an.m36595a().m36580a(C8911g.f29006P, true);
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onFail(BaseModel2<String> baseModel2, Throwable th) {
                    super.onFail(baseModel2, th);
                    RunnableC8870a.this.f28825d.mo40291b(System.currentTimeMillis() - this.f28835f);
                    bArr[0] = 1;
                    int[] iArr2 = iArr;
                    iArr2[0] = iArr2[0] + 1;
                    C1002b.AbstractC1005b a3 = C1002b.m70391a(RunnableC8870a.f28822a);
                    a3.mo70346e("错误次数：" + iArr[0] + "/" + a.size(), new Object[0]);
                    if (iArr[0] >= a.size()) {
                        C1002b.m70391a(RunnableC8870a.f28822a).mo70346e("所有请求都失败了，进入失败页面", new Object[0]);
                        RunnableC8870a.this.f28825d.mo40293a();
                    }
                    if (th instanceof SocketTimeoutException) {
                        C8985a.m41172d(((String) a.get(i2)) + C8915i.f29362h);
                        return;
                    }
                    C8985a.m41171d(((String) a.get(i2)) + C8915i.f29362h, th.getMessage());
                }
            });
            int i4 = 0;
            while (true) {
                if (i4 >= 300) {
                    break;
                } else if (bArr[0] != -1) {
                    C1002b.m70391a(f28822a).mo70346e("active/log接口在3秒内请求失败，开始请求下一条数据", new Object[0]);
                    break;
                } else {
                    try {
                        Thread.sleep(10L);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    i4++;
                }
            }
            i2 = i3;
            i = 1;
        }
    }
}
