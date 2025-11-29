package com.slzhibo.library.p018ui.view.custom;

import android.content.Context;
import android.support.p001v4.content.ContextCompat;
import android.support.p004v7.widget.DefaultItemAnimator;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.YYLinkApplyEntity;
import com.slzhibo.library.p018ui.adapter.YYLinkSeatAdapter;
import com.slzhibo.library.p018ui.view.custom.YYLinkSeatListView;
import com.slzhibo.library.p018ui.view.widget.MicVoiceView;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p067e.p304t.p305a.p316h.p325d.YYLinkCallback;
import p067e.p304t.p305a.p432i.C5970b0;
import p481f.p482a.Observable;
import p481f.p482a.Observer;
import p481f.p482a.p483a0.Function;
import p481f.p482a.p501f0.Schedulers;
import p481f.p482a.p504x.p506c.AndroidSchedulers;

/* renamed from: com.slzhibo.library.ui.view.custom.YYLinkSeatListView */
/* loaded from: classes2.dex */
public class YYLinkSeatListView extends RelativeLayout {

    /* renamed from: A */
    public boolean f6446A;

    /* renamed from: B */
    public YYLinkCallback f6447B;

    /* renamed from: b */
    public Context f6448b;

    /* renamed from: c */
    public LinearLayout f6449c;

    /* renamed from: d */
    public ImageView f6450d;

    /* renamed from: e */
    public TextView f6451e;

    /* renamed from: f */
    public TextView f6452f;

    /* renamed from: g */
    public MicVoiceView f6453g;

    /* renamed from: h */
    public ImageView f6454h;

    /* renamed from: i */
    public ImageView f6455i;

    /* renamed from: j */
    public LinearLayout f6456j;

    /* renamed from: k */
    public ImageView f6457k;

    /* renamed from: l */
    public TextView f6458l;

    /* renamed from: m */
    public TextView f6459m;

    /* renamed from: n */
    public ImageView f6460n;

    /* renamed from: o */
    public ImageView f6461o;

    /* renamed from: p */
    public MicVoiceView f6462p;

    /* renamed from: q */
    public ImageView f6463q;

    /* renamed from: r */
    public TextView f6464r;

    /* renamed from: s */
    public TextView f6465s;

    /* renamed from: t */
    public ImageView f6466t;

    /* renamed from: u */
    public ImageView f6467u;

    /* renamed from: v */
    public ImageView f6468v;

    /* renamed from: w */
    public MicVoiceView f6469w;

    /* renamed from: x */
    public RecyclerView f6470x;

    /* renamed from: y */
    public YYLinkSeatAdapter f6471y;

    /* renamed from: z */
    public int f6472z;

    /* renamed from: com.slzhibo.library.ui.view.custom.YYLinkSeatListView$a */
    /* loaded from: classes2.dex */
    public class C2389a extends SimpleRxObserver<Boolean> {

        /* renamed from: b */
        public final /* synthetic */ List f6473b;

