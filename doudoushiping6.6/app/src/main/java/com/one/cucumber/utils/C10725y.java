package com.one.cucumber.utils;

import android.os.Handler;
import android.os.Looper;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.GameBean;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.utils.C10725y;
import java.util.ArrayList;
import p026c.p027a.C1002b;

/* renamed from: com.one.cucumber.utils.y */
/* loaded from: classes4.dex */
public class C10725y extends Thread {

    /* renamed from: a */
    private static final String f36427a = "GameHelper";

    /* renamed from: b */
    private int f36428b;

    /* renamed from: c */
    private AbstractC10727a f36429c;

    /* renamed from: d */
    private boolean f36430d;

    /* renamed from: e */
    private Handler f36431e = new Handler(Looper.getMainLooper());

    /* renamed from: f */
    private boolean f36432f;

    /* renamed from: com.one.cucumber.utils.y$a */
    /* loaded from: classes4.dex */
    public interface AbstractC10727a {
        void callback(GameBean gameBean);

        void timeUp();
    }

    /* renamed from: a */
    public static C10725y m35983a(AbstractC10727a aVar, int i) {
        C10725y yVar = new C10725y(aVar, i);
        yVar.start();
        return yVar;
    }

    private C10725y(AbstractC10727a aVar, int i) {
        this.f36429c = aVar;
        this.f36428b = i;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        if (!this.f36430d && !this.f36432f) {
            C1002b.m70391a(f36427a).mo70346e("开始请求数据", new Object[0]);
            m35980b();
        }
    }

    /* renamed from: b */
    private void m35980b() {
        C8940b.m41304b(C8915i.f29300dJ, GameBean.class).m41250a("msgType", Integer.valueOf(this.f36428b)).m41253a(new C107261());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.utils.y$1 */
    /* loaded from: classes4.dex */
    public class C107261 extends RequestCallback<GameBean> {
        C107261() {
        }

        @Override // com.one.cucumber.net.net2.RequestCallback
        public void before() {
            super.before();
            C10725y.this.f36432f = true;
        }

        @Override // com.one.cucumber.net.net2.RequestCallback
        public void onSuccess(BaseModel2<GameBean> baseModel2, boolean z) {
            final ArrayList<GameBean> arrayList = baseModel2.dataList;
            if (arrayList.size() > 0 && C10725y.this.f36429c != null) {
                C1002b.m70391a(C10725y.f36427a).mo70346e("获取到数据，开始展示", new Object[0]);
                C10725y.this.f36431e.post(new Runnable() { // from class: com.one.cucumber.utils.-$$Lambda$y$1$ADU1F9FgdL7vXMFfHyaQYEvqXCw
                    @Override // java.lang.Runnable
                    public final void run() {
                        C10725y.C107261.this.m35977a(arrayList);
                    }
                });
                C10725y.this.f36431e.postDelayed(new Runnable() { // from class: com.one.cucumber.utils.-$$Lambda$y$1$jkxZpXWPc7qYGlGnRs-mDmM1iOM
                    @Override // java.lang.Runnable
                    public final void run() {
                        C10725y.C107261.this.m35978a();
                    }
                }, 3000L);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m35977a(ArrayList arrayList) {
            C10725y.this.f36429c.callback((GameBean) arrayList.get(0));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m35978a() {
            C1002b.m70391a(C10725y.f36427a).mo70346e("获取到数据，达到展示时间", new Object[0]);
            C10725y.this.f36429c.timeUp();
            C10725y.this.f36432f = false;
        }
    }

    /* renamed from: a */
    public void m35984a() {
        this.f36430d = true;
    }
}
