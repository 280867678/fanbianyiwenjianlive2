package com.seven.movie.hotfix.app.service;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonservice.cache.entity.ISessionSysConfig;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.hotfix.service.HotfixBizService;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
import com.seven.movie.commonservice.systemsetting.bean.HotfixPatch;
import com.seven.movie.hotfix.fix.FixCtl;
import com.seven.movie.hotfix.fix.FixDexUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\u000b\u001a\u00020\f2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eH\u0016J\b\u0010\u0010\u001a\u00020\fH\u0016¨\u0006\u0011"}, d2 = {"Lcom/seven/movie/hotfix/app/service/HotfixBizServiceImpl;", "Lcom/seven/movie/commonservice/common/HBizService;", "Lcom/seven/movie/commonservice/hotfix/service/HotfixBizService;", "()V", "checkUpdatePatch", "", "hasNewPatch", "", "patchName", "", "hasUpdatePatch", "loadHotfix", "", "bizCallback", "Lcom/seven/movie/commonservice/common/BizCallback;", "", "rollbackPatch", "module_hotfix_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Route(name = "热修复服务", path = "/hotfix/service/HotfixBizServiceImpl")
public final class HotfixBizServiceImpl extends HBizService implements HotfixBizService {
    public void loadHotfix() {
        if (hasUpdatePatch()) {
            loadHotfix(new HotfixBizServiceImpl$loadHotfix$1());
        } else {
            new FixCtl().useLocalDex();
        }
    }

    public void loadHotfix(@Nullable BizCallback<Object> bizCallback) {
        String fixFileName;
        String patchMd5;
        ISessionSysConfig iSessionSysConfig;
        String patchContentUrl;
        FixCtl fixCtl;
        ChannelInfop channelInfo = ChannelInfoMgr.getChannelInfo();
        HotfixPatch androidPatch = channelInfo != null ? channelInfo.getAndroidPatch() : null;
        String str = "";
        if (androidPatch != null) {
            fixFileName = androidPatch.fixFileName();
            if (fixFileName != null) {
                if (androidPatch != null) {
                    patchMd5 = androidPatch.getPatchMd5();
                    if (patchMd5 != null) {
                        iSessionSysConfig = SessionManager.getDefault();
                        if (androidPatch != null) {
                            patchContentUrl = androidPatch.getPatchContentUrl();
                            if (patchContentUrl != null) {
                                patchContentUrl = iSessionSysConfig.getFileHost(patchContentUrl);
                                fixCtl = new FixCtl();
                                Intrinsics.checkNotNullExpressionValue(patchContentUrl, "fixDownloadUrl");
                                fixCtl.downloadFixFile(fixFileName, patchMd5, patchContentUrl, new HotfixBizServiceImpl$loadHotfix$2(bizCallback));
                            }
                        }
                        patchContentUrl = str;
                        patchContentUrl = iSessionSysConfig.getFileHost(patchContentUrl);
                        fixCtl = new FixCtl();
                        Intrinsics.checkNotNullExpressionValue(patchContentUrl, "fixDownloadUrl");
                        fixCtl.downloadFixFile(fixFileName, patchMd5, patchContentUrl, new HotfixBizServiceImpl$loadHotfix$2(bizCallback));
                    }
                }
                patchMd5 = str;
                iSessionSysConfig = SessionManager.getDefault();
                if (androidPatch != null) {
                    patchContentUrl = androidPatch.getPatchContentUrl();
                    if (patchContentUrl != null) {
                        patchContentUrl = iSessionSysConfig.getFileHost(patchContentUrl);
                        fixCtl = new FixCtl();
                        Intrinsics.checkNotNullExpressionValue(patchContentUrl, "fixDownloadUrl");
                        fixCtl.downloadFixFile(fixFileName, patchMd5, patchContentUrl, new HotfixBizServiceImpl$loadHotfix$2(bizCallback));
                    }
                }
                patchContentUrl = str;
                patchContentUrl = iSessionSysConfig.getFileHost(patchContentUrl);
                fixCtl = new FixCtl();
                Intrinsics.checkNotNullExpressionValue(patchContentUrl, "fixDownloadUrl");
                fixCtl.downloadFixFile(fixFileName, patchMd5, patchContentUrl, new HotfixBizServiceImpl$loadHotfix$2(bizCallback));
            }
        }
        fixFileName = str;
        if (androidPatch != null) {
            patchMd5 = androidPatch.getPatchMd5();
            if (patchMd5 != null) {
                iSessionSysConfig = SessionManager.getDefault();
                if (androidPatch != null) {
                    patchContentUrl = androidPatch.getPatchContentUrl();
                    if (patchContentUrl != null) {
                        patchContentUrl = iSessionSysConfig.getFileHost(patchContentUrl);
                        fixCtl = new FixCtl();
                        Intrinsics.checkNotNullExpressionValue(patchContentUrl, "fixDownloadUrl");
                        fixCtl.downloadFixFile(fixFileName, patchMd5, patchContentUrl, new HotfixBizServiceImpl$loadHotfix$2(bizCallback));
                    }
                }
                patchContentUrl = str;
                patchContentUrl = iSessionSysConfig.getFileHost(patchContentUrl);
                fixCtl = new FixCtl();
                Intrinsics.checkNotNullExpressionValue(patchContentUrl, "fixDownloadUrl");
                fixCtl.downloadFixFile(fixFileName, patchMd5, patchContentUrl, new HotfixBizServiceImpl$loadHotfix$2(bizCallback));
            }
        }
        patchMd5 = str;
        iSessionSysConfig = SessionManager.getDefault();
        if (androidPatch != null) {
            patchContentUrl = androidPatch.getPatchContentUrl();
            if (patchContentUrl != null) {
                patchContentUrl = iSessionSysConfig.getFileHost(patchContentUrl);
                fixCtl = new FixCtl();
                Intrinsics.checkNotNullExpressionValue(patchContentUrl, "fixDownloadUrl");
                fixCtl.downloadFixFile(fixFileName, patchMd5, patchContentUrl, new HotfixBizServiceImpl$loadHotfix$2(bizCallback));
            }
        }
        patchContentUrl = str;
        patchContentUrl = iSessionSysConfig.getFileHost(patchContentUrl);
        fixCtl = new FixCtl();
        Intrinsics.checkNotNullExpressionValue(patchContentUrl, "fixDownloadUrl");
        fixCtl.downloadFixFile(fixFileName, patchMd5, patchContentUrl, new HotfixBizServiceImpl$loadHotfix$2(bizCallback));
    }

