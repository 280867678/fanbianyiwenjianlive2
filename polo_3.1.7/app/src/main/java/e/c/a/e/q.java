package e.c.a.e;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.bean.AppCenterItemBean;
import e.c.a.k.n;
import e.c.a.k.s;
import e.f.a.b.d;
import e.f.a.d.p0;
import me.pzyhe.gdlrup.R;

/* compiled from: AppCenterItemVHDelegate.java */
/* loaded from: classes.dex */
public class q extends d<AppCenterItemBean> {

    /* renamed from: g  reason: collision with root package name */
    public ImageView f8208g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f8209h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f8210i;
    public TextView j;

    /* compiled from: AppCenterItemVHDelegate.java */
    /* loaded from: classes.dex */
    public class a extends e.c.a.i.a {
        public a(q qVar) {
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
        }
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_app_center_item;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        this.f8208g = (ImageView) view.findViewById(R.id.img_app);
        this.f8209h = (TextView) view.findViewById(R.id.tv_app_name);
        this.f8210i = (TextView) view.findViewById(R.id.tv_download_count);
        this.j = (TextView) view.findViewById(R.id.tv_desc);
        TextView textView = (TextView) view.findViewById(R.id.tv_download);
    }

    public void a(AppCenterItemBean appCenterItemBean, int i2) {
        super.a((q) appCenterItemBean, i2);
        if (appCenterItemBean != null) {
            try {
                if (!TextUtils.isEmpty(appCenterItemBean.getImg_url())) {
                    appCenterItemBean.getImg_url();
                    s.b(b(), n.a(appCenterItemBean.getImg_url()), this.f8208g, R.mipmap.img_square_default);
                }
                this.f8209h.setText(n.a(appCenterItemBean.getTitle()));
                this.f8210i.setText(String.format("%s次下載", String.valueOf(appCenterItemBean.getClicked())));
                this.j.setText(n.a(appCenterItemBean.getDescription()));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public void a(View view, AppCenterItemBean appCenterItemBean, int i2) {
        super.a(view, (View) appCenterItemBean, i2);
        if (appCenterItemBean != null) {
            try {
                if (!TextUtils.isEmpty(appCenterItemBean.getLink_url())) {
                    p0.a(b(), appCenterItemBean.getLink_url());
                }
                e.c.a.i.d.n(appCenterItemBean.getId(), new a(this));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
