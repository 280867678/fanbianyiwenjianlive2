package com.seven.movie.dialog.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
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
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub.NetComponent;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.dialog.service.NormalListener;
import com.seven.movie.commonservice.net.bean.CaptchaCodep;
import com.seven.movie.commonservice.net.service.NetModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.dialog.R;
import io.reactivex.ObservableTransformer;
import io.reactivex.disposables.Disposable;
import org.simple.eventbus.EventBus;
import pl.droidsonroids.gif.GifDrawable;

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

    static /* synthetic */ void lambda$null$2(Disposable disposable) throws Exception {
    }

    public VerificationView(@NonNull Context context) {
        super(context);
    }

    protected int getImplLayoutId() {
        return R.layout.m_verification;
    }

    protected void init() {
        super.init();
        this.mNetModelService = (NetModelService) ARouterUtils.convertServiceForUri(NetComponent.NET_MODEL_SERVICE);
        initView();
    }

    public void initView() {
        this.tvTitle = (TextView) findViewById(R$id.tv_title);
        this.imgVerification = (ImageView) findViewById(R$id.img_verification);
        this.tvConfirm = (TextView) findViewById(R$id.tv_confirm);
        this.llTwoBtn = (LinearLayout) findViewById(R$id.ll_two_btn);
        this.tvOneBtn = (TextView) findViewById(R$id.tv_one_btn);
        this.edtVerification = (EditText) findViewById(R$id.edt_verification);
        this.rlRefresh = (RelativeLayout) findViewById(R$id.rl_refresh);
        refreshCode();
        this.rlRefresh.setOnClickListener(new -$$Lambda$VerificationView$Y2hfGELyWriVEru2ARMS4YPezf4(this));
        this.tvConfirm.setOnClickListener(new -$$Lambda$VerificationView$zpi4Tmshbyyq90oIU-60qEV9sqw(this));
        this.edtVerification.addTextChangedListener(new VerificationView$1(this));
    }

    public /* synthetic */ void lambda$initView$0$VerificationView(View view) {
        refreshCode();
    }

    public /* synthetic */ void lambda$initView$1$VerificationView(View view) {
        startUp();
    }

    protected int getMaxWidth() {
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
            } catch (Bitmap bitmap2) {
                bitmap2.printStackTrace();
            }
        }
    }

    public String getText() {
        return this.edtVerification.getText().toString().trim();
    }

    public void refreshCode() {
        this.mNetModelService.getCaptchaCode(composeNoLoading(), new NetModelCallback<CaptchaCodep>() {
            public /* synthetic */ void onError(Throwable th) {
                -CC.$default$onError(this, th);
            }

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
        this.mNetModelService.startup(this.edtVerification.getText().toString(), composeNoLoading(), new NetModelCallback<Boolean>() {
            public /* synthetic */ void onError(Throwable th) {
                -CC.$default$onError(this, th);
            }

            public void onSuccess(Boolean bool) {
                VerificationView.this.setSelectBtn(true);
                if (VerificationView.this.normalListener != null) {
                    VerificationView.this.normalListener.onClick();
                }
                VerificationView.this.dismiss();
                EventBus.getDefault().post(Boolean.valueOf(true), EventBusHub.VERIFICATION_SUCCESS);
            }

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
        return -$$Lambda$VerificationView$dGTjzBQ1ccpyHlp7JEn8ijqacrE.INSTANCE;
    }
}
