package com.seven.movie.lvideo.mvp.presenter;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.alibaba.android.arouter.launcher.ARouter;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.EditorBaseFragment;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.lvideo.service.DownloadCallBack;
import com.seven.movie.commonservice.lvideo.service.UploadService;
import com.seven.movie.commonservice.lvideo.service.UploadTask;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.lvideo.C4717R;
import com.seven.movie.lvideo.mvp.contract.WorksListNewContract;
import com.seven.movie.lvideo.mvp.p093ui.fragment.MyLVideoWorksFragment;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@FragmentScope
/* loaded from: classes.dex */
public class WorksListNewPresenter extends HLWBasePresenter<WorksListNewContract.Model, WorksListNewContract.View> {
    public static final int COMMUNITY_POSITION = 2;
    public static final int LONG_VIDEO_POSITION = 0;
    public static final int REVIEW_POSITION = 1;
    public static final int SHELF_POSITION = 0;
    public static final int SHORT_VIDEO_POSITION = 1;
    private int from;
    JumpDialog mJumpDialog;
    private int oldProgress;
    private String[] titles;
    private int type;
    private List<Fragment> mFragments = new ArrayList();
    private boolean isOnlyShortVideo = false;
    UploadService mUploadService = (UploadService) ARouterUtils.convertServiceForUri(RouterHub.UploadComponent.UPLOAD_SERVICE);

    @Inject
    public WorksListNewPresenter(WorksListNewContract.Model model, WorksListNewContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Intent intent) {
        super.init(intent);
        initIntent(intent);
        initViewPager();
    }

    public void initIntent(Intent intent) {
        this.from = intent.getIntExtra(ApiConstant.FROM, 0);
        this.type = intent.getIntExtra("type", 0);
        if (!this.mUploadService.isUploadTask()) {
            ((WorksListNewContract.View) this.mRootView).setData(this.mUploadService.getUploadTask().get(0));
            initUploadData();
        }
    }

