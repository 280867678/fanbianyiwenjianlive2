package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.view.ViewGroup.LayoutParams;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.LogUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.H5WebDataEntity;
import com.slzhibo.library.model.LiveEvaluationEntity;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.ui.view.divider.RVDividerGridItem4;
import com.slzhibo.library.ui.view.widget.Html5WebView;
import com.slzhibo.library.ui.view.widget.rxbinding2.widget.RxTextView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;

public class LiveEndEvaluationDialog extends BaseDialogFragment {
    public static final String CHARGE_TYPE = "chargeType";
    public static final String LIVE_COUNT = "liveCount";
    public static final String LIVE_ID = "liveId";
    public static final String TICKET_PRICE = "ticketPrice";
    public static final String WATCH_DURATION = "watchDuration";
    private final int CONTENT_TYPE_RULE = 2;
    private final int CONTENT_TYPE_SUBMIT = 1;
    private String chargeType;
    private int contentType = 1;
    private EditText etContent;
    private ImageView[] imgs;
    private ImageView ivBack;
    private ImageView ivClose;
    private String liveCount;
    private String liveId;
    private LinearLayout llContentBg;
    private RecyclerAdapter mAdapter;
    private ImageView mImgStar0;
    private ImageView mImgStar1;
    private ImageView mImgStar2;
    private ImageView mImgStar3;
    private ImageView mImgStar4;
    private OnClickListener mImgStarClickListener;
    private RecyclerView mRecycleView;
    private TextView mTvScoreDescription;
    private int maxTextLen = 150;
    private String score = "5";
    private long submitWatchDuration = 0;
    private String ticketPrice = "0";
    private TextView tvDialogTitle;
    private TextView tvOtherComment;
    private TextView tvRuleDesc;
    private TextView tvScoreResult;
    private TextView tvSubmit;
    private TextView tvTicketPrice;
    private TextView tvWatchTime;
    private long watchDuration = 0;
    private long watchStartTimes;
    private Html5WebView webView;

    private class ImgStarClickListener implements OnClickListener {
        private ImgStarClickListener() {
        }

        public void onClick(View view) {
            view = ((Integer) view.getTag()).intValue();
            for (int i = 0; i < LiveEndEvaluationDialog.this.imgs.length; i++) {
                ImageView imageView = LiveEndEvaluationDialog.this.imgs[i];
                if (i <= view) {
                    imageView.setImageResource(R.drawable.fq_ic_pay_score_on);
                } else {
                    imageView.setImageResource(R.drawable.fq_ic_pay_score_off);
                }
            }
            LiveEndEvaluationDialog.this.mAdapter.clearTagList();
            LiveEndEvaluationDialog.this.mAdapter.setNewData(LiveEndEvaluationDialog.this.getDescList(view));
            LiveEndEvaluationDialog.this.mTvScoreDescription.setText(LiveEndEvaluationDialog.this.getScoreDesc(view));
            LiveEndEvaluationDialog.this.score = String.valueOf(view + 1);
        }
    }

    private class RecyclerAdapter extends BaseQuickAdapter<MenuEntity, BaseViewHolder> {
        private List<String> checkPosList = new ArrayList();
        private boolean isTagEnable;
        private List<String> selectTagList = new ArrayList();

        public RecyclerAdapter(int i, boolean z) {
            super(i);
            this.isTagEnable = z;
        }

        protected void convert(BaseViewHolder baseViewHolder, MenuEntity menuEntity) {
            boolean z = this.checkPosList.contains(String.valueOf(baseViewHolder.getAdapterPosition())) && menuEntity.isSelected;
            TextView textView = (TextView) baseViewHolder.getView(R.id.fq_tv_comment);
            textView.setText(menuEntity.menuTitle);
            textView.setSelected(z);
            textView.setEnabled(this.isTagEnable ^ 1);
        }

        public boolean isTagEnable() {
            return this.isTagEnable;
        }

        public void setTagEnable(boolean z) {
            this.isTagEnable = z;
            notifyDataSetChanged();
        }

