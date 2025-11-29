package com.one.cucumber.p292ui.mine;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.cucumber.C8607R;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.TopicBean;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p282e.C8949d;
import com.one.cucumber.p292ui.topic.TopicDetailsActivity;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewActivity;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.widget.GridItemDecoration;
import com.tomatolive.library.http.RequestParams;
import java.util.ArrayList;
import java.util.Collection;

/* renamed from: com.one.cucumber.ui.mine.TopicListActivity */
/* loaded from: classes4.dex */
public class TopicListActivity extends BaseRecyclerViewActivity implements BaseQuickAdapter.OnItemClickListener {

    /* renamed from: h */
    private static AbstractC9913a f33270h = null;

    /* renamed from: i */
    private static int f33271i = 0;

    /* renamed from: j */
    private static int f33272j = 1001;

    /* renamed from: k */
    private static int f33273k = 1002;

    /* renamed from: l */
    private TextView f33274l;

    /* renamed from: m */
    private TextView f33275m;

    /* renamed from: n */
    private int f33276n = 1;

    /* renamed from: o */
    private BaseQuickAdapter<TopicBean, BaseViewHolder> f33277o;

    /* renamed from: com.one.cucumber.ui.mine.TopicListActivity$a */
    /* loaded from: classes4.dex */
    public interface AbstractC9913a {
        void callback(TopicBean topicBean);
    }

    /* renamed from: a */
    static /* synthetic */ int m38813a(TopicListActivity topicListActivity) {
        int i = topicListActivity.f33276n + 1;
        topicListActivity.f33276n = i;
        return i;
    }

    /* renamed from: a */
    public static void m38815a(Context context) {
        context.startActivity(new Intent(context, TopicListActivity.class));
    }

    /* renamed from: a */
    public static void m38814a(Context context, AbstractC9913a aVar) {
        f33270h = aVar;
        f33271i = f33272j;
        context.startActivity(new Intent(context, TopicListActivity.class));
    }

    /* renamed from: b */
    public static void m38812b(Context context) {
        f33271i = f33273k;
        context.startActivity(new Intent(context, TopicListActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewActivity, com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        initView();
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initView() {
        super.initView();
        int i = f33271i;
        if (i == f33272j) {
            this.f33274l.setText("选择话题");
            this.f33275m.setText("取消话题");
            this.f33275m.setVisibility(0);
        } else if (i == f33273k) {
            this.f33274l.setText("全部话题");
            this.f33275m.setVisibility(4);
        }
        this.f33277o = new BaseQuickAdapter<TopicBean, BaseViewHolder>(C8607R.C8611layout.item_talk) { // from class: com.one.cucumber.ui.mine.TopicListActivity.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void convert(BaseViewHolder baseViewHolder, TopicBean topicBean) {
                int i2;
                int i3 = C8607R.C8610id.tv_ranking;
                if (topicBean.getRank() == 1) {
                    i2 = C8607R.C8609drawable.ranked_no1_label;
                } else {
                    i2 = topicBean.getRank() == 2 ? C8607R.C8609drawable.ranked_no2_label : topicBean.getRank() == 3 ? C8607R.C8609drawable.ranked_no3_label : C8607R.C8609drawable.ranked_default_label;
                }
                baseViewHolder.setBackgroundRes(i3, i2);
                baseViewHolder.setText(C8607R.C8610id.tv_ranking, String.valueOf(topicBean.getRank()));
                baseViewHolder.setText(C8607R.C8610id.tv_title, topicBean.getTopicName());
                int i4 = C8607R.C8610id.tv_join_count;
                baseViewHolder.setText(i4, C10724x.m35986e(topicBean.getCount()) + "人参与");
                int i5 = C8607R.C8610id.tv_brow_count;
                baseViewHolder.setText(i5, C10724x.m35986e(topicBean.getBrowCnt()) + "浏览量");
                C8930b.m41336b((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_cover), topicBean.getCover());
            }
        };
        this.f33277o.setOnItemClickListener(this);
        this.f30799f.addItemDecoration(new GridItemDecoration.C10933a(this).m35328d(C8607R.dimen.dp_16).m35333a(C8607R.color.layer_background).m35332a(true).m35335a());
        this.f30799f.setAdapter(this.f33277o);
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.iv_back, C8607R.C8610id.tv_function);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        AbstractC9913a aVar;
        super.onClick(view);
        int id = view.getId();
        if (id == C8607R.C8610id.iv_back) {
            finish();
        } else if (id == C8607R.C8610id.tv_function && (aVar = f33270h) != null) {
            aVar.callback(null);
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewActivity
    /* renamed from: c */
    public void mo36794c() {
        super.mo36794c();
        this.f33276n = 0;
        this.f30796c = 1;
        this.f33277o.getData().clear();
        m38808e();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewActivity
    /* renamed from: d */
    public void mo36793d() {
        super.mo36793d();
        m38808e();
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_talk;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f33274l = (TextView) findViewById(C8607R.C8610id.tv_title);
        this.f33275m = (TextView) findViewById(C8607R.C8610id.tv_function);
    }

    /* renamed from: e */
    private void m38808e() {
        C8949d b = C8940b.m41304b(C8915i.f29303dM, TopicBean.class);
        int i = this.f30796c;
        this.f30796c = i + 1;
        b.m41250a(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(i)).m41250a(RequestParams.PAGE_SIZE, (Object) 10).m41254a(1).m41253a(new RequestCallback<TopicBean>() { // from class: com.one.cucumber.ui.mine.TopicListActivity.2
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<TopicBean> baseModel2, boolean z) {
                ArrayList<TopicBean> arrayList = baseModel2.dataList;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    arrayList.get(i2).setRank(TopicListActivity.m38813a(TopicListActivity.this));
                }
                TopicListActivity.this.f33277o.addData((Collection) baseModel2.dataList);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                TopicListActivity.this.f30798e.mo33366c();
                TopicListActivity.this.f30798e.mo33363d();
            }
        });
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        TopicBean topicBean = (TopicBean) baseQuickAdapter.getData().get(i);
        int i2 = f33271i;
        if (i2 == f33272j) {
            AbstractC9913a aVar = f33270h;
            if (aVar != null) {
                aVar.callback(topicBean);
                finish();
            }
        } else if (i2 == f33273k) {
            TopicDetailsActivity.m37940a(this, topicBean.getId());
        }
    }
}
