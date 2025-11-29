package d.e.d;

import android.support.v4.app.FragmentActivity;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.duoduo.data.model.h;
import com.duoduo.media.e;
import com.duoduo.util.f0;
import com.duoduo.util.g;
import com.shoujiduoduo.dj.R;
import d.e.c.d;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DownloadDetailAdapter.java */
/* loaded from: classes.dex */
public class j extends d.e.d.h1.b<h> {

    /* renamed from: f  reason: collision with root package name */
    private static final int[] f8831f = {R.drawable.ic_quality_lq, R.drawable.ic_quality_nq, R.drawable.ic_quality_hq, R.drawable.ic_quality_sq};

    /* renamed from: e  reason: collision with root package name */
    private SparseArray<View> f8832e = new SparseArray<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DownloadDetailAdapter.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8833a = new int[d.values().length];

        static {
            try {
                f8833a[d.FAILED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8833a[d.PAUSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8833a[d.WAITING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8833a[d.DOWNLOADING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8833a[d.COMPLETED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DownloadDetailAdapter.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        TextView f8834a;

        /* renamed from: b  reason: collision with root package name */
        TextView f8835b;

        /* renamed from: c  reason: collision with root package name */
        TextView f8836c;

        /* renamed from: d  reason: collision with root package name */
        ImageView f8837d;

        /* renamed from: e  reason: collision with root package name */
        ImageView f8838e;

        /* renamed from: f  reason: collision with root package name */
        ImageView f8839f;

        /* renamed from: g  reason: collision with root package name */
        ProgressBar f8840g;

        /* renamed from: h  reason: collision with root package name */
        View f8841h;

        private b() {
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    private void a(h hVar, b bVar) {
        bVar.f8835b.setText(hVar.f3631a.f3688b);
        bVar.f8837d.setImageResource(f8831f[hVar.n]);
        bVar.f8836c.setText(hVar.b());
        bVar.f8840g.setProgress(hVar.f3636f);
        bVar.f8840g.setVisibility(0);
        bVar.f8834a.setVisibility(4);
        a(hVar.f3641k, bVar);
    }

    private View c(int i2) {
        return this.f8832e.get(i2);
    }

    @Override // d.e.d.h1.b, android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        b bVar;
        int i3;
        if (view == null) {
            view = this.f8639c.getLayoutInflater().inflate(R.layout.list_item_download_task, viewGroup, false);
            bVar = new b(null);
            bVar.f8834a = (TextView) view.findViewById(R.id.list_song_index);
            bVar.f8835b = (TextView) view.findViewById(R.id.list_chapter_name);
            bVar.f8836c = (TextView) view.findViewById(R.id.list_task_info);
            bVar.f8837d = (ImageView) view.findViewById(R.id.list_task_quality);
            bVar.f8838e = (ImageView) view.findViewById(R.id.btn_opt_menu);
            bVar.f8838e.setOnClickListener(this.f8637a);
            bVar.f8839f = (ImageView) view.findViewById(R.id.img_state);
            bVar.f8840g = (ProgressBar) view.findViewById(R.id.progressBar);
            bVar.f8841h = view;
            view.setTag(R.id.download_tag_holder, bVar);
        } else {
            bVar = (b) view.getTag(R.id.download_tag_holder);
            this.f8832e.delete(((Integer) view.getTag(R.id.download_tag_id)).intValue());
        }
        bVar.f8838e.setTag(Integer.valueOf(i2));
        h item = getItem(i2);
        a(item, bVar);
        TextView textView = bVar.f8834a;
        textView.setText("" + (i2 + 1));
        view.setTag(R.id.download_tag_id, Integer.valueOf(item.a().f3709a));
        this.f8832e.put(item.a().f3709a, view);
        if (item.f3631a != null && e.x().c(item.f3631a.f3687a) && item.f3641k == d.COMPLETED) {
            bVar.f8834a.setVisibility(4);
            bVar.f8839f.setVisibility(0);
            bVar.f8839f.setImageResource(R.drawable.icon_download_playing);
            if (f0.a(g.SP_CUR_THEME_ID, 1) == 3) {
                i3 = this.f8639c.getResources().getColor(R.color.mine_list_item_bg_sel_classic);
            } else {
                i3 = this.f8639c.getResources().getColor(R.color.mine_list_item_bg_sel);
            }
            bVar.f8841h.setBackgroundColor(i3);
        } else if (f0.a(g.SP_CUR_THEME_ID, 1) == 3) {
            bVar.f8841h.setBackgroundResource(R.drawable.mine_item_bg_selector_classic);
        } else {
            bVar.f8841h.setBackgroundResource(R.drawable.mine_item_bg_selector);
        }
        return view;
    }

    void a(h hVar) {
        View c2 = c(hVar.a().f3709a);
        if (c2 != null) {
            a(hVar, (b) c2.getTag(R.id.download_tag_holder));
        }
    }

    private void a(d dVar, b bVar) {
        bVar.f8839f.setVisibility(0);
        int i2 = a.f8833a[dVar.ordinal()];
        if (i2 == 1) {
            bVar.f8839f.setImageResource(R.drawable.icon_download_fail);
        } else if (i2 == 2) {
            bVar.f8839f.setImageResource(R.drawable.icon_download_pause);
        } else if (i2 == 3) {
            bVar.f8839f.setImageResource(R.drawable.icon_download_wait);
        } else if (i2 == 4) {
            bVar.f8839f.setImageResource(R.drawable.icon_download_play);
        } else if (i2 == 5) {
            bVar.f8839f.setImageBitmap(null);
            bVar.f8839f.setVisibility(4);
            bVar.f8840g.setVisibility(8);
            bVar.f8834a.setVisibility(0);
            bVar.f8836c.setText(R.string.ui_done);
        }
    }
}
