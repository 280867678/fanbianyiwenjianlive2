package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.blankj.utilcode.util.ScreenUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.LYModelDataEntity;
import com.slzhibo.library.model.LYModelDataEntity.Data;
import com.slzhibo.library.ui.interfaces.OnLYDeviceCallback;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.Flowable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Subscription;

public class LYControlWindowView extends RelativeLayout {
    private float borderXLeft;
    private float borderXRight;
    private float borderYBottom;
    private float borderYTop;
    private OnLYDeviceCallback callback;
    private CompositeDisposable compositeDisposable;
    private long countdownSecond;
    private int lastX;
    private int lastY;
    private String liveId;
    private Context mContext;
    private Disposable mCountdownDisposable;
    private List<Data> modelDataList;
    private final int offest;
    private TextView tvFreeModelSend;
    private TextView tvMode_1;
    private TextView tvMode_2;
    private TextView tvMode_3;
    private TextView tvModelCustom;

    public LYControlWindowView(Context context) {
        this(context, null);
    }

    public LYControlWindowView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LYControlWindowView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.offest = 5;
        this.countdownSecond = 300;
        initView(context);
    }

    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.borderYBottom = (float) (ScreenUtils.getScreenHeight() - i2);
        this.borderYTop = 0.0f;
        this.borderXLeft = 0.0f;
        this.borderXRight = (float) (ScreenUtils.getAppScreenWidth() - i);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        motionEvent = motionEvent.getAction();
        if (motionEvent != null) {
            if (motionEvent != 1) {
                if (motionEvent == 2) {
                    x -= this.lastX;
                    y -= this.lastY;
                    motionEvent = getY();
                    float f = this.borderYBottom;
                    if (motionEvent < f || y <= 0) {
                        motionEvent = getY();
                        f = this.borderYTop;
                        if (motionEvent > f || y >= 0) {
                            setY(getY() + ((float) y));
                        } else {
                            setY(f);
                        }
                    } else {
                        setY(f);
                    }
                    motionEvent = getX();
                    float f2 = this.borderXRight;
                    if (motionEvent < f2 || x <= 0) {
                        motionEvent = getX();
                        f2 = this.borderXLeft;
                        if (motionEvent > f2 || x >= 0) {
                            setX(getX() + ((float) x));
                        } else {
                            setX(f2);
                        }
                    } else {
                        setX(f2);
                    }
                } else if (motionEvent != 3) {
                }
            }
            getParent().requestDisallowInterceptTouchEvent(false);
        } else {
            getParent().requestDisallowInterceptTouchEvent(true);
            this.lastX = x;
            this.lastY = y;
        }
        return true;
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        motionEvent = motionEvent.getAction();
        boolean z = false;
        if (!(motionEvent == null || motionEvent == 1)) {
            if (motionEvent == 2) {
                int i = y - this.lastY;
                if (Math.abs(x - this.lastX) > 5 || Math.abs(i) > 5) {
                    z = true;
                }
            }
        }
        this.lastX = x;
        this.lastY = y;
        return z;
    }

    private void initView(Context context) {
        RelativeLayout.inflate(context, R.layout.fq_layout_ly_telecontrol_window_view, this);
        this.mContext = context;
        this.tvMode_1 = (TextView) findViewById(R.id.tv_window_model_1);
        this.tvMode_2 = (TextView) findViewById(R.id.tv_window_model_2);
        this.tvMode_3 = (TextView) findViewById(R.id.tv_window_model_3);
        this.tvModelCustom = (TextView) findViewById(R.id.tv_window_model_custom);
        this.tvFreeModelSend = (TextView) findViewById(R.id.tv_free_model_send);
        this.compositeDisposable = new CompositeDisposable();
        this.tvMode_1.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (LYControlWindowView.this.callback != null) {
                    LYControlWindowView.this.callback.onModelSelectedCallback(0, LYControlWindowView.this.getModelDataItem(0));
                }
            }
        });
        this.tvMode_2.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (LYControlWindowView.this.callback != null) {
                    LYControlWindowView.this.callback.onModelSelectedCallback(1, LYControlWindowView.this.getModelDataItem(1));
                }
            }
        });
        this.tvMode_3.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (LYControlWindowView.this.callback != null) {
                    LYControlWindowView.this.callback.onModelSelectedCallback(2, LYControlWindowView.this.getModelDataItem(2));
                }
            }
        });
        this.tvFreeModelSend.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (LYControlWindowView.this.callback != null) {
                    LYControlWindowView.this.callback.onModelSelectedCallback(5, null);
                }
            }
        });
        this.tvModelCustom.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (LYControlWindowView.this.callback != null) {
                    LYControlWindowView.this.setVisibility(4);
                    LYControlWindowView.this.callback.onModelSelectedCallback(-2, null);
                }
            }
        });
        findViewById(R.id.iv_show_model_dialog).setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (LYControlWindowView.this.callback != null) {
                    LYControlWindowView.this.setVisibility(4);
                    LYControlWindowView.this.callback.onShowModelDataDialog();
                }
            }
        });
        findViewById(R.id.iv_close).setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                LYControlWindowView.this.setVisibility(4);
                if (LYControlWindowView.this.callback != null) {
                    LYControlWindowView.this.callback.onClose();
                }
            }
        });
    }

    public void setCallback(OnLYDeviceCallback onLYDeviceCallback) {
        this.callback = onLYDeviceCallback;
    }

    public void onReleaseData() {
        setVisibility(4);
        clearCompositeDisposable();
        List list = this.modelDataList;
        if (list != null) {
            list.clear();
        }
    }

    public void updateModelData(String str) {
        this.liveId = str;
        sendModelDataRequest();
    }

    private void sendModelDataRequest() {
        ApiRetrofit.getInstance().getApiService().modelDataListService(new RequestParams().getLiveId(this.liveId)).map(new ServerResultFunction<LYModelDataEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<LYModelDataEntity>(this.mContext) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                LYControlWindowView.this.compositeDisposableAdd(disposable);
            }

            public void accept(LYModelDataEntity lYModelDataEntity) {
                LYControlWindowView.this.modelDataList = lYModelDataEntity.modelData;
                LYControlWindowView.this.tvMode_1.setText(LYControlWindowView.this.getModelTypeTitle(0));
                LYControlWindowView.this.tvMode_2.setText(LYControlWindowView.this.getModelTypeTitle(1));
                LYControlWindowView.this.tvMode_3.setText(LYControlWindowView.this.getModelTypeTitle(2));
                if (LYControlWindowView.this.modelDataList == null) {
                    LYControlWindowView.this.tvMode_1.setVisibility(8);
                    LYControlWindowView.this.tvMode_2.setVisibility(8);
                    LYControlWindowView.this.tvMode_3.setVisibility(8);
                } else if (LYControlWindowView.this.modelDataList.size() >= 3) {
                    LYControlWindowView.this.tvMode_1.setVisibility(0);
                    LYControlWindowView.this.tvMode_2.setVisibility(0);
                    LYControlWindowView.this.tvMode_3.setVisibility(0);
                } else if (LYControlWindowView.this.modelDataList.size() >= 2) {
                    LYControlWindowView.this.tvMode_1.setVisibility(0);
                    LYControlWindowView.this.tvMode_2.setVisibility(0);
                    LYControlWindowView.this.tvMode_3.setVisibility(8);
                } else if (LYControlWindowView.this.modelDataList.size() >= 1) {
                    LYControlWindowView.this.tvMode_1.setVisibility(0);
                    LYControlWindowView.this.tvMode_2.setVisibility(8);
                    LYControlWindowView.this.tvMode_3.setVisibility(8);
                } else {
                    LYControlWindowView.this.tvMode_1.setVisibility(8);
                    LYControlWindowView.this.tvMode_2.setVisibility(8);
                    LYControlWindowView.this.tvMode_3.setVisibility(8);
                }
                LYControlWindowView.this.tvModelCustom.setVisibility(0);
            }
        });
    }

    private com.slzhibo.library.model.LYModelDataEntity.Data getModelDataItem(int r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = r2.modelDataList;
        r1 = 0;
        if (r0 == 0) goto L_0x0015;
    L_0x0005:
        r0 = r0.isEmpty();
        if (r0 == 0) goto L_0x000c;
    L_0x000b:
        goto L_0x0015;
    L_0x000c:
        r0 = r2.modelDataList;	 Catch:{ Exception -> 0x0015 }
        r3 = r0.get(r3);	 Catch:{ Exception -> 0x0015 }
        r3 = (com.slzhibo.library.model.LYModelDataEntity.Data) r3;	 Catch:{ Exception -> 0x0015 }
        return r3;
    L_0x0015:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.custom.LYControlWindowView.getModelDataItem(int):com.slzhibo.library.model.LYModelDataEntity$Data");
    }

    private String getModelTypeTitle(int i) {
        Data modelDataItem = getModelDataItem(i);
        if (modelDataItem != null) {
            return StringUtils.formatStrLen(modelDataItem.name, 4);
        }
        if (i == 0) {
            return this.mContext.getString(R.string.fq_ly_mode_1);
        }
        if (i == 1) {
            return this.mContext.getString(R.string.fq_ly_mode_2);
        }
        if (i != 2) {
            return this.mContext.getString(R.string.fq_ly_mode_1);
        }
        return this.mContext.getString(R.string.fq_ly_mode_3);
    }

    public void startCountdown() {
        if (SysConfigInfoManager.getInstance().isEnableBluetoothTease()) {
            this.tvFreeModelSend.setVisibility(0);
            if (this.countdownSecond > 0) {
                countdownDispose();
                this.mCountdownDisposable = Flowable.intervalRange(0, this.countdownSecond + 1, 0, 1, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).doOnSubscribe(new Consumer<Subscription>() {
                    public void accept(Subscription subscription) throws Exception {
                        LYControlWindowView.this.tvFreeModelSend.setEnabled(false);
                        LYControlWindowView.this.tvFreeModelSend.setText(LYControlWindowView.this.mContext.getString(R.string.fq_ly_free_mode_send, new Object[]{String.valueOf(LYControlWindowView.this.countdownSecond)}));
                    }
                }).doOnNext(new Consumer<Long>() {
                    public void accept(Long l) throws Exception {
                        long access$1000 = LYControlWindowView.this.countdownSecond - l.longValue();
                        LYControlWindowView.this.tvFreeModelSend.setText(LYControlWindowView.this.mContext.getString(R.string.fq_ly_free_mode_send, new Object[]{String.valueOf(access$1000)}));
                    }
                }).doOnComplete(new Action() {
                    public void run() throws Exception {
                        LYControlWindowView.this.tvFreeModelSend.setEnabled(true);
                        LYControlWindowView.this.tvFreeModelSend.setText(R.string.fq_ly_free_mode_send_start);
                        if (LYControlWindowView.this.callback != null) {
                            LYControlWindowView.this.callback.onFreeCountdownCompleteCallback();
                        }
                    }
                }).subscribe();
                compositeDisposableAdd(this.mCountdownDisposable);
                return;
            }
            return;
        }
        this.tvFreeModelSend.setVisibility(4);
    }

    private void countdownDispose() {
        Disposable disposable = this.mCountdownDisposable;
        if (disposable != null && !disposable.isDisposed()) {
            this.mCountdownDisposable.dispose();
        }
    }

    private void clearCompositeDisposable() {
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
    }

    private void compositeDisposableAdd(Disposable disposable) {
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        if (compositeDisposable != null) {
            compositeDisposable.add(disposable);
        }
    }
}
