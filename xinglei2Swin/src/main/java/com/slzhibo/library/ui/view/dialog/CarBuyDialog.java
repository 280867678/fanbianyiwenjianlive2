package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.slzhibo.library.R;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.download.CarDownLoadManager;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.CarDownloadEntity;
import com.slzhibo.library.model.CarEntity;
import com.slzhibo.library.model.MyAccountEntity;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.ui.view.widget.svga.SVGAImageView;
import com.slzhibo.library.ui.view.widget.svga.SVGAParser;
import com.slzhibo.library.ui.view.widget.svga.SVGAParser$ParseCompletion;
import com.slzhibo.library.ui.view.widget.svga.SVGAVideoEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.LogEventUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.RxViewUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;

public class CarBuyDialog extends BaseDialogFragment {
    private static final String ITEM = "ITEM";
    private CarEntity carItemEntity;
    private SVGAImageView ivAnim;
    private LinearLayout llPrice30Bg;
    private LinearLayout llPrice7Bg;
    private OnBuyListener onBuyListener;
    private SVGAParser svgaParser;
    private TextView tvCurrentGold;
    private TextView tvDay30;
    private TextView tvDay7;
    private TextView tvPrice30;
    private TextView tvPrice7;
    private String userOver = "0";

    public interface OnBuyListener {
        void onBuy(String str, String str2);
    }

    public static CarBuyDialog newInstance(CarEntity carEntity, OnBuyListener onBuyListener) {
        Bundle bundle = new Bundle();
        Fragment carBuyDialog = new CarBuyDialog();
        carBuyDialog.setArguments(bundle);
        bundle.putSerializable(ITEM, carEntity);
        carBuyDialog.setBuyListener(onBuyListener);
        return carBuyDialog;
    }

    public int getLayoutRes() {
        return R.layout.fq_dialog_car_buy;
    }

    public void initView(View view) {
        if (getArguments() != null) {
            this.carItemEntity = (CarEntity) getArguments().getSerializable(ITEM);
        }
        TextView textView = (TextView) view.findViewById(R.id.tv_name);
        this.tvPrice7 = (TextView) view.findViewById(R.id.tv_price_7);
        this.tvDay7 = (TextView) view.findViewById(R.id.tv_time_7);
        this.tvPrice30 = (TextView) view.findViewById(R.id.tv_price_30);
        this.tvDay30 = (TextView) view.findViewById(R.id.tv_time_30);
        this.tvCurrentGold = (TextView) view.findViewById(R.id.tv_buy_gold);
        this.llPrice7Bg = (LinearLayout) view.findViewById(R.id.ll_price_7_bg);
        this.llPrice30Bg = (LinearLayout) view.findViewById(R.id.ll_price_30_bg);
        this.ivAnim = (SVGAImageView) view.findViewById(R.id.iv_anim);
        getUserOver();
        view = this.carItemEntity;
        if (view != null) {
            textView.setText(view.name);
            view = new StringBuilder();
            view.append(getString(R.string.fq_sl_money_str));
            view.append(formatGold(this.carItemEntity.getWeekPrice()));
            view = view.toString();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(getString(R.string.fq_sl_money_str));
            stringBuilder.append(formatGold(this.carItemEntity.getMonthPrice()));
            String stringBuilder2 = stringBuilder.toString();
            this.tvPrice7.setText(Html.fromHtml(this.mContext.getString(R.string.fq_car_buy_gold, new Object[]{view})));
            this.tvPrice30.setText(Html.fromHtml(this.mContext.getString(R.string.fq_car_buy_gold, new Object[]{stringBuilder2})));
            this.tvDay7.setText(this.mContext.getString(R.string.fq_count_day, new Object[]{"7"}));
            this.tvDay30.setText(this.mContext.getString(R.string.fq_count_day, new Object[]{ConstantUtils.CAR_TIMES_30}));
            initPriceSelectedView(true);
            startAnim();
        }
    }

