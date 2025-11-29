package com.niming.weipa.p298ui.record_video.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.LabelTagInfoModel;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.record_video.adapter.ChooseTopicAdapter;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.niming.weipa.ui.record_video.activity.ChooseTopicActivity */
/* loaded from: classes2.dex */
public class ChooseTopicActivity extends BaseActivity {

    /* renamed from: a */
    public static final int f31834a = 111;

    /* renamed from: b */
    public static final int f31835b = 112;

    /* renamed from: c */
    public static final String f31836c = "LabelTagInfoModel_List_String";

    /* renamed from: d */
    public static final int f31837d = 4;

    /* renamed from: e */
    private ChooseTopicAdapter f31838e;
    @BindView(R.id.recyclerView2)
    RecyclerView recyclerView;
    @BindView(R.id.titleView2)
    TitleView title;
    @BindView(R.id.tvSelectedNum)
    TextView tvSelectedNum;

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_choose_topic;
    }

    /* renamed from: a */
    public static void m7546a(Activity activity) {
        activity.startActivityForResult(new Intent(activity, ChooseTopicActivity.class), 111);
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        initTitle(this.title, "添加标签");
        this.tvSelectedNum.setText("0/4完成");
        m7540d();
        m7547a();
        showLoading();
        m7544b();
    }

    /* renamed from: b */
    private void m7544b() {
        this.tvSelectedNum.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.record_video.activity.ChooseTopicActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String a = JSONUtil.m12170a(ChooseTopicActivity.this.m7542c());
                Intent intent = new Intent();
                intent.putExtra(ChooseTopicActivity.f31836c, a);
                ChooseTopicActivity.this.setResult(112, intent);
                ChooseTopicActivity.this.finish();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public List<LabelTagInfoModel> m7542c() {
        ArrayList arrayList = new ArrayList();
        for (LabelTagInfoModel labelTagInfoModel : this.f31838e.getData()) {
            if (labelTagInfoModel.isSelected()) {
                arrayList.add(labelTagInfoModel);
            }
        }
        return arrayList;
    }

    /* renamed from: d */
    private void m7540d() {
        this.f31838e = new ChooseTopicAdapter(this.activity, true);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this.activity));
        this.recyclerView.setAdapter(this.f31838e);
        SpaceViewItemLine fVar = new SpaceViewItemLine(SizeUtils.m30309a(14.0f));
        fVar.m6066a(true);
        fVar.m6065b(true);
        this.recyclerView.addItemDecoration(fVar);
        this.f31838e.setOnItemClickListener(new BaseAdapter.AbstractC5107a() { // from class: com.niming.weipa.ui.record_video.activity.ChooseTopicActivity.2
            @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
            /* renamed from: a */
            public void mo6818a(int i, int i2, int i3) {
                LabelTagInfoModel labelTagInfoModel = ChooseTopicActivity.this.f31838e.getData().get(i);
                if (labelTagInfoModel.isSelected()) {
                    labelTagInfoModel.setSelected(false);
                } else if (ChooseTopicActivity.this.m7539e() < 4) {
                    labelTagInfoModel.setSelected(true);
                } else {
                    ToastUtils.m30055a("最多选择4个标签呢");
                }
                TextView textView = ChooseTopicActivity.this.tvSelectedNum;
                textView.setText(ChooseTopicActivity.this.m7539e() + "/4完成");
                ChooseTopicActivity.this.f31838e.notifyItemChanged(i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public int m7539e() {
        int i = 0;
        for (LabelTagInfoModel labelTagInfoModel : this.f31838e.getData()) {
            if (labelTagInfoModel.isSelected()) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: a */
    public void m7547a() {
        HttpHelper2.m11293a().m11144z(new AbsHttpCallback() { // from class: com.niming.weipa.ui.record_video.activity.ChooseTopicActivity.3
            @Override // com.niming.weipa.p296d.AbsHttpCallback
            protected void onSuccess(Result result) {
                ChooseTopicActivity.this.hideLoading();
                if (result.isOk()) {
                    ChooseTopicActivity.this.f31838e.replaceAll(JSONUtil.m12168b(result.getData(), LabelTagInfoModel.class));
                    return;
                }
                ToastUtils.m30055a(result.getMessage());
            }

            @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
            public void onFinish() {
                super.onFinish();
                ChooseTopicActivity.this.hideLoading();
            }
        });
    }
}
