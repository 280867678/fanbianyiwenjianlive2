package com.lody.virtual.server.notification;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RemoteViews;
import android.widget.TextView;
import com.lody.virtual.C4379R;
import com.lody.virtual.helper.utils.Reflect;
import com.lody.virtual.helper.utils.VLog;
import com.lody.virtual.remote.InstalledAppInfo;
import com.lody.virtual.remote.VParceledListSlice;
import java.util.HashMap;

/* loaded from: classes2.dex */
public class RemoteViewsFixer {
    public static final String TAG = NotificationCompat.TAG;
    public NotificationCompat mNotificationCompat;
    public int notification_max_height;
    public int notification_mid_height;
    public int notification_min_height;
    public int notification_padding;
    public int notification_panel_width;
    public int notification_side_padding;
    public final HashMap<String, Bitmap> mImages = new HashMap<>();
    public boolean init = false;
    public final WidthCompat mWidthCompat = new WidthCompat();

    public RemoteViewsFixer(NotificationCompat notificationCompat) {
        this.mNotificationCompat = notificationCompat;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.view.View apply(android.content.Context r10, android.widget.RemoteViews r11) {
        /*
            r9 = this;
            java.lang.String r0 = "setTagInternal"
            r1 = 2
            r2 = 0
            r3 = 1
            r4 = 0
            android.view.LayoutInflater r10 = android.view.LayoutInflater.from(r10)     // Catch: java.lang.Exception -> L41
            int r5 = r11.getLayoutId()     // Catch: java.lang.Exception -> L41
            android.view.View r10 = r10.inflate(r5, r2, r4)     // Catch: java.lang.Exception -> L41
            com.lody.virtual.helper.utils.Reflect r5 = com.lody.virtual.helper.utils.Reflect.m8619on(r10)     // Catch: java.lang.Exception -> L34
            java.lang.Object[] r6 = new java.lang.Object[r1]     // Catch: java.lang.Exception -> L34
            java.lang.String r7 = "com.android.internal.R$id"
            com.lody.virtual.helper.utils.Reflect r7 = com.lody.virtual.helper.utils.Reflect.m8618on(r7)     // Catch: java.lang.Exception -> L34
            java.lang.String r8 = "widget_frame"
            java.lang.Object r7 = r7.get(r8)     // Catch: java.lang.Exception -> L34
            r6[r4] = r7     // Catch: java.lang.Exception -> L34
            int r7 = r11.getLayoutId()     // Catch: java.lang.Exception -> L34
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Exception -> L34
            r6[r3] = r7     // Catch: java.lang.Exception -> L34
            r5.call(r0, r6)     // Catch: java.lang.Exception -> L34
            goto L4e
        L34:
            r5 = move-exception
            java.lang.String r6 = com.lody.virtual.server.notification.RemoteViewsFixer.TAG     // Catch: java.lang.Exception -> L3f
            java.lang.Object[] r7 = new java.lang.Object[r3]     // Catch: java.lang.Exception -> L3f
            r7[r4] = r5     // Catch: java.lang.Exception -> L3f
            com.lody.virtual.helper.utils.VLog.m8609w(r6, r0, r7)     // Catch: java.lang.Exception -> L3f
            goto L4e
        L3f:
            r0 = move-exception
            goto L43
        L41:
            r0 = move-exception
            r10 = r2
        L43:
            java.lang.String r5 = com.lody.virtual.server.notification.RemoteViewsFixer.TAG
            java.lang.Object[] r6 = new java.lang.Object[r3]
            r6[r4] = r0
            java.lang.String r0 = "inflate"
            com.lody.virtual.helper.utils.VLog.m8609w(r5, r0, r6)
        L4e:
            if (r10 == 0) goto La8
            com.lody.virtual.helper.utils.Reflect r11 = com.lody.virtual.helper.utils.Reflect.m8619on(r11)
            java.lang.String r0 = "mActions"
            java.lang.Object r11 = r11.get(r0)
            java.util.ArrayList r11 = (java.util.ArrayList) r11
            if (r11 == 0) goto Lb1
            java.lang.String r0 = com.lody.virtual.server.notification.RemoteViewsFixer.TAG
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "apply actions:"
            r5.append(r6)
            int r6 = r11.size()
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            java.lang.Object[] r6 = new java.lang.Object[r4]
            com.lody.virtual.helper.utils.VLog.m8614d(r0, r5, r6)
            java.util.Iterator r11 = r11.iterator()
        L7e:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto Lb1
            java.lang.Object r0 = r11.next()
            com.lody.virtual.helper.utils.Reflect r0 = com.lody.virtual.helper.utils.Reflect.m8619on(r0)     // Catch: java.lang.Exception -> L9b
            java.lang.String r5 = "apply"
            r6 = 3
            java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch: java.lang.Exception -> L9b
            r6[r4] = r10     // Catch: java.lang.Exception -> L9b
            r6[r3] = r2     // Catch: java.lang.Exception -> L9b
            r6[r1] = r2     // Catch: java.lang.Exception -> L9b
            r0.call(r5, r6)     // Catch: java.lang.Exception -> L9b
            goto L7e
        L9b:
            r0 = move-exception
            java.lang.String r5 = com.lody.virtual.server.notification.RemoteViewsFixer.TAG
            java.lang.Object[] r6 = new java.lang.Object[r3]
            r6[r4] = r0
            java.lang.String r0 = "apply action"
            com.lody.virtual.helper.utils.VLog.m8609w(r5, r0, r6)
            goto L7e
        La8:
            java.lang.String r11 = com.lody.virtual.server.notification.RemoteViewsFixer.TAG
            java.lang.Object[] r0 = new java.lang.Object[r4]
            java.lang.String r1 = "create views"
            com.lody.virtual.helper.utils.VLog.m8613e(r11, r1, r0)
        Lb1:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lody.virtual.server.notification.RemoteViewsFixer.apply(android.content.Context, android.widget.RemoteViews):android.view.View");
    }

    private View createView(Context context, RemoteViews remoteViews, boolean z, boolean z2) {
        if (remoteViews == null) {
            return null;
        }
        Context hostContext = this.mNotificationCompat.getHostContext();
        init(hostContext);
        String str = TAG;
        VLog.m8610v(str, "createView:big=" + z + ",system=" + z2, new Object[0]);
        int i = z ? this.notification_max_height : this.notification_min_height;
        int notificationWidth = this.mWidthCompat.getNotificationWidth(hostContext, this.notification_panel_width, i, this.notification_side_padding);
        String str2 = TAG;
        VLog.m8610v(str2, "createView:getNotificationWidth=" + notificationWidth, new Object[0]);
        FrameLayout frameLayout = new FrameLayout(context);
        VLog.m8610v(TAG, "createView:apply", new Object[0]);
        View apply = apply(context, remoteViews);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 16;
        frameLayout.addView(apply, layoutParams);
        if (apply instanceof ViewGroup) {
            VLog.m8610v(TAG, "createView:fixTextView", new Object[0]);
            fixTextView((ViewGroup) apply);
        }
        int i2 = (!z2 && z) ? Integer.MIN_VALUE : InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE;
        VLog.m8610v(TAG, "createView:layout", new Object[0]);
        frameLayout.layout(0, 0, notificationWidth, i);
        frameLayout.measure(View.MeasureSpec.makeMeasureSpec(notificationWidth, InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE), View.MeasureSpec.makeMeasureSpec(i, i2));
        frameLayout.layout(0, 0, notificationWidth, frameLayout.getMeasuredHeight());
        String str3 = TAG;
        VLog.m8610v(str3, "notification:systemId=" + z2 + ",max=%d/%d, szie=%d/%d", Integer.valueOf(notificationWidth), Integer.valueOf(i), Integer.valueOf(frameLayout.getMeasuredWidth()), Integer.valueOf(frameLayout.getMeasuredHeight()));
        return frameLayout;
    }

    private void fixTextView(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                if (isSingleLine(textView)) {
                    textView.setSingleLine(false);
                    textView.setMaxLines(1);
                }
            } else if (childAt instanceof ViewGroup) {
                fixTextView((ViewGroup) childAt);
            }
        }
    }

    private int getDimem(Context context, Context context2, String str, int i) {
        int identifier;
        if (!(context2 == null || (identifier = context2.getResources().getIdentifier(str, "dimen", NotificationCompat.SYSTEM_UI_PKG)) == 0)) {
            try {
                return Math.round(context2.getResources().getDimension(identifier));
            } catch (Exception unused) {
            }
        }
        if (i == 0) {
            return 0;
        }
        return Math.round(context.getResources().getDimension(i));
    }

    private void init(Context context) {
        if (!this.init) {
            this.init = true;
            if (this.notification_panel_width == 0) {
                Context context2 = null;
                try {
                    context2 = context.createPackageContext(NotificationCompat.SYSTEM_UI_PKG, 2);
                } catch (PackageManager.NameNotFoundException unused) {
                }
                if (Build.VERSION.SDK_INT <= 19) {
                    this.notification_side_padding = 0;
                } else {
                    this.notification_side_padding = getDimem(context, context2, "notification_side_padding", C4379R.dimen.notification_side_padding);
                }
                this.notification_panel_width = getDimem(context, context2, "notification_panel_width", C4379R.dimen.notification_panel_width);
                if (this.notification_panel_width <= 0) {
                    this.notification_panel_width = context.getResources().getDisplayMetrics().widthPixels;
                }
                this.notification_min_height = getDimem(context, context2, "notification_min_height", C4379R.dimen.notification_min_height);
                this.notification_max_height = getDimem(context, context2, "notification_max_height", C4379R.dimen.notification_max_height);
                this.notification_mid_height = getDimem(context, context2, "notification_mid_height", C4379R.dimen.notification_mid_height);
                this.notification_padding = getDimem(context, context2, "notification_padding", C4379R.dimen.notification_padding);
            }
        }
    }

    private boolean isSingleLine(TextView textView) {
        try {
            return ((Boolean) Reflect.m8619on(textView).get("mSingleLine")).booleanValue();
        } catch (Exception unused) {
            return (textView.getInputType() & VParceledListSlice.MAX_FIRST_IPC_SIZE) != 0;
        }
    }

    public Bitmap createBitmap(View view) {
        if (view == null) {
            return null;
        }
        view.setDrawingCacheEnabled(true);
        view.buildDrawingCache();
        return view.getDrawingCache();
    }

    public RemoteViews makeRemoteViews(String str, Context context, RemoteViews remoteViews, boolean z, boolean z2) {
        int i;
        Bitmap bitmap;
        if (remoteViews == null) {
            return null;
        }
        PendIntentCompat pendIntentCompat = new PendIntentCompat(remoteViews);
        if (!z2 || pendIntentCompat.findPendIntents() <= 0) {
            i = C4379R.C4382layout.custom_notification_lite;
        } else {
            i = C4379R.C4382layout.custom_notification;
        }
        String str2 = TAG;
        VLog.m8610v(str2, "createviews id = " + i, new Object[0]);
        RemoteViews remoteViews2 = new RemoteViews(this.mNotificationCompat.getHostContext().getPackageName(), i);
        VLog.m8610v(TAG, "remoteViews to view", new Object[0]);
        View view = toView(context, remoteViews, z, false);
        VLog.m8610v(TAG, "start createBitmap", new Object[0]);
        Bitmap createBitmap = createBitmap(view);
        if (createBitmap == null) {
            String str3 = TAG;
            VLog.m8613e(str3, "bmp is null,contentView=" + remoteViews, new Object[0]);
        } else {
            String str4 = TAG;
            VLog.m8610v(str4, "bmp w=" + createBitmap.getWidth() + ",h=" + createBitmap.getHeight(), new Object[0]);
        }
        synchronized (this.mImages) {
            bitmap = this.mImages.get(str);
        }
        if (bitmap != null && !bitmap.isRecycled()) {
            String str5 = TAG;
            VLog.m8610v(str5, "recycle " + str, new Object[0]);
            bitmap.recycle();
        }
        remoteViews2.setImageViewBitmap(C4379R.C4381id.im_main, createBitmap);
        String str6 = TAG;
        VLog.m8610v(str6, "createview " + str, new Object[0]);
        synchronized (this.mImages) {
            this.mImages.put(str, createBitmap);
        }
        if (z2 && i == C4379R.C4382layout.custom_notification) {
            VLog.m8610v(TAG, "start setPendIntent", new Object[0]);
            try {
                pendIntentCompat.setPendIntent(remoteViews2, toView(this.mNotificationCompat.getHostContext(), remoteViews2, z, false), view);
            } catch (Exception e) {
                VLog.m8613e(TAG, "setPendIntent error", e);
            }
        }
        return remoteViews2;
    }

    public View toView(Context context, RemoteViews remoteViews, boolean z, boolean z2) {
        try {
            return createView(context, remoteViews, z, z2);
        } catch (Throwable th) {
            VLog.m8609w(TAG, "toView 1", th);
            try {
                return LayoutInflater.from(context).inflate(remoteViews.getLayoutId(), (ViewGroup) null);
            } catch (Throwable th2) {
                VLog.m8609w(TAG, "toView 2", th2);
                return null;
            }
        }
    }
}
