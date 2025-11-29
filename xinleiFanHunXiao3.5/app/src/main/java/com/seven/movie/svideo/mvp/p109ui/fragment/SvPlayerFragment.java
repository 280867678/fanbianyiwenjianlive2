package com.seven.movie.svideo.mvp.p109ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.C3954R;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.common.mvp.model.adapter.BaseLongVideoAdapter;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.svideo.C5614R;
import com.seven.movie.svideo.mvp.contract.SvPlayerContract;
import com.seven.movie.svideo.mvp.presenter.SvPlayerPresenter;
import com.seven.movie.svideo.p108di.component.DaggerSvPlayerComponent;
import java.util.ArrayList;
import java.util.List;
import org.simple.eventbus.EventBus;

@Deprecated
/* renamed from: com.seven.movie.svideo.mvp.ui.fragment.SvPlayerFragment */
/* loaded from: classes4.dex */
public class SvPlayerFragment extends HLWBaseFragment<SvPlayerPresenter> implements SvPlayerContract.View {
    private boolean isActivity;
    @BindView(2131428028)
    RecyclerView rvAvLike;
    BaseLongVideoAdapter svCardAdapter;
    private int type;

    private void setupView() {
    }

    public void initNormalAdapter() {
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    public void setNormalData(List<PVideoPage> list, boolean z) {
    }

    @Override // com.seven.movie.svideo.mvp.contract.SvPlayerContract.View
    public void svCollect(int i) {
    }

    public static SvPlayerFragment newInstance(int i, ArrayList<String> arrayList) {
        SvPlayerFragment svPlayerFragment = new SvPlayerFragment();
        Bundle bundle = new Bundle();
        bundle.putStringArrayList(ApiConstant.TAG_LIST, arrayList);
        bundle.putInt(ApiConstant.VIDEO_ID, i);
        svPlayerFragment.setArguments(bundle);
        return svPlayerFragment;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerSvPlayerComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.contentLayout.setBackgroundColor(getResources().getColor(C3954R.C3957color.bg_color));
        return onCreateView;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C5614R.C5621layout.fragment_sv_player, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        initView();
        setupView();
    }

    private void initView() {
        Bundle arguments = getArguments();
        this.type = arguments.getInt("video_type");
        this.isActivity = arguments.getBoolean(ApiConstant.IS_ACTIVITY);
        initNormalAdapter();
        ((SvPlayerPresenter) this.mPresenter).initLikeData(arguments.getInt(ApiConstant.VIDEO_ID), true);
    }

    @Override // com.seven.movie.svideo.mvp.contract.SvPlayerContract.View
    public void initLikeDataSuccess(List<PVideoPage> list, boolean z) {
        setNormalData(list, z);
    }

    @Override // com.seven.movie.svideo.mvp.contract.SvPlayerContract.View
    public void initLikeDataError(String str) {
        EventBus.getDefault().post("error", EventBusHub.PLAYER_LOAD.COMPLETE);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }
}
