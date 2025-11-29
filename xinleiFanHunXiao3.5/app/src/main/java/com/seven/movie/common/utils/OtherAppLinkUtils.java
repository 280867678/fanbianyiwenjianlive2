package com.seven.movie.common.utils;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.common.use.util.ToastUtils;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import timber.log.Timber;

/* loaded from: classes10.dex */
public class OtherAppLinkUtils {
    public static boolean canOpenURL(Context context, String str) {
        if (str != null && !str.isEmpty()) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent.addFlags(268435456);
                return intent.resolveActivity(context.getPackageManager()) != null;
            } catch (Exception e) {
                Timber.m36e("Could not check if URL '" + str + "' can be opened: " + e.getMessage(), new Object[0]);
            }
        }
        return false;
    }

    public static void openURL(Context context, Activity activity, String str) {
        if (str != null && !str.isEmpty()) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                String packageName = context.getPackageName();
                ComponentName resolveActivity = intent.resolveActivity(context.getPackageManager());
                String packageName2 = resolveActivity != null ? resolveActivity.getPackageName() : "";
                if (activity == null || !packageName.equals(packageName2)) {
                    intent.addFlags(268435456);
                }
                if (activity != null) {
                    activity.startActivity(intent);
                } else {
                    context.getApplicationContext().startActivity(intent);
                }
            } catch (Exception e) {
                Timber.m36e("Could not open UR '" + str + "': " + e.getMessage(), new Object[0]);
            }
        }
    }

    public static void openPotatoUrl(final Activity activity, String str) {
        if (canOpenURL(activity, str)) {
            openURL(activity, activity, str);
            return;
        }
        final JumpDialog jumpDialog = new JumpDialog(activity);
        jumpDialog.setTtitle(activity.getResources().getString(C4053R.string.dl_potato_title));
        jumpDialog.setContent(activity.getResources().getString(C4053R.string.dl_potato_content));
        jumpDialog.setRightText(activity.getResources().getString(C4053R.string.dl_potato_right_Text));
        jumpDialog.setLeftText(activity.getResources().getString(C4053R.string.cancel));
        jumpDialog.show();
        jumpDialog.onConfirmClickListener(new View.OnClickListener() { // from class: com.seven.movie.common.utils.-$$Lambda$OtherAppLinkUtils$-3ebH6PGqciwKS1r60wEOlhkezg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OtherAppLinkUtils.lambda$openPotatoUrl$0(JumpDialog.this, activity, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$openPotatoUrl$0(JumpDialog jumpDialog, Activity activity, View view) {
        jumpDialog.dismiss();
        openURL(activity, activity, ChannelInfoMgr.getDownPotatoAndroid());
        ToastUtils.showShort("前往下载");
    }
}
