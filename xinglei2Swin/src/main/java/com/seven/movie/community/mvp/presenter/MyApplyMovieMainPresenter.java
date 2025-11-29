package com.seven.movie.community.mvp.presenter;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.integration.AppManager;
import com.jess.arms.mvp.IView;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.lvideo.service.UploadService;
import com.seven.movie.commonservice.lvideo.service.UploadTask;
import com.seven.movie.community.R;
import com.seven.movie.community.mvp.contract.MyApplyMovieMainContract$Model;
import com.seven.movie.community.mvp.contract.MyApplyMovieMainContract$View;
import com.seven.movie.community.mvp.ui.fragment.CommunityApplyMovieEditFragment;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.Subscriber;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0006\u0010\u001c\u001a\u00020\u001dJ\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0019J\u0012\u0010\u001f\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u0006\u0010\"\u001a\u00020\u001dJ\b\u0010#\u001a\u00020\u001dH\u0002J\u0006\u0010$\u001a\u00020\u001dJ\u0006\u0010%\u001a\u00020&J\b\u0010'\u001a\u00020\u001dH\u0016J\u0010\u0010(\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020&H\u0007J\u0006\u0010*\u001a\u00020\u001dJ\u0006\u0010+\u001a\u00020\u001dR\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0012\u001a\u00020\u00138FX\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/seven/movie/community/mvp/presenter/MyApplyMovieMainPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/community/mvp/contract/MyApplyMovieMainContract$Model;", "Lcom/seven/movie/community/mvp/contract/MyApplyMovieMainContract$View;", "model", "rootView", "(Lcom/seven/movie/community/mvp/contract/MyApplyMovieMainContract$Model;Lcom/seven/movie/community/mvp/contract/MyApplyMovieMainContract$View;)V", "from", "", "mFragments", "Ljava/util/ArrayList;", "Landroidx/fragment/app/Fragment;", "mJumpDialog", "Lcom/seven/movie/commonres/widget/dialog/JumpDialog;", "getMJumpDialog", "()Lcom/seven/movie/commonres/widget/dialog/JumpDialog;", "setMJumpDialog", "(Lcom/seven/movie/commonres/widget/dialog/JumpDialog;)V", "mUploadService", "Lcom/seven/movie/commonservice/lvideo/service/UploadService;", "getMUploadService", "()Lcom/seven/movie/commonservice/lvideo/service/UploadService;", "mUploadService$delegate", "Lkotlin/Lazy;", "titles", "", "", "type", "cancelUpload", "", "getFragments", "init", "dataIntent", "Landroid/content/Intent;", "initIntent", "initUploadData", "initViewPager", "isShowUploadView", "", "onDestroy", "refreshEdit", "isEdit", "retryUpload", "showVipDialog", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
@FragmentScope
public final class MyApplyMovieMainPresenter extends HLWBasePresenter<MyApplyMovieMainContract$Model, MyApplyMovieMainContract$View> {
    private int from;
    private final ArrayList<Fragment> mFragments = new ArrayList();
    @Nullable
    private JumpDialog mJumpDialog;
    @NotNull
    private final Lazy mUploadService$delegate = LazyKt.lazy(MyApplyMovieMainPresenter$mUploadService$2.INSTANCE);
    private List<String> titles = CollectionsKt.listOf(new String[]{"我的求片", "我的推片", "我也想看"});
    private int type;

    @NotNull
    public final UploadService getMUploadService() {
        return (UploadService) this.mUploadService$delegate.getValue();
    }

    @Inject
    public MyApplyMovieMainPresenter(@NotNull MyApplyMovieMainContract$Model myApplyMovieMainContract$Model, @NotNull MyApplyMovieMainContract$View myApplyMovieMainContract$View) {
        Intrinsics.checkNotNullParameter(myApplyMovieMainContract$Model, "model");
        Intrinsics.checkNotNullParameter(myApplyMovieMainContract$View, "rootView");
        super(myApplyMovieMainContract$Model, myApplyMovieMainContract$View);
    }

    @Nullable
    public final JumpDialog getMJumpDialog() {
        return this.mJumpDialog;
    }

    public final void setMJumpDialog(@Nullable JumpDialog jumpDialog) {
        this.mJumpDialog = jumpDialog;
    }

    public void init(@Nullable Intent intent) {
        super.init(intent);
        Intrinsics.checkNotNull(intent);
        this.from = intent.getIntExtra(ApiConstant.FROM, 0);
        this.type = intent.getIntExtra("type", 0);
        initIntent();
        initViewPager();
    }

