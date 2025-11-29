package com.slzhibo.library.p018ui.view.custom;

import android.content.Context;
import android.support.annotation.Nullable;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.ChatEntity;
import com.slzhibo.library.p018ui.adapter.ChatMsgListAdapter;
import com.slzhibo.library.p018ui.view.custom.LiveChatMsgView;
import com.slzhibo.library.p018ui.view.divider.RVDividerListMsg;
import com.slzhibo.library.p018ui.view.widget.ScrollTextView;
import com.slzhibo.library.p018ui.view.widget.ScrollTextViewForGrade;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p067e.p099b.p100a.p102b.ScreenUtils;
import p067e.p099b.p100a.p102b.SizeUtils;
import p481f.p482a.Observable;
import p481f.p482a.Observer;
import p481f.p482a.p483a0.Consumer;
import p481f.p482a.p483a0.Function;
import p481f.p482a.p501f0.Schedulers;
import p481f.p482a.p504x.p506c.AndroidSchedulers;
import p481f.p482a.p507y.Disposable;

/* renamed from: com.slzhibo.library.ui.view.custom.LiveChatMsgView */
/* loaded from: classes2.dex */
public class LiveChatMsgView extends LinearLayout {

    /* renamed from: b */
    public Context f6145b;

    /* renamed from: c */
    public TextView f6146c;

    /* renamed from: d */
    public RelativeLayout f6147d;

    /* renamed from: e */
    public RecyclerView f6148e;

    /* renamed from: f */
    public TextView f6149f;

    /* renamed from: g */
    public ScrollTextViewForGrade f6150g;

    /* renamed from: h */
    public ScrollTextView f6151h;

    /* renamed from: i */
    public ChatMsgListAdapter f6152i;

    /* renamed from: j */
    public String f6153j;

    /* renamed from: k */
    public Disposable f6154k;

    /* renamed from: com.slzhibo.library.ui.view.custom.LiveChatMsgView$a */
    /* loaded from: classes2.dex */
    public class C2342a extends RecyclerView.OnScrollListener {
        public C2342a() {
        }

        @Override // android.support.p004v7.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            super.onScrolled(recyclerView, i, i2);
            if (!recyclerView.canScrollVertically(1)) {
                LiveChatMsgView.this.f6149f.setVisibility(4);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LiveChatMsgView$b */
    /* loaded from: classes2.dex */
    public class C2343b extends SimpleRxObserver<Boolean> {
        public C2343b() {
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            LiveChatMsgView.this.f6152i.notifyDataSetChanged();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LiveChatMsgView$c */
    /* loaded from: classes2.dex */
    public class C2344c extends SimpleRxObserver<Boolean> {
        public C2344c() {
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            LiveChatMsgView.this.f6152i.notifyDataSetChanged();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LiveChatMsgView$d */
    /* loaded from: classes2.dex */
    public class C2345d extends SimpleRxObserver<Boolean> {
        public C2345d() {
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            LiveChatMsgView.this.f6152i.notifyDataSetChanged();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LiveChatMsgView$e */
    /* loaded from: classes2.dex */
    public class C2346e extends SimpleRxObserver<Boolean> {
        public C2346e() {
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            LiveChatMsgView.this.f6152i.notifyDataSetChanged();
        }
    }

    public LiveChatMsgView(Context context) {
        super(context);
        m16334a(context);
    }

    /* renamed from: c */
    public final void m16318c() {
        this.f6152i = new ChatMsgListAdapter(R$layout.fq_recycle_item_chat_list);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f6145b);
        linearLayoutManager.setAutoMeasureEnabled(false);
        linearLayoutManager.setOrientation(1);
        this.f6148e.setLayoutManager(linearLayoutManager);
        this.f6148e.setHasFixedSize(true);
        this.f6148e.addItemDecoration(new RVDividerListMsg(this.f6145b, 17170445));
        this.f6148e.setAdapter(this.f6152i);
        this.f6152i.bindToRecyclerView(this.f6148e);
    }

    /* renamed from: d */
    public void m16317d() {
        m16335a();
        Disposable bVar = this.f6154k;
        if (bVar != null && !bVar.isDisposed()) {
            this.f6154k.dispose();
            this.f6154k = null;
        }
    }

    public String getLiveTitle() {
        return this.f6153j;
    }

    public void setChatMsgBigSize(boolean z) {
        this.f6152i.m17055a(z);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f6148e.getLayoutParams();
        layoutParams.height = z ? ScreenUtils.m10231b() / 2 : SizeUtils.m10229a(180.0f);
        this.f6148e.setLayoutParams(layoutParams);
        if (!z) {
            this.f6148e.scrollToPosition(this.f6152i.getItemCount() - 1);
        }
        float f = 18.0f;
        this.f6150g.m14321a(z ? 18.0f : 12.0f);
        ScrollTextView scrollTextView = this.f6151h;
        if (!z) {
            f = 12.0f;
        }
        scrollTextView.m14324a(f);
    }

    public void setLiveTitle(String str) {
        this.f6153j = str;
        this.f6146c.setText(this.f6145b.getString(R$string.fq_text_live_title, str));
        this.f6147d.setVisibility(0);
        this.f6154k = Observable.m477e(10L, TimeUnit.SECONDS).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m494b(new Consumer() { // from class: e.t.a.h.f.a.w
            @Override // p481f.p482a.p483a0.Consumer
            public final void accept(Object obj) {
                LiveChatMsgView.this.m16330a((Long) obj);
            }
        });
    }

    public void setOnChatMsgItemClickListener(ChatMsgListAdapter.AbstractC2245a aVar) {
        this.f6152i.setOnItemClickListener(aVar);
    }

    public void setUserGradeInfo(String str, String str2) {
        this.f6150g.setText(str);
        this.f6151h.setText(str2 + ConstantUtils.PLACEHOLDER_STR_ONE + getResources().getString(R$string.fq_live_join_notify_nobility));
    }

    /* renamed from: a */
    public final void m16334a(Context context) {
        setOrientation(1);
        LinearLayout.inflate(context, R$layout.fq_layout_chat_msg_view, this);
        this.f6145b = context;
        this.f6147d = (RelativeLayout) findViewById(R$id.rl_live_title_bg);
        this.f6146c = (TextView) findViewById(R$id.tv_live_title);
        this.f6148e = (RecyclerView) findViewById(R$id.rv_chat_msg);
        this.f6149f = (TextView) findViewById(R$id.tv_unread_msg);
        this.f6150g = (ScrollTextViewForGrade) findViewById(R$id.tv_user_grade);
        this.f6151h = (ScrollTextView) findViewById(R$id.tv_user_name);
        m16318c();
        m16322b();
    }

    /* renamed from: b */
    public final void m16322b() {
        this.f6148e.addOnScrollListener(new C2342a());
        this.f6149f.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.a.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LiveChatMsgView.this.m16333a(view);
            }
        });
    }

    public LiveChatMsgView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m16334a(context);
    }

    /* renamed from: b */
    public void m16320b(final String str, final int i) {
        Observable.m503a(this.f6152i.getData()).m484c(new Function() { // from class: e.t.a.h.f.a.x
            @Override // p481f.p482a.p483a0.Function
            public final Object apply(Object obj) {
                return LiveChatMsgView.m16319b(str, i, (List) obj);
            }
        }).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2344c());
    }

    /* renamed from: b */
    public static /* synthetic */ Boolean m16319b(String str, int i, List list) throws Exception {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ChatEntity chatEntity = (ChatEntity) it.next();
            if (TextUtils.equals(chatEntity.getUid(), str)) {
                chatEntity.setNobilityType(i);
            }
        }
        return true;
    }

