package com.slzhibo.library.ui.activity.mylive;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.TextView.OnEditorActionListener;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.AppealInfoEntity;
import com.slzhibo.library.model.AwardDetailEntity;
import com.slzhibo.library.model.MessageDetailEntity;
import com.slzhibo.library.model.event.AwardDetailEvent;
import com.slzhibo.library.ui.adapter.LeaveMessageAdapter;
import com.slzhibo.library.ui.presenter.AwardDetailPresenter;
import com.slzhibo.library.ui.view.dialog.AddAddressDialog;
import com.slzhibo.library.ui.view.dialog.AddAddressDialog.OnAddAddressListener;
import com.slzhibo.library.ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.ui.view.divider.RVDividerListMsg;
import com.slzhibo.library.ui.view.headview.LeaveMsgHeadView;
import com.slzhibo.library.ui.view.iview.IAwardDetailView;
import com.slzhibo.library.ui.view.widget.StateView.OnRetryClickListener;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SoftKeyboardUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.greenrobot.eventbus.EventBus;

public class AwardDetailActivity extends BaseActivity<AwardDetailPresenter> implements IAwardDetailView {
    private boolean isAwarded = true;
    private LeaveMessageAdapter leaveMessageAdapter;
    private LeaveMsgHeadView leaveMsgHeadView;
    private AwardDetailEntity mAwardDetail;
    private EditText mEtContent;
    private String mRecordId;
    private SmartRefreshLayout mSmartRefreshLayout;
    private TextView mTvSendBtn;
    private List<MessageDetailEntity> msgList = new ArrayList();
    private RecyclerView rvMsgDetailList;

    private void scrollToPosition() {
    }

    public void onAddMessageFailure(int i, String str) {
    }

    public void onGetAwardDetailFailure(int i, String str) {
    }

    public void onGetMessageDetailFailure() {
    }

    public void onResultError(int i) {
    }

    protected AwardDetailPresenter createPresenter() {
        return new AwardDetailPresenter(this.mContext, this);
    }

    protected int getLayoutId() {
        return R.layout.fq_activity_award_detail;
    }

    protected View injectStateView() {
        return findViewById(R.id.fl_content_view);
    }

    public void initView(Bundle bundle) {
        bundle = getIntent();
        String stringExtra = bundle.getStringExtra(ConstantUtils.RESULT_ITEM);
        this.mRecordId = bundle.getStringExtra(ConstantUtils.RESULT_ID);
        this.isAwarded = bundle.getBooleanExtra(ConstantUtils.RESULT_FLAG, true);
        if (this.isAwarded != null) {
            setActivityRightTitle(stringExtra, getString(R.string.fq_hd_appeal), new -$$Lambda$AwardDetailActivity$uu2gjQcLpkPLdReHTQWLHmx1StQ(this, stringExtra));
        } else {
            setActivityTitle(stringExtra);
        }
        this.mEtContent = (EditText) findViewById(R.id.et_input_message);
        this.mTvSendBtn = (TextView) findViewById(R.id.tv_send_btn);
        this.rvMsgDetailList = (RecyclerView) findViewById(R.id.rv_msg_detail_list);
        this.mSmartRefreshLayout = (SmartRefreshLayout) findViewById(R.id.refreshLayout);
        initLeaveMessageAdapter();
        sendRequest(true);
    }

