package com.slzhibo.library.ui.view.dialog;

import android.content.Context;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ItemDecoration;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.blankj.utilcode.util.ConvertUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.download.GiftDownLoadManager;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.model.H5WebDataEntity;
import com.slzhibo.library.model.QMInteractTaskConfigEntity;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.ui.adapter.HdGiftSelectAdapter;
import com.slzhibo.library.ui.adapter.QMInteractRecordAdapter;
import com.slzhibo.library.ui.adapter.QMTagAdapter;
import com.slzhibo.library.ui.interfaces.OnQMInteractCallback;
import com.slzhibo.library.ui.view.dialog.SpinnerDialog.OnSpinnerItemClickListener;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.ui.view.divider.RVDividerGiftAdapter;
import com.slzhibo.library.ui.view.divider.RVDividerLinear;
import com.slzhibo.library.ui.view.emptyview.QMTaskListEmptyView;
import com.slzhibo.library.ui.view.headview.QMHdRecordHeadView;
import com.slzhibo.library.ui.view.widget.Html5WebView;
import com.slzhibo.library.ui.view.widget.flexbox.FlexboxItemDecoration;
import com.slzhibo.library.ui.view.widget.flexbox.FlexboxLayoutManager;
import com.slzhibo.library.ui.view.widget.rxbinding2.widget.RxTextView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.EmojiFilter;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.RxViewUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.transformations.RoundedCornersTransformation.CornerType;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class QMInteractUserDialog extends BaseDialogFragment {
    private final int CONTENT_TYPE_DESC = 4;
    private final int CONTENT_TYPE_GIFT = 2;
    private final int CONTENT_TYPE_RECORD = 3;
    private final int CONTENT_TYPE_TASK = 1;
    private String anchorId;
    private int contentType = 1;
    private EditText etGiftNum;
    private EditText etTaskName;
    private View flTaskTagEmpty;
    private String giftMarkId;
    private String giftNum;
    private String giftPrice;
    private HdGiftSelectAdapter giftSelectAdapter;
    private ImageView ivBack;
    private ImageView ivDialogBg;
    private ImageView ivGiftRight;
    private ImageView ivTaskTagEmpty;
    private String liveId;
    private View llTabRecordBg;
    private LinearLayout llTagSelectBg;
    private View llTaskSendBg;
    private long lowestGiftPrice = 600;
    private SpinnerDialog moreSpinnerDialog;
    private OnQMInteractCallback onQMInteractCallback;
    private QMInteractRecordAdapter qmInteractRecordAdapter;
    private QMTagAdapter qmRecommendTagAdapter;
    private View rlTaskTagBg;
    private RecyclerView rvGiftList;
    private RecyclerView rvRecordList;
    private RecyclerView rvTaskTagList;
    private String taskName;
    private TextView tvGiftName;
    private TextView tvGiftPriceTips;
    private TextView tvNowPractice;
    private TextView tvSendInvitation;
    private TextView tvTabTitle;
    private TextView tvTaskChange;
    private TextView tvTaskName;
    private Html5WebView webView;

    public double getWidthScale() {
        return 0.8d;
    }

    public static QMInteractUserDialog newInstance(String str, String str2, OnQMInteractCallback onQMInteractCallback) {
        Bundle bundle = new Bundle();
        bundle.putString(ConstantUtils.RESULT_ID, str);
        bundle.putString(ConstantUtils.RESULT_ITEM, str2);
        str = new QMInteractUserDialog();
        str.setArguments(bundle);
        str.setOnQMInteractCallback(onQMInteractCallback);
        return str;
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.liveId = bundle.getString(ConstantUtils.RESULT_ID);
        this.anchorId = bundle.getString(ConstantUtils.RESULT_ITEM);
    }

    protected int getLayoutRes() {
        return R.layout.fq_dialog_qm_interact_user;
    }

    protected void initView(View view) {
        this.ivDialogBg = (ImageView) view.findViewById(R.id.iv_dialog_bg);
        this.llTaskSendBg = view.findViewById(R.id.ll_task_send_bg);
        this.llTabRecordBg = view.findViewById(R.id.ll_tab_record_bg);
        this.etTaskName = (EditText) view.findViewById(R.id.et_task_name);
        this.llTagSelectBg = (LinearLayout) view.findViewById(R.id.ll_tag_select_bg);
        this.tvTaskName = (TextView) view.findViewById(R.id.tv_task_name);
        this.rlTaskTagBg = view.findViewById(R.id.rl_task_tag_bg);
        this.tvTaskChange = (TextView) view.findViewById(R.id.tv_task_change);
        this.rvTaskTagList = (RecyclerView) view.findViewById(R.id.rv_task_tag_list);
        this.flTaskTagEmpty = view.findViewById(R.id.fl_task_tag_empty);
        this.ivTaskTagEmpty = (ImageView) view.findViewById(R.id.iv_task_tag_empty);
        this.tvGiftName = (TextView) view.findViewById(R.id.tv_gift_name);
        this.etGiftNum = (EditText) view.findViewById(R.id.et_gift_num);
        this.ivGiftRight = (ImageView) view.findViewById(R.id.iv_gift_right);
        this.tvGiftPriceTips = (TextView) view.findViewById(R.id.tv_gift_price_tips);
        this.tvSendInvitation = (TextView) view.findViewById(R.id.tv_send_invitation);
        this.tvTabTitle = (TextView) view.findViewById(R.id.tv_tab_title);
        this.rvGiftList = (RecyclerView) view.findViewById(R.id.rv_gift_list);
        this.rvRecordList = (RecyclerView) view.findViewById(R.id.rv_record_list);
        this.tvNowPractice = (TextView) view.findViewById(R.id.tv_now_practice);
        this.webView = (Html5WebView) view.findViewById(R.id.web_view);
        this.ivBack = (ImageView) view.findViewById(R.id.iv_back);
        this.webView.getSettings().setLoadWithOverviewMode(false);
        this.webView.getSettings().setUseWideViewPort(false);
        GlideUtils.loadRoundCornersImage(this.mContext, this.ivDialogBg, R.drawable.fq_ic_qm_dialog_bg, 10, CornerType.ALL);
        GlideUtils.loadRoundCornersImage(this.mContext, this.ivTaskTagEmpty, R.drawable.fq_ic_qm_task_tag_empty, 10, CornerType.ALL);
        showContentView(1);
        initGiftSelectedAdapter();
        initRecommendTagAdapter();
        initRecordListAdapter();
        initMorePopDialog();
        sendGetTaskConfigRequest();
    }

    protected void initListener(View view) {
        super.initListener(view);
        this.ivBack.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                QMInteractUserDialog.this.showContentView(1);
            }
        });
        this.tvNowPractice.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                QMInteractUserDialog.this.showContentView(1);
            }
        });
        view.findViewById(R.id.tv_more).setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (QMInteractUserDialog.this.moreSpinnerDialog != null) {
                    QMInteractUserDialog.this.moreSpinnerDialog.showPopupWindow(view);
                }
            }
        });
        view.findViewById(R.id.iv_dialog_close).setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                QMInteractUserDialog.this.dismiss();
            }
        });
        this.tvGiftName.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                QMInteractUserDialog.this.showContentView(2);
            }
        });
        this.giftSelectAdapter.setOnItemClickListener(new OnItemClickListener() {
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                GiftDownloadItemEntity giftDownloadItemEntity = (GiftDownloadItemEntity) baseQuickAdapter.getItem(i);
                if (giftDownloadItemEntity != null) {
                    QMInteractUserDialog.this.giftSelectAdapter.setCheckItem(i);
                    QMInteractUserDialog.this.giftPrice = giftDownloadItemEntity.price;
                    QMInteractUserDialog.this.giftMarkId = giftDownloadItemEntity.markId;
                    QMInteractUserDialog.this.tvGiftName.setText(QMInteractUserDialog.this.giftSelectAdapter.getGiftTips(giftDownloadItemEntity));
                    QMInteractUserDialog.this.showContentView(1);
                    QMInteractUserDialog.this.ivGiftRight.setVisibility(NumberUtils.mul(NumberUtils.string2Double(QMInteractUserDialog.this.giftPrice), NumberUtils.string2Double(QMInteractUserDialog.this.etGiftNum.getText().toString().trim())) >= ((double) QMInteractUserDialog.this.lowestGiftPrice) ? null : 4);
                }
            }
        });
        RxTextView.textChanges(this.etGiftNum).map(new Function<CharSequence, Boolean>() {
            public Boolean apply(CharSequence charSequence) throws Exception {
                boolean z = false;
                if (!TextUtils.isEmpty(QMInteractUserDialog.this.giftMarkId)) {
                    if (!TextUtils.isEmpty(QMInteractUserDialog.this.giftPrice)) {
                        if (NumberUtils.mul(NumberUtils.string2Double(QMInteractUserDialog.this.giftPrice), NumberUtils.string2Double(charSequence.toString())) >= ((double) QMInteractUserDialog.this.lowestGiftPrice)) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    }
                }
                return Boolean.valueOf(false);
            }
        }).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new Consumer<Boolean>() {
            public void accept(Boolean bool) throws Exception {
                QMInteractUserDialog.this.ivGiftRight.setVisibility(bool.booleanValue() != null ? null : 4);
            }
        });
        RxViewUtils.getInstance().throttleFirst(this.tvSendInvitation, 500, new -$$Lambda$QMInteractUserDialog$0x-RmK25wOJJ6SVoRDfIskIRfi8());
        this.qmRecommendTagAdapter.setOnItemClickListener(new OnItemClickListener() {
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                QMInteractTaskEntity qMInteractTaskEntity = (QMInteractTaskEntity) baseQuickAdapter.getItem(i);
                if (qMInteractTaskEntity != null) {
                    QMInteractUserDialog.this.qmRecommendTagAdapter.setCheckItem(i);
                    QMInteractUserDialog.this.changeSelectTaskTag(qMInteractTaskEntity.taskName);
                }
            }
        });
        view.findViewById(R.id.iv_tag_close).setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                QMInteractUserDialog.this.changeSelectTaskTag(null);
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$QMInteractUserDialog(Object obj) {
        this.taskName = this.etTaskName.getText().toString().trim();
        this.giftNum = this.etGiftNum.getText().toString().trim();
        if (TextUtils.isEmpty(this.taskName) == null && this.taskName.length() >= 2) {
            if (this.taskName.length() <= 15) {
                if (EmojiFilter.containsEmoji(this.taskName) != null) {
                    showToast(R.string.fq_qm_input_emoji_tips);
                    return;
                } else if (TextUtils.isEmpty(this.giftMarkId) != null) {
                    showToast(R.string.fq_qm_select_gift_tips);
                    return;
                } else if (TextUtils.isEmpty(this.giftNum) != null) {
                    showToast(R.string.fq_qm_input_gift_num_tips);
                    return;
                } else if (NumberUtils.string2long(this.giftNum) > 9999) {
                    showToast(R.string.fq_qm_count_empty_tips);
                    return;
                } else if (NumberUtils.mul(NumberUtils.string2Double(this.giftPrice), NumberUtils.string2Double(this.etGiftNum.getText().toString().trim())) < ((double) this.lowestGiftPrice)) {
                    showToast(R.string.fq_qm_conform_lowest_gift_price_tips);
                    return;
                } else {
                    obj = this.onQMInteractCallback;
                    if (obj != null) {
                        obj.onSendInvitationListener(this.taskName, this.giftMarkId, this.giftPrice, this.giftNum);
                    }
                    return;
                }
            }
        }
        showToast(R.string.fq_qm_task_empty_tips_2_hint);
    }

    public OnQMInteractCallback getOnQMInteractCallback() {
        return this.onQMInteractCallback;
    }

    public void setOnQMInteractCallback(OnQMInteractCallback onQMInteractCallback) {
        this.onQMInteractCallback = onQMInteractCallback;
    }

    private void showContentView(int i) {
        int i2;
        TextView textView;
        this.contentType = i;
        int i3 = 0;
        this.llTaskSendBg.setVisibility(i == 1 ? 0 : 4);
        View view = this.llTabRecordBg;
        if (!(i == 2 || i == 3)) {
            if (i != 4) {
                i2 = 4;
                view.setVisibility(i2);
                this.rvGiftList.setVisibility(i != 2 ? 0 : 4);
                this.rvRecordList.setVisibility(i != 3 ? 0 : 4);
                this.webView.setVisibility(i != 4 ? 0 : 4);
                textView = this.tvNowPractice;
                if (i != 4) {
                    if (i == 3) {
                        i3 = 4;
                    }
                }
                textView.setVisibility(i3);
                if (this.llTabRecordBg.getVisibility() == 0) {
                    this.tvTabTitle.setText(getTabTitle());
                }
                if (i == 1) {
                    i = this.moreSpinnerDialog;
                    if (i != 0) {
                        i.setSpinnerItemSelected(-1);
                    }
                }
            }
        }
        i2 = 0;
        view.setVisibility(i2);
        if (i != 2) {
        }
        this.rvGiftList.setVisibility(i != 2 ? 0 : 4);
        if (i != 3) {
        }
        this.rvRecordList.setVisibility(i != 3 ? 0 : 4);
        if (i != 4) {
        }
        this.webView.setVisibility(i != 4 ? 0 : 4);
        textView = this.tvNowPractice;
        if (i != 4) {
            if (i == 3) {
                i3 = 4;
            }
        }
        textView.setVisibility(i3);
        if (this.llTabRecordBg.getVisibility() == 0) {
            this.tvTabTitle.setText(getTabTitle());
        }
        if (i == 1) {
            i = this.moreSpinnerDialog;
            if (i != 0) {
                i.setSpinnerItemSelected(-1);
            }
        }
    }

    private String getTabTitle() {
        int i = this.contentType;
        if (i == 2) {
            this.ivBack.setImageResource(R.drawable.fq_ic_qm_back_red);
            this.tvTabTitle.setTextColor(ContextCompat.getColor(this.mContext, R.color.fq_qm_primary));
            return this.mContext.getString(R.string.fq_qm_add_gift_title);
        } else if (i == 3) {
            this.ivBack.setImageResource(R.drawable.fq_ic_achieve_back_black);
            this.tvTabTitle.setTextColor(ContextCompat.getColor(this.mContext, R.color.fq_text_black));
            return this.mContext.getString(R.string.fq_qm_hd_record_title);
        } else if (i != 4) {
            this.ivBack.setImageResource(R.drawable.fq_ic_achieve_back_black);
            this.tvTabTitle.setTextColor(ContextCompat.getColor(this.mContext, R.color.fq_text_black));
            return "";
        } else {
            this.ivBack.setImageResource(R.drawable.fq_ic_achieve_back_black);
            this.tvTabTitle.setTextColor(ContextCompat.getColor(this.mContext, R.color.fq_text_black));
            return this.mContext.getString(R.string.fq_qm_play_desc_title);
        }
    }

    private void initMorePopDialog() {
        this.moreSpinnerDialog = new SpinnerDialog((Fragment) this, Arrays.asList(this.mContext.getResources().getStringArray(R.array.fq_qm_more_menu)));
        this.moreSpinnerDialog.setBackground(0);
        this.moreSpinnerDialog.setWidth(ConvertUtils.dp2px(86.0f));
        this.moreSpinnerDialog.setOnSpinnerItemClickListener(new OnSpinnerItemClickListener() {
            public void onItemClick(String str, int i) {
                if (i == 0) {
                    QMInteractUserDialog.this.showContentView(4);
                    QMInteractUserDialog.this.sendDescRequest();
                } else if (i == 1) {
                    QMInteractUserDialog.this.showContentView(3);
                    QMInteractUserDialog.this.sendHDRecordRequest();
                }
            }
        });
    }

    private void initGiftSelectedAdapter() {
        this.giftSelectAdapter = new HdGiftSelectAdapter(R.layout.fq_item_grid_hd_gift_select, true);
        LayoutManager gridLayoutManager = new GridLayoutManager(this.mContext, 4);
        ItemDecoration rVDividerGiftAdapter = new RVDividerGiftAdapter(this.mContext, R.color.fq_qm_primary_light);
        this.rvGiftList.setAdapter(this.giftSelectAdapter);
        this.rvGiftList.setLayoutManager(gridLayoutManager);
        this.rvGiftList.addItemDecoration(rVDividerGiftAdapter);
        this.giftSelectAdapter.bindToRecyclerView(this.rvGiftList);
        sendGiftRequest(false);
    }

    private void initRecordListAdapter() {
        ((DefaultItemAnimator) this.rvRecordList.getItemAnimator()).setSupportsChangeAnimations(false);
        this.rvRecordList.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.rvRecordList.addItemDecoration(new RVDividerLinear(this.mContext, R.color.fq_colorWhite, 15.0f));
        this.qmInteractRecordAdapter = new QMInteractRecordAdapter(R.layout.fq_item_list_qm_hd_record);
        this.rvRecordList.setAdapter(this.qmInteractRecordAdapter);
        this.qmInteractRecordAdapter.bindToRecyclerView(this.rvRecordList);
        this.qmInteractRecordAdapter.addHeaderView(new QMHdRecordHeadView(this.mContext));
        this.qmInteractRecordAdapter.setEmptyView(new QMTaskListEmptyView(this.mContext, 58));
    }

    private void initRecommendTagAdapter() {
        ((DefaultItemAnimator) this.rvTaskTagList.getItemAnimator()).setSupportsChangeAnimations(false);
        LayoutManager flexboxLayoutManager = new FlexboxLayoutManager(this.mContext);
        flexboxLayoutManager.setFlexDirection(0);
        flexboxLayoutManager.setFlexWrap(1);
        flexboxLayoutManager.setJustifyContent(0);
        flexboxLayoutManager.setAlignItems(4);
        new FlexboxItemDecoration(this.mContext).setDrawable(ContextCompat.getDrawable(this.mContext, R.drawable.fq_qm_list_item_divider));
        this.rvTaskTagList.setLayoutManager(flexboxLayoutManager);
        this.qmRecommendTagAdapter = new QMTagAdapter(R.layout.fq_item_list_qm_recommend_tag);
        this.rvTaskTagList.setAdapter(this.qmRecommendTagAdapter);
        this.qmRecommendTagAdapter.bindToRecyclerView(this.rvTaskTagList);
    }

    private void changeSelectTaskTag(String str) {
        this.taskName = str;
        if (TextUtils.isEmpty(str)) {
            this.llTagSelectBg.setVisibility(8);
            this.etTaskName.setVisibility(0);
            CharSequence charSequence = "";
            this.etTaskName.setText(charSequence);
            this.etTaskName.setEnabled(true);
            this.tvTaskName.setText(charSequence);
            this.qmRecommendTagAdapter.setCheckItem(-1);
            return;
        }
        this.llTagSelectBg.setVisibility(0);
        this.etTaskName.setVisibility(8);
        this.etTaskName.setEnabled(false);
        this.etTaskName.setText(str);
        this.tvTaskName.setText(str);
    }

    public void resetTask() {
        CharSequence charSequence = "";
        this.taskName = charSequence;
        this.giftNum = charSequence;
        this.etTaskName.setText(charSequence);
        this.etGiftNum.setText(charSequence);
        this.qmRecommendTagAdapter.setCheckItem(-1);
        this.ivGiftRight.setVisibility(4);
        this.llTagSelectBg.setVisibility(8);
        this.etTaskName.setVisibility(0);
        setDefGiftInfo();
    }

    private void setDefGiftInfo() {
        List data = this.giftSelectAdapter.getData();
        if (data == null || data.isEmpty()) {
            this.giftSelectAdapter.setCheckItem(-1);
            CharSequence charSequence = "";
            this.giftMarkId = charSequence;
            this.giftPrice = charSequence;
            this.tvGiftName.setText(charSequence);
            return;
        }
        GiftDownloadItemEntity giftDownloadItemEntity = (GiftDownloadItemEntity) data.get(0);
        this.giftSelectAdapter.setCheckItem(0);
        this.giftPrice = giftDownloadItemEntity.price;
        this.giftMarkId = giftDownloadItemEntity.markId;
        TextView textView = this.tvGiftName;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(StringUtils.formatStrLen(giftDownloadItemEntity.name, 5));
        stringBuilder.append("   ");
        stringBuilder.append(AppUtils.getLiveMoneyUnitStr(this.mContext, AppUtils.formatDisplayPrice(giftDownloadItemEntity.price, false)));
        textView.setText(stringBuilder.toString());
    }

    private void sendGetTaskConfigRequest() {
        ApiRetrofit.getInstance().getApiService().getTaskConfigService(new RequestParams().getAnchorIdParams(this.anchorId)).map(new ServerResultFunction<QMInteractTaskConfigEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<QMInteractTaskConfigEntity>(this.mContext) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
            }

            public void accept(QMInteractTaskConfigEntity qMInteractTaskConfigEntity) {
                if (qMInteractTaskConfigEntity != null) {
                    List list = qMInteractTaskConfigEntity.intimateTaskAnchorList;
                    if (list != null) {
                        QMInteractUserDialog.this.lowestGiftPrice = NumberUtils.string2long(qMInteractTaskConfigEntity.threshold) * 100;
                        qMInteractTaskConfigEntity = QMInteractUserDialog.this.tvGiftPriceTips;
                        Context access$1400 = QMInteractUserDialog.this.mContext;
                        int i = R.string.fq_qm_target_gift_price_tips;
                        Object[] objArr = new Object[1];
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(AppUtils.formatDisplayPrice(String.valueOf(QMInteractUserDialog.this.lowestGiftPrice), false));
                        stringBuilder.append(QMInteractUserDialog.this.mContext.getString(R.string.fq_qm_gift_price_unit));
                        objArr[0] = stringBuilder.toString();
                        qMInteractTaskConfigEntity.setText(Html.fromHtml(access$1400.getString(i, objArr)));
                        QMInteractUserDialog.this.qmRecommendTagAdapter.setNewData(list);
                        QMInteractUserDialog.this.setTaskTagEmptyView();
                    }
                }
            }

            public void onError(Throwable th) {
                super.onError(th);
            }
        });
    }

    private void sendHDRecordRequest() {
        ApiRetrofit.getInstance().getApiService().userRecordListService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<List<QMInteractTaskEntity>>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<List<QMInteractTaskEntity>>(this.mContext) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
            }

            public void accept(List<QMInteractTaskEntity> list) {
                if (list != null) {
                    QMInteractUserDialog.this.qmInteractRecordAdapter.setNewData(list);
                }
            }

            public void onError(Throwable th) {
                super.onError(th);
            }
        });
    }

    private void sendDescRequest() {
        ApiRetrofit.getInstance().getApiService().getAppParamConfigService(new RequestParams().getCodeParams(ConstantUtils.APP_PARAM_QM_RULE)).map(new ServerResultFunction<H5WebDataEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<H5WebDataEntity>(this.mContext) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
            }

            public void accept(H5WebDataEntity h5WebDataEntity) {
                if (h5WebDataEntity != null) {
                    QMInteractUserDialog.this.webView.loadDataWithUrl(h5WebDataEntity.value);
                }
            }

            public void onError(Throwable th) {
                super.onError(th);
            }
        });
    }

    public void sendGiftRequest(boolean z) {
        List localDownloadListFilterLuckyScoreGift = GiftDownLoadManager.getInstance().getLocalDownloadListFilterLuckyScoreGift();
        if (!(z || localDownloadListFilterLuckyScoreGift == null)) {
            if (!localDownloadListFilterLuckyScoreGift.isEmpty()) {
                Observable.just(GiftDownLoadManager.getInstance().getLocalDownloadListFilterLuckyScoreGift()).flatMap(new Function<List<GiftDownloadItemEntity>, ObservableSource<List<GiftDownloadItemEntity>>>() {
                    public ObservableSource<List<GiftDownloadItemEntity>> apply(List<GiftDownloadItemEntity> list) throws Exception {
                        return Observable.just(QMInteractUserDialog.this.formatGiftList(list));
                    }
                }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<List<GiftDownloadItemEntity>>() {
                    public void accept(List<GiftDownloadItemEntity> list) throws Exception {
                        if (list != null) {
                            QMInteractUserDialog.this.giftSelectAdapter.setNewData(list);
                            QMInteractUserDialog.this.setDefGiftInfo();
                        }
                    }
                });
                return;
            }
        }
        ApiRetrofit.getInstance().getApiService().giftListV2(new RequestParams().getDefaultParams()).map(new ServerResultFunction<List<GiftDownloadItemEntity>>() {
        }).flatMap(new Function<List<GiftDownloadItemEntity>, ObservableSource<List<GiftDownloadItemEntity>>>() {
            public ObservableSource<List<GiftDownloadItemEntity>> apply(List<GiftDownloadItemEntity> list) throws Exception {
                GiftDownLoadManager.getInstance().setLocalDownloadList(list);
                return Observable.just(QMInteractUserDialog.this.formatListFilterLuckyScoreGift(list));
            }
        }).onErrorResumeNext(new HttpResultFunction<List<GiftDownloadItemEntity>>() {
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<List<GiftDownloadItemEntity>>(this.mContext) {
            public void accept(List<GiftDownloadItemEntity> list) {
                if (list != null) {
                    QMInteractUserDialog.this.giftSelectAdapter.setNewData(list);
                    QMInteractUserDialog.this.setDefGiftInfo();
                }
            }
        });
    }

    private java.util.List<com.slzhibo.library.model.GiftDownloadItemEntity> formatListFilterLuckyScoreGift(java.util.List<com.slzhibo.library.model.GiftDownloadItemEntity> r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = new java.util.ArrayList;	 Catch:{ Exception -> 0x002b }
        r0.<init>();	 Catch:{ Exception -> 0x002b }
        r4 = r4.iterator();	 Catch:{ Exception -> 0x002b }
    L_0x0009:
        r1 = r4.hasNext();	 Catch:{ Exception -> 0x002b }
        if (r1 == 0) goto L_0x0026;	 Catch:{ Exception -> 0x002b }
    L_0x000f:
        r1 = r4.next();	 Catch:{ Exception -> 0x002b }
        r1 = (com.slzhibo.library.model.GiftDownloadItemEntity) r1;	 Catch:{ Exception -> 0x002b }
        r2 = r1.isLuckyGift();	 Catch:{ Exception -> 0x002b }
        if (r2 != 0) goto L_0x0009;	 Catch:{ Exception -> 0x002b }
    L_0x001b:
        r2 = r1.isScoreGift();	 Catch:{ Exception -> 0x002b }
        if (r2 == 0) goto L_0x0022;	 Catch:{ Exception -> 0x002b }
    L_0x0021:
        goto L_0x0009;	 Catch:{ Exception -> 0x002b }
    L_0x0022:
        r0.add(r1);	 Catch:{ Exception -> 0x002b }
        goto L_0x0009;	 Catch:{ Exception -> 0x002b }
    L_0x0026:
        r4 = r3.formatGiftList(r0);	 Catch:{ Exception -> 0x002b }
        return r4;
    L_0x002b:
        r4 = 0;
        return r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.dialog.QMInteractUserDialog.formatListFilterLuckyScoreGift(java.util.List):java.util.List<com.slzhibo.library.model.GiftDownloadItemEntity>");
    }

    private List<GiftDownloadItemEntity> formatGiftList(List<GiftDownloadItemEntity> list) {
        List<GiftDownloadItemEntity> arrayList = new ArrayList(list);
        if (arrayList.isEmpty() != null) {
            return arrayList;
        }
        list = arrayList.size() % 4;
        if (list <= null) {
            return arrayList;
        }
        list = 4 - list;
        for (int i = 0; i < list; i++) {
            arrayList.add(null);
        }
        return arrayList;
    }

    private void setTaskTagEmptyView() {
        int i = 4;
        this.rlTaskTagBg.setVisibility(this.qmRecommendTagAdapter.getData().isEmpty() ? 4 : 0);
        View view = this.flTaskTagEmpty;
        if (this.qmRecommendTagAdapter.getData().isEmpty()) {
            i = 0;
        }
        view.setVisibility(i);
    }
}