    protected void initListener(View view) {
        super.initListener(view);
        this.llPrice7Bg.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                CarBuyDialog.this.initPriceSelectedView(true);
            }
        });
        this.llPrice30Bg.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                CarBuyDialog.this.initPriceSelectedView(false);
            }
        });
        RxViewUtils.getInstance().throttleFirst(this.tvCurrentGold, 500, new -$$Lambda$CarBuyDialog$Y6reU9rYCHqJV6HDkuClsDWiH0c());
        view.findViewById(R.id.tv_now_buy).setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (CarBuyDialog.this.onBuyListener != null && CarBuyDialog.this.carItemEntity != null && CarBuyDialog.this.carItemEntity.isPublicCar() != null) {
                    String str;
                    view = (CarBuyDialog.this.llPrice7Bg.isSelected() == null || CarBuyDialog.this.llPrice30Bg.isSelected() != null) ? "0" : CarBuyDialog.this.carItemEntity.getWeekPrice();
                    if (CarBuyDialog.this.llPrice7Bg.isSelected() || !CarBuyDialog.this.llPrice30Bg.isSelected()) {
                        str = "7";
                    } else {
                        view = CarBuyDialog.this.carItemEntity.getMonthPrice();
                        str = ConstantUtils.CAR_TIMES_30;
                    }
                    if (NumberUtils.string2long(CarBuyDialog.this.userOver) != 0) {
                        if (NumberUtils.string2long(CarBuyDialog.this.userOver) >= NumberUtils.string2long(view)) {
                            CarBuyDialog.this.dismiss();
                            CarBuyDialog.this.onBuyListener.onBuy(str, view);
                        }
                    }
                    CarBuyDialog.this.goToRecharge();
                }
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$CarBuyDialog(Object obj) {
        getUserOver();
    }

    private void initPriceSelectedView(boolean z) {
        this.llPrice7Bg.setSelected(z);
        this.tvPrice7.setSelected(z);
        this.tvDay7.setSelected(z);
        this.llPrice30Bg.setSelected(z ^ 1);
        this.tvPrice30.setSelected(z ^ 1);
        this.tvDay30.setSelected(z ^ 1);
    }

    private void startAnim() {
        try {
            Observable.just(Boolean.valueOf(true)).map(new -$$Lambda$CarBuyDialog$JxnZkDrRlWjxvOr_YGqjo2HiACw()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<InputStream>() {
                public void onComplete() {
                }

                public void onSubscribe(Disposable disposable) {
                }

                public void onNext(InputStream inputStream) {
                    if (inputStream == null) {
                        CarBuyDialog.this.loadNetAnimation();
                        return;
                    }
                    if (CarBuyDialog.this.svgaParser == null) {
                        CarBuyDialog carBuyDialog = CarBuyDialog.this;
                        carBuyDialog.svgaParser = new SVGAParser(carBuyDialog.mContext);
                    }
                    CarBuyDialog.this.svgaParser.decodeFromInputStream(inputStream, CarBuyDialog.this.carItemEntity.id, new SVGAParser$ParseCompletion() {
                        public void onError() {
                        }

                        public void onComplete(SVGAVideoEntity sVGAVideoEntity) {
                            CarBuyDialog.this.ivAnim.setVisibility(0);
                            CarBuyDialog.this.ivAnim.setVideoItem(sVGAVideoEntity);
                            CarBuyDialog.this.ivAnim.startAnimation();
                        }
                    }, true);
                }

                public void onError(Throwable th) {
                    CarBuyDialog.this.loadNetAnimation();
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public /* synthetic */ InputStream lambda$startAnim$1$CarBuyDialog(Boolean bool) throws Exception {
        bool = this.carItemEntity;
        return bool == null ? null : AppUtils.getCarSVGAFileInputStream(bool.id, bool.versionCode);
    }

    private void loadNetAnimation() {
        CarDownloadEntity formatCarDownloadEntity = formatCarDownloadEntity();
        if (formatCarDownloadEntity != null) {
            CarDownLoadManager.getInstance().updateAnimOnlineSingleRes(formatCarDownloadEntity);
            if (this.svgaParser == null) {
                this.svgaParser = new SVGAParser(this.mContext);
            }
            try {
                this.svgaParser.decodeFromURL(new URL(formatCarDownloadEntity.getAnimalUrl()), new SVGAParser$ParseCompletion() {
                    public void onError() {
                    }

                    public void onComplete(SVGAVideoEntity sVGAVideoEntity) {
                        CarBuyDialog.this.ivAnim.setVideoItem(sVGAVideoEntity);
                        CarBuyDialog.this.ivAnim.startAnimation();
                    }
                });
            } catch (MalformedURLException e) {
                e.printStackTrace();
            }
        }
    }

    public OnBuyListener getOnBuyListener() {
        return this.onBuyListener;
    }

    public void setBuyListener(OnBuyListener onBuyListener) {
        this.onBuyListener = onBuyListener;
    }

    private String formatGold(String str) {
        return AppUtils.formatDisplayPrice(str, false);
    }

    private void getUserOver() {
        this.tvCurrentGold.setText(getString(R.string.fq_userover_loading));
        ApiRetrofit.getInstance().getApiService().getQueryBalanceService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<MyAccountEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<MyAccountEntity>(this.mContext) {
            public void accept(MyAccountEntity myAccountEntity) {
                String str = "0";
                String accountBalance = myAccountEntity == null ? str : myAccountEntity.getAccountBalance();
                CarBuyDialog carBuyDialog = CarBuyDialog.this;
                if (myAccountEntity != null) {
                    str = myAccountEntity.getAccountBalance();
                }
                carBuyDialog.userOver = str;
                CarBuyDialog.this.tvCurrentGold.setText(AppUtils.formatDisplayPrice(accountBalance, true));
            }

            public void onError(Throwable th) {
                super.onError(th);
                CarBuyDialog.this.tvCurrentGold.setText(R.string.fq_userover_loading_fail);
            }
        });
    }

    private void goToRecharge() {
        if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            SureCancelDialog.newInstance(getString(R.string.fq_over_insufficient), new -$$Lambda$CarBuyDialog$uC5jOC6wiN0X1JwpyrZAXQLs-Hk()).show(getFragmentManager());
        }
    }

    public /* synthetic */ void lambda$goToRecharge$2$CarBuyDialog(View view) {
        dismiss();
        AppUtils.onRechargeListener(this.mContext);
        LogEventUtils.uploadRechargeClick(getString(R.string.fq_car_buy_recharge_entrance));
    }

    private CarDownloadEntity formatCarDownloadEntity() {
        if (this.carItemEntity == null) {
            return null;
        }
        CarDownloadEntity carDownloadEntity = new CarDownloadEntity();
        CarEntity carEntity = this.carItemEntity;
        carDownloadEntity.id = carEntity.id;
        carDownloadEntity.imgUrl = carEntity.imgUrl;
        carDownloadEntity.name = carEntity.name;
        carDownloadEntity.animalUrl = carEntity.animalUrl;
        return carDownloadEntity;
    }

    public void onDestroy() {
        super.onDestroy();
        SVGAImageView sVGAImageView = this.ivAnim;
        if (sVGAImageView != null) {
            sVGAImageView.stopAnimation(true);
        }
        if (this.svgaParser != null) {
            this.svgaParser = null;
        }
    }
}
