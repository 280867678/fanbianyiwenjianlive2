package com.seven.movie.lvideo.mvp.ui.activity;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.adapter.FeedBackDetailAdapter;
import com.seven.movie.common.adapter.FeedBackDetailAdapter$OnItemStateChange;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonservice.user.bean.FeedBackDetailBean;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.di.component.DaggerReportComponent;
import com.seven.movie.lvideo.mvp.contract.ReportContract$View;
import com.seven.movie.lvideo.mvp.presenter.ReportPresenter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Route(path = "/little_video/ReportActivity")
public class ReportActivity extends HLWBaseActivity<ReportPresenter> implements ReportContract$View {
    private List<Integer> aSelectedList = new ArrayList();
    private List<String> aTitles = Arrays.asList(new String[]{"冒充官方", "头像昵称违规", "其他"});
    private FeedBackDetailAdapter accountAdapter;
    private List<Integer> cSelectedList = new ArrayList();
    private List<String> cTitles = Arrays.asList(new String[]{"政治敏感", "血腥暴力", "垃圾广告", "造谣诈欺", "侮辱谩骂", "盗取作品"});
    private FeedBackDetailAdapter contentAdapter;
    @BindView(2131427547)
    EditText etUserFeedBack;
    @BindView(2131428179)
    RecyclerView rvAccountProblem;
    @BindView(2131428181)
    RecyclerView rvContentProblem;
    @BindView(2131428624)
    TextView tvSubmit;
    @BindView(2131428652)
    TextView tvUserSize;

    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerReportComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    protected int getLayoutId() {
        return R.layout.activity_report;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("选择违规类型");
        this.mTitleBarView.chooseWhiteTheme();
    }

    protected void initWidget() {
        super.initWidget();
        initView();
        initRecycler();
    }

    public void initView() {
        setSubmitState();
        this.etUserFeedBack.addTextChangedListener(new ReportActivity$1(this));
        this.tvSubmit.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                if (ReportActivity.this.cSelectedList.size() > null || ReportActivity.this.aSelectedList.size() > null) {
                    view = new ArrayList();
                    for (Integer intValue : ReportActivity.this.cSelectedList) {
                        view.add(Integer.valueOf(intValue.intValue() + 10));
                    }
                    for (Integer intValue2 : ReportActivity.this.aSelectedList) {
                        view.add(Integer.valueOf(intValue2.intValue() + 16));
                    }
                    ((ReportPresenter) ReportActivity.this.mPresenter).submitReport(ReportActivity.this.etUserFeedBack.getText().toString(), StringUtils.listToString(view));
                    return;
                }
                ToastUtils.showShort("请选择一个选项");
            }
        });
    }

    public void initRecycler() {
        this.contentAdapter = new FeedBackDetailAdapter();
        this.contentAdapter.setOnItemStateChange(new FeedBackDetailAdapter$OnItemStateChange() {
            public void onStateChange() {
                ReportActivity reportActivity = ReportActivity.this;
                reportActivity.cSelectedList = reportActivity.getSelected(reportActivity.contentAdapter);
                ReportActivity.this.setSubmitState();
            }
        });
        this.rvContentProblem.setLayoutManager(new GridLayoutManager(this, 3));
        this.rvContentProblem.setAdapter(this.contentAdapter);
        this.contentAdapter.setNewData(getAdapterData(this.cTitles));
        this.accountAdapter = new FeedBackDetailAdapter();
        this.accountAdapter.setOnItemStateChange(new FeedBackDetailAdapter$OnItemStateChange() {
            public void onStateChange() {
                ReportActivity reportActivity = ReportActivity.this;
                reportActivity.aSelectedList = reportActivity.getSelected(reportActivity.accountAdapter);
                ReportActivity.this.setSubmitState();
            }
        });
        this.rvAccountProblem.setLayoutManager(new GridLayoutManager(this, 3));
        this.rvAccountProblem.setAdapter(this.accountAdapter);
        this.accountAdapter.setNewData(getAdapterData(this.aTitles));
    }

    public List<FeedBackDetailBean> getAdapterData(List<String> list) {
        List<FeedBackDetailBean> arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            FeedBackDetailBean feedBackDetailBean = new FeedBackDetailBean();
            feedBackDetailBean.setText((String) list.get(i));
            feedBackDetailBean.setChecked(false);
            arrayList.add(feedBackDetailBean);
        }
        return arrayList;
    }

    public List<Integer> getSelected(FeedBackDetailAdapter feedBackDetailAdapter) {
        List<Integer> arrayList = new ArrayList();
        for (int i = 0; i < feedBackDetailAdapter.getData().size(); i++) {
            if (((FeedBackDetailBean) feedBackDetailAdapter.getData().get(i)).isChecked()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        return arrayList;
    }

    private void setSubmitState() {
        boolean z;
        if (this.cSelectedList.size() <= 0) {
            if (this.aSelectedList.size() <= 0) {
                z = false;
                this.tvSubmit.setSelected(z);
            }
        }
        z = true;
        this.tvSubmit.setSelected(z);
    }

    public void killMyself() {
        onBackPressed();
    }
}
