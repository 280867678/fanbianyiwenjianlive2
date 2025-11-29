package com.one.cucumber.p292ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.adapter.C8775e;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.constants.AbstractC8904e;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.GridItem;
import com.one.cucumber.entity.Nav;
import com.one.cucumber.entity.NavList;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.p292ui.video.VideoPlayActivity;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.widget.HeaderGridView;
import com.one.cucumber.widget.component.ChannelGridHeaderView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11539b;
import com.scwang.smartrefresh.layout.p317b.AbstractC11541d;
import com.tomatolive.library.http.RequestParams;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.one.cucumber.ui.NavActivity */
/* loaded from: classes4.dex */
public class NavActivity extends BaseActivity {

    /* renamed from: a */
    public static final String f31012a = "clsId";

    /* renamed from: b */
    public static final String f31013b = "navId";

    /* renamed from: c */
    public static final String f31014c = "navCls";

    /* renamed from: d */
    public static final String f31015d = "name";

    /* renamed from: e */
    public static final String f31016e = "type";

    /* renamed from: f */
    public static final String f31017f = "showCenter";

    /* renamed from: i */
    public static final long f31018i = 1000;

    /* renamed from: j */
    private static final int f31019j = 1;

    /* renamed from: k */
    private static final int f31020k = 2;

    /* renamed from: y */
    private static long f31021y;

    /* renamed from: g */
    ArrayList<GridItem> f31023g;

    /* renamed from: h */
    C8775e f31024h;

    /* renamed from: l */
    private int f31025l;

    /* renamed from: m */
    private int f31026m;

    /* renamed from: n */
    private int f31027n;

    /* renamed from: o */
    private String f31028o;

    /* renamed from: s */
    private TextView f31032s;

    /* renamed from: t */
    private ChannelGridHeaderView f31033t;

    /* renamed from: u */
    private HeaderGridView f31034u;

    /* renamed from: v */
    private SmartRefreshLayout f31035v;

    /* renamed from: w */
    private int f31036w;

    /* renamed from: x */
    private String f31037x;

    /* renamed from: z */
    private Gloading.Holder f31038z;

    /* renamed from: p */
    private int f31029p = 1;

    /* renamed from: q */
    private int f31030q = 30;

    /* renamed from: r */
    private int f31031r = 0;

    /* renamed from: A */
    private boolean f31022A = false;

