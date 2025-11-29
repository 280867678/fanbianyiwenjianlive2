package androidx.media.session;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.RemoteException;
import android.support.p002v4.media.MediaBrowserCompat;
import android.support.p002v4.media.session.MediaControllerCompat;
import android.support.p002v4.media.session.MediaSessionCompat;
import android.support.p002v4.media.session.PlaybackStateCompat;
import android.util.Log;
import android.view.KeyEvent;
import androidx.annotation.RestrictTo;
import androidx.media.MediaBrowserServiceCompat;
import java.util.List;

/* loaded from: classes.dex */
public class MediaButtonReceiver extends BroadcastReceiver {

    /* renamed from: a */
    private static final String f5921a = "MediaButtonReceiver";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null || !"android.intent.action.MEDIA_BUTTON".equals(intent.getAction()) || !intent.hasExtra("android.intent.extra.KEY_EVENT")) {
            Log.d(f5921a, "Ignore unsupported intent: " + intent);
            return;
        }
        ComponentName a = m33123a(context, "android.intent.action.MEDIA_BUTTON");
        if (a != null) {
            intent.setComponent(a);
            m33124a(context, intent);
            return;
        }
        ComponentName a2 = m33123a(context, MediaBrowserServiceCompat.f5711c);
        if (a2 != null) {
            BroadcastReceiver.PendingResult goAsync = goAsync();
            Context applicationContext = context.getApplicationContext();
            C0784a aVar = new C0784a(applicationContext, intent, goAsync);
            MediaBrowserCompat mediaBrowserCompat = new MediaBrowserCompat(applicationContext, a2, aVar, null);
            aVar.m33120a(mediaBrowserCompat);
            mediaBrowserCompat.connect();
            return;
        }
        throw new IllegalStateException("Could not find any Service that handles android.intent.action.MEDIA_BUTTON or implements a media browser service.");
    }

    /* renamed from: androidx.media.session.MediaButtonReceiver$a */
    /* loaded from: classes.dex */
    private static class C0784a extends MediaBrowserCompat.ConnectionCallback {

        /* renamed from: a */
        private final Context f5922a;

        /* renamed from: b */
        private final Intent f5923b;

        /* renamed from: c */
        private final BroadcastReceiver.PendingResult f5924c;

        /* renamed from: d */
        private MediaBrowserCompat f5925d;

        C0784a(Context context, Intent intent, BroadcastReceiver.PendingResult pendingResult) {
            this.f5922a = context;
            this.f5923b = intent;
            this.f5924c = pendingResult;
        }

        /* renamed from: a */
        void m33120a(MediaBrowserCompat mediaBrowserCompat) {
            this.f5925d = mediaBrowserCompat;
        }

        @Override // android.support.p002v4.media.MediaBrowserCompat.ConnectionCallback
        public void onConnected() {
            try {
                new MediaControllerCompat(this.f5922a, this.f5925d.getSessionToken()).dispatchMediaButtonEvent((KeyEvent) this.f5923b.getParcelableExtra("android.intent.extra.KEY_EVENT"));
            } catch (RemoteException e) {
                Log.e(MediaButtonReceiver.f5921a, "Failed to create a media controller", e);
            }
            m33121a();
        }

        @Override // android.support.p002v4.media.MediaBrowserCompat.ConnectionCallback
        public void onConnectionSuspended() {
            m33121a();
        }

        @Override // android.support.p002v4.media.MediaBrowserCompat.ConnectionCallback
        public void onConnectionFailed() {
            m33121a();
        }

        /* renamed from: a */
        private void m33121a() {
            this.f5925d.disconnect();
            this.f5924c.finish();
        }
    }

    /* renamed from: a */
    public static KeyEvent m33122a(MediaSessionCompat mediaSessionCompat, Intent intent) {
        if (mediaSessionCompat == null || intent == null || !"android.intent.action.MEDIA_BUTTON".equals(intent.getAction()) || !intent.hasExtra("android.intent.extra.KEY_EVENT")) {
            return null;
        }
        KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
        mediaSessionCompat.getController().dispatchMediaButtonEvent(keyEvent);
        return keyEvent;
    }

    /* renamed from: a */
    public static PendingIntent m33126a(Context context, long j) {
        ComponentName a = m33127a(context);
        if (a != null) {
            return m33125a(context, a, j);
        }
        Log.w(f5921a, "A unique media button receiver could not be found in the given context, so couldn't build a pending intent.");
        return null;
    }

    /* renamed from: a */
    public static PendingIntent m33125a(Context context, ComponentName componentName, long j) {
        if (componentName == null) {
            Log.w(f5921a, "The component name of media button receiver should be provided.");
            return null;
        }
        int keyCode = PlaybackStateCompat.toKeyCode(j);
        if (keyCode == 0) {
            Log.w(f5921a, "Cannot build a media button pending intent with the given action: " + j);
            return null;
        }
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setComponent(componentName);
        intent.putExtra("android.intent.extra.KEY_EVENT", new KeyEvent(0, keyCode));
        return PendingIntent.getBroadcast(context, keyCode, intent, 0);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: a */
    public static ComponentName m33127a(Context context) {
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
        if (queryBroadcastReceivers.size() == 1) {
            ResolveInfo resolveInfo = queryBroadcastReceivers.get(0);
            return new ComponentName(resolveInfo.activityInfo.packageName, resolveInfo.activityInfo.name);
        } else if (queryBroadcastReceivers.size() <= 1) {
            return null;
        } else {
            Log.w(f5921a, "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
            return null;
        }
    }

    /* renamed from: a */
    private static void m33124a(Context context, Intent intent) {
        if (Build.VERSION.SDK_INT >= 26) {
            context.startForegroundService(intent);
        } else {
            context.startService(intent);
        }
    }

    /* renamed from: a */
    private static ComponentName m33123a(Context context, String str) {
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
