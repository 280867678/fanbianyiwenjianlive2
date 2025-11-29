package com.one.cucumber.recyclerview.list;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import com.chad.library.adapter.base.BaseViewHolder;
import com.jaeger.library.C7741b;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.p278c.C8866a;
import com.one.cucumber.recyclerview.list.adapter.AbstractC9296a;
import com.one.cucumber.recyclerview.list.adapter.BaseUpQuickAdapter;
import com.one.cucumber.recyclerview.list.adapter.ListAdapter;
import com.one.cucumber.recyclerview.list.p291a.AbstractC9283b;
import com.one.cucumber.utils.C10680c;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.footer.ClassicsFooter;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11542e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes4.dex */
public abstract class ListActivity<T, K extends BaseViewHolder> extends BaseActivity implements Handler.Callback, AbstractC9283b<T, K>, BaseUpQuickAdapter.AbstractC9294b<T, K>, BaseUpQuickAdapter.AbstractC9295c<T, K>, AbstractC9296a<T, K>, AbstractC11542e, Runnable {

    /* renamed from: b */
    protected SmartRefreshLayout f30869b;

    /* renamed from: c */
    protected ClassicsFooter f30870c;

    /* renamed from: d */
    protected RecyclerView f30871d;

    /* renamed from: e */
    protected ListAdapter<T, K> f30872e;

    /* renamed from: f */
    protected ArrayList<T> f30873f;

    /* renamed from: g */
    protected Gloading.Holder f30874g;

    /* renamed from: k */
    private SynchronousQueue<List<T>> f30878k;

    /* renamed from: l */
    private Handler f30879l;

    /* renamed from: m */
    private AtomicInteger f30880m;

    /* renamed from: n */
    private C8866a f30881n;

    /* renamed from: o */
    private ListActivity<T, K>.RunnableC9281b f30882o;

    /* renamed from: p */
    private ListActivity<T, K>.RunnableC9281b f30883p;

    /* renamed from: q */
    private volatile ListActivity<T, K>.RunnableC9280a f30884q;

    /* renamed from: a */
    protected final int f30868a = 1073741823;

    /* renamed from: h */
    protected int f30875h = 1;

    /* renamed from: i */
    protected int f30876i = 10;

    /* renamed from: j */
    protected int f30877j = 1;

    /* renamed from: a */
    public void m40561a() {
    }

    @Override // com.one.cucumber.recyclerview.list.adapter.BaseUpQuickAdapter.AbstractC9294b
    /* renamed from: a */
    public void mo40525a(BaseUpQuickAdapter<T, K> baseUpQuickAdapter, View view, int i) {
    }

    /* renamed from: a */
    public void m40558a(List<T> list) {
    }

    /* renamed from: b */
    public void m40554b(List<T> list) {
    }

    /* renamed from: b */
    public boolean m40556b() {
        return false;
    }

    @Override // com.one.cucumber.recyclerview.list.adapter.BaseUpQuickAdapter.AbstractC9295c
    /* renamed from: b */
    public boolean mo40524b(BaseUpQuickAdapter<T, K> baseUpQuickAdapter, View view, int i) {
        return false;
    }

