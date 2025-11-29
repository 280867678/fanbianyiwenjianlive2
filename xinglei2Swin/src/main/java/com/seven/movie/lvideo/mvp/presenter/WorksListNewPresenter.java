package com.seven.movie.lvideo.mvp.presenter;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.alibaba.android.arouter.launcher.ARouter;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.base.EditorBaseFragment;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonsdk.core.RouterHub.CommunityComponent;
import com.seven.movie.commonsdk.core.RouterHub.UploadComponent;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.lvideo.service.UploadService;
import com.seven.movie.commonservice.lvideo.service.UploadTask;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.mvp.contract.WorksListNewContract$Model;
import com.seven.movie.lvideo.mvp.contract.WorksListNewContract$View;
import com.seven.movie.lvideo.mvp.ui.fragment.MyLVideoWorksFragment;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@FragmentScope
public class WorksListNewPresenter extends HLWBasePresenter<WorksListNewContract$Model, WorksListNewContract$View> {
    public static final int COMMUNITY_POSITION = 2;
    public static final int LONG_VIDEO_POSITION = 0;
    public static final int REVIEW_POSITION = 1;
    public static final int SHELF_POSITION = 0;
    public static final int SHORT_VIDEO_POSITION = 1;
    private int from;
    private boolean isOnlyShortVideo = null;
    private List<Fragment> mFragments = new ArrayList();
    JumpDialog mJumpDialog;
    UploadService mUploadService = ((UploadService) ARouterUtils.convertServiceForUri(UploadComponent.UPLOAD_SERVICE));
    private int oldProgress;
    private String[] titles;
    private int type;

    @Inject
    public WorksListNewPresenter(WorksListNewContract$Model worksListNewContract$Model, WorksListNewContract$View worksListNewContract$View) {
        super(worksListNewContract$Model, worksListNewContract$View);
    }

    public void init(Intent intent) {
        super.init(intent);
        initIntent(intent);
        initViewPager();
    }

    public void initIntent(Intent intent) {
        this.from = intent.getIntExtra(ApiConstant.FROM, 0);
        this.type = intent.getIntExtra("type", 0);
        if (this.mUploadService.isUploadTask() == null) {
            ((WorksListNewContract$View) this.mRootView).setData((UploadTask) this.mUploadService.getUploadTask().get(0));
            initUploadData();
        }
    }

    public void initViewPager() {
        if (SessionManager.getDefault().getSessionBrand().isVideoUpFlag()) {
            this.titles = ((WorksListNewContract$View) this.mRootView).getHActivity().getResources().getStringArray(R.array.works_title);
        } else {
            this.titles = ((WorksListNewContract$View) this.mRootView).getHActivity().getResources().getStringArray(R.array.works_community_title);
        }
        int i = 0;
        while (true) {
            String[] strArr = this.titles;
            if (i < strArr.length) {
                String str = strArr[i];
                Object obj = -1;
                int hashCode = str.hashCode();
                if (hashCode != 770042) {
                    if (hashCode != 30636088) {
                        if (hashCode == 37910858) {
                            if (str.equals("长视频")) {
                                obj = null;
                            }
                        }
                    } else if (str.equals("短视频")) {
                        obj = 1;
                    }
                } else if (str.equals("帖子")) {
                    obj = 2;
                }
                str = "video_type";
                String str2 = "position";
                Fragment myLVideoWorksFragment;
                Bundle bundle;
                if (obj == null) {
                    myLVideoWorksFragment = new MyLVideoWorksFragment();
                    bundle = new Bundle();
                    bundle.putInt(str, 1);
                    bundle.putInt(str2, isShowUploadView());
                    myLVideoWorksFragment.setArguments(bundle);
                    this.mFragments.add(myLVideoWorksFragment);
                    this.isOnlyShortVideo = false;
                } else if (obj == 1) {
                    myLVideoWorksFragment = new MyLVideoWorksFragment();
                    bundle = new Bundle();
                    bundle.putInt(str, 2);
                    bundle.putInt(str2, isShowUploadView());
                    myLVideoWorksFragment.setArguments(bundle);
                    this.mFragments.add(myLVideoWorksFragment);
                    this.isOnlyShortVideo = true;
                } else if (obj == 2) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt(str2, isShowUploadView());
                    EditorBaseFragment editorBaseFragment = (EditorBaseFragment) ARouter.getInstance().build(CommunityComponent.COMMUNITY_EDIT_POSTS).navigation();
                    editorBaseFragment.setArguments(bundle2);
                    this.mFragments.add(editorBaseFragment);
                }
                i++;
            } else {
                ((WorksListNewContract$View) this.mRootView).setViewPager(this.mFragments, strArr);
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

    @Subscriber(tag = "upload_edit")
    public void refreshEdit(boolean z) {
        ((WorksListNewContract$View) this.mRootView).setStatus(false, false);
    }

    public void initUploadData() {
        this.mUploadService.setListener(new WorksListNewPresenter$1(this));
    }

    public void cancelUpload() {
        this.mUploadService.cancelUploadTask();
        this.mUploadService.deleteAllTask();
        ((WorksListNewContract$View) this.mRootView).showUploadView(false);
    }

    public void retryUpload() {
        UploadTask uploadTask = (UploadTask) this.mUploadService.getUploadTask().get(0);
        uploadTask.setStatus(2);
        this.mUploadService.setUploadTask(uploadTask);
        if (!this.mUploadService.isUploadTask()) {
            this.mUploadService.resetUpload(uploadTask);
        }
    }

    public boolean isShowUploadView() {
        return this.mUploadService.isUploadTask() ^ 1;
    }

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
