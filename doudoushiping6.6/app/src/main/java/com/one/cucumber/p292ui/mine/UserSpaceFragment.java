package com.one.cucumber.p292ui.mine;

import android.animation.ValueAnimator;
import android.app.AlertDialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.design.widget.AppBarLayout;
import android.support.design.widget.TabLayout;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentStatePagerAdapter;
import android.support.p019v4.content.ContextCompat;
import android.support.p019v4.view.ViewPager;
import android.support.p022v7.widget.Toolbar;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.blankj.utilcode.util.C3607a;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.base.BaseFragment;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.OtherUserInfoBean;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.event.RefreshAttentionEvent;
import com.one.cucumber.entity.event.RefreshAttentionRedPointEvent;
import com.one.cucumber.entity.event.RefreshUploadVideosEvent;
import com.one.cucumber.entity.notification.FansBean;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p282e.C8949d;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.mine.UserSpaceFragment;
import com.one.cucumber.p292ui.usernotification.FansListActivity;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.recyclerview.BaseRecyclerViewFragment;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.widget.C11019c;
import com.one.cucumber.widget.C11122v;
import com.one.cucumber.widget.StretchTextView;
import com.one.cucumber.widget.UserBadgeView;
import com.one.cucumber.widget.component.AttentionStateButton;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import de.greenrobot.event.EventBus;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.ArrayList;

/* renamed from: com.one.cucumber.ui.mine.UserSpaceFragment */
/* loaded from: classes4.dex */
public class UserSpaceFragment extends BaseFragment implements View.OnClickListener {

    /* renamed from: a */
    public static final int f33455a = 2006;

    /* renamed from: d */
    private static final String f33456d = "key_invite_code";

    /* renamed from: e */
    private static final String f33457e = "key_user_id";

    /* renamed from: f */
    private static final String f33458f = "from";

    /* renamed from: A */
    private ImageView f33459A;

    /* renamed from: B */
    private TextView f33460B;

    /* renamed from: C */
    private OtherUserInfoBean f33461C;

    /* renamed from: D */
    private Toolbar f33462D;

    /* renamed from: E */
    private AbstractC9962a f33463E;

    /* renamed from: F */
    private String f33464F;

    /* renamed from: G */
    private UserInfoBean f33465G;

    /* renamed from: H */
    private ArrayList<BaseRecyclerViewFragment> f33466H;

    /* renamed from: I */
    private UserBadgeView f33467I;

    /* renamed from: J */
    private LinearLayout f33468J;

    /* renamed from: K */
    private LottieAnimationView f33469K;

    /* renamed from: L */
    private ValueAnimator f33470L;

    /* renamed from: b */
    TextView f33471b;

    /* renamed from: c */
    AttentionStateButton f33472c;

    /* renamed from: g */
    private String f33473g;

    /* renamed from: h */
    private String f33474h;

    /* renamed from: i */
    private TabLayout f33475i;

    /* renamed from: j */
    private ImageView f33476j;

    /* renamed from: k */
    private CircleImageView f33477k;

    /* renamed from: l */
    private CircleImageView f33478l;

    /* renamed from: m */
    private TextView f33479m;

    /* renamed from: n */
    private TextView f33480n;

    /* renamed from: o */
    private AttentionStateButton f33481o;

    /* renamed from: p */
    private StretchTextView f33482p;

    /* renamed from: q */
    private TextView f33483q;

    /* renamed from: r */
    private TextView f33484r;

    /* renamed from: s */
    private TextView f33485s;

    /* renamed from: t */
    private UserUploadFragment f33486t;

    /* renamed from: u */
    private UserUploadFragment f33487u;

    /* renamed from: v */
    private UserUploadFragment f33488v;

    /* renamed from: w */
    private UserCommunityFragment f33489w;

    /* renamed from: x */
    private UserCommunityFragment f33490x;

    /* renamed from: y */
    private ViewPager f33491y;

