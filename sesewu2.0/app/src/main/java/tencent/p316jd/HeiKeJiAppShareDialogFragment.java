package tencent.p316jd;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.qq.ssw6.R;
import tencent.p455ns.Unit;
import tencent.p672us.AbstractC5675l;
import tencent.p703vs.C5964j;
import tencent.p703vs.Lambda;
import tencent.p771y3.RenderResult;

/* renamed from: tencent.jd.u */
/* loaded from: classes.dex */
public final class HeiKeJiAppShareDialogFragment extends Lambda implements AbstractC5675l<RenderResult, Unit> {
    public final /* synthetic */ C2682w this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeiKeJiAppShareDialogFragment(C2682w wVar) {
        super(1);
        this.this$0 = wVar;
    }

    @Override // tencent.p672us.AbstractC5675l
    /* renamed from: a */
    public Unit mo49a(RenderResult cVar) {
        RenderResult cVar2 = cVar;
        C5964j.m2153e(cVar2, "result");
        Bitmap bitmap = cVar2.f26265a;
        if (bitmap != null) {
            C2682w wVar = this.this$0;
            wVar.f11821x0 = bitmap;
            final C2682w wVar2 = this.this$0;
            ((ImageView) wVar.m7718e1(R.id.qr_code)).post(new Runnable() { // from class: tencent.jd.c
                @Override // java.lang.Runnable
                public final void run() {
                    C2682w wVar3 = C2682w.this;
                    C5964j.m2153e(wVar3, "this$0");
                    ((ImageView) wVar3.m7718e1(R.id.qr_code)).setImageBitmap(wVar3.f11821x0);
                }
            });
        }
        return Unit.f15028a;
    }
}
