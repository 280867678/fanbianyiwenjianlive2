package tencent.p144dt;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import moe.codeest.enviews.ENDownloadView;

/* compiled from: ENDownloadView.java */
/* renamed from: tencent.dt.b */
/* loaded from: classes.dex */
public class C1676b extends AnimatorListenerAdapter {
    public final /* synthetic */ ENDownloadView this$0;

    public C1676b(ENDownloadView eNDownloadView) {
        this.this$0 = eNDownloadView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        ENDownloadView eNDownloadView = this.this$0;
        eNDownloadView.f4958a = 1;
        ENDownloadView.m9983a(eNDownloadView);
    }
}
