package com.seven.movie.dialog.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Base64;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.util.XPopupUtils;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.dialog.service.NormalListener;
import com.seven.movie.commonservice.net.bean.CaptchaCodep;
import com.seven.movie.commonservice.net.service.NetModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.dialog.R;
import io.reactivex.ObservableTransformer;
import io.reactivex.disposables.Disposable;
import java.io.IOException;
import org.simple.eventbus.EventBus;
import pl.droidsonroids.gif.GifDrawable;

/* loaded from: classes11.dex */
public class VerificationView extends CenterPopupView {
    private EditText edtVerification;
    private ImageView imgVerification;
    private LinearLayout llTwoBtn;
    private NetModelService mNetModelService;
    private NormalListener normalListener;
    private RelativeLayout rlRefresh;
    private TextView tvConfirm;
    private TextView tvOneBtn;
    private TextView tvTitle;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$null$2(Disposable disposable) throws Exception {
    }

    public VerificationView(@NonNull Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R.layout.m_verification;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        super.init();
        this.mNetModelService = (NetModelService) ARouterUtils.convertServiceForUri(RouterHub.NetComponent.NET_MODEL_SERVICE);
        initView();
    }

    public void initView() {
        this.tvTitle = (TextView) findViewById(com.seven.movie.commonres.R.id.tv_title);
        this.imgVerification = (ImageView) findViewById(com.seven.movie.commonres.R.id.img_verification);
        this.tvConfirm = (TextView) findViewById(com.seven.movie.commonres.R.id.tv_confirm);
        this.llTwoBtn = (LinearLayout) findViewById(com.seven.movie.commonres.R.id.ll_two_btn);
        this.tvOneBtn = (TextView) findViewById(com.seven.movie.commonres.R.id.tv_one_btn);
        this.edtVerification = (EditText) findViewById(com.seven.movie.commonres.R.id.edt_verification);
        this.rlRefresh = (RelativeLayout) findViewById(com.seven.movie.commonres.R.id.rl_refresh);
        refreshCode();
        this.rlRefresh.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.-$$Lambda$VerificationView$Y2hfGELyWriVEru2ARMS4YPezf4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VerificationView.this.lambda$initView$0$VerificationView(view);
            }
        });
        this.tvConfirm.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.-$$Lambda$VerificationView$zpi4Tmshbyyq90oIU-60qEV9sqw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VerificationView.this.lambda$initView$1$VerificationView(view);
            }
        });
        this.edtVerification.addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.dialog.view.VerificationView.1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                VerificationView.this.setSelectBtn(editable.toString().length() > 0);
            }
        });
    }

    public /* synthetic */ void lambda$initView$0$VerificationView(View view) {
        refreshCode();
    }

    public /* synthetic */ void lambda$initView$1$VerificationView(View view) {
        startUp();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return XPopupUtils.getWindowWidth(getContext());
    }

    public void setSelectBtn(boolean z) {
        if (z) {
            this.tvConfirm.setEnabled(true);
            this.tvConfirm.setBackgroundResource(R.drawable.btn_white_nomal);
            return;
        }
        this.tvConfirm.setEnabled(false);
        this.tvConfirm.setBackgroundResource(R.drawable.btn_white_enable_nomal);
    }

    public void setImageView(Bitmap bitmap, byte[] bArr, int i) {
        if (i == 1) {
            this.imgVerification.setImageBitmap(bitmap);
        } else if (i == 2) {
            try {
                this.imgVerification.setImageDrawable(new GifDrawable(bArr));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public String getText() {
        return this.edtVerification.getText().toString().trim();
    }

    public void refreshCode() {
        this.mNetModelService.getCaptchaCode(composeNoLoading(), new NetModelCallback<CaptchaCodep>() { // from class: com.seven.movie.dialog.view.VerificationView.2
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
            }

            public void onSuccess(CaptchaCodep captchaCodep) {
                byte[] decode = Base64.decode(captchaCodep.getValidCodeImage(), 0);
                VerificationView.this.setImageView(BitmapFactory.decodeByteArray(decode, 0, decode.length), decode, captchaCodep.getFormat());
            }
        });
    }

    public void startUp() {
        setSelectBtn(false);
        this.mNetModelService.startup(this.edtVerification.getText().toString(), composeNoLoading(), new NetModelCallback<Boolean>() { // from class: com.seven.movie.dialog.view.VerificationView.3
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            public void onSuccess(Boolean bool) {
                VerificationView.this.setSelectBtn(true);
                if (VerificationView.this.normalListener != null) {
                    VerificationView.this.normalListener.onClick();
                }
                VerificationView.this.dismiss();
                EventBus.getDefault().post(true, EventBusHub.VERIFICATION_SUCCESS);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                VerificationView.this.setSelectBtn(true);
                VerificationView.this.refreshCode();
            }
        });
    }

    public void setCloseListener(NormalListener normalListener) {
        this.normalListener = normalListener;
    }

    public <T> ObservableTransformer<T, T> composeNoLoading() {
        return $$Lambda$VerificationView$dGTjzBQ1ccpyHlp7JEn8ijqacrE.INSTANCE;
    }
}
