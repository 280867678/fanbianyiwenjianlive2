package com.one.tomato.mvp.p080ui.feedback.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import com.one.tomato.dialog.DeleMsgDialog;
import com.one.tomato.entity.BaseModel;
import com.one.tomato.entity.InteractiveSysBean;
import com.one.tomato.net.ResponseObserver;
import com.one.tomato.net.TomatoCallback;
import com.one.tomato.net.TomatoParams;
import com.one.tomato.thirdpart.domain.DomainServer;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewActivity;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.ToastUtil;
import com.slzhibo.library.http.RequestParams;
import com.totfq.liverr.R;
import java.util.ArrayList;
import org.xutils.view.annotation.ContentView;

@ContentView(R.layout.activity_feedback_history_list)
/* renamed from: com.one.tomato.mvp.ui.feedback.view.FeedbackHistoryListActivity */
public class FeedbackHistoryListActivity extends BaseRecyclerViewActivity {
    private BaseRecyclerViewAdapter<InteractiveSysBean.SystemNoticeListBean> adapter;
    private DeleMsgDialog deleMsgDialog = null;
    private int myPostion = 1000;

    public static void startActivity(Context context) {
        Intent intent = new Intent();
        intent.setClass(context, FeedbackHistoryListActivity.class);
        context.startActivity(intent);
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewActivity, android.support.p002v4.app.ComponentActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, com.one.tomato.base.BaseActivity, android.support.p005v7.app.AppCompatActivity, android.support.p002v4.app.FragmentActivity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.refreshLayout.autoRefresh(100);
        initTitle();
        recyclerAdpterUpdate();
    }

    private void initTitle() {
        initTitleBar();
        this.titleTV.setText(R.string.feedback_history);
        this.deleMsgDialog = new DeleMsgDialog(this);
        this.deleMsgDialog.setMessgeListener(new DeleMsgDialog.onSetMessgeListener(this) {
            /* class com.one.tomato.mvp.p080ui.feedback.view.FeedbackHistoryListActivity.C24471 */

            @Override // com.one.tomato.dialog.DeleMsgDialog.onSetMessgeListener
            public void onsetTitle(TextView textView) {
                textView.setText(R.string.feedback_history_clear);
            }

            @Override // com.one.tomato.dialog.DeleMsgDialog.onSetMessgeListener
            public void onsetContent(TextView textView) {
                textView.setText(R.string.feedback_history_clear_tip);
            }
        });
    }

