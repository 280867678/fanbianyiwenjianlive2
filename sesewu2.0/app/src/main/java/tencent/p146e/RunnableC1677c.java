package tencent.p146e;

import android.content.Intent;
import android.content.IntentSender;
import androidx.activity.ComponentActivity;

/* compiled from: ComponentActivity.java */
/* renamed from: tencent.e.c */
/* loaded from: classes.dex */
public class RunnableC1677c implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f8106a;

    /* renamed from: b */
    public final /* synthetic */ IntentSender.SendIntentException f8107b;
    public final /* synthetic */ ComponentActivity.C0015b this$1;

    public RunnableC1677c(ComponentActivity.C0015b bVar, int i, IntentSender.SendIntentException sendIntentException) {
        this.this$1 = bVar;
        this.f8106a = i;
        this.f8107b = sendIntentException;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.this$1.m8527a(this.f8106a, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", this.f8107b));
    }
}