    public /* synthetic */ void lambda$initView$0$AwardDetailActivity(final String str, View view) {
        view = this.mAwardDetail;
        if (view != null) {
            ((AwardDetailPresenter) this.mPresenter).getAppealInfo(view.getWinningRecordId(), new ResultCallBack<AppealInfoEntity>() {
                public void onError(int i, String str) {
                }

                public void onSuccess(AppealInfoEntity appealInfoEntity) {
                    if (appealInfoEntity != null) {
                        if (!TextUtils.isEmpty(appealInfoEntity.getPrizeName())) {
                            Intent intent = new Intent(AwardDetailActivity.this.mContext, AppealDetailActivity.class);
                            intent.putExtra(ConstantUtils.RESULT_ID, appealInfoEntity.getId());
                            intent.putExtra(ConstantUtils.RESULT_FLAG, appealInfoEntity.getAppealStatus());
                            AwardDetailActivity.this.startActivity(intent);
                        }
                    }
                    if (AwardDetailActivity.this.isSubmitAppeal() == null) {
                        AwardDetailActivity.this.showToast(R.string.fq_hd_winning_days_appeal_tips);
                        return;
                    }
                    appealInfoEntity = new Intent(AwardDetailActivity.this, SubmitAppealActivity.class);
                    appealInfoEntity.putExtra(ConstantUtils.KEY_ANCHOR_NAME, str);
                    appealInfoEntity.putExtra(ConstantUtils.KEY_ANCHOR_ID, AwardDetailActivity.this.mAwardDetail.getAnchorOpenId());
                    appealInfoEntity.putExtra(ConstantUtils.KEY_WINNING_TIME, AwardDetailActivity.this.mAwardDetail.getWinningTime());
                    appealInfoEntity.putExtra(ConstantUtils.KEY_DRAW_TYPE, AwardDetailActivity.this.mAwardDetail.getDrawType());
                    appealInfoEntity.putExtra(ConstantUtils.KEY_LIVE_ID, AwardDetailActivity.this.mAwardDetail.getLiveId());
                    appealInfoEntity.putExtra(ConstantUtils.KEY_PRIZE_NAME, AwardDetailActivity.this.mAwardDetail.getPrizeName());
                    appealInfoEntity.putExtra(ConstantUtils.KEY_RECORD_ID, AwardDetailActivity.this.mAwardDetail.getWinningRecordId());
                    appealInfoEntity.putExtra(ConstantUtils.KEY_DRAW_ID, AwardDetailActivity.this.mAwardDetail.getDrawId());
                    AwardDetailActivity.this.startActivity(appealInfoEntity);
                }
            });
        }
    }

