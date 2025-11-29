package e.c.a.e;

import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.blmvl.blvl.adapter.UploadManageAdapter;
import com.blmvl.blvl.bean.UploadTaskInfo;
import com.blmvl.blvl.bean.UploadVideoTaskBean;
import com.blmvl.blvl.event.GetUploadTaskEvent;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.k.n;
import e.c.a.k.s;
import e.f.a.b.d;
import e.f.a.d.j;
import e.f.a.d.l0;
import h.a.a.c;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* compiled from: UploadManageVHDelegate.java */
/* loaded from: classes.dex */
public class y1 extends d<UploadTaskInfo> {

    /* renamed from: g  reason: collision with root package name */
    public RoundedImageView f8297g;

    /* renamed from: h  reason: collision with root package name */
    public CustomTextView f8298h;

    /* renamed from: i  reason: collision with root package name */
    public CustomTextView f8299i;
    public TextView j;
    public TextView k;
    public TextView l;
    public ProgressBar m;
    public TextView n;
    public TextView o;
    public e.c.a.j.b p;
    public UploadManageAdapter q;

    /* compiled from: UploadManageVHDelegate.java */
    /* loaded from: classes.dex */
    public class b implements e.c.a.j.a {
        public b() {
        }

        @Override // e.c.a.j.a
        public void a(UploadVideoTaskBean uploadVideoTaskBean, boolean z) {
            try {
                List items = y1.this.q.getItems();
                for (int i2 = 0; i2 < items.size(); i2++) {
                    if (((UploadTaskInfo) items.get(i2)).getTaskId() == uploadVideoTaskBean.getTaskId()) {
                        ((UploadTaskInfo) items.get(i2)).setProgress(uploadVideoTaskBean.getProgress());
                        ((UploadTaskInfo) items.get(i2)).setOnUpload(z);
                        y1.this.q.notifyDataSetChanged();
                        return;
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // e.c.a.j.a
        public void b(UploadVideoTaskBean uploadVideoTaskBean, boolean z) {
            y1.this.a(uploadVideoTaskBean, z, false);
        }

        @Override // e.c.a.j.a
        public void c(UploadVideoTaskBean uploadVideoTaskBean, boolean z) {
            y1.this.a(uploadVideoTaskBean, z, true);
        }

        @Override // e.c.a.j.a
        public void d(UploadVideoTaskBean uploadVideoTaskBean, boolean z) {
            try {
                c.d().a(new GetUploadTaskEvent());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // e.c.a.j.a
        public void e(UploadVideoTaskBean uploadVideoTaskBean, boolean z) {
            y1.this.a(uploadVideoTaskBean, z, false);
        }
    }

    public y1(e.c.a.j.b bVar, UploadManageAdapter uploadManageAdapter) {
        this.p = bVar;
        this.q = uploadManageAdapter;
        this.p.a(new b());
    }

    public final void b(View view) {
        this.f8297g = (RoundedImageView) view.findViewById(R.id.img_cover);
        this.f8298h = (CustomTextView) view.findViewById(R.id.tv_play_num);
        this.f8299i = (CustomTextView) view.findViewById(R.id.tv_video_duration);
        this.j = (TextView) view.findViewById(R.id.tv_title);
        this.k = (TextView) view.findViewById(R.id.tv_price);
        this.l = (TextView) view.findViewById(R.id.tv_time);
        this.m = (ProgressBar) view.findViewById(R.id.progress);
        this.n = (TextView) view.findViewById(R.id.tv_progress);
        this.o = (TextView) view.findViewById(R.id.tv_cancel);
        this.o.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.e.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                y1.this.c(view2);
            }
        });
    }

    public /* synthetic */ void c(View view) {
        try {
            if (this.p != null) {
                if (c().isUploadError()) {
                    this.p.a(c().getTaskId());
                    c.d().a(new GetUploadTaskEvent());
                } else if (c().isOnUpload()) {
                    this.p.a(c().getTaskId());
                    c.d().a(new GetUploadTaskEvent());
                } else {
                    this.p.b(c().getTaskId());
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_upload_manage;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(UploadTaskInfo uploadTaskInfo, int i2) {
        super.a((y1) uploadTaskInfo, i2);
        if (uploadTaskInfo != null) {
            try {
                this.f8298h.setText(String.format("%s次播放", String.valueOf(0)));
                this.f8299i.setText(l0.a(uploadTaskInfo.getDuration() / 1000));
                this.j.setText(n.a(uploadTaskInfo.getTitle()));
                if (uploadTaskInfo.getVideoPrice() > 0) {
                    this.k.setText(String.format("%s%s", String.valueOf(uploadTaskInfo.getVideoPrice()), "鑽石"));
                } else {
                    this.k.setText(b().getString(R.string.str_free));
                }
                if (uploadTaskInfo.getProgress() >= 0) {
                    this.m.setProgress(uploadTaskInfo.getProgress());
                    this.n.setText(String.format("%s%%", String.valueOf(uploadTaskInfo.getProgress())));
                }
                this.l.setText(j.a(uploadTaskInfo.getAddTime(), "yyyy-MM-dd HH:mm:ss"));
                s.c(b(), uploadTaskInfo.getLocalCoverUrl(), this.f8297g);
                a(uploadTaskInfo.getProgress(), uploadTaskInfo.isOnUpload(), uploadTaskInfo.isUploadError());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public final void a(int i2, boolean z, boolean z2) {
        if (z2) {
            this.o.setEnabled(true);
            this.o.setText(n.a((int) R.string.str_cancel_upload));
        } else if (i2 == 100) {
            this.o.setEnabled(false);
            this.o.setText(n.a((int) R.string.str_upload_completed));
        } else if (z) {
            this.o.setEnabled(true);
            this.o.setText(n.a((int) R.string.str_cancel_upload));
        } else {
            this.o.setEnabled(true);
            this.o.setText(n.a((int) R.string.str_restart));
        }
    }

    public final void a(UploadVideoTaskBean uploadVideoTaskBean, boolean z, boolean z2) {
        try {
            if (this.q != null) {
                List items = this.q.getItems();
                for (int i2 = 0; i2 < items.size(); i2++) {
                    if (((UploadTaskInfo) items.get(i2)).getTaskId() == uploadVideoTaskBean.getTaskId()) {
                        ((UploadTaskInfo) items.get(i2)).setOnUpload(z);
                        ((UploadTaskInfo) items.get(i2)).setUploadError(z2);
                        this.q.notifyDataSetChanged();
                        return;
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
