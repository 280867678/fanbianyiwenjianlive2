package com.niming.weipa.ui.record_video.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.z0;
import com.niming.baseadapter.a;
import com.niming.framework.b.g;
import com.niming.framework.net.Result;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.LabelTagInfoModel;
import com.niming.weipa.widget.f;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class ChooseTopicActivity extends BaseActivity {
    public static final int p0 = 111;
    public static final int q0 = 112;
    public static final String r0 = "LabelTagInfoModel_List_String";
    public static final int s0 = 4;
    private com.niming.weipa.ui.record_video.a.a o0;
    @BindView(R.id.recyclerView2)
    RecyclerView recyclerView;
    @BindView(R.id.titleView2)
    TitleView title;
    @BindView(R.id.tvSelectedNum)
    TextView tvSelectedNum;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String a2 = g.a(ChooseTopicActivity.this.d());
            Intent intent = new Intent();
            intent.putExtra(ChooseTopicActivity.r0, a2);
            ChooseTopicActivity.this.setResult(112, intent);
            ChooseTopicActivity.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b implements a.b {
        b() {
        }

        @Override // com.niming.baseadapter.a.b
        public void a(int i, int i2, int i3) {
            LabelTagInfoModel labelTagInfoModel = ChooseTopicActivity.this.o0.getData().get(i);
            if (labelTagInfoModel.isSelected()) {
                labelTagInfoModel.setSelected(false);
            } else if (ChooseTopicActivity.this.c() < 4) {
                labelTagInfoModel.setSelected(true);
            } else {
                ToastUtils.d("最多选择4个标签呢");
            }
            TextView textView = ChooseTopicActivity.this.tvSelectedNum;
            textView.setText(ChooseTopicActivity.this.c() + "/4完成");
            ChooseTopicActivity.this.o0.notifyItemChanged(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class c extends com.niming.weipa.e.a {
        c() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            ChooseTopicActivity.this.hideLoading();
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(Result result) {
            ChooseTopicActivity.this.hideLoading();
            if (result.isOk()) {
                ChooseTopicActivity.this.o0.replaceAll(g.a(result.getData(), LabelTagInfoModel.class));
                return;
            }
            ToastUtils.d(result.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<LabelTagInfoModel> d() {
        ArrayList arrayList = new ArrayList();
        for (LabelTagInfoModel labelTagInfoModel : this.o0.getData()) {
            if (labelTagInfoModel.isSelected()) {
                arrayList.add(labelTagInfoModel);
            }
        }
        return arrayList;
    }

    private void g() {
        this.tvSelectedNum.setOnClickListener(new a());
    }

    private void h() {
        this.o0 = new com.niming.weipa.ui.record_video.a.a(this.activity, true);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this.activity));
        this.recyclerView.setAdapter(this.o0);
        f fVar = new f(z0.a(14.0f));
        fVar.b(true);
        fVar.d(true);
        this.recyclerView.addItemDecoration(fVar);
        this.o0.setOnItemClickListener(new b());
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return R.layout.activity_choose_topic;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(Bundle bundle) {
        super.initView(bundle);
        initTitle(this.title, "添加标签");
        this.tvSelectedNum.setText("0/4完成");
        h();
        b();
        showLoading();
        g();
    }

    public static void a(Activity activity) {
        activity.startActivityForResult(new Intent(activity, ChooseTopicActivity.class), 111);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int c() {
        int i = 0;
        for (LabelTagInfoModel labelTagInfoModel : this.o0.getData()) {
            if (labelTagInfoModel.isSelected()) {
                i++;
            }
        }
        return i;
    }

    public void b() {
        com.niming.weipa.e.c.b().t(new c());
    }
}
