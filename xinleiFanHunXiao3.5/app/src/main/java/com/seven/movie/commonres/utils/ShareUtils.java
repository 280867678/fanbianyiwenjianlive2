package com.seven.movie.commonres.utils;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.common.use.util.ImageUtils;
import com.common.use.util.StringUtils;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.entity.ShareItemBean;
import com.seven.movie.commonres.widget.dialog.SystemShareDialog;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class ShareUtils {
    public SystemShareDialog systemShareDialog;

    public void Share(Context context, String str) {
        beastDialog(context, getShareList(context, str));
    }

    public List<ShareItemBean> getShareList(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        ArrayList arrayList = new ArrayList();
        ShareItemBean shareItemBean = new ShareItemBean();
        shareItemBean.setId("copy.link");
        shareItemBean.setImg(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, C4053R.mipmap.dtl_share_link)));
        shareItemBean.setName("复制链接");
        shareItemBean.setContent(str);
        arrayList.add(shareItemBean);
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.setType("text/plain");
        List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        if (queryIntentActivities != null && queryIntentActivities.size() > 0) {
            for (ResolveInfo resolveInfo : queryIntentActivities) {
                if (!screenList(arrayList, resolveInfo.activityInfo.packageName)) {
                    Intent intent2 = new Intent("android.intent.action.SEND");
                    intent2.setType("text/plain");
                    intent2.putExtra("android.intent.extra.TEXT", str);
                    intent2.setComponent(new ComponentName(resolveInfo.activityInfo.packageName, resolveInfo.activityInfo.name));
                    try {
                        PackageInfo packageInfo = packageManager.getPackageInfo(resolveInfo.activityInfo.packageName, 0);
                        Drawable applicationIcon = context.getPackageManager().getApplicationIcon(resolveInfo.activityInfo.packageName);
                        if (applicationIcon != null) {
                            Bitmap drawable2Bitmap = ImageUtils.drawable2Bitmap(applicationIcon);
                            ShareItemBean shareItemBean2 = new ShareItemBean();
                            shareItemBean2.setId(resolveInfo.activityInfo.packageName);
                            shareItemBean2.setName((String) packageManager.getApplicationLabel(packageInfo.applicationInfo));
                            shareItemBean2.setImg(drawable2Bitmap);
                            shareItemBean2.setIntent(intent2);
                            arrayList.add(shareItemBean2);
                        }
                    } catch (PackageManager.NameNotFoundException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
        return arrayList;
    }

    private boolean screenList(List<ShareItemBean> list, String str) {
        for (ShareItemBean shareItemBean : list) {
            if (str.equals(shareItemBean.getId())) {
                return true;
            }
        }
        return false;
    }

    public void beastDialog(Context context, List<ShareItemBean> list) {
        if (this.systemShareDialog == null) {
            this.systemShareDialog = new SystemShareDialog(context);
        }
        this.systemShareDialog.setShareItems(list);
        this.systemShareDialog.show();
    }

    public void onDestroy() {
        SystemShareDialog systemShareDialog = this.systemShareDialog;
        if (systemShareDialog != null) {
            systemShareDialog.dismiss();
        }
    }

    public static String getShareContent(String str) {
        String promotionWordsConfigContent = SessionManager.getDefault().getSessionBrand().getPromotionWordsConfigContent();
        String invitationCode = SessionManager.getDefault().getSessionUser().getInvitationCode();
        if (!StringUtils.isNotEmpty(promotionWordsConfigContent)) {
            return str;
        }
        String replace = promotionWordsConfigContent.replace("[tgm]", invitationCode).replace("[H5url]", str);
        SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
        SessionBrand sessionBrand = SessionManager.getDefault().getSessionBrand();
        if (SessionManager.getDefault().isMoneyVipPermissions()) {
            if (sessionBrand.getTotalDays() == 0) {
                return replace;
            }
            return replace + "\n在" + sessionUser.getShareExprireTime() + "前使用我的链接下载并完成注册可以获得我送你的VIP" + sessionBrand.getTotalDays() + "天哦！";
        } else if (SessionManager.getDefault().isPromotion()) {
            if (sessionBrand.getTotalDays() == 0) {
                return replace;
            }
            return replace + "\n使用我的链接下载并完成注册可以获得我送你的VIP" + sessionBrand.getTotalDays() + "天哦！";
        } else if (sessionBrand.getNonVipDays() == 0) {
            return replace;
        } else {
            return replace + "\n现在使用我的链接下载并完成注册可以获得我送你的VIP" + sessionBrand.getNonVipDays() + "天哦！";
        }
    }

    public static String getShareCommunityContent(String str, String str2) {
        SessionBrand sessionBrand = SessionManager.getDefault().getSessionBrand();
        if (str.length() > 200) {
            str = str.substring(0, 200);
        }
        if (!StringUtils.isNotEmpty(str)) {
            return str2;
        }
        return "[" + sessionBrand.getName() + "]" + str + "...更多高清图片与视频戳我：" + str2;
    }

    public static String getShareHandleContent(String str, int i, int i2, long j, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("?s=" + (j / 1000));
        sb.append("&p=" + Integer.toHexString(i));
        sb.append("&c=" + Integer.toHexString(i2));
        if (!TextUtils.isEmpty(str2)) {
            sb.append("&a=" + str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            sb.append("&t=" + str3);
        }
        sb.append("&time=" + System.currentTimeMillis());
        return sb.toString();
    }

    public static String getResultShareContent(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(SessionManager.getDefault().getSessionBrand().getName());
        sb.append("力荐");
        sb.append(StringUtils.emptyString(str) + "。");
        sb.append("观看戳我：");
        sb.append(str2);
        return sb.toString();
    }
}
