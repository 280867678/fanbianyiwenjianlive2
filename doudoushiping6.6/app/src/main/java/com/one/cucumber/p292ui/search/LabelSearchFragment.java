package com.one.cucumber.p292ui.search;

import android.os.Bundle;
import android.os.Message;
import android.support.annotation.AbstractC0209ag;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseFragment;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.LabelSearch;
import com.one.cucumber.entity.event.LabelSearchEvent;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.zhy.view.flowlayout.AbstractC17453b;
import com.zhy.view.flowlayout.FlowLayout;
import com.zhy.view.flowlayout.TagFlowLayout;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* renamed from: com.one.cucumber.ui.search.LabelSearchFragment */
/* loaded from: classes4.dex */
public class LabelSearchFragment extends BaseFragment {

    /* renamed from: i */
    private static final int f33892i = 1;

    /* renamed from: a */
    private LinearLayout f33893a;

    /* renamed from: b */
    private LinearLayout f33894b;

    /* renamed from: c */
    private LinearLayout f33895c;

    /* renamed from: d */
    private TagFlowLayout f33896d;

    /* renamed from: e */
    private TagFlowLayout f33897e;

    /* renamed from: f */
    private TagFlowLayout f33898f;

    /* renamed from: g */
    private ArrayList<LabelSearch> f33899g;

    /* renamed from: h */
    private ArrayList<LabelSearch.SubclassBean> f33900h;

    /* renamed from: j */
    private boolean f33901j = false;

    /* renamed from: a */
    public ArrayList<LabelSearch.SubclassBean> m38205a() {
        return this.f33900h;
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        m38202b();
        this.f33900h = new ArrayList<>();
        return onCreateView;
    }

