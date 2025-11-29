package com.seven.movie.agent.mvp.p063ui.fragment;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.agent.C3727R;

/* renamed from: com.seven.movie.agent.mvp.ui.fragment.MyCashFragment_ViewBinding */
/* loaded from: classes9.dex */
public class MyCashFragment_ViewBinding implements Unbinder {
    private MyCashFragment target;

    @UiThread
    public MyCashFragment_ViewBinding(MyCashFragment myCashFragment, View view) {
        this.target = myCashFragment;
        myCashFragment.tvCodeName = (TextView) Utils.findRequiredViewAsType(view, C3727R.C3732id.tv_code_name, "field 'tvCodeName'", TextView.class);
        myCashFragment.ivCodeIcon = (ImageView) Utils.findRequiredViewAsType(view, C3727R.C3732id.iv_code_icon, "field 'ivCodeIcon'", ImageView.class);
        myCashFragment.tvWhiteBook = (TextView) Utils.findRequiredViewAsType(view, C3727R.C3732id.tv_white_book, "field 'tvWhiteBook'", TextView.class);
        myCashFragment.etInputPotato = (TextView) Utils.findRequiredViewAsType(view, C3727R.C3732id.et_input_new_potato, "field 'etInputPotato'", TextView.class);
        myCashFragment.tvBalance = (TextView) Utils.findRequiredViewAsType(view, C3727R.C3732id.tv_balance, "field 'tvBalance'", TextView.class);
        myCashFragment.etInputAmount = (EditText) Utils.findRequiredViewAsType(view, C3727R.C3732id.et_input_amount, "field 'etInputAmount'", EditText.class);
        myCashFragment.ivAmountClear = (ImageView) Utils.findRequiredViewAsType(view, C3727R.C3732id.iv_amount_clear, "field 'ivAmountClear'", ImageView.class);
        myCashFragment.tvCodeAmount = (TextView) Utils.findRequiredViewAsType(view, C3727R.C3732id.tv_code_amount, "field 'tvCodeAmount'", TextView.class);
        myCashFragment.tvPoundage = (TextView) Utils.findRequiredViewAsType(view, C3727R.C3732id.tv_poundage, "field 'tvPoundage'", TextView.class);
        myCashFragment.tvPrompt = (TextView) Utils.findRequiredViewAsType(view, C3727R.C3732id.tv_prompt, "field 'tvPrompt'", TextView.class);
        myCashFragment.tvActualAmount = (TextView) Utils.findRequiredViewAsType(view, C3727R.C3732id.tv_actual_amount, "field 'tvActualAmount'", TextView.class);
        myCashFragment.tvDefine = (TextView) Utils.findRequiredViewAsType(view, C3727R.C3732id.tv_define, "field 'tvDefine'", TextView.class);
        myCashFragment.tvRates = (TextView) Utils.findRequiredViewAsType(view, C3727R.C3732id.tv_rates, "field 'tvRates'", TextView.class);
        myCashFragment.tvOutAll = (TextView) Utils.findRequiredViewAsType(view, C3727R.C3732id.tv_out_all, "field 'tvOutAll'", TextView.class);
        myCashFragment.tvWalletDown = (TextView) Utils.findRequiredViewAsType(view, C3727R.C3732id.tv_wallet_down, "field 'tvWalletDown'", TextView.class);
        myCashFragment.tvInputAdd = (TextView) Utils.findRequiredViewAsType(view, C3727R.C3732id.tv_input_add, "field 'tvInputAdd'", TextView.class);
        myCashFragment.mTvExchange = (TextView) Utils.findRequiredViewAsType(view, C3727R.C3732id.tv_wallet_exchange, "field 'mTvExchange'", TextView.class);
        myCashFragment.tvNum = (TextView) Utils.findRequiredViewAsType(view, C3727R.C3732id.tv_num, "field 'tvNum'", TextView.class);
        myCashFragment.mTvMoneyMark = (TextView) Utils.findRequiredViewAsType(view, C3727R.C3732id.tv_money_mark, "field 'mTvMoneyMark'", TextView.class);
        myCashFragment.tvPromptTwo = (TextView) Utils.findRequiredViewAsType(view, C3727R.C3732id.tv_prompt_two, "field 'tvPromptTwo'", TextView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        MyCashFragment myCashFragment = this.target;
        if (myCashFragment != null) {
            this.target = null;
            myCashFragment.tvCodeName = null;
            myCashFragment.ivCodeIcon = null;
            myCashFragment.tvWhiteBook = null;
            myCashFragment.etInputPotato = null;
            myCashFragment.tvBalance = null;
            myCashFragment.etInputAmount = null;
            myCashFragment.ivAmountClear = null;
            myCashFragment.tvCodeAmount = null;
            myCashFragment.tvPoundage = null;
            myCashFragment.tvPrompt = null;
            myCashFragment.tvActualAmount = null;
            myCashFragment.tvDefine = null;
            myCashFragment.tvRates = null;
            myCashFragment.tvOutAll = null;
            myCashFragment.tvWalletDown = null;
            myCashFragment.tvInputAdd = null;
            myCashFragment.mTvExchange = null;
            myCashFragment.tvNum = null;
            myCashFragment.mTvMoneyMark = null;
            myCashFragment.tvPromptTwo = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
