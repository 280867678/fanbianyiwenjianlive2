package androidx.core.content.p006pm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* renamed from: androidx.core.content.pm.ShortcutManagerCompat */
/* loaded from: classes.dex */
public class ShortcutManagerCompat {

    /* renamed from: androidx.core.content.pm.ShortcutManagerCompat$1 */
    /* loaded from: classes.dex */
    public class C02501 extends BroadcastReceiver {

        /* renamed from: a */
        public final /* synthetic */ IntentSender f3208a;

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            try {
                this.f3208a.sendIntent(context, 0, null, null, null);
            } catch (IntentSender.SendIntentException unused) {
            }
        }
    }

    /* renamed from: androidx.core.content.pm.ShortcutManagerCompat$Api25Impl */
    /* loaded from: classes.dex */
    private static class Api25Impl {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: androidx.core.content.pm.ShortcutManagerCompat$ShortcutMatchFlags */
    /* loaded from: classes.dex */
    public @interface ShortcutMatchFlags {
    }
}
