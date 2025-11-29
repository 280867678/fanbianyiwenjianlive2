package com.slzhibo.library.p018ui.view.custom;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.support.annotation.ColorRes;
import android.support.annotation.DrawableRes;
import android.support.p001v4.content.ContextCompat;
import android.text.Html;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$dimen;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.ImpressionEntity;
import com.slzhibo.library.model.UserCardEntity;
import com.slzhibo.library.p018ui.view.custom.UserCardFunctionView;
import com.slzhibo.library.p018ui.view.widget.tagview.TagContainerLayout;
import com.slzhibo.library.p018ui.view.widget.tagview.TagView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.custom.UserCardFunctionView */
/* loaded from: classes2.dex */
public class UserCardFunctionView extends LinearLayout {

    /* renamed from: b */
    public Context f6407b;

    /* renamed from: c */
    public RelativeLayout f6408c;

    /* renamed from: d */
    public FrameLayout f6409d;

    /* renamed from: e */
    public ImageView f6410e;

    /* renamed from: f */
    public TextView f6411f;

    /* renamed from: g */
    public TextView f6412g;

    /* renamed from: h */
    public RelativeLayout f6413h;

    /* renamed from: i */
    public ImageView f6414i;

    /* renamed from: j */
    public TextView f6415j;

    /* renamed from: k */
    public TextView f6416k;

    /* renamed from: l */
    public RelativeLayout f6417l;

    /* renamed from: m */
    public TextView f6418m;

    /* renamed from: n */
    public ImageView f6419n;

    /* renamed from: o */
    public RelativeLayout f6420o;

    /* renamed from: p */
    public TextView f6421p;

    /* renamed from: q */
    public RelativeLayout f6422q;

    /* renamed from: r */
    public RelativeLayout f6423r;

    /* renamed from: s */
    public TextView f6424s;

    /* renamed from: t */
    public ImageView f6425t;

    /* renamed from: u */
    public ImageView f6426u;

    /* renamed from: v */
    public ImageView f6427v;

    /* renamed from: w */
    public TextView f6428w;

    /* renamed from: x */
    public TagContainerLayout f6429x;

    /* renamed from: y */
    public AbstractC2387b f6430y;

    /* renamed from: z */
    public List<String> f6431z;

