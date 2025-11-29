package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.support.annotation.Nullable;
import android.support.p001v4.content.ContextCompat;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.LiveEndEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import p067e.slzhibo.library.utils.C5991i;
import p067e.slzhibo.library.utils.SystemUtils;

/* renamed from: com.slzhibo.library.ui.view.custom.LiveEndInfoView */
/* loaded from: classes2.dex */
public class LiveEndInfoView extends RelativeLayout implements View.OnClickListener {

    /* renamed from: b */
    public Context f6160b;

    /* renamed from: c */
    public ImageView f6161c;

    /* renamed from: d */
    public TextView f6162d;

    /* renamed from: e */
    public TextView f6163e;

    /* renamed from: f */
    public TextView f6164f;

    /* renamed from: g */
    public TextView f6165g;

    /* renamed from: h */
    public TextView f6166h;

    /* renamed from: i */
    public TextView f6167i;

    /* renamed from: j */
    public TextView f6168j;

    /* renamed from: k */
    public UserNickNameGradeView f6169k;

    /* renamed from: l */
    public AnchorEntity f6170l;

    /* renamed from: m */
    public AbstractC2347a f6171m;

    /* renamed from: com.slzhibo.library.ui.view.custom.LiveEndInfoView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC2347a {
        /* renamed from: a */
        void mo16309a();

        /* renamed from: a */
        void mo16308a(View view);

        /* renamed from: b */
        void mo16307b();
    }

    public LiveEndInfoView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6160b = context;
        m16312a();
    }

    private void setHeadImg(String str) {
        Context context = this.f6160b;
        GlideUtils.loadAvatar(context, this.f6161c, str, 6, ContextCompat.getColor(context, R$color.fq_colorWhite));
    }

    private void setTvId(String str) {
        this.f6162d.setText(this.f6160b.getString(R$string.fq_live_room_id, str));
    }

    private void setTvLastEndTime(String str) {
        this.f6164f.setText(this.f6160b.getString(R$string.fq_last_live_state_time, C5991i.m1474e(str)));
    }

    private void setTvWatchNum(String str) {
        this.f6165g.setText(str);
    }

    /* renamed from: a */
    public final void m16312a() {
        int i = 0;
        setPadding(0, (int) SystemUtils.m1600a(26.0f), 0, 0);
        setBackground(new ColorDrawable(Color.parseColor("#B3000000")));
        RelativeLayout.inflate(this.f6160b, R$layout.fq_live_end_cover, this);
        this.f6161c = (ImageView) findViewById(R$id.iv_anchor_head);
        this.f6169k = (UserNickNameGradeView) findViewById(R$id.user_nickname);
        this.f6162d = (TextView) findViewById(R$id.tv_anchor_id);
        this.f6163e = (TextView) findViewById(R$id.tv_attention_anchor);
        this.f6164f = (TextView) findViewById(R$id.tv_live_end_tips);
        this.f6165g = (TextView) findViewById(R$id.tv_personal);
        this.f6166h = (TextView) findViewById(R$id.tv_time);
        this.f6167i = (TextView) findViewById(R$id.tv_live_pre);
        this.f6168j = (TextView) findViewById(R$id.tv_homepage);
        this.f6163e.setOnClickListener(this);
        this.f6168j.setOnClickListener(this);
        findViewById(R$id.tv_home).setOnClickListener(this);
        findViewById(R$id.iv_end_back).setOnClickListener(this);
        TextView textView = this.f6168j;
        if (!SysConfigInfoManager.getInstance().isEnableAnchorHomepage()) {
            i = 8;
        }
        textView.setVisibility(i);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC2347a aVar;
        AbstractC2347a aVar2;
        AbstractC2347a aVar3;
        int id = view.getId();
        if (id == R$id.tv_home && (aVar3 = this.f6171m) != null) {
            aVar3.mo16309a();
        }
        if (id == R$id.iv_end_back && (aVar2 = this.f6171m) != null) {
            aVar2.mo16307b();
        }
        if (id == R$id.tv_attention_anchor && (aVar = this.f6171m) != null) {
            aVar.mo16308a(view);
        }
        if (id == R$id.tv_homepage) {
            AppUtils.onUserHomepageListener(this.f6160b, this.f6170l);
        }
    }

    public void setLiveEndClickListener(AbstractC2347a aVar) {
        this.f6171m = aVar;
    }

    public void setTvAttentionText(boolean z) {
        this.f6163e.setText(this.f6160b.getString(z ? R$string.fq_home_btn_attention_yes : R$string.fq_home_attention));
        this.f6163e.setSelected(z);
    }

    /* renamed from: a */
    public void m16311a(LiveEndEntity liveEndEntity) {
        int i;
        Context context;
        if (liveEndEntity != null) {
            this.f6170l = new AnchorEntity();
            AnchorEntity anchorEntity = this.f6170l;
            anchorEntity.userId = liveEndEntity.userId;
            anchorEntity.avatar = liveEndEntity.avatar;
            anchorEntity.nickname = liveEndEntity.nickname;
            anchorEntity.sex = liveEndEntity.sex;
            anchorEntity.expGrade = liveEndEntity.expGrade;
            anchorEntity.role = liveEndEntity.role;
            anchorEntity.guardType = liveEndEntity.guardType;
            anchorEntity.nobilityType = liveEndEntity.nobilityType;
            anchorEntity.openId = liveEndEntity.openId;
            anchorEntity.appId = liveEndEntity.appId;
            this.f6169k.m16056a(liveEndEntity.nickname, R$color.fq_colorWhite, liveEndEntity.sex, liveEndEntity.expGrade, liveEndEntity.nobilityType);
            setHeadImg(liveEndEntity.avatar);
            setTvLastEndTime(liveEndEntity.startTime);
            setTvWatchNum(TextUtils.isEmpty(liveEndEntity.maxPopularity) ? "0" : AppUtils.formatOnlineUserCount(liveEndEntity.maxPopularity));
            m16310a(liveEndEntity.startTime, liveEndEntity.endTime);
            setTvId(liveEndEntity.liveId);
            TextView textView = this.f6163e;
            if (liveEndEntity.isAttention()) {
                context = this.f6160b;
                i = R$string.fq_home_btn_attention_yes;
            } else {
                context = this.f6160b;
                i = R$string.fq_home_attention;
            }
            textView.setText(context.getString(i));
            this.f6163e.setSelected(liveEndEntity.isAttention());
            if (!TextUtils.isEmpty(liveEndEntity.herald)) {
                this.f6167i.setVisibility(0);
                this.f6167i.setText(this.f6160b.getString(R$string.fq_anchor_live_end_pre_notice_tips, C5991i.m1487b(NumberUtils.string2long(liveEndEntity.publishTime) * 1000), liveEndEntity.herald));
                return;
            }
            this.f6167i.setVisibility(8);
        }
    }

    /* renamed from: a */
    public final void m16310a(String str, String str2) {
        long string2long = NumberUtils.string2long(str2) - NumberUtils.string2long(str);
        String f = C5991i.m1473f(1000 * string2long);
        if (string2long < 0) {
            f = "00:00";
        }
        this.f6166h.setText(f);
    }
}
