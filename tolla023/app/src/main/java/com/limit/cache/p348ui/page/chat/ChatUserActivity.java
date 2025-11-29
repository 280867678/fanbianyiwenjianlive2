package com.limit.cache.p348ui.page.chat;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.basics.frame.base.ApplicationC3387b;
import com.basics.frame.base.BaseActivity;
import com.basics.frame.bean.UserInfo;
import com.gyf.immersionbar.C5160h;
import com.limit.cache.R$id;
import com.limit.cache.adapter.msg.ChatUserAdapter;
import com.limit.cache.bean.ChatMessageEvent;
import com.limit.cache.bean.ChatMessageListEvent;
import com.limit.cache.bean.chat.msg.ReceiptItemBean;
import com.limit.cache.p343f.p344j.C5599e;
import com.limit.cache.p343f.p344j.C5603h;
import com.limit.cache.p343f.p344j.EnumC5595a;
import com.limit.cache.p343f.p344j.EnumC5598d;
import com.limit.cache.p346h.C5651b0;
import com.p490wr.p491xf0493707.R;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.greenrobot.eventbus.AbstractC8178m;
import org.greenrobot.eventbus.C8162c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p093l.C1467b0;
import p426f.p429c0.C7465q;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.page.chat.ChatUserActivity */
/* loaded from: classes.dex */
public class ChatUserActivity extends BaseActivity implements SwipeRefreshLayout.AbstractC0810j {

    /* renamed from: u */
    private ChatUserAdapter f24248u;

    /* renamed from: w */
    private int f24250w;

    /* renamed from: x */
    private ReceiptItemBean f24251x;

    /* renamed from: z */
    private boolean f24253z;

    /* renamed from: v */
    private final List<ReceiptItemBean> f24249v = new ArrayList();

    /* renamed from: y */
    private int f24252y = -1;

    /* renamed from: Q0 */
    private final void m6823Q0(ReceiptItemBean receiptItemBean) {
        RecyclerView recyclerView;
        if (receiptItemBean == null) {
            return;
        }
        receiptItemBean.setType(C7603l.m1984a(ApplicationC3387b.f13696a.m15538h().getUserId(), String.valueOf(receiptItemBean.getFrom_id())) ? EnumC5595a.SEND : EnumC5595a.RECEIVE);
        this.f24249v.add(receiptItemBean);
        ChatUserAdapter chatUserAdapter = this.f24248u;
        if (chatUserAdapter != null) {
            chatUserAdapter.setNewData(this.f24249v);
        }
        if (!this.f24253z && (recyclerView = (RecyclerView) findViewById(R$id.rv_chat_list)) != null) {
            ChatUserAdapter chatUserAdapter2 = this.f24248u;
            Integer valueOf = chatUserAdapter2 == null ? null : Integer.valueOf(chatUserAdapter2.getItemCount() - 1);
            C7603l.m1982c(valueOf);
            recyclerView.m24750m1(valueOf.intValue());
        }
        HashMap<Integer, ReceiptItemBean> m7809e = C5603h.f23433a.m7809e();
        if (m7809e == null) {
            return;
        }
        for (Map.Entry<Integer, ReceiptItemBean> entry : m7809e.entrySet()) {
            if (entry.getKey().intValue() == receiptItemBean.getFrom_id()) {
                entry.getValue().setSend_time(receiptItemBean.getSend_time());
                HashMap<Integer, ReceiptItemBean> m7809e2 = C5603h.f23433a.m7809e();
                C7603l.m1982c(m7809e2);
                m7809e2.put(Integer.valueOf(receiptItemBean.getFrom_id()), receiptItemBean);
            }
        }
    }

    /* renamed from: R0 */
    private final void m6822R0() {
        C5603h.f23433a.m7804j(this.f24250w, null, 50);
    }

