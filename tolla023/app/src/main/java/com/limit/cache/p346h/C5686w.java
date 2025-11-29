package com.limit.cache.p346h;

import android.app.Activity;
import android.os.Bundle;
import com.limit.cache.bean.MineNoticeMsgUnReadNumberEvent;
import com.limit.cache.bean.NewMessageEntity;
import com.limit.cache.bean.NewMessageItemEntity;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p348ui.page.dialogAct.PaySuccessfulDialogActivity;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import java.util.List;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.h.w */
/* loaded from: classes.dex */
public final class C5686w {

    /* renamed from: a */
    public static final C5686w f23558a = new C5686w();

    /* renamed from: com.limit.cache.h.w$a */
    /* loaded from: classes.dex */
    public static final class C5687a extends AbstractC5583c<NewMessageEntity> {

        /* renamed from: d */
        final /* synthetic */ Activity f23559d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5687a(Activity activity) {
            super(activity, false);
            this.f23559d = activity;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c, p397d.p398a.AbstractC7256j
        /* renamed from: a */
        public void mo248a(Throwable th) {
            C7603l.m1980e(th, "e");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            C7603l.m1980e(str, "msg");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(NewMessageEntity newMessageEntity) {
            int size;
            if (newMessageEntity == null) {
                return;
            }
            int i = 0;
            int i2 = 1;
            if (newMessageEntity.getNew_message() != 1 && newMessageEntity.getNew_notice() != 1) {
                i2 = 0;
            }
            C8162c.m177c().m168l(new MineNoticeMsgUnReadNumberEvent(i2));
            List<NewMessageItemEntity> paymsg = newMessageEntity.getPaymsg();
            if (paymsg == null || paymsg.size() <= 0 || paymsg.size() - 1 < 0) {
                return;
            }
            while (true) {
                int i3 = i + 1;
                String content = paymsg.get(i).getContent();
                Bundle bundle = new Bundle();
                bundle.putString("hint", content);
                C5477j.m8321V(this.f23559d, PaySuccessfulDialogActivity.class, bundle);
                if (i3 > size) {
                    return;
                }
                i = i3;
            }
        }
    }

    private C5686w() {
    }

    /* renamed from: a */
    public final void m7614a(Activity activity) {
        C5594i.m7839b().m7898i().m2583k(C1493w.m21634f((RxAppCompatActivity) activity)).mo2505d(new C5687a(activity));
    }
}
