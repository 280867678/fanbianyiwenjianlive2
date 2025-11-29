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
    private static final String f7364a = "MediaButtonReceiver";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null || !"android.intent.action.MEDIA_BUTTON".equals(intent.getAction()) || !intent.hasExtra("android.intent.extra.KEY_EVENT")) {
            Log.d(f7364a, "Ignore unsupported intent: " + intent);
            return;
        }
        ComponentName a = m36821a(context, "android.intent.action.MEDIA_BUTTON");
        if (a != null) {
            intent.setComponent(a);
            m36822a(context, intent);
            return;
        }
        ComponentName a2 = m36821a(context, MediaBrowserServiceCompat.f7154c);
        if (a2 != null) {
            BroadcastReceiver.PendingResult goAsync = goAsync();
            Context applicationContext = context.getApplicationContext();
            C0910a aVar = new C0910a(applicationContext, intent, goAsync);
            MediaBrowserCompat mediaBrowserCompat = new MediaBrowserCompat(applicationContext, a2, aVar, null);
            aVar.m36818a(mediaBrowserCompat);
            mediaBrowserCompat.connect();
            return;
        }
        throw new IllegalStateException("Could not find any Service that handles android.intent.action.MEDIA_BUTTON or implements a media browser service.");
    }

    /* renamed from: androidx.media.session.MediaButtonReceiver$a */
    /* loaded from: classes.dex */
    private static class C0910a extends MediaBrowserCompat.ConnectionCallback {

        /* renamed from: a */
        private final Context f7365a;

        /* renamed from: b */
        private final Intent f7366b;

        /* renamed from: c */
        private final BroadcastReceiver.PendingResult f7367c;

        /* renamed from: d */
        private MediaBrowserCompat f7368d;

        C0910a(Context context, Intent intent, BroadcastReceiver.PendingResult pendingResult) {
            this.f7365a = context;
            this.f7366b = intent;
            this.f7367c = pendingResult;
        }

        /* renamed from: a */
        void m36818a(MediaBrowserCompat mediaBrowserCompat) {
            this.f7368d = mediaBrowserCompat;
        }

        @Override // android.support.p002v4.media.MediaBrowserCompat.ConnectionCallback
        public void onConnected() {
            try {
                new MediaControllerCompat(this.f7365a, this.f7368d.getSessionToken()).dispatchMediaButtonEvent((KeyEvent) this.f7366b.getParcelableExtra("android.intent.extra.KEY_EVENT"));
            } catch (RemoteException e) {
                Log.e(MediaButtonReceiver.f7364a, "Failed to create a media controller", e);
            }
            m36819a();
        }

        @Override // android.support.p002v4.media.MediaBrowserCompat.ConnectionCallback
        public void onConnectionSuspended() {
            m36819a();
        }

        @Override // android.support.p002v4.media.MediaBrowserCompat.ConnectionCallback
        public void onConnectionFailed() {
            m36819a();
        }

        /* renamed from: a */
        private void m36819a() {
            this.f7368d.disconnect();
            this.f7367c.finish();
        }
    }

    /* renamed from: a */
    public static KeyEvent m36820a(MediaSessionCompat mediaSessionCompat, Intent intent) {
        if (mediaSessionCompat == null || intent == null || !"android.intent.action.MEDIA_BUTTON".equals(intent.getAction()) || !intent.hasExtra("android.intent.extra.KEY_EVENT")) {
            return null;
        }
        KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
        mediaSessionCompat.getController().dispatchMediaButtonEvent(keyEvent);
        return keyEvent;
    }

    /* renamed from: a */
    public static PendingIntent m36824a(Context context, long j) {
        ComponentName a = m36825a(context);
        if (a != null) {
            return m36823a(context, a, j);
        }
        Log.w(f7364a, "A unique media button receiver could not be found in the given context, so couldn't build a pending intent.");
        return null;
    }

    /* renamed from: a */
    public static PendingIntent m36823a(Context context, ComponentName componentName, long j) {
        if (componentName == null) {
            Log.w(f7364a, "The component name of media button receiver should be provided.");
            return null;
        }
        int keyCode = PlaybackStateCompat.toKeyCode(j);
        if (keyCode == 0) {
            Log.w(f7364a, "Cannot build a media button pending intent with the given action: " + j);
            return null;
        }
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setComponent(componentName);
        intent.putExtra("android.intent.extra.KEY_EVENT", new KeyEvent(0, keyCode));
        return PendingIntent.getBroadcast(context, keyCode, intent, 0);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: a */
    public static ComponentName m36825a(Context context) {
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
        if (queryBroadcastReceivers.size() == 1) {
            ResolveInfo resolveInfo = queryBroadcastReceivers.get(0);
            return new ComponentName(resolveInfo.activityInfo.packageName, resolveInfo.activityInfo.name);
        } else if (queryBroadcastReceivers.size() <= 1) {
            return null;
        } else {
            Log.w(f7364a, "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
            return null;
        }
    }

    /* renamed from: a */
    private static void m36822a(Context context, Intent intent) {
        if (Build.VERSION.SDK_INT >= 26) {
            context.startForegroundService(intent);
        } else {
            context.startService(intent);
        }
    }

    /* renamed from: a */
    private static ComponentName m36821a(Context context, String str) {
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
