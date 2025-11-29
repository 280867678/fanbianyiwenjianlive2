package com.limit.cache.p343ui.page.mine;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.arialyy.aria.core.Aria;
import com.arialyy.aria.core.common.AbsEntity;
import com.arialyy.aria.core.download.DownloadEntity;
import com.arialyy.aria.core.task.DownloadTask;
import com.basics.frame.base.BaseActivity;
import com.basics.frame.widget.C3323f;
import com.basics.frame.widget.DialogC3324g;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.limit.cache.adapter.DownloadMovieAdapter;
import com.limit.cache.bean.CacheMovie;
import com.limit.cache.bean.DownloadMovie;
import com.limit.cache.bean.VideoCacheEvent;
import com.limit.cache.p337d.C5361n;
import com.limit.cache.p337d.C5366o;
import com.p486fq.p000x2d5a7ca1.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.greenrobot.eventbus.C7759c;
import p063c.p089d.p090a.p093l.C1441g;
import p063c.p089d.p090a.p093l.C1453p;
import p063c.p089d.p090a.p093l.C1465z;

/* renamed from: com.limit.cache.ui.page.mine.CacheActivity */
/* loaded from: classes.dex */
public class CacheActivity extends BaseActivity implements DialogC3324g.AbstractC3325a, View.OnClickListener {

    /* renamed from: A */
    private DownloadMovieAdapter f21927A;

    /* renamed from: C */
    private DialogC3324g f21929C;

    /* renamed from: v */
    private TextView f21931v;

    /* renamed from: w */
    private View f21932w;

    /* renamed from: x */
    private CheckBox f21933x;

    /* renamed from: y */
    private TextView f21934y;

    /* renamed from: z */
    private RecyclerView f21935z;

    /* renamed from: u */
    private String f21930u = "CacheActivity";

    /* renamed from: B */
    private Map<String, Integer> f21928B = new HashMap();

    /* renamed from: G0 */
    private void m25927G0(String str) {
        List<CacheMovie> data = this.f21927A.getData();
        Iterator<CacheMovie> it = data.iterator();
        while (it.hasNext()) {
            CacheMovie next = it.next();
            if (str.contains(next.getId())) {
                C5366o.f20750a.mo20841a(next.getMid());
                C5361n.m23917b(next.getEntity(), this);
                it.remove();
            }
        }
        if (data.size() == 0) {
            this.f21931v.setVisibility(4);
            this.f21932w.setVisibility(8);
        }
        this.f21929C.dismiss();
        C7759c.m32683c().mo26425l(new VideoCacheEvent(-1));
        this.f21927A.notifyDataSetChanged();
    }