    public boolean hasUpdatePatch() {
        ChannelInfop channelInfo = ChannelInfoMgr.getChannelInfo();
        Intrinsics.checkNotNullExpressionValue(channelInfo, "ChannelInfoMgr.getChannelInfo()");
        HotfixPatch androidPatch = channelInfo.getAndroidPatch();
        if (androidPatch == null) {
            return false;
        }
        if (androidPatch == null || androidPatch.isPatchUsable()) {
            String fixFileName;
            if (androidPatch != null) {
                fixFileName = androidPatch.fixFileName();
                if (fixFileName != null) {
                    if (hasNewPatch(fixFileName)) {
                        return true;
                    }
                    return false;
                }
            }
            fixFileName = "";
            if (hasNewPatch(fixFileName)) {
                return true;
            }
            return false;
        }
        rollbackPatch();
        return false;
    }

    public int checkUpdatePatch() {
        ChannelInfop channelInfo = ChannelInfoMgr.getChannelInfo();
        Intrinsics.checkNotNullExpressionValue(channelInfo, "ChannelInfoMgr.getChannelInfo()");
        HotfixPatch androidPatch = channelInfo.getAndroidPatch();
        if (androidPatch == null) {
            return 0;
        }
        String fixFileName;
        if (androidPatch != null) {
            fixFileName = androidPatch.fixFileName();
            if (fixFileName != null) {
                if (!hasNewPatch(fixFileName) && androidPatch != null) {
                    Integer patchNumber = androidPatch.getPatchNumber();
                    if (patchNumber != null) {
                        return patchNumber.intValue();
                    }
                    return 0;
                }
            }
        }
        fixFileName = "";
        return !hasNewPatch(fixFileName) ? 0 : 0;
    }

    public boolean hasNewPatch(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "patchName");
        if ((str.length() == 0 ? 1 : null) != null) {
            return false;
        }
        Object obj;
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        Object<String> searchPatchFile = FixDexUtils.searchPatchFile(appManager.getApp());
        if (searchPatchFile != null) {
            if (!searchPatchFile.isEmpty()) {
                obj = null;
                if (obj != null) {
                    return false;
                }
                for (String areEqual : searchPatchFile) {
                    if (Intrinsics.areEqual(areEqual, str)) {
                        return true;
                    }
                }
                return false;
            }
        }
        obj = 1;
        if (obj != null) {
            return false;
        }
        while (r0.hasNext()) {
            if (Intrinsics.areEqual(areEqual, str)) {
                return true;
            }
        }
        return false;
    }

    public void rollbackPatch() {
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        FixDexUtils.cleanDexCache(appManager.getApp());
    }
}
