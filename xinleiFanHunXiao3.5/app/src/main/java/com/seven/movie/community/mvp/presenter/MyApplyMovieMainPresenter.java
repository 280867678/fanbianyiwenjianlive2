package com.seven.movie.community.mvp.presenter;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.jess.arms.integration.AppManager;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.lvideo.service.DownloadCallBack;
import com.seven.movie.commonservice.lvideo.service.UploadService;
import com.seven.movie.commonservice.lvideo.service.UploadTask;
import com.seven.movie.community.C4334R;
import com.seven.movie.community.mvp.contract.MyApplyMovieMainContract;
import com.seven.movie.community.mvp.p073ui.fragment.CommunityApplyMovieEditFragment;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.Subscriber;

@FragmentScope
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0006\u0010\u001c\u001a\u00020\u001dJ\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0019J\u0012\u0010\u001f\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u0006\u0010\"\u001a\u00020\u001dJ\b\u0010#\u001a\u00020\u001dH\u0002J\u0006\u0010$\u001a\u00020\u001dJ\u0006\u0010%\u001a\u00020&J\b\u0010'\u001a\u00020\u001dH\u0016J\u0010\u0010(\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020&H\u0007J\u0006\u0010*\u001a\u00020\u001dJ\u0006\u0010+\u001a\u00020\u001dR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0012\u001a\u00020\u00138FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, m104d2 = {"Lcom/seven/movie/community/mvp/presenter/MyApplyMovieMainPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/community/mvp/contract/MyApplyMovieMainContract$Model;", "Lcom/seven/movie/community/mvp/contract/MyApplyMovieMainContract$View;", "model", "rootView", "(Lcom/seven/movie/community/mvp/contract/MyApplyMovieMainContract$Model;Lcom/seven/movie/community/mvp/contract/MyApplyMovieMainContract$View;)V", ApiConstant.FROM, "", "mFragments", "Ljava/util/ArrayList;", "Landroidx/fragment/app/Fragment;", "mJumpDialog", "Lcom/seven/movie/commonres/widget/dialog/JumpDialog;", "getMJumpDialog", "()Lcom/seven/movie/commonres/widget/dialog/JumpDialog;", "setMJumpDialog", "(Lcom/seven/movie/commonres/widget/dialog/JumpDialog;)V", "mUploadService", "Lcom/seven/movie/commonservice/lvideo/service/UploadService;", "getMUploadService", "()Lcom/seven/movie/commonservice/lvideo/service/UploadService;", "mUploadService$delegate", "Lkotlin/Lazy;", "titles", "", "", "type", "cancelUpload", "", "getFragments", "init", "dataIntent", "Landroid/content/Intent;", "initIntent", "initUploadData", "initViewPager", "isShowUploadView", "", "onDestroy", "refreshEdit", "isEdit", "retryUpload", "showVipDialog", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes.dex */
public final class MyApplyMovieMainPresenter extends HLWBasePresenter<MyApplyMovieMainContract.Model, MyApplyMovieMainContract.View> {
    private int from;
    private final ArrayList<Fragment> mFragments = new ArrayList<>();
    @Nullable
    private JumpDialog mJumpDialog;
    @NotNull
    private final Lazy mUploadService$delegate;
    private List<String> titles;
    private int type;

    @NotNull
    public final UploadService getMUploadService() {
        return (UploadService) this.mUploadService$delegate.getValue();
    }