    private void recyclerAdpterUpdate() {
        this.adapter = new BaseRecyclerViewAdapter<InteractiveSysBean.SystemNoticeListBean>(this.mContext, R.layout.item_ineractive, this.recyclerView) {
            /* class com.one.tomato.mvp.p080ui.feedback.view.FeedbackHistoryListActivity.C24482 */

            /* access modifiers changed from: protected */
            public void convert(BaseViewHolder baseViewHolder, final InteractiveSysBean.SystemNoticeListBean systemNoticeListBean) {
                int i;
                String str;
                int i2;
                String str2;
                String str3;
                super.convert(baseViewHolder, (Object) systemNoticeListBean);
                ImageView imageView = (ImageView) baseViewHolder.getView(R.id.inerac_icon_i);
                TextView textView = (TextView) baseViewHolder.getView(R.id.inerac_title_t);
                TextView textView2 = (TextView) baseViewHolder.getView(R.id.inerac_time_t);
                TextView textView3 = (TextView) baseViewHolder.getView(R.id.inerac_content_t);
                TextView textView4 = (TextView) baseViewHolder.getView(R.id.inerac_repaly_t);
                View view = baseViewHolder.getView(R.id.msg_item_gb);
                if (systemNoticeListBean.getType().equals("1")) {
                    str = AppUtil.getString(R.string.feedback_history_title1);
                    i2 = 8;
                    i = R.drawable.icon_yijian_i;
                } else if (systemNoticeListBean.getType().equals("2")) {
                    if (TextUtils.isEmpty(systemNoticeListBean.getReply())) {
                        str3 = AppUtil.getString(R.string.feedback_history_title2);
                    } else {
                        str3 = AppUtil.getString(R.string.feedback_history_title3);
                    }
                    str = str3;
                    i2 = 0;
                    i = R.drawable.icon_tongzhi_i;
                } else {
                    if (TextUtils.isEmpty(systemNoticeListBean.getReply())) {
                        str2 = AppUtil.getString(R.string.feedback_history_title4);
                    } else {
                        str2 = AppUtil.getString(R.string.feedback_history_title5);
                    }
                    str = str2;
                    i2 = 0;
                    i = R.drawable.icon_fankui_i;
                }
                textView4.setVisibility(i2);
                if (systemNoticeListBean.getReply().equals("")) {
                    textView4.setVisibility(8);
                } else {
                    textView4.setVisibility(0);
                }
                textView4.setText(AppUtil.getString(R.string.feedback_history_reply, systemNoticeListBean.getReply()));
                textView.setText(str);
                textView3.setText(systemNoticeListBean.getNotice_content());
                textView2.setText(systemNoticeListBean.getCreate_time());
                imageView.setImageResource(i);
                view.setOnClickListener(new View.OnClickListener() {
                    /* class com.one.tomato.mvp.p080ui.feedback.view.FeedbackHistoryListActivity.C24482.View$OnClickListenerC24491 */

                    public void onClick(View view) {
                        if (systemNoticeListBean.getType().equals("1")) {
                            FeedbackSystemActivity.startActivity(((BaseQuickAdapter) C24482.this).mContext, systemNoticeListBean);
                        } else {
                            FeedbackHistoryDetailActivity.startActivity(((BaseQuickAdapter) C24482.this).mContext, systemNoticeListBean);
                        }
                    }
                });
                view.setOnLongClickListener(new View.OnLongClickListener() {
                    /* class com.one.tomato.mvp.p080ui.feedback.view.FeedbackHistoryListActivity.C24482.View$OnLongClickListenerC24502 */

                    public boolean onLongClick(View view) {
                        FeedbackHistoryListActivity.this.deleMsgDialog.show();
                        FeedbackHistoryListActivity.this.deleMsgDialog.setYesOnclickListener(new DeleMsgDialog.onYesOnclickListener() {
                            /* class com.one.tomato.mvp.p080ui.feedback.view.FeedbackHistoryListActivity.C24482.View$OnLongClickListenerC24502.C24511 */

                            @Override // com.one.tomato.dialog.DeleMsgDialog.onYesOnclickListener
                            public void onYesClick() {
                                FeedbackHistoryListActivity feedbackHistoryListActivity = FeedbackHistoryListActivity.this;
                                feedbackHistoryListActivity.myPostion = feedbackHistoryListActivity.adapter.getData().indexOf(systemNoticeListBean);
                                View$OnLongClickListenerC24502 r0 = View$OnLongClickListenerC24502.this;
                                FeedbackHistoryListActivity feedbackHistoryListActivity2 = FeedbackHistoryListActivity.this;
                                String type = systemNoticeListBean.getType();
                                feedbackHistoryListActivity2.requestDelete(type, systemNoticeListBean.getNotice_id() + "");
                                FeedbackHistoryListActivity.this.deleMsgDialog.dismiss();
                            }
                        });
                        return false;
                    }
                });
            }

            @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
            public void onEmptyRefresh(int i) {
                FeedbackHistoryListActivity.this.refresh();
            }

            @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
            public void onLoadMore() {
                FeedbackHistoryListActivity.this.loadMore();
            }
        };
        this.recyclerView.setAdapter(this.adapter);
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewActivity
    public void refresh() {
        super.refresh();
        requestData(1);
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewActivity
    public void loadMore() {
        super.loadMore();
        requestData(2);
    }

    private void requestData(int i) {
        if (i == 1) {
            this.pageNo = 1;
        }
        TomatoParams tomatoParams = new TomatoParams(DomainServer.getInstance().getServerUrl(), "/app/newFeedback/hisList");
        tomatoParams.addParameter("memberId", Integer.valueOf(DBUtil.getMemberId()));
        tomatoParams.addParameter("pageNo", Integer.valueOf(this.pageNo));
        tomatoParams.addParameter(RequestParams.PAGE_SIZE, Integer.valueOf(this.pageSize));
        tomatoParams.post(new TomatoCallback((ResponseObserver) this, 1, InteractiveSysBean.class, i));
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void requestDelete(String str, String str2) {
        TomatoParams tomatoParams = new TomatoParams(DomainServer.getInstance().getServerUrl(), "/app/newFeedback/delete");
        tomatoParams.addParameter("memberId", Integer.valueOf(DBUtil.getMemberId()));
        tomatoParams.addParameter("type", str);
        tomatoParams.addParameter(DatabaseFieldConfigLoader.FIELD_NAME_ID, str2);
        tomatoParams.post(new TomatoCallback((ResponseObserver) this, 2, InteractiveSysBean.class));
    }

    @Override // com.one.tomato.net.ResponseObserver, com.one.tomato.base.BaseActivity
    public void handleResponse(Message message) {
        super.handleResponse(message);
        BaseModel baseModel = (BaseModel) message.obj;
        int i = message.what;
        if (i == 1) {
            updateData(message.arg1, ((InteractiveSysBean) baseModel.obj).getSystemNoticeList());
        } else if (i == 2) {
            ToastUtil.showCenterToast(baseModel.message);
            this.adapter.remove(this.myPostion);
            this.adapter.notifyDataSetChanged();
        }
    }

    @Override // com.one.tomato.net.ResponseObserver, com.one.tomato.base.BaseActivity
    public boolean handleResponseError(Message message) {
        int i = message.what;
        if (i == 1) {
            ToastUtil.showCenterToast((int) R.string.request_fail);
            return false;
        } else if (i != 2) {
            return false;
        } else {
            ToastUtil.showCenterToast((int) R.string.request_fail);
            return false;
        }
    }

    private void updateData(int i, ArrayList<InteractiveSysBean.SystemNoticeListBean> arrayList) {
        boolean z = true;
        if (arrayList == null || arrayList.isEmpty()) {
            if (i == 1) {
                this.refreshLayout.finishRefresh();
                this.adapter.setEmptyViewState(2, this.refreshLayout);
            }
            if (i == 2) {
                this.adapter.loadMoreEnd();
                return;
            }
            return;
        }
        if (i == 1) {
            this.refreshLayout.finishRefresh();
            this.pageNo = 2;
            this.adapter.setNewData(arrayList);
        } else {
            this.pageNo++;
            this.adapter.addData(arrayList);
        }
        if (arrayList.size() < this.pageSize) {
            z = false;
        }
        if (z) {
            this.adapter.loadMoreComplete();
        } else {
            this.adapter.loadMoreEnd();
        }
    }
}
