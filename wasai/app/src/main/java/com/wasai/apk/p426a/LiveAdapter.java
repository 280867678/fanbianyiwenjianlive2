package com.wasai.apk.p426a;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.os.Handler;
import android.os.Message;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.activity.BigHouseActivity;
import com.wasai.apk.activity.QuickVideoChatActivity;
import com.wasai.apk.activity.UserViewQuickActivity;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.LiveBean;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.lang.ref.WeakReference;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;

/* renamed from: com.wasai.apk.a.ae */
/* loaded from: classes2.dex */
public class LiveAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private BaseActivity f19378a;

    /* renamed from: e */
    private C4619a f19382e;

    /* renamed from: g */
    private int f19384g;

    /* renamed from: b */
    private List<LiveBean> f19379b = new ArrayList();

    /* renamed from: c */
    private final int f19380c = 0;

    /* renamed from: d */
    private final int f19381d = 19;

    /* renamed from: f */
    private HandlerC4620b f19383f = new HandlerC4620b(this);

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemViewType(int i) {
        return i == 0 ? 0 : 1;
    }

    public LiveAdapter(BaseActivity baseActivity) {
        this.f19378a = baseActivity;
    }

    /* renamed from: a */
    public void m5017a(List<LiveBean> list) {
        this.f19379b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i != 0) {
            return new C4621c(LayoutInflater.from(this.f19378a).inflate(R.layout.item_big_house_recycler_layout, viewGroup, false));
        }
        this.f19382e = new C4619a(LayoutInflater.from(this.f19378a).inflate(R.layout.item_big_house_quick_flash_layout, viewGroup, false));
        return this.f19382e;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, int i) {
        String str;
        final LiveBean liveBean = this.f19379b.get(i);
        if (xVar instanceof C4619a) {
            ((C4619a) xVar).f19390b.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.ae.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (LiveAdapter.this.f19378a == null) {
                        return;
                    }
                    if (AppManager.m4489h().m4491f().isWomenActor()) {
                        LiveAdapter.this.m5012d();
                        return;
                    }
                    LiveAdapter.this.f19378a.startActivity(new Intent(LiveAdapter.this.f19378a, UserViewQuickActivity.class));
                }
            });
            m5014c();
            return;
        }
        C4621c cVar = (C4621c) xVar;
        if (liveBean != null) {
            cVar.f19393b.setText(liveBean.t_nickName);
            String str2 = liveBean.t_cover_img;
            if (!TextUtils.isEmpty(str2)) {
                ImageLoadHelper.m4392b(this.f19378a, str2, cVar.f19392a);
            }
            int i2 = liveBean.viewerCount;
            if (i2 > 0) {
                if (i2 < 10000) {
                    str = i2 + this.f19378a.getString(R.string.number_man);
                } else {
                    str = new BigDecimal(i2).divide(new BigDecimal(10000), 1, RoundingMode.UP) + this.f19378a.getString(R.string.number_ten_thousand);
                }
                cVar.f19394c.setText(str);
            }
            if (liveBean.t_is_debut == 0) {
                cVar.f19396e.setVisibility(8);
            } else {
                cVar.f19396e.setVisibility(0);
            }
            cVar.f19395d.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.ae.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (liveBean.t_user_id > 0 && liveBean.t_room_id > 0) {
                        if (Integer.parseInt(LiveAdapter.this.f19378a.getUserId()) == liveBean.t_user_id) {
                            Intent intent = new Intent(LiveAdapter.this.f19378a, BigHouseActivity.class);
                            intent.putExtra("from_type", 1);
                            intent.putExtra("actor_id", Integer.parseInt(LiveAdapter.this.f19378a.getUserId()));
                            LiveAdapter.this.f19378a.startActivity(intent);
                            return;
                        }
                        Intent intent2 = new Intent(LiveAdapter.this.f19378a, BigHouseActivity.class);
                        intent2.putExtra("from_type", 0);
                        intent2.putExtra("actor_id", liveBean.t_user_id);
                        intent2.putExtra("room_id", liveBean.t_room_id);
                        intent2.putExtra("chat_room_id", liveBean.t_chat_room_id);
                        LiveAdapter.this.f19378a.startActivity(intent2);
                    }
                }
            });
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<LiveBean> list = this.f19379b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: LiveAdapter.java */
    /* renamed from: com.wasai.apk.a.ae$c */
    /* loaded from: classes2.dex */
    static class C4621c extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        ImageView f19392a;

        /* renamed from: b */
        TextView f19393b;

        /* renamed from: c */
        TextView f19394c;

        /* renamed from: d */
        FrameLayout f19395d;

        /* renamed from: e */
        TextView f19396e;

        C4621c(View view) {
            super(view);
            this.f19392a = (ImageView) view.findViewById(R.id.content_iv);
            this.f19393b = (TextView) view.findViewById(R.id.nick_tv);
            this.f19394c = (TextView) view.findViewById(R.id.number_tv);
            this.f19395d = (FrameLayout) view.findViewById(R.id.content_fl);
            this.f19396e = (TextView) view.findViewById(R.id.status_tv);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveAdapter.java */
    /* renamed from: com.wasai.apk.a.ae$a */
    /* loaded from: classes2.dex */
    public static class C4619a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        ImageView f19389a;

        /* renamed from: b */
        FrameLayout f19390b;

        C4619a(View view) {
            super(view);
            this.f19389a = (ImageView) view.findViewById(R.id.content_iv);
            this.f19390b = (FrameLayout) view.findViewById(R.id.content_fl);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m5014c() {
        if (this.f19382e != null && this.f19383f != null) {
            int[] iArr = {R.drawable.icon_navigation_home_selected, R.drawable.icon_navigation_home_selected, R.drawable.icon_navigation_home_selected, R.drawable.icon_navigation_home_selected, R.drawable.icon_navigation_home_selected, R.drawable.icon_navigation_home_selected, R.drawable.icon_navigation_home_selected, R.drawable.icon_navigation_home_selected, R.drawable.icon_navigation_home_selected};
            int nextInt = new Random().nextInt(iArr.length);
            TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{this.f19378a.getResources().getDrawable(iArr[this.f19384g]), this.f19378a.getResources().getDrawable(iArr[nextInt])});
            this.f19382e.f19389a.setImageDrawable(transitionDrawable);
            transitionDrawable.startTransition(230);
            this.f19384g = nextInt;
            this.f19383f.removeCallbacksAndMessages(null);
            this.f19383f.sendEmptyMessageDelayed(19, 3000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LiveAdapter.java */
    /* renamed from: com.wasai.apk.a.ae$b */
    /* loaded from: classes2.dex */
    public static class HandlerC4620b extends Handler {

        /* renamed from: a */
        private WeakReference<LiveAdapter> f19391a;

        HandlerC4620b(LiveAdapter aeVar) {
            this.f19391a = new WeakReference<>(aeVar);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            LiveAdapter aeVar = this.f19391a.get();
            if (aeVar != null && message.what == 19) {
                aeVar.m5014c();
            }
        }
    }

    /* renamed from: a */
    public void m5019a() {
        HandlerC4620b bVar = this.f19383f;
        if (bVar != null) {
            bVar.removeCallbacksAndMessages(null);
            this.f19383f.sendEmptyMessageDelayed(19, 3000L);
        }
    }

    /* renamed from: b */
    public void m5016b() {
        HandlerC4620b bVar = this.f19383f;
        if (bVar != null) {
            bVar.removeCallbacksAndMessages(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m5012d() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", this.f19378a.getUserId());
        OkHttpUtils.m387e().m380a(ChatApi.f21844bM).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<Integer>>() { // from class: com.wasai.apk.a.ae.3
            /* renamed from: a */
            public void onResponse(BaseResponse<Integer> baseResponse, int i) {
                if (baseResponse != null && baseResponse.m_istatus == 1) {
                    Integer num = baseResponse.m_object;
                    if (num.intValue() > 0) {
                        Intent intent = new Intent(LiveAdapter.this.f19378a, QuickVideoChatActivity.class);
                        intent.putExtra("room_id", num);
                        intent.putExtra("from_type", 1);
                        LiveAdapter.this.f19378a.startActivity(intent);
                    }
                }
            }
        });
    }
}
