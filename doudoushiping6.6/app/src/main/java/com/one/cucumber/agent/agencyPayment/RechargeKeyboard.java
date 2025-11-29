package com.one.cucumber.agent.agencyPayment;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blankj.utilcode.util.C3607a;
import com.one.cucumber.C8607R;
import com.one.cucumber.agent.agencyPayment.EmotionEditText;
import com.one.cucumber.agent.agencyPayment.utils.AutoHeightLayout;
import com.one.cucumber.agent.agencyPayment.utils.EmoticonsKeyboardUtils;
import com.one.cucumber.agent.agencyPayment.utils.FuncLayout;
import com.one.cucumber.p292ui.login.LoginActivity;
import com.one.cucumber.utils.C10633an;

/* loaded from: classes4.dex */
public class RechargeKeyboard extends AutoHeightLayout implements EmotionEditText.OnBackKeyClickListener {
    protected EmotionEditText et_input;
    protected ImageView iv_add;
    protected boolean mDispatchKeyEventPreImeLock = false;
    protected LayoutInflater mInflater;
    protected FuncLayout mLyKvml;
    private OnKeyboardPopListener onKeyboardPopListener;
    protected TextView tv_send;

    /* loaded from: classes4.dex */
    public interface OnKeyboardPopListener {
        void onKeyboardPop();
    }

    public RechargeKeyboard(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mInflater = (LayoutInflater) context.getSystemService("layout_inflater");
        inflateKeyboardBar();
        initView();
        initFuncView();
    }

    protected void inflateKeyboardBar() {
        this.mInflater.inflate(C8607R.C8611layout.layout_keyboard_recharge, this);
    }

    protected void initView() {
        this.iv_add = (ImageView) findViewById(C8607R.C8610id.iv_add);
        this.et_input = (EmotionEditText) findViewById(C8607R.C8610id.et_input);
        this.tv_send = (TextView) findViewById(C8607R.C8610id.tv_send);
        this.et_input.setOnBackKeyClickListener(this);
        this.mLyKvml = (FuncLayout) findViewById(C8607R.C8610id.ly_kvml);
    }

    protected void initFuncView() {
        initEditView();
    }

    protected void initEditView() {
        this.et_input.setOnTouchListener(new View.OnTouchListener() { // from class: com.one.cucumber.agent.agencyPayment.RechargeKeyboard.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && TextUtils.isEmpty(C10633an.m36595a().m36553q().getAgent_token())) {
                    C3607a.m59744a((Activity) RechargeKeyboard.this.mContext, LoginActivity.class);
                    return true;
                } else if (RechargeKeyboard.this.et_input.isFocused()) {
                    return false;
                } else {
                    RechargeKeyboard.this.et_input.setFocusable(true);
                    RechargeKeyboard.this.et_input.setFocusableInTouchMode(true);
                    return false;
                }
            }
        });
    }

    public void reset() {
        this.mLyKvml.hideAllFuncView();
        EmoticonsKeyboardUtils.closeSoftKeyboard(this);
    }

    @Override // com.one.cucumber.agent.agencyPayment.utils.AutoHeightLayout
    public void onSoftKeyboardHeightChanged(int i) {
        this.mLyKvml.updateHeight(i);
    }

    @Override // com.one.cucumber.agent.agencyPayment.utils.AutoHeightLayout, com.one.cucumber.agent.agencyPayment.utils.SoftKeyboardSizeWatchLayout.OnResizeListener
    public void OnSoftPop(int i) {
        super.OnSoftPop(i);
        this.mLyKvml.setVisibility(true);
        OnKeyboardPopListener onKeyboardPopListener = this.onKeyboardPopListener;
        if (onKeyboardPopListener != null) {
            onKeyboardPopListener.onKeyboardPop();
        }
    }

    @Override // com.one.cucumber.agent.agencyPayment.utils.AutoHeightLayout, com.one.cucumber.agent.agencyPayment.utils.SoftKeyboardSizeWatchLayout.OnResizeListener
    public void OnSoftClose() {
        super.OnSoftClose();
        if (this.mLyKvml.isOnlyShowSoftKeyboard()) {
            reset();
        }
        this.et_input.setFocusable(false);
    }

    @Override // com.one.cucumber.agent.agencyPayment.EmotionEditText.OnBackKeyClickListener
    public void onBackKeyClick() {
        if (this.mLyKvml.isShown()) {
            this.mDispatchKeyEventPreImeLock = true;
            reset();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (this.mDispatchKeyEventPreImeLock) {
            this.mDispatchKeyEventPreImeLock = false;
            return true;
        } else if (!this.mLyKvml.isShown()) {
            return super.dispatchKeyEvent(keyEvent);
        } else {
            reset();
            return true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i, Rect rect) {
        if (EmoticonsKeyboardUtils.isFullScreen((Activity) getContext())) {
            return false;
        }
        return super.requestFocus(i, rect);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!EmoticonsKeyboardUtils.isFullScreen((Activity) getContext())) {
            super.requestChildFocus(view, view2);
        }
    }

    public ImageView getIv_add() {
        return this.iv_add;
    }

    public EmotionEditText getEt_input() {
        return this.et_input;
    }

    public TextView getTv_send() {
        return this.tv_send;
    }

    public void setOnKeyboardPopListener(OnKeyboardPopListener onKeyboardPopListener) {
        this.onKeyboardPopListener = onKeyboardPopListener;
    }
}
