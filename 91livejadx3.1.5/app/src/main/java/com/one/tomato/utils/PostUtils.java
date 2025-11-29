package com.one.tomato.utils;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import com.one.tomato.base.BaseActivity;
import com.one.tomato.entity.ImageBean;
import com.one.tomato.entity.PostList;
import com.one.tomato.entity.RechargeAccount;
import com.one.tomato.entity.db.ShareParamsBean;
import com.one.tomato.entity.db.UserInfo;
import com.one.tomato.mvp.base.BaseApplication;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.base.view.MvpBaseActivity;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.thirdpart.domain.DomainServer;
import com.totfq.liverr.R;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: PostUtils.kt */
/* loaded from: classes3.dex */
public final class PostUtils {
    public static final PostUtils INSTANCE = new PostUtils();
    private static ArrayList<BackObserver> backObserver = new ArrayList<>();
    private static boolean is4GVideoPlay;
    private static PostList postListUpAD;

    /* compiled from: PostUtils.kt */
    /* loaded from: classes3.dex */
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
        boolean contains$default;
        List split$default;
        if (!TextUtils.isEmpty(str) && str != null) {
            contains$default = StringsKt__StringsKt.contains$default(str, ":", false, 2, null);
            if (contains$default) {
                split$default = StringsKt__StringsKt.split$default(str, new String[]{":"}, false, 0, 6, null);
                if (Integer.parseInt((String) split$default.get(split$default.size() - 1)) + (Integer.parseInt((String) split$default.get(split$default.size() - 2)) * 60) > 600) {
                    return true;
                }
            }
        }
        return false;
    }

    public final ArrayList<ImageBean> createImageBeanList(String str) {
        List list;
        boolean z;
        ArrayList<ImageBean> arrayList = new ArrayList<>();
        if (!TextUtils.isEmpty(str)) {
            if (str != null) {
                List<String> split = new Regex(";").split(str, 0);
                if (!split.isEmpty()) {
                    ListIterator<String> listIterator = split.listIterator(split.size());
                    while (listIterator.hasPrevious()) {
                        if (listIterator.previous().length() == 0) {
                            z = true;
                            continue;
                        } else {
                            z = false;
                            continue;
                        }
                        if (!z) {
                            list = CollectionsKt___CollectionsKt.take(split, listIterator.nextIndex() + 1);
                            break;
                        }
                    }
                }
                list = CollectionsKt__CollectionsKt.emptyList();
                Object[] array = list.toArray(new String[0]);
                if (array != null) {
                    for (String str2 : (String[]) array) {
                        ImageBean imageBean = new ImageBean();
                        imageBean.setImage(str2);
                        imageBean.setSecret(true);
                        arrayList.add(imageBean);
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                }
            } else {
                Intrinsics.throwNpe();
                throw null;
            }
        }
        return arrayList;
    }

    public final void requestBalance(final Context context, final Function1<? super String, Unit> function1, final Function0<Unit> function0) {
        ApiImplService.Companion.getApiImplService().requestRechargeAccount(DBUtil.getMemberId()).compose(RxUtils.schedulersTransformer()).doOnSubscribe(new Consumer<Disposable>() { // from class: com.one.tomato.utils.PostUtils$requestBalance$1
            public final void accept(Disposable disposable) {
                Context context2 = context;
                if (context2 instanceof BaseActivity) {
                    ((BaseActivity) context2).showWaitingDialog();
                }
                Context context3 = context;
                if (context3 instanceof MvpBaseActivity) {
                    ((MvpBaseActivity) context3).showWaitingDialog();
                }
            }
        }).subscribe(new ApiDisposableObserver<RechargeAccount>() { // from class: com.one.tomato.utils.PostUtils$requestBalance$2
            public void onResult(RechargeAccount rechargeAccount) {
                Function1 function12;
                Context context2 = context;
                if (context2 instanceof BaseActivity) {
                    ((BaseActivity) context2).hideWaitingDialog();
                }
                Context context3 = context;
                if (context3 instanceof MvpBaseActivity) {
                    ((MvpBaseActivity) context3).hideWaitingDialog();
                }
                if (rechargeAccount != null && (function12 = function1) != null) {
                    Unit unit = (Unit) function12.invoke(String.valueOf(rechargeAccount.balance));
                }
            }

            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
                Context context2 = context;
                if (context2 instanceof BaseActivity) {
                    ((BaseActivity) context2).hideWaitingDialog();
                }
                Context context3 = context;
                if (context3 instanceof MvpBaseActivity) {
                    ((MvpBaseActivity) context3).hideWaitingDialog();
                }
                Function0 function02 = function0;
                if (function02 != null) {
                    Unit unit = (Unit) function02.invoke();
                }
            }
        });
    }

    public final void showImageNeedPayDialog(Context mContext, String str, String str2, int i, Function0<Unit> confimCallBack, Function0<Unit> cancleCallBack) {
        Intrinsics.checkParameterIsNotNull(mContext, "mContext");
        Intrinsics.checkParameterIsNotNull(confimCallBack, "confimCallBack");
        Intrinsics.checkParameterIsNotNull(cancleCallBack, "cancleCallBack");
        requestBalance(mContext, new PostUtils$showImageNeedPayDialog$1(mContext, cancleCallBack, str2, str, confimCallBack), PostUtils$showImageNeedPayDialog$2.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0102  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void copyShare(String id, int i) {
        String str;
        BaseApplication application;
        String domainServer;
        String str2;
        boolean contains$default;
        boolean contains$default2;
        boolean contains$default3;
        String str3;
        Intrinsics.checkParameterIsNotNull(id, "id");
        ShareParamsBean shareParams = DBUtil.getShareParams();
        UserInfo userInfo = DBUtil.getUserInfo();
        if (i == 1) {
            Intrinsics.checkExpressionValueIsNotNull(shareParams, "shareParams");
            str3 = shareParams.getPostShare();
        } else if (i == 2) {
            Intrinsics.checkExpressionValueIsNotNull(shareParams, "shareParams");
            str3 = shareParams.getVideoShare();
        } else if (i != 3) {
            str = "";
            application = BaseApplication.getApplication();
            Intrinsics.checkExpressionValueIsNotNull(application, "BaseApplication.getApplication()");
            if (!Intrinsics.areEqual(application.getApkChannelId(), "018")) {
                DomainServer domainServer2 = DomainServer.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(domainServer2, "DomainServer.getInstance()");
                domainServer = domainServer2.getShareLiveUU();
            } else {
                DomainServer domainServer3 = DomainServer.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(domainServer3, "DomainServer.getInstance()");
                domainServer = domainServer3.getShareUrl();
            }
            if (str == null) {
                contains$default = StringsKt__StringsKt.contains$default(str, "${inviteCode}$", false, 2, null);
                if (contains$default) {
                    Intrinsics.checkExpressionValueIsNotNull(userInfo, "userInfo");
                    if (TextUtils.isEmpty(userInfo.getInviteCode())) {
                        userInfo.setInviteCode("--");
                    }
                    String inviteCode = userInfo.getInviteCode();
                    Intrinsics.checkExpressionValueIsNotNull(inviteCode, "userInfo.inviteCode");
                    str = StringsKt__StringsJVMKt.replace$default(str, "${inviteCode}$", inviteCode, false, 4, null);
                }
                String str4 = str;
                contains$default2 = StringsKt__StringsKt.contains$default(str4, "${shareDomainLive}$", false, 2, null);
                if (contains$default2) {
                    Intrinsics.checkExpressionValueIsNotNull(domainServer, "domainServer");
                    str2 = StringsKt__StringsJVMKt.replace$default(str4, "${shareDomainLive}$", domainServer, false, 4, null);
                } else {
                    str2 = str4;
                }
                contains$default3 = StringsKt__StringsKt.contains$default(str2, "${id}$", false, 2, null);
                if (contains$default3) {
                    str2 = StringsKt__StringsJVMKt.replace$default(str2, "${id}$", id, false, 4, null);
                }
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append(domainServer);
                sb.append("?inviteCode=");
                Intrinsics.checkExpressionValueIsNotNull(userInfo, "userInfo");
                sb.append(userInfo.getInviteCode());
                sb.append("&id=");
                sb.append(id);
                str2 = sb.toString();
            }
            if (3 != i) {
                AppUtil.copyShareText(str2, "");
                return;
            }
            AppUtil.copyShareText(str2, AppUtil.getString(R.string.my_spread_success));
            DataUploadUtil.uploadPostShare(id);
            return;
        } else {
            Intrinsics.checkExpressionValueIsNotNull(shareParams, "shareParams");
            str3 = shareParams.getShareAddress();
        }
        str = str3;
        application = BaseApplication.getApplication();
        Intrinsics.checkExpressionValueIsNotNull(application, "BaseApplication.getApplication()");
        if (!Intrinsics.areEqual(application.getApkChannelId(), "018")) {
        }
        if (str == null) {
        }
        if (3 != i) {
        }
    }
}
