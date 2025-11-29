package io.fabric.sdk.android.services.common;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import io.fabric.sdk.android.services.concurrency.AbstractRunnableC17661h;

/* renamed from: io.fabric.sdk.android.services.common.s */
/* loaded from: classes.dex */
public class C17639s extends Toast {
    public C17639s(Context context) {
        super(context);
    }

    @Override // android.widget.Toast
    public void show() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            super.show();
        } else {
            new Handler(Looper.getMainLooper()).post(new AbstractRunnableC17661h() { // from class: io.fabric.sdk.android.services.common.s.1
                @Override // java.lang.Runnable
                public void run() {
                    C17639s.super.show();
                }
            });
        }
    }

    /* renamed from: a */
    public static Toast m17758a(Context context, CharSequence charSequence, int i) {
        Toast makeText = Toast.makeText(context, charSequence, i);
        C17639s sVar = new C17639s(context);
        sVar.setView(makeText.getView());
        sVar.setDuration(makeText.getDuration());
        return sVar;
    }

    /* renamed from: a */
    public static Toast m17759a(Context context, int i, int i2) throws Resources.NotFoundException {
        return m17758a(context, context.getResources().getText(i), i2);
    }
}