        public C2389a(List list) {
            this.f6473b = list;
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            if (bool.booleanValue()) {
                YYLinkSeatListView.this.f6471y.notifyDataSetChanged();
                YYLinkApplyEntity userEntityByDoubleLinkMode = YYLinkSeatListView.this.getUserEntityByDoubleLinkMode();
                YYLinkApplyEntity anchorEntityByDoubleLinkMode = YYLinkSeatListView.this.getAnchorEntityByDoubleLinkMode();
                if (YYLinkSeatListView.this.m16003d()) {
                    anchorEntityByDoubleLinkMode.isSpeak = this.f6473b.contains(String.valueOf(anchorEntityByDoubleLinkMode.rtcUid));
                    YYLinkSeatListView yYLinkSeatListView = YYLinkSeatListView.this;
                    yYLinkSeatListView.m16032a(yYLinkSeatListView.f6453g, anchorEntityByDoubleLinkMode);
                }
                if (YYLinkSeatListView.this.m16010c()) {
                    userEntityByDoubleLinkMode.isSpeak = this.f6473b.contains(String.valueOf(userEntityByDoubleLinkMode.rtcUid));
                    YYLinkSeatListView yYLinkSeatListView2 = YYLinkSeatListView.this;
                    yYLinkSeatListView2.m16032a(yYLinkSeatListView2.f6469w, userEntityByDoubleLinkMode);
                    anchorEntityByDoubleLinkMode.isSpeak = this.f6473b.contains(String.valueOf(anchorEntityByDoubleLinkMode.rtcUid));
                    YYLinkSeatListView yYLinkSeatListView3 = YYLinkSeatListView.this;
                    yYLinkSeatListView3.m16032a(yYLinkSeatListView3.f6462p, anchorEntityByDoubleLinkMode);
                }
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.YYLinkSeatListView$b */
    /* loaded from: classes2.dex */
    public class C2390b extends SimpleRxObserver<Boolean> {
        public C2390b() {
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            YYLinkSeatListView.this.f6471y.notifyDataSetChanged();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.YYLinkSeatListView$c */
    /* loaded from: classes2.dex */
    public class C2391c implements BaseQuickAdapter.OnItemChildClickListener {
        public C2391c() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
        public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            YYLinkApplyEntity yYLinkApplyEntity;
            if (view.getId() == R$id.rl_item_view && (yYLinkApplyEntity = (YYLinkApplyEntity) baseQuickAdapter.getItem(i)) != null) {
                if (TextUtils.isEmpty(yYLinkApplyEntity.userId) && !YYLinkSeatListView.this.f6446A) {
                    return;
                }
                if (!TextUtils.isEmpty(yYLinkApplyEntity.userId)) {
                    int i2 = 3;
                    if (i == 0) {
                        if (YYLinkSeatListView.this.f6447B != null) {
                            YYLinkCallback pVar = YYLinkSeatListView.this.f6447B;
                            if (YYLinkSeatListView.this.f6446A) {
                                i2 = 2;
                            }
                            pVar.mo4223b(i2, yYLinkApplyEntity);
                        }
                    } else if (YYLinkSeatListView.this.f6447B != null) {
                        YYLinkCallback pVar2 = YYLinkSeatListView.this.f6447B;
                        if (YYLinkSeatListView.this.f6446A) {
                            i2 = 1;
                        }
                        pVar2.mo4223b(i2, yYLinkApplyEntity);
                    }
                } else if (YYLinkSeatListView.this.f6447B != null) {
                    YYLinkSeatListView.this.f6447B.mo4223b(4, yYLinkApplyEntity);
                }
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.YYLinkSeatListView$d */
    /* loaded from: classes2.dex */
    public class C2392d extends SimpleRxObserver<Boolean> {

        /* renamed from: b */
        public final /* synthetic */ String f6477b;

        /* renamed from: c */
        public final /* synthetic */ String f6478c;

        public C2392d(String str, String str2) {
            this.f6477b = str;
            this.f6478c = str2;
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            YYLinkSeatListView.this.f6471y.notifyDataSetChanged();
            if (YYLinkSeatListView.this.m16015b(this.f6477b)) {
                YYLinkSeatListView.this.getUserEntityByDoubleLinkMode().role = this.f6478c;
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.YYLinkSeatListView$e */
    /* loaded from: classes2.dex */
    public class C2393e extends SimpleRxObserver<Boolean> {

        /* renamed from: b */
        public final /* synthetic */ String f6480b;

        /* renamed from: c */
        public final /* synthetic */ String f6481c;

        public C2393e(String str, String str2) {
            this.f6480b = str;
            this.f6481c = str2;
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            YYLinkSeatListView.this.f6471y.notifyDataSetChanged();
            if (YYLinkSeatListView.this.m16015b(this.f6480b)) {
                YYLinkSeatListView.this.getUserEntityByDoubleLinkMode().guardType = this.f6481c;
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.YYLinkSeatListView$f */
    /* loaded from: classes2.dex */
    public class C2394f extends SimpleRxObserver<Boolean> {

        /* renamed from: b */
        public final /* synthetic */ String f6483b;

        /* renamed from: c */
        public final /* synthetic */ int f6484c;

        public C2394f(String str, int i) {
            this.f6483b = str;
            this.f6484c = i;
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            YYLinkSeatListView.this.f6471y.notifyDataSetChanged();
            if (YYLinkSeatListView.this.m16015b(this.f6483b)) {
                YYLinkSeatListView.this.getUserEntityByDoubleLinkMode().nobilityType = this.f6484c;
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.YYLinkSeatListView$g */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2395g implements View.OnClickListener {
        public View$OnClickListenerC2395g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (YYLinkSeatListView.this.f6447B != null && YYLinkSeatListView.this.getSeatAdapterData().size() >= 1) {
                YYLinkApplyEntity anchorEntityByDoubleLinkMode = YYLinkSeatListView.this.getAnchorEntityByDoubleLinkMode();
                if (!TextUtils.isEmpty(anchorEntityByDoubleLinkMode.userId) || YYLinkSeatListView.this.f6446A) {
                    YYLinkSeatListView.this.f6447B.mo4223b(YYLinkSeatListView.this.f6446A ? 2 : 3, anchorEntityByDoubleLinkMode);
                }
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.YYLinkSeatListView$h */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2396h implements View.OnClickListener {
        public View$OnClickListenerC2396h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (YYLinkSeatListView.this.f6447B != null) {
                int i = 2;
                if (YYLinkSeatListView.this.getSeatAdapterData().size() >= 2) {
                    YYLinkApplyEntity anchorEntityByDoubleLinkMode = YYLinkSeatListView.this.getAnchorEntityByDoubleLinkMode();
                    if (!TextUtils.isEmpty(anchorEntityByDoubleLinkMode.userId) || YYLinkSeatListView.this.f6446A) {
                        YYLinkCallback pVar = YYLinkSeatListView.this.f6447B;
                        if (!YYLinkSeatListView.this.f6446A) {
                            i = 3;
                        }
                        pVar.mo4223b(i, anchorEntityByDoubleLinkMode);
                    }
                }
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.YYLinkSeatListView$i */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2397i implements View.OnClickListener {
        public View$OnClickListenerC2397i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (YYLinkSeatListView.this.getSeatAdapterData().size() >= 2) {
                YYLinkApplyEntity userEntityByDoubleLinkMode = YYLinkSeatListView.this.getUserEntityByDoubleLinkMode();
                if (TextUtils.isEmpty(userEntityByDoubleLinkMode.userId) && !YYLinkSeatListView.this.f6446A) {
                    return;
                }
                if (TextUtils.isEmpty(userEntityByDoubleLinkMode.userId)) {
                    if (YYLinkSeatListView.this.f6447B != null) {
                        YYLinkSeatListView.this.f6447B.mo4223b(4, userEntityByDoubleLinkMode);
                    }
                } else if (YYLinkSeatListView.this.f6447B != null) {
                    YYLinkSeatListView.this.f6447B.mo4223b(YYLinkSeatListView.this.f6446A ? 1 : 3, userEntityByDoubleLinkMode);
                }
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.YYLinkSeatListView$j */
    /* loaded from: classes2.dex */
    public class C2398j extends SimpleRxObserver<Boolean> {
        public C2398j() {
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            YYLinkSeatListView.this.f6471y.notifyDataSetChanged();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.YYLinkSeatListView$k */
    /* loaded from: classes2.dex */
    public class C2399k extends SimpleRxObserver<Boolean> {

        /* renamed from: b */
        public final /* synthetic */ String f6490b;

        /* renamed from: c */
        public final /* synthetic */ boolean f6491c;

        public C2399k(String str, boolean z) {
            this.f6490b = str;
            this.f6491c = z;
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            YYLinkSeatListView.this.f6471y.notifyDataSetChanged();
            int i = 4;
            if (YYLinkSeatListView.this.m16015b(this.f6490b)) {
                YYLinkSeatListView.this.f6466t.setVisibility(this.f6491c ? 4 : 0);
                YYLinkSeatListView.this.f6467u.setVisibility(this.f6491c ? 4 : 0);
                YYLinkSeatListView yYLinkSeatListView = YYLinkSeatListView.this;
                yYLinkSeatListView.m16032a(yYLinkSeatListView.f6469w, YYLinkSeatListView.this.getUserEntityByDoubleLinkMode());
            }
            if (YYLinkSeatListView.this.m16030a(this.f6490b)) {
                YYLinkSeatListView.this.f6460n.setVisibility(this.f6491c ? 4 : 0);
                YYLinkSeatListView.this.f6461o.setVisibility(this.f6491c ? 4 : 0);
                YYLinkSeatListView yYLinkSeatListView2 = YYLinkSeatListView.this;
                yYLinkSeatListView2.m16032a(yYLinkSeatListView2.f6462p, YYLinkSeatListView.this.getAnchorEntityByDoubleLinkMode());
            }
            if (YYLinkSeatListView.this.m16003d()) {
                YYLinkSeatListView.this.f6455i.setVisibility(this.f6491c ? 4 : 0);
                ImageView imageView = YYLinkSeatListView.this.f6454h;
                if (!this.f6491c) {
                    i = 0;
                }
                imageView.setVisibility(i);
                YYLinkSeatListView yYLinkSeatListView3 = YYLinkSeatListView.this;
                yYLinkSeatListView3.m16032a(yYLinkSeatListView3.f6453g, YYLinkSeatListView.this.getAnchorEntityByDoubleLinkMode());
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.YYLinkSeatListView$l */
    /* loaded from: classes2.dex */
    public class C2400l extends SimpleRxObserver<Boolean> {

        /* renamed from: b */
        public final /* synthetic */ int f6493b;

        public C2400l(int i) {
            this.f6493b = i;
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            YYLinkSeatListView.this.f6471y.notifyDataSetChanged();
            if (YYLinkSeatListView.this.m16002d(this.f6493b)) {
                YYLinkSeatListView.this.f6468v.setVisibility(YYLinkSeatListView.this.getUserEntityByDoubleLinkMode().isLockSeatStatus() ? 0 : 4);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.YYLinkSeatListView$m */
    /* loaded from: classes2.dex */
    public class C2401m extends SimpleRxObserver<Boolean> {
        public C2401m() {
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            YYLinkSeatListView.this.f6471y.notifyDataSetChanged();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.YYLinkSeatListView$n */
    /* loaded from: classes2.dex */
    public class C2402n extends SimpleRxObserver<Boolean> {

        /* renamed from: b */
        public final /* synthetic */ String f6496b;

        public C2402n(String str) {
            this.f6496b = str;
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            YYLinkSeatListView.this.f6471y.notifyDataSetChanged();
            if (YYLinkSeatListView.this.m16015b(this.f6496b)) {
                YYLinkSeatListView.this.f6465s.setVisibility(0);
                YYLinkSeatListView.this.f6465s.setText(YYLinkSeatListView.this.getUserEntityByDoubleLinkMode().likeCount);
            }
            if (YYLinkSeatListView.this.m16030a(this.f6496b)) {
                YYLinkSeatListView.this.f6459m.setVisibility(0);
                YYLinkSeatListView.this.f6459m.setText(YYLinkSeatListView.this.getAnchorEntityByDoubleLinkMode().likeCount);
            }
            if (YYLinkSeatListView.this.m16003d()) {
                YYLinkSeatListView.this.f6452f.setVisibility(0);
                YYLinkSeatListView.this.f6452f.setText(YYLinkSeatListView.this.getAnchorEntityByDoubleLinkMode().likeCount);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.YYLinkSeatListView$o */
    /* loaded from: classes2.dex */
    public class C2403o extends SimpleRxObserver<Boolean> {

        /* renamed from: b */
        public final /* synthetic */ YYLinkApplyEntity f6498b;

        public C2403o(YYLinkApplyEntity yYLinkApplyEntity) {
            this.f6498b = yYLinkApplyEntity;
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            YYLinkSeatListView.this.f6471y.notifyDataSetChanged();
            if (YYLinkSeatListView.this.f6472z == 2) {
                YYLinkSeatListView.this.m16008c(this.f6498b);
            }
        }
    }

    public YYLinkSeatListView(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<YYLinkApplyEntity> getSeatAdapterData() {
        return this.f6471y.getData();
    }

    private void setSeatAdapterData(List<YYLinkApplyEntity> list) {
        this.f6471y.setNewData(list);
    }

    public YYLinkApplyEntity getAnchorEntityByDoubleLinkMode() {
        return m16009c(0);
    }

    public int getCurrentLinkMode() {
        return this.f6472z;
    }

    public YYLinkApplyEntity getUserEntityByDoubleLinkMode() {
        if (getSeatAdapterData().size() > 1) {
            return m16009c(1);
        }
        return null;
    }

    public void setLinkCallback(YYLinkCallback pVar) {
        this.f6447B = pVar;
    }

    public void setUserSpeakBySocket(final List<String> list) {
        Observable.m503a(getSeatAdapterData()).m484c(new Function() { // from class: e.t.a.h.f.a.n1
            @Override // p481f.p482a.p483a0.Function
            public final Object apply(Object obj) {
                return YYLinkSeatListView.m16011b(list, (List) obj);
            }
        }).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2389a(list));
    }

    public YYLinkSeatListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6446A = false;
        m16040a(context);
    }

    /* renamed from: c */
    public void m16006c(final String str) {
        if (this.f6472z != 1) {
            if (m16015b(str)) {
                m16008c((YYLinkApplyEntity) null);
            }
            Observable.m503a(getSeatAdapterData()).m484c(new Function() { // from class: e.t.a.h.f.a.j1
                @Override // p481f.p482a.p483a0.Function
                public final Object apply(Object obj) {
                    return YYLinkSeatListView.this.m16025a(str, (List) obj);
                }
            }).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2401m());
        }
    }

    /* renamed from: d */
    public void m16001d(final YYLinkApplyEntity yYLinkApplyEntity) {
        Observable.m503a(getSeatAdapterData()).m484c(new Function() { // from class: e.t.a.h.f.a.m1
            @Override // p481f.p482a.p483a0.Function
            public final Object apply(Object obj) {
                return YYLinkSeatListView.m16038a(YYLinkApplyEntity.this, (List) obj);
            }
        }).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2403o(yYLinkApplyEntity));
    }

    /* renamed from: b */
    public static /* synthetic */ Boolean m16011b(List list, List list2) throws Exception {
        if (list == null || list.isEmpty() || list2 == null || list2.isEmpty()) {
            return false;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            ((YYLinkApplyEntity) it.next()).isSpeak = false;
        }
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    YYLinkApplyEntity yYLinkApplyEntity = (YYLinkApplyEntity) it3.next();
                    if (yYLinkApplyEntity.rtcUid == NumberUtils.string2long(str) && !yYLinkApplyEntity.isMuteStatus() && !TextUtils.isEmpty(yYLinkApplyEntity.userId)) {
                        yYLinkApplyEntity.isSpeak = true;
                    }
                }
            }
        }
        return true;
    }

    /* renamed from: a */
    public final void m16040a(Context context) {
        this.f6448b = context;
        RelativeLayout.inflate(this.f6448b, R$layout.fq_layout_yy_link_seat_view, this);
        this.f6449c = (LinearLayout) findViewById(R$id.ll_link_seat_bg_1);
        this.f6450d = (ImageView) findViewById(R$id.iv_anchor_avatar);
        this.f6451e = (TextView) findViewById(R$id.tv_anchor_name);
        this.f6456j = (LinearLayout) findViewById(R$id.ll_link_seat_bg_2);
        this.f6457k = (ImageView) findViewById(R$id.iv_anchor_avatar_2);
        this.f6458l = (TextView) findViewById(R$id.tv_anchor_name_2);
        this.f6459m = (TextView) findViewById(R$id.tv_anchor_like_2);
        this.f6463q = (ImageView) findViewById(R$id.iv_user_avatar);
        this.f6464r = (TextView) findViewById(R$id.tv_user_name);
        this.f6465s = (TextView) findViewById(R$id.tv_user_like);
        this.f6470x = (RecyclerView) findViewById(R$id.rv_seat);
        this.f6466t = (ImageView) findViewById(R$id.iv_mute);
        this.f6468v = (ImageView) findViewById(R$id.iv_lock);
        this.f6462p = (MicVoiceView) findViewById(R$id.anchor_mic_view);
        this.f6469w = (MicVoiceView) findViewById(R$id.user_mic_view);
        this.f6460n = (ImageView) findViewById(R$id.iv_anchor_mute);
        this.f6461o = (ImageView) findViewById(R$id.iv_anchor_mute_bg);
        this.f6467u = (ImageView) findViewById(R$id.iv_mute_bg);
        this.f6453g = (MicVoiceView) findViewById(R$id.single_mic_view);
        this.f6454h = (ImageView) findViewById(R$id.iv_single_mute_bg);
        this.f6455i = (ImageView) findViewById(R$id.iv_single_mute);
        this.f6452f = (TextView) findViewById(R$id.tv_anchor_like);
        m16020b();
        this.f6450d.setOnClickListener(new View$OnClickListenerC2395g());
        this.f6457k.setOnClickListener(new View$OnClickListenerC2396h());
        this.f6463q.setOnClickListener(new View$OnClickListenerC2397i());
    }

    /* renamed from: d */
    public final boolean m16003d() {
        return this.f6472z == 1 && getSeatAdapterData().size() >= 1;
    }

    /* renamed from: d */
    public final boolean m16002d(int i) {
        return m16010c() && TextUtils.equals(getUserEntityByDoubleLinkMode().seat, String.valueOf(i));
    }

    /* renamed from: c */
    public final YYLinkApplyEntity m16009c(int i) {
        return getSeatAdapterData().get(i);
    }

    /* renamed from: c */
    public final void m16008c(YYLinkApplyEntity yYLinkApplyEntity) {
        int i = 4;
        this.f6468v.setVisibility(4);
        this.f6466t.setVisibility(4);
        this.f6467u.setVisibility(4);
        if (yYLinkApplyEntity == null) {
            this.f6464r.setText(R$string.fq_text_list_empty_waiting);
            this.f6465s.setVisibility(4);
            GlideUtils.loadTargetToImage(this.f6448b, this.f6463q, R$drawable.fq_ic_yy_link_sofa);
            m16032a(this.f6469w, (YYLinkApplyEntity) null);
            return;
        }
        this.f6464r.setText(C5970b0.m1622a(yYLinkApplyEntity.userName, 5));
        this.f6468v.setVisibility(yYLinkApplyEntity.isLockSeatStatus() ? 0 : 4);
        if (TextUtils.isEmpty(yYLinkApplyEntity.userId)) {
            this.f6465s.setVisibility(4);
            GlideUtils.loadTargetToImage(this.f6448b, this.f6463q, R$drawable.fq_ic_yy_link_sofa);
            return;
        }
        Context context = this.f6448b;
        GlideUtils.loadAvatar(context, this.f6463q, yYLinkApplyEntity.userAvatar, 2, ContextCompat.getColor(context, R$color.fq_colorWhite));
        this.f6465s.setVisibility(0);
        this.f6465s.setText(yYLinkApplyEntity.likeCount);
        this.f6466t.setVisibility(yYLinkApplyEntity.isMuteStatus() ? 0 : 4);
        ImageView imageView = this.f6467u;
        if (yYLinkApplyEntity.isMuteStatus()) {
            i = 0;
        }
        imageView.setVisibility(i);
    }

    /* renamed from: b */
    public /* synthetic */ Boolean m16012b(List list) throws Exception {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            YYLinkApplyEntity yYLinkApplyEntity = (YYLinkApplyEntity) it.next();
            yYLinkApplyEntity.userId = null;
            yYLinkApplyEntity.userName = this.f6448b.getString(R$string.fq_text_list_empty_waiting);
            yYLinkApplyEntity.isQuiet = "0";
            yYLinkApplyEntity.likeCount = "0";
            yYLinkApplyEntity.seatStatus = "1";
        }
        return true;
    }

    /* renamed from: b */
    public final void m16020b() {
        ((DefaultItemAnimator) this.f6470x.getItemAnimator()).setSupportsChangeAnimations(false);
        this.f6471y = new YYLinkSeatAdapter(R$layout.fq_item_list_yy_link_seat);
        this.f6471y.setHasStableIds(true);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.f6448b, 4);
        this.f6470x.setAdapter(this.f6471y);
        this.f6470x.setLayoutManager(gridLayoutManager);
        this.f6471y.bindToRecyclerView(this.f6470x);
        this.f6471y.setOnItemChildClickListener(new C2391c());
    }

    /* renamed from: b */
    public final List<YYLinkApplyEntity> m16019b(int i) {
        ArrayList arrayList = new ArrayList(getSeatAdapterData());
        int size = i - arrayList.size();
        int size2 = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            YYLinkApplyEntity yYLinkApplyEntity = new YYLinkApplyEntity();
            size2++;
            yYLinkApplyEntity.userId = null;
            yYLinkApplyEntity.userName = this.f6448b.getString(R$string.fq_text_list_empty_waiting);
            yYLinkApplyEntity.seat = String.valueOf(size2);
            yYLinkApplyEntity.likeCount = String.valueOf(0);
            yYLinkApplyEntity.setLockSeatStatus(false);
            yYLinkApplyEntity.isSpeak = false;
            yYLinkApplyEntity.setMuteStatus(false);
            arrayList.add(yYLinkApplyEntity);
        }
        return arrayList;
    }

    /* renamed from: c */
    public final boolean m16010c() {
        return this.f6472z == 2 && getSeatAdapterData().size() >= 2;
    }

    /* renamed from: c */
    public void m16005c(final String str, final String str2) {
        Observable.m503a(getSeatAdapterData()).m484c(new Function() { // from class: e.t.a.h.f.a.i1
            @Override // p481f.p482a.p483a0.Function
            public final Object apply(Object obj) {
                return YYLinkSeatListView.m16004c(str, str2, (List) obj);
            }
        }).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2392d(str, str2));
    }

    /* renamed from: c */
    public static /* synthetic */ Boolean m16004c(String str, String str2, List list) throws Exception {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            YYLinkApplyEntity yYLinkApplyEntity = (YYLinkApplyEntity) it.next();
            if (TextUtils.equals(str, yYLinkApplyEntity.userId)) {
                yYLinkApplyEntity.role = str2;
            }
        }
        return true;
    }

    /* renamed from: a */
    public void m16022a(final List<YYLinkApplyEntity> list) {
        int i = 0;
        this.f6446A = false;
        if (list == null || list.isEmpty()) {
            while (i < 8) {
                YYLinkApplyEntity yYLinkApplyEntity = new YYLinkApplyEntity();
                yYLinkApplyEntity.userId = null;
                i++;
                yYLinkApplyEntity.seat = String.valueOf(i);
                yYLinkApplyEntity.userName = this.f6448b.getString(R$string.fq_text_list_empty_waiting);
                yYLinkApplyEntity.isQuiet = "0";
                yYLinkApplyEntity.likeCount = "0";
                yYLinkApplyEntity.seatStatus = "1";
                list.add(yYLinkApplyEntity);
            }
        }
        m16041a(list.size(), list);
        Observable.m503a(getSeatAdapterData()).m484c(new Function() { // from class: e.t.a.h.f.a.o1
            @Override // p481f.p482a.p483a0.Function
            public final Object apply(Object obj) {
                return YYLinkSeatListView.m16021a(list, (List) obj);
            }
        }).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2398j());
    }

    /* renamed from: b */
    public final void m16018b(YYLinkApplyEntity yYLinkApplyEntity) {
        int i = 4;
        if (yYLinkApplyEntity == null) {
            GlideUtils.loadTargetToImage(this.f6448b, this.f6450d, R$drawable.fq_ic_yy_link_sofa);
            this.f6451e.setText(R$string.fq_text_list_empty_waiting);
            this.f6452f.setVisibility(4);
            this.f6454h.setVisibility(4);
            this.f6455i.setVisibility(4);
            m16032a(this.f6453g, (YYLinkApplyEntity) null);
            return;
        }
        this.f6451e.setText(C5970b0.m1622a(yYLinkApplyEntity.userName, 5));
        Context context = this.f6448b;
        GlideUtils.loadAvatar(context, this.f6450d, yYLinkApplyEntity.userAvatar, 2, ContextCompat.getColor(context, R$color.fq_colorWhite));
        this.f6452f.setText(yYLinkApplyEntity.likeCount);
        this.f6452f.setVisibility(0);
        this.f6454h.setVisibility(yYLinkApplyEntity.isMuteStatus() ? 0 : 4);
        ImageView imageView = this.f6455i;
        if (yYLinkApplyEntity.isMuteStatus()) {
            i = 0;
        }
        imageView.setVisibility(i);
    }

    /* renamed from: a */
    public static /* synthetic */ Boolean m16021a(List list, List list2) throws Exception {
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            YYLinkApplyEntity yYLinkApplyEntity = (YYLinkApplyEntity) it.next();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                YYLinkApplyEntity yYLinkApplyEntity2 = (YYLinkApplyEntity) it2.next();
                if (TextUtils.equals(yYLinkApplyEntity2.seat, yYLinkApplyEntity.seat)) {
                    yYLinkApplyEntity.rtcUid = yYLinkApplyEntity2.rtcUid;
                    yYLinkApplyEntity.userId = yYLinkApplyEntity2.userId;
                    yYLinkApplyEntity.userName = yYLinkApplyEntity2.userName;
                    yYLinkApplyEntity.sex = yYLinkApplyEntity2.sex;
                    yYLinkApplyEntity.userAvatar = yYLinkApplyEntity2.userAvatar;
                    yYLinkApplyEntity.seat = yYLinkApplyEntity2.seat;
                    yYLinkApplyEntity.likeCount = yYLinkApplyEntity2.likeCount;
                    yYLinkApplyEntity.isQuiet = yYLinkApplyEntity2.isQuiet;
                    yYLinkApplyEntity.seatStatus = yYLinkApplyEntity2.seatStatus;
                    yYLinkApplyEntity.expGrade = yYLinkApplyEntity2.expGrade;
                    yYLinkApplyEntity.guardType = yYLinkApplyEntity2.guardType;
                    yYLinkApplyEntity.userOpenId = yYLinkApplyEntity2.userOpenId;
                    yYLinkApplyEntity.userAppId = yYLinkApplyEntity2.userAppId;
                    yYLinkApplyEntity.role = yYLinkApplyEntity2.role;
                }
            }
        }
        return true;
    }

    /* renamed from: b */
    public final boolean m16015b(String str) {
        return m16010c() && TextUtils.equals(getUserEntityByDoubleLinkMode().userId, str);
    }

    /* renamed from: b */
    public void m16014b(final String str, final String str2) {
        Observable.m503a(getSeatAdapterData()).m484c(new Function() { // from class: e.t.a.h.f.a.r1
            @Override // p481f.p482a.p483a0.Function
            public final Object apply(Object obj) {
                return YYLinkSeatListView.m16013b(str, str2, (List) obj);
            }
        }).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2393e(str, str2));
    }

    /* renamed from: b */
    public static /* synthetic */ Boolean m16013b(String str, String str2, List list) throws Exception {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            YYLinkApplyEntity yYLinkApplyEntity = (YYLinkApplyEntity) it.next();
            if (TextUtils.equals(str, yYLinkApplyEntity.userId)) {
                yYLinkApplyEntity.guardType = str2;
            }
        }
        return true;
    }

    /* renamed from: a */
    public void m16044a(int i) {
        List<YYLinkApplyEntity> seatAdapterData = getSeatAdapterData();
        if (i == 1) {
            this.f6449c.setVisibility(0);
            this.f6456j.setVisibility(4);
            this.f6470x.setVisibility(4);
            m16018b(getAnchorEntityByDoubleLinkMode());
            if (seatAdapterData == null || seatAdapterData.size() < 1) {
                setSeatAdapterData(m16019b(1));
            } else {
                setSeatAdapterData(seatAdapterData.subList(0, 1));
            }
            m16031a(this.f6469w, false);
            m16031a(this.f6462p, false);
        } else if (i == 2) {
            this.f6449c.setVisibility(4);
            this.f6456j.setVisibility(0);
            this.f6470x.setVisibility(4);
            m16039a(getAnchorEntityByDoubleLinkMode());
            m16008c(getUserEntityByDoubleLinkMode());
            if (seatAdapterData == null || seatAdapterData.size() < 2) {
                setSeatAdapterData(m16019b(2));
            } else {
                setSeatAdapterData(seatAdapterData.subList(0, 2));
            }
            m16031a(this.f6453g, false);
        } else if (i == 4 || i == 8) {
            this.f6449c.setVisibility(4);
            this.f6456j.setVisibility(4);
            this.f6470x.setVisibility(0);
            if (seatAdapterData == null || seatAdapterData.size() <= i) {
                setSeatAdapterData(m16019b(i));
            } else {
                setSeatAdapterData(seatAdapterData.subList(0, i));
            }
            m16031a(this.f6469w, false);
            m16031a(this.f6462p, false);
            m16031a(this.f6453g, false);
        }
        this.f6472z = i;
    }

    /* renamed from: a */
    public void m16024a(final String str, final boolean z) {
        Observable.m503a(getSeatAdapterData()).m484c(new Function() { // from class: e.t.a.h.f.a.k1
            @Override // p481f.p482a.p483a0.Function
            public final Object apply(Object obj) {
                return YYLinkSeatListView.m16023a(str, z, (List) obj);
            }
        }).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2399k(str, z));
    }

    /* renamed from: a */
    public static /* synthetic */ Boolean m16023a(String str, boolean z, List list) throws Exception {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            YYLinkApplyEntity yYLinkApplyEntity = (YYLinkApplyEntity) it.next();
            if (TextUtils.equals(str, yYLinkApplyEntity.userId)) {
                yYLinkApplyEntity.setMuteStatus(true ^ z);
            }
        }
        return true;
    }

    /* renamed from: a */
    public void m16043a(final int i, final String str) {
        Observable.m503a(getSeatAdapterData()).m484c(new Function() { // from class: e.t.a.h.f.a.l1
            @Override // p481f.p482a.p483a0.Function
            public final Object apply(Object obj) {
                return YYLinkSeatListView.m16042a(i, str, (List) obj);
            }
        }).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2400l(i));
    }

    /* renamed from: a */
    public static /* synthetic */ Boolean m16042a(int i, String str, List list) throws Exception {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            YYLinkApplyEntity yYLinkApplyEntity = (YYLinkApplyEntity) it.next();
            if (TextUtils.equals(String.valueOf(i), yYLinkApplyEntity.seat)) {
                yYLinkApplyEntity.seatStatus = str;
            }
        }
        return true;
    }

    /* renamed from: a */
    public /* synthetic */ Boolean m16025a(String str, List list) throws Exception {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            YYLinkApplyEntity yYLinkApplyEntity = (YYLinkApplyEntity) it.next();
            if (TextUtils.equals(str, yYLinkApplyEntity.userId)) {
                yYLinkApplyEntity.userId = null;
                yYLinkApplyEntity.userName = this.f6448b.getString(R$string.fq_text_list_empty_waiting);
                yYLinkApplyEntity.isQuiet = "0";
                yYLinkApplyEntity.likeCount = "0";
                yYLinkApplyEntity.seatStatus = "1";
            }
        }
        return true;
    }

    /* renamed from: a */
    public void m16027a(final String str, final String str2) {
        Observable.m503a(getSeatAdapterData()).m484c(new Function() { // from class: e.t.a.h.f.a.p1
            @Override // p481f.p482a.p483a0.Function
            public final Object apply(Object obj) {
                return YYLinkSeatListView.m16026a(str, str2, (List) obj);
            }
        }).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2402n(str));
    }

    /* renamed from: a */
    public static /* synthetic */ Boolean m16026a(String str, String str2, List list) throws Exception {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            YYLinkApplyEntity yYLinkApplyEntity = (YYLinkApplyEntity) it.next();
            if (TextUtils.equals(str, yYLinkApplyEntity.userId)) {
                yYLinkApplyEntity.likeCount = String.valueOf(NumberUtils.string2int(yYLinkApplyEntity.likeCount) + NumberUtils.string2int(str2));
            }
        }
        return true;
    }

    /* renamed from: a */
    public static /* synthetic */ Boolean m16038a(YYLinkApplyEntity yYLinkApplyEntity, List list) throws Exception {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            YYLinkApplyEntity yYLinkApplyEntity2 = (YYLinkApplyEntity) it.next();
            if (TextUtils.equals(yYLinkApplyEntity.seat, yYLinkApplyEntity2.seat)) {
                yYLinkApplyEntity2.rtcUid = yYLinkApplyEntity.rtcUid;
                yYLinkApplyEntity2.userId = yYLinkApplyEntity.userId;
                yYLinkApplyEntity2.userName = yYLinkApplyEntity.userName;
                yYLinkApplyEntity2.sex = yYLinkApplyEntity.sex;
                yYLinkApplyEntity2.userAvatar = yYLinkApplyEntity.userAvatar;
                yYLinkApplyEntity2.likeCount = yYLinkApplyEntity.likeCount;
                yYLinkApplyEntity2.isQuiet = yYLinkApplyEntity.isQuiet;
                yYLinkApplyEntity2.seatStatus = yYLinkApplyEntity.seatStatus;
                yYLinkApplyEntity2.expGrade = yYLinkApplyEntity.expGrade;
                yYLinkApplyEntity2.guardType = yYLinkApplyEntity.guardType;
                yYLinkApplyEntity2.nobilityType = yYLinkApplyEntity.nobilityType;
                yYLinkApplyEntity2.userOpenId = yYLinkApplyEntity.userOpenId;
                yYLinkApplyEntity2.userAppId = yYLinkApplyEntity.userAppId;
                yYLinkApplyEntity2.role = yYLinkApplyEntity.role;
            }
        }
        return true;
    }

    /* renamed from: a */
    public void m16045a() {
        int i = this.f6472z;
        if (i == 1) {
            m16018b((YYLinkApplyEntity) null);
        } else if (i == 2) {
            m16008c((YYLinkApplyEntity) null);
            m16039a((YYLinkApplyEntity) null);
        } else {
            Observable.m503a(getSeatAdapterData()).m484c(new Function() { // from class: e.t.a.h.f.a.q1
                @Override // p481f.p482a.p483a0.Function
                public final Object apply(Object obj) {
                    return YYLinkSeatListView.this.m16012b((List) obj);
                }
            }).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2390b());
        }
    }

    /* renamed from: a */
    public final void m16041a(int i, List<YYLinkApplyEntity> list) {
        this.f6472z = i;
        setSeatAdapterData(list);
        if (i == 1) {
            this.f6449c.setVisibility(0);
            this.f6456j.setVisibility(4);
            this.f6470x.setVisibility(4);
            m16018b(getAnchorEntityByDoubleLinkMode());
        } else if (i == 2) {
            this.f6449c.setVisibility(4);
            this.f6456j.setVisibility(0);
            this.f6470x.setVisibility(4);
            m16039a(getAnchorEntityByDoubleLinkMode());
            m16008c(getUserEntityByDoubleLinkMode());
        } else if (i == 4 || i == 8) {
            this.f6449c.setVisibility(4);
            this.f6456j.setVisibility(4);
            this.f6470x.setVisibility(0);
        }
    }

    /* renamed from: a */
    public final void m16039a(YYLinkApplyEntity yYLinkApplyEntity) {
        int i = 4;
        if (yYLinkApplyEntity == null) {
            GlideUtils.loadTargetToImage(this.f6448b, this.f6457k, R$drawable.fq_ic_yy_link_sofa);
            this.f6458l.setText(R$string.fq_text_list_empty_waiting);
            this.f6459m.setVisibility(4);
            this.f6460n.setVisibility(4);
            this.f6461o.setVisibility(4);
            m16032a(this.f6462p, (YYLinkApplyEntity) null);
            return;
        }
        this.f6458l.setText(C5970b0.m1622a(yYLinkApplyEntity.userName, 5));
        Context context = this.f6448b;
        GlideUtils.loadAvatar(context, this.f6457k, yYLinkApplyEntity.userAvatar, 2, ContextCompat.getColor(context, R$color.fq_colorWhite));
        this.f6459m.setText(yYLinkApplyEntity.likeCount);
        this.f6460n.setVisibility(yYLinkApplyEntity.isMuteStatus() ? 0 : 4);
        ImageView imageView = this.f6461o;
        if (yYLinkApplyEntity.isMuteStatus()) {
            i = 0;
        }
        imageView.setVisibility(i);
        this.f6459m.setVisibility(0);
    }

    /* renamed from: a */
    public final void m16032a(MicVoiceView micVoiceView, YYLinkApplyEntity yYLinkApplyEntity) {
        if (yYLinkApplyEntity == null) {
            micVoiceView.setVisibility(4);
            micVoiceView.m14355c();
        } else if (!yYLinkApplyEntity.isSpeak || yYLinkApplyEntity.isMuteStatus() || TextUtils.isEmpty(yYLinkApplyEntity.userId)) {
            micVoiceView.setVisibility(4);
            micVoiceView.m14355c();
        } else {
            micVoiceView.setVisibility(0);
            micVoiceView.m14356b();
        }
    }

    /* renamed from: a */
    public final void m16031a(MicVoiceView micVoiceView, boolean z) {
        if (z) {
            micVoiceView.setVisibility(0);
            micVoiceView.m14356b();
            return;
        }
        micVoiceView.setVisibility(4);
        micVoiceView.m14355c();
    }

    /* renamed from: a */
    public final boolean m16030a(String str) {
        return m16010c() && TextUtils.equals(getAnchorEntityByDoubleLinkMode().userId, str);
    }

    /* renamed from: a */
    public void m16029a(final String str, final int i) {
        Observable.m503a(getSeatAdapterData()).m484c(new Function() { // from class: e.t.a.h.f.a.h1
            @Override // p481f.p482a.p483a0.Function
            public final Object apply(Object obj) {
                return YYLinkSeatListView.m16028a(str, i, (List) obj);
            }
        }).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2394f(str, i));
    }

    /* renamed from: a */
    public static /* synthetic */ Boolean m16028a(String str, int i, List list) throws Exception {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            YYLinkApplyEntity yYLinkApplyEntity = (YYLinkApplyEntity) it.next();
            if (TextUtils.equals(str, yYLinkApplyEntity.userId)) {
                yYLinkApplyEntity.nobilityType = i;
            }
        }
        return true;
    }
}
