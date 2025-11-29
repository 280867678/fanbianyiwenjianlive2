package com.seven.movie.net.mvp.p095ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.andrognito.patternlockview.PatternLockView;
import com.andrognito.patternlockview.listener.PatternLockViewListener;
import com.andrognito.patternlockview.utils.PatternLockUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.TimeUtils;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.net.mvp.p095ui.dialog.PatternLoginDialog;
import java.util.List;

/* renamed from: com.seven.movie.net.mvp.ui.dialog.PatternLockDialog */
/* loaded from: classes14.dex */
public class PatternLockDialog extends Dialog implements PatternLockViewListener {
    public static int LOCK_TYPE_LOCKING = 1;
    public static int LOCK_TYPE_SETTING;
    PatternLockCloseListener closeListener;
    PatternLoginDialog dialog;
    LinearLayout layoutFunc1;
    LinearLayout layoutFunc2;
    int lockType;
    PatternLockView lockerView;
    String password;
    TextView textBack;
    TextView textForget;
    TextView textReset;
    TextView textTip;
    TextView textTitle;
    View viewLine;
    int wrongTime = 0;

    /* renamed from: com.seven.movie.net.mvp.ui.dialog.PatternLockDialog$PatternLockCloseListener */
    /* loaded from: classes14.dex */
    public interface PatternLockCloseListener {
        void onCLose();
    }

    @Override // com.andrognito.patternlockview.listener.PatternLockViewListener
    public void onCleared() {
    }

    @Override // com.andrognito.patternlockview.listener.PatternLockViewListener
    public void onProgress(List<PatternLockView.Dot> list) {
    }

    @Override // com.andrognito.patternlockview.listener.PatternLockViewListener
    public void onStarted() {
    }

    public PatternLockDialog(@NonNull Context context, int i) {
        super(context, C4053R.C4061style.Dialog_full);
        this.lockType = i;
    }

    public void setCloseListener(PatternLockCloseListener patternLockCloseListener) {
        this.closeListener = patternLockCloseListener;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(C4053R.C4060layout.dialog_pattern_lock);
        getWindow().clearFlags(131072);
        getWindow().setLayout(-1, -1);
        setCancelable(false);
        initView();
    }

