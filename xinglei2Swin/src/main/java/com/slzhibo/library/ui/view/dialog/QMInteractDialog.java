package com.slzhibo.library.ui.view.dialog;

import android.content.Context;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.View.OnFocusChangeListener;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ItemDecoration;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.slzhibo.library.R;
import com.slzhibo.library.download.GiftDownLoadManager;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.model.QMInteractTaskConfigEntity;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.ui.adapter.HdGiftSelectAdapter;
import com.slzhibo.library.ui.adapter.QMInteractTaskAdapter;
import com.slzhibo.library.ui.adapter.QMTagAdapter;
import com.slzhibo.library.ui.adapter.QMTaskTagAdapter;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.divider.RVDividerGiftAdapter;
import com.slzhibo.library.ui.view.emptyview.QMTaskListEmptyView;
import com.slzhibo.library.ui.view.widget.flexbox.FlexboxItemDecoration;
import com.slzhibo.library.ui.view.widget.flexbox.FlexboxLayoutManager;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.EmojiFilter;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SoftKeyboardUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener;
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
import java.util.List;

public class QMInteractDialog extends BaseBottomDialogFragment {
    private final int CONTENT_TYPE_HD_TASK = 7;
    private final int CONTENT_TYPE_HD_TASK_ADD = 3;
    private final int CONTENT_TYPE_HD_TASK_EDIT = 4;
    private final int CONTENT_TYPE_HD_TASK_GIFT = 5;
    private final int CONTENT_TYPE_HD_TASK_LIST = 1;
    private final int CONTENT_TYPE_HD_TASK_LIST_EMPTY = 2;
    private final int CONTENT_TYPE_QM_TASK = 8;
    private int contentType = 1;
    private EditText etCountName;
    private EditText etCustomTaskName;
    private EditText etLowestGiftPrice;
    private EditText etTaskName;
    private FrameLayout flHdTaskContentBg;
    private View flTaskTagEmpty;
    private String giftMarkId;
    private String giftNum = "";
    private HdGiftSelectAdapter giftSelectAdapter;
    private String giftUrl;
    private QMInteractTaskEntity interactTaskEditEntity;
    private int interactTaskEditPosition = -1;
    private ImageView ivCustomTaskAdd;
    private ImageView ivDialogBg;
    private ImageView ivTaskTagEmpty;
    private LinearLayout llAddEditTaskBg;
    private LinearLayout llPublishBg;
    private LinearLayout llQmTaskContentBg;
    private LinearLayout llTagSelectBg;
    private LinearLayout llTaskEditBg;
    private QMInteractTaskAdapter qmHDTaskListAdapter;
    private QMTagAdapter qmRecommendTagAdapter;
    private QMTaskListEmptyView qmTaskEmptyView;
    private QMTaskTagAdapter qmTaskTagAdapter;
    private RelativeLayout rlTaskListBg;
    private RecyclerView rvGift;
    private RecyclerView rvRecommendTag;
    private RecyclerView rvTaskList;
    private RecyclerView rvTaskTagList;
    private List<String> taskDeleteIds = new ArrayList();
    private String taskId;
    private String taskName;
    private String thresholdGiftPrice = "6";
    private TextView tvAddTask;
    private TextView tvGiftName;
    private TextView tvHdTask;
    private TextView tvLowestGiftPrice;
    private TextView tvLowestGiftPriceTips;
    private TextView tvQmTask;
    private TextView tvSubmit;
    private TextView tvTagEdit;
    private TextView tvTaskName;

    public static QMInteractDialog newInstance() {
        Bundle bundle = new Bundle();
        Fragment qMInteractDialog = new QMInteractDialog();
        qMInteractDialog.setArguments(bundle);
        return qMInteractDialog;
    }

    protected int getLayoutRes() {
        return R.layout.fq_dialog_qm_interact;
    }

