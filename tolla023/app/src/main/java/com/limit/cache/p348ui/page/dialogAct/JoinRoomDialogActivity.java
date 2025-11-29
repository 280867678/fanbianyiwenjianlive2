package com.limit.cache.p348ui.page.dialogAct;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Bundle;
import com.basics.frame.widget.DialogC3417m;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.p343f.p344j.C5603h;
import com.p490wr.p491xf0493707.R;
import p063c.p089d.p090a.p093l.C1467b0;
import p426f.p440x.p442c.C7603l;

@SuppressLint({"SetTextI18n"})
/* renamed from: com.limit.cache.ui.page.dialogAct.JoinRoomDialogActivity */
/* loaded from: classes.dex */
public final class JoinRoomDialogActivity extends Activity {
    /* renamed from: c */
    private final void m6740c() {
        Bundle extras = getIntent().getExtras();
        Integer num = null;
        String string = extras == null ? null : extras.getString("title");
        if (extras != null) {
            num = Integer.valueOf(extras.getInt("id"));
        }
        m6739d(string, num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static final void m6738e(Integer num, DialogC3417m dialogC3417m, JoinRoomDialogActivity joinRoomDialogActivity) {
        C7603l.m1980e(dialogC3417m, "$dialog");
        C7603l.m1980e(joinRoomDialogActivity, "this$0");
        C5603h c5603h = C5603h.f23433a;
        if (!c5603h.m7805i(num.intValue(), 1)) {
            C1467b0.m21713e(ApplicationC5437b.f23061h, "请稍后再试");
        } else if (!c5603h.m7806h(num.intValue())) {
        } else {
            dialogC3417m.dismiss();
            joinRoomDialogActivity.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static final void m6737f(Integer num, JoinRoomDialogActivity joinRoomDialogActivity, DialogC3417m dialogC3417m) {
        C7603l.m1980e(joinRoomDialogActivity, "this$0");
        C7603l.m1980e(dialogC3417m, "$dialog");
        C5603h.f23433a.m7805i(num.intValue(), 0);
        joinRoomDialogActivity.finish();
        dialogC3417m.dismiss();
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: d */
    public final void m6739d(String str, final Integer num) {
        if (num != null) {
            final DialogC3417m dialogC3417m = new DialogC3417m(this, "提示", C7603l.m1974k("管理员邀请你加入聊天室\n话题：", str));
            dialogC3417m.show();
            dialogC3417m.setCancelable(false);
            dialogC3417m.setCanceledOnTouchOutside(false);
            dialogC3417m.m15458g("立即加入");
            dialogC3417m.m15459f("拒绝");
            dialogC3417m.m15457h(new DialogC3417m.AbstractC3418a() { // from class: com.limit.cache.ui.page.dialogAct.g
                @Override // com.basics.frame.widget.DialogC3417m.AbstractC3418a
                /* renamed from: a */
                public final void mo6715a() {
                    JoinRoomDialogActivity.m6738e(num, dialogC3417m, this);
                }
            });
            dialogC3417m.m15456i(new DialogC3417m.AbstractC3418a() { // from class: com.limit.cache.ui.page.dialogAct.f
                @Override // com.basics.frame.widget.DialogC3417m.AbstractC3418a
                /* renamed from: a */
                public final void mo6715a() {
                    JoinRoomDialogActivity.m6737f(num, this, dialogC3417m);
                }
            });
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_dialog_pay);
        m6740c();
    }
}
