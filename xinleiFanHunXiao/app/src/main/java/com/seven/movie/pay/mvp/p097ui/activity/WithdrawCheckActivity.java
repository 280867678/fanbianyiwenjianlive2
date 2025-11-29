package com.seven.movie.pay.mvp.p097ui.activity;

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import butterknife.BindView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.ArrayUtils;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.widget.CustomGridView;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.contract.WithdrawCheckContract;
import com.seven.movie.pay.mvp.model.entity.rep.FindAuditRecordp;
import com.seven.movie.pay.mvp.p097ui.adapter.WithdrawCheckAdapter;
import com.seven.movie.pay.mvp.presenter.WithdrawCheckPresenter;
import com.seven.movie.pay.p096di.component.DaggerWithdrawCheckComponent;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;

@Route(path = RouterHub.PAY_WITHDRAW_CHECK)
/* renamed from: com.seven.movie.pay.mvp.ui.activity.WithdrawCheckActivity */
/* loaded from: classes3.dex */
public class WithdrawCheckActivity extends HLWBaseActivity<WithdrawCheckPresenter> implements WithdrawCheckContract.View {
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

    @Override // com.seven.movie.pay.mvp.contract.WithdrawCheckContract.View
    public void showTitle() {
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerWithdrawCheckComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5080R.C5087layout.activity_withdraw_check;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitleAndRTxt("稽核", ConstantUtils.PLACEHOLDER_STR_ONE);
        this.mTitleBarView.chooseWhiteTheme();
        Drawable drawable = ContextCompat.getDrawable(getBaseContext(), C5080R.mipmap.common_nav_icon_question);
        int dpToPixel = (int) DeviceUtils.dpToPixel(getBaseContext(), 24.0f);
        drawable.setBounds(0, 0, dpToPixel, dpToPixel);
        this.mTitleBarView.setRightTxtDrawable2(drawable);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void onRightTitleClick() {
        super.onRightTitleClick();
        ((WithdrawCheckPresenter) this.mPresenter).rightOnClick();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        this.gvValue.setOnTouchListener(new View.OnTouchListener() { // from class: com.seven.movie.pay.mvp.ui.activity.WithdrawCheckActivity.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return 2 == motionEvent.getAction();
            }
        });
    }

    @Override // com.seven.movie.pay.mvp.contract.WithdrawCheckContract.View
    public void setGridValue(FindAuditRecordp findAuditRecordp) {
        if (findAuditRecordp != null) {
            this.tvBalance.setText(findAuditRecordp.getBalance());
            this.tvUseAmount.setText(findAuditRecordp.getUseAmount());
            this.tvNonAmount.setText(findAuditRecordp.getNonUseAmount());
            this.tvNonUseAmount.setText(findAuditRecordp.getUnUseAmount());
            if (ArrayUtils.isNotEmpty(findAuditRecordp.getAuditData())) {
                ArrayList arrayList = new ArrayList();
                for (FindAuditRecordp.AuditDataBean auditDataBean : findAuditRecordp.getAuditData()) {
                    arrayList.add(auditDataBean.getCreditAmount());
                    arrayList.add(auditDataBean.getAuditAmount());
                    arrayList.add(auditDataBean.getUseAuditAmount());
                    arrayList.add(auditDataBean.getAuditState());
                }
                this.gvValue.setAdapter((ListAdapter) new WithdrawCheckAdapter(this, C5080R.C5087layout.adapter_withdraw_value, arrayList));
                this.gvValue.setVisibility(0);
                this.tvEmpty.setVisibility(8);
                return;
            }
            this.gvValue.setVisibility(8);
            this.tvEmpty.setVisibility(0);
            return;
        }
        this.tvBalance.setText("0.00元");
        this.tvUseAmount.setText("0.00元");
        this.tvNonAmount.setText("0.00元");
        this.gvValue.setVisibility(8);
        this.tvEmpty.setVisibility(0);
    }
}
