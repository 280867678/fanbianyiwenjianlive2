package tencent.p022a2;

import com.bifan.txtreaderlib.p001ui.HwTxtPlayActivity;
import tencent.p707w1.TxtMsg;
import tencent.p738x1.ILoadListener;

/* compiled from: HwTxtPlayActivity.java */
/* renamed from: tencent.a2.q */
/* loaded from: classes.dex */
public class C0839q implements ILoadListener {
    public final /* synthetic */ HwTxtPlayActivity this$0;

    public C0839q(HwTxtPlayActivity hwTxtPlayActivity) {
        this.this$0 = hwTxtPlayActivity;
    }

    @Override // tencent.p738x1.ILoadListener
    /* renamed from: a */
    public void mo802a(TxtMsg lVar) {
        HwTxtPlayActivity hwTxtPlayActivity = this.this$0;
        hwTxtPlayActivity.m12052G(lVar + "");
    }

    @Override // tencent.p738x1.ILoadListener
    /* renamed from: b */
    public void mo1640b() {
        this.this$0.m12053F("test with str");
        this.this$0.m12057B();
    }

    @Override // tencent.p738x1.ILoadListener
    /* renamed from: c */
    public void mo801c(String str) {
    }
}
