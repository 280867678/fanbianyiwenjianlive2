package com.limit.cache.p348ui.page.main;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.C0464b;
import androidx.recyclerview.widget.C0751h;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.BaseActivity;
import com.basics.frame.bean.EventType;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.limit.cache.R$id;
import com.limit.cache.adapter.AllChannelAdapter;
import com.limit.cache.adapter.C5413s;
import com.limit.cache.adapter.MyChannelAdapter;
import com.limit.cache.bean.Category;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.p341d.C5479l;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.p490wr.p491xf0493707.R;
import com.umeng.analytics.pro.C6817am;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.C7487r;
import p426f.p430s.C7513m;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.page.main.ChannelActivity */
/* loaded from: classes.dex */
public final class ChannelActivity extends BaseActivity {

    /* renamed from: u */
    private final ArrayList<Category> f24393u = new ArrayList<>();

    /* renamed from: v */
    private final ArrayList<Category> f24394v = new ArrayList<>();

    /* renamed from: w */
    private MyChannelAdapter f24395w;

    /* renamed from: x */
    private AllChannelAdapter f24396x;

    /* renamed from: com.limit.cache.ui.page.main.ChannelActivity$a */
    /* loaded from: classes.dex */
    public static final class C6058a extends AbstractC5583c<ListEntity<Category>> {
        C6058a() {
            super(ChannelActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<Category> listEntity) {
            C7603l.m1980e(listEntity, C6817am.f26898aH);
            List<String> m8251k = C5479l.m8251k();
            ArrayList arrayList = ChannelActivity.this.f24394v;
            List<Category> list = listEntity.getList();
            C7603l.m1981d(list, "t.list");
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (!m8251k.contains(String.valueOf(((Category) obj).getId()))) {
                    arrayList2.add(obj);
                }
            }
            arrayList.addAll(arrayList2);
            AllChannelAdapter allChannelAdapter = ChannelActivity.this.f24396x;
            if (allChannelAdapter != null) {
                allChannelAdapter.notifyDataSetChanged();
            }
            ChannelActivity.this.f24393u.clear();
            ChannelActivity channelActivity = ChannelActivity.this;
            for (String str : m8251k) {
                List<Category> list2 = listEntity.getList();
                C7603l.m1981d(list2, "t.list");
                for (Category category : list2) {
                    if (C7603l.m1984a(str, String.valueOf(category.getId()))) {
                        channelActivity.f24393u.add(category);
                    }
                }
            }
            MyChannelAdapter myChannelAdapter = ChannelActivity.this.f24395w;
            if (myChannelAdapter == null) {
                return;
            }
            myChannelAdapter.notifyDataSetChanged();
        }
    }

