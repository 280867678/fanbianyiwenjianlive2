package com.limit.cache.p342ui.page.mine;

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
import com.basics.frame.widget.C3341f;
import com.basics.frame.widget.DialogC3342g;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.limit.cache.adapter.DownloadMovieAdapter;
import com.limit.cache.bean.CacheMovie;
import com.limit.cache.bean.DownloadMovie;
import com.limit.cache.bean.VideoCacheEvent;
import com.limit.cache.p336d.C5386n;
import com.limit.cache.p336d.C5391o;
import com.p481cw.p482x173d658.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.greenrobot.eventbus.C7786c;
import p063c.p089d.p090a.p093l.C1459g;
import p063c.p089d.p090a.p093l.C1471p;
import p063c.p089d.p090a.p093l.C1483z;

/* renamed from: com.limit.cache.ui.page.mine.CacheActivity */
/* loaded from: classes.dex */
public class CacheActivity extends BaseActivity implements DialogC3342g.AbstractC3343a, View.OnClickListener {

    /* renamed from: A */
    private DownloadMovieAdapter f24079A;

    /* renamed from: C */
    private DialogC3342g f24081C;

    /* renamed from: v */
    private TextView f24083v;

    /* renamed from: w */
    private View f24084w;

    /* renamed from: x */
    private CheckBox f24085x;

    /* renamed from: y */
    private TextView f24086y;

    /* renamed from: z */
    private RecyclerView f24087z;

    /* renamed from: u */
    private String f24082u = "CacheActivity";

    /* renamed from: B */
    private Map<String, Integer> f24080B = new HashMap();

    /* renamed from: G0 */
    private void m5858G0(String str) {
        List<CacheMovie> data = this.f24079A.getData();
        Iterator<CacheMovie> it = data.iterator();
        while (it.hasNext()) {
            CacheMovie next = it.next();
            if (str.contains(next.getId())) {
                C5391o.f22903a.m7413a(next.getMid());
                C5386n.m7420b(next.getEntity(), this);
                it.remove();
            }
        }
        if (data.size() == 0) {
            this.f24083v.setVisibility(4);
            this.f24084w.setVisibility(8);
        }
        this.f24081C.dismiss();
        C7786c.m177c().m168l(new VideoCacheEvent(-1));
        this.f24079A.notifyDataSetChanged();
    }

