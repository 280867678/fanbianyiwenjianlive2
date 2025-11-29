package com;

import android.media.MediaPlayer;
import android.widget.MediaController;

/* compiled from: ۖۢۖۢۢۢۢۢۖۢۖۖۢۢۢۢۢۖۢۖۖۢۢۢۖۖۖۢۖۖ */
/* renamed from: com.pZ */
/* loaded from: classes6.dex */
public class C11229pZ implements MediaPlayer.OnCompletionListener {

    /* renamed from: a */
    public final /* synthetic */ C11399qf f38404a;

    public C11229pZ(C11399qf qfVar) {
        this.f38404a = qfVar;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        C11399qf qfVar = this.f38404a;
        qfVar.f39006c = 5;
        qfVar.f39007d = 5;
        MediaController mediaController = qfVar.f39013j;
        if (mediaController != null) {
            mediaController.hide();
        }
        C11399qf qfVar2 = this.f38404a;
        MediaPlayer.OnCompletionListener onCompletionListener = qfVar2.f39014k;
        if (onCompletionListener != null) {
            onCompletionListener.onCompletion(qfVar2.f39009f);
        }
    }
}