    @SuppressLint({"ClickableViewAccessibility", "SetTextI18n"})
    /* renamed from: S0 */
    private final void m6821S0() {
        final C5987i m6786N = C5987i.m6786N(this);
        C5987i m6767s = m6786N.m6770p((LinearLayout) findViewById(R$id.llContent)).m6767s((LinearLayout) findViewById(R$id.rlEmotion));
        int i = R$id.ivSend;
        m6767s.m6765u((Button) findViewById(i)).m6769q((EditText) findViewById(R$id.et_content)).m6771o((RelativeLayout) findViewById(R$id.bottom_layout)).m6766t((ImageView) findViewById(R$id.ivEmo)).m6768r();
        int i2 = R$id.rv_chat_list;
        RecyclerView recyclerView = (RecyclerView) findViewById(i2);
        if (recyclerView != null) {
            recyclerView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.limit.cache.ui.page.chat.h
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                    ChatUserActivity.m6820T0(ChatUserActivity.this, view, i3, i4, i5, i6, i7, i8, i9, i10);
                }
            });
        }
        ((Button) findViewById(i)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.chat.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatUserActivity.m6818V0(ChatUserActivity.this, view);
            }
        });
        ((RecyclerView) findViewById(i2)).setOnTouchListener(new View.OnTouchListener() { // from class: com.limit.cache.ui.page.chat.f
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean m6817W0;
                m6817W0 = ChatUserActivity.m6817W0(ChatUserActivity.this, m6786N, view, motionEvent);
                return m6817W0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T0 */
    public static final void m6820T0(final ChatUserActivity chatUserActivity, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        RecyclerView recyclerView;
        C7603l.m1980e(chatUserActivity, "this$0");
        if (i4 >= i8 || (recyclerView = (RecyclerView) chatUserActivity.findViewById(R$id.rv_chat_list)) == null) {
            return;
        }
        recyclerView.post(new Runnable() { // from class: com.limit.cache.ui.page.chat.g
            @Override // java.lang.Runnable
            public final void run() {
                ChatUserActivity.m6819U0(ChatUserActivity.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U0 */
    public static final void m6819U0(ChatUserActivity chatUserActivity) {
        RecyclerView recyclerView;
        C7603l.m1980e(chatUserActivity, "this$0");
        ChatUserAdapter chatUserAdapter = chatUserActivity.f24248u;
        Integer num = null;
        Integer valueOf = chatUserAdapter == null ? null : Integer.valueOf(chatUserAdapter.getItemCount());
        C7603l.m1982c(valueOf);
        if (valueOf.intValue() <= 0 || (recyclerView = (RecyclerView) chatUserActivity.findViewById(R$id.rv_chat_list)) == null) {
            return;
        }
        ChatUserAdapter chatUserAdapter2 = chatUserActivity.f24248u;
        if (chatUserAdapter2 != null) {
            num = Integer.valueOf(chatUserAdapter2.getItemCount());
        }
        C7603l.m1982c(num);
        recyclerView.m24750m1(num.intValue() - 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V0 */
    public static final void m6818V0(ChatUserActivity chatUserActivity, View view) {
        C7603l.m1980e(chatUserActivity, "this$0");
        chatUserActivity.m6809e1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0015, code lost:
        if (r4 != 2) goto L6;
     */
    /* renamed from: W0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean m6817W0(ChatUserActivity chatUserActivity, C5987i c5987i, View view, MotionEvent motionEvent) {
        C7603l.m1980e(chatUserActivity, "this$0");
        C7603l.m1980e(motionEvent, "event");
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                chatUserActivity.f24253z = false;
            }
            return false;
        }
        chatUserActivity.f24253z = true;
        c5987i.m6760z(false);
        c5987i.m6798B();
        EditText editText = (EditText) chatUserActivity.findViewById(R$id.et_content);
        if (editText != null) {
            editText.clearFocus();
        }
        ImageView imageView = (ImageView) chatUserActivity.findViewById(R$id.ivEmo);
        if (imageView != null) {
            imageView.setImageResource(R.mipmap.ic_emoji);
        }
        return false;
    }

    /* renamed from: X0 */
    private final void m6816X0() {
        Serializable serializableExtra = getIntent().getSerializableExtra("bean");
        Objects.requireNonNull(serializableExtra, "null cannot be cast to non-null type com.limit.cache.bean.chat.msg.ReceiptItemBean");
        ReceiptItemBean receiptItemBean = (ReceiptItemBean) serializableExtra;
        this.f24251x = receiptItemBean;
        this.f24250w = receiptItemBean == null ? 0 : receiptItemBean.getFrom_id();
        C5599e.f23422a.m7833c(this.f24251x);
    }

    /* renamed from: Y0 */
    private final void m6815Y0() {
        C5160h.m9301q0(this).m9345O(R.color.white).m9311l0(findViewById(R.id.toolbar)).m9347M(true).m9315j0(true).m9343Q(true).m9355E();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: Z0 */
    private final void m6814Z0() {
        m6815Y0();
        ReceiptItemBean receiptItemBean = this.f24251x;
        m15548P0(receiptItemBean == null ? null : receiptItemBean.getFrom_name());
        this.f24248u = new ChatUserAdapter(new ArrayList());
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        int i = R$id.rv_chat_list;
        RecyclerView recyclerView = (RecyclerView) findViewById(i);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        RecyclerView recyclerView2 = (RecyclerView) findViewById(i);
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.f24248u);
        }
        int i2 = R$id.swipe_chat;
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) findViewById(i2);
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setOnRefreshListener(this);
        }
        ((SwipeRefreshLayout) findViewById(i2)).setEnabled(false);
        m6821S0();
    }

    /* renamed from: e1 */
    private final void m6809e1() {
        CharSequence m2212u0;
        int i = R$id.et_content;
        String obj = ((EditText) findViewById(i)).getText().toString();
        Objects.requireNonNull(obj, "null cannot be cast to non-null type kotlin.CharSequence");
        m2212u0 = C7465q.m2212u0(obj);
        if (TextUtils.isEmpty(m2212u0.toString())) {
            C1467b0.m21713e(this, "不能发送空消息");
        } else if (!C5603h.f23433a.m7802l(this.f24250w, obj)) {
            C1467b0.m21713e(this, "发送失败,退出重试");
        } else {
            ReceiptItemBean receiptItemBean = new ReceiptItemBean();
            receiptItemBean.setContent(obj);
            UserInfo m15538h = ApplicationC3387b.f13696a.m15538h();
            receiptItemBean.setFrom_avatar(m15538h.getAvatar());
            receiptItemBean.setFrom_name(m15538h.getNick_name());
            String userId = m15538h.getUserId();
            C7603l.m1981d(userId, "info.userId");
            receiptItemBean.setFrom_id(Integer.parseInt(userId));
            receiptItemBean.setSend_time(System.currentTimeMillis());
            receiptItemBean.setSentStatus(EnumC5598d.SENT);
            m6823Q0(receiptItemBean);
            ((EditText) findViewById(i)).setText("");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.AbstractC0810j
    /* renamed from: O */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo6824O() {
        SwipeRefreshLayout swipeRefreshLayout;
        RecyclerView recyclerView;
        List<T> data;
        ChatUserAdapter chatUserAdapter;
        ReceiptItemBean receiptItemBean;
        ChatUserAdapter chatUserAdapter2 = this.f24248u;
        ReceiptItemBean receiptItemBean2 = null;
        if (chatUserAdapter2 != null) {
            if ((chatUserAdapter2 == null ? null : chatUserAdapter2.getData()) != null) {
                ChatUserAdapter chatUserAdapter3 = this.f24248u;
                Integer valueOf = (chatUserAdapter3 == null || (data = chatUserAdapter3.getData()) == 0) ? null : Integer.valueOf(data.size());
                C7603l.m1982c(valueOf);
                if (valueOf.intValue() > 0) {
                    int i = this.f24252y;
                    ChatUserAdapter chatUserAdapter4 = this.f24248u;
                    if (chatUserAdapter4 != null) {
                        receiptItemBean2 = (ReceiptItemBean) chatUserAdapter4.getItem(0);
                    }
                    if (!(receiptItemBean2 != null && i == receiptItemBean2.getId()) && (chatUserAdapter = this.f24248u) != null && (receiptItemBean = (ReceiptItemBean) chatUserAdapter.getItem(0)) != null) {
                        int id = receiptItemBean.getId();
                        C5603h.f23433a.m7804j(this.f24250w, Integer.valueOf(id), 20);
                        this.f24252y = id;
                    }
                    swipeRefreshLayout = (SwipeRefreshLayout) findViewById(R$id.swipe_chat);
                    if (swipeRefreshLayout != null) {
                        swipeRefreshLayout.setRefreshing(false);
                    }
                    recyclerView = (RecyclerView) findViewById(R$id.rv_chat_list);
                    if (recyclerView != null) {
                        return;
                    }
                    recyclerView.m24750m1(0);
                    return;
                }
            }
        }
        C5603h.f23433a.m7804j(this.f24250w, null, 20);
        swipeRefreshLayout = (SwipeRefreshLayout) findViewById(R$id.swipe_chat);
        if (swipeRefreshLayout != null) {
        }
        recyclerView = (RecyclerView) findViewById(R$id.rv_chat_list);
        if (recyclerView != null) {
        }
    }

    @Override // android.app.Activity
    public void finish() {
        C5599e.f23422a.m7834b(this.f24250w);
        C8162c.m177c().m168l(new ChatMessageEvent(null));
        if (this.f24249v.size() > 0) {
            C5651b0.m7694a(this, (EditText) findViewById(R$id.et_content));
        }
        super.finish();
    }

    @AbstractC8178m(threadMode = ThreadMode.MAIN)
    public final void onChatMessageEvent(ChatMessageEvent chatMessageEvent) {
        ReceiptItemBean bean;
        ReceiptItemBean bean2;
        boolean z = true;
        if (!((chatMessageEvent == null || (bean = chatMessageEvent.getBean()) == null || bean.getFrom_id() != this.f24250w) ? false : true)) {
            if (chatMessageEvent == null || (bean2 = chatMessageEvent.getBean()) == null || bean2.getTo_id() != this.f24250w) {
                z = false;
            }
            if (!z) {
                return;
            }
        }
        m6823Q0(chatMessageEvent.getBean());
    }

    @AbstractC8178m(threadMode = ThreadMode.MAIN)
    public final void onChatMessageListEvent(ChatMessageListEvent chatMessageListEvent) {
        RecyclerView recyclerView;
        List<ReceiptItemBean> list;
        boolean z = false;
        if (chatMessageListEvent != null && (list = chatMessageListEvent.getList()) != null && !list.isEmpty()) {
            z = true;
        }
        if (z) {
            this.f24249v.clear();
            for (ReceiptItemBean receiptItemBean : chatMessageListEvent.getList()) {
                if (receiptItemBean != null) {
                    receiptItemBean.setType(C7603l.m1984a(ApplicationC3387b.f13696a.m15538h().getUserId(), String.valueOf(receiptItemBean.getFrom_id())) ? EnumC5595a.SEND : EnumC5595a.RECEIVE);
                    this.f24249v.add(receiptItemBean);
                }
            }
            ChatUserAdapter chatUserAdapter = this.f24248u;
            if (chatUserAdapter != null) {
                chatUserAdapter.setNewData(this.f24249v);
            }
            if (this.f24253z || (recyclerView = (RecyclerView) findViewById(R$id.rv_chat_list)) == null) {
                return;
            }
            ChatUserAdapter chatUserAdapter2 = this.f24248u;
            Integer valueOf = chatUserAdapter2 == null ? null : Integer.valueOf(chatUserAdapter2.getItemCount() - 1);
            C7603l.m1982c(valueOf);
            recyclerView.m24750m1(valueOf.intValue());
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_chat_user);
        m6816X0();
        m6814Z0();
        C8162c.m177c().m164p(this);
        m6822R0();
        C5599e.f23422a.m7834b(this.f24250w);
    }
}
