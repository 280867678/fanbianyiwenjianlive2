package p067e.p103c.p104a.p107e;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.bean.VideoCollectInfoBean;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.NumberUtil;
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.e.c2 */
/* loaded from: classes.dex */
public class VideoCollectManageListVHDelegate extends VHDelegateImpl<VideoCollectInfoBean> {

    /* renamed from: g */
    public RoundedImageView f12360g;

    /* renamed from: h */
    public TextView f12361h;

    /* renamed from: i */
    public CustomTextView f12362i;

    /* renamed from: j */
    public CustomTextView f12363j;

    /* renamed from: k */
    public ImageView f12364k;

    /* renamed from: l */
    public AbstractC4086a f12365l;

    /* renamed from: m */
    public TextView f12366m;

    /* compiled from: VideoCollectManageListVHDelegate.java */
    /* renamed from: e.c.a.e.c2$a */
    /* loaded from: classes.dex */
    public interface AbstractC4086a {
        /* renamed from: a */
        void mo9801a(View view, VideoCollectInfoBean videoCollectInfoBean, int i);
    }

    public VideoCollectManageListVHDelegate(AbstractC4086a aVar) {
        this.f12365l = aVar;
    }

    /* renamed from: b */
    public final void m10154b(View view) {
        this.f12360g = (RoundedImageView) view.findViewById(R.id.img_cover);
        this.f12361h = (TextView) view.findViewById(R.id.tv_title);
        this.f12362i = (CustomTextView) view.findViewById(R.id.tv_like_num);
        this.f12363j = (CustomTextView) view.findViewById(R.id.tv_video_num);
        this.f12364k = (ImageView) view.findViewById(R.id.img_more);
        this.f12364k.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.e.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                VideoCollectManageListVHDelegate.this.m10153c(view2);
            }
        });
        this.f12366m = (TextView) view.findViewById(R.id.tv_status);
        this.f12366m.setText(m9232b().getString(R.string.str_top));
        this.f12366m.setBackgroundResource(R.drawable.bg_img_top);
        this.f12366m.setVisibility(8);
    }

    /* renamed from: c */
    public /* synthetic */ void m10153c(View view) {
        AbstractC4086a aVar = this.f12365l;
        if (aVar != null) {
            aVar.mo9801a(view, m9230c(), m9229d());
        }
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_video_collect_manage_list;
    }

    public void setOnMoreClickListener(AbstractC4086a aVar) {
        this.f12365l = aVar;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        m10154b(view);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(VideoCollectInfoBean videoCollectInfoBean, int i) {
        super.mo9233a((VideoCollectManageListVHDelegate) videoCollectInfoBean, i);
        if (videoCollectInfoBean != null) {
            try {
                this.f12361h.setText(CustomWordUtil.m9462a(videoCollectInfoBean.getTitle()));
                ImgLoader.m9425b(m9232b(), CustomWordUtil.m9462a(videoCollectInfoBean.getImage_url()), this.f12360g, R.drawable.bg_cover_default_horizontal);
                this.f12362i.setText(String.format("%s人喜欢", NumberUtil.m9067a(videoCollectInfoBean.getLike_count(), 1)));
                this.f12363j.setText(String.format("共%s集", String.valueOf(videoCollectInfoBean.getVideo_count())));
                if (videoCollectInfoBean.getIs_top() == 1) {
                    this.f12366m.setVisibility(0);
                } else {
                    this.f12366m.setVisibility(8);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
