package com.lingrui.app.ui.activity.my;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.alibaba.android.arouter.launcher.ARouter;
import com.jaeger.library.StatusBarUtil;
import com.lingrui.app.base.BaseActivity;
import com.lingrui.app.base.BaseApplication;
import com.lingrui.app.base.Constant;
import com.lingrui.app.entity.HistoryPlayer;
import com.lingrui.app.ui.activity.my.HistoricalRecordActivity;
import com.lingrui.app.utils.GlideUtils;
import com.lingrui.app.utils.TimeUtils;
import com.shuiqiuyingshi.pvod.R;
import com.zhy.adapter.recyclerview.CommonAdapter;
import com.zhy.adapter.recyclerview.base.ViewHolder;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes6.dex */
public class HistoricalRecordActivity extends BaseActivity implements SwipeRefreshLayout.OnRefreshListener {
    @BindView(R.id.empty_view)
    LinearLayout emptyView;
    private CommonAdapter<HistoryPlayer> historicalRecordCommonAdapter;
    private List<HistoryPlayer> historyPlayerList;
    @BindView(R.id.recyclerView)
    RecyclerView recyclerView;
    @BindView(R.id.swipeRefreshLayout)
    SwipeRefreshLayout swipeRefreshLayout;
    @BindView(R.id.tv_empty_content)
    TextView tvEmptyContent;

    public static /* synthetic */ void lambda$showDeleteDialog$1(DialogInterface dialogInterface, int i) {
    }

