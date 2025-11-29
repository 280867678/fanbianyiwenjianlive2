package com.seven.movie.user.mvp.p113ui.fragment;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.jess.arms.base.BaseFragment;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.adapter.FeedBackDetailAdapter;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.common.utils.ChatUitls;
import com.seven.movie.commonres.entity.PostFile;
import com.seven.movie.commonres.widget.SelectPicOrVideoView;
import com.seven.movie.commonservice.uploadfile.bean.PhoneMedia;
import com.seven.movie.user.C5749R;
import com.seven.movie.user.mvp.contract.FeedBackDetailContract;
import com.seven.movie.user.mvp.presenter.FeedBackDetailPresenter;
import com.seven.movie.user.p112di.component.DaggerFeedBackDetailComponent;
import com.seven.movie.user.p112di.module.FeedBackDetailModule;
import java.util.List;

/* renamed from: com.seven.movie.user.mvp.ui.fragment.FeedBackDetailFragment */
/* loaded from: classes6.dex */
public class FeedBackDetailFragment extends HLWBaseFragment<FeedBackDetailPresenter> implements FeedBackDetailContract.View {
    @BindView(2131427608)
    EditText etUserFeedBack;
    private FeedBackDetailAdapter mFeedBackDetailAdapter;
    private RecyclerView.LayoutManager mLayoutManager;
    @BindView(2131428343)
    RecyclerView rvUserProblem;
    @BindView(2131428433)
    SelectPicOrVideoView svSelect;
    @BindView(2131428770)
    TextView tvSubmit;
    @BindView(2131428846)
    TextView tvUserSize;

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitleAndRTxt(ArmsUtils.getString(getActivity(), C5749R.string.user_suggest_back), "联系客服");
        this.mTitleBarView.chooseWhiteTheme();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void onRightTitleClick() {
        super.onRightTitleClick();
        ChatUitls.setServiceChat(1);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerFeedBackDetailComponent.builder().appComponent(appComponent).feedBackDetailModule(new FeedBackDetailModule(this)).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C5749R.C5756layout.activity_feed_back_detail, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        initLoadingView();
        this.svSelect.setMaxSelectNum(6);
        initRecyerView();
        initView();
    }

    public void initRecyerView() {
        this.mFeedBackDetailAdapter = new FeedBackDetailAdapter();
        this.mLayoutManager = new GridLayoutManager(getActivity(), 3);
        this.rvUserProblem.setLayoutManager(this.mLayoutManager);
        this.rvUserProblem.setAdapter(this.mFeedBackDetailAdapter);
        this.mFeedBackDetailAdapter.setNewData(((FeedBackDetailPresenter) this.mPresenter).initData());
    }

    public void initView() {
        this.etUserFeedBack.addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.user.mvp.ui.fragment.FeedBackDetailFragment.1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                TextView textView = FeedBackDetailFragment.this.tvUserSize;
                textView.setText(editable.length() + "/200");
                ((FeedBackDetailPresenter) ((BaseFragment) FeedBackDetailFragment.this).mPresenter).setUserFeedBackTextNum(editable.toString().length());
            }
        });
    }

    @OnClick({2131428770})
    public void onClick(View view) {
        if (view.getId() == C5749R.C5754id.tv_submit) {
            P p = this.mPresenter;
            ((FeedBackDetailPresenter) p).setSubmitEvent(((FeedBackDetailPresenter) p).getSelected(this.mFeedBackDetailAdapter));
        }
    }

    @Override // com.seven.movie.user.mvp.contract.FeedBackDetailContract.View
    public String getEtUserFeedBackText() {
        return this.etUserFeedBack.getText().toString().trim();
    }

    @Override // com.seven.movie.user.mvp.contract.FeedBackDetailContract.View
    public void setPhoneMedia(PhoneMedia phoneMedia) {
        this.svSelect.setPhoneMedia(phoneMedia);
    }

    @Override // com.seven.movie.user.mvp.contract.FeedBackDetailContract.View
    public List<PostFile> getPostfile() {
        return this.svSelect.getPostFile();
    }

    @Override // com.seven.movie.user.mvp.contract.FeedBackDetailContract.View
    public void showNewLoading() {
        this.loadingDialog.showDialog();
    }

    @Override // com.seven.movie.user.mvp.contract.FeedBackDetailContract.View
    public void hiddenNewLoading() {
        this.loadingDialog.hiddenDialog();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void killMyself() {
        getActivity().finish();
    }

    public void changeVideoCover(String str) {
        this.svSelect.changeVideoCover(str);
    }
}
