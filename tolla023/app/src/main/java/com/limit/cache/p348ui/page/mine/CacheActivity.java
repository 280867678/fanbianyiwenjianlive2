package com.limit.cache.p348ui.page.mine;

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
import com.basics.frame.widget.C3412i;
import com.basics.frame.widget.DialogC3413j;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.limit.cache.adapter.DownloadMovieAdapter;
import com.limit.cache.bean.CacheMovie;
import com.limit.cache.bean.DownloadMovie;
import com.limit.cache.bean.VideoCacheEvent;
import com.limit.cache.p341d.C5487o;
import com.limit.cache.p341d.C5492p;
import com.p490wr.p491xf0493707.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1474g;
import p063c.p089d.p090a.p093l.C1487q;

/* renamed from: com.limit.cache.ui.page.mine.CacheActivity */
/* loaded from: classes.dex */
public class CacheActivity extends BaseActivity implements DialogC3413j.AbstractC3414a, View.OnClickListener {

    /* renamed from: A */
    private DownloadMovieAdapter f24719A;

    /* renamed from: C */
    private DialogC3413j f24721C;

    /* renamed from: v */
    private TextView f24723v;

    /* renamed from: w */
    private View f24724w;

    /* renamed from: x */
    private CheckBox f24725x;

    /* renamed from: y */
    private TextView f24726y;

    /* renamed from: z */
    private RecyclerView f24727z;

    /* renamed from: u */
    private String f24722u = "CacheActivity";

    /* renamed from: B */
    private Map<String, Integer> f24720B = new HashMap();

    /* renamed from: Q0 */
    private void m6133Q0(String str) {
        List<CacheMovie> data = this.f24719A.getData();
        Iterator<CacheMovie> it = data.iterator();
        while (it.hasNext()) {
            CacheMovie next = it.next();
            if (str.contains(next.getId())) {
                C5492p.f23183a.m8205a(next.getMid());
                C5487o.m8212b(next.getEntity(), this);
                it.remove();
            }
        }
        if (data.size() == 0) {
            this.f24723v.setVisibility(4);
            this.f24724w.setVisibility(8);
        }
        this.f24721C.dismiss();
        C8162c.m177c().m168l(new VideoCacheEvent(-1));
        this.f24719A.notifyDataSetChanged();
    }