    public void initView() {
        this.lockerView = (PatternLockView) findViewById(C4053R.C4058id.pattern_lock);
        this.lockerView.addPatternLockListener(this);
        this.textTitle = (TextView) findViewById(C4053R.C4058id.text_title);
        this.textTip = (TextView) findViewById(C4053R.C4058id.text_tip);
        this.layoutFunc1 = (LinearLayout) findViewById(C4053R.C4058id.layout_fun1);
        this.layoutFunc2 = (LinearLayout) findViewById(C4053R.C4058id.layout_fun2);
        this.textForget = (TextView) findViewById(C4053R.C4058id.text_forget);
        this.textReset = (TextView) findViewById(C4053R.C4058id.text_reset);
        this.viewLine = findViewById(C4053R.C4058id.view_line);
        this.textBack = (TextView) findViewById(C4053R.C4058id.text_back);
        this.textForget.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.net.mvp.ui.dialog.-$$Lambda$PatternLockDialog$oDLZWxepOF1JUfoWXsaApCaMT24
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PatternLockDialog.this.lambda$initView$0$PatternLockDialog(view);
            }
        });
        this.textReset.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.net.mvp.ui.dialog.-$$Lambda$PatternLockDialog$cGLrXly01nR_C6rN8A3SiL7APKM
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PatternLockDialog.this.lambda$initView$1$PatternLockDialog(view);
            }
        });
        this.textBack.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.net.mvp.ui.dialog.-$$Lambda$PatternLockDialog$RXVvaSHJ0cXmJEYSxvvh1eUWXnk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PatternLockDialog.this.lambda$initView$2$PatternLockDialog(view);
            }
        });
        checkType();
    }

    public /* synthetic */ void lambda$initView$0$PatternLockDialog(View view) {
        if (this.dialog == null) {
            this.dialog = new PatternLoginDialog(getContext());
            this.dialog.setCallBack(new PatternLoginDialog.PatternLoginCallBack() { // from class: com.seven.movie.net.mvp.ui.dialog.PatternLockDialog.1
                @Override // com.seven.movie.net.mvp.p095ui.dialog.PatternLoginDialog.PatternLoginCallBack
                public void onConfirm() {
                    PatternLockCloseListener patternLockCloseListener = PatternLockDialog.this.closeListener;
                    if (patternLockCloseListener != null) {
                        patternLockCloseListener.onCLose();
                    }
                    PatternLockDialog.this.closeDialog();
                }
            });
        }
        this.dialog.show();
    }

    public /* synthetic */ void lambda$initView$1$PatternLockDialog(View view) {
        onReset();
    }

    public /* synthetic */ void lambda$initView$2$PatternLockDialog(View view) {
        PatternLockCloseListener patternLockCloseListener = this.closeListener;
        if (patternLockCloseListener != null) {
            patternLockCloseListener.onCLose();
        }
        closeDialog();
    }

    public void onReset() {
        this.password = null;
        this.lockerView.clearPattern();
        this.textTip.setTextColor(ArmsUtils.getColor(getContext(), C4053R.C4056color.theme));
        this.textTip.setText("绘制手势图案");
        this.viewLine.setVisibility(8);
        this.textReset.setVisibility(8);
    }

    public void closeDialog() {
        onReset();
        dismiss();
    }

    public void checkType() {
        if (this.lockType == LOCK_TYPE_SETTING) {
            this.textTitle.setText("设置启动密码");
            this.textTip.setText("绘制手势图案");
            this.layoutFunc2.setVisibility(8);
            return;
        }
        this.textTitle.setText("验证启动密码");
        this.textTip.setText("输入手势图案");
        this.layoutFunc1.setVisibility(8);
        this.layoutFunc2.setVisibility(0);
        checkWrongTime();
    }

    public void checkWrongTime() {
        String commonCache = SessionManager.getDefault().getCommonCache(TimeUtils.getHLWTime(System.currentTimeMillis()) + "patternWrongInfo");
        if (commonCache != null) {
            int parseInt = Integer.parseInt(commonCache);
            this.wrongTime = parseInt;
            if (parseInt >= 5) {
                errorTip("今日验证次数已用完，请明天再试");
            }
        }
    }

    public void errorTip(String str) {
        this.textTip.setTextColor(ArmsUtils.getColor(getContext(), C4053R.C4056color.text_red));
        this.textTip.setText(str);
    }

    @Override // com.andrognito.patternlockview.listener.PatternLockViewListener
    public void onComplete(List<PatternLockView.Dot> list) {
        String patternToString = PatternLockUtils.patternToString(this.lockerView, list);
        if (list.size() < 4) {
            this.lockerView.clearPattern();
            errorTip("至少连续绘制4个点");
        } else if (this.lockType == LOCK_TYPE_SETTING) {
            String str = this.password;
            if (str == null) {
                this.password = patternToString;
                this.lockerView.clearPattern();
                this.textTip.setText(" 再次绘制手势图案");
                this.viewLine.setVisibility(0);
                this.textReset.setVisibility(0);
            } else if (!str.equals(patternToString)) {
                this.lockerView.clearPattern();
                errorTip("图案与上次不一致，请重新绘制");
            } else {
                SessionManager.getDefault().putCommonCache("patternLock", patternToString);
                if (StringUtils.isNotEmpty(SessionManager.getDefault().getCommonCache(TimeUtils.getHLWTime(System.currentTimeMillis()) + "patternWrongInfo"))) {
                    SessionManager.getDefault().clearCommonKey(TimeUtils.getHLWTime(System.currentTimeMillis()) + "patternWrongInfo");
                }
                closeDialog();
            }
        } else {
            String commonCache = SessionManager.getDefault().getCommonCache("patternLock");
            this.lockerView.clearPattern();
            if (commonCache == null || !patternToString.equals(commonCache)) {
                this.wrongTime++;
                SessionManager sessionManager = SessionManager.getDefault();
                sessionManager.putCommonCache(TimeUtils.getHLWTime(System.currentTimeMillis()) + "patternWrongInfo", this.wrongTime + "");
                int i = this.wrongTime;
                if (i < 5) {
                    errorTip(String.format("输入错误，今日还可以再试%d次", Integer.valueOf(5 - i)));
                } else {
                    errorTip("今日验证次数已用完，请明天再试");
                }
            } else if (this.wrongTime < 5) {
                PatternLockCloseListener patternLockCloseListener = this.closeListener;
                if (patternLockCloseListener != null) {
                    patternLockCloseListener.onCLose();
                }
                closeDialog();
            }
        }
    }
}