    /* renamed from: com.slzhibo.library.ui.view.custom.UserCardFunctionView$a */
    /* loaded from: classes2.dex */
    public class C2386a implements TagView.AbstractC3066c {
        public C2386a() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.tagview.TagView.AbstractC3066c
        /* renamed from: a */
        public void mo13229a(int i) {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.tagview.TagView.AbstractC3066c
        /* renamed from: a */
        public void mo13228a(int i, String str) {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.tagview.TagView.AbstractC3066c
        /* renamed from: b */
        public void mo13227b(int i, String str) {
            if (UserCardFunctionView.this.f6430y != null && i == UserCardFunctionView.this.f6429x.getTags().size() - 1) {
                UserCardFunctionView.this.f6430y.mo14829c();
            }
        }

        @Override // com.slzhibo.library.p018ui.view.widget.tagview.TagView.AbstractC3066c
        /* renamed from: c */
        public void mo13226c(int i, String str) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.UserCardFunctionView$b */
    /* loaded from: classes2.dex */
    public interface AbstractC2387b {
        /* renamed from: a */
        void mo14831a();

        /* renamed from: b */
        void mo14830b();

        /* renamed from: c */
        void mo14829c();

        /* renamed from: d */
        void mo14828d();
    }

    public UserCardFunctionView(Context context) {
        this(context, null);
    }

    /* renamed from: c */
    public /* synthetic */ void m16066c(View view) {
        AbstractC2387b bVar = this.f6430y;
        if (bVar != null) {
            bVar.mo14831a();
        }
    }

    @DrawableRes
    /* renamed from: d */
    public final int m16065d(int i) {
        switch (i) {
            case 1:
                return R$drawable.fq_ic_nobility_badge_msg_1;
            case 2:
                return R$drawable.fq_ic_nobility_badge_msg_2;
            case 3:
                return R$drawable.fq_ic_nobility_badge_msg_3;
            case 4:
                return R$drawable.fq_ic_nobility_badge_msg_4;
            case 5:
                return R$drawable.fq_ic_nobility_badge_msg_5;
            case 6:
                return R$drawable.fq_ic_nobility_badge_msg_6;
            case 7:
                return R$drawable.fq_ic_nobility_badge_msg_7;
            default:
                return -1;
        }
    }

    /* renamed from: e */
    public final String m16064e(int i) {
        switch (i) {
            case 1:
                return "5";
            case 2:
            case 3:
                return "6";
            case 4:
            case 5:
                return "8";
            case 6:
                return "10";
            case 7:
                return "14";
            default:
                return "0";
        }
    }

    public void setOnFunctionViewListener(AbstractC2387b bVar) {
        this.f6430y = bVar;
    }

    public UserCardFunctionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m16080a(context);
    }

    /* renamed from: a */
    public final void m16080a(Context context) {
        LinearLayout.inflate(context, R$layout.fq_layout_achieve_corner_user_grade_view, this);
        this.f6407b = context;
        this.f6408c = (RelativeLayout) findViewById(R$id.rl_grade_bg);
        this.f6409d = (FrameLayout) findViewById(R$id.fl_grade_bg);
        this.f6410e = (ImageView) findViewById(R$id.iv_grade);
        this.f6411f = (TextView) findViewById(R$id.tv_grade_type);
        this.f6412g = (TextView) findViewById(R$id.tv_grade);
        this.f6413h = (RelativeLayout) findViewById(R$id.rl_nobility_bg);
        this.f6414i = (ImageView) findViewById(R$id.iv_nobility_badge);
        this.f6415j = (TextView) findViewById(R$id.tv_nobility_name);
        this.f6416k = (TextView) findViewById(R$id.tv_nobility_desc);
        this.f6417l = (RelativeLayout) findViewById(R$id.rl_guard_bg);
        this.f6418m = (TextView) findViewById(R$id.tv_guard_num);
        this.f6419n = (ImageView) findViewById(R$id.iv_guard_avatar);
        this.f6420o = (RelativeLayout) findViewById(R$id.rl_gift_wall_bg);
        this.f6421p = (TextView) findViewById(R$id.tv_gift_count);
        this.f6422q = (RelativeLayout) findViewById(R$id.rl_achieve_bg);
        this.f6423r = (RelativeLayout) findViewById(R$id.rl_achieve_count_bg);
        this.f6424s = (TextView) findViewById(R$id.tv_achieve_empty);
        this.f6425t = (ImageView) findViewById(R$id.iv_achieve_1);
        this.f6426u = (ImageView) findViewById(R$id.iv_achieve_2);
        this.f6427v = (ImageView) findViewById(R$id.iv_achieve_3);
        this.f6428w = (TextView) findViewById(R$id.tv_achieve_count);
        this.f6429x = (TagContainerLayout) findViewById(R$id.tag_impression);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(ContextCompat.getColor(getContext(), R$color.colorWhite));
        gradientDrawable.setShape(1);
        this.f6409d.setBackground(gradientDrawable);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(Color.parseColor("#A3D5FF"));
        gradientDrawable2.setCornerRadius(getResources().getDimensionPixelOffset(R$dimen.fq_achieve_radius_10));
        this.f6428w.setBackground(gradientDrawable2);
        this.f6429x.m13251a(this.f6407b.getString(R$string.fq_achieve_add));
        this.f6421p.setText(Html.fromHtml(this.f6407b.getString(R$string.fq_achieve_gift_wall_light, "0")));
        this.f6418m.setText("0");
        this.f6422q.setEnabled(false);
        this.f6417l.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.a.e1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserCardFunctionView.this.m16079a(view);
            }
        });
        this.f6422q.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.a.f1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserCardFunctionView.this.m16069b(view);
            }
        });
        this.f6420o.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.a.d1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserCardFunctionView.this.m16066c(view);
            }
        });
        this.f6429x.setOnTagClickListener(new C2386a());
    }

    /* renamed from: b */
    public /* synthetic */ void m16069b(View view) {
        AbstractC2387b bVar = this.f6430y;
        if (bVar != null) {
            bVar.mo14828d();
        }
    }

    @ColorRes
    /* renamed from: c */
    public final int m16067c(int i) {
        switch (AppUtils.getUserGradeInterval(i)) {
            case 1:
                return R$color.fq_user_grade_second_color_1;
            case 2:
                return R$color.fq_user_grade_second_color_2;
            case 3:
                return R$color.fq_user_grade_second_color_3;
            case 4:
                return R$color.fq_user_grade_second_color_4;
            case 5:
                return R$color.fq_user_grade_second_color_5;
            case 6:
                return R$color.fq_user_grade_second_color_6;
            case 7:
                return R$color.fq_user_grade_second_color_7;
            case 8:
                return R$color.fq_user_grade_second_color_8;
            case 9:
                return R$color.fq_user_grade_second_color_9;
            default:
                return R$color.fq_user_grade_second_color_1;
        }
    }

    @DrawableRes
    /* renamed from: b */
    public final int m16070b(int i) {
        switch (AppUtils.getAnchorGradeInterval(i)) {
            case 1:
                return R$drawable.fq_ic_grade_anchor_1;
            case 2:
                return R$drawable.fq_ic_grade_anchor_2;
            case 3:
                return R$drawable.fq_ic_grade_anchor_3;
            case 4:
                return R$drawable.fq_ic_grade_anchor_4;
            case 5:
                return R$drawable.fq_ic_grade_anchor_5;
            case 6:
                return R$drawable.fq_ic_grade_anchor_6;
            default:
                return R$drawable.fq_ic_grade_anchor_1;
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m16079a(View view) {
        AbstractC2387b bVar = this.f6430y;
        if (bVar != null) {
            bVar.mo14830b();
        }
    }

    /* renamed from: a */
    public void m16071a(boolean z, boolean z2, String str, UserCardEntity userCardEntity) {
        m16072a(z, z2, str, -1, userCardEntity);
    }

    /* renamed from: a */
    public void m16072a(boolean z, boolean z2, String str, int i, UserCardEntity userCardEntity) {
        int string2int = NumberUtils.string2int(str, 1);
        int i2 = 0;
        if (!TextUtils.isEmpty(str)) {
            this.f6408c.setVisibility(0);
            this.f6408c.setBackground(m16073a(z, string2int));
        } else {
            this.f6408c.setVisibility(4);
        }
        this.f6412g.setText(str);
        this.f6411f.setText(z ? R$string.fq_my_live_anchor_grade : R$string.fq_my_live_user_grade);
        this.f6422q.setVisibility(AppUtils.isEnableAchievement() ? 0 : 8);
        if (z) {
            this.f6417l.setVisibility(0);
            this.f6413h.setVisibility(4);
            this.f6420o.setVisibility(AppUtils.isEnableGiftWall() ? 0 : 8);
            TagContainerLayout tagContainerLayout = this.f6429x;
            if (!z2) {
                i2 = 8;
            }
            tagContainerLayout.setVisibility(i2);
            this.f6410e.setImageResource(m16070b(string2int));
        } else {
            this.f6417l.setVisibility(4);
            this.f6420o.setVisibility(4);
            this.f6429x.setVisibility(8);
            this.f6410e.setImageResource(AppUtils.getUserGradeIconResource(false, string2int));
            if (AppUtils.isNobilityUser(i)) {
                this.f6413h.setVisibility(0);
                this.f6415j.setText(AppUtils.getNobilityBadgeName(this.f6407b, i) + this.f6407b.getString(R$string.fq_nobility));
                this.f6416k.setText(this.f6407b.getString(R$string.fq_nobility_privilege_desc_count, m16064e(i)));
                int d = m16065d(i);
                if (d != -1) {
                    this.f6414i.setImageResource(d);
                }
            } else {
                this.f6413h.setVisibility(4);
            }
        }
        if (!AppUtils.isEnableAchievement() && !AppUtils.isEnableGiftWall()) {
            this.f6422q.setVisibility(8);
            this.f6420o.setVisibility(8);
        }
        m16077a(userCardEntity);
    }

    /* renamed from: a */
    public void m16077a(UserCardEntity userCardEntity) {
        if (userCardEntity != null) {
            this.f6418m.setText(userCardEntity.getGuardCount());
            if (TextUtils.isEmpty(userCardEntity.getGuardUrl())) {
                this.f6419n.setImageResource(R$drawable.fq_ic_achieve_guard_shafa);
            } else {
                m16078a(this.f6419n, userCardEntity.getGuardUrl());
            }
            m16074a(userCardEntity.getAchievementUrls(), userCardEntity.getAchievementTotalNum());
            this.f6421p.setText(Html.fromHtml(this.f6407b.getString(R$string.fq_achieve_gift_wall_light, userCardEntity.userGiftWallNum)));
            this.f6431z = m16075a(userCardEntity.userImpression);
            this.f6429x.setTags(this.f6431z);
        }
    }

    /* renamed from: a */
    public final void m16074a(List<String> list, String str) {
        boolean z = list != null && !list.isEmpty();
        this.f6424s.setVisibility(z ? 4 : 0);
        this.f6423r.setVisibility(z ? 0 : 4);
        this.f6422q.setEnabled(z);
        if (NumberUtils.string2int(str) > 3) {
            this.f6428w.setVisibility(0);
            this.f6428w.setText(str);
        } else {
            this.f6428w.setVisibility(4);
        }
        if (z) {
            int size = list.size();
            if (size >= 3) {
                this.f6425t.setVisibility(0);
                this.f6426u.setVisibility(0);
                this.f6427v.setVisibility(0);
                m16078a(this.f6425t, list.get(0));
                m16078a(this.f6426u, list.get(1));
                m16078a(this.f6427v, list.get(2));
            } else if (size >= 2) {
                this.f6425t.setVisibility(0);
                this.f6426u.setVisibility(0);
                this.f6427v.setVisibility(4);
                this.f6428w.setVisibility(4);
                m16078a(this.f6425t, list.get(0));
                m16078a(this.f6426u, list.get(1));
            } else {
                this.f6425t.setVisibility(0);
                this.f6426u.setVisibility(4);
                this.f6427v.setVisibility(4);
                this.f6428w.setVisibility(4);
                m16078a(this.f6425t, list.get(0));
            }
        }
    }

    /* renamed from: a */
    public final GradientDrawable m16073a(boolean z, int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(getResources().getDimensionPixelOffset(R$dimen.fq_user_card_corner_radius));
        int userGradeInterval = AppUtils.getUserGradeInterval(i);
        if (userGradeInterval == 10) {
            gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
            gradientDrawable.setColors(m16081a(R$color.fq_user_grade_second_color_10_start, R$color.fq_user_grade_second_color_10_end));
        } else if (userGradeInterval == 11) {
            gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
            gradientDrawable.setColors(m16081a(R$color.fq_user_grade_second_color_11_start, R$color.fq_user_grade_second_color_11_end));
        } else if (userGradeInterval == 12) {
            gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
            gradientDrawable.setColors(m16081a(R$color.fq_user_grade_second_color_12_start, R$color.fq_user_grade_second_color_12_end));
        } else {
            gradientDrawable.setColor(ContextCompat.getColor(getContext(), z ? m16082a(i) : m16067c(i)));
        }
        return gradientDrawable;
    }

    @ColorRes
    /* renamed from: a */
    public final int m16082a(int i) {
        switch (AppUtils.getAnchorGradeInterval(i)) {
            case 1:
                return R$color.fq_user_grade_color_1;
            case 2:
                return R$color.fq_user_grade_color_2;
            case 3:
                return R$color.fq_user_grade_color_3;
            case 4:
                return R$color.fq_user_grade_color_4;
            case 5:
                return R$color.fq_user_grade_color_5;
            case 6:
                return R$color.fq_user_grade_color_6;
            default:
                return R$color.fq_user_grade_color_1;
        }
    }

    /* renamed from: a */
    public final int[] m16081a(@ColorRes int i, @ColorRes int i2) {
        return new int[]{ContextCompat.getColor(getContext(), i), ContextCompat.getColor(getContext(), i2)};
    }

    /* renamed from: a */
    public final void m16078a(ImageView imageView, String str) {
        GlideUtils.loadAvatar(this.f6407b, imageView, str, R$drawable.fq_ic_placeholder_avatar);
    }

    /* renamed from: a */
    public final List<String> m16075a(List<ImpressionEntity> list) {
        List<String> arrayList = new ArrayList<>();
        if (list != null) {
            for (ImpressionEntity impressionEntity : list) {
                arrayList.add(impressionEntity.impressionName);
            }
        }
        if (arrayList.size() > 3) {
            arrayList = arrayList.subList(0, 2);
        }
        arrayList.add(this.f6407b.getString(R$string.fq_achieve_add));
        return arrayList;
    }
}
