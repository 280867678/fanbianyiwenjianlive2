package com.ksad.download;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import com.kwad.sdk.api.core.fragment.FileProvider;
import com.kwad.sdk.core.download.DownloadParams;
import com.ss.android.downloadad.api.constant.AdBaseConstants;
import java.io.File;

/* loaded from: classes6.dex */
public final class g {
    public static PendingIntent a(DownloadTask downloadTask) {
        File file = new File(downloadTask.getTargetFilePath());
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addFlags(268435456);
        intent.addFlags(3);
        Context a2 = b.a();
        Uri a3 = a(a2, file);
        intent.setDataAndType(a3, AdBaseConstants.MIME_APK);
        for (ResolveInfo resolveInfo : a2.getPackageManager().queryIntentActivities(intent, 65536)) {
            a2.grantUriPermission(resolveInfo.activityInfo.packageName, a3, 3);
        }
        if (b.f1332a && (downloadTask.getTag() instanceof DownloadParams) && ((DownloadParams) downloadTask.getTag()).requestInstallPermission) {
            intent = a(intent);
        }
        return PendingIntent.getActivity(a2, downloadTask.getId(), intent, 134217728);
    }

    public static PendingIntent a(File file, int i, boolean z) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addFlags(268435456);
        intent.addFlags(3);
        Context a2 = b.a();
        Uri a3 = a(a2, file);
        intent.setDataAndType(a3, AdBaseConstants.MIME_APK);
        for (ResolveInfo resolveInfo : a2.getPackageManager().queryIntentActivities(intent, 65536)) {
            a2.grantUriPermission(resolveInfo.activityInfo.packageName, a3, 3);
        }
        if (z && b.f1332a) {
            intent = a(intent);
        }
        return PendingIntent.getActivity(a2, i, intent, 134217728);
    }

    public static PendingIntent a(String str, int i) {
        Context a2 = b.a();
        Intent launchIntentForPackage = a2.getPackageManager().getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            return null;
        }
        return PendingIntent.getActivity(a2, i, launchIntentForPackage, 134217728);
    }

    private static Intent a(Intent intent) {
        Intent intent2 = new Intent("intent.action.requestInstallPermission");
        intent2.putExtra("fromNotification", true);
        intent2.putExtra("pendingIntent", intent);
        intent2.addFlags(268435456);
        return intent2;
    }

    private static Uri a(Context context, File file) {
        if (Build.VERSION.SDK_INT >= 24) {
            return FileProvider.getUriForFile(context, context.getPackageName() + ".adFileProvider", file);
        }
        return Uri.fromFile(file);
    }
}