    @Override // com.lingrui.app.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_historical_record);
        ButterKnife.bind(this);
        setLeftImage();
        EventBus.getDefault().register(this);
        setTitle(getString(R.string.historical_record));
        setRightTextView(getString(R.string.empty), "#A2A2A2");
        initView();
    }

    private void initView() {
        this.swipeRefreshLayout.setOnRefreshListener(this);
        List<HistoryPlayer> list = this.historyPlayerList;
        if (list != null) {
            list.clear();
        }
        List<HistoryPlayer> list2 = BaseApplication.getDaoSession().getHistoryPlayerDao().queryBuilder().list();
        this.historyPlayerList = list2;
        if (list2 != null && list2.size() > 0) {
            Collections.reverse(this.historyPlayerList);
        }
        List<HistoryPlayer> list3 = this.historyPlayerList;
        if (list3 != null && list3.size() > 0) {
            this.emptyView.setVisibility(8);
            this.recyclerView.setVisibility(0);
            this.historicalRecordCommonAdapter = new AnonymousClass1(this, R.layout.historical_record_rv_item, this.historyPlayerList);
            this.recyclerView.setLayoutManager(new LinearLayoutManager(this));
            this.recyclerView.setAdapter(this.historicalRecordCommonAdapter);
            return;
        }
        this.recyclerView.setVisibility(8);
        this.emptyView.setVisibility(0);
        this.tvEmptyContent.setText("您还没有观看过影片～");
    }

    /* renamed from: com.lingrui.app.ui.activity.my.HistoricalRecordActivity$1 */
    /* loaded from: classes6.dex */
    public class AnonymousClass1 extends CommonAdapter<HistoryPlayer> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, int i, List list) {
            super(context, i, list);
            HistoricalRecordActivity.this = r1;
        }

        @Override // com.zhy.adapter.recyclerview.CommonAdapter
        public void convert(ViewHolder viewHolder, final HistoryPlayer historyPlayer, int i) {
            String str;
            GlideUtils.showCirBgImageFour(HistoricalRecordActivity.this, (ImageView) viewHolder.getView(R.id.iv_image), historyPlayer.getVodPic());
            if (historyPlayer.getTypeId() == 2 || historyPlayer.getTypeId() == 4 || historyPlayer.getTypeId() == 15 || historyPlayer.getTypeId() == 16) {
                str = "第" + historyPlayer.getWatchThe() + "集";
            } else {
                str = historyPlayer.getWatchThe();
            }
            viewHolder.setText(R.id.tv_name, historyPlayer.getVodName() + "   " + str);
            viewHolder.setText(R.id.tv_time, TimeUtils.stringForTime((long) historyPlayer.getVodCurrentTime()));
            ((TextView) viewHolder.getView(R.id.tv_remain_time)).setText("剩余" + TimeUtils.stringForTime((long) historyPlayer.getVodRemainTime()));
            viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.lingrui.app.ui.activity.my.-$$Lambda$HistoricalRecordActivity$1$3RpA-zuCA1rhGBBpUcNVandWo7M
                {
                    HistoricalRecordActivity.AnonymousClass1.this = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HistoricalRecordActivity.AnonymousClass1.this.lambda$convert$0$HistoricalRecordActivity$1(historyPlayer, view);
                }
            });
        }

        public /* synthetic */ void lambda$convert$0$HistoricalRecordActivity$1(HistoryPlayer historyPlayer, View view) {
            ARouter.getInstance().build(Constant.ACTIVITY_URL_VIDEO).withInt("id", historyPlayer.getVodId()).withInt("typeId", historyPlayer.getTypeId()).withInt("continuePosition", historyPlayer.getCurrentPosition()).withInt("currentPositionWhenPlaying", historyPlayer.getVodCurrentTime()).navigation(HistoricalRecordActivity.this, 99);
        }
    }

    @Override // com.lingrui.app.base.BaseActivity
    public void rightTextView(View view) {
        super.rightTextView(view);
        showDeleteDialog();
    }

    private void showDeleteDialog() {
        AlertDialog show = new AlertDialog.Builder(this).setMessage(R.string.clear_historical_record).setPositiveButton(R.string.empty, new DialogInterface.OnClickListener() { // from class: com.lingrui.app.ui.activity.my.-$$Lambda$HistoricalRecordActivity$K5cpvByaIOv8sy_qeUUIBnxNd6g
            {
                HistoricalRecordActivity.this = this;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                HistoricalRecordActivity.this.lambda$showDeleteDialog$0$HistoricalRecordActivity(dialogInterface, i);
            }
        }).setNegativeButton(R.string.think_again, $$Lambda$HistoricalRecordActivity$7QNqq37p5L4B2WK38ec26XgkP0.INSTANCE).show();
        show.getButton(-1).setTextColor(getResources().getColor(R.color.movie_filter_select));
        show.getButton(-2).setTextColor(getResources().getColor(R.color.tab_un_select));
        try {
            Field declaredField = AlertDialog.class.getDeclaredField("mAlert");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(show);
            Objects.requireNonNull(obj);
            Field declaredField2 = obj.getClass().getDeclaredField("mMessageView");
            declaredField2.setAccessible(true);
            TextView textView = (TextView) declaredField2.get(obj);
            Objects.requireNonNull(textView);
            textView.setTextColor(getResources().getColor(R.color.tab_select));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public /* synthetic */ void lambda$showDeleteDialog$0$HistoricalRecordActivity(DialogInterface dialogInterface, int i) {
        BaseApplication.getDaoSession().getHistoryPlayerDao().deleteAll();
        CommonAdapter<HistoryPlayer> commonAdapter = this.historicalRecordCommonAdapter;
        if (commonAdapter != null) {
            commonAdapter.notifyDataSetChanged();
        }
        this.emptyView.setVisibility(0);
        this.tvEmptyContent.setText(getString(R.string.historical_record_empty_tip));
        this.recyclerView.setVisibility(8);
        EventBus.getDefault().post("clearHistoricalRecord");
        EventBus.getDefault().post("currentPositionWhenPlaying");
    }

    @Override // com.lingrui.app.base.BaseActivity
    protected void setStatusBar() {
        StatusBarUtil.setColor(this, getResources().getColor(R.color.white), 0);
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
    public void onRefresh() {
        this.swipeRefreshLayout.setRefreshing(false);
        initView();
    }

    @Override // com.lingrui.app.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEvent(String str) {
        if (str.equals("currentPositionWhenPlaying")) {
            List<HistoryPlayer> list = this.historyPlayerList;
            if (list != null) {
                list.clear();
            }
            List<HistoryPlayer> list2 = BaseApplication.getDaoSession().getHistoryPlayerDao().queryBuilder().list();
            this.historyPlayerList = list2;
            if (list2 != null && list2.size() > 0) {
                Collections.reverse(this.historyPlayerList);
            }
            List<HistoryPlayer> list3 = this.historyPlayerList;
            if (list3 != null && list3.size() > 0) {
                this.emptyView.setVisibility(8);
                this.recyclerView.setVisibility(0);
                this.historicalRecordCommonAdapter = new AnonymousClass2(this, R.layout.historical_record_rv_item, this.historyPlayerList);
                this.recyclerView.setLayoutManager(new LinearLayoutManager(this));
                this.recyclerView.setAdapter(this.historicalRecordCommonAdapter);
                return;
            }
            this.recyclerView.setVisibility(8);
            this.emptyView.setVisibility(0);
            this.tvEmptyContent.setText("您还没有观看过影片～");
        }
    }

    /* renamed from: com.lingrui.app.ui.activity.my.HistoricalRecordActivity$2 */
    /* loaded from: classes6.dex */
    public class AnonymousClass2 extends CommonAdapter<HistoryPlayer> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Context context, int i, List list) {
            super(context, i, list);
            HistoricalRecordActivity.this = r1;
        }

        @Override // com.zhy.adapter.recyclerview.CommonAdapter
        public void convert(ViewHolder viewHolder, final HistoryPlayer historyPlayer, int i) {
            GlideUtils.showCirBgImageFour(HistoricalRecordActivity.this, (ImageView) viewHolder.getView(R.id.iv_image), historyPlayer.getVodPic());
            viewHolder.setText(R.id.tv_name, historyPlayer.getVodName() + "   " + historyPlayer.getWatchThe());
            viewHolder.setText(R.id.tv_time, TimeUtils.stringForTime((long) historyPlayer.getVodCurrentTime()));
            ((TextView) viewHolder.getView(R.id.tv_remain_time)).setText("剩余" + TimeUtils.stringForTime((long) historyPlayer.getVodRemainTime()));
            viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.lingrui.app.ui.activity.my.-$$Lambda$HistoricalRecordActivity$2$81rayIu6EbYe5dSJDibCwBBuCbA
                {
                    HistoricalRecordActivity.AnonymousClass2.this = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HistoricalRecordActivity.AnonymousClass2.this.lambda$convert$0$HistoricalRecordActivity$2(historyPlayer, view);
                }
            });
        }

        public /* synthetic */ void lambda$convert$0$HistoricalRecordActivity$2(HistoryPlayer historyPlayer, View view) {
            ARouter.getInstance().build(Constant.ACTIVITY_URL_VIDEO).withInt("id", historyPlayer.getVodId()).withInt("typeId", historyPlayer.getTypeId()).withInt("continuePosition", historyPlayer.getCurrentPosition()).withInt("currentPositionWhenPlaying", historyPlayer.getVodCurrentTime()).navigation(HistoricalRecordActivity.this, 99);
        }
    }
}
