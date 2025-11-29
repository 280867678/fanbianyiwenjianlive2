package p067e.p103c.p104a.p107e;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.blmvl.blvl.activity.HomePageActivity;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.UserBean;
import com.makeramen.roundedimageview.RoundedImageView;
import p067e.p103c.p104a.p110h.CommonCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.e.w1 */
/* loaded from: classes.dex */
public class SimpleUserInfoVHDelegate extends VHDelegateImpl<UserBean> implements View.OnClickListener {

    /* renamed from: g */
    public RoundedImageView f12665g;

    /* renamed from: h */
    public TextView f12666h;

    /* renamed from: i */
    public TextView f12667i;

    /* renamed from: j */
    public LinearLayout f12668j;

    /* renamed from: k */
    public ImageView f12669k;

    /* renamed from: l */
    public TextView f12670l;

    /* compiled from: SimpleUserInfoVHDelegate.java */
    /* renamed from: e.c.a.e.w1$a */
    /* loaded from: classes.dex */
    public class C4114a extends CommonCallback<Integer> {
        public C4114a() {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo9799a(Integer num) {
            SimpleUserInfoVHDelegate.this.m9981a(num.intValue());
        }
    }

    /* renamed from: b */
    public final void m9977b(View view) {
        this.f12665g = (RoundedImageView) view.findViewById(R.id.img_avatar);
        this.f12666h = (TextView) view.findViewById(R.id.tv_name);
        this.f12667i = (TextView) view.findViewById(R.id.tv_sign);
        this.f12668j = (LinearLayout) view.findViewById(R.id.btn_follow);
        this.f12669k = (ImageView) view.findViewById(R.id.img_add);
        this.f12670l = (TextView) view.findViewById(R.id.tv_follow);
        this.f12668j.setOnClickListener(this);
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_simple_user_info;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        HttpUtil.m9783a(m9230c().getUid(), new C4114a());
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        m9977b(view);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(UserBean userBean, int i) {
        super.mo9233a((SimpleUserInfoVHDelegate) userBean, i);
        if (userBean != null) {
            try {
                this.f12666h.setText(CustomWordUtil.m9462a(userBean.getNickname()));
                this.f12667i.setText(CustomWordUtil.m9461b(userBean.getPerson_signnatrue()));
                ImgLoader.m9428a(CustomWordUtil.m9462a(userBean.getAvatar_url()), this.f12665g);
                if (userBean.getUid() == AppUser.getInstance().getUser().getUid()) {
                    this.f12668j.setVisibility(8);
                } else {
                    m9981a(userBean.getIs_attention());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9235a(View view, UserBean userBean, int i) {
        super.mo9235a(view, (View) userBean, i);
        if (userBean != null) {
            try {
                HomePageActivity.m21102a(m9232b(), userBean.getUid());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public final void m9981a(int i) {
        if (i == 1) {
            this.f12668j.setVisibility(0);
            this.f12668j.setSelected(true);
            this.f12669k.setVisibility(8);
            this.f12670l.setText(m9232b().getString(R.string.following));
            this.f12670l.setTextColor(m9232b().getResources().getColor(R.color.color_ccc));
            return;
        }
        this.f12668j.setVisibility(0);
        this.f12668j.setSelected(false);
        this.f12669k.setVisibility(0);
        this.f12670l.setText(m9232b().getString(R.string.follow));
        this.f12670l.setTextColor(m9232b().getResources().getColor(R.color.color_1a));
    }
}
