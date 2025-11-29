package tencent.p192fd;

import android.graphics.Bitmap;
import com.makeramen.roundedimageview.RoundedImageView;
import com.qq.ssw6.R;
import tencent.p455ns.Unit;
import tencent.p672us.AbstractC5675l;
import tencent.p703vs.C5964j;
import tencent.p703vs.Lambda;
import tencent.p771y3.RenderResult;

/* renamed from: tencent.fd.a0 */
/* loaded from: classes.dex */
public final class InviteFragment extends Lambda implements AbstractC5675l<RenderResult, Unit> {
    public final /* synthetic */ C1956c0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InviteFragment(C1956c0 c0Var) {
        super(1);
        this.this$0 = c0Var;
    }

    @Override // tencent.p672us.AbstractC5675l
    /* renamed from: a */
    public Unit mo49a(RenderResult cVar) {
        RenderResult cVar2 = cVar;
        C5964j.m2153e(cVar2, "result");
        Bitmap bitmap = cVar2.f26265a;
        if (bitmap != null) {
            C1956c0 c0Var = this.this$0;
            c0Var.f9214h0 = bitmap;
            final C1956c0 c0Var2 = this.this$0;
            ((RoundedImageView) c0Var.m8576c1(R.id.share_app_qr_code)).post(new Runnable() { // from class: tencent.fd.l
                @Override // java.lang.Runnable
                public final void run() {
                    C1956c0 c0Var3 = C1956c0.this;
                    C5964j.m2153e(c0Var3, "this$0");
                    ((RoundedImageView) c0Var3.m8576c1(R.id.share_app_qr_code)).setImageBitmap(c0Var3.f9214h0);
                }
            });
        }
        return Unit.f15028a;
    }
}
