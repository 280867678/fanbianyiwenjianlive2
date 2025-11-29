package p067e.p103c.p104a.p107e;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.SystemNoticeBean;
import com.makeramen.roundedimageview.RoundedImageView;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.DpUtil;

/* renamed from: e.c.a.e.x1 */
/* loaded from: classes.dex */
public class SystemNoticeVHDelegate extends VHDelegateImpl<SystemNoticeBean> {

    /* renamed from: g */
    public TextView f12681g;

    /* renamed from: h */
    public TextView f12682h;

    /* renamed from: i */
    public RoundedImageView f12683i;

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_system_notice_with_img;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        this.f12681g = (TextView) view.findViewById(R.id.tv_time);
        RoundedImageView roundedImageView = (RoundedImageView) view.findViewById(R.id.img_avatar);
        this.f12683i = (RoundedImageView) view.findViewById(R.id.img_cover);
        this.f12682h = (TextView) view.findViewById(R.id.tv_content);
        this.f12682h.setAutoLinkMask(15);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(SystemNoticeBean systemNoticeBean, int i) {
        super.mo9233a((SystemNoticeVHDelegate) systemNoticeBean, i);
        if (systemNoticeBean != null) {
            try {
                this.f12681g.setText(CustomWordUtil.m9462a(systemNoticeBean.getCreated_at()));
                String a = CustomWordUtil.m9462a(systemNoticeBean.getDescription());
                String a2 = CustomWordUtil.m9462a(systemNoticeBean.getImage());
                if (!TextUtils.isEmpty(a) && TextUtils.isEmpty(a2)) {
                    this.f12682h.setVisibility(0);
                    this.f12683i.setVisibility(8);
                    this.f12682h.setText(a);
                } else if (TextUtils.isEmpty(a) && !TextUtils.isEmpty(a2)) {
                    this.f12682h.setVisibility(8);
                    this.f12683i.setVisibility(0);
                    this.f12683i.setCornerRadius(DpUtil.m9101a(m9232b(), 5));
                    ImgLoader.m9423c(m9232b(), a2, this.f12683i);
                } else if (TextUtils.isEmpty(a) || TextUtils.isEmpty(a2)) {
                    this.f12682h.setVisibility(8);
                    this.f12683i.setVisibility(8);
                } else {
                    this.f12682h.setVisibility(0);
                    this.f12683i.setVisibility(0);
                    this.f12683i.setCornerRadius(DpUtil.m9101a(m9232b(), 5), DpUtil.m9101a(m9232b(), 5), 0.0f, 0.0f);
                    this.f12682h.setText(a);
                    ImgLoader.m9423c(m9232b(), a2, this.f12683i);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