    /* renamed from: a */
    public static void m40359a(Context context, int i, int i2, String str) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - f31021y > 1000) {
            f31021y = currentTimeMillis;
            Bundle bundle = new Bundle();
            bundle.putInt(f31013b, i);
            bundle.putInt(f31014c, i2);
            bundle.putString("name", str);
            Intent intent = new Intent();
            intent.setClass(context, NavActivity.class);
            intent.setFlags(C16398a.f51297ad);
            intent.putExtras(bundle);
            context.startActivity(intent);
        }
    }

    /* renamed from: a */
    public static void m40358a(Context context, int i, int i2, String str, int i3) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - f31021y > 1000) {
            f31021y = currentTimeMillis;
            Bundle bundle = new Bundle();
            bundle.putInt(f31013b, i);
            bundle.putInt(f31014c, i2);
            bundle.putString("name", str);
            bundle.putInt("type", i3);
            Intent intent = new Intent();
            intent.setClass(context, NavActivity.class);
            intent.putExtras(bundle);
            context.startActivity(intent);
        }
    }

    /* renamed from: a */
    public static void m40360a(Context context, int i, int i2, int i3, String str, int i4) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - f31021y > 1000) {
            f31021y = currentTimeMillis;
            Bundle bundle = new Bundle();
            bundle.putInt(f31013b, i);
            bundle.putInt(f31012a, i2);
            bundle.putInt(f31014c, i3);
            bundle.putString("name", str);
            bundle.putInt("type", i4);
            Intent intent = new Intent();
            intent.setClass(context, NavActivity.class);
            intent.putExtras(bundle);
            context.startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        Bundle extras = getIntent().getExtras();
        this.f31026m = extras.getInt(f31013b);
        this.f31025l = extras.getInt(f31012a);
        this.f31027n = extras.getInt(f31014c);
        this.f31028o = extras.getString("name");
        this.f31036w = extras.getInt("type");
        this.f31023g = new ArrayList<>();
        int i = this.f31036w;
        if (i == 1) {
            this.f31037x = C9025c.C9089w.C9098i.f30055d;
        } else if (i == 2) {
            this.f31037x = C9025c.C9058c.C9062d.f29908b;
        }
        this.f31024h = new C8775e(this.mContext, C8607R.C8611layout.item_grid_view, this.f31023g, 1005, 0, 0, 1, true, this.f31028o, this.f31036w);
        this.f31033t = new ChannelGridHeaderView(this.mContext);
        this.f31034u.m35326a(this.f31033t);
        m40353c();
        m40352d();
        this.f31035v.mo33374a(new AbstractC11541d() { // from class: com.one.cucumber.ui.NavActivity.1
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11541d
            public void onRefresh(AbstractC11536j jVar) {
                NavActivity.this.m40361a();
            }
        });
        this.f31035v.mo33376a(new AbstractC11539b() { // from class: com.one.cucumber.ui.NavActivity.2
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11539b
            public void onLoadMore(AbstractC11536j jVar) {
                NavActivity.this.m40355b();
            }
        });
        this.f31038z = Gloading.getDefault().wrap(this.f31035v).withRetry(new Runnable() { // from class: com.one.cucumber.ui.NavActivity.3
            @Override // java.lang.Runnable
            public void run() {
                NavActivity.this.m40361a();
            }
        });
        this.f31038z.showLoading();
    }

    /* renamed from: a */
    public void m40361a() {
        this.f31022A = false;
        m40353c();
        m40352d();
    }

    /* renamed from: b */
    protected void m40355b() {
        int i = this.f31029p;
        if (i < this.f31031r) {
            this.f31029p = i + 1;
            this.f31022A = true;
            m40352d();
            return;
        }
        this.f31035v.mo33355f();
    }

    /* renamed from: c */
    public void m40353c() {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29375u);
        cucumberParams.addParameter(f31013b, Integer.valueOf(this.f31026m));
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(this, 1, new TypeToken<ArrayList<Nav>>() { // from class: com.one.cucumber.ui.NavActivity.4
        }.getType()));
    }

    /* renamed from: d */
    public void m40352d() {
        this.f31035v.mo33366c();
        if (this.f31029p == this.f31031r) {
            this.f31035v.mo33355f();
        } else {
            this.f31035v.mo33363d();
        }
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29376v);
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.f31027n == 2) {
                jSONObject.put(f31013b, this.f31025l);
            } else {
                jSONObject.put(f31013b, this.f31026m);
            }
            jSONObject.put(f31014c, this.f31027n);
            jSONObject.put(ShortVideoSecondLevelActivity.f35061e, this.f31029p);
            jSONObject.put(RequestParams.PAGE_SIZE, this.f31030q);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        cucumberParams.setBodyContent(jSONObject.toString());
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 2, new TypeToken<ArrayList<NavList>>() { // from class: com.one.cucumber.ui.NavActivity.5
        }.getType()));
    }

    /* renamed from: a */
    public void m40356a(ArrayList<Nav> arrayList) {
        if (arrayList != null) {
            Nav nav = arrayList.get(0);
            this.f31028o = nav.getNavName();
            this.f31032s.setText(this.f31028o);
            this.f31032s.setVisibility(0);
            this.f31033t.m34991a(nav);
        }
    }

    /* renamed from: b */
    public void m40354b(ArrayList<NavList> arrayList) {
        if (!this.f31022A) {
            this.f31023g.clear();
            this.f31022A = false;
        }
        if (arrayList != null && arrayList.size() != 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                GridItem gridItem = new GridItem();
                gridItem.setTitle(arrayList.get(i).getMovName());
                int i2 = this.f31027n;
                if (i2 == 1) {
                    gridItem.setImage(arrayList.get(i).getThumbnail());
                } else if (i2 == 2) {
                    gridItem.setImage(arrayList.get(i).getCover());
                }
                gridItem.setMovid(arrayList.get(i).getId());
                gridItem.setMovScore(arrayList.get(i).getMovScore());
                gridItem.setMins(arrayList.get(i).getMins());
                gridItem.setVipFlag(arrayList.get(i).getVipFlag());
                gridItem.setPay(arrayList.get(i).getMovPackageId());
                gridItem.setIsHot(arrayList.get(i).getIsHot());
                gridItem.setIsLimit(arrayList.get(i).getIsLimit());
                gridItem.setIsOriginal(arrayList.get(i).getIsOriginal());
                this.f31023g.add(gridItem);
            }
            int i3 = AbstractC8904e.AbstractC8906b.f28976a;
            int i4 = AbstractC8904e.AbstractC8906b.f28977b;
            this.f31034u.setHorizontalSpacing(10);
            this.f31024h.m41631b(i3);
            this.f31024h.m41630c(i4);
            if (this.f31034u.getAdapter() == null) {
                this.f31034u.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.one.cucumber.ui.-$$Lambda$NavActivity$Md-gdg5PbaXNOY93QPzyQPgAz0w
                    @Override // android.widget.AdapterView.OnItemClickListener
                    public final void onItemClick(AdapterView adapterView, View view, int i5, long j) {
                        NavActivity.this.m40357a(adapterView, view, i5, j);
                    }
                });
                this.f31034u.setAdapter((ListAdapter) this.f31024h);
            }
            this.f31034u.setNumColumns(2);
            this.f31024h.notifyDataSetChanged();
            this.f31038z.showLoadSuccess();
        } else if (this.f31029p == 1) {
            this.f31038z.showEmpty();
        }
        this.f31035v.mo33366c();
        if (this.f31029p == this.f31030q) {
            this.f31035v.mo33355f();
            this.f31035v.mo33328t(true);
            return;
        }
        this.f31035v.mo33328t(false);
        this.f31035v.mo33363d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m40357a(AdapterView adapterView, View view, int i, long j) {
        GridItem gridItem = (GridItem) adapterView.getAdapter().getItem(i);
        if (gridItem != null) {
            int i2 = this.f31036w;
            if (i2 == 1) {
                C8932e.m41311a("首页", C9025c.C9089w.C9098i.f30055d, this.f31037x, gridItem.getMovid() + C10724x.m35987d(gridItem.getTitle()));
            } else if (i2 == 2) {
                C8932e.m41311a("发现", C9025c.C9058c.C9062d.f29908b, this.f31037x, gridItem.getMovid() + C10724x.m35987d(gridItem.getTitle()));
            }
            VideoPlayActivity.m37181a(this.mContext, gridItem.getMovid(), gridItem.getTitle(), gridItem.getAddress());
        }
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        this.f31035v.mo33363d();
        this.f31035v.mo33366c();
        return super.handleResponseError(message);
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        this.f31035v.mo33363d();
        this.f31035v.mo33366c();
        BaseModel baseModel = (BaseModel) message.obj;
        int i = message.what;
        if (i == 1) {
            m40356a((ArrayList) baseModel.obj);
        } else if (i == 2) {
            this.f31031r = baseModel.pageCount;
            m40354b((ArrayList) baseModel.obj);
        }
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

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_nav;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f31034u = (HeaderGridView) findViewById(C8607R.C8610id.nav_list);
        this.f31035v = (SmartRefreshLayout) findViewById(C8607R.C8610id.refreshLayout);
        this.f31032s = (TextView) findViewById(C8607R.C8610id.tv_title);
    }
}
