package tencent.p793yp;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.qq.ssw6.R;
import tencent.p455ns.Unit;
import tencent.p672us.AbstractC5675l;
import tencent.p703vs.C5964j;
import tencent.p703vs.Lambda;
import tencent.p771y3.RenderResult;

/* renamed from: tencent.yp.h */
/* loaded from: classes.dex */
public final class GuanWangDialogFragment extends Lambda implements AbstractC5675l<RenderResult, Unit> {
    public final /* synthetic */ C7088j this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuanWangDialogFragment(C7088j jVar) {
        super(1);
        this.this$0 = jVar;
    }

    @Override // tencent.p672us.AbstractC5675l
    /* renamed from: a */
    public Unit mo49a(RenderResult cVar) {
        RenderResult cVar2 = cVar;
        C5964j.m2153e(cVar2, "result");
        Bitmap bitmap = cVar2.f26265a;
        if (bitmap != null) {
            C7088j jVar = this.this$0;
            jVar.f26657y0 = bitmap;
            final C7088j jVar2 = this.this$0;
            ((ImageView) jVar.m492e1(R.id.qr_code)).post(new Runnable() { // from class: tencent.yp.e
                @Override // java.lang.Runnable
                public final void run() {
                    C7088j jVar3 = C7088j.this;
                    C5964j.m2153e(jVar3, "this$0");
                    ((ImageView) jVar3.m492e1(R.id.qr_code)).setImageBitmap(jVar3.f26657y0);
                }
            });
        }
        return Unit.f15028a;
    }
}