    public void initListener() {
        super.initListener();
        this.mTvSendBtn.setOnClickListener(new -$$Lambda$AwardDetailActivity$X0Zn1_jpTiyDBO3bGSF2UzJfw5U());
        this.leaveMsgHeadView.setAddressOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (AwardDetailActivity.this.isAwarded != null) {
                    AddAddressDialog.newInstance(new OnAddAddressListener() {
                        public void OnAddAddress(String str) {
                            ((AwardDetailPresenter) AwardDetailActivity.this.mPresenter).addAddress(AwardDetailActivity.this.mRecordId, str);
                        }
                    }).show(AwardDetailActivity.this.getSupportFragmentManager());
                } else if (AwardDetailActivity.this.mAwardDetail != null) {
                    view = AwardDetailActivity.this.mAwardDetail.getWinningStatus();
                    int i = -1;
                    int hashCode = view.hashCode();
                    if (hashCode != 48) {
                        if (hashCode == 49) {
                            if (view.equals("1") != null) {
                                i = 1;
                            }
                        }
                    } else if (view.equals("0") != null) {
                        i = 0;
                    }
                    if (i == 0) {
                        view = AwardDetailActivity.this;
                        view.sendLeaveMessageRequest(view.mContext.getString(R.string.fq_hd_pls_add_address));
                    } else if (i == 1) {
                        AwardDetailActivity.this.showSaveGivenPrizeInfoDialog();
                    }
                }
            }
        });
        this.mSmartRefreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                refreshLayout = AwardDetailActivity.this;
                refreshLayout.pageNum++;
                ((AwardDetailPresenter) refreshLayout.mPresenter).getMessageDetail(AwardDetailActivity.this.mRecordId, AwardDetailActivity.this.pageNum, false);
            }

            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                refreshLayout.resetNoMoreData();
                BaseActivity baseActivity = AwardDetailActivity.this;
                baseActivity.pageNum = 1;
                baseActivity.sendRequest(false);
                refreshLayout.finishRefresh();
            }
        });
        this.mStateView.setOnRetryClickListener(new OnRetryClickListener() {
            public void onRetryClick() {
                BaseActivity baseActivity = AwardDetailActivity.this;
                baseActivity.pageNum = 1;
                baseActivity.sendRequest(true);
            }
        });
        this.leaveMessageAdapter.setOnGivenPrizeClickListener(new OnClickListener() {
            public void onClick(View view) {
                AwardDetailActivity.this.showSaveGivenPrizeInfoDialog();
            }
        });
        this.mEtContent.setOnEditorActionListener(new OnEditorActionListener() {
            public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (i == 4) {
                    AwardDetailActivity.this.sendLeaveMessageRequest(AwardDetailActivity.this.mEtContent.getText().toString().trim());
                }
                return true;
            }
        });
    }

    public /* synthetic */ void lambda$initListener$1$AwardDetailActivity(View view) {
        sendLeaveMessageRequest(this.mEtContent.getText().toString().trim());
    }

    private void initLeaveMessageAdapter() {
        this.leaveMsgHeadView = new LeaveMsgHeadView(this.mContext);
        this.leaveMessageAdapter = new LeaveMessageAdapter(this.msgList);
        this.rvMsgDetailList.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.rvMsgDetailList.setHasFixedSize(true);
        this.rvMsgDetailList.addItemDecoration(new RVDividerListMsg(this.mContext, 17170445));
        this.leaveMessageAdapter.bindToRecyclerView(this.rvMsgDetailList);
        this.rvMsgDetailList.setAdapter(this.leaveMessageAdapter);
        this.leaveMessageAdapter.addHeaderView(this.leaveMsgHeadView);
    }

    private void sendLeaveMessageRequest(String str) {
        if (!TextUtils.isEmpty(str)) {
            AwardDetailEntity awardDetailEntity = this.mAwardDetail;
            if (awardDetailEntity != null) {
                ((AwardDetailPresenter) this.mPresenter).sendLeaveMessage(awardDetailEntity.getWinningRecordId(), str, this.isAwarded ? this.mAwardDetail.getAnchorId() : this.mAwardDetail.getUserId());
            }
        }
    }

    private void sendRequest(boolean z) {
        ((AwardDetailPresenter) this.mPresenter).getAwardDetail(this.mStateView, this.mRecordId, z);
    }

    public void onAddAddressSuccess(MessageDetailEntity messageDetailEntity) {
        showToast(R.string.fq_hd_add_address_success);
        this.leaveMessageAdapter.addData(messageDetailEntity);
        this.leaveMsgHeadView.updateWinningStatus(this.isAwarded, "1");
        sendPostEvent();
    }

    public void onAddAddressFailure(int i, String str) {
        showToast(R.string.fq_hd_add_address_failure);
    }

    public void onGetMessageDetailSuccess(List<MessageDetailEntity> list, boolean z, boolean z2) {
        if (z2) {
            this.leaveMessageAdapter.setNewData(list);
            if (TextUtils.isEmpty(this.mAwardDetail.getAddress()) == null && isShowAddressType() != null) {
                this.leaveMessageAdapter.addData(0, ((AwardDetailPresenter) this.mPresenter).getAddAddressDetailEntity(this.mAwardDetail.getUserId(), this.mAwardDetail.getAddress(), this.mAwardDetail.getSaveAddressTime(), TextUtils.equals(this.mAwardDetail.getWinningStatus(), "2"), this.isAwarded));
            }
            scrollToPosition();
        } else {
            this.leaveMessageAdapter.addData(list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.mSmartRefreshLayout, z, z2);
    }

    public void onGetAwardDetailSuccess(AwardDetailEntity awardDetailEntity) {
        this.mAwardDetail = awardDetailEntity;
        this.leaveMsgHeadView.initData(this.isAwarded, awardDetailEntity);
        ((AwardDetailPresenter) this.mPresenter).anchorAvatar = this.isAwarded ? this.mAwardDetail.getAnchorAvatar() : awardDetailEntity.getUserAvatar();
        awardDetailEntity = true;
        this.pageNum = 1;
        ((AwardDetailPresenter) this.mPresenter).getMessageDetail(this.mRecordId, this.pageNum, true);
        EditText editText = this.mEtContent;
        if (!TextUtils.equals("0", this.mAwardDetail.getWinningStatus())) {
            if (!TextUtils.equals("1", this.mAwardDetail.getWinningStatus())) {
                awardDetailEntity = null;
            }
        }
        editText.setEnabled(awardDetailEntity);
    }

    public void onAddMessageSuccess(MessageDetailEntity messageDetailEntity) {
        this.mEtContent.setText("");
        this.leaveMessageAdapter.addData(messageDetailEntity);
        SoftKeyboardUtils.hideSoftKeyboard(this.mActivity);
        scrollToPosition();
    }

    public void initImmersionBar() {
        super.initImmersionBar();
        this.mImmersionBar.keyboardEnable(true).init();
    }

    private boolean isShowAddressType() {
        AwardDetailEntity awardDetailEntity = this.mAwardDetail;
        boolean z = false;
        if (awardDetailEntity == null) {
            return false;
        }
        if (TextUtils.equals(awardDetailEntity.getWinningStatus(), "1") || TextUtils.equals(this.mAwardDetail.getWinningStatus(), "2")) {
            z = true;
        }
        return z;
    }

    private void notifyDataSetChanged() {
        Observable.just(this.leaveMessageAdapter.getData()).map(-$$Lambda$AwardDetailActivity$erz4RlyhHAyFCy9VrCIPHW_evHg.INSTANCE).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Boolean>() {
            public void accept(Boolean bool) {
                AwardDetailActivity.this.leaveMessageAdapter.notifyDataSetChanged();
            }
        });
    }

    static /* synthetic */ Boolean lambda$notifyDataSetChanged$2(List list) throws Exception {
        for (MessageDetailEntity messageDetailEntity : list) {
            if (messageDetailEntity.getType() == ConstantUtils.MSG_TYPE_ADDRESS) {
                messageDetailEntity.setSelected(true);
            }
        }
        return Boolean.valueOf(true);
    }

    private void showSaveGivenPrizeInfoDialog() {
        SureCancelDialog.newInstance(this.mContext.getString(R.string.fq_hd_ensure_give_prize), this.mContext.getString(R.string.fq_hd_ensure_give_prize_content), this.mContext.getString(R.string.fq_btn_cancel), this.mContext.getString(R.string.fq_hd_has_given_award), R.color.fq_text_black, new OnClickListener() {
            public void onClick(View view) {
                ((AwardDetailPresenter) AwardDetailActivity.this.mPresenter).saveGivenPrizeInfo(AwardDetailActivity.this.mRecordId, new ResultCallBack<Object>() {
                    public void onError(int i, String str) {
                    }

                    public void onSuccess(Object obj) {
                        obj = AwardDetailActivity.this;
                        obj.sendLeaveMessageRequest(obj.mContext.getString(R.string.fq_hd_prize_deliver_tips));
                        AwardDetailActivity.this.notifyDataSetChanged();
                        AwardDetailActivity.this.leaveMsgHeadView.updateWinningStatus(AwardDetailActivity.this.isAwarded, "2");
                        AwardDetailActivity.this.sendPostEvent();
                    }
                });
            }
        }).show(getSupportFragmentManager());
    }

    private void sendPostEvent() {
        EventBus.getDefault().post(new AwardDetailEvent());
    }

    private boolean isSubmitAppeal() {
        AwardDetailEntity awardDetailEntity = this.mAwardDetail;
        boolean z = true;
        if (awardDetailEntity == null) {
            return true;
        }
        long string2long = NumberUtils.string2long(awardDetailEntity.getWinningTime()) * 1000;
        if (DateUtils.getDayByMinusDate(new Date(string2long), new Date()) <= 7) {
            z = false;
        }
        return z;
    }
}
