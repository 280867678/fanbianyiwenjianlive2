package com.slzhibo.library.ui.view.dialog;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.ui.adapter.DedicateTopAdapter;
import com.slzhibo.library.ui.interfaces.OnLivePusherInfoCallback;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class DedicateTopDialog extends BaseBottomDialogFragment {
    private static final String ANCHORID_KEY = "anchorId_key";
    private static final int DAY_TOP_VALUE = 1;
    private static final String LIVE_TYPE = "liveType";
    private static final int MONTH_TOP_VALUE = 2;
    private static final int WEEK_TOP_VALUE = 3;
    private final int CHARM_DAY_KEY = 11;
    private final int CHARM_MONTH_KEY = 13;
    private final int CHARM_WEEK_KEY = 12;
    private String anchorId;
    private AnchorEntity anchorInfoItem;
    private int dayTagValue = 1;
    private SparseArray<List<AnchorEntity>> listMap = new SparseArray();
    private int liveType = 2;
    private LinearLayout llContentBg;
    private DedicateTopAdapter mAdapter;
    private RecyclerView mRecyclerView;
    private OnLivePusherInfoCallback onLivePusherInfoCallback;
    private ProgressBar progressBar;
    private TextView tvAllTop;
    private TextView tvDayTop;
    private TextView tvMonthTop;
    private TextView tvWeekTop;

    public float getDimAmount() {
        return 0.0f;
    }

    public static DedicateTopDialog newInstance(int i, AnchorEntity anchorEntity, OnLivePusherInfoCallback onLivePusherInfoCallback) {
        Bundle bundle = new Bundle();
        Fragment dedicateTopDialog = new DedicateTopDialog();
        bundle.putInt("liveType", i);
        bundle.putParcelable(ANCHORID_KEY, anchorEntity);
        dedicateTopDialog.setArguments(bundle);
        dedicateTopDialog.setOnLivePusherInfoCallback(onLivePusherInfoCallback);
        return dedicateTopDialog;
    }

    public int getLayoutRes() {
        return R.layout.fq_dialog_dedicate_top;
    }

    public void initView(View view) {
        this.tvDayTop = (TextView) view.findViewById(R.id.tv_day_top);
        this.tvWeekTop = (TextView) view.findViewById(R.id.tv_week_top);
        this.tvMonthTop = (TextView) view.findViewById(R.id.tv_month_top);
        this.tvAllTop = (TextView) view.findViewById(R.id.tv_bottom_top);
        this.mRecyclerView = (RecyclerView) view.findViewById(R.id.recycler_view);
        this.progressBar = (ProgressBar) view.findViewById(R.id.progress_wheel);
        this.llContentBg = (LinearLayout) view.findViewById(R.id.ll_content_bg);
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mAdapter = new DedicateTopAdapter(R.layout.fq_item_list_dedicate_top_live, true);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 38));
        this.tvAllTop.getPaint().setFlags(8);
        this.tvAllTop.getPaint().setAntiAlias(true);
        initChangeView();
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.liveType = getArgumentsInt("liveType", 2);
        this.anchorInfoItem = (AnchorEntity) bundle.getParcelable(ANCHORID_KEY);
        bundle = this.anchorInfoItem;
        this.anchorId = bundle != null ? bundle.userId : "";
    }

    protected void initListener(View view) {
        super.initListener(view);
        this.tvDayTop.setOnClickListener(new -$$Lambda$DedicateTopDialog$GAMSi4bIp3jRvngtOuCMJwscdAs());
        this.tvMonthTop.setOnClickListener(new -$$Lambda$DedicateTopDialog$0qYjQimFmoliBoNvCapiHghzQU4());
        this.tvWeekTop.setOnClickListener(new -$$Lambda$DedicateTopDialog$tb_mw5ddDF6EVU7-xs5EqEWE_aY());
        view.findViewById(R.id.tv_bottom_top).setOnClickListener(new -$$Lambda$DedicateTopDialog$ELcrohx6qCS9jxVwO4c0K6XrJoQ());
        this.mAdapter.setOnItemClickListener(new -$$Lambda$DedicateTopDialog$w35D0tPDw3_N8PJ7wy0Z59WqGlA());
    }

    public /* synthetic */ void lambda$initListener$0$DedicateTopDialog(View view) {
        hideTopTagView(1);
    }

    public /* synthetic */ void lambda$initListener$1$DedicateTopDialog(View view) {
        hideTopTagView(2);
    }

    public /* synthetic */ void lambda$initListener$2$DedicateTopDialog(View view) {
        hideTopTagView(3);
    }

    public /* synthetic */ void lambda$initListener$3$DedicateTopDialog(View view) {
        dismiss();
        DedicateTopAllDialog.newInstance(this.liveType, this.anchorInfoItem, this.onLivePusherInfoCallback).show(getFragmentManager());
    }

    public /* synthetic */ void lambda$initListener$5$DedicateTopDialog(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AnchorEntity anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i);
        if (anchorEntity != null) {
            if (anchorEntity.isRankHideBoolean() == null || TextUtils.equals(anchorEntity.userId, UserInfoManager.getInstance().getUserId()) != null) {
                view = this.onLivePusherInfoCallback;
                if (view != null) {
                    view.onClickUserAvatarListener(AppUtils.formatUserEntity(anchorEntity));
                }
                return;
            }
            NobilityOpenTipsDialog.newInstance(13, new -$$Lambda$DedicateTopDialog$xyJtKtWmylBhkG4AWgtEAUkRIUo()).show(getChildFragmentManager());
        }
    }

    public /* synthetic */ void lambda$null$4$DedicateTopDialog(View view) {
        if (AppUtils.isAnchorLiveType(this.liveType) == null) {
            view = this.onLivePusherInfoCallback;
            if (view != null) {
                view.onNobilityOpenListener();
            }
        }
    }

    private void initChangeView() {
        if (AppUtils.isAnchorLiveType(getArgumentsInt("liveType", 2))) {
            this.tvDayTop.setVisibility(0);
            this.tvWeekTop.setVisibility(0);
            this.tvMonthTop.setVisibility(0);
            this.tvAllTop.setVisibility(0);
            hideTopTagView(1);
            return;
        }
        List liveRankConfig = SysConfigInfoManager.getInstance().getLiveRankConfig();
        if (liveRankConfig != null) {
            if (!liveRankConfig.isEmpty()) {
                Iterator it = liveRankConfig.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    int i = -1;
                    switch (str.hashCode()) {
                        case 96673:
                            if (str.equals("all")) {
                                i = 3;
                                break;
                            }
                            break;
                        case 99228:
                            if (str.equals("day")) {
                                i = 0;
                                break;
                            }
                            break;
                        case 3645428:
                            if (str.equals("week")) {
                                i = 1;
                                break;
                            }
                            break;
                        case 104080000:
                            if (str.equals("month")) {
                                i = 2;
                                break;
                            }
                            break;
                        default:
                            break;
                    }
                    if (i == 0) {
                        this.tvDayTop.setVisibility(0);
                    } else if (i == 1) {
                        this.tvWeekTop.setVisibility(0);
                    } else if (i == 2) {
                        this.tvMonthTop.setVisibility(0);
                    } else if (i == 3) {
                        this.tvAllTop.setVisibility(0);
                    }
                }
                hideTopTagView(formatTopValue(liveRankConfig));
                return;
            }
        }
        this.tvDayTop.setVisibility(0);
        this.tvWeekTop.setVisibility(0);
        this.tvMonthTop.setVisibility(0);
        hideTopTagView(1);
    }

    private int formatTopValue(List<String> list) {
        if (list != null) {
            if (!list.isEmpty()) {
                int i = 0;
                String str = (String) list.get(0);
                int hashCode = str.hashCode();
                if (hashCode != 99228) {
                    if (hashCode != 3645428) {
                        if (hashCode == 104080000) {
                            if (str.equals("month") != null) {
                                i = 2;
                                if (i != 0) {
                                    if (i == 1) {
                                        return 3;
                                    }
                                    if (i == 2) {
                                        return 1;
                                    }
                                    return 2;
                                }
                            }
                        }
                    } else if (str.equals("week") != null) {
                        i = 1;
                        if (i != 0) {
                            if (i == 1) {
                                return 3;
                            }
                            if (i == 2) {
                                return 2;
                            }
                            return 1;
                        }
                    }
                } else if (str.equals("day") != null) {
                    if (i != 0) {
                        if (i == 1) {
                            return 3;
                        }
                        if (i == 2) {
                            return 1;
                        }
                        return 2;
                    }
                }
                i = -1;
                if (i != 0) {
                    if (i == 1) {
                        return 3;
                    }
                    if (i == 2) {
                        return 2;
                    }
                    return 1;
                }
            }
        }
        return 1;
    }

    public double getHeightScale() {
        return this.maxHeightScale;
    }

    private void hideTopTagView(int i) {
        this.dayTagValue = i;
        boolean z = false;
        this.tvDayTop.setSelected(i == 1);
        this.tvMonthTop.setSelected(i == 2);
        TextView textView = this.tvWeekTop;
        if (i == 3) {
            z = true;
        }
        textView.setSelected(z);
        setTextViewDrawable(i);
        sendRequest(this.anchorId, i);
    }

    private void setTextViewDrawable(int i) {
        Drawable drawable = getResources().getDrawable(R.drawable.fq_shape_top_tag_red_divider);
        this.tvDayTop.setCompoundDrawablesWithIntrinsicBounds(null, null, null, i == 1 ? drawable : null);
        this.tvMonthTop.setCompoundDrawablesWithIntrinsicBounds(null, null, null, i == 2 ? drawable : null);
        TextView textView = this.tvWeekTop;
        if (i != 3) {
            drawable = null;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds(null, null, null, drawable);
    }

    private String getDateType() {
        int i = this.dayTagValue;
        String str = "day";
        if (i == 1) {
            return str;
        }
        if (i != 2) {
            return i != 3 ? str : "week";
        } else {
            return "month";
        }
    }

    private void sendRequest(String str, final int i) {
        List charmDataList = getCharmDataList(i);
        if (charmDataList != null) {
            this.mAdapter.setNewData(charmDataList);
        } else {
            ApiRetrofit.getInstance().getApiService().getDedicateTopListService(new RequestParams().getContributionListParams(getDateType(), str)).map(new ServerResultFunction<List<AnchorEntity>>() {
            }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new Observer<List<AnchorEntity>>() {
                public void onSubscribe(Disposable disposable) {
                    DedicateTopDialog.this.showLoading(true);
                }

                public void onNext(List<AnchorEntity> list) {
                    if (list != null) {
                        DedicateTopDialog.this.putCharmDataList(list, i);
                        DedicateTopDialog.this.mAdapter.setNewData(list);
                    }
                }

                public void onError(Throwable th) {
                    DedicateTopDialog.this.showLoading(false);
                }

                public void onComplete() {
                    DedicateTopDialog.this.showLoading(false);
                }
            });
        }
    }

    private void showLoading(boolean z) {
        int i = 0;
        this.progressBar.setVisibility(z ? 0 : 4);
        LinearLayout linearLayout = this.llContentBg;
        if (z) {
            i = 4;
        }
        linearLayout.setVisibility(i);
    }

    private void putCharmDataList(List<AnchorEntity> list, int i) {
        if (this.listMap == null) {
            this.listMap = new SparseArray();
        }
        if (i == 1) {
            this.listMap.put(11, formatList(list));
        } else if (i == 2) {
            this.listMap.put(13, formatList(list));
        } else if (i == 3) {
            this.listMap.put(12, formatList(list));
        }
    }

    private List<AnchorEntity> formatList(List<AnchorEntity> list) {
        if (list == null) {
            return new ArrayList();
        }
        if (list.isEmpty()) {
            list = new ArrayList();
        }
        return list;
    }

    private List<AnchorEntity> getCharmDataList(int i) {
        SparseArray sparseArray = this.listMap;
        if (sparseArray == null) {
            return 0;
        }
        if (i == 1) {
            return (List) sparseArray.get(11);
        }
        if (i == 2) {
            return (List) sparseArray.get(13);
        }
        if (i != 3) {
            return new ArrayList();
        }
        return (List) sparseArray.get(12);
    }

    public OnLivePusherInfoCallback getOnLivePusherInfoCallback() {
        return this.onLivePusherInfoCallback;
    }

    public void setOnLivePusherInfoCallback(OnLivePusherInfoCallback onLivePusherInfoCallback) {
        this.onLivePusherInfoCallback = onLivePusherInfoCallback;
    }

    public void onDestroy() {
        super.onDestroy();
        SparseArray sparseArray = this.listMap;
        if (sparseArray != null) {
            sparseArray.clear();
            this.listMap = null;
        }
    }
}