    /* renamed from: b */
    public void m38202b() {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29377w);
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(this, 1, new TypeToken<ArrayList<LabelSearch>>() { // from class: com.one.cucumber.ui.search.LabelSearchFragment.1
        }.getType()));
    }

    /* renamed from: a */
    public void m38203a(ArrayList<LabelSearch> arrayList) {
        if (arrayList != null) {
            LabelSearch labelSearch = new LabelSearch();
            labelSearch.setPname("全部");
            ArrayList<LabelSearch.SubclassBean> arrayList2 = new ArrayList<>();
            for (int i = 0; i < arrayList.size(); i++) {
                arrayList2.addAll(arrayList.get(i).getSubclass());
            }
            labelSearch.setSubclass(arrayList2);
            arrayList.add(0, labelSearch);
            if (arrayList.size() > 3) {
                this.f33899g = (ArrayList) arrayList.subList(0, 3);
            } else {
                this.f33899g = arrayList;
            }
            m38200c();
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.what == 1) {
            m38203a((ArrayList) baseModel.obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.ui.search.LabelSearchFragment$2 */
    /* loaded from: classes4.dex */
    public class C100872 extends AbstractC17453b<LabelSearch> {

        /* renamed from: a */
        final LayoutInflater f33903a;

        C100872(List list) {
            super(list);
            this.f33903a = LayoutInflater.from(LabelSearchFragment.this.getActivity());
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public View mo18231a(FlowLayout flowLayout, int i, LabelSearch labelSearch) {
            TextView textView = (TextView) this.f33903a.inflate(C8607R.C8611layout.label_search_textview_left, (ViewGroup) LabelSearchFragment.this.f33896d, false);
            textView.setText(labelSearch.getPname());
            return textView;
        }

        @Override // com.zhy.view.flowlayout.AbstractC17453b
        /* renamed from: a */
        public void mo18233a(int i, View view) {
            super.mo18233a(i, view);
            final ArrayList<LabelSearch.SubclassBean> subclass = ((LabelSearch) LabelSearchFragment.this.f33899g.get(i)).getSubclass();
            LabelSearchFragment.this.f33897e.setAdapter(new AbstractC17453b<LabelSearch.SubclassBean>(subclass) { // from class: com.one.cucumber.ui.search.LabelSearchFragment.2.1
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public View mo18231a(FlowLayout flowLayout, int i2, LabelSearch.SubclassBean subclassBean) {
                    TextView textView = (TextView) C100872.this.f33903a.inflate(C8607R.C8611layout.label_search_textview, (ViewGroup) LabelSearchFragment.this.f33894b, false);
                    textView.setText(subclassBean.getName());
                    return textView;
                }

                @Override // com.zhy.view.flowlayout.AbstractC17453b
                /* renamed from: a */
                public void mo18233a(int i2, View view2) {
                    super.mo18233a(i2, view2);
                    if (!LabelSearchFragment.this.f33900h.contains(subclass.get(i2))) {
                        LabelSearchFragment.this.f33900h.add(subclass.get(i2));
                    }
                    LabelSearchFragment.this.f33898f.setAdapter(new AbstractC17453b<LabelSearch.SubclassBean>(LabelSearchFragment.this.f33900h) { // from class: com.one.cucumber.ui.search.LabelSearchFragment.2.1.1
                        /* renamed from: a  reason: avoid collision after fix types in other method */
                        public View mo18231a(FlowLayout flowLayout, int i3, LabelSearch.SubclassBean subclassBean) {
                            TextView textView = (TextView) C100872.this.f33903a.inflate(C8607R.C8611layout.label_search_textview_bottom, (ViewGroup) LabelSearchFragment.this.f33895c, false);
                            textView.setText(subclassBean.getName());
                            return textView;
                        }

                        @Override // com.zhy.view.flowlayout.AbstractC17453b
                        /* renamed from: a */
                        public void mo18233a(int i3, View view3) {
                            super.mo18233a(i3, view3);
                            LabelSearchFragment.this.m38198d();
                            int id = ((LabelSearch.SubclassBean) this.f55585e.get(i3)).getId();
                            ArrayList arrayList = (ArrayList) LabelSearchFragment.this.f33897e.getAdapter().f55585e;
                            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                                if (id == ((LabelSearch.SubclassBean) arrayList.get(i4)).getId()) {
                                    LabelSearchFragment.this.f33897e.f55567d.remove(Integer.valueOf(i4));
                                    LabelSearchFragment.this.f33897e.getAdapter().m18230a(LabelSearchFragment.this.f33897e.f55567d);
                                }
                            }
                            this.f55585e.remove(i3);
                            LabelSearchFragment.this.m38198d();
                            m18226c();
                        }
                    });
                    LabelSearchFragment.this.m38198d();
                }

                @Override // com.zhy.view.flowlayout.AbstractC17453b
                /* renamed from: b */
                public void mo18227b(int i2, View view2) {
                    super.mo18227b(i2, view2);
                    int id = ((LabelSearch.SubclassBean) this.f55585e.get(i2)).getId();
                    ArrayList arrayList = (ArrayList) LabelSearchFragment.this.f33898f.getAdapter().f55585e;
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        if (id == ((LabelSearch.SubclassBean) arrayList.get(i3)).getId()) {
                            LabelSearchFragment.this.f33898f.getAdapter().f55585e.remove(i3);
                            LabelSearchFragment.this.f33898f.getAdapter().m18226c();
                            LabelSearchFragment.this.m38198d();
                            return;
                        }
                    }
                }
            });
            if (!(LabelSearchFragment.this.f33900h == null || LabelSearchFragment.this.f33900h.size() == 0)) {
                HashSet hashSet = new HashSet();
                for (int i2 = 0; i2 < LabelSearchFragment.this.f33900h.size(); i2++) {
                    int id = ((LabelSearch.SubclassBean) LabelSearchFragment.this.f33900h.get(i2)).getId();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= LabelSearchFragment.this.f33897e.getAdapter().f55585e.size()) {
                            break;
                        } else if (id == ((LabelSearch.SubclassBean) LabelSearchFragment.this.f33897e.getAdapter().f55585e.get(i3)).getId()) {
                            hashSet.add(Integer.valueOf(i3));
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
                if (hashSet.size() != 0) {
                    LabelSearchFragment.this.f33897e.getAdapter().m18230a(hashSet);
                }
            }
        }
    }

    /* renamed from: c */
    public void m38200c() {
        C100872 r0 = new C100872(this.f33899g);
        r0.m18229a(0);
        this.f33896d.setAdapter(r0);
    }

    /* renamed from: d */
    public void m38198d() {
        if (this.f33898f.getAdapter().f55585e.size() == 0) {
            EventBus.getDefault().post(new LabelSearchEvent(false));
        } else {
            EventBus.getDefault().post(new LabelSearchEvent(true));
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_label_search;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f33893a = (LinearLayout) findViewById(C8607R.C8610id.label_left);
        this.f33894b = (LinearLayout) findViewById(C8607R.C8610id.label_right);
        this.f33895c = (LinearLayout) findViewById(C8607R.C8610id.label_bottom);
        this.f33896d = (TagFlowLayout) findViewById(C8607R.C8610id.label_left_text);
        this.f33897e = (TagFlowLayout) findViewById(C8607R.C8610id.label_right_text);
        this.f33898f = (TagFlowLayout) findViewById(C8607R.C8610id.label_bottom_text);
    }
}