        public void switchSelectPosition(String str, MenuEntity menuEntity) {
            if (this.checkPosList.contains(str)) {
                this.checkPosList.remove(str);
                this.selectTagList.remove(menuEntity.menuTitle);
                menuEntity.setSelected(false);
            } else {
                if (this.checkPosList.size() == 3) {
                    this.checkPosList.remove(0);
                    this.selectTagList.remove(0);
                    menuEntity.setSelected(false);
                }
                this.checkPosList.add(str);
                this.selectTagList.add(menuEntity.menuTitle);
                menuEntity.setSelected(true);
            }
            notifyDataSetChanged();
        }

        public List<String> getSelectTagList() {
            return this.selectTagList;
        }

        public void clearTagList() {
            this.checkPosList.clear();
            this.selectTagList.clear();
        }

        public void setNewDataList(List<MenuEntity> list) {
            if (list == null) {
                return;
            }
            if (!list.isEmpty()) {
                for (int i = 0; i < list.size(); i++) {
                    if (((MenuEntity) list.get(i)).isSelected) {
                        this.checkPosList.add(String.valueOf(i));
                        this.selectTagList.add(((MenuEntity) list.get(i)).menuTitle);
                    }
                }
                setNewData(list);
            }
        }
    }

    public boolean getCancelOutside() {
        return true;
    }

    public double getWidthScale() {
        return 0.8d;
    }

    public static LiveEndEvaluationDialog newInstance(String str, String str2, String str3, long j, String str4) {
        Bundle bundle = new Bundle();
        Fragment liveEndEvaluationDialog = new LiveEndEvaluationDialog();
        bundle.putString("liveId", str);
        bundle.putString("liveCount", str2);
        bundle.putString(CHARGE_TYPE, str3);
        bundle.putLong(WATCH_DURATION, j);
        bundle.putString(TICKET_PRICE, str4);
        liveEndEvaluationDialog.setArguments(bundle);
        return liveEndEvaluationDialog;
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.liveId = bundle.getString("liveId");
        this.liveCount = bundle.getString("liveCount");
        this.chargeType = bundle.getString(CHARGE_TYPE);
        this.ticketPrice = bundle.getString(TICKET_PRICE);
        this.watchStartTimes = bundle.getLong(WATCH_DURATION, 0);
    }

    public int getLayoutRes() {
        return R.layout.fq_dialog_live_end_evaluation;
    }

    public void initView(View view) {
        this.llContentBg = (LinearLayout) view.findViewById(R.id.ll_content_bg);
        this.mTvScoreDescription = (TextView) view.findViewById(R.id.fq_text_score_description);
        this.tvWatchTime = (TextView) view.findViewById(R.id.tv_watch_time);
        this.tvTicketPrice = (TextView) view.findViewById(R.id.tv_ticket_price);
        this.tvOtherComment = (TextView) view.findViewById(R.id.tv_other_comment);
        this.mRecycleView = (RecyclerView) view.findViewById(R.id.fq_rv_comment);
        this.tvScoreResult = (TextView) view.findViewById(R.id.tv_score_result);
        this.tvSubmit = (TextView) view.findViewById(R.id.tv_submit);
        this.tvDialogTitle = (TextView) view.findViewById(R.id.tv_dialog_title);
        this.mImgStar0 = (ImageView) view.findViewById(R.id.fq_img_star_0);
        this.mImgStar1 = (ImageView) view.findViewById(R.id.fq_img_star_1);
        this.mImgStar2 = (ImageView) view.findViewById(R.id.fq_img_star_2);
        this.mImgStar3 = (ImageView) view.findViewById(R.id.fq_img_star_3);
        this.mImgStar4 = (ImageView) view.findViewById(R.id.fq_img_star_4);
        this.ivBack = (ImageView) view.findViewById(R.id.iv_back);
        this.ivClose = (ImageView) view.findViewById(R.id.iv_close);
        this.etContent = (EditText) view.findViewById(R.id.et_content);
        this.tvRuleDesc = (TextView) view.findViewById(R.id.tv_rule_desc);
        this.webView = (Html5WebView) view.findViewById(R.id.web_view);
        this.imgs = new ImageView[]{this.mImgStar0, this.mImgStar1, this.mImgStar2, this.mImgStar3, this.mImgStar4};
        this.mImgStarClickListener = new ImgStarClickListener();
        view = null;
        while (true) {
            ImageView[] imageViewArr = this.imgs;
            if (view < imageViewArr.length) {
                ImageView imageView = imageViewArr[view];
                imageView.setTag(Integer.valueOf(view));
                imageView.setOnClickListener(this.mImgStarClickListener);
                view++;
            } else {
                initAdapter();
                this.webView.getSettings().setLoadWithOverviewMode(false);
                this.webView.getSettings().setUseWideViewPort(false);
                this.llContentBg.post(new Runnable() {
                    public void run() {
                        int measuredHeight = LiveEndEvaluationDialog.this.llContentBg.getMeasuredHeight();
                        if (measuredHeight > 0) {
                            LayoutParams layoutParams = LiveEndEvaluationDialog.this.webView.getLayoutParams();
                            layoutParams.height = measuredHeight;
                            LiveEndEvaluationDialog.this.webView.setLayoutParams(layoutParams);
                        }
                    }
                });
                showContentView(1);
                sendLiveEvaluationRequest();
                sendDescRequest();
                return;
            }
        }
    }

