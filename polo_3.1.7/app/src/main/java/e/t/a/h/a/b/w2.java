package e.t.a.h.a.b;

import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.ui.activity.live.SLLiveFragment;

/* compiled from: SLLiveFragment.java */
/* loaded from: classes2.dex */
public class w2 implements ResultCallBack<AnchorEntity> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f12049a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f12050b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SLLiveFragment f12051c;

    public w2(SLLiveFragment sLLiveFragment, String str, String str2) {
        this.f12051c = sLLiveFragment;
        this.f12049a = str;
        this.f12050b = str2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0026, code lost:
        if (r4 != false) goto L_0x0028;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0085, code lost:
        if (r3 != false) goto L_0x0087;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSuccess(com.slzhibo.library.model.AnchorEntity r6) {
        /*
            r5 = this;
            if (r6 == 0) goto L_0x00a4
            boolean r6 = r6.isFrozenFlag()
            if (r6 == 0) goto L_0x000a
            goto L_0x00a4
        L_0x000a:
            com.slzhibo.library.ui.activity.live.SLLiveFragment r6 = r5.f12051c
            com.slzhibo.library.ui.view.dialog.PrivateMsgDialog r6 = com.slzhibo.library.ui.activity.live.SLLiveFragment.M0(r6)
            r0 = 0
            r1 = 1
            if (r6 != 0) goto L_0x004b
            com.slzhibo.library.ui.activity.live.SLLiveFragment r6 = r5.f12051c
            java.lang.String r2 = r5.f12049a
            java.lang.String r3 = r5.f12050b
            boolean r4 = com.slzhibo.library.ui.activity.live.SLLiveFragment.B1(r6)
            if (r4 != 0) goto L_0x0028
            com.slzhibo.library.ui.activity.live.SLLiveFragment r4 = r5.f12051c
            boolean r4 = com.slzhibo.library.ui.activity.live.SLLiveFragment.i(r4)
            if (r4 == 0) goto L_0x0029
        L_0x0028:
            r0 = 1
        L_0x0029:
            com.slzhibo.library.ui.view.dialog.PrivateMsgDialog r0 = com.slzhibo.library.ui.view.dialog.PrivateMsgDialog.a(r2, r3, r0)
            com.slzhibo.library.ui.activity.live.SLLiveFragment.a(r6, r0)
            com.slzhibo.library.ui.activity.live.SLLiveFragment r6 = r5.f12051c
            com.slzhibo.library.ui.view.dialog.PrivateMsgDialog r6 = com.slzhibo.library.ui.activity.live.SLLiveFragment.M0(r6)
            com.slzhibo.library.ui.activity.live.SLLiveFragment r0 = r5.f12051c
            r6.a(r0)
            com.slzhibo.library.ui.activity.live.SLLiveFragment r6 = r5.f12051c
            com.slzhibo.library.ui.view.dialog.PrivateMsgDialog r6 = com.slzhibo.library.ui.activity.live.SLLiveFragment.M0(r6)
            com.slzhibo.library.ui.activity.live.SLLiveFragment r0 = r5.f12051c
            android.support.v4.app.FragmentManager r0 = r0.getChildFragmentManager()
            r6.show(r0)
            goto L_0x00a3
        L_0x004b:
            com.slzhibo.library.ui.activity.live.SLLiveFragment r6 = r5.f12051c
            com.slzhibo.library.ui.view.dialog.PrivateMsgDialog r6 = com.slzhibo.library.ui.activity.live.SLLiveFragment.M0(r6)
            boolean r6 = r6.isAdded()
            if (r6 != 0) goto L_0x00a3
            android.os.Bundle r6 = new android.os.Bundle
            r6.<init>()
            java.lang.String r2 = com.slzhibo.library.ui.view.dialog.PrivateMsgDialog.S
            r6.putBoolean(r2, r1)
            java.lang.String r2 = com.slzhibo.library.ui.view.dialog.PrivateMsgDialog.P
            r3 = 2
            r6.putInt(r2, r3)
            java.lang.String r2 = com.slzhibo.library.ui.view.dialog.PrivateMsgDialog.Q
            java.lang.String r3 = r5.f12050b
            r6.putString(r2, r3)
            java.lang.String r2 = com.slzhibo.library.ui.view.dialog.PrivateMsgDialog.R
            java.lang.String r3 = r5.f12049a
            r6.putString(r2, r3)
            java.lang.String r2 = com.slzhibo.library.ui.view.dialog.PrivateMsgDialog.T
            com.slzhibo.library.ui.activity.live.SLLiveFragment r3 = r5.f12051c
            boolean r3 = com.slzhibo.library.ui.activity.live.SLLiveFragment.B1(r3)
            if (r3 != 0) goto L_0x0087
            com.slzhibo.library.ui.activity.live.SLLiveFragment r3 = r5.f12051c
            boolean r3 = com.slzhibo.library.ui.activity.live.SLLiveFragment.i(r3)
            if (r3 == 0) goto L_0x0088
        L_0x0087:
            r0 = 1
        L_0x0088:
            r6.putBoolean(r2, r0)
            com.slzhibo.library.ui.activity.live.SLLiveFragment r0 = r5.f12051c
            com.slzhibo.library.ui.view.dialog.PrivateMsgDialog r0 = com.slzhibo.library.ui.activity.live.SLLiveFragment.M0(r0)
            r0.setArguments(r6)
            com.slzhibo.library.ui.activity.live.SLLiveFragment r6 = r5.f12051c
            com.slzhibo.library.ui.view.dialog.PrivateMsgDialog r6 = com.slzhibo.library.ui.activity.live.SLLiveFragment.M0(r6)
            com.slzhibo.library.ui.activity.live.SLLiveFragment r0 = r5.f12051c
            android.support.v4.app.FragmentManager r0 = r0.getChildFragmentManager()
            r6.show(r0)
        L_0x00a3:
            return
        L_0x00a4:
            com.slzhibo.library.ui.activity.live.SLLiveFragment r6 = r5.f12051c
            int r0 = com.slzhibo.library.R$string.fq_create_chat_fail
            java.lang.String r0 = r6.getString(r0)
            r6.showToast(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e.t.a.h.a.b.w2.onSuccess(com.slzhibo.library.model.AnchorEntity):void");
    }

    @Override // com.slzhibo.library.http.ResultCallBack
    public void onError(int i2, String str) {
        SLLiveFragment sLLiveFragment = this.f12051c;
        sLLiveFragment.showToast(sLLiveFragment.getString(R$string.fq_create_chat_fail));
    }
}
