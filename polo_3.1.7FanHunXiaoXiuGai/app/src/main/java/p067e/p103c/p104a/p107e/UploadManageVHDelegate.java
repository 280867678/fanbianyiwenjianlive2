package p067e.p103c.p104a.p107e;

import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.blmvl.blvl.adapter.UploadManageAdapter;
import com.blmvl.blvl.bean.UploadTaskInfo;
import com.blmvl.blvl.bean.UploadVideoTaskBean;
import com.blmvl.blvl.event.GetUploadTaskEvent;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import java.util.List;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p112j.UploadListener;
import p067e.p103c.p104a.p112j.UploadManager;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.DateUtil;
import p067e.p130f.p131a.p135d.TimeUtil;
import org1.greenrobot.eventbus.EventBus;

/* renamed from: e.c.a.e.y1 */
/* loaded from: classes.dex */
public class UploadManageVHDelegate extends VHDelegateImpl<UploadTaskInfo> {

    /* renamed from: g */
    public RoundedImageView f12694g;

    /* renamed from: h */
    public CustomTextView f12695h;

    /* renamed from: i */
    public CustomTextView f12696i;

    /* renamed from: j */
    public TextView f12697j;

    /* renamed from: k */
    public TextView f12698k;

    /* renamed from: l */
    public TextView f12699l;

    /* renamed from: m */
    public ProgressBar f12700m;

    /* renamed from: n */
    public TextView f12701n;

    /* renamed from: o */
    public TextView f12702o;

    /* renamed from: p */
    public UploadManager f12703p;

    /* renamed from: q */
    public UploadManageAdapter f12704q;

    /* compiled from: UploadManageVHDelegate.java */
    /* renamed from: e.c.a.e.y1$b */
    /* loaded from: classes.dex */
    public class C4116b implements UploadListener {
        public C4116b() {
        }

