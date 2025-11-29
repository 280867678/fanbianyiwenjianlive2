package p067e.slzhibo.library.ui.activity.live;

import android.os.Bundle;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.ui.activity.live.SLLiveFragment;
import com.slzhibo.library.ui.view.dialog.PrivateMsgDialog;

/* compiled from: SLLiveFragment.java */
/* renamed from: e.t.a.h.a.b.w2 */
/* loaded from: classes2.dex */
public class C4974w2 implements ResultCallBack<AnchorEntity> {

    /* renamed from: a */
    public final /* synthetic */ String f17841a;

    /* renamed from: b */
    public final /* synthetic */ String f17842b;

    /* renamed from: c */
    public final /* synthetic */ SLLiveFragment f17843c;

    public C4974w2(SLLiveFragment sLLiveFragment, String str, String str2) {
        this.f17843c = sLLiveFragment;
        this.f17841a = str;
        this.f17842b = str2;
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
    */
    public void onSuccess(AnchorEntity anchorEntity) {
        PrivateMsgDialog privateMsgDialog;
        PrivateMsgDialog privateMsgDialog2;
        PrivateMsgDialog privateMsgDialog3;
        PrivateMsgDialog privateMsgDialog4;
        boolean z;
        PrivateMsgDialog privateMsgDialog5;
        PrivateMsgDialog privateMsgDialog6;
        boolean z2;
        if (anchorEntity == null || anchorEntity.isFrozenFlag()) {
            SLLiveFragment sLLiveFragment = this.f17843c;
            sLLiveFragment.showToast(sLLiveFragment.getString(R$string.fq_create_chat_fail));
            return;
        }
        privateMsgDialog = this.f17843c.f4960i0;
        boolean z3 = false;
        if (privateMsgDialog == null) {
            SLLiveFragment sLLiveFragment2 = this.f17843c;
            String str = this.f17841a;
            String str2 = this.f17842b;
            if (!sLLiveFragment2.f4853H0) {
                z2 = this.f17843c.f4849G0;
            }
            z3 = true;
            sLLiveFragment2.f4960i0 = PrivateMsgDialog.m15228a(str, str2, z3);
            privateMsgDialog5 = this.f17843c.f4960i0;
            privateMsgDialog5.m15237a(this.f17843c);
            privateMsgDialog6 = this.f17843c.f4960i0;
            privateMsgDialog6.show(this.f17843c.getChildFragmentManager());
            return;
        }
        privateMsgDialog2 = this.f17843c.f4960i0;
        if (!privateMsgDialog2.isAdded()) {
            Bundle bundle = new Bundle();
            bundle.putBoolean(PrivateMsgDialog.f7150S, true);
            bundle.putInt(PrivateMsgDialog.f7147P, 2);
            bundle.putString(PrivateMsgDialog.f7148Q, this.f17842b);
            bundle.putString(PrivateMsgDialog.f7149R, this.f17841a);
            String str3 = PrivateMsgDialog.f7151T;
            if (!this.f17843c.f4853H0) {
                z = this.f17843c.f4849G0;
            }
            z3 = true;
            bundle.putBoolean(str3, z3);
            privateMsgDialog3 = this.f17843c.f4960i0;
            privateMsgDialog3.setArguments(bundle);
            privateMsgDialog4 = this.f17843c.f4960i0;
            privateMsgDialog4.show(this.f17843c.getChildFragmentManager());
        }
    }

    @Override // com.slzhibo.library.http.ResultCallBack
    public void onError(int i, String str) {
        SLLiveFragment sLLiveFragment = this.f17843c;
        sLLiveFragment.showToast(sLLiveFragment.getString(R$string.fq_create_chat_fail));
    }
}
