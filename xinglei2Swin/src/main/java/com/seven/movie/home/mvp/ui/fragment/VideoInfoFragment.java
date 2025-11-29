package com.seven.movie.home.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.delayclick.HOnClickListener;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.common.mvp.model.adapter.BaseLongVideoAdapter;
import com.seven.movie.commonsdk.core.EventBusHub.PLAYER_LOAD;
import com.seven.movie.commonsdk.core.RouterHub.HomeComponent;
import com.seven.movie.commonsdk.core.RouterHub.PlayerComponent;
import com.seven.movie.commonservice.actress.bean.PActress;
import com.seven.movie.commonservice.content.bean.IssueBean;
import com.seven.movie.commonservice.content.bean.UpInfop;
import com.seven.movie.commonservice.content.bean.VideoDataBean;
import com.seven.movie.home.R;
import com.seven.movie.home.di.component.DaggerVideoInfoComponent;
import com.seven.movie.home.mvp.contract.VideoInfoContract$View;
import com.seven.movie.home.mvp.presenter.VideoInfoPresenter;
import com.seven.movie.home.mvp.ui.adapter.ActressAdapter;
import com.seven.movie.home.mvp.ui.view.IssueView;
import com.seven.movie.home.mvp.ui.view.UpItemView;
import java.util.List;
import org.simple.eventbus.EventBus;

@Route(path = "/home/VideoInfoFragment")
public class VideoInfoFragment extends HLWBaseFragment<VideoInfoPresenter> implements VideoInfoContract$View {
    ActressAdapter actressAdapter;
    BaseLongVideoAdapter avCardAdapter;
    @BindView(2131427619)
    ImageView imgMovieNumber;
    private boolean isSelectAvNumber = false;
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
    private int videoId = 0;

    public void hiddenLoading() {
    }

    public void setData(@Nullable Object obj) {
    }

    public void showLoadingView() {
    }

    public static VideoInfoFragment newInstance() {
        Fragment videoInfoFragment = new VideoInfoFragment();
        videoInfoFragment.setArguments(new Bundle());
        return videoInfoFragment;
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerVideoInfoComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_video_info, viewGroup, false);
    }

    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        this.contentLayout.setBackgroundColor(getResources().getColor(com.seven.movie.common.R.color.bg_color));
    }

    private void initView() {
        this.mActivity = (HLWBaseActivity) getActivity();
        this.rvMovieActress = (RecyclerView) findViewById(R.id.rv_movie_actress);
        this.rvMovieLike = (RecyclerView) findViewById(R.id.rv_movie_like);
    }

    public void initWidget() {
        super.initWidget();
        initLoadingView();
        initView();
        setupView();
    }

    private void setupView() {
        Bundle arguments = getArguments();
        List parcelableArrayList = arguments.getParcelableArrayList(HomeComponent.ARGS_FEMALE_LIST);
        this.videoId = arguments.getInt("args_video_id");
        UpInfop upInfop = (UpInfop) arguments.getParcelable(HomeComponent.ARGS_UP_INFO);
        this.issueBean = (IssueBean) arguments.getParcelable(HomeComponent.ARGS_ISSUE_INFO);
        ((VideoInfoPresenter) this.mPresenter).setUpInfo(upInfop);
        this.isVodNumber = arguments.getBoolean(HomeComponent.ARGS_VODNUMBER);
        boolean z = arguments.getBoolean(PlayerComponent.ARGS_VIDEO_IS_ACTIVITY);
        ((VideoInfoPresenter) this.mPresenter).setThirdPartyVideoRecommendList(arguments.getBoolean(HomeComponent.ARGS_IS_THIRD_PARTY_VIDEO));
        this.rvMovieActress.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.actressAdapter = new ActressAdapter(R.layout.item_video_info_actress, parcelableArrayList);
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
        this.llMovieNumber.setOnClickListener(new -$$Lambda$VideoInfoFragment$CcRZnKN3OrsTy2GLFsoDE3cRn-k(this));
        if (upInfop == null) {
            this.upItemView.setVisibility(8);
        } else {
            this.upItemView.setVisibility(0);
            this.upItemView.bindData(upInfop.getUpUid(), upInfop.getUserType(), upInfop.getUpAvatar(), upInfop.getUpName(), upInfop.getFansCount(), upInfop.isAttentionUp(), upInfop.isCreateFlag(), z, getActivity());
            this.upItemView.onAttentionClick(new HOnClickListener() {
                public void onMultiClick(View view) {
                    ((VideoInfoPresenter) VideoInfoFragment.this.mPresenter).attentionUpUser();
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
        this.isSelectAvNumber ^= 1;
        setSelectAvNumber(this.isSelectAvNumber);
        if (this.isSelectAvNumber == null) {
            ((VideoInfoPresenter) this.mPresenter).initLikeData(this.videoId, 0);
        } else {
            ((VideoInfoPresenter) this.mPresenter).initLikeData(this.videoId, 1);
        }
    }

    public void setSelectAvNumber(boolean z) {
        this.imgMovieNumber.setImageResource(z ? R.mipmap.dtl_rec_ic_sel : R.mipmap.dtl_rec_ic_nor);
    }

    public void initLikeDataSuccess(List<VideoDataBean> list) {
        this.avCardAdapter.setNewData(list);
    }

    public void initLikeDataError(String str) {
        EventBus.getDefault().post("error", PLAYER_LOAD.COMPLETE);
    }

    public void setAvNumberSelect(boolean z) {
        LinearLayout linearLayout = this.llMovieNumber;
        z = (z && this.isVodNumber) ? false : true;
        linearLayout.setVisibility(z);
    }

    public int getOnly() {
        return this.isSelectAvNumber;
    }

    public void showAttentionFail(int i) {
        PActress pActress = (PActress) this.actressAdapter.getItem(i);
        pActress.setIsLike(pActress.isIsLike() ^ 1);
        this.actressAdapter.notifyItemChanged(i);
    }

    public void showAttentionUp() {
        this.upItemView.attentionActress();
    }

    public void onDestroyView() {
        super.onDestroyView();
    }
}
