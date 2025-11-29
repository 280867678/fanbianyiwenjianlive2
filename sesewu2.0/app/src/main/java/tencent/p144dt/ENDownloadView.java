package tencent.p144dt;

import android.animation.ValueAnimator;
import moe.codeest.enviews.ENDownloadView;

/* renamed from: tencent.dt.a */
/* loaded from: classes.dex */
public class ENDownloadView implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ moe.codeest.enviews.ENDownloadView this$0;

    public ENDownloadView(moe.codeest.enviews.ENDownloadView eNDownloadView) {
        this.this$0 = eNDownloadView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.this$0.f4971n = valueAnimator.getAnimatedFraction();
        moe.codeest.enviews.ENDownloadView eNDownloadView = this.this$0;
        ENDownloadView.EnumC0798c cVar = eNDownloadView.f4963f;
        ENDownloadView.EnumC0798c cVar2 = ENDownloadView.EnumC0798c.NONE;
        eNDownloadView.invalidate();
    }
}
