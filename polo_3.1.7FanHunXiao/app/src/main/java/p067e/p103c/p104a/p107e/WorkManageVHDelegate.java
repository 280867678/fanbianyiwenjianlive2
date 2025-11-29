package p067e.p103c.p104a.p107e;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.adapter.WorkManageAdapter;
import com.blmvl.blvl.bean.VideoBean;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p113k.Constants;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p103c.p104a.p113k.SpecialTxtColorUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.NumberUtil;
import p067e.p130f.p131a.p135d.WordUtil;

/* renamed from: e.c.a.e.b3 */
/* loaded from: classes.dex */
public class WorkManageVHDelegate extends VHDelegateImpl<VideoBean> {

    /* renamed from: g */
    public RoundedImageView f12343g;

    /* renamed from: h */
    public CustomTextView f12344h;

    /* renamed from: i */
    public CustomTextView f12345i;

    /* renamed from: j */
    public TextView f12346j;

    /* renamed from: k */
    public TextView f12347k;

    /* renamed from: l */
    public TextView f12348l;

    /* renamed from: m */
    public ImageView f12349m;

    /* renamed from: n */
    public TextView f12350n;

    /* renamed from: o */
    public WorkManageAdapter.AbstractC0717a f12351o;

    public WorkManageVHDelegate(int i, WorkManageAdapter.AbstractC0717a aVar) {
        this.f12351o = aVar;
    }

    /* renamed from: b */
    public final void m10161b(View view) {
        this.f12343g = (RoundedImageView) view.findViewById(R.id.img_cover);
        this.f12344h = (CustomTextView) view.findViewById(R.id.tv_play_num);
        this.f12345i = (CustomTextView) view.findViewById(R.id.tv_video_duration);
        this.f12346j = (TextView) view.findViewById(R.id.tv_title);
        this.f12347k = (TextView) view.findViewById(R.id.tv_num);
        this.f12348l = (TextView) view.findViewById(R.id.tv_time_hint);
        this.f12349m = (ImageView) view.findViewById(R.id.img_more);
        this.f12349m.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.e.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WorkManageVHDelegate.this.m10160c(view2);
            }
        });
        this.f12349m.setVisibility(8);
        this.f12350n = (TextView) view.findViewById(R.id.tv_status);
        this.f12350n.setText("");
        this.f12350n.setBackground(null);
    }

    /* renamed from: c */
    public /* synthetic */ void m10160c(View view) {
        WorkManageAdapter.AbstractC0717a aVar = this.f12351o;
        if (aVar != null) {
            aVar.mo20197a(view, m9230c(), m9229d());
        }
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_work_manage;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        m10161b(view);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(VideoBean videoBean, int i) {
        super.mo9233a((WorkManageVHDelegate) videoBean, i);
        if (videoBean != null) {
            try {
                String title = videoBean.getTitle();
                String str = Constants.f13019a;
                if (!TextUtils.isEmpty(str)) {
                    this.f12346j.setText(SpecialTxtColorUtil.m9513a(m9232b().getResources().getColor(R.color.color_fcd935), title, str));
                } else {
                    this.f12346j.setText(title);
                }
                this.f12345i.setText(String.format("%s", CustomWordUtil.m9462a(videoBean.getDuration_str())));
                if (videoBean.getCoins() > 0) {
                    this.f12347k.setText(String.format("%s%s", String.valueOf(videoBean.getCoins()), "鑽石"));
                    this.f12347k.setTextColor(m9232b().getResources().getColor(R.color.color_d2a152));
                } else {
                    this.f12347k.setText(m9232b().getString(R.string.str_free));
                    this.f12347k.setTextColor(m9232b().getResources().getColor(R.color.third_text_color));
                }
                this.f12344h.setText(String.format("%s次播放", NumberUtil.m9067a(videoBean.getRating(), 1)));
                ImgLoader.m9424b(WordUtil.m9084a(videoBean.getCover_thumb_url()), this.f12343g, (int) R.drawable.bg_cover_default_horizontal);
                this.f12348l.setText(CustomWordUtil.m9462a(videoBean.getCreated_str()));
                if (videoBean.getIs_hide() == 1) {
                    this.f12349m.setVisibility(0);
                } else if (videoBean.getStatus() == 1) {
                    if (videoBean.getIs_top() == 1) {
                        this.f12350n.setText(m9232b().getString(R.string.str_top));
                        this.f12350n.setBackgroundResource(R.drawable.bg_img_top);
                    } else {
                        this.f12350n.setText("");
                        this.f12350n.setBackground(null);
                    }
                    this.f12349m.setVisibility(0);
                } else if (videoBean.getStatus() == 2) {
                    this.f12349m.setVisibility(8);
                } else if (videoBean.getStatus() == 0) {
                    this.f12349m.setVisibility(8);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
