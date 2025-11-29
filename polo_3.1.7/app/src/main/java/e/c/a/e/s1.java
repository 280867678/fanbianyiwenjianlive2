package e.c.a.e;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.activity.HomePageActivity;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.UserBean;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.h.a;
import e.c.a.k.c0;
import e.c.a.k.n;
import e.c.a.k.s;
import e.f.a.b.d;
import e.f.a.d.z;
import me.pzyhe.gdlrup.R;

/* compiled from: SearchResultUserVHDelegate.java */
/* loaded from: classes.dex */
public class s1 extends d<UserBean> implements View.OnClickListener {

    /* renamed from: g  reason: collision with root package name */
    public RoundedImageView f8232g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f8233h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f8234i;
    public ImageView j;
    public TextView k;
    public TextView l;
    public String m;
    public View n;

    public s1(String str) {
        this.m = str;
    }

    public final void b(View view) {
        this.f8232g = (RoundedImageView) view.findViewById(R.id.img_avatar);
        this.f8233h = (TextView) view.findViewById(R.id.tv_name);
        this.f8234i = (TextView) view.findViewById(R.id.tv_sign);
        this.j = (ImageView) view.findViewById(R.id.img_arrow);
        this.j.setVisibility(8);
        this.k = (TextView) view.findViewById(R.id.tv_fans_num);
        this.l = (TextView) view.findViewById(R.id.tv_work_num);
        this.n = view.findViewById(R.id.btn_follow);
        this.n.setOnClickListener(this);
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_search_user;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        e.c.a.i.d.a(c().getUid(), (a<Integer>) null);
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(UserBean userBean, int i2) {
        super.a((s1) userBean, i2);
        if (userBean != null) {
            try {
                s.b(b(), n.a(userBean.getAvatar_url()), this.f8232g);
                if (!TextUtils.isEmpty(userBean.getNickname())) {
                    String nickname = userBean.getNickname();
                    this.f8233h.setText(nickname);
                    if (!TextUtils.isEmpty(this.m)) {
                        this.f8233h.setText(c0.a(-206539, nickname, this.m));
                    }
                }
                this.f8234i.setText(n.b(userBean.getPerson_signnatrue()));
                this.k.setText(String.format("粉絲：%s", z.a(userBean.getFans_count(), 2)));
                this.l.setText(String.format("作品：%s", z.a(userBean.getVideos_count(), 2)));
                if (userBean.getUid() == AppUser.getInstance().getUser().getUid()) {
                    this.j.setVisibility(0);
                    this.n.setVisibility(8);
                } else if (userBean.getIs_attention() == 1) {
                    this.j.setVisibility(0);
                    this.n.setVisibility(8);
                } else {
                    this.j.setVisibility(8);
                    this.n.setVisibility(0);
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
}
