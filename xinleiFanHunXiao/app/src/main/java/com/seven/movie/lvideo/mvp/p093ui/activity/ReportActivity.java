package com.seven.movie.lvideo.mvp.p093ui.activity;

import android.text.Editable;
import android.text.TextWatcher;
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
import com.jess.arms.base.BaseActivity;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.adapter.FeedBackDetailAdapter;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.user.bean.FeedBackDetailBean;
import com.seven.movie.lvideo.C4721R;
import com.seven.movie.lvideo.mvp.contract.ReportContract;
import com.seven.movie.lvideo.mvp.presenter.ReportPresenter;
import com.seven.movie.lvideo.p092di.component.DaggerReportComponent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Route(path = RouterHub.LVideo.LVIDEO_REPORT_ACTIVITY)
/* renamed from: com.seven.movie.lvideo.mvp.ui.activity.ReportActivity */
/* loaded from: classes14.dex */
public class ReportActivity extends HLWBaseActivity<ReportPresenter> implements ReportContract.View {
    private FeedBackDetailAdapter accountAdapter;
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
    private List<String> cTitles = Arrays.asList("政治敏感", "血腥暴力", "垃圾广告", "造谣诈欺", "侮辱谩骂", "盗取作品");
    private List<String> aTitles = Arrays.asList("冒充官方", "头像昵称违规", "其他");
    private List<Integer> cSelectedList = new ArrayList();
    private List<Integer> aSelectedList = new ArrayList();

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerReportComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C4721R.C4728layout.activity_report;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("选择违规类型");
        this.mTitleBarView.chooseWhiteTheme();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        initView();
        initRecycler();
    }

    public void initView() {
        setSubmitState();
        this.etUserFeedBack.addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.lvideo.mvp.ui.activity.ReportActivity.1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                TextView textView = ReportActivity.this.tvUserSize;
                textView.setText(editable.length() + "/200");
                ReportActivity.this.setSubmitState();
            }
        });
        this.tvSubmit.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.activity.ReportActivity.2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (ReportActivity.this.cSelectedList.size() > 0 || ReportActivity.this.aSelectedList.size() > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (Integer num : ReportActivity.this.cSelectedList) {
                        arrayList.add(Integer.valueOf(num.intValue() + 10));
                    }
                    for (Integer num2 : ReportActivity.this.aSelectedList) {
                        arrayList.add(Integer.valueOf(num2.intValue() + 16));
                    }
                    ((ReportPresenter) ((BaseActivity) ReportActivity.this).mPresenter).submitReport(ReportActivity.this.etUserFeedBack.getText().toString(), StringUtils.listToString(arrayList));
                    return;
                }
                ToastUtils.showShort("请选择一个选项");
            }
        });
    }

    public void initRecycler() {
        this.contentAdapter = new FeedBackDetailAdapter();
        this.contentAdapter.setOnItemStateChange(new FeedBackDetailAdapter.OnItemStateChange() { // from class: com.seven.movie.lvideo.mvp.ui.activity.ReportActivity.3
            @Override // com.seven.movie.common.adapter.FeedBackDetailAdapter.OnItemStateChange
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
        this.accountAdapter.setOnItemStateChange(new FeedBackDetailAdapter.OnItemStateChange() { // from class: com.seven.movie.lvideo.mvp.ui.activity.ReportActivity.4
            @Override // com.seven.movie.common.adapter.FeedBackDetailAdapter.OnItemStateChange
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
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            FeedBackDetailBean feedBackDetailBean = new FeedBackDetailBean();
            feedBackDetailBean.setText(list.get(i));
            feedBackDetailBean.setChecked(false);
            arrayList.add(feedBackDetailBean);
        }
        return arrayList;
    }

    public List<Integer> getSelected(FeedBackDetailAdapter feedBackDetailAdapter) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < feedBackDetailAdapter.getData().size(); i++) {
            if (feedBackDetailAdapter.getData().get(i).isChecked()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSubmitState() {
        this.tvSubmit.setSelected(this.cSelectedList.size() > 0 || this.aSelectedList.size() > 0);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void killMyself() {
        onBackPressed();
    }
}
