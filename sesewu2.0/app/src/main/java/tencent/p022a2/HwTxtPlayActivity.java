package tencent.p022a2;

import android.text.TextUtils;
import com.bifan.txtreaderlib.p001ui.HwTxtPlayActivity;
import java.util.Objects;
import tencent.p707w1.TxtMsg;
import tencent.p738x1.ILoadListener;

/* renamed from: tencent.a2.p */
/* loaded from: classes.dex */
public class HwTxtPlayActivity implements ILoadListener {
    public final /* synthetic */ com.bifan.txtreaderlib.p001ui.HwTxtPlayActivity this$0;

    public HwTxtPlayActivity(com.bifan.txtreaderlib.p001ui.HwTxtPlayActivity hwTxtPlayActivity) {
        this.this$0 = hwTxtPlayActivity;
    }

    @Override // tencent.p738x1.ILoadListener
    /* renamed from: a */
    public void mo802a(final TxtMsg lVar) {
        com.bifan.txtreaderlib.p001ui.HwTxtPlayActivity hwTxtPlayActivity = this.this$0;
        if (!hwTxtPlayActivity.f1356W) {
            hwTxtPlayActivity.runOnUiThread(new Runnable() { // from class: tencent.a2.a
                @Override // java.lang.Runnable
                public final void run() {
                    HwTxtPlayActivity pVar = HwTxtPlayActivity.this;
                    TxtMsg lVar2 = lVar;
                    HwTxtPlayActivity hwTxtPlayActivity2 = pVar.this$0;
                    Objects.requireNonNull(hwTxtPlayActivity2);
                    hwTxtPlayActivity2.m12052G(String.valueOf(lVar2));
                }
            });
        }
    }

    @Override // tencent.p738x1.ILoadListener
    /* renamed from: b */
    public void mo1640b() {
        com.bifan.txtreaderlib.p001ui.HwTxtPlayActivity hwTxtPlayActivity = this.this$0;
        if (!hwTxtPlayActivity.f1356W) {
            if (TextUtils.isEmpty(hwTxtPlayActivity.f1354U)) {
                hwTxtPlayActivity.f1354U = hwTxtPlayActivity.f1369z.getTxtReaderContext().f26236d.f23197b;
            }
            hwTxtPlayActivity.m12053F(hwTxtPlayActivity.f1354U);
            hwTxtPlayActivity.m12057B();
        }
    }

    @Override // tencent.p738x1.ILoadListener
    /* renamed from: c */
    public void mo801c(String str) {
    }
}
