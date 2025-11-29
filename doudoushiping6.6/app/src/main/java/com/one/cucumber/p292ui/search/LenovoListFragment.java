package com.one.cucumber.p292ui.search;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Message;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseFragment;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.LenovoBean;
import com.one.cucumber.entity.event.SearchEvent;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.widget.GridItemDecoration;
import com.tomatolive.library.utils.ConstantUtils;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.one.cucumber.ui.search.LenovoListFragment */
/* loaded from: classes4.dex */
public class LenovoListFragment extends BaseFragment implements BaseQuickAdapter.OnItemClickListener {

    /* renamed from: a */
    public static final int f33927a = 1001;

    /* renamed from: b */
    RecyclerView f33928b;

    /* renamed from: c */
    BaseQuickAdapter<String, BaseViewHolder> f33929c;

    /* renamed from: d */
    private List<String> f33930d;

    /* renamed from: e */
    private List<String> f33931e;

    /* renamed from: f */
    private String f33932f;

    /* renamed from: a */
    public static LenovoListFragment m38183a() {
        return new LenovoListFragment();
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f33930d = new ArrayList();
        this.f33931e = new ArrayList();
        this.f33929c = new BaseQuickAdapter<String, BaseViewHolder>(C8607R.C8611layout.item_lenovo, this.f33930d) { // from class: com.one.cucumber.ui.search.LenovoListFragment.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void convert(BaseViewHolder baseViewHolder, String str) {
                baseViewHolder.setText(C8607R.C8610id.tv_search_word, Html.fromHtml(str));
            }
        };
        this.f33929c.setOnItemClickListener(this);
        this.f33928b.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f33928b.addItemDecoration(new GridItemDecoration.C10933a(getActivity()).m35328d(C8607R.dimen.dimen_1).m35333a(C8607R.color.line).m35332a(true).m35335a());
        this.f33928b.setAdapter(this.f33929c);
    }

    /* renamed from: a */
    public void m38180a(ArrayList<String> arrayList) {
        this.f33930d = arrayList;
        this.f33929c.notifyDataSetChanged();
    }

    /* renamed from: a */
    public void m38181a(String str) {
        this.f33932f = str;
        m38179b(str);
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.what == 1001) {
            m38178b((ArrayList) baseModel.obj);
        }
    }

    /* renamed from: b */
    private void m38178b(ArrayList<LenovoBean> arrayList) {
        String a = m38182a(C8607R.color.theme, getContext());
        if (arrayList.size() > 0) {
            this.f33930d = arrayList.get(0).getSearchList();
            this.f33931e.clear();
            this.f33931e.addAll(arrayList.get(0).getSearchList());
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < this.f33930d.size(); i++) {
                String[] split = (this.f33930d.get(i) + ConstantUtils.PLACEHOLDER_STR_ONE).split(this.f33932f);
                if (split.length > 0) {
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < split.length; i2++) {
                        if (i2 != split.length - 1) {
                            sb.append(split[i2]);
                            sb.append("<font color=\"" + a + "\">");
                            sb.append(this.f33932f);
                            sb.append("</font>");
                        } else {
                            sb.append(split[i2]);
                        }
                    }
                    arrayList2.add(sb.toString());
                } else if (TextUtils.equals(this.f33930d.get(i), this.f33932f)) {
                    arrayList2.add("<font color=\"" + a + "\">" + this.f33932f + "</font>");
                }
            }
            this.f33930d.clear();
            this.f33930d.addAll(arrayList2);
            this.f33929c.setNewData(arrayList2);
        }
    }

    /* renamed from: a */
    public static String m38182a(int i, Context context) {
        StringBuffer stringBuffer = new StringBuffer();
        int color = context.getResources().getColor(i);
        stringBuffer.append("#");
        stringBuffer.append(Integer.toHexString(Color.red(color)));
        stringBuffer.append(Integer.toHexString(Color.green(color)));
        stringBuffer.append(Integer.toHexString(Color.blue(color)));
        return stringBuffer.toString();
    }

    /* renamed from: b */
    private void m38179b(String str) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29121Q);
        cucumberParams.addParameter("q", str);
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(this, 1001, new TypeToken<ArrayList<LenovoBean>>() { // from class: com.one.cucumber.ui.search.LenovoListFragment.2
        }.getType()));
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        EventBus.getDefault().post(new SearchEvent(1003, this.f33931e.get(i)));
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_lenovo_list;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f33928b = (RecyclerView) findViewById(C8607R.C8610id.recyclerView);
    }
}
