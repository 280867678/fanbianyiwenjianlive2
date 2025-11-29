package e.c.a.e;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.blmvl.blvl.activity.HomePageActivity;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.UserBean;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.k.n;
import e.c.a.k.s;
import e.f.a.b.d;
import me.pzyhe.gdlrup.R;

/* compiled from: SimpleUserInfoVHDelegate.java */
/* loaded from: classes.dex */
public class w1 extends d<UserBean> implements View.OnClickListener {

    /* renamed from: g  reason: collision with root package name */
    public RoundedImageView f8278g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f8279h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f8280i;
    public LinearLayout j;
    public ImageView k;
    public TextView l;

    /* compiled from: SimpleUserInfoVHDelegate.java */
    /* loaded from: classes.dex */
    public class a extends e.c.a.h.a<Integer> {
        public a() {
        }

        public void a(Integer num) {
            w1.this.a(num.intValue());
        }
    }

    public final void b(View view) {
        this.f8278g = (RoundedImageView) view.findViewById(R.id.img_avatar);
        this.f8279h = (TextView) view.findViewById(R.id.tv_name);
        this.f8280i = (TextView) view.findViewById(R.id.tv_sign);
        this.j = (LinearLayout) view.findViewById(R.id.btn_follow);
        this.k = (ImageView) view.findViewById(R.id.img_add);
        this.l = (TextView) view.findViewById(R.id.tv_follow);
        this.j.setOnClickListener(this);
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_simple_user_info;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        e.c.a.i.d.a(c().getUid(), new a());
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(UserBean userBean, int i2) {
        super.a((w1) userBean, i2);
        if (userBean != null) {
            try {
                this.f8279h.setText(n.a(userBean.getNickname()));
                this.f8280i.setText(n.b(userBean.getPerson_signnatrue()));
                s.a(n.a(userBean.getAvatar_url()), this.f8278g);
                if (userBean.getUid() == AppUser.getInstance().getUser().getUid()) {
                    this.j.setVisibility(8);
                } else {
                    a(userBean.getIs_attention());
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public void a(View view, UserBean userBean, int i2) {
        super.a(view, (View) userBean, i2);
        if (userBean != null) {
            try {
                HomePageActivity.a(b(), userBean.getUid());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public final void a(int i2) {
        if (i2 == 1) {
            this.j.setVisibility(0);
            this.j.setSelected(true);
            this.k.setVisibility(8);
            this.l.setText(b().getString(R.string.following));
            this.l.setTextColor(b().getResources().getColor(R.color.color_ccc));
            return;
        }
        this.j.setVisibility(0);
        this.j.setSelected(false);
        this.k.setVisibility(0);
        this.l.setText(b().getString(R.string.follow));
        this.l.setTextColor(b().getResources().getColor(R.color.color_1a));
    }
}