    public static final /* synthetic */ MyApplyMovieMainContract.View access$getMRootView$p(MyApplyMovieMainPresenter myApplyMovieMainPresenter) {
        return (MyApplyMovieMainContract.View) myApplyMovieMainPresenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public MyApplyMovieMainPresenter(@NotNull MyApplyMovieMainContract.Model model, @NotNull MyApplyMovieMainContract.View rootView) {
        super(model, rootView);
        Lazy lazy;
        List<String> listOf;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        lazy = LazyKt__LazyJVMKt.lazy(MyApplyMovieMainPresenter$mUploadService$2.INSTANCE);
        this.mUploadService$delegate = lazy;
        listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"我的求片", "我的推片", "我也想看"});
        this.titles = listOf;
    }

    @Nullable
    public final JumpDialog getMJumpDialog() {
        return this.mJumpDialog;
    }

    public final void setMJumpDialog(@Nullable JumpDialog jumpDialog) {
        this.mJumpDialog = jumpDialog;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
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
            ((MyApplyMovieMainContract.View) this.mRootView).setData(getMUploadService().getUploadTask().get(0));
            initUploadData();
        }
    }

    public final void initViewPager() {
        int size = this.titles.size();
        for (int i = 0; i < size; i++) {
            String str = this.titles.get(i);
            int hashCode = str.hashCode();
            if (hashCode != 767983462) {
                if (hashCode != 777879922) {
                    if (hashCode == 777948184 && str.equals("我的求片")) {
                        CommunityApplyMovieEditFragment communityApplyMovieEditFragment = new CommunityApplyMovieEditFragment();
                        Bundle bundle = new Bundle();
                        bundle.putInt("type", 0);
                        communityApplyMovieEditFragment.setArguments(bundle);
                        this.mFragments.add(communityApplyMovieEditFragment);
                    }
                } else if (str.equals("我的推片")) {
                    CommunityApplyMovieEditFragment communityApplyMovieEditFragment2 = new CommunityApplyMovieEditFragment();
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt("type", 1);
                    communityApplyMovieEditFragment2.setArguments(bundle2);
                    this.mFragments.add(communityApplyMovieEditFragment2);
                }
            } else if (str.equals("我也想看")) {
                CommunityApplyMovieEditFragment communityApplyMovieEditFragment3 = new CommunityApplyMovieEditFragment();
                Bundle bundle3 = new Bundle();
                bundle3.putInt("type", 2);
                communityApplyMovieEditFragment3.setArguments(bundle3);
                this.mFragments.add(communityApplyMovieEditFragment3);
            }
        }
        ((MyApplyMovieMainContract.View) this.mRootView).setViewPager(this.mFragments, this.titles);
    }

    @Subscriber(tag = EventBusHub.UPLOAD_EDIT)
    public final void refreshEdit(boolean z) {
        ((MyApplyMovieMainContract.View) this.mRootView).setStatus(false);
    }

    private final void initUploadData() {
        getMUploadService().setListener(new DownloadCallBack() { // from class: com.seven.movie.community.mvp.presenter.MyApplyMovieMainPresenter$initUploadData$1
            @Override // com.seven.movie.commonservice.lvideo.service.DownloadCallBack
            public void workOrdersuccess(@NotNull UploadTask uploadTask) {
                Intrinsics.checkNotNullParameter(uploadTask, "uploadTask");
            }

            @Override // com.seven.movie.commonservice.lvideo.service.DownloadCallBack
            public void success(@NotNull String data) {
                Intrinsics.checkNotNullParameter(data, "data");
                MyApplyMovieMainPresenter myApplyMovieMainPresenter = MyApplyMovieMainPresenter.this;
                MyApplyMovieMainContract.View mRootView = MyApplyMovieMainPresenter.access$getMRootView$p(myApplyMovieMainPresenter);
                Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
                myApplyMovieMainPresenter.setMJumpDialog(new JumpDialog(mRootView.getHActivity(), true, false));
                JumpDialog mJumpDialog = MyApplyMovieMainPresenter.this.getMJumpDialog();
                if (mJumpDialog != null) {
                    mJumpDialog.setContent("上传成功！请稍后刷新列表");
                }
                JumpDialog mJumpDialog2 = MyApplyMovieMainPresenter.this.getMJumpDialog();
                if (mJumpDialog2 != null) {
                    mJumpDialog2.setStatus(1);
                }
                JumpDialog mJumpDialog3 = MyApplyMovieMainPresenter.this.getMJumpDialog();
                if (mJumpDialog3 != null) {
                    mJumpDialog3.setOneBtnText("确定");
                }
                JumpDialog mJumpDialog4 = MyApplyMovieMainPresenter.this.getMJumpDialog();
                if (mJumpDialog4 != null) {
                    mJumpDialog4.setGravLeft(true);
                }
                JumpDialog mJumpDialog5 = MyApplyMovieMainPresenter.this.getMJumpDialog();
                if (mJumpDialog5 != null) {
                    mJumpDialog5.show();
                }
                MyApplyMovieMainPresenter.access$getMRootView$p(MyApplyMovieMainPresenter.this).setSuccess();
            }

            @Override // com.seven.movie.commonservice.lvideo.service.DownloadCallBack
            public void onProgress(int i) {
                MyApplyMovieMainPresenter.access$getMRootView$p(MyApplyMovieMainPresenter.this).setBarProgress(i);
            }

            @Override // com.seven.movie.commonservice.lvideo.service.DownloadCallBack
            public void onFail(@NotNull String code) {
                boolean contains$default;
                Intrinsics.checkNotNullParameter(code, "code");
                MyApplyMovieMainPresenter.access$getMRootView$p(MyApplyMovieMainPresenter.this).setData(MyApplyMovieMainPresenter.this.getMUploadService().getUploadTask().get(0));
                contains$default = StringsKt__StringsKt.contains$default((CharSequence) code, (CharSequence) ResultCode.REWARD_NO_BALANCE, false, 2, (Object) null);
                if (contains$default) {
                    MyApplyMovieMainPresenter.this.showVipDialog();
                } else {
                    MyApplyMovieMainPresenter.access$getMRootView$p(MyApplyMovieMainPresenter.this).showMessage(code);
                }
            }
        });
    }

    public final void cancelUpload() {
        getMUploadService().cancelUploadTask();
        getMUploadService().deleteAllTask();
        ((MyApplyMovieMainContract.View) this.mRootView).showUploadView(false);
    }

    public final void retryUpload() {
        UploadTask uploadTask = getMUploadService().getUploadTask().get(0);
        Intrinsics.checkNotNullExpressionValue(uploadTask, "mUploadService.getUploadTask().get(0)");
        UploadTask uploadTask2 = uploadTask;
        uploadTask2.setStatus(2);
        getMUploadService().setUploadTask(uploadTask2);
        if (!getMUploadService().isUploadTask()) {
            getMUploadService().resetUpload(uploadTask2);
        }
    }

    public final boolean isShowUploadView() {
        return !getMUploadService().isUploadTask();
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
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

    /* JADX WARN: Multi-variable type inference failed */
    public final void showVipDialog() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        Activity topActivity = appManager.getTopActivity();
        objectRef.element = topActivity != null ? new JumpDialog(topActivity) : 0;
        JumpDialog jumpDialog = (JumpDialog) objectRef.element;
        if (jumpDialog != null) {
            jumpDialog.setTtitle("余额不足");
        }
        JumpDialog jumpDialog2 = (JumpDialog) objectRef.element;
        if (jumpDialog2 != null) {
            jumpDialog2.setContent("余额不足，请先充值");
        }
        JumpDialog jumpDialog3 = (JumpDialog) objectRef.element;
        if (jumpDialog3 != null) {
            jumpDialog3.setRightText("去充值");
        }
        JumpDialog jumpDialog4 = (JumpDialog) objectRef.element;
        if (jumpDialog4 != null) {
            V mRootView = this.mRootView;
            Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
            Activity hActivity = ((MyApplyMovieMainContract.View) mRootView).getHActivity();
            Intrinsics.checkNotNullExpressionValue(hActivity, "mRootView.hActivity");
            jumpDialog4.setLeftText(hActivity.getResources().getString(C4334R.string.cancel));
        }
        JumpDialog jumpDialog5 = (JumpDialog) objectRef.element;
        if (jumpDialog5 != null) {
            jumpDialog5.show();
        }
        JumpDialog jumpDialog6 = (JumpDialog) objectRef.element;
        if (jumpDialog6 != null) {
            jumpDialog6.onConfirmClickListener(new View.OnClickListener() { // from class: com.seven.movie.community.mvp.presenter.MyApplyMovieMainPresenter$showVipDialog$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    StartActivityUtils.promotionWalletBuy();
                    ((JumpDialog) Ref.ObjectRef.this.element).dismiss();
                }
            });
        }
    }
}
