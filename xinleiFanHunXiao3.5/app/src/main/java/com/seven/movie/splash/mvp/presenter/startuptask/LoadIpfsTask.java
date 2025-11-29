package com.seven.movie.splash.mvp.presenter.startuptask;

import android.os.Environment;
import com.common.use.util.StringUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonres.value.Values;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
import com.seven.movie.splash.mvp.presenter.base.HTask;
import com.seven.movie.splash.mvp.presenter.base.StartupTaskManager;
import com.video.ipfs.IPFSManager;
import com.zzz.ipfssdk.LogUtil;
import java.io.File;
import timber.log.Timber;

/* loaded from: classes4.dex */
public class LoadIpfsTask extends HTask {
    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    protected boolean isNetTask() {
        return false;
    }

    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    protected int runTaskType() {
        return 2;
    }

    public LoadIpfsTask(StartupTaskManager startupTaskManager) {
        super(StartupTaskManager.StartupTask.LOAD_IPFS_TASK, startupTaskManager);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public void init() {
        super.init();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public void runTask() {
        super.runTask();
        initIpfs();
        finishSuccessTask();
    }

    private void initIpfs() {
        ChannelInfop channelInfo = ChannelInfoMgr.getChannelInfo();
        if (channelInfo != null) {
            String ipfsDomain = channelInfo.getIpfsDomain();
            if (!StringUtils.isEmpty(ipfsDomain)) {
                if (!ipfsDomain.endsWith("/")) {
                    ipfsDomain = ipfsDomain + "/";
                }
                IPFSManager.getInstance().initSDK(AppManager.getAppManager().getApp(), channelInfo.getIpfsToken(), ipfsDomain, Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + Values.getInstance().getMovieCachePath() + File.separator + "ipfsCache", false);
                Timber.Tree tag = Timber.tag(LogUtil.TAG_IPFS_SDK);
                StringBuilder sb = new StringBuilder();
                sb.append("version:");
                sb.append(IPFSManager.getInstance().getIPFSVersion());
                tag.mo18i(sb.toString(), new Object[0]);
                IPFSManager.getInstance().setDefaultNetLine(1);
            }
        }
    }
}
