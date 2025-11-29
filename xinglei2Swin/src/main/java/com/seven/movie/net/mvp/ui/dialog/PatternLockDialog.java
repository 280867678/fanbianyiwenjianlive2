package com.seven.movie.net.mvp.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.andrognito.patternlockview.PatternLockView;
import com.andrognito.patternlockview.PatternLockView.Dot;
import com.andrognito.patternlockview.listener.PatternLockViewListener;
import com.andrognito.patternlockview.utils.PatternLockUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.TimeUtils;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.commonres.R$color;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.R$style;
import com.seven.movie.commonservice.cache.entity.ISessionSysConfig;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.net.mvp.ui.dialog.PatternLoginDialog.PatternLoginCallBack;
import java.util.List;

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
    int wrongTime = null;

    public interface PatternLockCloseListener {
        void onCLose();
    }

    public void onCleared() {
    }

    public void onProgress(List<Dot> list) {
    }

    public void onStarted() {
    }

    public PatternLockDialog(@NonNull Context context, int i) {
        super(context, R$style.Dialog_full);
        this.lockType = i;
    }

    public void setCloseListener(PatternLockCloseListener patternLockCloseListener) {
        this.closeListener = patternLockCloseListener;
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R$layout.dialog_pattern_lock);
        getWindow().clearFlags(131072);
        getWindow().setLayout(-1, -1);
        setCancelable(null);
        initView();
    }

    public void initView() {
        this.lockerView = (PatternLockView) findViewById(R$id.pattern_lock);
        this.lockerView.addPatternLockListener(this);
        this.textTitle = (TextView) findViewById(R$id.text_title);
        this.textTip = (TextView) findViewById(R$id.text_tip);
        this.layoutFunc1 = (LinearLayout) findViewById(R$id.layout_fun1);
        this.layoutFunc2 = (LinearLayout) findViewById(R$id.layout_fun2);
        this.textForget = (TextView) findViewById(R$id.text_forget);
        this.textReset = (TextView) findViewById(R$id.text_reset);
        this.viewLine = findViewById(R$id.view_line);
        this.textBack = (TextView) findViewById(R$id.text_back);
        this.textForget.setOnClickListener(new -$$Lambda$PatternLockDialog$oDLZWxepOF1JUfoWXsaApCaMT24());
        this.textReset.setOnClickListener(new -$$Lambda$PatternLockDialog$cGLrXly01nR_C6rN8A3SiL7APKM());
        this.textBack.setOnClickListener(new -$$Lambda$PatternLockDialog$RXVvaSHJ0cXmJEYSxvvh1eUWXnk());
        checkType();
    }

    public /* synthetic */ void lambda$initView$0$PatternLockDialog(View view) {
        if (this.dialog == null) {
            this.dialog = new PatternLoginDialog(getContext());
            this.dialog.setCallBack(new PatternLoginCallBack() {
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
        view = this.closeListener;
        if (view != null) {
            view.onCLose();
        }
        closeDialog();
    }

    public void onReset() {
        this.password = null;
        this.lockerView.clearPattern();
        this.textTip.setTextColor(ArmsUtils.getColor(getContext(), R$color.theme));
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
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(TimeUtils.getHLWTime(System.currentTimeMillis()));
        stringBuilder.append("patternWrongInfo");
        String commonCache = SessionManager.getDefault().getCommonCache(stringBuilder.toString());
        if (commonCache != null) {
            int parseInt = Integer.parseInt(commonCache);
            this.wrongTime = parseInt;
            if (parseInt >= 5) {
                errorTip("今日验证次数已用完，请明天再试");
            }
        }
    }

    public void errorTip(String str) {
        this.textTip.setTextColor(ArmsUtils.getColor(getContext(), R$color.text_red));
        this.textTip.setText(str);
    }

    public void onComplete(List<Dot> list) {
        String patternToString = PatternLockUtils.patternToString(this.lockerView, list);
        if (list.size() < 4) {
            this.lockerView.clearPattern();
            errorTip("至少连续绘制4个点");
            return;
        }
        String str = "patternLock";
        String str2 = "patternWrongInfo";
        if (this.lockType == LOCK_TYPE_SETTING) {
            list = this.password;
            if (list == null) {
                this.password = patternToString;
                this.lockerView.clearPattern();
                this.textTip.setText(" 再次绘制手势图案");
                this.viewLine.setVisibility(0);
                this.textReset.setVisibility(0);
            } else if (list.equals(patternToString) == null) {
                this.lockerView.clearPattern();
                errorTip("图案与上次不一致，请重新绘制");
            } else {
                SessionManager.getDefault().putCommonCache(str, patternToString);
                list = SessionManager.getDefault();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(TimeUtils.getHLWTime(System.currentTimeMillis()));
                stringBuilder.append(str2);
                if (StringUtils.isNotEmpty(list.getCommonCache(stringBuilder.toString())) != null) {
                    list = SessionManager.getDefault();
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(TimeUtils.getHLWTime(System.currentTimeMillis()));
                    stringBuilder.append(str2);
                    list.clearCommonKey(stringBuilder.toString());
                }
                closeDialog();
            }
        } else {
            list = SessionManager.getDefault().getCommonCache(str);
            this.lockerView.clearPattern();
            if (list != null) {
                if (patternToString.equals(list) != null) {
                    if (this.wrongTime < 5) {
                        list = this.closeListener;
                        if (list != null) {
                            list.onCLose();
                        }
                        closeDialog();
                    } else {
                        return;
                    }
                }
            }
            this.wrongTime += 1;
            list = new StringBuilder();
            list.append(TimeUtils.getHLWTime(System.currentTimeMillis()));
            list.append(str2);
            list = list.toString();
            ISessionSysConfig iSessionSysConfig = SessionManager.getDefault();
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(this.wrongTime);
            stringBuilder2.append("");
            iSessionSysConfig.putCommonCache(list, stringBuilder2.toString());
            if (this.wrongTime < 5) {
                errorTip(String.format("输入错误，今日还可以再试%d次", new Object[]{Integer.valueOf(5 - this.wrongTime)}));
            } else {
                errorTip("今日验证次数已用完，请明天再试");
            }
        }
    }
}
