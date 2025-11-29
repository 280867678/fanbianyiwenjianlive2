package com.seven.movie.commonres.utils;

import android.app.Dialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.common.use.util.ImageUtils;
import com.common.use.util.StringUtils;
import com.seven.movie.commonres.R$mipmap;
import com.seven.movie.commonres.entity.ShareItemBean;
import com.seven.movie.commonres.widget.dialog.SystemShareDialog;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import java.util.ArrayList;
import java.util.List;

public class ShareUtils {
    public SystemShareDialog systemShareDialog;

    public void Share(Context context, String str) {
        beastDialog(context, getShareList(context, str));
    }

    public List<ShareItemBean> getShareList(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        List<ShareItemBean> arrayList = new ArrayList();
        ShareItemBean shareItemBean = new ShareItemBean();
        shareItemBean.setId("copy.link");
        shareItemBean.setImg(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R$mipmap.dtl_share_link)));
        shareItemBean.setName("复制链接");
        shareItemBean.setContent(str);
        arrayList.add(shareItemBean);
        Intent intent = new Intent();
        String str2 = "android.intent.action.SEND";
        intent.setAction(str2);
        String str3 = "text/plain";
        intent.setType(str3);
        List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        if (queryIntentActivities != null && queryIntentActivities.size() > 0) {
            for (ResolveInfo resolveInfo : queryIntentActivities) {
                if (!screenList(arrayList, resolveInfo.activityInfo.packageName)) {
                    Intent intent2 = new Intent(str2);
                    intent2.setType(str3);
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
                    } catch (NameNotFoundException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
        return arrayList;
    }

    private boolean screenList(List<ShareItemBean> list, String str) {
        for (ShareItemBean id : list) {
            if (str.equals(id.getId())) {
                return true;
            }
        }
        return null;
    }

    public void beastDialog(Context context, List<ShareItemBean> list) {
        if (this.systemShareDialog == null) {
            this.systemShareDialog = new SystemShareDialog(context);
        }
        this.systemShareDialog.setShareItems(list);
        this.systemShareDialog.show();
    }

    public void onDestroy() {
        Dialog dialog = this.systemShareDialog;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    public static String getShareContent(String str) {
        Object promotionWordsConfigContent = SessionManager.getDefault().getSessionBrand().getPromotionWordsConfigContent();
        CharSequence invitationCode = SessionManager.getDefault().getSessionUser().getInvitationCode();
        if (!StringUtils.isNotEmpty(promotionWordsConfigContent)) {
            return str;
        }
        str = promotionWordsConfigContent.replace("[tgm]", invitationCode).replace("[H5url]", str);
        SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
        SessionBrand sessionBrand = SessionManager.getDefault().getSessionBrand();
        String str2 = "天哦！";
        if (SessionManager.getDefault().isMoneyVipPermissions()) {
            if (sessionBrand.getTotalDays() == 0) {
                return str;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append("\n在");
            stringBuilder.append(sessionUser.getShareExprireTime());
            stringBuilder.append("前使用我的链接下载并完成注册可以获得我送你的VIP");
            stringBuilder.append(sessionBrand.getTotalDays());
            stringBuilder.append(str2);
            return stringBuilder.toString();
        } else if (SessionManager.getDefault().isPromotion()) {
            if (sessionBrand.getTotalDays() == 0) {
                return str;
            }
            r0 = new StringBuilder();
            r0.append(str);
            r0.append("\n使用我的链接下载并完成注册可以获得我送你的VIP");
            r0.append(sessionBrand.getTotalDays());
            r0.append(str2);
            return r0.toString();
        } else if (sessionBrand.getNonVipDays() == 0) {
            return str;
        } else {
            r0 = new StringBuilder();
            r0.append(str);
            r0.append("\n现在使用我的链接下载并完成注册可以获得我送你的VIP");
            r0.append(sessionBrand.getNonVipDays());
            r0.append(str2);
            return r0.toString();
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
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[");
        stringBuilder.append(sessionBrand.getName());
        stringBuilder.append("]");
        stringBuilder.append(str);
        stringBuilder.append("...更多高清图片与视频戳我：");
        stringBuilder.append(str2);
        return stringBuilder.toString();
    }

    public static String getShareHandleContent(String str, int i, int i2, long j, String str2, String str3) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        str = new StringBuilder();
        str.append("?s=");
        str.append(j / 1000);
        stringBuilder.append(str.toString());
        str = new StringBuilder();
        str.append("&p=");
        str.append(Integer.toHexString(i));
        stringBuilder.append(str.toString());
        str = new StringBuilder();
        str.append("&c=");
        str.append(Integer.toHexString(i2));
        stringBuilder.append(str.toString());
        if (TextUtils.isEmpty(str2) == null) {
            str = new StringBuilder();
            str.append("&a=");
            str.append(str2);
            stringBuilder.append(str.toString());
        }
        if (TextUtils.isEmpty(str3) == null) {
            str = new StringBuilder();
            str.append("&t=");
            str.append(str3);
            stringBuilder.append(str.toString());
        }
        str = new StringBuilder();
        str.append("&time=");
        str.append(System.currentTimeMillis());
        stringBuilder.append(str.toString());
        return stringBuilder.toString();
    }

    public static String getResultShareContent(String str, String str2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(SessionManager.getDefault().getSessionBrand().getName());
        stringBuilder.append("力荐");
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(StringUtils.emptyString(str));
        stringBuilder2.append("。");
        stringBuilder.append(stringBuilder2.toString());
        stringBuilder.append("观看戳我：");
        stringBuilder.append(str2);
        return stringBuilder.toString();
    }
}
