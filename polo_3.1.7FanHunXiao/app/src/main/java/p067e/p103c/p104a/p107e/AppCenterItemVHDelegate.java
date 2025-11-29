package p067e.p103c.p104a.p107e;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.bean.AppCenterItemBean;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.WebViewUtil;

/* renamed from: e.c.a.e.q */
/* loaded from: classes.dex */
public class AppCenterItemVHDelegate extends VHDelegateImpl<AppCenterItemBean> {

    /* renamed from: g */
    public ImageView f12553g;

    /* renamed from: h */
    public TextView f12554h;

    /* renamed from: i */
    public TextView f12555i;

    /* renamed from: j */
    public TextView f12556j;

    /* compiled from: AppCenterItemVHDelegate.java */
    /* renamed from: e.c.a.e.q$a */
    /* loaded from: classes.dex */
    public class C4107a extends HttpCallback {
        public C4107a(AppCenterItemVHDelegate qVar) {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
        }
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_app_center_item;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        this.f12553g = (ImageView) view.findViewById(R.id.img_app);
        this.f12554h = (TextView) view.findViewById(R.id.tv_app_name);
        this.f12555i = (TextView) view.findViewById(R.id.tv_download_count);
        this.f12556j = (TextView) view.findViewById(R.id.tv_desc);
        TextView textView = (TextView) view.findViewById(R.id.tv_download);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(AppCenterItemBean appCenterItemBean, int i) {
        super.mo9233a((AppCenterItemVHDelegate) appCenterItemBean, i);
        if (appCenterItemBean != null) {
            try {
                if (!TextUtils.isEmpty(appCenterItemBean.getImg_url())) {
                    appCenterItemBean.getImg_url();
                    ImgLoader.m9425b(m9232b(), CustomWordUtil.m9462a(appCenterItemBean.getImg_url()), this.f12553g, R.mipmap.img_square_default);
                }
                this.f12554h.setText(CustomWordUtil.m9462a(appCenterItemBean.getTitle()));
                this.f12555i.setText(String.format("%s次下載", String.valueOf(appCenterItemBean.getClicked())));
                this.f12556j.setText(CustomWordUtil.m9462a(appCenterItemBean.getDescription()));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9235a(View view, AppCenterItemBean appCenterItemBean, int i) {
        super.mo9235a(view, (View) appCenterItemBean, i);
        if (appCenterItemBean != null) {
            try {
                if (!TextUtils.isEmpty(appCenterItemBean.getLink_url())) {
                    WebViewUtil.m9087a(m9232b(), appCenterItemBean.getLink_url());
                }
                HttpUtil.m9659n(appCenterItemBean.getId(), new C4107a(this));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
