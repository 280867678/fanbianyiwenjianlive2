package com.one.cucumber.p292ui.classify;

import android.os.Bundle;
import android.os.Message;
import android.support.annotation.AbstractC0209ag;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.C8775e;
import com.one.cucumber.base.BaseFragment;
import com.one.cucumber.constants.AbstractC8904e;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.ClassifyDetail;
import com.one.cucumber.entity.GridItem;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.p292ui.NavActivity;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.utils.C10624ag;
import com.scwang.smartrefresh.layout.footer.ClassicsFooter;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11542e;
import com.tomatolive.library.http.RequestParams;
import java.util.ArrayList;

/* renamed from: com.one.cucumber.ui.classify.ClassifyListFragment */
/* loaded from: classes4.dex */
public class ClassifyListFragment extends BaseFragment {

    /* renamed from: d */
    public static final String f31316d = "BEAN";

    /* renamed from: v */
    private static final int f31317v = 1;

    /* renamed from: a */
    RelativeLayout f31318a;

    /* renamed from: b */
    TextView f31319b;

    /* renamed from: c */
    TextView f31320c;

    /* renamed from: e */
    public int f31321e;

    /* renamed from: f */
    protected ClassicsFooter f31322f;

    /* renamed from: g */
    private GridView f31323g;

    /* renamed from: h */
    private int f31324h;

    /* renamed from: i */
    private ArrayList<GridItem> f31325i;

    /* renamed from: j */
    private int f31326j;

    /* renamed from: k */
    private C8775e f31327k;

    /* renamed from: l */
    private int f31328l;

    /* renamed from: m */
    private int f31329m;

    /* renamed from: n */
    private int f31330n;

    /* renamed from: o */
    private int f31331o;

    /* renamed from: p */
    private int f31332p;

    /* renamed from: q */
    private int f31333q = 1;

    /* renamed from: r */
    private int f31334r = 10;

    /* renamed from: s */
    private int f31335s = 0;

    /* renamed from: t */
    private boolean f31336t = false;

    /* renamed from: u */
    private AbstractC11536j f31337u;

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        this.f31324h = 2;
        this.f31326j = 100;
        this.f31328l = 10;
        this.f31329m = AbstractC8904e.AbstractC8906b.f28976a;
        this.f31330n = AbstractC8904e.AbstractC8906b.f28977b;
        this.f31331o = 1;
    }

    /* renamed from: a */
    public void m40160a(int i, int i2) {
        this.f31332p = i;
        this.f31321e = i2;
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.f31323g.setNumColumns(this.f31324h);
        this.f31325i = new ArrayList<>();
        this.f31327k = new C8775e(this.mContext, C8607R.C8611layout.item_grid_view, this.f31325i, 1005, this.f31329m, this.f31330n, this.f31331o);
        this.f31323g.setAdapter((ListAdapter) this.f31327k);
        this.f31323g.setOnItemClickListener(this.f31327k);
        int i = this.f31328l;
        if (i != 0) {
            this.f31323g.setHorizontalSpacing(i);
        }
        this.f31322f = (ClassicsFooter) onCreateView.findViewById(C8607R.C8610id.footer);
        this.f31337u.mo33373a(new AbstractC11542e() { // from class: com.one.cucumber.ui.classify.ClassifyListFragment.1
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11539b
            public void onLoadMore(AbstractC11536j jVar) {
                jVar.getLayout().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.classify.ClassifyListFragment.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ClassifyListFragment.this.m40158b();
                    }
                }, 500L);
            }

            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11541d
            public void onRefresh(final AbstractC11536j jVar) {
                jVar.getLayout().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.classify.ClassifyListFragment.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        jVar.mo33368b(true);
                        ClassifyListFragment.this.m40161a();
                    }
                }, 500L);
            }
        });
        m40157b(this.f31333q, this.f31334r);
        return onCreateView;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseFragment
    public void onLazyLoad() {
        super.onLazyLoad();
        m40157b(this.f31333q, this.f31334r);
    }

    /* renamed from: a */
    protected void m40161a() {
        this.f31333q = 1;
        m40157b(this.f31333q, this.f31334r);
        this.f31336t = false;
    }

    /* renamed from: b */
    protected void m40158b() {
        int i = this.f31333q;
        if (i < this.f31335s) {
            this.f31333q = i + 1;
            m40157b(this.f31333q, this.f31334r);
            this.f31336t = true;
            return;
        }
        this.f31337u.mo33328t(true);
    }

    /* renamed from: c */
    public C8775e m40156c() {
        return this.f31327k;
    }

    /* renamed from: d */
    public void m40155d() {
        this.f31327k.notifyDataSetChanged();
    }

    /* renamed from: b */
    public void m40157b(int i, int i2) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29123S);
        int i3 = this.f31332p;
        if (i3 != -1) {
            cucumberParams.addParameter(NavActivity.f31012a, Integer.valueOf(i3));
        }
        cucumberParams.addParameter("filter", Integer.valueOf(this.f31321e));
        cucumberParams.addParameter(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(i));
        cucumberParams.addParameter(RequestParams.PAGE_SIZE, Integer.valueOf(i2));
        cucumberParams.setAsJsonContent(true);
        C10624ag.m36654d(cucumberParams.toString());
        cucumberParams.get(new CucumberCallback(this, 1, new TypeToken<ArrayList<ClassifyDetail>>() { // from class: com.one.cucumber.ui.classify.ClassifyListFragment.2
        }.getType()));
    }

    /* renamed from: a */
    public void m40159a(ArrayList<ClassifyDetail> arrayList) {
        this.f31337u.mo33366c();
        if (this.f31333q == this.f31335s) {
            this.f31337u.mo33355f();
            this.f31337u.mo33328t(true);
        } else {
            this.f31337u.mo33328t(false);
            this.f31337u.mo33363d();
        }
        if (!this.f31336t) {
            this.f31325i.clear();
            this.f31336t = false;
        }
        if (arrayList == null || arrayList.size() == 0) {
            this.f31318a.setVisibility(0);
            this.f31319b.setText("暂无影片数据，管理员处理中请");
            this.f31320c.setText("稍后再试！");
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            GridItem gridItem = new GridItem();
            gridItem.setImage(arrayList.get(i).getCover());
            gridItem.setMovid(arrayList.get(i).getId());
            gridItem.setTitle(arrayList.get(i).getMovName());
            this.f31325i.add(gridItem);
        }
        this.f31327k.m41633a(this.f31325i);
        this.f31327k.notifyDataSetChanged();
        this.f31318a.setVisibility(8);
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.what == 1) {
            this.f31335s = baseModel.pageCount;
            m40159a((ArrayList) baseModel.obj);
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_classify_list;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f31323g = (GridView) findViewById(C8607R.C8610id.grid_view);
        this.f31318a = (RelativeLayout) findViewById(C8607R.C8610id.search_empty_view);
        this.f31319b = (TextView) findViewById(C8607R.C8610id.search_label_top);
        this.f31320c = (TextView) findViewById(C8607R.C8610id.search_label_bottom);
        this.f31337u = (AbstractC11536j) findViewById(C8607R.C8610id.refreshLayout);
    }
}
