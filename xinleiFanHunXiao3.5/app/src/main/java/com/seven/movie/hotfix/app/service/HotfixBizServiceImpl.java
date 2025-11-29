package com.seven.movie.hotfix.app.service;

import android.util.Log;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.hotfix.service.HotfixBizService;
import com.seven.movie.commonservice.p069ad.service.NoticePopManager;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
import com.seven.movie.commonservice.systemsetting.bean.HotfixPatch;
import com.seven.movie.hotfix.fix.FixCtl;
import com.seven.movie.hotfix.fix.FixDexUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(name = "热修复服务", path = RouterHub.HotfixComponent.BIZ_SERVICE)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\u000b\u001a\u00020\f2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eH\u0016J\b\u0010\u0010\u001a\u00020\fH\u0016¨\u0006\u0011"}, m104d2 = {"Lcom/seven/movie/hotfix/app/service/HotfixBizServiceImpl;", "Lcom/seven/movie/commonservice/common/HBizService;", "Lcom/seven/movie/commonservice/hotfix/service/HotfixBizService;", "()V", "checkUpdatePatch", "", "hasNewPatch", "", "patchName", "", "hasUpdatePatch", "loadHotfix", "", "bizCallback", "Lcom/seven/movie/commonservice/common/BizCallback;", "", "rollbackPatch", "module_hotfix_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class HotfixBizServiceImpl extends HBizService implements HotfixBizService {
    @Override // com.seven.movie.commonservice.hotfix.service.HotfixBizService
    public void loadHotfix() {
        if (hasUpdatePatch()) {
            loadHotfix(new BizCallback<Object>() { // from class: com.seven.movie.hotfix.app.service.HotfixBizServiceImpl$loadHotfix$1
                @Override // com.seven.movie.commonservice.common.BizCallback
                public /* synthetic */ void onError(int i) {
                    BizCallback.CC.$default$onError(this, i);
                }

                @Override // com.seven.movie.commonservice.common.BizCallback
                public /* synthetic */ void onError(String str) {
                    BizCallback.CC.$default$onError(this, str);
                }

                @Override // com.seven.movie.commonservice.common.BizCallback
                public /* synthetic */ void onProgress() {
                    BizCallback.CC.$default$onProgress(this);
                }

                @Override // com.seven.movie.commonservice.common.BizCallback
                public /* synthetic */ void onSuccess(T t) {
                    BizCallback.CC.$default$onSuccess(this, t);
                }

                @Override // com.seven.movie.commonservice.common.BizCallback
                public void onSuccess() {
                    BizCallback.CC.$default$onSuccess(this);
                    NoticePopManager instance = NoticePopManager.getInstance();
                    Intrinsics.checkNotNullExpressionValue(instance, "NoticePopManager.getInstance()");
                    if (instance.getSessionNoticeStack().empty()) {
                        NoticePopManager.getInstance().pushHeader(NoticePopManager.NOTICE_POP_HOTFIX);
                        NoticePopManager instance2 = NoticePopManager.getInstance();
                        AppManager appManager = AppManager.getAppManager();
                        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
                        instance2.nextPop(appManager.getTopActivity());
                        return;
                    }
                    NoticePopManager.getInstance().pushHeader(NoticePopManager.NOTICE_POP_HOTFIX);
                }

                @Override // com.seven.movie.commonservice.common.BizCallback
                public void onError() {
                    BizCallback.CC.$default$onError(this);
                }
            });
        } else {
            new FixCtl().useLocalDex();
        }
    }

    @Override // com.seven.movie.commonservice.hotfix.service.HotfixBizService
    public void loadHotfix(@Nullable final BizCallback<Object> bizCallback) {
        String str;
        String str2;
        String str3;
        ChannelInfop channelInfo = ChannelInfoMgr.getChannelInfo();
        HotfixPatch androidPatch = channelInfo != null ? channelInfo.getAndroidPatch() : null;
        if (androidPatch == null || (str = androidPatch.fixFileName()) == null) {
            str = "";
        }
        if (androidPatch == null || (str2 = androidPatch.getPatchMd5()) == null) {
            str2 = "";
        }
        SessionManager sessionManager = SessionManager.getDefault();
        if (androidPatch == null || (str3 = androidPatch.getPatchContentUrl()) == null) {
            str3 = "";
        }
        String fixDownloadUrl = sessionManager.getFileHost(str3);
        FixCtl fixCtl = new FixCtl();
        Intrinsics.checkNotNullExpressionValue(fixDownloadUrl, "fixDownloadUrl");
        fixCtl.downloadFixFile(str, str2, fixDownloadUrl, new BizCallback<String>() { // from class: com.seven.movie.hotfix.app.service.HotfixBizServiceImpl$loadHotfix$2
            @Override // com.seven.movie.commonservice.common.BizCallback
            public /* synthetic */ void onError(int i) {
                BizCallback.CC.$default$onError(this, i);
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public /* synthetic */ void onError(String str4) {
                BizCallback.CC.$default$onError(this, str4);
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public /* synthetic */ void onProgress() {
                BizCallback.CC.$default$onProgress(this);
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public /* synthetic */ void onSuccess(T t) {
                BizCallback.CC.$default$onSuccess(this, t);
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public void onSuccess() {
                BizCallback.CC.$default$onSuccess(this);
                Log.i("FixCtl", "onSuccess");
                BizCallback bizCallback2 = BizCallback.this;
                if (bizCallback2 != null) {
                    bizCallback2.onSuccess();
                }
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public void onError() {
                BizCallback.CC.$default$onError(this);
                Log.i("FixCtl", "onError");
                BizCallback bizCallback2 = BizCallback.this;
                if (bizCallback2 != null) {
                    bizCallback2.onError();
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.hotfix.service.HotfixBizService
    public boolean hasUpdatePatch() {
        String str;
        ChannelInfop channelInfo = ChannelInfoMgr.getChannelInfo();
        Intrinsics.checkNotNullExpressionValue(channelInfo, "ChannelInfoMgr.getChannelInfo()");
        HotfixPatch androidPatch = channelInfo.getAndroidPatch();
        if (androidPatch == null) {
            return false;
        }
        if (androidPatch == null || androidPatch.isPatchUsable()) {
            if (androidPatch == null || (str = androidPatch.fixFileName()) == null) {
                str = "";
            }
            return !hasNewPatch(str);
        }
        rollbackPatch();
        return false;
    }

    @Override // com.seven.movie.commonservice.hotfix.service.HotfixBizService
    public int checkUpdatePatch() {
        String str;
        Integer patchNumber;
        ChannelInfop channelInfo = ChannelInfoMgr.getChannelInfo();
        Intrinsics.checkNotNullExpressionValue(channelInfo, "ChannelInfoMgr.getChannelInfo()");
        HotfixPatch androidPatch = channelInfo.getAndroidPatch();
        if (androidPatch == null) {
            return 0;
        }
        if (androidPatch == null || (str = androidPatch.fixFileName()) == null) {
            str = "";
        }
        if (!hasNewPatch(str) || androidPatch == null || (patchNumber = androidPatch.getPatchNumber()) == null) {
            return 0;
        }
        return patchNumber.intValue();
    }

    @Override // com.seven.movie.commonservice.hotfix.service.HotfixBizService
    public boolean hasNewPatch(@NotNull String patchName) {
        Intrinsics.checkNotNullParameter(patchName, "patchName");
        if (patchName.length() == 0) {
            return false;
        }
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        List<String> searchPatchFile = FixDexUtils.searchPatchFile(appManager.getApp());
        if (searchPatchFile == null || searchPatchFile.isEmpty()) {
            return false;
        }
        for (String str : searchPatchFile) {
            if (Intrinsics.areEqual(str, patchName)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.seven.movie.commonservice.hotfix.service.HotfixBizService
    public void rollbackPatch() {
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        FixDexUtils.cleanDexCache(appManager.getApp());
    }
}
