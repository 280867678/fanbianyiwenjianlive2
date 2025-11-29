package com.one.tomato.utils;

import android.content.Context;
import android.support.p005v7.widget.RecyclerView;
import android.text.TextUtils;
import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import com.one.tomato.entity.ImageBean;
import com.one.tomato.entity.PostList;
import com.one.tomato.entity.p079db.ShareParamsBean;
import com.one.tomato.entity.p079db.UserInfo;
import com.one.tomato.mvp.base.BaseApplication;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.thirdpart.domain.DomainServer;
import com.totfq.liverr.R;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* compiled from: PostUtils.kt */
public final class PostUtils {
    public static final PostUtils INSTANCE = new PostUtils();
    private static ArrayList<BackObserver> backObserver = new ArrayList<>();
    private static boolean is4GVideoPlay;
    private static PostList postListUpAD;

    /* compiled from: PostUtils.kt */
    public interface BackObserver {
    }

    static {
        new RecyclerView.RecycledViewPool();
        new RecyclerView.RecycledViewPool();
    }

    private PostUtils() {
    }

    public final boolean is4GVideoPlay() {
        return is4GVideoPlay;
    }

    public final void set4GVideoPlay(boolean z) {
        is4GVideoPlay = z;
    }

    public final void updatePostBrowse(PostList postList) {
        if (!Intrinsics.areEqual(postListUpAD, postList)) {
            postListUpAD = postList;
            if (postList != null) {
                DataUploadUtil.uploadPostBrowse(postList.getId(), DBUtil.getMemberId());
            }
        }
    }

    public final void addBackObserver(BackObserver backObserver2) {
        if (backObserver2 != null) {
            backObserver.add(backObserver2);
        }
    }

    public final boolean deleteBackObserver(BackObserver backObserver2) {
        if (backObserver2 == null || !backObserver.contains(backObserver2)) {
            return false;
        }
        backObserver.remove(backObserver2);
        return true;
    }

