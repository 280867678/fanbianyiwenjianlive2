package android.support.p025v4.media.session;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.RemoteException;
import android.support.p025v4.media.MediaBrowserCompat;
import android.util.Log;
import android.view.KeyEvent;
import java.util.List;

/* renamed from: android.support.v4.media.session.MediaButtonReceiver */
/* loaded from: classes.dex */
public class MediaButtonReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null || !"android.intent.action.MEDIA_BUTTON".equals(intent.getAction()) || !intent.hasExtra("android.intent.extra.KEY_EVENT")) {
            Log.d("MediaButtonReceiver", "Ignore unsupported intent: " + intent);
            return;
        }
        ComponentName a = m23975a(context, "android.intent.action.MEDIA_BUTTON");
        if (a != null) {
            intent.setComponent(a);
            m23976a(context, intent);
            return;
        }
        ComponentName a2 = m23975a(context, "android.media.browse.MediaBrowserService");
        if (a2 != null) {
            BroadcastReceiver.PendingResult goAsync = goAsync();
            Context applicationContext = context.getApplicationContext();
            C0432a aVar = new C0432a(applicationContext, intent, goAsync);
            MediaBrowserCompat mediaBrowserCompat = new MediaBrowserCompat(applicationContext, a2, aVar, null);
            aVar.m23973a(mediaBrowserCompat);
            mediaBrowserCompat.m24129a();
            return;
        }
        throw new IllegalStateException("Could not find any Service that handles android.intent.action.MEDIA_BUTTON or implements a media browser service.");
    }

    /* renamed from: android.support.v4.media.session.MediaButtonReceiver$a */
    /* loaded from: classes.dex */
    private static class C0432a extends MediaBrowserCompat.C0372b {

        /* renamed from: c */
        private final Context f2334c;

        /* renamed from: d */
        private final Intent f2335d;

        /* renamed from: e */
        private final BroadcastReceiver.PendingResult f2336e;

        /* renamed from: f */
        private MediaBrowserCompat f2337f;

        C0432a(Context context, Intent intent, BroadcastReceiver.PendingResult pendingResult) {
            this.f2334c = context;
            this.f2335d = intent;
            this.f2336e = pendingResult;
        }

        /* renamed from: a */
        void m23973a(MediaBrowserCompat mediaBrowserCompat) {
            this.f2337f = mediaBrowserCompat;
        }

        @Override // android.support.p025v4.media.MediaBrowserCompat.C0372b
        /* renamed from: a */
        public void mo23974a() {
            try {
                new MediaControllerCompat(this.f2334c, this.f2337f.m24127c()).m23969a((KeyEvent) this.f2335d.getParcelableExtra("android.intent.extra.KEY_EVENT"));
            } catch (RemoteException e) {
                Log.e("MediaButtonReceiver", "Failed to create a media controller", e);
            }
            m23970d();
        }

        @Override // android.support.p025v4.media.MediaBrowserCompat.C0372b
        /* renamed from: b */
        public void mo23972b() {
            m23970d();
        }

        @Override // android.support.p025v4.media.MediaBrowserCompat.C0372b
        /* renamed from: c */
        public void mo23971c() {
            m23970d();
        }

        /* renamed from: d */
        private void m23970d() {
            this.f2337f.m24128b();
            this.f2336e.finish();
        }
    }

    /* renamed from: a */
    private static void m23976a(Context context, Intent intent) {
        if (Build.VERSION.SDK_INT >= 26) {
            context.startForegroundService(intent);
        } else {
            context.startService(intent);
        }
    }

    /* renamed from: a */
    private static ComponentName m23975a(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent(str);
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
        if (queryIntentServices.size() == 1) {
            ResolveInfo resolveInfo = queryIntentServices.get(0);
            return new ComponentName(resolveInfo.serviceInfo.packageName, resolveInfo.serviceInfo.name);
        } else if (queryIntentServices.isEmpty()) {
            return null;
        } else {
            throw new IllegalStateException("Expected 1 service that handles " + str + ", found " + queryIntentServices.size());
        }
    }
}
