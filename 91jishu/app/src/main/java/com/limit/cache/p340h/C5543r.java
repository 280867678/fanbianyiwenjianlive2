package com.limit.cache.p340h;

import android.app.Activity;
import android.os.Bundle;
import com.limit.cache.bean.MineNoticeMsgUnReadNumberEvent;
import com.limit.cache.bean.NewMessageEntity;
import com.limit.cache.bean.NewMessageItemEntity;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p342ui.page.dialogAct.PaySuccessfulDialogActivity;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import java.util.List;
import org.greenrobot.eventbus.C7786c;
import p063c.p089d.p090a.p093l.C1477v;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.h.r */
/* loaded from: classes.dex */
public final class C5543r {

    /* renamed from: a */
    public static final C5543r f23213a = new C5543r();

    /* renamed from: com.limit.cache.h.r$a */
    /* loaded from: classes.dex */
    public static final class C5544a extends AbstractC5471c<NewMessageEntity> {

        /* renamed from: d */
        final /* synthetic */ Activity f23214d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5544a(Activity activity) {
            super(activity, false);
            this.f23214d = activity;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c, p392d.p393a.AbstractC6914j
        /* renamed from: a */
        public void mo216a(Throwable th) {
            C7261l.m1863e(th, "e");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
            C7261l.m1863e(str, "msg");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(NewMessageEntity newMessageEntity) {
            int size;
            if (newMessageEntity == null) {
                return;
            }
            int i = 0;
            int i2 = 1;
            if (newMessageEntity.getNew_message() != 1 && newMessageEntity.getNew_notice() != 1) {
                i2 = 0;
            }
            C7786c.m177c().m168l(new MineNoticeMsgUnReadNumberEvent(i2));
            List<NewMessageItemEntity> paymsg = newMessageEntity.getPaymsg();
            if (paymsg == null || paymsg.size() <= 0 || paymsg.size() - 1 < 0) {
                return;
            }
            while (true) {
                int i3 = i + 1;
                String content = paymsg.get(i).getContent();
                Bundle bundle = new Bundle();
                bundle.putString("hint", content);
                C5377i.m7523O(this.f23214d, PaySuccessfulDialogActivity.class, bundle);
                if (i3 > size) {
                    return;
                }
                i = i3;
            }
        }
    }

    private C5543r() {
    }

    /* renamed from: a */
    public final void m6959a(Activity activity) {
        C5482i.m7101b().m7151i().m2454k(C1477v.m20621f((RxAppCompatActivity) activity)).mo2376d(new C5544a(activity));
    }
}
