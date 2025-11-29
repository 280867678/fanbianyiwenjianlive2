package com.seven.movie.pay.mvp.ui.activity;

import android.graphics.drawable.Drawable;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import butterknife.BindView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.ArrayUtils;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.widget.CustomGridView;
import com.seven.movie.pay.R;
import com.seven.movie.pay.di.component.DaggerWithdrawCheckComponent;
import com.seven.movie.pay.mvp.contract.WithdrawCheckContract.View;
import com.seven.movie.pay.mvp.model.entity.rep.FindAuditRecordp;
import com.seven.movie.pay.mvp.model.entity.rep.FindAuditRecordp.AuditDataBean;
import com.seven.movie.pay.mvp.presenter.WithdrawCheckPresenter;
import com.seven.movie.pay.mvp.ui.adapter.WithdrawCheckAdapter;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.List;

@Route(path = "/pay/WithdrawCheckActivity")
public class WithdrawCheckActivity extends HLWBaseActivity<WithdrawCheckPresenter> implements View {
    @BindView(2131427584)
    CustomGridView gvValue;
    @BindView(2131428097)
    TextView tvBalance;
    @BindView(2131428133)
    TextView tvEmpty;
    @BindView(2131428194)
    TextView tvNonAmount;
    @BindView(2131428195)
    TextView tvNonUseAmount;
    @BindView(2131428301)
    TextView tvUseAmount;

    public void showTitle() {
    }

    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerWithdrawCheckComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    protected int getLayoutId() {
        return R.layout.activity_withdraw_check;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitleAndRTxt("稽核", ConstantUtils.PLACEHOLDER_STR_ONE);
        this.mTitleBarView.chooseWhiteTheme();
        Drawable drawable = ContextCompat.getDrawable(getBaseContext(), R.mipmap.common_nav_icon_question);
        int dpToPixel = (int) DeviceUtils.dpToPixel(getBaseContext(), 24.0f);
        drawable.setBounds(0, 0, dpToPixel, dpToPixel);
        this.mTitleBarView.setRightTxtDrawable2(drawable);
    }

    protected void onRightTitleClick() {
        super.onRightTitleClick();
        ((WithdrawCheckPresenter) this.mPresenter).rightOnClick();
    }

    protected void initWidget() {
        super.initWidget();
        this.gvValue.setOnTouchListener(new WithdrawCheckActivity$1(this));
    }

    public void setGridValue(FindAuditRecordp findAuditRecordp) {
        if (findAuditRecordp != null) {
            this.tvBalance.setText(findAuditRecordp.getBalance());
            this.tvUseAmount.setText(findAuditRecordp.getUseAmount());
            this.tvNonAmount.setText(findAuditRecordp.getNonUseAmount());
            this.tvNonUseAmount.setText(findAuditRecordp.getUnUseAmount());
            if (ArrayUtils.isNotEmpty(findAuditRecordp.getAuditData())) {
                List arrayList = new ArrayList();
                for (AuditDataBean auditDataBean : findAuditRecordp.getAuditData()) {
                    arrayList.add(auditDataBean.getCreditAmount());
                    arrayList.add(auditDataBean.getAuditAmount());
                    arrayList.add(auditDataBean.getUseAuditAmount());
                    arrayList.add(auditDataBean.getAuditState());
                }
                this.gvValue.setAdapter(new WithdrawCheckAdapter(this, R.layout.adapter_withdraw_value, arrayList));
                this.gvValue.setVisibility(0);
                this.tvEmpty.setVisibility(8);
                return;
            }
            this.gvValue.setVisibility(8);
            this.tvEmpty.setVisibility(0);
            return;
        }
        CharSequence charSequence = "0.00元";
        this.tvBalance.setText(charSequence);
        this.tvUseAmount.setText(charSequence);
        this.tvNonAmount.setText(charSequence);
        this.gvValue.setVisibility(8);
        this.tvEmpty.setVisibility(0);
    }
}