    /* renamed from: R0 */
    private void m6132R0() {
        try {
            List<CacheMovie> data = this.f24719A.getData();
            StringBuilder sb = new StringBuilder();
            for (CacheMovie cacheMovie : data) {
                if (cacheMovie.isSelected()) {
                    sb.append(cacheMovie.getId());
                    sb.append(",");
                }
            }
            if (TextUtils.isEmpty(sb.toString())) {
                C1467b0.m21713e(this, getResources().getString(R.string.please_choose_mv));
            } else {
                m6133Q0(new StringBuilder(sb.substring(0, sb.length() - 1)).toString());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: S0 */
    private void m6131S0() {
        List<DownloadMovie> m8202d = C5492p.f23183a.m8202d();
        if (m8202d.size() > 0) {
            this.f24723v.setVisibility(0);
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < m8202d.size(); i++) {
            DownloadMovie downloadMovie = m8202d.get(i);
            CacheMovie cacheMovie = new CacheMovie();
            cacheMovie.setId(downloadMovie.getId() + "");
            cacheMovie.setMid(downloadMovie.getMovieId());
            cacheMovie.setUrl(downloadMovie.getUrl());
            cacheMovie.setTitle(downloadMovie.getTitle());
            cacheMovie.setCover(downloadMovie.getCover());
            cacheMovie.setDuration(downloadMovie.getDuration());
            cacheMovie.setEntity(C5487o.m8210d(downloadMovie.getUrl(), this));
            this.f24720B.put(downloadMovie.getUrl(), Integer.valueOf(i));
            arrayList.add(cacheMovie);
        }
        m6124Z0(arrayList);
    }

    /* renamed from: T0 */
    private void m6130T0() {
        this.f24723v = (TextView) findViewById(R.id.tvRight);
        this.f24727z = (RecyclerView) findViewById(R.id.rl_mv);
        this.f24724w = findViewById(R.id.favor_bottom_root_l);
        this.f24725x = (CheckBox) findViewById(R.id.favor_all_t);
        this.f24726y = (TextView) findViewById(R.id.favor_clear_t);
        DialogC3413j dialogC3413j = new DialogC3413j(this, getString(R.string.sure_delete_video));
        this.f24721C = dialogC3413j;
        dialogC3413j.m15475g(this);
        this.f24723v.setText(R.string.edit);
        this.f24727z.setLayoutManager(new LinearLayoutManager(this));
        this.f24723v.setOnClickListener(this);
        this.f24726y.setOnClickListener(this);
        this.f24725x.setOnClickListener(this);
    }

    /* renamed from: U0 */
    public /* synthetic */ void m6128V0(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        CheckBox checkBox;
        String str;
        if (!C3412i.m15482a()) {
            return;
        }
        CacheMovie item = this.f24719A.getItem(i);
        if (this.f24719A.m8739i()) {
            item.setSelected(!item.isSelected());
            this.f24719A.notifyItemChanged(i);
            if (this.f24719A.m8741g()) {
                this.f24725x.setChecked(true);
                checkBox = this.f24725x;
                str = "取消全选";
            } else {
                this.f24725x.setChecked(false);
                checkBox = this.f24725x;
                str = "全选";
            }
            checkBox.setText(str);
            return;
        }
        AbsEntity entity = this.f24719A.getItem(i).getEntity();
        if (entity.getState() == 1) {
            LocalVideoPlayActivity.m6101T0(((DownloadEntity) entity).getFilePath(), item.getTitle(), item.getCover(), true, this);
            return;
        }
        C1487q.m21655b("download", "current state=" + entity.getState() + " current url=" + entity.getKey());
        if (entity.getState() == 3 || entity.getState() == 5) {
            C1467b0.m21713e(this, "请稍后...");
            return;
        }
        if (entity.getState() == 4) {
            C5487o.m8207g(entity, this);
        } else {
            C5487o.m8206h(entity, this);
        }
        this.f24719A.notifyItemChanged(i);
    }

    /* renamed from: Y0 */
    private void m6125Y0() {
        this.f24725x.setText("取消全选");
        for (CacheMovie cacheMovie : this.f24719A.getData()) {
            cacheMovie.setSelected(true);
        }
        this.f24719A.notifyDataSetChanged();
    }

    /* renamed from: Z0 */
    private void m6124Z0(List<CacheMovie> list) {
        this.f24719A = new DownloadMovieAdapter(list);
        this.f24719A.setEmptyView(LayoutInflater.from(this).inflate(R.layout.empty_activity_two, (ViewGroup) this.f24727z, false));
        this.f24727z.setAdapter(this.f24719A);
        this.f24719A.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.mine.i
            {
                CacheActivity.this = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                CacheActivity.this.m6128V0(baseQuickAdapter, view, i);
            }
        });
    }

    /* renamed from: h1 */
    private void m6116h1() {
        this.f24725x.setText("全选");
        for (CacheMovie cacheMovie : this.f24719A.getData()) {
            cacheMovie.setSelected(false);
        }
        this.f24719A.notifyDataSetChanged();
    }

    /* renamed from: W0 */
    public void m6127W0(DownloadTask downloadTask) {
        String str = this.f24722u;
        C1474g.m21707b(str, downloadTask.getTaskName() + ", " + downloadTask.getState());
    }

    /* renamed from: X0 */
    public void m6126X0(DownloadTask downloadTask) {
        this.f24719A.m8733o(downloadTask.getEntity());
    }

    @Override // com.basics.frame.widget.DialogC3413j.AbstractC3414a
    /* renamed from: a */
    public void mo5478a() {
        m6132R0();
    }

    /* renamed from: a1 */
    public void m6123a1(DownloadTask downloadTask) {
        this.f24719A.m8733o(downloadTask.getEntity());
    }

    /* renamed from: b1 */
    public void m6122b1(DownloadTask downloadTask) {
        this.f24719A.m8733o(downloadTask.getEntity());
    }

    /* renamed from: c1 */
    public void m6121c1(DownloadTask downloadTask) {
        if (downloadTask == null || downloadTask.getEntity() == null) {
            return;
        }
        this.f24719A.m8733o(downloadTask.getEntity());
    }

    /* renamed from: d1 */
    public void m6120d1(DownloadTask downloadTask) {
        String str = this.f24722u;
        C1474g.m21707b(str, downloadTask.getTaskName() + ", " + downloadTask.getState());
        this.f24719A.m8733o(downloadTask.getEntity());
    }

    /* renamed from: e1 */
    public void m6119e1(DownloadTask downloadTask) {
        this.f24719A.m8737k(downloadTask.getEntity());
        String str = this.f24722u;
        C1474g.m21707b(str, "下载进度---" + downloadTask.getEntity().getPercent() + "下载速度---" + downloadTask.getEntity().getConvertSpeed());
    }

    /* renamed from: f1 */
    public void m6118f1(DownloadTask downloadTask) {
        String str = this.f24722u;
        C1474g.m21707b(str, downloadTask.getTaskName() + ", " + downloadTask.getState());
        this.f24719A.m8733o(downloadTask.getEntity());
    }

    /* renamed from: g1 */
    public void m6117g1(DownloadTask downloadTask) {
        this.f24719A.m8733o(downloadTask.getEntity());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.favor_all_t) {
            if (this.f24725x.isChecked()) {
                m6125Y0();
            } else {
                m6116h1();
            }
        } else if (id == R.id.favor_clear_t) {
            if (this.f24719A.m8740h()) {
                C1467b0.m21713e(this, getResources().getString(R.string.please_choose_mv));
            } else {
                this.f24721C.show();
            }
        } else if (id == R.id.tvRight) {
            if (this.f24723v.getText().equals(getResources().getString(R.string.edit))) {
                this.f24724w.setVisibility(0);
                this.f24723v.setText(getResources().getString(R.string.complete));
                this.f24719A.m8736l();
                return;
            }
            this.f24724w.setVisibility(4);
            this.f24723v.setText(getResources().getString(R.string.edit));
            this.f24725x.setChecked(false);
            for (CacheMovie cacheMovie : this.f24719A.getData()) {
                cacheMovie.setSelected(false);
            }
            this.f24719A.m8743e();
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_cache);
        getWindow().addFlags(128);
        m15551M0();
        m15548P0(getString(R.string.my_download));
        Aria.download(this).register();
        m6130T0();
        m6131S0();
    }
}
