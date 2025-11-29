package com.one.cucumber.utils;

import android.text.TextUtils;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.PlacardBean;
import com.one.cucumber.entity.event.NoticeFlagEvent;
import com.one.cucumber.entity.notification.NotificationBean;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p281db.DataDB;
import com.one.cucumber.p282e.C8940b;
import de.greenrobot.event.EventBus;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.p468c.AbstractC17773g;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* renamed from: com.one.cucumber.utils.b */
/* loaded from: classes4.dex */
public class C10670b {

    /* renamed from: a */
    private static final String f36253a = "AppNoticeManager";

    /* renamed from: b */
    private static C10670b f36254b;

    /* renamed from: c */
    private boolean f36255c = false;

    /* renamed from: d */
    private boolean f36256d = false;

    /* renamed from: e */
    private boolean f36257e = true;

    /* renamed from: f */
    private AbstractC17789b f36258f;

    /* renamed from: a */
    public static C10670b m36391a() {
        if (f36254b == null) {
            synchronized (C10670b.class) {
                if (f36254b == null) {
                    f36254b = new C10670b();
                }
            }
        }
        return f36254b;
    }

    private C10670b() {
    }

    /* renamed from: b */
    public void m36387b() {
        if (this.f36256d) {
            C10624ag.m36657b(f36253a, "[update] isUpdating");
            return;
        }
        this.f36256d = true;
        if (this.f36257e) {
            this.f36257e = false;
            C10624ag.m36657b(f36253a, "[update] delay");
            m36381e();
            return;
        }
        C10624ag.m36657b(f36253a, "[update]");
        m36380f();
    }

    /* renamed from: c */
    public void m36385c() {
        AbstractC17789b bVar = this.f36258f;
        if (bVar != null) {
            bVar.dispose();
            this.f36258f = null;
        }
    }

    /* renamed from: e */
    private void m36381e() {
        this.f36258f = AbstractC18590z.m15369a("").m15202e(5L, TimeUnit.SECONDS).m15126j(new AbstractC17773g() { // from class: com.one.cucumber.utils.b.1
            @Override // io.reactivex.p468c.AbstractC17773g
            public void accept(Object obj) throws Exception {
                C10670b.this.f36258f = null;
                C10670b.this.m36380f();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m36380f() {
        C8940b.m41306a(C8915i.f29264ca, NotificationBean.class).m41253a(new RequestCallback<NotificationBean>() { // from class: com.one.cucumber.utils.b.2
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<NotificationBean> baseModel2, boolean z) {
                if (baseModel2.dataList != null && !baseModel2.dataList.isEmpty()) {
                    boolean z2 = false;
                    NotificationBean notificationBean = baseModel2.dataList.get(0);
                    C10670b bVar = C10670b.this;
                    if (notificationBean.getHasAnswer() == 1 || notificationBean.getHasAttention() == 1 || notificationBean.getHasFavo() == 1) {
                        z2 = true;
                    }
                    bVar.f36255c = z2;
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                C10624ag.m36657b(C10670b.f36253a, "[requestNoticeFlag] haveUnreadNotice: " + C10670b.this.f36255c);
                if (C10670b.this.f36255c) {
                    C10670b.this.m36378h();
                } else {
                    C10670b.this.m36379g();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m36379g() {
        C8940b.m41306a(C8915i.f29130Z, PlacardBean.class).m41253a(new RequestCallback<PlacardBean>() { // from class: com.one.cucumber.utils.b.3
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<PlacardBean> baseModel2, boolean z) {
                C10670b.this.f36255c = false;
                if (baseModel2.dataList != null && !baseModel2.dataList.isEmpty()) {
                    DataDB a = DataDB.m41330a();
                    Iterator<PlacardBean> it2 = baseModel2.dataList.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (!TextUtils.equals("1", a.m41324a(String.valueOf(it2.next().getId()), true))) {
                                C10670b.this.f36255c = true;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    a.close();
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                C10624ag.m36657b(C10670b.f36253a, "[requestNoticeList] haveUnreadNotice: " + C10670b.this.f36255c);
                C10670b.this.m36378h();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m36378h() {
        C10624ag.m36657b(f36253a, "[postNoticeFlag]");
        this.f36256d = false;
        EventBus.getDefault().post(new NoticeFlagEvent(m36383d()));
    }

    /* renamed from: d */
    public boolean m36383d() {
        return this.f36255c;
    }
}