    /* renamed from: U0 */
    private final void m6614U0() {
        int i = R$id.rvMyChannels;
        ((RecyclerView) findViewById(i)).setLayoutManager(new GridLayoutManager(this, 4));
        MyChannelAdapter myChannelAdapter = new MyChannelAdapter(this.f24393u);
        myChannelAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.main.a
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                ChannelActivity.m6613V0(ChannelActivity.this, baseQuickAdapter, view, i2);
            }
        });
        myChannelAdapter.bindToRecyclerView((RecyclerView) findViewById(i));
        C7487r c7487r = C7487r.f29901a;
        this.f24395w = myChannelAdapter;
        new C0751h(new C5413s(this.f24395w)).m24207j((RecyclerView) findViewById(i));
        int i2 = R$id.rvAllChannels;
        ((RecyclerView) findViewById(i2)).setLayoutManager(new GridLayoutManager(this, 4));
        final AllChannelAdapter allChannelAdapter = new AllChannelAdapter(this.f24394v, this.f24393u);
        allChannelAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.main.c
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i3) {
                ChannelActivity.m6612W0(ChannelActivity.this, allChannelAdapter, baseQuickAdapter, view, i3);
            }
        });
        allChannelAdapter.bindToRecyclerView((RecyclerView) findViewById(i2));
        this.f24396x = allChannelAdapter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V0 */
    public static final void m6613V0(ChannelActivity channelActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7603l.m1980e(channelActivity, "this$0");
        MyChannelAdapter myChannelAdapter = channelActivity.f24395w;
        boolean z = false;
        if (myChannelAdapter != null && !myChannelAdapter.m8654b()) {
            z = true;
        }
        if (z) {
            return;
        }
        if (channelActivity.f24393u.size() <= 5) {
            C1467b0.m21713e(channelActivity, "请至少保留5个频道");
            return;
        }
        AllChannelAdapter allChannelAdapter = channelActivity.f24396x;
        if (allChannelAdapter != null) {
            allChannelAdapter.addData((AllChannelAdapter) channelActivity.f24393u.get(i));
        }
        channelActivity.f24393u.remove(i);
        MyChannelAdapter myChannelAdapter2 = channelActivity.f24395w;
        if (myChannelAdapter2 != null) {
            myChannelAdapter2.notifyItemRemoved(i);
        }
        MyChannelAdapter myChannelAdapter3 = channelActivity.f24395w;
        if (myChannelAdapter3 == null) {
            return;
        }
        myChannelAdapter3.notifyItemRangeChanged(i, channelActivity.f24393u.size() - i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W0 */
    public static final void m6612W0(ChannelActivity channelActivity, AllChannelAdapter allChannelAdapter, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        boolean z;
        C7603l.m1980e(channelActivity, "this$0");
        C7603l.m1980e(allChannelAdapter, "$this_apply");
        AllChannelAdapter allChannelAdapter2 = channelActivity.f24396x;
        boolean z2 = false;
        if (allChannelAdapter2 != null && !allChannelAdapter2.m8761b()) {
            return;
        }
        if (allChannelAdapter.m8760c().size() >= 20) {
            C1467b0.m21713e(channelActivity, "最多只能添加20个频道");
            return;
        }
        int id = channelActivity.f24394v.get(i).getId();
        ArrayList<Category> m8760c = allChannelAdapter.m8760c();
        if (!(m8760c instanceof Collection) || !m8760c.isEmpty()) {
            Iterator<T> it = m8760c.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((Category) it.next()).getId() == id) {
                        z = true;
                        continue;
                    } else {
                        z = false;
                        continue;
                    }
                    if (z) {
                        z2 = true;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        if (z2) {
            C1467b0.m21713e(channelActivity, "已添加此频道");
            return;
        }
        allChannelAdapter.m8760c().add(channelActivity.f24394v.get(i));
        MyChannelAdapter myChannelAdapter = channelActivity.f24395w;
        if (myChannelAdapter != null) {
            myChannelAdapter.notifyItemInserted(allChannelAdapter.m8760c().size() - 1);
        }
        AllChannelAdapter allChannelAdapter3 = channelActivity.f24396x;
        if (allChannelAdapter3 == null) {
            return;
        }
        allChannelAdapter3.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a1 */
    public static final void m6608a1(ChannelActivity channelActivity, View view) {
        List<Category> data;
        int m2090q;
        C7603l.m1980e(channelActivity, "this$0");
        MyChannelAdapter myChannelAdapter = channelActivity.f24395w;
        boolean z = true;
        if (myChannelAdapter != null) {
            myChannelAdapter.m8652d(!(myChannelAdapter == null ? false : myChannelAdapter.m8654b()));
        }
        MyChannelAdapter myChannelAdapter2 = channelActivity.f24395w;
        if (myChannelAdapter2 != null) {
            myChannelAdapter2.m8653c();
        }
        AllChannelAdapter allChannelAdapter = channelActivity.f24396x;
        if (allChannelAdapter != null) {
            allChannelAdapter.m8759d(!(allChannelAdapter == null ? false : allChannelAdapter.m8761b()));
        }
        TextView m15554J0 = channelActivity.m15554J0();
        MyChannelAdapter myChannelAdapter3 = channelActivity.f24395w;
        m15554J0.setText(myChannelAdapter3 != null && myChannelAdapter3.m8654b() ? "完成" : "编辑");
        TextView textView = (TextView) channelActivity.findViewById(R$id.tvMyTip);
        MyChannelAdapter myChannelAdapter4 = channelActivity.f24395w;
        int i = 8;
        textView.setVisibility(myChannelAdapter4 != null && myChannelAdapter4.m8654b() ? 0 : 8);
        TextView textView2 = (TextView) channelActivity.findViewById(R$id.tvAllTip);
        MyChannelAdapter myChannelAdapter5 = channelActivity.f24395w;
        if (myChannelAdapter5 != null && myChannelAdapter5.m8654b()) {
            i = 0;
        }
        textView2.setVisibility(i);
        MyChannelAdapter myChannelAdapter6 = channelActivity.f24395w;
        if (myChannelAdapter6 == null || myChannelAdapter6.m8654b()) {
            z = false;
        }
        if (z) {
            MyChannelAdapter myChannelAdapter7 = channelActivity.f24395w;
            ArrayList arrayList = null;
            if (myChannelAdapter7 != null && (data = myChannelAdapter7.getData()) != null) {
                m2090q = C7513m.m2090q(data, 10);
                arrayList = new ArrayList(m2090q);
                for (Category category : data) {
                    arrayList.add(String.valueOf(category.getId()));
                }
            }
            C5479l.m8238x(arrayList);
            C8162c.m177c().m168l(EventType.EVENT_REFRESH_HOME_CATEGORIES);
        }
    }

    /* renamed from: b1 */
    private final void m6607b1() {
        C5594i.m7839b().m7881n1().m2583k(C1493w.m21634f(this)).mo2505d(new C6058a());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_channel);
        m15551M0();
        m15553K0().setText("全部频道");
        m15554J0().setVisibility(0);
        m15554J0().setText("编辑");
        m15554J0().setTextColor(C0464b.m25682b(this, R.color.color_F29B3B));
        m15554J0().setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChannelActivity.m6608a1(ChannelActivity.this, view);
            }
        });
        m6614U0();
        m6607b1();
    }
}