    /* renamed from: z */
    private ImageView f33492z;

    /* renamed from: com.one.cucumber.ui.mine.UserSpaceFragment$a */
    /* loaded from: classes4.dex */
    public interface AbstractC9962a {
        /* renamed from: a */
        void mo38610a();
    }

    /* renamed from: a */
    public static UserSpaceFragment m38647a(String str, String str2) {
        UserSpaceFragment userSpaceFragment = new UserSpaceFragment();
        Bundle bundle = new Bundle();
        bundle.putString(f33456d, str);
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        bundle.putString(f33458f, str2);
        userSpaceFragment.setArguments(bundle);
        return userSpaceFragment;
    }

    /* renamed from: a */
    public static UserSpaceFragment m38648a(String str) {
        UserSpaceFragment userSpaceFragment = new UserSpaceFragment();
        Bundle bundle = new Bundle();
        bundle.putString(f33456d, str);
        bundle.putString(f33458f, "");
        userSpaceFragment.setArguments(bundle);
        return userSpaceFragment;
    }

    /* renamed from: b */
    public static UserSpaceFragment m38642b(String str) {
        UserSpaceFragment userSpaceFragment = new UserSpaceFragment();
        Bundle bundle = new Bundle();
        bundle.putString(f33457e, str);
        bundle.putString(f33458f, "");
        userSpaceFragment.setArguments(bundle);
        return userSpaceFragment;
    }

