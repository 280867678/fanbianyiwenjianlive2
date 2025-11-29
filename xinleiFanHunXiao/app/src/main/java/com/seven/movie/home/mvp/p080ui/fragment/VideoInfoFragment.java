package com.seven.movie.home.mvp.p080ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.delayclick.HOnClickListener;
import com.jess.arms.base.BaseFragment;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.C3955R;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.common.mvp.model.adapter.BaseLongVideoAdapter;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.actress.bean.PActress;
import com.seven.movie.commonservice.content.bean.IssueBean;
import com.seven.movie.commonservice.content.bean.UpInfop;
import com.seven.movie.commonservice.content.bean.VideoDataBean;
import com.seven.movie.home.C4540R;
import com.seven.movie.home.mvp.contract.VideoInfoContract;
import com.seven.movie.home.mvp.p080ui.adapter.ActressAdapter;
import com.seven.movie.home.mvp.p080ui.view.IssueView;
import com.seven.movie.home.mvp.p080ui.view.UpItemView;
import com.seven.movie.home.mvp.presenter.VideoInfoPresenter;
import com.seven.movie.home.p079di.component.DaggerVideoInfoComponent;
import java.util.ArrayList;
import java.util.List;
import org.simple.eventbus.EventBus;

@Route(path = RouterHub.HomeComponent.ACTRESS_VIDEO_INFO_FRAGMENT)
/* renamed from: com.seven.movie.home.mvp.ui.fragment.VideoInfoFragment */
/* loaded from: classes12.dex */
public class VideoInfoFragment extends HLWBaseFragment<VideoInfoPresenter> implements VideoInfoContract.View {
    ActressAdapter actressAdapter;
    BaseLongVideoAdapter avCardAdapter;
    @BindView(2131427619)
    ImageView imgMovieNumber;
    private boolean isVodNumber;
    @BindView(2131427632)
    IssueView issMovieInfo;
    private IssueBean issueBean;
    @BindView(2131427834)
    LinearLayout llMovieNumber;
    private HLWBaseActivity mActivity;
    @BindView(2131428088)
    RecyclerView rvMovieActress;
    @BindView(2131428089)
    RecyclerView rvMovieLike;
    @BindView(2131428468)
    UpItemView upItemView;
    private boolean isSelectAvNumber = false;
    private int videoId = 0;

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void hiddenLoading() {
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void showLoadingView() {
    }

    public static VideoInfoFragment newInstance() {
        VideoInfoFragment videoInfoFragment = new VideoInfoFragment();
        videoInfoFragment.setArguments(new Bundle());
        return videoInfoFragment;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerVideoInfoComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C4540R.C4547layout.fragment_video_info, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        this.contentLayout.setBackgroundColor(getResources().getColor(C3955R.C3958color.bg_color));
    }

    private void initView() {
        this.mActivity = (HLWBaseActivity) getActivity();
        this.rvMovieActress = (RecyclerView) findViewById(C4540R.C4545id.rv_movie_actress);
        this.rvMovieLike = (RecyclerView) findViewById(C4540R.C4545id.rv_movie_like);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        initLoadingView();
        initView();
        setupView();
    }

    private void setupView() {
        Bundle arguments = getArguments();
        ArrayList parcelableArrayList = arguments.getParcelableArrayList(RouterHub.HomeComponent.ARGS_FEMALE_LIST);
        this.videoId = arguments.getInt("args_video_id");
        UpInfop upInfop = (UpInfop) arguments.getParcelable(RouterHub.HomeComponent.ARGS_UP_INFO);
        this.issueBean = (IssueBean) arguments.getParcelable(RouterHub.HomeComponent.ARGS_ISSUE_INFO);
        ((VideoInfoPresenter) this.mPresenter).setUpInfo(upInfop);
        this.isVodNumber = arguments.getBoolean(RouterHub.HomeComponent.ARGS_VODNUMBER);
        boolean z = arguments.getBoolean(RouterHub.PlayerComponent.ARGS_VIDEO_IS_ACTIVITY);
        ((VideoInfoPresenter) this.mPresenter).setThirdPartyVideoRecommendList(arguments.getBoolean(RouterHub.HomeComponent.ARGS_IS_THIRD_PARTY_VIDEO));
        this.rvMovieActress.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.actressAdapter = new ActressAdapter(C4540R.C4547layout.item_video_info_actress, parcelableArrayList);
        this.rvMovieActress.setAdapter(this.actressAdapter);
        if (ArmsUtils.isEmpty(parcelableArrayList)) {
            this.rvMovieActress.setVisibility(8);
        } else {
            this.rvMovieActress.setVisibility(0);
        }
        this.rvMovieLike.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.avCardAdapter = new BaseLongVideoAdapter(z, getActivity(), 7);
        this.avCardAdapter.bindToRecyclerView(this.rvMovieLike);
        ((VideoInfoPresenter) this.mPresenter).initLikeData(this.videoId, 0);
        this.llMovieNumber.setVisibility(8);
        this.llMovieNumber.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.home.mvp.ui.fragment.-$$Lambda$VideoInfoFragment$CcRZnKN3OrsTy2GLFsoDE3cRn-k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoInfoFragment.this.lambda$setupView$0$VideoInfoFragment(view);
            }
        });
        if (upInfop == null) {
            this.upItemView.setVisibility(8);
        } else {
            this.upItemView.setVisibility(0);
            this.upItemView.bindData(upInfop.getUpUid(), upInfop.getUserType(), upInfop.getUpAvatar(), upInfop.getUpName(), upInfop.getFansCount(), upInfop.isAttentionUp(), upInfop.isCreateFlag(), z, getActivity());
            this.upItemView.onAttentionClick(new HOnClickListener() { // from class: com.seven.movie.home.mvp.ui.fragment.VideoInfoFragment.1
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(View view) {
                    ((VideoInfoPresenter) ((BaseFragment) VideoInfoFragment.this).mPresenter).attentionUpUser();
                }
            });
        }
        if (this.issueBean == null) {
            this.issMovieInfo.setVisibility(8);
            return;
        }
        this.issMovieInfo.setVisibility(0);
        this.issMovieInfo.setIssueData(this.issueBean, z, getActivity());
    }

    public /* synthetic */ void lambda$setupView$0$VideoInfoFragment(View view) {
        this.isSelectAvNumber = !this.isSelectAvNumber;
        setSelectAvNumber(this.isSelectAvNumber);
        if (!this.isSelectAvNumber) {
            ((VideoInfoPresenter) this.mPresenter).initLikeData(this.videoId, 0);
        } else {
            ((VideoInfoPresenter) this.mPresenter).initLikeData(this.videoId, 1);
        }
    }

    public void setSelectAvNumber(boolean z) {
        this.imgMovieNumber.setImageResource(z ? C4540R.mipmap.dtl_rec_ic_sel : C4540R.mipmap.dtl_rec_ic_nor);
    }

    @Override // com.seven.movie.home.mvp.contract.VideoInfoContract.View
    public void initLikeDataSuccess(List<VideoDataBean> list) {
        this.avCardAdapter.setNewData(list);
    }

    @Override // com.seven.movie.home.mvp.contract.VideoInfoContract.View
    public void initLikeDataError(String str) {
        EventBus.getDefault().post("error", EventBusHub.PLAYER_LOAD.COMPLETE);
    }

    @Override // com.seven.movie.home.mvp.contract.VideoInfoContract.View
    public void setAvNumberSelect(boolean z) {
        this.llMovieNumber.setVisibility((!z || !this.isVodNumber) ? 8 : 0);
    }

    @Override // com.seven.movie.home.mvp.contract.VideoInfoContract.View
    public int getOnly() {
        return this.isSelectAvNumber ? 1 : 0;
    }

    @Override // com.seven.movie.home.mvp.contract.VideoInfoContract.View
    public void showAttentionFail(int i) {
        PActress item = this.actressAdapter.getItem(i);
        item.setIsLike(!item.isIsLike());
        this.actressAdapter.notifyItemChanged(i);
    }

    @Override // com.seven.movie.home.mvp.contract.VideoInfoContract.View
    public void showAttentionUp() {
        this.upItemView.attentionActress();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }
}