    public final boolean isPost10Video(String str) {
        if (!TextUtils.isEmpty(str) && str != null && StringsKt.contains$default(str, ":", false, 2, null)) {
            List split$default = StringsKt.split$default(str, new String[]{":"}, false, 0, 6, null);
            if (Integer.parseInt((String) split$default.get(split$default.size() - 1)) + (Integer.parseInt((String) split$default.get(split$default.size() - 2)) * 60) > 600) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x006e  */
    public final ArrayList<ImageBean> createImageBeanList(String str) {
        List list;
        Object[] array;
        boolean z;
        ArrayList<ImageBean> arrayList = new ArrayList<>();
        if (!TextUtils.isEmpty(str)) {
            if (str != null) {
                List<String> split = new Regex(";").split(str, 0);
                if (!split.isEmpty()) {
                    ListIterator<String> listIterator = split.listIterator(split.size());
                    while (true) {
                        if (!listIterator.hasPrevious()) {
                            break;
                        }
                        if (listIterator.previous().length() == 0) {
                            z = true;
                            continue;
                        } else {
                            z = false;
                            continue;
                        }
                        if (!z) {
                            list = CollectionsKt.take(split, listIterator.nextIndex() + 1);
                            break;
                        }
                    }
                    array = list.toArray(new String[0]);
                    if (array == null) {
                        for (String str2 : (String[]) array) {
                            ImageBean imageBean = new ImageBean();
                            imageBean.setImage(str2);
                            imageBean.setSecret(true);
                            arrayList.add(imageBean);
                        }
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                }
                list = CollectionsKt.emptyList();
                array = list.toArray(new String[0]);
                if (array == null) {
                }
            } else {
                Intrinsics.throwNpe();
                throw null;
            }
        }
        return arrayList;
    }

    public final void requestBalance(Context context, Function1<? super String, Unit> function1, Functions<Unit> function0) {
        ApiImplService.Companion.getApiImplService().requestRechargeAccount(DBUtil.getMemberId()).compose(RxUtils.schedulersTransformer()).doOnSubscribe(new PostUtils$requestBalance$1(context)).subscribe(new PostUtils$requestBalance$2(context, function1, function0));
    }

    public final void showImageNeedPayDialog(Context context, String str, String str2, int i, Functions<Unit> function0, Functions<Unit> function02) {
        Intrinsics.checkParameterIsNotNull(context, "mContext");
        Intrinsics.checkParameterIsNotNull(function0, "confimCallBack");
        Intrinsics.checkParameterIsNotNull(function02, "cancleCallBack");
        requestBalance(context, new PostUtils$showImageNeedPayDialog$1(context, function02, str2, str, function0), PostUtils$showImageNeedPayDialog$2.INSTANCE);
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0055  */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0071  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00d7  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00fe  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0102  */
    public final void copyShare(String str, int i) {
        String str2;
        BaseApplication application;
        String str3;
        String str4;
        String str5;
        Intrinsics.checkParameterIsNotNull(str, DatabaseFieldConfigLoader.FIELD_NAME_ID);
        ShareParamsBean shareParams = DBUtil.getShareParams();
        UserInfo userInfo = DBUtil.getUserInfo();
        if (i == 1) {
            Intrinsics.checkExpressionValueIsNotNull(shareParams, "shareParams");
            str5 = shareParams.getPostShare();
        } else if (i == 2) {
            Intrinsics.checkExpressionValueIsNotNull(shareParams, "shareParams");
            str5 = shareParams.getVideoShare();
        } else if (i != 3) {
            str2 = "";
            application = BaseApplication.getApplication();
            Intrinsics.checkExpressionValueIsNotNull(application, "BaseApplication.getApplication()");
            if (!Intrinsics.areEqual(application.getApkChannelId(), "018")) {
                DomainServer instance = DomainServer.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(instance, "DomainServer.getInstance()");
                str3 = instance.getShareLiveUU();
            } else {
                DomainServer instance2 = DomainServer.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(instance2, "DomainServer.getInstance()");
                str3 = instance2.getShareUrl();
            }
            if (str2 == null) {
                if (StringsKt.contains$default(str2, "${inviteCode}$", false, 2, null)) {
                    Intrinsics.checkExpressionValueIsNotNull(userInfo, "userInfo");
                    if (TextUtils.isEmpty(userInfo.getInviteCode())) {
                        userInfo.setInviteCode("--");
                    }
                    String inviteCode = userInfo.getInviteCode();
                    Intrinsics.checkExpressionValueIsNotNull(inviteCode, "userInfo.inviteCode");
                    str2 = StringsKt.replace$default(str2, "${inviteCode}$", inviteCode, false, 4, null);
                }
                if (StringsKt.contains$default(str2, "${shareDomainLive}$", false, 2, null)) {
                    Intrinsics.checkExpressionValueIsNotNull(str3, "domainServer");
                    str4 = StringsKt.replace$default(str2, "${shareDomainLive}$", str3, false, 4, null);
                } else {
                    str4 = str2;
                }
                if (StringsKt.contains$default(str4, "${id}$", false, 2, null)) {
                    str4 = StringsKt.replace$default(str4, "${id}$", str, false, 4, null);
                }
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append(str3);
                sb.append("?inviteCode=");
                Intrinsics.checkExpressionValueIsNotNull(userInfo, "userInfo");
                sb.append(userInfo.getInviteCode());
                sb.append("&id=");
                sb.append(str);
                str4 = sb.toString();
            }
            if (3 != i) {
                AppUtil.copyShareText(str4, "");
                return;
            }
            AppUtil.copyShareText(str4, AppUtil.getString(R.string.my_spread_success));
            DataUploadUtil.uploadPostShare(str);
            return;
        } else {
            Intrinsics.checkExpressionValueIsNotNull(shareParams, "shareParams");
            str5 = shareParams.getShareAddress();
        }
        str2 = str5;
        application = BaseApplication.getApplication();
        Intrinsics.checkExpressionValueIsNotNull(application, "BaseApplication.getApplication()");
        if (!Intrinsics.areEqual(application.getApkChannelId(), "018")) {
        }
        if (str2 == null) {
        }
        if (3 != i) {
        }
    }
}