    /* renamed from: a */
    public static UserSpaceFragment m38658a() {
        return new UserSpaceFragment();
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        m38654a(getActivity());
        this.f33465G = C10633an.m36595a().m36558l();
        if (getArguments() != null) {
            this.f33473g = getArguments().getString(f33456d, "");
            this.f33474h = getArguments().getString(f33457e, "");
            this.f33464F = getArguments().getString(f33458f, "");
        }
        initView();
        m38633f();
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initView() {
        super.initView();
        m38637d();
    }

    /* renamed from: d */
    private void m38637d() {
        UserInfoBean l = C10633an.m36595a().m36558l();
        if (l != null && TextUtils.equals(l.getMyInviteCode(), this.f33473g)) {
            this.f33481o.setAttentionState(AttentionStateButton.AttentionState.EDIT_MY_PROFILE);
            this.f33472c.setAttentionState(AttentionStateButton.AttentionState.EDIT_MY_PROFILE);
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_user_space;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        m38653a((AppBarLayout) findViewById(C8607R.C8610id.app_bar_layout));
        this.f33475i = (TabLayout) findViewById(C8607R.C8610id.tabLayout);
        this.f33492z = (ImageView) findViewById(C8607R.C8610id.iv_back);
        this.f33476j = (ImageView) findViewById(C8607R.C8610id.iv_user_banner);
        this.f33477k = (CircleImageView) findViewById(C8607R.C8610id.iv_head);
        this.f33479m = (TextView) findViewById(C8607R.C8610id.tv_name);
        this.f33481o = (AttentionStateButton) findViewById(C8607R.C8610id.tv_edit_info);
        this.f33482p = (StretchTextView) findViewById(C8607R.C8610id.tv_intro);
        this.f33483q = (TextView) findViewById(C8607R.C8610id.tv_like_count);
        this.f33484r = (TextView) findViewById(C8607R.C8610id.tv_follow_count);
        this.f33485s = (TextView) findViewById(C8607R.C8610id.tv_fans_count);
        this.f33471b = (TextView) findViewById(C8607R.C8610id.tv_title);
        this.f33472c = (AttentionStateButton) findViewById(C8607R.C8610id.tv_title_focus);
        this.f33491y = (ViewPager) findViewById(C8607R.C8610id.viewPager);
        this.f33467I = (UserBadgeView) findViewById(C8607R.C8610id.view_badge);
        this.f33462D = (Toolbar) findViewById(C8607R.C8610id.toolbar);
        this.f33478l = (CircleImageView) findViewById(C8607R.C8610id.title_head);
        this.f33480n = (TextView) findViewById(C8607R.C8610id.tv_title);
        this.f33459A = (ImageView) findViewById(C8607R.C8610id.iv_return);
        this.f33492z.setOnClickListener(this);
        this.f33459A.setOnClickListener(this);
        this.f33481o.setOnClickListener(this);
        this.f33476j.setOnClickListener(this);
        this.f33472c.setOnClickListener(this);
        this.f33468J = (LinearLayout) findViewById(C8607R.C8610id.ll_living);
        this.f33460B = (TextView) findViewById(C8607R.C8610id.tv_living_status);
        this.f33469K = (LottieAnimationView) findViewById(C8607R.C8610id.animation_view);
        this.f33482p.setStretchMaxLines(2);
        findViewById(C8607R.C8610id.ll_fans).setOnClickListener(this);
        findViewById(C8607R.C8610id.ll_follow).setOnClickListener(this);
        findViewById(C8607R.C8610id.ll_like).setOnClickListener(this);
    }

    /* renamed from: b */
    private void m38645b(int i) {
        int i2 = 0;
        if (i == 0 || i == 1) {
            C8932e.m41311a("关注", C9025c.C9052b.C9057e.f29882a, C9025c.C9052b.C9057e.f29883b, this.f33473g + this.f33479m.getText().toString(), this.f33464F);
            i2 = 1;
        } else if (i == 2) {
            C8932e.m41311a("关注", C9025c.C9052b.C9057e.f29882a, C9025c.C9052b.C9057e.f29884c, this.f33473g + this.f33479m.getText().toString(), this.f33464F);
        } else if (i != 3) {
            i2 = -1;
        } else {
            C8932e.m41311a("关注", C9025c.C9052b.C9057e.f29882a, C9025c.C9052b.C9057e.f29886e, this.f33473g + this.f33479m.getText().toString(), this.f33464F);
        }
        if (i2 != -1) {
            if (i2 == 1) {
                EventBus.getDefault().post(new RefreshAttentionRedPointEvent(true));
            }
            m38656a(i2, i, i2);
        }
    }

    /* renamed from: a */
    private void m38656a(int i, int i2, int i3) {
        FansBean fansBean = new FansBean();
        if (i2 == 0 || i2 == 1) {
            if (i3 == 1) {
                this.f33481o.setAttentionState(AttentionStateButton.AttentionState.FOLLOWED);
                this.f33472c.setAttentionState(AttentionStateButton.AttentionState.FOLLOWED);
                this.f33461C.setAttentionState(2);
                fansBean.setType(2);
            }
        } else if ((i2 == 2 || i2 == 3) && i3 == 0) {
            this.f33481o.setAttentionState(AttentionStateButton.AttentionState.FOLLOW);
            this.f33472c.setAttentionState(AttentionStateButton.AttentionState.FOLLOW);
            this.f33461C.setAttentionState(0);
            fansBean.setType(0);
        }
        this.f33472c.setText(this.f33481o.getText());
        fansBean.setMyInviteCode(this.f33473g);
        fansBean.setIcon(this.f33461C.getIcon());
        fansBean.setName(this.f33461C.getName());
        EventBus.getDefault().post(new RefreshUploadVideosEvent(fansBean, -1));
        EventBus.getDefault().post(new RefreshAttentionEvent(this.f33473g, i));
    }

    @Override // com.one.cucumber.base.BaseFragment, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == C8607R.C8610id.iv_return || view.getId() == C8607R.C8610id.iv_back) {
            AbstractC9962a aVar = this.f33463E;
            if (aVar != null) {
                aVar.mo38610a();
            } else {
                getActivity().finish();
            }
        }
        if (view.getId() == C8607R.C8610id.tv_edit_info || view.getId() == C8607R.C8610id.tv_title_focus) {
            if (this.f33465G == null || !C10537c.m36867b(getActivity())) {
                return;
            }
            if (TextUtils.equals(this.f33465G.getMyInviteCode(), this.f33473g)) {
                C3607a.m59693a(UserManagerActivity.class);
                return;
            } else if (this.f33461C.getAttentionState() == 0 || this.f33461C.getAttentionState() == 1) {
                m38645b(this.f33461C.getAttentionState());
            } else {
                C11122v.m34579a(getActivity()).m34568e(C8607R.string.cancel_attention).m34577a(new C11122v.AbstractC11124b() { // from class: com.one.cucumber.ui.mine.-$$Lambda$UserSpaceFragment$7Jka467NAcGnDfFDeUqr6p9jWbc
                    @Override // com.one.cucumber.widget.C11122v.AbstractC11124b
                    public final void onSure() {
                        UserSpaceFragment.this.m38631g();
                    }
                }).m34573c();
            }
        }
        if (view.getId() == C8607R.C8610id.ll_fans) {
            C8932e.m41311a("关注", C9025c.C9052b.C9057e.f29882a, C9025c.C9052b.C9057e.f29890i, this.f33473g + this.f33479m.getText().toString(), this.f33464F);
            FansListActivity.m37913a(this.mContext, this.f33473g, this.f33464F);
        }
        if (view.getId() == C8607R.C8610id.ll_follow) {
            C8932e.m41311a("关注", C9025c.C9052b.C9057e.f29882a, C9025c.C9052b.C9057e.f29889h, this.f33473g + this.f33479m.getText().toString(), this.f33464F);
            AttentionListActivity.m39100a(this.mContext, this.f33473g);
        }
        if (view.getId() == C8607R.C8610id.ll_like) {
            C8932e.m41311a("关注", C9025c.C9052b.C9057e.f29882a, C9025c.C9052b.C9057e.f29888g);
            m38635e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public /* synthetic */ void m38631g() {
        m38645b(this.f33461C.getAttentionState());
    }

    /* renamed from: e */
    private void m38635e() {
        if (C10537c.m36867b(this.mContext)) {
            View inflate = LayoutInflater.from(this.mContext).inflate(C8607R.C8611layout.dialog_mine_up, (ViewGroup) null);
            final AlertDialog create = new AlertDialog.Builder(this.mContext).setView(inflate).create();
            create.setCancelable(false);
            create.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            ImageView imageView = (ImageView) inflate.findViewById(C8607R.C8610id.iv_close);
            TextView textView = (TextView) inflate.findViewById(C8607R.C8610id.tv_num);
            ((TextView) inflate.findViewById(C8607R.C8610id.tv_title)).setText(this.f33479m.getText().toString());
            if (this.f33461C != null) {
                textView.setText(getResources().getString(C8607R.string.txt_mine_up, Integer.valueOf(this.f33461C.getUpedCnt())));
            }
            create.show();
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.mine.-$$Lambda$UserSpaceFragment$OnNF1ikCjxURjCSzQaSHRV3YDkw
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    create.dismiss();
                }
            });
        }
    }

    /* renamed from: b */
    public void m38646b() {
        final C11019c cVar = new C11019c(getActivity());
        cVar.m35009a(C8607R.C8611layout.pop_modify_homepage_banner);
        cVar.m35005a(new View.OnClickListener() { // from class: com.one.cucumber.ui.mine.UserSpaceFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (view.getId() != C8607R.C8610id.tv_default_head) {
                    int i = C8607R.C8610id.tv_choice_album;
                }
                cVar.dismiss();
            }
        }, C8607R.C8610id.tv_default_head, C8607R.C8610id.tv_choice_album, C8607R.C8610id.tv_cancel);
        cVar.m35004a(findViewById(C8607R.C8610id.root));
    }

    public void setOnBackListener(AbstractC9962a aVar) {
        this.f33463E = aVar;
    }

    /* renamed from: a */
    private void m38653a(AppBarLayout appBarLayout) {
        appBarLayout.addOnOffsetChangedListener(new AppBarLayout.AbstractC0347a() { // from class: com.one.cucumber.ui.mine.UserSpaceFragment.2
            @Override // android.support.design.widget.AppBarLayout.AbstractC0347a
            public void onOffsetChanged(AppBarLayout appBarLayout2, int i) {
                float abs = Math.abs(i * 1.0f) / appBarLayout2.getTotalScrollRange();
                double d = abs;
                if (d > 0.1d) {
                    UserSpaceFragment.this.f33471b.setVisibility(0);
                    UserSpaceFragment.this.f33472c.setVisibility(0);
                    UserSpaceFragment.this.f33462D.setVisibility(0);
                    if (d > 0.5d) {
                        UserSpaceFragment.this.f33471b.setAlpha(1.0f);
                        UserSpaceFragment.this.f33472c.setAlpha(1.0f);
                        UserSpaceFragment.this.f33462D.setAlpha(1.0f);
                        return;
                    }
                    UserSpaceFragment.this.f33471b.setAlpha(abs);
                    UserSpaceFragment.this.f33472c.setAlpha(abs);
                    UserSpaceFragment.this.f33462D.setAlpha(abs);
                    return;
                }
                UserSpaceFragment.this.f33471b.setVisibility(8);
                UserSpaceFragment.this.f33472c.setVisibility(8);
                UserSpaceFragment.this.f33462D.setVisibility(8);
            }
        });
    }

    /* renamed from: b */
    public void m38641b(String str, String str2) {
        this.f33473g = str;
        this.f33464F = str2;
        this.f33491y.setCurrentItem(0);
        m38637d();
        if (this.f33466H != null) {
            for (int i = 0; i < this.f33466H.size(); i++) {
                BaseRecyclerViewFragment baseRecyclerViewFragment = this.f33466H.get(i);
                if (baseRecyclerViewFragment instanceof UserUploadFragment) {
                    ((UserUploadFragment) baseRecyclerViewFragment).m38599a(str);
                }
                if (baseRecyclerViewFragment instanceof UserCommunityFragment) {
                    ((UserCommunityFragment) baseRecyclerViewFragment).m38722a(str);
                }
            }
            this.f33486t.m38599a(str);
        }
        m38633f();
    }

    /* renamed from: c */
    public void m38638c(String str) {
        m38641b(str, "");
    }

    /* renamed from: c */
    public void m38640c() {
        Toolbar toolbar = this.f33462D;
        if (toolbar != null) {
            toolbar.setVisibility(0);
        }
    }

    /* renamed from: f */
    private void m38633f() {
        C8949d dVar;
        if (!TextUtils.isEmpty(this.f33474h)) {
            dVar = C8940b.m41304b(C8915i.f29211ba, OtherUserInfoBean.class).m41250a("queryUserId", this.f33474h);
        } else {
            dVar = !TextUtils.isEmpty(this.f33473g) ? C8940b.m41304b(C8915i.f29157aZ, OtherUserInfoBean.class).m41250a("inviteCode", this.f33473g) : null;
        }
        if (dVar != null) {
            dVar.m41253a(new C99593());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.ui.mine.UserSpaceFragment$3 */
    /* loaded from: classes4.dex */
    public class C99593 extends RequestCallback<OtherUserInfoBean> {
        C99593() {
        }

        @Override // com.one.cucumber.net.net2.RequestCallback
        public void onSuccess(BaseModel2<OtherUserInfoBean> baseModel2, boolean z) {
            if (baseModel2.dataList.size() > 0) {
                UserInfoBean l = C10633an.m36595a().m36558l();
                UserSpaceFragment.this.f33461C = baseModel2.dataList.get(0);
                UserSpaceFragment userSpaceFragment = UserSpaceFragment.this;
                userSpaceFragment.f33473g = userSpaceFragment.f33461C.getMyInviteCode();
                UserSpaceFragment userSpaceFragment2 = UserSpaceFragment.this;
                userSpaceFragment2.f33474h = String.valueOf(userSpaceFragment2.f33461C.getUserId());
                UserSpaceFragment.this.f33467I.m35143a(UserSpaceFragment.this.f33461C);
                if (UserSpaceFragment.this.f33461C.getIsZhubo() == 1) {
                    UserSpaceFragment.this.f33468J.setVisibility(0);
                    if (UserSpaceFragment.this.f33461C.getLiveStatus() == 0) {
                        UserSpaceFragment.this.f33468J.setBackground(UserSpaceFragment.this.getResources().getDrawable(C8607R.C8609drawable.bg_user_space_not_living));
                        UserSpaceFragment.this.f33469K.setImageResource(C8607R.C8609drawable.personal_nolive);
                        UserSpaceFragment.this.f33469K.setVisibility(0);
                        UserSpaceFragment.this.f33460B.setText(C8607R.string.txt_not_living);
                    } else {
                        UserSpaceFragment.this.f33468J.setBackground(UserSpaceFragment.this.getResources().getDrawable(C8607R.C8609drawable.bg_user_space_living));
                        UserSpaceFragment.this.f33460B.setText(C8607R.string.txt_living);
                        UserSpaceFragment.this.f33469K.setVisibility(0);
                        UserSpaceFragment.this.f33469K.setImageAssetsFolder("live/");
                        UserSpaceFragment.this.f33469K.setAnimation("living.json");
                        UserSpaceFragment.this.f33469K.setRepeatCount(Integer.MAX_VALUE);
                        UserSpaceFragment.this.f33470L = ValueAnimator.ofFloat(0.0f, 1.0f);
                        UserSpaceFragment.this.f33470L.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.one.cucumber.ui.mine.-$$Lambda$UserSpaceFragment$3$iQTJmYvhImzFYH_qivuxD7aqHYU
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                UserSpaceFragment.C99593.this.m38611a(valueAnimator);
                            }
                        });
                        UserSpaceFragment.this.f33470L.start();
                    }
                } else {
                    UserSpaceFragment.this.f33468J.setVisibility(8);
                }
                if (UserSpaceFragment.this.f33461C.getIsWanghong() == 2) {
                    UserSpaceFragment.this.m38657a(2);
                } else if (UserSpaceFragment.this.f33461C.getIsWanghong() == 1 || UserSpaceFragment.this.f33461C.getIsMcn() == 1) {
                    UserSpaceFragment.this.m38657a(3);
                } else {
                    UserSpaceFragment.this.m38657a(1);
                }
                C8930b.m41342a(UserSpaceFragment.this.f33477k, UserSpaceFragment.this.f33461C.getIcon());
                C8930b.m41342a(UserSpaceFragment.this.f33478l, UserSpaceFragment.this.f33461C.getIcon());
                UserSpaceFragment.this.f33479m.setText(UserSpaceFragment.this.f33461C.getName());
                UserSpaceFragment.this.f33480n.setText(UserSpaceFragment.this.f33461C.getName());
                UserSpaceFragment.this.f33483q.setText(C10724x.m35986e(UserSpaceFragment.this.f33461C.getUpedCnt()));
                UserSpaceFragment.this.f33484r.setText(C10724x.m35986e(UserSpaceFragment.this.f33461C.getAttentionCnt()));
                UserSpaceFragment.this.f33485s.setText(C10724x.m35986e(UserSpaceFragment.this.f33461C.getFansCnt()));
                if (!TextUtils.isEmpty(UserSpaceFragment.this.f33461C.getUserDescs())) {
                    UserSpaceFragment.this.f33482p.setStretchText(UserSpaceFragment.this.f33461C.getUserDescs());
                }
                if (UserSpaceFragment.this.f33486t != null) {
                    UserSpaceFragment.this.f33486t.m38603a(UserSpaceFragment.this.f33461C);
                }
                if (UserSpaceFragment.this.f33487u != null) {
                    UserSpaceFragment.this.f33487u.m38603a(UserSpaceFragment.this.f33461C);
                }
                if (UserSpaceFragment.this.f33488v != null) {
                    UserSpaceFragment.this.f33488v.m38603a(UserSpaceFragment.this.f33461C);
                }
                if (UserSpaceFragment.this.f33489w != null) {
                    UserSpaceFragment.this.f33489w.m38729a(UserSpaceFragment.this.f33461C);
                }
                if (UserSpaceFragment.this.f33490x != null) {
                    UserSpaceFragment.this.f33490x.m38729a(UserSpaceFragment.this.f33461C);
                }
                UserSpaceFragment.this.f33481o.setVisibility(0);
                if (!UserSpaceFragment.this.isLogin()) {
                    UserSpaceFragment.this.f33481o.setAttentionState(AttentionStateButton.AttentionState.FOLLOW);
                } else if (!TextUtils.equals(l.getMyInviteCode(), UserSpaceFragment.this.f33473g)) {
                    int attentionState = UserSpaceFragment.this.f33461C.getAttentionState();
                    if (attentionState == 0 || attentionState == 1) {
                        UserSpaceFragment.this.f33481o.setAttentionState(AttentionStateButton.AttentionState.FOLLOW);
                        UserSpaceFragment.this.f33472c.setAttentionState(AttentionStateButton.AttentionState.FOLLOW);
                    } else if (attentionState == 2 || attentionState == 3) {
                        UserSpaceFragment.this.f33481o.setAttentionState(AttentionStateButton.AttentionState.FOLLOWED);
                        UserSpaceFragment.this.f33472c.setAttentionState(AttentionStateButton.AttentionState.FOLLOWED);
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m38611a(ValueAnimator valueAnimator) {
            UserSpaceFragment.this.f33469K.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* renamed from: a */
    public void m38657a(int i) {
        UserUploadFragment userUploadFragment;
        UserUploadFragment userUploadFragment2;
        UserUploadFragment userUploadFragment3;
        UserCommunityFragment userCommunityFragment;
        UserCommunityFragment userCommunityFragment2;
        this.f33466H = new ArrayList<>();
        this.f33475i.setTabTextColors(getContext().getResources().getColor(C8607R.color.dd_desc), getResources().getColor(C8607R.color.dd_theme));
        this.f33475i.setSelectedTabIndicatorColor(ContextCompat.getColor(getContext(), C8607R.color.dd_theme));
        this.f33475i.setSelectedTabIndicatorHeight(5);
        final ArrayList arrayList = new ArrayList();
        this.f33475i.setupWithViewPager(this.f33491y);
        if (i == 1) {
            this.f33475i.getLayoutParams().width = -1;
            arrayList.add(getResources().getString(C8607R.string.long_video));
            arrayList.add(getResources().getString(C8607R.string.short_video));
            arrayList.add(getResources().getString(C8607R.string.gif));
            arrayList.add(getResources().getString(C8607R.string.txt_short_article));
            arrayList.add(getResources().getString(C8607R.string.txt_text_and_image));
            if (TextUtils.isEmpty(this.f33474h)) {
                userUploadFragment = UserUploadFragment.m38597b(1, this.f33473g, false, i);
            } else {
                userUploadFragment = UserUploadFragment.m38606a(1, this.f33474h, false, i);
            }
            this.f33486t = userUploadFragment;
            if (TextUtils.isEmpty(this.f33474h)) {
                userUploadFragment2 = UserUploadFragment.m38597b(3, this.f33473g, false, i);
            } else {
                userUploadFragment2 = UserUploadFragment.m38606a(3, this.f33474h, false, i);
            }
            this.f33487u = userUploadFragment2;
            if (TextUtils.isEmpty(this.f33474h)) {
                userUploadFragment3 = UserUploadFragment.m38597b(2, this.f33473g, false, i);
            } else {
                userUploadFragment3 = UserUploadFragment.m38606a(2, this.f33474h, false, i);
            }
            this.f33488v = userUploadFragment3;
            if (TextUtils.isEmpty(this.f33474h)) {
                userCommunityFragment = UserCommunityFragment.m38732a(10, this.f33473g, false, i);
            } else {
                userCommunityFragment = UserCommunityFragment.m38717b(10, this.f33474h, false, i);
            }
            this.f33490x = userCommunityFragment;
            if (TextUtils.isEmpty(this.f33474h)) {
                userCommunityFragment2 = UserCommunityFragment.m38732a(6, this.f33473g, false, i);
            } else {
                userCommunityFragment2 = UserCommunityFragment.m38717b(6, this.f33474h, false, i);
            }
            this.f33489w = userCommunityFragment2;
            this.f33466H.add(this.f33486t);
            this.f33466H.add(this.f33487u);
            this.f33466H.add(this.f33488v);
            this.f33466H.add(this.f33490x);
            this.f33466H.add(this.f33489w);
        } else if (i == 2 || i == 3) {
            this.f33475i.getLayoutParams().width = -1;
            arrayList.add(getString(C8607R.string.txt_production));
            arrayList.add(getString(C8607R.string.txt_dynamic));
            this.f33486t = UserUploadFragment.m38597b(7, this.f33473g, false, i);
            this.f33489w = UserCommunityFragment.m38732a(8, this.f33473g, false, i);
            this.f33466H.add(this.f33486t);
            this.f33466H.add(this.f33489w);
        }
        this.f33491y.setAdapter(new FragmentStatePagerAdapter(getChildFragmentManager()) { // from class: com.one.cucumber.ui.mine.UserSpaceFragment.4
            @Override // android.support.p019v4.view.PagerAdapter
            public int getItemPosition(@AbstractC0208af Object obj) {
                return -2;
            }

            @Override // android.support.p019v4.app.FragmentStatePagerAdapter
            public Fragment getItem(int i2) {
                return (Fragment) UserSpaceFragment.this.f33466H.get(i2);
            }

            @Override // android.support.p019v4.view.PagerAdapter
            public int getCount() {
                return UserSpaceFragment.this.f33466H.size();
            }

            @Override // android.support.p019v4.view.PagerAdapter
            @AbstractC0209ag
            public CharSequence getPageTitle(int i2) {
                return (CharSequence) arrayList.get(i2);
            }
        });
        this.f33491y.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.one.cucumber.ui.mine.UserSpaceFragment.5
            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i2) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i2, float f, int i3) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageSelected(int i2) {
                UserSpaceFragment userSpaceFragment;
                int i3;
                if (i2 == 0) {
                    userSpaceFragment = UserSpaceFragment.this;
                    i3 = C8607R.string.short_video;
                } else if (i2 == 1) {
                    userSpaceFragment = UserSpaceFragment.this;
                    i3 = C8607R.string.long_video;
                } else {
                    userSpaceFragment = UserSpaceFragment.this;
                    i3 = C8607R.string.gif;
                }
                C8932e.m41311a("关注", C9025c.C9052b.C9057e.f29882a, C9025c.C9052b.C9057e.f29892k, userSpaceFragment.getString(i3));
                UserSpaceFragment.this.f33475i.getTabAt(i2).select();
            }
        });
    }

    /* renamed from: a */
    private void m38654a(Context context) {
        if (context != null) {
            int statusBarHeight = CommonUtil.getStatusBarHeight(context);
            this.f33462D.setPadding(0, statusBarHeight, 0, 0);
            if (this.f33492z.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f33492z.getLayoutParams();
                layoutParams.topMargin = statusBarHeight;
                this.f33492z.setLayoutParams(layoutParams);
            }
        }
    }
}