    protected void initView(View view) {
        this.ivDialogBg = (ImageView) view.findViewById(R.id.iv_dialog_bg);
        this.flHdTaskContentBg = (FrameLayout) view.findViewById(R.id.fl_hd_task_content_bg);
        this.llQmTaskContentBg = (LinearLayout) view.findViewById(R.id.ll_qm_task_content_bg);
        this.rlTaskListBg = (RelativeLayout) view.findViewById(R.id.rl_task_list_bg);
        this.rvTaskList = (RecyclerView) view.findViewById(R.id.rv_task_list);
        this.llPublishBg = (LinearLayout) view.findViewById(R.id.ll_publish_bg);
        this.llAddEditTaskBg = (LinearLayout) view.findViewById(R.id.ll_add_edit_task_bg);
        this.tvAddTask = (TextView) view.findViewById(R.id.tv_add_task);
        this.llTaskEditBg = (LinearLayout) view.findViewById(R.id.ll_task_edit_bg);
        this.etTaskName = (EditText) view.findViewById(R.id.et_task_name);
        this.rvRecommendTag = (RecyclerView) view.findViewById(R.id.rv_recommend_tag);
        this.tvGiftName = (TextView) view.findViewById(R.id.tv_gift_name);
        this.etCountName = (EditText) view.findViewById(R.id.et_count_name);
        this.tvSubmit = (TextView) view.findViewById(R.id.tv_submit);
        this.rvGift = (RecyclerView) view.findViewById(R.id.rv_gift);
        this.tvHdTask = (TextView) view.findViewById(R.id.tv_hd_task);
        this.tvQmTask = (TextView) view.findViewById(R.id.tv_qm_task);
        this.llTagSelectBg = (LinearLayout) view.findViewById(R.id.ll_tag_select_bg);
        this.tvTaskName = (TextView) view.findViewById(R.id.tv_task_name);
        this.tvTagEdit = (TextView) view.findViewById(R.id.tv_tag_edit);
        this.rvTaskTagList = (RecyclerView) view.findViewById(R.id.rv_task_tag_list);
        this.etCustomTaskName = (EditText) view.findViewById(R.id.et_custom_task_name);
        this.ivCustomTaskAdd = (ImageView) view.findViewById(R.id.iv_custom_task_add);
        this.tvLowestGiftPrice = (TextView) view.findViewById(R.id.tv_lowest_gift_price);
        this.etLowestGiftPrice = (EditText) view.findViewById(R.id.et_lowest_gift_price);
        this.tvLowestGiftPriceTips = (TextView) view.findViewById(R.id.tv_lowest_gift_price_tips);
        this.flTaskTagEmpty = view.findViewById(R.id.fl_task_tag_empty);
        this.ivTaskTagEmpty = (ImageView) view.findViewById(R.id.iv_task_tag_empty);
        this.tvLowestGiftPrice.setText(this.mContext.getString(R.string.fq_qm_lowest_gift_price));
        view = this.tvLowestGiftPriceTips;
        Context context = this.mContext;
        int i = R.string.fq_qm_lowest_gift_price_tips;
        Object[] objArr = new Object[1];
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(1);
        stringBuilder.append(" - ");
        stringBuilder.append(3000);
        objArr[0] = stringBuilder.toString();
        view.setText(Html.fromHtml(context.getString(i, objArr)));
        GlideUtils.loadRoundCornersImage(this.mContext, this.ivDialogBg, R.drawable.fq_ic_qm_dialog_bg, 10, CornerType.TOP);
        GlideUtils.loadRoundCornersImage(this.mContext, this.ivTaskTagEmpty, R.drawable.fq_ic_qm_task_tag_empty, 10, CornerType.ALL);
        showContentVie(1);
        initHDTaskListAdapter();
        initGiftSelectedAdapter();
        initRecommendTagAdapter();
        initTaskTagAdapter();
        changeTaskTabView(7);
        sendChargeTaskListRequest();
        sendGetTaskConfigRequest();
    }

