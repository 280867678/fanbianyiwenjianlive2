package com;

import android.content.DialogInterface;
import android.media.MediaPlayer;

/* compiled from: ۢۖۖۢۖۖۢۢۢۢۢۖۢۢۢۖۖۖۢۢۢۢۖۢۖۢۢۖۖۢ */
/* renamed from: com.qb */
/* loaded from: classes6.dex */
public class DialogInterface$OnClickListenerC11395qb implements DialogInterface.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ C11396qc f38999a;

    public DialogInterface$OnClickListenerC11395qb(C11396qc qcVar) {
        this.f38999a = qcVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        C11399qf qfVar = this.f38999a.f39000a;
        MediaPlayer.OnCompletionListener onCompletionListener = qfVar.f39014k;
        if (onCompletionListener != null) {
            onCompletionListener.onCompletion(qfVar.f39009f);
        }
    }
}