    public void initViewPager() {
        if (SessionManager.getDefault().getSessionBrand().isVideoUpFlag()) {
            this.titles = ((WorksListNewContract.View) this.mRootView).getHActivity().getResources().getStringArray(C4717R.array.works_title);
        } else {
            this.titles = ((WorksListNewContract.View) this.mRootView).getHActivity().getResources().getStringArray(C4717R.array.works_community_title);
        }
        int i = 0;
        while (true) {
            String[] strArr = this.titles;
            if (i < strArr.length) {
                String str = strArr[i];
                char c = 65535;
                int hashCode = str.hashCode();
                if (hashCode != 770042) {
                    if (hashCode != 30636088) {
                        if (hashCode == 37910858 && str.equals("长视频")) {
                            c = 0;
                        }
                    } else if (str.equals("短视频")) {
                        c = 1;
                    }
                } else if (str.equals("帖子")) {
                    c = 2;
                }
                if (c == 0) {
                    MyLVideoWorksFragment myLVideoWorksFragment = new MyLVideoWorksFragment();
                    Bundle bundle = new Bundle();
                    bundle.putInt("video_type", 1);
                    bundle.putInt("position", isShowUploadView() ? 1 : 0);
                    myLVideoWorksFragment.setArguments(bundle);
                    this.mFragments.add(myLVideoWorksFragment);
                    this.isOnlyShortVideo = false;
                } else if (c == 1) {
                    MyLVideoWorksFragment myLVideoWorksFragment2 = new MyLVideoWorksFragment();
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt("video_type", 2);
                    bundle2.putInt("position", isShowUploadView() ? 1 : 0);
                    myLVideoWorksFragment2.setArguments(bundle2);
                    this.mFragments.add(myLVideoWorksFragment2);
                    this.isOnlyShortVideo = true;
                } else if (c == 2) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putInt("position", isShowUploadView() ? 1 : 0);
                    EditorBaseFragment editorBaseFragment = (EditorBaseFragment) ARouter.getInstance().build(RouterHub.CommunityComponent.COMMUNITY_EDIT_POSTS).navigation();
                    editorBaseFragment.setArguments(bundle3);
                    this.mFragments.add(editorBaseFragment);
                }
                i++;
            } else {
                ((WorksListNewContract.View) this.mRootView).setViewPager(this.mFragments, strArr);
                return;
            }
        }
    }

    public boolean getFromUpload() {
        return this.from == 100;
    }

    public boolean isOnlyShortVideo() {
        return this.titles.length == 1;
    }

    public boolean isShortVideo() {
        return this.type == 2;
    }

    public int getCurrentPosition() {
        int i = this.type;
        if (i == 2) {
            return 1;
        }
        return i == 3 ? 2 : 0;
    }

    @Subscriber(tag = EventBusHub.UPLOAD_EDIT)
    public void refreshEdit(boolean z) {
        ((WorksListNewContract.View) this.mRootView).setStatus(false, false);
    }

    public void initUploadData() {
        this.mUploadService.setListener(new DownloadCallBack() { // from class: com.seven.movie.lvideo.mvp.presenter.WorksListNewPresenter.1
            @Override // com.seven.movie.commonservice.lvideo.service.DownloadCallBack
            public void workOrdersuccess(UploadTask uploadTask) {
            }

            @Override // com.seven.movie.commonservice.lvideo.service.DownloadCallBack
            public void success(String str) {
                WorksListNewPresenter worksListNewPresenter = WorksListNewPresenter.this;
                worksListNewPresenter.mJumpDialog = new JumpDialog(((WorksListNewContract.View) ((BasePresenter) worksListNewPresenter).mRootView).getHActivity(), true, false);
                WorksListNewPresenter.this.mJumpDialog.setContent("上传成功！请稍后刷新列表");
                WorksListNewPresenter.this.mJumpDialog.setStatus(1);
                WorksListNewPresenter.this.mJumpDialog.setOneBtnText("确定");
                WorksListNewPresenter.this.mJumpDialog.setGravLeft(true);
                WorksListNewPresenter.this.mJumpDialog.show();
                ((WorksListNewContract.View) ((BasePresenter) WorksListNewPresenter.this).mRootView).setSuccess();
            }

            @Override // com.seven.movie.commonservice.lvideo.service.DownloadCallBack
            public void onProgress(int i) {
                ((WorksListNewContract.View) ((BasePresenter) WorksListNewPresenter.this).mRootView).setBarProgress(i);
            }

            @Override // com.seven.movie.commonservice.lvideo.service.DownloadCallBack
            public void onFail(String str) {
                ((WorksListNewContract.View) ((BasePresenter) WorksListNewPresenter.this).mRootView).setData(WorksListNewPresenter.this.mUploadService.getUploadTask().get(0));
                ((WorksListNewContract.View) ((BasePresenter) WorksListNewPresenter.this).mRootView).showMessage(str);
            }
        });
    }

    public void cancelUpload() {
        this.mUploadService.cancelUploadTask();
        this.mUploadService.deleteAllTask();
        ((WorksListNewContract.View) this.mRootView).showUploadView(false);
    }

    public void retryUpload() {
        UploadTask uploadTask = this.mUploadService.getUploadTask().get(0);
        uploadTask.setStatus(2);
        this.mUploadService.setUploadTask(uploadTask);
        if (!this.mUploadService.isUploadTask()) {
            this.mUploadService.resetUpload(uploadTask);
        }
    }

    public boolean isShowUploadView() {
        return !this.mUploadService.isUploadTask();
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void onDestroy() {
        super.onDestroy();
        UploadService uploadService = this.mUploadService;
        if (uploadService != null) {
            uploadService.removeCallBack();
        }
    }

    public List<Fragment> getFragments() {
        return this.mFragments;
    }
}
