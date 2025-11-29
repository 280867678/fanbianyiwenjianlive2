package com.limit.cache.p341h;

import android.app.Activity;
import android.os.Bundle;
import com.limit.cache.bean.MineNoticeMsgUnReadNumberEvent;
import com.limit.cache.bean.NewMessageEntity;
import com.limit.cache.bean.NewMessageItemEntity;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p343ui.page.dialogAct.PaySuccessfulDialogActivity;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import java.util.List;
import org.greenrobot.eventbus.C7759c;
import p063c.p089d.p090a.p093l.C1459v;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.h.r */
/* loaded from: classes.dex */
public final class C5517r {

    /* renamed from: a */
    public static final C5517r f21061a = new C5517r();

    /* renamed from: com.limit.cache.h.r$a */
    /* loaded from: classes.dex */
    public static final class C5518a extends AbstractC5445c<NewMessageEntity> {

        /* renamed from: d */
        final /* synthetic */ Activity f21062d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5518a(Activity activity) {
            super(activity, false);
            this.f21062d = activity;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c, p393d.p394a.AbstractC6887j
        /* renamed from: a */
        public void mo10572a(Throwable th) {
            C7234l.m30617e(th, "e");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
            C7234l.m30617e(str, "msg");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(NewMessageEntity newMessageEntity) {
            int size;
            if (newMessageEntity == null) {
                return;
            }
            int i = 0;
            int i2 = 1;
            if (newMessageEntity.getNew_message() != 1 && newMessageEntity.getNew_notice() != 1) {
                i2 = 0;
            }
            C7759c.m32683c().mo26425l(new MineNoticeMsgUnReadNumberEvent(i2));
            List<NewMessageItemEntity> paymsg = newMessageEntity.getPaymsg();
            if (paymsg == null || paymsg.size() <= 0 || paymsg.size() - 1 < 0) {
                return;
            }
            while (true) {
                int i3 = i + 1;
                String content = paymsg.get(i).getContent();
                Bundle bundle = new Bundle();
                bundle.putString("hint", content);
                C5352i.m23813O(this.f21062d, PaySuccessfulDialogActivity.class, bundle);
                if (i3 > size) {
                    return;
                }
                i = i3;
            }
        }
    }

    private C5517r() {
    }

    /* renamed from: a */
    public final void mo21168a(Activity activity) {
        C5456i.m24297b().mo21040i().mo24599k(C1459v.m7424f((RxAppCompatActivity) activity)).mo24598d(new C5518a(activity));
    }
}