    /* renamed from: c */
    public boolean m40553c() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public enum DataMode {
        REFRESH(536870911),
        LOADMORE(268435455);
        
        int what;

        DataMode(int i) {
            this.what = i;
        }

        public int getWhat() {
            return this.what;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C7741b.m43973e(this);
        C7741b.m43991b(this);
        m40547h();
        initView();
    }

    /* renamed from: h */
    private void m40547h() {
        this.f30878k = new SynchronousQueue<>();
        this.f30880m = new AtomicInteger(this.f30877j);
        this.f30879l = new Handler(this);
        this.f30881n = C8866a.m41471a();
        this.f30882o = new RunnableC9281b(DataMode.REFRESH);
        this.f30883p = new RunnableC9281b(DataMode.LOADMORE);
        this.f30874g = Gloading.inject(this);
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initView() {
        this.f30873f = new ArrayList<>();
        this.f30872e = new ListAdapter<>(m40533g(), this.f30873f, this);
        this.f30872e.isFirstOnly(false);
        this.f30871d.setLayoutManager(new LinearLayoutManager(this));
        this.f30871d.setAdapter(this.f30872e);
        this.f30872e.setOnUpItemClickListener(this);
        this.f30872e.setOnUpItemLongClickListener(this);
        this.f30869b.mo33373a((AbstractC11542e) this);
        this.f30869b.mo33357e(100);
        this.f30869b.mo33364c(true);
        this.f30869b.mo33368b(true);
        this.f30869b.mo33353f(true);
        this.f30870c.mo33243b(getResources().getColor(C8607R.color.text_brown));
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f30869b = (SmartRefreshLayout) findViewById(C8607R.C8610id.refreshLayout);
        this.f30870c = (ClassicsFooter) findViewById(C8607R.C8610id.footer);
        this.f30871d = (RecyclerView) findViewById(C8607R.C8610id.recyclerView);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        m40560a(message, (List) message.obj);
        return false;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        List<T> list = (List) ((BaseModel) message.obj).obj;
        if (message.what == 1073741823) {
            this.f30881n.execute(m40548e(list));
        }
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        m40560a(message, (List) null);
        return true;
    }

    @Override // com.one.cucumber.recyclerview.list.adapter.AbstractC9296a
    /* renamed from: a */
    public void mo40521a(K k, T t) {
        if (t != null) {
            m40535b(k, t);
        }
    }

    /* renamed from: a */
    private void m40560a(Message message, List<T> list) {
        int i = message.what;
        if (i == DataMode.REFRESH.what) {
            m40552c(list);
        } else if (i == DataMode.LOADMORE.what) {
            m40550d(list);
        }
        this.f30877j = this.f30880m.addAndGet(this.f30875h);
    }

    /* renamed from: c */
    private void m40552c(List<T> list) {
        if ((list == null || list.size() == 0) && !m40553c()) {
            m40558a((List) null);
            this.f30874g.showEmpty();
            return;
        }
        this.f30874g.showLoadSuccess();
        this.f30872e.setNewData(list);
        m40558a(list);
    }

    /* renamed from: d */
    private void m40550d(List<T> list) {
        if (list == null || list.size() == 0) {
            m40558a((List) null);
            this.f30869b.mo33355f();
            return;
        }
        this.f30874g.showLoadSuccess();
        this.f30872e.addData((Collection) list);
        m40554b(list);
    }

    /* renamed from: e */
    private ListActivity<T, K>.RunnableC9280a m40548e(List<T> list) {
        if (this.f30884q == null) {
            synchronized (ListActivity.class) {
                if (this.f30884q == null) {
                    this.f30884q = new RunnableC9280a();
                }
            }
        }
        this.f30884q.m40546a(list);
        return this.f30884q;
    }

    @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11541d
    public void onRefresh(AbstractC11536j jVar) {
        jVar.mo33366c();
        jVar.mo33328t(false);
        if (C10680c.m36261w() || m40556b()) {
            this.f30880m.set(1);
            this.f30877j = 1;
            m40561a();
            m40534f();
            this.f30881n.execute(this.f30882o);
            return;
        }
        this.f30874g.showNetError();
    }

    @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11539b
    public void onLoadMore(AbstractC11536j jVar) {
        jVar.mo33363d();
        if (C10680c.m36261w()) {
            m40534f();
            this.f30881n.execute(this.f30883p);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f30874g.showLoading();
        onRefresh(this.f30869b);
    }

    public void addHeader(View view) {
        this.f30872e.addHeaderView(view);
    }

    public void addFooterView(View view) {
        this.f30872e.addFooterView(view);
    }

    public void removeHeadView(View view) {
        this.f30872e.removeHeaderView(view);
    }

    public void removeFooterView(View view) {
        this.f30872e.removeFooterView(view);
    }

    /* renamed from: d */
    public void m40551d() {
        this.f30872e.removeAllHeaderView();
    }

    public void removeAllFooterView(View view) {
        this.f30872e.removeAllFooterView();
    }

    /* renamed from: e */
    protected ListAdapter<T, K> m40549e() {
        return this.f30872e;
    }

    /* renamed from: a */
    public void m40557a(boolean z) {
        if (z) {
            this.f30874g.withRetry(this);
        } else {
            this.f30874g.withRetry(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.one.cucumber.recyclerview.list.ListActivity$b */
    /* loaded from: classes4.dex */
    public class RunnableC9281b implements Runnable {

        /* renamed from: b */
        private DataMode f30889b;

        RunnableC9281b(DataMode dataMode) {
            this.f30889b = dataMode;
        }

        @Override // java.lang.Runnable
        public void run() {
            List list;
            try {
                list = (List) ListActivity.this.f30878k.take();
            } catch (InterruptedException e) {
                e.printStackTrace();
                list = null;
            }
            Message obtain = Message.obtain();
            obtain.what = this.f30889b.what;
            obtain.obj = list;
            ListActivity.this.f30879l.sendMessage(obtain);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.one.cucumber.recyclerview.list.ListActivity$a */
    /* loaded from: classes4.dex */
    public class RunnableC9280a implements Runnable {

        /* renamed from: b */
        private List<T> f30887b;

        private RunnableC9280a() {
        }

        /* renamed from: a */
        public void m40546a(List<T> list) {
            if (list == null) {
                list = new ArrayList<>();
            }
            this.f30887b = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ListActivity.this.f30878k.put(this.f30887b);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