    /* renamed from: H0 */
    private void m25928H0() {
        try {
            List<CacheMovie> data = this.f21927A.getData();
            StringBuilder sb = new StringBuilder();
            for (CacheMovie cacheMovie : data) {
                if (cacheMovie.isSelected()) {
                    sb.append(cacheMovie.getId());
                    sb.append(",");
                }
            }
            if (TextUtils.isEmpty(sb.toString())) {
                C1465z.m7463e(this, getResources().getString(R.string.please_choose_mv));
            } else {
                m25927G0(new StringBuilder(sb.substring(0, sb.length() - 1)).toString());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: I0 */
    private void m25929I0() {
        List<DownloadMovie> mo20844d = C5366o.f20750a.mo20844d();
        if (mo20844d.size() > 0) {
            this.f21931v.setVisibility(0);
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < mo20844d.size(); i++) {
            DownloadMovie downloadMovie = mo20844d.get(i);
            CacheMovie cacheMovie = new CacheMovie();
            cacheMovie.setId(downloadMovie.getId() + "");
            cacheMovie.setMid(downloadMovie.getMovieId());
            cacheMovie.setUrl(downloadMovie.getUrl());
            cacheMovie.setTitle(downloadMovie.getTitle());
            cacheMovie.setCover(downloadMovie.getCover());
            cacheMovie.setDuration(downloadMovie.getDuration());
            cacheMovie.setEntity(C5361n.m23919d(downloadMovie.getUrl(), this));
            this.f21928B.put(downloadMovie.getUrl(), Integer.valueOf(i));
            arrayList.add(cacheMovie);
        }
        m25933P0(arrayList);
    }

    /* renamed from: J0 */
    private void m25930J0() {
        this.f21931v = (TextView) findViewById(R.id.tvRight);
        this.f21935z = (RecyclerView) findViewById(R.id.rl_mv);
        this.f21932w = findViewById(R.id.favor_bottom_root_l);
        this.f21933x = (CheckBox) findViewById(R.id.favor_all_t);
        this.f21934y = (TextView) findViewById(R.id.favor_clear_t);
        DialogC3324g dialogC3324g = new DialogC3324g(this, getString(R.string.sure_delete_video));
        this.f21929C = dialogC3324g;
        dialogC3324g.mo12559g(this);
        this.f21931v.setText(R.string.edit);
        this.f21935z.setLayoutManager(new LinearLayoutManager(this));
        this.f21931v.setOnClickListener(this);
        this.f21934y.setOnClickListener(this);
        this.f21933x.setOnClickListener(this);
    }

    /* renamed from: K0 */
    public /* synthetic */ void mo21586L0(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        CheckBox checkBox;
        String str;
        if (!C3323f.m15249a()) {
            return;
        }
        CacheMovie item = this.f21927A.getItem(i);
        if (this.f21927A.mo19238i()) {
            item.setSelected(!item.isSelected());
            this.f21927A.notifyItemChanged(i);
            if (this.f21927A.mo19236g()) {
                this.f21933x.setChecked(true);
                checkBox = this.f21933x;
                str = "取消全选";
            } else {
                this.f21933x.setChecked(false);
                checkBox = this.f21933x;
                str = "全选";
            }
            checkBox.setText(str);
            return;
        }
        AbsEntity entity = this.f21927A.getItem(i).getEntity();
        if (entity == null) {
            return;
        }
        if (entity.getState() == 1) {
            LocalVideoPlayActivity.m25948J0(((DownloadEntity) entity).getFilePath(), item.getTitle(), item.getCover(), true, this);
            return;
        }
        C1453p.m7404b("download", "current state=" + entity.getState() + " current url=" + entity.getKey());
        if (entity.getState() == 3 || entity.getState() == 5) {
            C1465z.m7463e(this, "请稍后...");
            return;
        }
        if (entity.getState() == 4) {
            C5361n.m23922g(entity, this);
        } else {
            C5361n.m23923h(entity, this);
        }
        this.f21927A.notifyItemChanged(i);
    }

    /* renamed from: O0 */
    private void m25932O0() {
        this.f21933x.setText("取消全选");
        for (CacheMovie cacheMovie : this.f21927A.getData()) {
            cacheMovie.setSelected(true);
        }
        this.f21927A.notifyDataSetChanged();
    }

    /* renamed from: P0 */
    private void m25933P0(List<CacheMovie> list) {
        this.f21927A = new DownloadMovieAdapter(list);
        this.f21927A.setEmptyView(LayoutInflater.from(this).inflate(R.layout.empty_activity_two, (ViewGroup) this.f21935z, false));
        this.f21935z.setAdapter(this.f21927A);
        this.f21927A.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.mine.i
            {
                CacheActivity.this = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                CacheActivity.this.mo21586L0(baseQuickAdapter, view, i);
            }
        });
    }

    /* renamed from: X0 */
    private void m25934X0() {
        this.f21933x.setText("全选");
        for (CacheMovie cacheMovie : this.f21927A.getData()) {
            cacheMovie.setSelected(false);
        }
        this.f21927A.notifyDataSetChanged();
    }

    /* renamed from: M0 */
    public void mo21587M0(DownloadTask downloadTask) {
        String str = this.f21930u;
        C1441g.m7354b(str, downloadTask.getTaskName() + ", " + downloadTask.getState());
    }

    /* renamed from: N0 */
    public void mo21588N0(DownloadTask downloadTask) {
        this.f21927A.mo19241o(downloadTask.getEntity());
    }

    /* renamed from: Q0 */
    public void mo21589Q0(DownloadTask downloadTask) {
        this.f21927A.mo19241o(downloadTask.getEntity());
    }

    /* renamed from: R0 */
    public void mo21590R0(DownloadTask downloadTask) {
        this.f21927A.mo19241o(downloadTask.getEntity());
    }

    /* renamed from: S0 */
    public void mo21591S0(DownloadTask downloadTask) {
        if (downloadTask == null || downloadTask.getEntity() == null) {
            return;
        }
        this.f21927A.mo19241o(downloadTask.getEntity());
    }

    /* renamed from: T0 */
    public void mo21592T0(DownloadTask downloadTask) {
        String str = this.f21930u;
        C1441g.m7354b(str, downloadTask.getTaskName() + ", " + downloadTask.getState());
        this.f21927A.mo19241o(downloadTask.getEntity());
    }

    /* renamed from: U0 */
    public void mo21593U0(DownloadTask downloadTask) {
        this.f21927A.mo19239k(downloadTask.getEntity());
        String str = this.f21930u;
        C1441g.m7354b(str, "下载进度---" + downloadTask.getEntity().getPercent() + "下载速度---" + downloadTask.getEntity().getConvertSpeed());
    }

    /* renamed from: V0 */
    public void mo21594V0(DownloadTask downloadTask) {
        String str = this.f21930u;
        C1441g.m7354b(str, downloadTask.getTaskName() + ", " + downloadTask.getState());
        this.f21927A.mo19241o(downloadTask.getEntity());
    }

    /* renamed from: W0 */
    public void mo21595W0(DownloadTask downloadTask) {
        this.f21927A.mo19241o(downloadTask.getEntity());
    }

    @Override // com.basics.frame.widget.DialogC3324g.AbstractC3325a
    /* renamed from: a */
    public void mo12564a() {
        m25928H0();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.favor_all_t) {
            if (this.f21933x.isChecked()) {
                m25932O0();
            } else {
                m25934X0();
            }
        } else if (id == R.id.favor_clear_t) {
            if (this.f21927A.mo19237h()) {
                C1465z.m7463e(this, getResources().getString(R.string.please_choose_mv));
            } else {
                this.f21929C.show();
            }
        } else if (id == R.id.tvRight) {
            if (this.f21931v.getText().equals(getResources().getString(R.string.edit))) {
                this.f21932w.setVisibility(0);
                this.f21931v.setText(getResources().getString(R.string.complete));
                this.f21927A.mo19240l();
                return;
            }
            this.f21932w.setVisibility(4);
            this.f21931v.setText(getResources().getString(R.string.edit));
            this.f21933x.setChecked(false);
            for (CacheMovie cacheMovie : this.f21927A.getData()) {
                cacheMovie.setSelected(false);
            }
            this.f21927A.mo19235e();
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_cache);
        getWindow().addFlags(128);
        mo12188C0();
        mo12190F0(getString(R.string.my_download));
        Aria.download(this).register();
        m25930J0();
        m25929I0();
    }
}