    public void onResume() {
        super.onResume();
        this.tvWatchTime.setText(formatWatchTime());
        this.tvTicketPrice.setText(AppUtils.formatMoneyUnitStr(this.mContext, this.ticketPrice, true));
        this.tvOtherComment.setText(this.mContext.getString(R.string.fq_text_other_comment, new Object[]{String.valueOf(this.maxTextLen)}));
    }

    protected void initListener(View view) {
        super.initListener(view);
        this.mAdapter.setOnItemClickListener(new OnItemClickListener() {
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                MenuEntity menuEntity = (MenuEntity) baseQuickAdapter.getItem(i);
                if (menuEntity != null) {
                    LiveEndEvaluationDialog.this.mAdapter.switchSelectPosition(String.valueOf(i), menuEntity);
                }
            }
        });
        this.ivClose.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                LiveEndEvaluationDialog.this.dismiss();
            }
        });
        this.tvSubmit.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                LiveEndEvaluationDialog.this.sendRequest();
            }
        });
        RxTextView.textChanges(this.etContent).map(new Function<CharSequence, Integer>() {
            public Integer apply(CharSequence charSequence) throws Exception {
                return Integer.valueOf(charSequence.length());
            }
        }).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Integer>() {
            public void accept(Integer num) {
                int access$500 = LiveEndEvaluationDialog.this.maxTextLen - num.intValue();
                LiveEndEvaluationDialog.this.tvOtherComment.setText(LiveEndEvaluationDialog.this.mContext.getString(R.string.fq_text_other_comment, new Object[]{String.valueOf(access$500)}));
            }
        });
        this.tvRuleDesc.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                LiveEndEvaluationDialog.this.showContentView(2);
            }
        });
        this.ivBack.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                LiveEndEvaluationDialog.this.showContentView(1);
            }
        });
    }

    private void initAdapter() {
        ((DefaultItemAnimator) this.mRecycleView.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mRecycleView.setLayoutManager(new GridLayoutManager(this.mContext, 4));
        this.mAdapter = new RecyclerAdapter(R.layout.fq_item_comment, false);
        this.mRecycleView.addItemDecoration(new RVDividerGridItem4(this.mContext, 17170445));
        this.mRecycleView.setAdapter(this.mAdapter);
    }

    private void showContentView(int i) {
        int i2 = 0;
        this.llContentBg.setVisibility(i == 1 ? 0 : 4);
        this.tvRuleDesc.setVisibility(i == 1 ? 0 : 4);
        this.ivClose.setVisibility(i == 1 ? 0 : 4);
        this.webView.setVisibility(i == 2 ? 0 : 4);
        ImageView imageView = this.ivBack;
        if (i != 2) {
            i2 = 4;
        }
        imageView.setVisibility(i2);
        this.tvDialogTitle.setText(i == 1 ? R.string.fq_pay_live_score_title : R.string.fq_week_star_rule_desc);
    }

    private String formatWatchTime() {
        long currentTimeMillis = System.currentTimeMillis();
        long j = this.watchStartTimes;
        this.watchDuration = currentTimeMillis - j;
        if (j > 0) {
            j = this.watchDuration;
            if (j > 0) {
                this.submitWatchDuration = j / 1000;
                return DateUtils.millisecond2TimeMinute(j);
            }
        }
        return "00'00'";
    }

    private List<MenuEntity> getDescList(int i) {
        if (i == 0) {
            return formatList(this.mContext.getResources().getStringArray(R.array.fq_live_end_score_1_tips));
        }
        if (i == 1) {
            return formatList(this.mContext.getResources().getStringArray(R.array.fq_live_end_score_2_tips));
        }
        if (i == 2) {
            return formatList(this.mContext.getResources().getStringArray(R.array.fq_live_end_score_3_tips));
        }
        if (i == 3) {
            return formatList(this.mContext.getResources().getStringArray(R.array.fq_live_end_score_4_tips));
        }
        if (i != 4) {
            return formatList(this.mContext.getResources().getStringArray(R.array.fq_live_end_score_5_tips));
        }
        return formatList(this.mContext.getResources().getStringArray(R.array.fq_live_end_score_5_tips));
    }

    private List<MenuEntity> formatList(String[] strArr) {
        List<MenuEntity> arrayList = new ArrayList();
        for (String str : strArr) {
            MenuEntity menuEntity = new MenuEntity();
            menuEntity.menuTitle = str;
            menuEntity.isSelected = false;
            arrayList.add(menuEntity);
        }
        return arrayList;
    }

    private List<MenuEntity> formatSelectDescList(int i, String str) {
        if (i == 0) {
            return formatList(this.mContext.getResources().getStringArray(R.array.fq_live_end_score_1_tips), str);
        }
        if (i == 1) {
            return formatList(this.mContext.getResources().getStringArray(R.array.fq_live_end_score_2_tips), str);
        }
        if (i == 2) {
            return formatList(this.mContext.getResources().getStringArray(R.array.fq_live_end_score_3_tips), str);
        }
        if (i == 3) {
            return formatList(this.mContext.getResources().getStringArray(R.array.fq_live_end_score_4_tips), str);
        }
        if (i != 4) {
            return formatList(this.mContext.getResources().getStringArray(R.array.fq_live_end_score_5_tips), str);
        }
        return formatList(this.mContext.getResources().getStringArray(R.array.fq_live_end_score_5_tips), str);
    }

    private List<MenuEntity> formatList(String[] strArr, String str) {
        List<MenuEntity> arrayList = new ArrayList();
        for (CharSequence charSequence : strArr) {
            MenuEntity menuEntity = new MenuEntity();
            menuEntity.menuTitle = charSequence;
            boolean z = !TextUtils.isEmpty(str) && str.contains(charSequence);
            menuEntity.isSelected = z;
            arrayList.add(menuEntity);
        }
        return arrayList;
    }

    private String getScoreDesc(int i) {
        return this.mContext.getResources().getStringArray(R.array.fq_live_end_score_menu)[i];
    }

    private List<String> getTagList() {
        return this.mAdapter.getSelectTagList();
    }

    private void sendRequest() {
        String trim = this.etContent.getText().toString().trim();
        List tagList = getTagList();
        LogUtils.json(tagList);
        ApiRetrofit.getInstance().getApiService().getLiveEndEvaluationService(new RequestParams().getLiveEndEvaluationParams(this.liveId, this.liveCount, this.chargeType, this.submitWatchDuration, this.score, trim, tagList)).map(new ServerResultFunction<Object>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<Object>(this.mContext) {
            public void accept(Object obj) {
                LiveEndEvaluationDialog.this.showToast(R.string.fq_submit_suc);
                LiveEndEvaluationDialog.this.onSubmitInfo(true);
                LiveEndEvaluationDialog.this.dismiss();
            }

            public void onError(Throwable th) {
                super.onError(th);
                LiveEndEvaluationDialog.this.dismiss();
            }
        });
    }

    private void sendLiveEvaluationRequest() {
        ApiRetrofit.getInstance().getApiService().getLiveEvaluationService(new RequestParams().getTicketRoomBaseInfoParams(this.liveId, this.liveCount)).map(new ServerResultFunction<LiveEvaluationEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<LiveEvaluationEntity>(this.mContext) {
            public void accept(LiveEvaluationEntity liveEvaluationEntity) {
                if (liveEvaluationEntity == null || TextUtils.isEmpty(liveEvaluationEntity.score)) {
                    LiveEndEvaluationDialog.this.mAdapter.setNewData(LiveEndEvaluationDialog.this.getDescList(4));
                    LiveEndEvaluationDialog.this.mTvScoreDescription.setText(LiveEndEvaluationDialog.this.getScoreDesc(4));
                    return;
                }
                int string2int = NumberUtils.string2int(liveEvaluationEntity.score, 5) - 1;
                LiveEndEvaluationDialog.this.mAdapter.setNewDataList(LiveEndEvaluationDialog.this.formatSelectDescList(string2int, liveEvaluationEntity.tags));
                LiveEndEvaluationDialog.this.mTvScoreDescription.setText(LiveEndEvaluationDialog.this.getScoreDesc(string2int));
                for (int i = 0; i < LiveEndEvaluationDialog.this.imgs.length; i++) {
                    ImageView imageView = LiveEndEvaluationDialog.this.imgs[i];
                    if (i <= string2int) {
                        imageView.setImageResource(R.drawable.fq_ic_pay_score_on);
                    } else {
                        imageView.setImageResource(R.drawable.fq_ic_pay_score_off);
                    }
                }
                LiveEndEvaluationDialog.this.etContent.setText(liveEvaluationEntity.evaluationContent);
                LiveEndEvaluationDialog.this.onSubmitInfo(true);
            }

            public void onError(Throwable th) {
                super.onError(th);
                LiveEndEvaluationDialog.this.mAdapter.setNewData(LiveEndEvaluationDialog.this.getDescList(4));
                LiveEndEvaluationDialog.this.mTvScoreDescription.setText(LiveEndEvaluationDialog.this.getScoreDesc(4));
            }
        });
    }

    private void onSubmitInfo(boolean z) {
        float f;
        this.tvScoreResult.setText(z ? R.string.fq_pay_score_result : R.string.fq_text_rate_this_live);
        int i = 0;
        int i2 = 0;
        while (true) {
            ImageView[] imageViewArr = this.imgs;
            f = 1.0f;
            if (i2 >= imageViewArr.length) {
                break;
            }
            ImageView imageView = imageViewArr[i2];
            if (z) {
                f = 0.4f;
            }
            imageView.setAlpha(f);
            imageView.setEnabled(z ^ 1);
            i2++;
        }
        this.mTvScoreDescription.setAlpha(z ? 0.4f : 1.0f);
        this.tvSubmit.setEnabled(z ^ 1);
        this.tvSubmit.setText(z ? R.string.fq_pay_submit_yes : R.string.fq_pay_anonymous_submit);
        EditText editText = this.etContent;
        if (!z) {
            i = R.drawable.fq_shape_anchor_pay_et_bg;
        }
        editText.setBackgroundResource(i);
        this.etContent.setEnabled(z ^ 1);
        ViewGroup viewGroup = this.mRecycleView;
        if (z) {
            f = 0.4f;
        }
        viewGroup.setAlpha(f);
        this.mRecycleView.setEnabled(z ^ 1);
        this.mAdapter.setTagEnable(z);
    }

    private void sendDescRequest() {
        ApiRetrofit.getInstance().getApiService().getAppParamConfigService(new RequestParams().getCodeParams(ConstantUtils.APP_PARAM_PAY_LIVE)).map(new ServerResultFunction<H5WebDataEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<H5WebDataEntity>(this.mContext) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
            }

            public void accept(H5WebDataEntity h5WebDataEntity) {
                if (h5WebDataEntity != null) {
                    LiveEndEvaluationDialog.this.webView.loadDataWithUrl(h5WebDataEntity.value);
                }
            }

            public void onError(Throwable th) {
                super.onError(th);
            }
        });
    }
}