    protected void initListener(View view) {
        super.initListener(view);
        this.qmTaskEmptyView.setTaskAddListener(new OnClickListener() {
            public void onClick(View view) {
                QMInteractDialog.this.showContentVie(3);
            }
        });
        view.findViewById(R.id.tv_add_new_task).setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                QMInteractDialog.this.showContentVie(3);
            }
        });
        this.tvHdTask.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                QMInteractDialog.this.changeTaskTabView(7);
            }
        });
        this.tvQmTask.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                QMInteractDialog.this.changeTaskTabView(8);
            }
        });
        view.findViewById(R.id.tv_publish).setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                view = QMInteractDialog.this.getPublishTaskId();
                if (view.isEmpty()) {
                    QMInteractDialog.this.showToast(R.string.fq_qm_interact_task_empty_tips);
                } else if (view.size() > 3) {
                    QMInteractDialog.this.showToast(R.string.fq_qm_interact_task_max_tips);
                } else {
                    QMInteractDialog.this.sendChargeTaskPublishRequest();
                }
            }
        });
        view.findViewById(R.id.iv_back).setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                SoftKeyboardUtils.hideDialogSoftKeyboard(QMInteractDialog.this.getDialog());
                if (QMInteractDialog.this.rvGift.getVisibility() == null) {
                    QMInteractDialog.this.tvAddTask.setText(QMInteractDialog.this.contentType == 4 ? R.string.fq_qm_edit_interact_task : R.string.fq_qm_add_interact_task);
                    QMInteractDialog.this.llTaskEditBg.setVisibility(0);
                    QMInteractDialog.this.rvGift.setVisibility(4);
                    return;
                }
                QMInteractDialog.this.showContentVie(1);
            }
        });
        this.tvGiftName.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                QMInteractDialog.this.tvAddTask.setText(R.string.fq_qm_add_gift_title);
                QMInteractDialog.this.llTaskEditBg.setVisibility(4);
                QMInteractDialog.this.rvGift.setVisibility(0);
            }
        });
        this.giftSelectAdapter.setOnItemClickListener(new OnItemClickListener() {
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                GiftDownloadItemEntity giftDownloadItemEntity = (GiftDownloadItemEntity) baseQuickAdapter.getItem(i);
                if (giftDownloadItemEntity != null) {
                    QMInteractDialog.this.giftSelectAdapter.setCheckItem(i);
                    QMInteractDialog.this.giftUrl = giftDownloadItemEntity.imgurl;
                    QMInteractDialog.this.giftMarkId = giftDownloadItemEntity.markId;
                    QMInteractDialog.this.tvGiftName.setText(QMInteractDialog.this.giftSelectAdapter.getGiftTips(giftDownloadItemEntity));
                    QMInteractDialog.this.tvAddTask.setText(QMInteractDialog.this.contentType == 4 ? R.string.fq_qm_edit_interact_task : R.string.fq_qm_add_interact_task);
                    QMInteractDialog.this.llTaskEditBg.setVisibility(null);
                    QMInteractDialog.this.rvGift.setVisibility(4);
                }
            }
        });
        this.tvSubmit.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                view = QMInteractDialog.this;
                view.taskName = view.etTaskName.getText().toString().trim();
                view = QMInteractDialog.this;
                view.giftNum = view.etCountName.getText().toString().trim();
                if (TextUtils.isEmpty(QMInteractDialog.this.taskName) == null && QMInteractDialog.this.taskName.length() >= 2) {
                    if (QMInteractDialog.this.taskName.length() <= 10) {
                        if (EmojiFilter.containsEmoji(QMInteractDialog.this.taskName) != null) {
                            QMInteractDialog.this.showToast(R.string.fq_qm_input_emoji_tips);
                            return;
                        } else if (TextUtils.isEmpty(QMInteractDialog.this.giftMarkId) != null) {
                            QMInteractDialog.this.showToast(R.string.fq_qm_select_gift_tips);
                            return;
                        } else if (TextUtils.isEmpty(QMInteractDialog.this.giftNum) != null) {
                            QMInteractDialog.this.showToast(R.string.fq_qm_input_gift_num_tips);
                            return;
                        } else if (NumberUtils.string2long(QMInteractDialog.this.giftNum) > 9999) {
                            QMInteractDialog.this.showToast(R.string.fq_qm_count_empty_tips);
                            return;
                        } else {
                            view = QMInteractDialog.this;
                            view.sendChargeTaskUpdateRequest(view.taskId);
                            return;
                        }
                    }
                }
                QMInteractDialog.this.showToast(R.string.fq_qm_task_input_tips);
            }
        });
        this.qmHDTaskListAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                QMInteractTaskEntity qMInteractTaskEntity = (QMInteractTaskEntity) baseQuickAdapter.getItem(i);
                if (qMInteractTaskEntity != null) {
                    view = view.getId();
                    if (view == R.id.iv_more) {
                        qMInteractTaskEntity.isEdit = true;
                        baseQuickAdapter.setData(i, qMInteractTaskEntity);
                    } else if (view == R.id.iv_edit) {
                        qMInteractTaskEntity.isEdit = false;
                        baseQuickAdapter.setData(i, qMInteractTaskEntity);
                        QMInteractDialog.this.interactTaskEditPosition = i;
                        QMInteractDialog.this.showContentVie(4);
                        QMInteractDialog.this.editHdTaskDetail(qMInteractTaskEntity);
                    } else if (view == R.id.iv_check) {
                        qMInteractTaskEntity.isSelected ^= 1;
                        baseQuickAdapter.setData(i, qMInteractTaskEntity);
                    } else if (view == R.id.iv_delete) {
                        qMInteractTaskEntity.isEdit = false;
                        baseQuickAdapter.setData(i, qMInteractTaskEntity);
                        QMInteractDialog.this.sendChargeTaskDelRequest(qMInteractTaskEntity.taskId, i);
                    }
                }
            }
        });
        this.qmHDTaskListAdapter.setOnItemClickListener(new OnItemClickListener() {
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                QMInteractTaskEntity qMInteractTaskEntity = (QMInteractTaskEntity) baseQuickAdapter.getItem(i);
                if (qMInteractTaskEntity != null) {
                    qMInteractTaskEntity.isSelected ^= 1;
                    baseQuickAdapter.setData(i, qMInteractTaskEntity);
                }
            }
        });
        this.qmRecommendTagAdapter.setOnItemClickListener(new OnItemClickListener() {
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                QMInteractTaskEntity qMInteractTaskEntity = (QMInteractTaskEntity) baseQuickAdapter.getItem(i);
                if (qMInteractTaskEntity != null) {
                    QMInteractDialog.this.qmRecommendTagAdapter.setCheckItem(i);
                    QMInteractDialog.this.changeSelectTaskTag(qMInteractTaskEntity.taskName);
                }
            }
        });
        view.findViewById(R.id.iv_tag_close).setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                QMInteractDialog.this.changeSelectTaskTag(null);
            }
        });
        this.tvTagEdit.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (QMInteractDialog.this.qmTaskTagAdapter.isEdit() != null) {
                    QMInteractDialog.this.tvTagEdit.setText(R.string.fq_qm_edit);
                    QMInteractDialog.this.qmTaskTagAdapter.setEdit(false);
                    QMInteractDialog.this.sendTaskConfigDelRequest();
                    return;
                }
                QMInteractDialog.this.tvTagEdit.setText(R.string.fq_qm_done);
                QMInteractDialog.this.qmTaskTagAdapter.setEdit(true);
                if (QMInteractDialog.this.taskDeleteIds != null) {
                    QMInteractDialog.this.taskDeleteIds.clear();
                }
            }
        });
        this.qmTaskTagAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                QMInteractTaskEntity qMInteractTaskEntity = (QMInteractTaskEntity) baseQuickAdapter.getItem(i);
                if (qMInteractTaskEntity != null && view.getId() == R.id.iv_task_delete) {
                    QMInteractDialog.this.taskDeleteIds.add(qMInteractTaskEntity.taskId);
                    baseQuickAdapter.remove(i);
                    QMInteractDialog.this.setTaskTagEmptyView();
                }
            }
        });
        this.ivCustomTaskAdd.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                QMInteractDialog.this.sendTaskConfigAddRequest();
            }
        });
        this.etLowestGiftPrice.setOnFocusChangeListener(new OnFocusChangeListener() {
            public void onFocusChange(View view, boolean z) {
                if (!z) {
                    QMInteractDialog.this.sendConfigGiftThresholdRequest();
                }
            }
        });
    }

    public void onResume() {
        super.onResume();
        QMTaskTagAdapter qMTaskTagAdapter = this.qmTaskTagAdapter;
        if (qMTaskTagAdapter != null && qMTaskTagAdapter.isEdit()) {
            this.tvTagEdit.setText(R.string.fq_qm_edit);
            this.qmTaskTagAdapter.setEdit(false);
        }
    }

    private void showContentVie(int i) {
        int i2;
        ViewGroup viewGroup;
        this.contentType = i;
        int i3 = 0;
        this.rlTaskListBg.setVisibility(i == 1 ? 0 : 4);
        LinearLayout linearLayout = this.llAddEditTaskBg;
        if (!(i == 3 || i == 4)) {
            if (i != 5) {
                i2 = 4;
                linearLayout.setVisibility(i2);
                linearLayout = this.llTaskEditBg;
                if (i != 3) {
                    if (i == 4) {
                        i2 = 4;
                        linearLayout.setVisibility(i2);
                        viewGroup = this.rvGift;
                        if (i != 5) {
                            i3 = 4;
                        }
                        viewGroup.setVisibility(i3);
                        this.tvAddTask.setText(i != 4 ? R.string.fq_qm_edit_interact_task : R.string.fq_qm_add_interact_task);
                        if (i != 3) {
                            resetHdTask();
                        }
                    }
                }
                i2 = 0;
                linearLayout.setVisibility(i2);
                viewGroup = this.rvGift;
                if (i != 5) {
                    i3 = 4;
                }
                viewGroup.setVisibility(i3);
                if (i != 4) {
                }
                this.tvAddTask.setText(i != 4 ? R.string.fq_qm_edit_interact_task : R.string.fq_qm_add_interact_task);
                if (i != 3) {
                    resetHdTask();
                }
            }
        }
        i2 = 0;
        linearLayout.setVisibility(i2);
        linearLayout = this.llTaskEditBg;
        if (i != 3) {
            if (i == 4) {
                i2 = 4;
                linearLayout.setVisibility(i2);
                viewGroup = this.rvGift;
                if (i != 5) {
                    i3 = 4;
                }
                viewGroup.setVisibility(i3);
                if (i != 4) {
                }
                this.tvAddTask.setText(i != 4 ? R.string.fq_qm_edit_interact_task : R.string.fq_qm_add_interact_task);
                if (i != 3) {
                    resetHdTask();
                }
            }
        }
        i2 = 0;
        linearLayout.setVisibility(i2);
        viewGroup = this.rvGift;
        if (i != 5) {
            i3 = 4;
        }
        viewGroup.setVisibility(i3);
        if (i != 4) {
        }
        this.tvAddTask.setText(i != 4 ? R.string.fq_qm_edit_interact_task : R.string.fq_qm_add_interact_task);
        if (i != 3) {
            resetHdTask();
        }
    }

    private void changeTaskTabView(int i) {
        int i2 = 0;
        i = i == 7 ? 1 : 0;
        this.tvHdTask.setTextColor(ContextCompat.getColor(this.mContext, i != 0 ? R.color.fq_qm_primary : R.color.fq_qm_gray));
        this.tvHdTask.setBackgroundResource(i != 0 ? R.drawable.fq_qm_tab_white_bg : 0);
        this.tvQmTask.setTextColor(ContextCompat.getColor(this.mContext, i == 0 ? R.color.fq_qm_primary : R.color.fq_qm_gray));
        this.tvQmTask.setBackgroundResource(i == 0 ? R.drawable.fq_qm_tab_white_bg : 0);
        this.flHdTaskContentBg.setVisibility(i != 0 ? 0 : 4);
        LinearLayout linearLayout = this.llQmTaskContentBg;
        if (i != 0) {
            i2 = 4;
        }
        linearLayout.setVisibility(i2);
        SoftKeyboardUtils.hideDialogSoftKeyboard(getDialog());
    }

    private void initHDTaskListAdapter() {
        this.qmTaskEmptyView = new QMTaskListEmptyView(this.mContext, 57);
        ((DefaultItemAnimator) this.rvTaskList.getItemAnimator()).setSupportsChangeAnimations(false);
        this.rvTaskList.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.qmHDTaskListAdapter = new QMInteractTaskAdapter(R.layout.fq_item_list_qm_hd_task);
        this.rvTaskList.setAdapter(this.qmHDTaskListAdapter);
        this.qmHDTaskListAdapter.bindToRecyclerView(this.rvTaskList);
        this.qmHDTaskListAdapter.setEmptyView(this.qmTaskEmptyView);
    }

    private void initRecommendTagAdapter() {
        ((DefaultItemAnimator) this.rvRecommendTag.getItemAnimator()).setSupportsChangeAnimations(false);
        LayoutManager flexboxLayoutManager = new FlexboxLayoutManager(this.mContext);
        flexboxLayoutManager.setFlexDirection(0);
        flexboxLayoutManager.setFlexWrap(1);
        flexboxLayoutManager.setJustifyContent(0);
        flexboxLayoutManager.setAlignItems(4);
        new FlexboxItemDecoration(this.mContext).setDrawable(ContextCompat.getDrawable(this.mContext, R.drawable.fq_qm_list_item_divider));
        this.rvRecommendTag.setLayoutManager(flexboxLayoutManager);
        this.qmRecommendTagAdapter = new QMTagAdapter(R.layout.fq_item_list_qm_recommend_tag);
        this.rvRecommendTag.setAdapter(this.qmRecommendTagAdapter);
        this.qmRecommendTagAdapter.bindToRecyclerView(this.rvRecommendTag);
    }

    private void initTaskTagAdapter() {
        ((DefaultItemAnimator) this.rvTaskTagList.getItemAnimator()).setSupportsChangeAnimations(false);
        LayoutManager flexboxLayoutManager = new FlexboxLayoutManager(this.mContext);
        flexboxLayoutManager.setFlexDirection(0);
        flexboxLayoutManager.setFlexWrap(1);
        flexboxLayoutManager.setJustifyContent(0);
        flexboxLayoutManager.setAlignItems(4);
        new FlexboxItemDecoration(this.mContext).setDrawable(ContextCompat.getDrawable(this.mContext, R.drawable.fq_qm_list_item_divider));
        this.rvTaskTagList.setLayoutManager(flexboxLayoutManager);
        this.qmTaskTagAdapter = new QMTaskTagAdapter(R.layout.fq_item_list_qm_status_tag);
        this.rvTaskTagList.setAdapter(this.qmTaskTagAdapter);
        this.qmTaskTagAdapter.bindToRecyclerView(this.rvTaskTagList);
    }

    private void initGiftSelectedAdapter() {
        this.giftSelectAdapter = new HdGiftSelectAdapter(R.layout.fq_item_grid_hd_gift_select, true);
        LayoutManager gridLayoutManager = new GridLayoutManager(this.mContext, 4);
        ItemDecoration rVDividerGiftAdapter = new RVDividerGiftAdapter(this.mContext, R.color.fq_qm_primary_light, true);
        this.rvGift.setAdapter(this.giftSelectAdapter);
        this.rvGift.setLayoutManager(gridLayoutManager);
        this.rvGift.addItemDecoration(rVDividerGiftAdapter);
        this.giftSelectAdapter.bindToRecyclerView(this.rvGift);
        sendGiftRequest(false);
    }

    private void sendChargeTaskListRequest() {
        ApiRetrofit.getInstance().getApiService().chargeTaskListService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<List<QMInteractTaskEntity>>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<List<QMInteractTaskEntity>>(this.mContext) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
            }

            public void accept(List<QMInteractTaskEntity> list) {
                QMInteractDialog.this.qmHDTaskListAdapter.setNewData(list);
                QMInteractDialog.this.llPublishBg.setVisibility(QMInteractDialog.this.qmHDTaskListAdapter.getData().isEmpty() ? 4 : 0);
            }

            public void onError(Throwable th) {
                super.onError(th);
            }
        });
    }

    private void sendChargeTaskUpdateRequest(final String str) {
        ApiRetrofit.getInstance().getApiService().chargeTaskUpdateService(new RequestParams().getInteractTaskUpdateParams(str, this.taskName, this.giftMarkId, this.giftUrl, this.giftNum)).map(new ServerResultFunction<QMInteractTaskEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<QMInteractTaskEntity>(this.mContext) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
            }

            public void accept(QMInteractTaskEntity qMInteractTaskEntity) {
                SoftKeyboardUtils.hideDialogSoftKeyboard(QMInteractDialog.this.getDialog());
                QMInteractDialog.this.showContentVie(1);
                if (TextUtils.isEmpty(str)) {
                    QMInteractDialog.this.showToast(R.string.fq_qm_add_interact_task_success);
                    if (qMInteractTaskEntity != null) {
                        QMInteractDialog.this.llPublishBg.setVisibility(0);
                        QMInteractTaskEntity qMInteractTaskEntity2 = new QMInteractTaskEntity();
                        qMInteractTaskEntity2.taskId = qMInteractTaskEntity.taskId;
                        qMInteractTaskEntity2.giftNum = QMInteractDialog.this.giftNum;
                        qMInteractTaskEntity2.giftMarkId = QMInteractDialog.this.giftMarkId;
                        qMInteractTaskEntity2.taskName = QMInteractDialog.this.taskName;
                        qMInteractTaskEntity2.giftUrl = QMInteractDialog.this.giftUrl;
                        QMInteractDialog.this.qmHDTaskListAdapter.addData(0, qMInteractTaskEntity2);
                        return;
                    }
                    QMInteractDialog.this.sendChargeTaskListRequest();
                    return;
                }
                QMInteractDialog.this.showToast(R.string.fq_qm_edit_interact_task_success);
                if (QMInteractDialog.this.interactTaskEditEntity != null) {
                    QMInteractDialog.this.interactTaskEditEntity.giftNum = QMInteractDialog.this.giftNum;
                    QMInteractDialog.this.interactTaskEditEntity.giftMarkId = QMInteractDialog.this.giftMarkId;
                    QMInteractDialog.this.interactTaskEditEntity.taskName = QMInteractDialog.this.taskName;
                    QMInteractDialog.this.interactTaskEditEntity.giftUrl = QMInteractDialog.this.giftUrl;
                    if (QMInteractDialog.this.interactTaskEditPosition >= null) {
                        QMInteractDialog.this.qmHDTaskListAdapter.setData(QMInteractDialog.this.interactTaskEditPosition, QMInteractDialog.this.interactTaskEditEntity);
                        return;
                    }
                    return;
                }
                QMInteractDialog.this.sendChargeTaskListRequest();
            }

            public void onError(Throwable th) {
                super.onError(th);
            }
        });
    }

    private void sendChargeTaskDelRequest(String str, final int i) {
        ApiRetrofit.getInstance().getApiService().chargeTaskDelService(new RequestParams().getTaskIdParams(str)).map(new ServerResultFunction<Object>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<Object>(this.mContext) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                QMInteractDialog.this.showLoadingDialog(true);
            }

            public void accept(Object obj) {
                QMInteractDialog.this.showToast(R.string.fq_qm_task_delete_success_tips);
                QMInteractDialog.this.dismissLoadingDialog();
                QMInteractDialog.this.qmHDTaskListAdapter.remove(i);
                QMInteractDialog.this.llPublishBg.setVisibility(QMInteractDialog.this.qmHDTaskListAdapter.getData().isEmpty() ? 4 : 0);
            }

            public void onError(Throwable th) {
                super.onError(th);
                QMInteractDialog.this.dismissLoadingDialog();
            }
        });
    }

    private void sendChargeTaskPublishRequest() {
        ApiRetrofit.getInstance().getApiService().chargeTaskPublishService(new RequestParams().getTaskIdParams(getTaskPublishIDs())).map(new ServerResultFunction<Object>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<Object>(this.mContext) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
            }

            public void accept(Object obj) {
                QMInteractDialog.this.showToast(R.string.fq_qm_interact_task_publish_success);
                QMInteractDialog.this.resetHDTaskListAdapter();
                QMInteractDialog.this.dismiss();
            }

            public void onError(int i, String str) {
                super.onError(i, str);
                if (TextUtils.equals(String.valueOf(i), ConstantUtils.GIFT_NEED_UPDATE) != 0) {
                    QMInteractDialog.this.dismiss();
                    QMInteractDialog.this.sendGiftRequest(true);
                }
            }
        });
    }

    private void sendGetTaskConfigRequest() {
        ApiRetrofit.getInstance().getApiService().getTaskConfigService(new RequestParams().getAnchorIdParams(UserInfoManager.getInstance().getUserId())).map(new ServerResultFunction<QMInteractTaskConfigEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<QMInteractTaskConfigEntity>(this.mContext) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
            }

            public void accept(QMInteractTaskConfigEntity qMInteractTaskConfigEntity) {
                if (qMInteractTaskConfigEntity != null) {
                    List list = qMInteractTaskConfigEntity.intimateTaskAnchorList;
                    if (list != null) {
                        QMInteractDialog.this.thresholdGiftPrice = qMInteractTaskConfigEntity.threshold;
                        QMInteractDialog.this.etLowestGiftPrice.setText(QMInteractDialog.this.thresholdGiftPrice);
                        QMInteractDialog.this.etLowestGiftPrice.setHint(QMInteractDialog.this.thresholdGiftPrice);
                        QMInteractDialog.this.qmTaskTagAdapter.setNewData(list);
                        QMInteractDialog.this.qmRecommendTagAdapter.setNewData(list);
                        QMInteractDialog.this.setTaskTagEmptyView();
                    }
                }
            }

            public void onError(Throwable th) {
                super.onError(th);
            }
        });
    }

    private void sendTaskConfigAddRequest() {
        if (this.qmTaskTagAdapter.getData().size() >= 9) {
            showToast(R.string.fq_qm_custom_task_max_add);
            return;
        }
        final String trim = this.etCustomTaskName.getText().toString().trim();
        if (!TextUtils.isEmpty(trim) && trim.length() >= 2) {
            if (trim.length() <= 6) {
                if (EmojiFilter.containsEmoji(trim)) {
                    showToast(R.string.fq_qm_input_emoji_tips);
                    return;
                } else if (isRepeatCustomTask(trim)) {
                    showToast(R.string.fq_qm_custom_repeat_task_tips);
                    return;
                } else {
                    ApiRetrofit.getInstance().getApiService().taskConfigAddService(new RequestParams().getTaskNameTagParams(trim)).map(new ServerResultFunction<QMInteractTaskEntity>() {
                    }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<QMInteractTaskEntity>(this.mContext) {
                        public void onSubscribe(Disposable disposable) {
                            super.onSubscribe(disposable);
                        }

                        public void accept(QMInteractTaskEntity qMInteractTaskEntity) {
                            if (qMInteractTaskEntity != null) {
                                SoftKeyboardUtils.hideDialogSoftKeyboard(QMInteractDialog.this.getDialog());
                                QMInteractTaskEntity qMInteractTaskEntity2 = new QMInteractTaskEntity();
                                qMInteractTaskEntity2.taskId = qMInteractTaskEntity.taskId;
                                qMInteractTaskEntity2.taskName = trim;
                                QMInteractDialog.this.qmTaskTagAdapter.addData(0, qMInteractTaskEntity2);
                                QMInteractDialog.this.etCustomTaskName.setText("");
                                QMInteractDialog.this.setTaskTagEmptyView();
                            }
                        }

                        public void onError(Throwable th) {
                            super.onError(th);
                        }
                    });
                    return;
                }
            }
        }
        showToast(R.string.fq_qm_custom_task_max_word_hint);
    }

    private void sendTaskConfigDelRequest() {
        List list = this.taskDeleteIds;
        if (list == null) {
            return;
        }
        if (!list.isEmpty()) {
            ApiRetrofit.getInstance().getApiService().taskConfigDelService(new RequestParams().getTaskTagDelParams(this.taskDeleteIds)).map(new ServerResultFunction<Object>() {
            }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<Object>(this.mContext) {
                public void onSubscribe(Disposable disposable) {
                    super.onSubscribe(disposable);
                }

                public void accept(Object obj) {
                    QMInteractDialog.this.updateRecommendTagAdapter();
                    if (QMInteractDialog.this.taskDeleteIds != null) {
                        QMInteractDialog.this.taskDeleteIds.clear();
                    }
                }

                public void onError(Throwable th) {
                    super.onError(th);
                }
            });
        }
    }

    private void sendConfigGiftThresholdRequest() {
        Object trim = this.etLowestGiftPrice.getText().toString().trim();
        if (!TextUtils.isEmpty(trim)) {
            ApiRetrofit.getInstance().getApiService().configGiftThresholdService(new RequestParams().getConfigGiftThresholdParams(trim)).map(new ServerResultFunction<Object>() {
            }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<Object>(this.mContext) {
                public void onSubscribe(Disposable disposable) {
                    super.onSubscribe(disposable);
                }

                public void accept(Object obj) {
                    QMInteractDialog.this.showToast(R.string.fq_qm_lowest_gift_price_set_success);
                }

                public void onError(Throwable th) {
                    super.onError(th);
                    QMInteractDialog.this.showToast(R.string.fq_qm_lowest_gift_price_set_fail);
                }
            });
        }
    }

    private void updateRecommendTagAdapter() {
        List<QMInteractTaskEntity> data = this.qmRecommendTagAdapter.getData();
        for (QMInteractTaskEntity qMInteractTaskEntity : data) {
            for (String equals : this.taskDeleteIds) {
                if (TextUtils.equals(qMInteractTaskEntity.taskId, equals)) {
                    data.remove(qMInteractTaskEntity);
                }
            }
        }
        this.qmRecommendTagAdapter.setNewData(data);
    }

    private void setTaskTagEmptyView() {
        int i = 0;
        this.rvTaskTagList.setVisibility(!this.qmTaskTagAdapter.getData().isEmpty() ? 0 : 4);
        View view = this.flTaskTagEmpty;
        if (!this.qmTaskTagAdapter.getData().isEmpty()) {
            i = 4;
        }
        view.setVisibility(i);
    }

    private void sendGiftRequest(boolean z) {
        List localDownloadListFilterLuckyScoreGift = GiftDownLoadManager.getInstance().getLocalDownloadListFilterLuckyScoreGift();
        if (!(z || localDownloadListFilterLuckyScoreGift == null)) {
            if (!localDownloadListFilterLuckyScoreGift.isEmpty()) {
                Observable.just(GiftDownLoadManager.getInstance().getLocalDownloadListFilterLuckyScoreGift()).flatMap(new Function<List<GiftDownloadItemEntity>, ObservableSource<List<GiftDownloadItemEntity>>>() {
                    public ObservableSource<List<GiftDownloadItemEntity>> apply(List<GiftDownloadItemEntity> list) throws Exception {
                        return Observable.just(QMInteractDialog.this.formatGiftList(list));
                    }
                }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<List<GiftDownloadItemEntity>>() {
                    public void accept(List<GiftDownloadItemEntity> list) throws Exception {
                        if (list != null) {
                            QMInteractDialog.this.giftSelectAdapter.setNewData(list);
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
                return Observable.just(QMInteractDialog.this.formatListFilterLuckyScoreGift(list));
            }
        }).onErrorResumeNext(new HttpResultFunction<List<GiftDownloadItemEntity>>() {
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<List<GiftDownloadItemEntity>>(this.mContext) {
            public void accept(List<GiftDownloadItemEntity> list) {
                if (list != null) {
                    QMInteractDialog.this.giftSelectAdapter.setNewData(list);
                    QMInteractDialog.this.giftSelectAdapter.setCheckItem(-1);
                    CharSequence charSequence = "";
                    QMInteractDialog.this.giftUrl = charSequence;
                    QMInteractDialog.this.giftMarkId = charSequence;
                    QMInteractDialog.this.tvGiftName.setText(charSequence);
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
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.dialog.QMInteractDialog.formatListFilterLuckyScoreGift(java.util.List):java.util.List<com.slzhibo.library.model.GiftDownloadItemEntity>");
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

    private void editHdTaskDetail(QMInteractTaskEntity qMInteractTaskEntity) {
        if (qMInteractTaskEntity != null) {
            changeSelectTaskTag(qMInteractTaskEntity.taskName);
            this.interactTaskEditEntity = qMInteractTaskEntity;
            this.taskId = qMInteractTaskEntity.taskId;
            this.giftUrl = qMInteractTaskEntity.giftUrl;
            this.giftNum = qMInteractTaskEntity.giftNum;
            this.giftMarkId = qMInteractTaskEntity.giftMarkId;
            CharSequence charSequence = "";
            int i = 0;
            if (TextUtils.isEmpty(this.giftMarkId) == null) {
                qMInteractTaskEntity = this.giftSelectAdapter.getData();
                GiftDownloadItemEntity giftDownloadItemEntity = null;
                int i2 = 0;
                while (i2 < qMInteractTaskEntity.size()) {
                    giftDownloadItemEntity = (GiftDownloadItemEntity) qMInteractTaskEntity.get(i2);
                    if (giftDownloadItemEntity != null && TextUtils.equals(this.giftMarkId, giftDownloadItemEntity.markId)) {
                        break;
                    }
                    i2++;
                }
                i2 = -1;
                if (giftDownloadItemEntity == null || i2 <= -1) {
                    this.giftSelectAdapter.setCheckItem(-1);
                    this.tvGiftName.setText(charSequence);
                } else {
                    this.giftSelectAdapter.setCheckItem(i2);
                    this.tvGiftName.setText(this.giftSelectAdapter.getGiftTips(giftDownloadItemEntity));
                }
            }
            if (TextUtils.isEmpty(this.taskName) == null) {
                qMInteractTaskEntity = this.qmRecommendTagAdapter.getData();
                if (!(qMInteractTaskEntity == null || qMInteractTaskEntity.isEmpty())) {
                    while (i < qMInteractTaskEntity.size()) {
                        if (TextUtils.equals(this.taskName, ((QMInteractTaskEntity) qMInteractTaskEntity.get(i)).taskName)) {
                            break;
                        }
                        i++;
                    }
                    i = -1;
                    this.qmRecommendTagAdapter.setCheckItem(i);
                }
            }
            qMInteractTaskEntity = this.etCountName;
            if (!TextUtils.isEmpty(this.giftNum)) {
                charSequence = this.giftNum;
            }
            qMInteractTaskEntity.setText(charSequence);
        }
    }

    private void resetHdTask() {
        CharSequence charSequence = "";
        this.taskId = charSequence;
        this.giftMarkId = charSequence;
        this.giftNum = charSequence;
        this.giftUrl = charSequence;
        this.taskName = charSequence;
        this.etTaskName.setText(charSequence);
        this.etCountName.setText(charSequence);
        this.tvGiftName.setText(charSequence);
        this.interactTaskEditEntity = null;
        this.interactTaskEditPosition = -1;
        this.qmRecommendTagAdapter.setCheckItem(-1);
        this.giftSelectAdapter.setCheckItem(-1);
        changeSelectTaskTag(null);
        List list = this.taskDeleteIds;
        if (list != null) {
            list.clear();
        }
    }

    private void resetHDTaskListAdapter() {
        for (QMInteractTaskEntity qMInteractTaskEntity : this.qmHDTaskListAdapter.getData()) {
            qMInteractTaskEntity.isSelected = false;
        }
        this.qmHDTaskListAdapter.notifyDataSetChanged();
    }

    private List<String> getPublishTaskId() {
        List<String> arrayList = new ArrayList();
        for (QMInteractTaskEntity qMInteractTaskEntity : this.qmHDTaskListAdapter.getData()) {
            if (qMInteractTaskEntity.isSelected) {
                arrayList.add(qMInteractTaskEntity.taskId);
            }
        }
        return arrayList;
    }

    private boolean isRepeatCustomTask(String str) {
        List<QMInteractTaskEntity> data = this.qmTaskTagAdapter.getData();
        if (data == null) {
            return false;
        }
        if (data.isEmpty()) {
            return false;
        }
        for (QMInteractTaskEntity qMInteractTaskEntity : data) {
            if (TextUtils.equals(str, qMInteractTaskEntity.taskName)) {
                return true;
            }
        }
        return false;
    }

    private String getTaskPublishIDs() {
        List arrayList = new ArrayList();
        for (QMInteractTaskEntity qMInteractTaskEntity : this.qmHDTaskListAdapter.getData()) {
            if (qMInteractTaskEntity.isSelected) {
                arrayList.add(qMInteractTaskEntity.taskId);
            }
        }
        return StringUtils.getCommaSpliceStrByList(arrayList);
    }
}
