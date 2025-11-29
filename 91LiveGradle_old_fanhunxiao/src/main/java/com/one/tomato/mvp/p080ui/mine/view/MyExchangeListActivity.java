package com.one.tomato.mvp.p080ui.mine.view;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Message;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.google.gson.reflect.TypeToken;
import com.one.tomato.entity.BaseModel;
import com.one.tomato.entity.ExchangeList;
import com.one.tomato.net.TomatoCallback;
import com.one.tomato.net.TomatoParams;
import com.one.tomato.thirdpart.domain.DomainServer;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewActivity;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.ViewUtil;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.utils.ConstantUtils;
import com.totfq.liverr.R;
import java.util.ArrayList;
import org.slf4j.Marker;
import org.xutils.view.annotation.ContentView;

@ContentView(R.layout.activity_my_exchange_list)
/* renamed from: com.one.tomato.mvp.ui.mine.view.MyExchangeListActivity */
public class MyExchangeListActivity extends BaseRecyclerViewActivity {
    private BaseRecyclerViewAdapter<ExchangeList> adapter;

    public static void startActivity(Context context) {
        context.startActivity(new Intent(context, MyExchangeListActivity.class));
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewActivity, android.support.p002v4.app.ComponentActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, com.one.tomato.base.BaseActivity, android.support.p005v7.app.AppCompatActivity, android.support.p002v4.app.FragmentActivity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initTitleBar();
        this.titleTV.setText(R.string.exchange_history);
        this.refreshLayout.autoRefresh(100);
        initAdapter();
    }

    private void initAdapter() {
        this.adapter = new BaseRecyclerViewAdapter<ExchangeList>(this, R.layout.item_exchange, this.recyclerView) {
            /* class com.one.tomato.mvp.p080ui.mine.view.MyExchangeListActivity.C24661 */

            /* access modifiers changed from: protected */
            public void convert(BaseViewHolder baseViewHolder, ExchangeList exchangeList) {
                String str;
                super.convert(baseViewHolder, (Object) exchangeList);
                TextView textView = (TextView) baseViewHolder.getView(R.id.tv_result);
                ((TextView) baseViewHolder.getView(R.id.tv_code)).setText(AppUtil.getString(R.string.exchange_code) + ConstantUtils.PLACEHOLDER_STR_ONE + exchangeList.getRedeemCode());
                ((TextView) baseViewHolder.getView(R.id.tv_time)).setText(exchangeList.getCreateTime());
                int exchangeType = exchangeList.getExchangeType();
                if (exchangeType == 1) {
                    str = AppUtil.getString(R.string.common_potato_virtual);
                } else if (exchangeType == 2) {
                    str = AppUtil.getString(R.string.common_potato_currency);
                } else if (exchangeType != 3) {
                    str = exchangeType != 4 ? "" : AppUtil.getString(R.string.exchange_vip_days);
                } else {
                    str = AppUtil.getString(R.string.common_potato_expire);
                }
                ViewUtil.initTextViewWithSpannableString(textView, new String[]{Marker.ANY_NON_NULL_MARKER + exchangeList.getExchangeNum(), str}, new String[]{String.valueOf(MyExchangeListActivity.this.getResources().getColor(R.color.colorAccent)), String.valueOf(Color.parseColor("#999EAD"))}, new String[]{"16", "12"});
            }

            @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
            public void onEmptyRefresh(int i) {
                MyExchangeListActivity.this.refresh();
            }

            @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
            public void onLoadMore() {
                MyExchangeListActivity.this.loadMore();
            }
        };
        this.recyclerView.setAdapter(this.adapter);
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewActivity
    public void refresh() {
        super.refresh();
        getListFromServer(1);
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewActivity
    public void loadMore() {
        super.loadMore();
        getListFromServer(2);
    }

    private void getListFromServer(int i) {
        if (i == 1) {
            this.pageNo = 1;
        }
        TomatoParams tomatoParams = new TomatoParams(DomainServer.getInstance().getServerUrl(), "/app/redeem/queryExchangeHistory");
        tomatoParams.addParameter("memberId", Integer.valueOf(DBUtil.getMemberId()));
        tomatoParams.addParameter("pageNo", Integer.valueOf(this.pageNo));
        tomatoParams.addParameter(RequestParams.PAGE_SIZE, Integer.valueOf(this.pageSize));
        tomatoParams.post(new TomatoCallback(this, 1, new TypeToken<ArrayList<ExchangeList>>(this) {
            /* class com.one.tomato.mvp.p080ui.mine.view.MyExchangeListActivity.C24672 */
        }.getType(), i));
    }

    @Override // com.one.tomato.net.ResponseObserver, com.one.tomato.base.BaseActivity
    public void handleResponse(Message message) {
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.what == 1) {
            hideWaitingDialog();
            updateData(message.arg1, (ArrayList) baseModel.obj);
        }
    }

    @Override // com.one.tomato.net.ResponseObserver, com.one.tomato.base.BaseActivity
    public boolean handleResponseError(Message message) {
        hideWaitingDialog();
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.what == 1) {
            if (message.arg1 != 1) {
                this.adapter.loadMoreFail();
            }
            if (this.adapter.getData().size() == 0) {
                this.adapter.setEmptyViewState(1, null);
            }
        }
        return true;
    }

    private void updateData(int i, ArrayList<ExchangeList> arrayList) {
        boolean z = true;
        if (arrayList == null || arrayList.isEmpty()) {
            if (i == 1) {
                this.refreshLayout.finishRefresh();
                this.adapter.setEmptyViewState(2, null);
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