    public final void initIntent() {
        if (!getMUploadService().isUploadTask()) {
            ((MyApplyMovieMainContract$View) this.mRootView).setData((UploadTask) getMUploadService().getUploadTask().get(0));
            initUploadData();
        }
    }

    public final void initViewPager() {
        int size = this.titles.size();
        for (int i = 0; i < size; i++) {
            String str = (String) this.titles.get(i);
            int hashCode = str.hashCode();
            String str2 = "type";
            Fragment communityApplyMovieEditFragment;
            Bundle bundle;
            if (hashCode != 767983462) {
                if (hashCode != 777879922) {
                    if (hashCode == 777948184) {
                        if (str.equals("我的求片")) {
                            communityApplyMovieEditFragment = new CommunityApplyMovieEditFragment();
                            bundle = new Bundle();
                            bundle.putInt(str2, 0);
                            communityApplyMovieEditFragment.setArguments(bundle);
                            this.mFragments.add(communityApplyMovieEditFragment);
                        }
                    }
                } else if (str.equals("我的推片")) {
                    communityApplyMovieEditFragment = new CommunityApplyMovieEditFragment();
                    bundle = new Bundle();
                    bundle.putInt(str2, 1);
                    communityApplyMovieEditFragment.setArguments(bundle);
                    this.mFragments.add(communityApplyMovieEditFragment);
                }
            } else if (str.equals("我也想看")) {
                communityApplyMovieEditFragment = new CommunityApplyMovieEditFragment();
                bundle = new Bundle();
                bundle.putInt(str2, 2);
                communityApplyMovieEditFragment.setArguments(bundle);
                this.mFragments.add(communityApplyMovieEditFragment);
            }
        }
        ((MyApplyMovieMainContract$View) this.mRootView).setViewPager(this.mFragments, this.titles);
    }

    @Subscriber(tag = "upload_edit")
    public final void refreshEdit(boolean z) {
        ((MyApplyMovieMainContract$View) this.mRootView).setStatus(false);
    }

    private final void initUploadData() {
        getMUploadService().setListener(new MyApplyMovieMainPresenter$initUploadData$1(this));
    }

    public final void cancelUpload() {
        getMUploadService().cancelUploadTask();
        getMUploadService().deleteAllTask();
        ((MyApplyMovieMainContract$View) this.mRootView).showUploadView(false);
    }

    public final void retryUpload() {
        Object obj = getMUploadService().getUploadTask().get(0);
        Intrinsics.checkNotNullExpressionValue(obj, "mUploadService.getUploadTask().get(0)");
        UploadTask uploadTask = (UploadTask) obj;
        uploadTask.setStatus(2);
        getMUploadService().setUploadTask(uploadTask);
        if (!getMUploadService().isUploadTask()) {
            getMUploadService().resetUpload(uploadTask);
        }
    }

    public final boolean isShowUploadView() {
        return getMUploadService().isUploadTask() ^ 1;
    }

    public void onDestroy() {
        super.onDestroy();
        if (getMUploadService() != null) {
            getMUploadService().removeCallBack();
        }
    }

    @NotNull
    public final List<Fragment> getFragments() {
        return this.mFragments;
    }

    public final void showVipDialog() {
        ObjectRef objectRef = new ObjectRef();
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        Context topActivity = appManager.getTopActivity();
        objectRef.element = topActivity != null ? new JumpDialog(topActivity) : null;
        JumpDialog jumpDialog = (JumpDialog) objectRef.element;
        if (jumpDialog != null) {
            jumpDialog.setTtitle("余额不足");
        }
        jumpDialog = (JumpDialog) objectRef.element;
        if (jumpDialog != null) {
            jumpDialog.setContent("余额不足，请先充值");
        }
        jumpDialog = (JumpDialog) objectRef.element;
        if (jumpDialog != null) {
            jumpDialog.setRightText("去充值");
        }
        jumpDialog = (JumpDialog) objectRef.element;
        if (jumpDialog != null) {
            IView iView = this.mRootView;
            Intrinsics.checkNotNullExpressionValue(iView, "mRootView");
            Activity hActivity = ((MyApplyMovieMainContract$View) iView).getHActivity();
            Intrinsics.checkNotNullExpressionValue(hActivity, "mRootView.hActivity");
            jumpDialog.setLeftText(hActivity.getResources().getString(R.string.cancel));
        }
        jumpDialog = (JumpDialog) objectRef.element;
        if (jumpDialog != null) {
            jumpDialog.show();
        }
        jumpDialog = (JumpDialog) objectRef.element;
        if (jumpDialog != null) {
            jumpDialog.onConfirmClickListener(new MyApplyMovieMainPresenter$showVipDialog$1(objectRef));
        }
    }
}