        @Override // p067e.p103c.p104a.p112j.UploadListener
        /* renamed from: a */
        public void mo9637a(UploadVideoTaskBean uploadVideoTaskBean, boolean z) {
            try {
                List items = UploadManageVHDelegate.this.f12704q.getItems();
                for (int i = 0; i < items.size(); i++) {
                    if (((UploadTaskInfo) items.get(i)).getTaskId() == uploadVideoTaskBean.getTaskId()) {
                        ((UploadTaskInfo) items.get(i)).setProgress(uploadVideoTaskBean.getProgress());
                        ((UploadTaskInfo) items.get(i)).setOnUpload(z);
                        UploadManageVHDelegate.this.f12704q.notifyDataSetChanged();
                        return;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // p067e.p103c.p104a.p112j.UploadListener
        /* renamed from: b */
        public void mo9636b(UploadVideoTaskBean uploadVideoTaskBean, boolean z) {
            UploadManageVHDelegate.this.m9959a(uploadVideoTaskBean, z, false);
        }

        @Override // p067e.p103c.p104a.p112j.UploadListener
        /* renamed from: c */
        public void mo9635c(UploadVideoTaskBean uploadVideoTaskBean, boolean z) {
            UploadManageVHDelegate.this.m9959a(uploadVideoTaskBean, z, true);
        }

        @Override // p067e.p103c.p104a.p112j.UploadListener
        /* renamed from: d */
        public void mo9634d(UploadVideoTaskBean uploadVideoTaskBean, boolean z) {
            try {
                EventBus.m309d().m320a(new GetUploadTaskEvent());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // p067e.p103c.p104a.p112j.UploadListener
        /* renamed from: e */
        public void mo9633e(UploadVideoTaskBean uploadVideoTaskBean, boolean z) {
            UploadManageVHDelegate.this.m9959a(uploadVideoTaskBean, z, false);
        }
    }

    public UploadManageVHDelegate(UploadManager bVar, UploadManageAdapter uploadManageAdapter) {
        this.f12703p = bVar;
        this.f12704q = uploadManageAdapter;
        this.f12703p.m9627a(new C4116b());
    }

    /* renamed from: b */
    public final void m9956b(View view) {
        this.f12694g = (RoundedImageView) view.findViewById(R.id.img_cover);
        this.f12695h = (CustomTextView) view.findViewById(R.id.tv_play_num);
        this.f12696i = (CustomTextView) view.findViewById(R.id.tv_video_duration);
        this.f12697j = (TextView) view.findViewById(R.id.tv_title);
        this.f12698k = (TextView) view.findViewById(R.id.tv_price);
        this.f12699l = (TextView) view.findViewById(R.id.tv_time);
        this.f12700m = (ProgressBar) view.findViewById(R.id.progress);
        this.f12701n = (TextView) view.findViewById(R.id.tv_progress);
        this.f12702o = (TextView) view.findViewById(R.id.tv_cancel);
        this.f12702o.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.e.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UploadManageVHDelegate.this.m9955c(view2);
            }
        });
    }

    /* renamed from: c */
    public /* synthetic */ void m9955c(View view) {
        try {
            if (this.f12703p != null) {
                if (m9230c().isUploadError()) {
                    this.f12703p.m9631a(m9230c().getTaskId());
                    EventBus.m309d().m320a(new GetUploadTaskEvent());
                } else if (m9230c().isOnUpload()) {
                    this.f12703p.m9631a(m9230c().getTaskId());
                    EventBus.m309d().m320a(new GetUploadTaskEvent());
                } else {
                    this.f12703p.m9624b(m9230c().getTaskId());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_upload_manage;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        m9956b(view);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(UploadTaskInfo uploadTaskInfo, int i) {
        super.mo9233a((UploadManageVHDelegate) uploadTaskInfo, i);
        if (uploadTaskInfo != null) {
            try {
                this.f12695h.setText(String.format("%s次播放", String.valueOf(0)));
                this.f12696i.setText(TimeUtil.m9111a(uploadTaskInfo.getDuration() / 1000));
                this.f12697j.setText(CustomWordUtil.m9462a(uploadTaskInfo.getTitle()));
                if (uploadTaskInfo.getVideoPrice() > 0) {
                    this.f12698k.setText(String.format("%s%s", String.valueOf(uploadTaskInfo.getVideoPrice()), "鑽石"));
                } else {
                    this.f12698k.setText(m9232b().getString(R.string.str_free));
                }
                if (uploadTaskInfo.getProgress() >= 0) {
                    this.f12700m.setProgress(uploadTaskInfo.getProgress());
                    this.f12701n.setText(String.format("%s%%", String.valueOf(uploadTaskInfo.getProgress())));
                }
                this.f12699l.setText(DateUtil.m9126a(uploadTaskInfo.getAddTime(), "yyyy-MM-dd HH:mm:ss"));
                ImgLoader.m9423c(m9232b(), uploadTaskInfo.getLocalCoverUrl(), this.f12694g);
                m9961a(uploadTaskInfo.getProgress(), uploadTaskInfo.isOnUpload(), uploadTaskInfo.isUploadError());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public final void m9961a(int i, boolean z, boolean z2) {
        if (z2) {
            this.f12702o.setEnabled(true);
            this.f12702o.setText(CustomWordUtil.m9463a((int) R.string.str_cancel_upload));
        } else if (i == 100) {
            this.f12702o.setEnabled(false);
            this.f12702o.setText(CustomWordUtil.m9463a((int) R.string.str_upload_completed));
        } else if (z) {
            this.f12702o.setEnabled(true);
            this.f12702o.setText(CustomWordUtil.m9463a((int) R.string.str_cancel_upload));
        } else {
            this.f12702o.setEnabled(true);
            this.f12702o.setText(CustomWordUtil.m9463a((int) R.string.str_restart));
        }
    }

    /* renamed from: a */
    public final void m9959a(UploadVideoTaskBean uploadVideoTaskBean, boolean z, boolean z2) {
        try {
            if (this.f12704q != null) {
                List items = this.f12704q.getItems();
                for (int i = 0; i < items.size(); i++) {
                    if (((UploadTaskInfo) items.get(i)).getTaskId() == uploadVideoTaskBean.getTaskId()) {
                        ((UploadTaskInfo) items.get(i)).setOnUpload(z);
                        ((UploadTaskInfo) items.get(i)).setUploadError(z2);
                        this.f12704q.notifyDataSetChanged();
                        return;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
