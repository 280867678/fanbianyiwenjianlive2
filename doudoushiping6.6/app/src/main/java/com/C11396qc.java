package com;

import android.app.AlertDialog;
import android.media.MediaPlayer;
import android.widget.MediaController;

/* compiled from: ۢۢۢۢۢۢۢۢۖۢۢۢۖۖۖۢۢۢۢۢۢۢۖۢۢۢۖۖۢۖ */
/* renamed from: com.qc */
/* loaded from: classes6.dex */
public class C11396qc implements MediaPlayer.OnErrorListener {

    /* renamed from: a */
    public final /* synthetic */ C11399qf f39000a;

    public C11396qc(C11399qf qfVar) {
        this.f39000a = qfVar;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        C11399qf qfVar = this.f39000a;
        qfVar.f39006c = -1;
        qfVar.f39007d = -1;
        MediaController mediaController = qfVar.f39013j;
        if (mediaController != null) {
            mediaController.hide();
        }
        C11399qf qfVar2 = this.f39000a;
        MediaPlayer.OnErrorListener onErrorListener = qfVar2.f39017n;
        if ((onErrorListener == null || !onErrorListener.onError(qfVar2.f39009f, i, i2)) && this.f39000a.getWindowToken() != null) {
            this.f39000a.getContext().getResources();
            new AlertDialog.Builder(this.f39000a.getContext()).setMessage(i == 200 ? 17039381 : 17039377).setPositiveButton(17039376, new DialogInterface$OnClickListenerC11395qb(this)).setCancelable(false).show();
        }
        return true;
    }
}