    /* renamed from: a */
    public /* synthetic */ void m16333a(View view) {
        this.f6149f.setVisibility(4);
        this.f6148e.scrollToPosition(this.f6152i.getItemCount() - 1);
    }

    /* renamed from: a */
    public void m16332a(ChatEntity chatEntity) {
        this.f6152i.m17064a(chatEntity);
        if (this.f6149f.getVisibility() != 0 && this.f6148e.canScrollVertically(1)) {
            this.f6149f.setVisibility(0);
        }
    }

    /* renamed from: a */
    public void m16325a(List<ChatEntity> list) {
        this.f6152i.m17056a(list);
        if (this.f6149f.getVisibility() != 0 && this.f6148e.canScrollVertically(1)) {
            this.f6149f.setVisibility(0);
        }
    }

    /* renamed from: a */
    public void m16335a() {
        ChatMsgListAdapter chatMsgListAdapter = this.f6152i;
        if (chatMsgListAdapter != null && chatMsgListAdapter.getData() != null) {
            this.f6152i.getData().clear();
            this.f6152i.notifyDataSetChanged();
        }
    }

    /* renamed from: a */
    public void m16329a(final String str, final int i) {
        Observable.m503a(this.f6152i.getData()).m484c(new Function() { // from class: e.t.a.h.f.a.y
            @Override // p481f.p482a.p483a0.Function
            public final Object apply(Object obj) {
                return LiveChatMsgView.m16328a(str, i, (List) obj);
            }
        }).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2343b());
    }

    /* renamed from: a */
    public static /* synthetic */ Boolean m16328a(String str, int i, List list) throws Exception {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ChatEntity chatEntity = (ChatEntity) it.next();
            if (TextUtils.equals(chatEntity.getUid(), str)) {
                chatEntity.setGuardType(i);
            }
        }
        return true;
    }

    /* renamed from: a */
    public void m16327a(final String str, final String str2) {
        Observable.m503a(this.f6152i.getData()).m484c(new Function() { // from class: e.t.a.h.f.a.t
            @Override // p481f.p482a.p483a0.Function
            public final Object apply(Object obj) {
                return LiveChatMsgView.m16326a(str, str2, (List) obj);
            }
        }).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2345d());
    }

    /* renamed from: a */
    public static /* synthetic */ Boolean m16326a(String str, String str2, List list) throws Exception {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ChatEntity chatEntity = (ChatEntity) it.next();
            if (TextUtils.equals(chatEntity.getUid(), str)) {
                chatEntity.setRole(str2);
            }
        }
        return true;
    }

    /* renamed from: a */
    public void m16324a(final boolean z) {
        Observable.m503a(this.f6152i.getData()).m484c(new Function() { // from class: e.t.a.h.f.a.v
            @Override // p481f.p482a.p483a0.Function
            public final Object apply(Object obj) {
                return LiveChatMsgView.this.m16323a(z, (List) obj);
            }
        }).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2346e());
    }

    /* renamed from: a */
    public /* synthetic */ Boolean m16323a(boolean z, List list) throws Exception {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ChatEntity chatEntity = (ChatEntity) it.next();
            if (TextUtils.equals(chatEntity.getUid(), UserInfoManager.getInstance().getUserId()) && chatEntity.getMsgType() == 18 && z) {
                chatEntity.setUid(UserInfoManager.getInstance().getUserId());
                chatEntity.setTargetId(UserInfoManager.getInstance().getUserId());
                chatEntity.setMsgText(this.f6145b.getString(R$string.fq_home_btn_attention_yes));
                chatEntity.setMsgType(18);
            }
        }
        return true;
    }

    /* renamed from: a */
    public /* synthetic */ void m16330a(Long l) throws Exception {
        this.f6147d.setVisibility(4);
    }
}
