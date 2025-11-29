package com.one.cucumber.p292ui.mine;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.support.p019v4.content.ContextCompat;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.Editable;
import android.text.Html;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.Classify;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.widget.GridItemDecoration;
import java.util.ArrayList;

/* renamed from: com.one.cucumber.ui.mine.UploadClassifyActivity */
/* loaded from: classes4.dex */
public class UploadClassifyActivity extends BaseActivity implements TextWatcher, BaseQuickAdapter.OnItemClickListener {

    /* renamed from: a */
    private EditText f33283a;

    /* renamed from: b */
    private RecyclerView f33284b;

    /* renamed from: c */
    private RecyclerView f33285c;

    /* renamed from: d */
    private BaseQuickAdapter<Classify, BaseViewHolder> f33286d;

    /* renamed from: e */
    private BaseQuickAdapter<Classify, BaseViewHolder> f33287e;

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    /* renamed from: a */
    public static void m38803a(Activity activity, int i) {
        activity.startActivityForResult(new Intent(activity, UploadClassifyActivity.class), i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        initView();
        m38804a();
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initView() {
        super.initView();
        this.f33283a.addTextChangedListener(this);
        this.f33286d = new BaseQuickAdapter<Classify, BaseViewHolder>(C8607R.C8611layout.item_search) { // from class: com.one.cucumber.ui.mine.UploadClassifyActivity.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void convert(BaseViewHolder baseViewHolder, Classify classify) {
                baseViewHolder.setText(C8607R.C8610id.tv_label, Html.fromHtml(classify.getClsName()));
            }
        };
        this.f33287e = new BaseQuickAdapter<Classify, BaseViewHolder>(17367043) { // from class: com.one.cucumber.ui.mine.UploadClassifyActivity.2
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void convert(BaseViewHolder baseViewHolder, Classify classify) {
                TextView textView = (TextView) baseViewHolder.getView(16908308);
                textView.setText(Html.fromHtml(classify.getClsName()));
                textView.setTextColor(ContextCompat.getColor(UploadClassifyActivity.this, C8607R.color.dd_title));
            }
        };
        this.f33286d.setOnItemClickListener(this);
        this.f33287e.setOnItemClickListener(this);
        this.f33284b.setLayoutManager(new GridLayoutManager(this, 4));
        this.f33285c.setLayoutManager(new LinearLayoutManager(this));
        GridItemDecoration a = new GridItemDecoration.C10933a(this).m35328d(C8607R.dimen.dimen_10).m35333a(C8607R.color.layer_background).m35332a(true).m35335a();
        GridItemDecoration a2 = new GridItemDecoration.C10933a(this).m35328d(C8607R.dimen.dimen_1).m35333a(C8607R.color.line).m35332a(true).m35335a();
        this.f33284b.addItemDecoration(a);
        this.f33285c.addItemDecoration(a2);
        this.f33284b.setAdapter(this.f33286d);
        this.f33285c.setAdapter(this.f33287e);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_actor;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f33283a = (EditText) findViewById(C8607R.C8610id.et_search);
        this.f33284b = (RecyclerView) findViewById(C8607R.C8610id.grid_recycler_view);
        this.f33285c = (RecyclerView) findViewById(C8607R.C8610id.line_recycler_view);
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.iv_back);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == C8607R.C8610id.iv_back) {
            finish();
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        int i = 8;
        this.f33284b.setVisibility(TextUtils.isEmpty(editable) ? 0 : 8);
        RecyclerView recyclerView = this.f33285c;
        if (!TextUtils.isEmpty(editable)) {
            i = 0;
        }
        recyclerView.setVisibility(i);
        ArrayList arrayList = new ArrayList(this.f33286d.getData());
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (((Classify) arrayList.get(i2)).getClsName().contains(editable.toString())) {
                arrayList2.add(arrayList.get(i2));
            }
        }
        this.f33287e.setNewData(arrayList2);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Intent intent = new Intent();
        intent.putExtra("result", (Classify) baseQuickAdapter.getData().get(i));
        setResult(-1, intent);
        finish();
    }

    /* renamed from: a */
    private void m38804a() {
        C8940b.m41306a(C8915i.f29367m, Classify.class).m41254a(4).m41253a(new RequestCallback<Classify>() { // from class: com.one.cucumber.ui.mine.UploadClassifyActivity.3
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<Classify> baseModel2, boolean z) {
                UploadClassifyActivity.this.f33286d.setNewData(baseModel2.dataList);
            }
        });
    }
}