    /* renamed from: H0 */
    private void m5857H0() {
        try {
            List<CacheMovie> data = this.f24079A.getData();
            StringBuilder sb = new StringBuilder();
            for (CacheMovie cacheMovie : data) {
                if (cacheMovie.isSelected()) {
                    sb.append(cacheMovie.getId());
                    sb.append(",");
                }
            }
            if (TextUtils.isEmpty(sb.toString())) {
                C1483z.m20581e(this, getResources().getString(R.string.please_choose_mv));
            } else {
                m5858G0(new StringBuilder(sb.substring(0, sb.length() - 1)).toString());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: I0 */
    private void m5856I0() {
        List<DownloadMovie> m7410d = C5391o.f22903a.m7410d();
        if (m7410d.size() > 0) {
            this.f24083v.setVisibility(0);
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < m7410d.size(); i++) {
            DownloadMovie downloadMovie = m7410d.get(i);
            CacheMovie cacheMovie = new CacheMovie();
            cacheMovie.setId(downloadMovie.getId() + "");
            cacheMovie.setMid(downloadMovie.getMovieId());
            cacheMovie.setUrl(downloadMovie.getUrl());
            cacheMovie.setTitle(downloadMovie.getTitle());
            cacheMovie.setCover(downloadMovie.getCover());
            cacheMovie.setDuration(downloadMovie.getDuration());
            cacheMovie.setEntity(C5386n.m7418d(downloadMovie.getUrl(), this));
            this.f24080B.put(downloadMovie.getUrl(), Integer.valueOf(i));
            arrayList.add(cacheMovie);
        }
        m5849P0(arrayList);
    }

    /* renamed from: J0 */
    private void m5855J0() {
        this.f24083v = (TextView) findViewById(R.id.tvRight);
        this.f24087z = (RecyclerView) findViewById(R.id.rl_mv);
        this.f24084w = findViewById(R.id.favor_bottom_root_l);
        this.f24085x = (CheckBox) findViewById(R.id.favor_all_t);
        this.f24086y = (TextView) findViewById(R.id.favor_clear_t);
        DialogC3342g dialogC3342g = new DialogC3342g(this, getString(R.string.sure_delete_video));
        this.f24081C = dialogC3342g;
        dialogC3342g.m14551g(this);
        this.f24083v.setText(R.string.edit);
        this.f24087z.setLayoutManager(new LinearLayoutManager(this));
        this.f24083v.setOnClickListener(this);
        this.f24086y.setOnClickListener(this);
        this.f24085x.setOnClickListener(this);
    }

    /* renamed from: K0 */
    public /* synthetic */ void m5853L0(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        CheckBox checkBox;
        String str;
        if (!C3341f.m14558a()) {
            return;
        }
        CacheMovie item = this.f24079A.getItem(i);
        if (this.f24079A.m7838i()) {
            item.setSelected(!item.isSelected());
            this.f24079A.notifyItemChanged(i);
            if (this.f24079A.m7840g()) {
                this.f24085x.setChecked(true);
                checkBox = this.f24085x;
                str = "取消全选";
            } else {
                this.f24085x.setChecked(false);
                checkBox = this.f24085x;
                str = "全选";
            }
            checkBox.setText(str);
            return;
        }
        AbsEntity entity = this.f24079A.getItem(i).getEntity();
        if (entity == null) {
            return;
        }
        if (entity.getState() == 1) {
            LocalVideoPlayActivity.m5837J0(((DownloadEntity) entity).getFilePath(), item.getTitle(), item.getCover(), true, this);
            return;
        }
        C1471p.m20641b("download", "current state=" + entity.getState() + " current url=" + entity.getKey());
        if (entity.getState() == 3 || entity.getState() == 5) {
            C1483z.m20581e(this, "请稍后...");
            return;
        }
        if (entity.getState() == 4) {
            C5386n.m7415g(entity, this);
        } else {
            C5386n.m7414h(entity, this);
        }
        this.f24079A.notifyItemChanged(i);
    }

    /* renamed from: O0 */
    private void m5850O0() {
        this.f24085x.setText("取消全选");
        for (CacheMovie cacheMovie : this.f24079A.getData()) {
            cacheMovie.setSelected(true);
        }
        this.f24079A.notifyDataSetChanged();
    }

    /* renamed from: P0 */
    private void m5849P0(List<CacheMovie> list) {
        this.f24079A = new DownloadMovieAdapter(list);
        this.f24079A.setEmptyView(LayoutInflater.from(this).inflate(R.layout.empty_activity_two, (ViewGroup) this.f24087z, false));
        this.f24087z.setAdapter(this.f24079A);
        this.f24079A.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.mine.i
            {
                CacheActivity.this = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                CacheActivity.this.m5853L0(baseQuickAdapter, view, i);
            }
        });
    }

    /* renamed from: X0 */
    private void m5841X0() {
        this.f24085x.setText("全选");
        for (CacheMovie cacheMovie : this.f24079A.getData()) {
            cacheMovie.setSelected(false);
        }
        this.f24079A.notifyDataSetChanged();
    }

    /* renamed from: M0 */
    public void m5852M0(DownloadTask downloadTask) {
        String str = this.f24082u;
        C1459g.m20686b(str, downloadTask.getTaskName() + ", " + downloadTask.getState());
    }

    /* renamed from: N0 */
    public void m5851N0(DownloadTask downloadTask) {
        this.f24079A.m7832o(downloadTask.getEntity());
    }

    /* renamed from: Q0 */
    public void m5848Q0(DownloadTask downloadTask) {
        this.f24079A.m7832o(downloadTask.getEntity());
    }

    /* renamed from: R0 */
    public void m5847R0(DownloadTask downloadTask) {
        this.f24079A.m7832o(downloadTask.getEntity());
    }

    /* renamed from: S0 */
    public void m5846S0(DownloadTask downloadTask) {
        if (downloadTask == null || downloadTask.getEntity() == null) {
            return;
        }
        this.f24079A.m7832o(downloadTask.getEntity());
    }

    /* renamed from: T0 */
    public void m5845T0(DownloadTask downloadTask) {
        String str = this.f24082u;
        C1459g.m20686b(str, downloadTask.getTaskName() + ", " + downloadTask.getState());
        this.f24079A.m7832o(downloadTask.getEntity());
    }

    /* renamed from: U0 */
    public void m5844U0(DownloadTask downloadTask) {
        this.f24079A.m7836k(downloadTask.getEntity());
        String str = this.f24082u;
        C1459g.m20686b(str, "下载进度---" + downloadTask.getEntity().getPercent() + "下载速度---" + downloadTask.getEntity().getConvertSpeed());
    }

    /* renamed from: V0 */
    public void m5843V0(DownloadTask downloadTask) {
        String str = this.f24082u;
        C1459g.m20686b(str, downloadTask.getTaskName() + ", " + downloadTask.getState());
        this.f24079A.m7832o(downloadTask.getEntity());
    }

    /* renamed from: W0 */
    public void m5842W0(DownloadTask downloadTask) {
        this.f24079A.m7832o(downloadTask.getEntity());
    }

    @Override // com.basics.frame.widget.DialogC3342g.AbstractC3343a
    /* renamed from: a */
    public void mo5347a() {
        m5857H0();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.favor_all_t) {
            if (this.f24085x.isChecked()) {
                m5850O0();
            } else {
                m5841X0();
            }
        } else if (id == R.id.favor_clear_t) {
            if (this.f24079A.m7839h()) {
                C1483z.m20581e(this, getResources().getString(R.string.please_choose_mv));
            } else {
                this.f24081C.show();
            }
        } else if (id == R.id.tvRight) {
            if (this.f24083v.getText().equals(getResources().getString(R.string.edit))) {
                this.f24084w.setVisibility(0);
                this.f24083v.setText(getResources().getString(R.string.complete));
                this.f24079A.m7835l();
                return;
            }
            this.f24084w.setVisibility(4);
            this.f24083v.setText(getResources().getString(R.string.edit));
            this.f24085x.setChecked(false);
            for (CacheMovie cacheMovie : this.f24079A.getData()) {
                cacheMovie.setSelected(false);
            }
            this.f24079A.m7842e();
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_cache);
        getWindow().addFlags(128);
        m14615C0();
        m14612F0(getString(R.string.my_download));
        Aria.download(this).register();
        m5855J0();
        m5856I0();
    }
}
